package com.example.Day1_Revision;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class day1R {

    @GetMapping("/")
    public String HomePage(){
        return "Welcome";
    }

    @GetMapping("/checkout")
    public String checkoutPage(){
        return "THis is the checkout page";
    }

    @GetMapping("/payment")
    public String PaymentPage(){
        return "This is the Payment page";
    }


}
