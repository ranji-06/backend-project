package com.example.springapp.service;

import com.example.springapp.model.PurchaseOrderItem;
import java.util.List;

public interface PurchaseOrderItemService {
    PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem purchaseOrderItem);
    List<PurchaseOrderItem> getAllPurchaseOrderItems();
    PurchaseOrderItem getPurchaseOrderItemById(Long id);
    List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(Long orderId);
    PurchaseOrderItem updatePurchaseOrderItem(Long id, PurchaseOrderItem purchaseOrderItem);
    void deletePurchaseOrderItem(Long id);
}