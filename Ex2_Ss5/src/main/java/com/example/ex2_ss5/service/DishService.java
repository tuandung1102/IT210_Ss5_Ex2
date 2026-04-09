package com.example.ex2_ss5.service;

import com.example.ex2_ss5.common.Dish;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {
    public List<Dish> getMockDishes() {
        List<Dish> list = new ArrayList<>();

        list.add(new Dish(1, "Phở Bò Hà Nội", 55000, true));
        list.add(new Dish(2, "Bún Đậu Mắm Tôm", 45000, false));
        list.add(new Dish(3, "Cơm Tấm Sườn Bì", 60000, true));
        list.add(new Dish(4, "Trà Chanh", 15000, false));

        return list;
    }
}