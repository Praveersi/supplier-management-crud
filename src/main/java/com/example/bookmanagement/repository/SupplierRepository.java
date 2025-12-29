package com.example.bookmanagement.repository;

import com.example.bookmanagement.model.Supplier;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class SupplierRepository {

    private List<Supplier> suppliers = new ArrayList<>();

    public List<Supplier> findAll() {
        return suppliers;
    }

    public void save(Supplier supplier) {
        suppliers.add(supplier);
    }

    public Supplier findById(int id) {
        return suppliers.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void delete(Supplier supplier) {
        suppliers.remove(supplier);
    }
}
