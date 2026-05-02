package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderService
{
    @Autowired
    private SupplierOrderRepository repository;

    public SupplierOrder addSupplierOrder(SupplierOrder order)
    {
        // ID must be provided manually
        if(order.getSupplierOrderId() == null)
        {
            throw new RuntimeException("SupplierOrder ID must not be null");
        }
        return repository.save(order);
    }

    public List<SupplierOrder> getAllSupplierOrders()
    {
        return repository.findAll();
    }
}
