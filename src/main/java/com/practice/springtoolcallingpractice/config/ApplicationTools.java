package com.practice.springtoolcallingpractice.config;

import com.practice.springtoolcallingpractice.dto.NewOrderResponse;
import com.practice.springtoolcallingpractice.entities.Order;
import com.practice.springtoolcallingpractice.entities.Product;
import com.practice.springtoolcallingpractice.service.OrderService;
import com.practice.springtoolcallingpractice.service.ProductService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class ApplicationTools {

  private final ProductService productService;
  private final OrderService orderService;

  public ApplicationTools(ProductService productService, OrderService orderService) {
    this.productService = productService;
    this.orderService = orderService;
  }

  @Tool(description = "Get all the available products ")
  public List<Product> getAllProducts() {
    return productService.getAllProducts();
  }

  @Tool(description = "Method for creating a new order requiring product id and quantity")
  public NewOrderResponse createNewOrder(
      @ToolParam(description = "product id") String productId,
      @ToolParam(description = "quantity of the product") Integer quantity
  ) {
    Product product = productService.getProductById(UUID.fromString(productId));
    if (product == null) {
      return NewOrderResponse.builder().errorMessage("please provide a valid product id").build();
    }
    String orderId = orderService.createOrder(
        Order.builder().productId(productId).quantity(quantity)
            .totalPrice(product.getProductPrice() * quantity).build()).toString();
    return NewOrderResponse.builder()
        .orderId(orderId)
        .productId(productId)
        .quantity(quantity)
        .totalPrice(product.getProductPrice() * quantity)
        .successMessage(String.format("Order successfully placed with id %s", orderId)).build();

  }

  @Tool(description = "Method to cancel the order")
  public String cancelOrder(@ToolParam(description = "order id of the order to be cancelled") String orderId){
    Order order=orderService.getOrderById(UUID.fromString(orderId));
    if(order==null){
      return String.format("No order found with order id %s ",orderId);
    }
    orderService.deleteOrderById(order.getId());
    return "Order successfully cancelled";
  }

  @Tool(description = "Method to get order details")
  public Order getOrderDetails(@ToolParam(description = "order id") String orderId){
    return orderService.getOrderById(UUID.fromString(orderId));
  }
}
