package com.test.java.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.test.java.entity.Address;
import com.test.java.repository.AddressRepository;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MainController {
    
    private final AddressRepository repo;

    @GetMapping("/")
    public String index(Model model) {
        
        List<Address> list = repo.findAll();
        
        model.addAttribute("list", list);
        
        return "index";
    }
    
}









