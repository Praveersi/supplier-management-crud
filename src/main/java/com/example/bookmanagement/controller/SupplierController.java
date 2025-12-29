package com.example.bookmanagement.controller;

import com.example.bookmanagement.model.Supplier;
import com.example.bookmanagement.service.SupplierService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/suppliers")
public class SupplierController {

    private final SupplierService service;

    public SupplierController(SupplierService service) {
        this.service = service;
    }

    @PostMapping
    public String addSupplier(@RequestBody Supplier supplier) {
        service.addSupplier(supplier);
        return "Supplier added successfully";
    }

    @GetMapping
    public List<Supplier> getAllSuppliers() {
        return service.getAllSuppliers();
    }

    @PutMapping("/{id}")
    public String updateSupplier(@PathVariable int id,
                                 @RequestBody Supplier supplier) {

        if (supplier.getName() == null || supplier.getContact() == null) {
            return "Invalid request data";
        }

        return service.updateSupplier(id, supplier)
                ? "Supplier updated successfully"
                : "Supplier not found";
    }

    @DeleteMapping("/{id}")
    public String deleteSupplier(@PathVariable int id) {
        return service.deleteSupplier(id)
                ? "Supplier deleted successfully"
                : "Supplier not found";
    }
}
