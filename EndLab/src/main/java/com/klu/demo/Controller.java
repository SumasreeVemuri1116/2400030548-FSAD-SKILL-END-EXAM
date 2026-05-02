package com.klu.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/shipment")
public class Controller {

    @Autowired
    private ClientRepository repo;

    @PostMapping("/add")
    public String add(@RequestBody ClientDemo s) {
        repo.save(s);
        return "Inserted Successfully";
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
    @GetMapping("/all")
    public java.util.List<ClientDemo> getAll() {
        return repo.findAll();
    }

}