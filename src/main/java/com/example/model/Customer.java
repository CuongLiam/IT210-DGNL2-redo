package com.example.model;

import jakarta.validation.constraints.*;

public class Customer {
    private Long id;

    @NotBlank(message = "tên ko được để trống")
    @Size(min = 5, max = 100, message = "tên từ 5-100 kí tự")
    private String fullName;

    @NotBlank(message = "Sdt ko duoc de trong")
    @Pattern(
            regexp = "^(0\\d{9,10})$",
            message = "SĐT phải có 10-11 số"
    )
    private String phone;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    @Size(max = 200,
            message = "Địa chỉ tối đa 200 ký tự")
    private String address;

    @NotBlank(message = "Chọn loại khách hàng")
    @Pattern(
            regexp = "Thường|Bạc|Vàng|Bạch kim",
            message = "Loại khách hàng không hợp lệ"
    )
    private String customerType;

    @NotNull(message = "Điểm không được để trống")
    @Min(value = 0,
            message = "Điểm phải >= 0")
    @Max(value = 10000,
            message = "Điểm <= 10000")
    private Integer loyaltyPoints;

    public Customer() {
    }
    public Customer(Long id, String fullName, String phone, String email, String address, String customerType, Integer loyaltyPoints) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.customerType = customerType;
        this.loyaltyPoints = loyaltyPoints;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public Integer getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(Integer loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }
}
