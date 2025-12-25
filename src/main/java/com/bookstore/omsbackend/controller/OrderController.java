package com.bookstore.omsbackend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.bookstore.omsbackend.entity.OrderEntity;
import com.bookstore.omsbackend.repository.OrderRepository;

@Controller
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("orders", orderRepository.findAll());
        model.addAttribute("order", new OrderEntity());
        return "dashboard";
    }

    // Add order
    @PostMapping("/orders/add")
    public String addOrder(@ModelAttribute OrderEntity order) {
        orderRepository.save(order);
        return "redirect:/dashboard";
    }

    // Edit page
    @GetMapping("/orders/edit/{id}")
    public String editOrder(@PathVariable Long id, Model model) {
        OrderEntity order = orderRepository.findById(id).orElse(null);
        model.addAttribute("order", order);
        return "edit-order";
    }

    // Update order
    @PostMapping("/orders/update")
    public String updateOrder(@ModelAttribute OrderEntity order) {
        orderRepository.save(order);
        return "redirect:/dashboard";
    }
}
