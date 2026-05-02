package com.klef.fsad.exam.model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "supplier_order")
public class SupplierOrder
{
    @Id
    @NotNull(message = "SupplierOrder ID must not be null and must be provided manually")
    private Long supplierOrderId;

    private String name;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date orderDate;

    private String status;

    private double amount;

    private String supplierEmail;
    private String supplierPhone;

    public SupplierOrder() {}

    public Long getSupplierOrderId()
    {
        return supplierOrderId;
    }

    public void setSupplierOrderId(Long supplierOrderId)
    {
        this.supplierOrderId = supplierOrderId;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public Date getOrderDate()
    {
        return orderDate;
    }

    public void setOrderDate(Date orderDate)
    {
        this.orderDate = orderDate;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public double getAmount()
    {
        return amount;
    }

    public void setAmount(double amount)
    {
        this.amount = amount;
    }

    public String getSupplierEmail()
    {
        return supplierEmail;
    }

    public void setSupplierEmail(String supplierEmail)
    {
        this.supplierEmail = supplierEmail;
    }

    public String getSupplierPhone()
    {
        return supplierPhone;
    }

    public void setSupplierPhone(String supplierPhone)
    {
        this.supplierPhone = supplierPhone;
    }
}
