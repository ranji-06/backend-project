package com.example.springapp.controller;

import com.example.springapp.model.CustomerReturn;
import com.example.springapp.service.CustomerReturnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    @Autowired
    private CustomerReturnService customerReturnService;

    @PostMapping
    public ResponseEntity<CustomerReturn> addCustomerReturn(@RequestBody CustomerReturn customerReturn) {
        CustomerReturn savedCustomerReturn = customerReturnService.addCustomerReturn(customerReturn);
        return new ResponseEntity<>(savedCustomerReturn, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllCustomerReturns() {
        List<CustomerReturn> customerReturns = customerReturnService.getAllCustomerReturns();
        return ResponseEntity.ok(customerReturns);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getCustomerReturnById(@PathVariable Long id) {
        CustomerReturn customerReturn = customerReturnService.getCustomerReturnById(id);
        if (customerReturn != null) {
            return ResponseEntity.ok(customerReturn);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerReturn> updateCustomerReturn(@PathVariable Long id, @RequestBody CustomerReturn customerReturn) {
        CustomerReturn updatedCustomerReturn = customerReturnService.updateCustomerReturn(id, customerReturn);
        return ResponseEntity.ok(updatedCustomerReturn);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerReturn(@PathVariable Long id) {
        customerReturnService.deleteCustomerReturn(id);
        return ResponseEntity.noContent().build();
    }
}