package com.example.onlineshopping.controller;

import com.example.onlineshopping.entity.CustomerEntity;
import com.example.onlineshopping.repository.CustomerRepository;
import com.example.onlineshopping.repository.WebUserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CustomerController {

    private final CustomerRepository customerRepository;
    private final WebUserRepository webUserRepository;

    public CustomerController(CustomerRepository customerRepository, WebUserRepository webUserRepository) {
        this.customerRepository = customerRepository;
        this.webUserRepository = webUserRepository;
    }

    @GetMapping("/customer")
    public String showCustomerForm(Model model) {
        model.addAttribute("customer", new CustomerEntity());
        return "customer-form";
    }

    @PostMapping("/saveCustomer")
    public String saveCustomer(CustomerEntity customer,
                               @RequestParam("webUserId") String webUserId,
                               Model model) {

        webUserRepository.findById(webUserId).ifPresent(customer::setWebUser);
        customerRepository.save(customer);
        model.addAttribute("message", "Customer saved successfully!");
        return "success";
    }
}