package com.example.productmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.productmanagement.repository.ProductRepository;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public String showDashboard(Model model) {
        model.addAttribute("totalCount", productRepository.countTotalProducts());
        model.addAttribute("totalValue", productRepository.calculateTotalInventoryValue());
        model.addAttribute("avgPrice", productRepository.calculateAveragePrice());
        return "dashboard";
    }
}