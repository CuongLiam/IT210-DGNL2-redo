package com.example.controller;

import com.example.model.Customer;
import com.example.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping
    public String list(
            @RequestParam(required = false)
            String keyword,
            Model model
    ) {

        model.addAttribute(
                "customers",
                customerService.search(keyword)
        );

        model.addAttribute("keyword", keyword);

        return "customer-list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {

        model.addAttribute(
                "customer",
                new Customer()
        );

        return "customer-form";
    }

    @PostMapping("/save")
    public String save(
            @Valid
            @ModelAttribute Customer customer,
            BindingResult result
    ) {

        if (customerService.existsByEmail(customer.getEmail())) {
            result.rejectValue(
                    "email",
                    "error.customer",
                    "Email đã tồn tại"
            );
        }

        if (result.hasErrors()) {
            return "customer-form";
        }

        customerService.save(customer);

        return "redirect:/customers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Long id,
            Model model
    ) {

        model.addAttribute(
                "customer",
                customerService.findById(id)
        );

        return "customer-form";
    }

    @PostMapping("/update")
    public String update(
            @Valid
            @ModelAttribute Customer customer,
            BindingResult result
    ) {

        if (customerService.existsByEmailAndNotId(
                customer.getEmail(),
                customer.getId()
        )) {

            result.rejectValue(
                    "email",
                    "error.customer",
                    "Email đã tồn tại"
            );
        }

        if (result.hasErrors()) {
            return "customer-form";
        }

        customerService.update(customer);

        return "redirect:/customers";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        customerService.delete(id);

        return "redirect:/customers";
    }
}