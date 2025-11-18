package com.tnsif.orderservice.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
	@Table(name = "orders")
	
public class Order {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;
        private String customerName;
	    private String productName;
	    private Integer quantity;
	    private Double price;
	    private String status;
	    private LocalDateTime orderDate;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getCustomerName() {
			return customerName;
		}
		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}
		public String getProductName() {
			return productName;
		}
		public void setProductName(String productName) {
			this.productName = productName;
		}
		public Integer getQuantity() {
			return quantity;
		}
		public void setQuantity(Integer quantity) {
			this.quantity = quantity;
		}
		public Double getPrice() {
			return price;
		}
		public void setPrice(Double price) {
			this.price = price;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public LocalDateTime getOrderDate() {
			return orderDate;
		}
		public void setOrderDate(LocalDateTime orderDate) {
			this.orderDate = orderDate;
		}
		@Override
		public String toString() {
			return "Order [id=" + id + ", customerName=" + customerName + ", productName=" + productName + ", quantity="
					+ quantity + ", price=" + price + ", status=" + status + ", orderDate=" + orderDate + "]";
		}

}

