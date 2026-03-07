package com.tec.restaurant.controller;

import com.tec.restaurant.model.Resturant;
import com.tec.restaurant.service.ResturantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ResturantController {

    @Autowired
    private ResturantService resturantService;
@GetMapping("/")
 public String viewHomePage(Model model){

     model.addAttribute("ListResturants",resturantService .getAllResturants());
     return "index";

 }







}
