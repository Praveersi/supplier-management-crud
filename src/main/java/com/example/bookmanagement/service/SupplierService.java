package com.example.bookmanagement.service;

import com.example.bookmanagement.model.Supplier;
import com.example.bookmanagement.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository repository;

    public SupplierService(SupplierRepository repository) {
        this.repository = repository;
    }

    public List<Supplier> getAllSuppliers() {
        return repository.findAll();
    }

    public void addSupplier(Supplier supplier) {
        repository.save(supplier);
    }

    public boolean updateSupplier(int id, Supplier updatedSupplier) {
        Supplier existing = repository.findById(id);
        if (existing != null) {
            existing.setName(updatedSupplier.getName());
            existing.setContact(updatedSupplier.getContact());
            return true;
        }
        return false;
    }

    public boolean deleteSupplier(int id) {
        Supplier supplier = repository.findById(id);
        if (supplier != null) {
            repository.delete(supplier);
            return true;
        }
        return false;
    }
}
