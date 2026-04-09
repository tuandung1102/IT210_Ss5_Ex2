package com.example.ex2_ss5.controller;

import com.example.ex2_ss5.common.Dish;
import com.example.ex2_ss5.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
@RequestMapping("/bai2")
public class DishController {

    @Autowired
    private DishService dishService;

    @GetMapping("/dishes")
    public String showDishList(Model model) {
        List<Dish> dishes = dishService.getMockDishes();

        model.addAttribute("dishes", dishes);


        return "dish-list";
    }
}