package com.tec.restaurant.service;


import com.tec.restaurant.model.Resturant;
import com.tec.restaurant.repository.ResturantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResturantService {


    @Autowired
    private ResturantRepository resturantRepository;


    public List<Resturant> getAllResturants() {
        return resturantRepository.findAll();
    }

    public Resturant getResturantById(Integer id) {
        return  resturantRepository.findById(id).orElse(null);
    }

    public void deleteResturantById(Integer id) {
        resturantRepository.deleteById(id);

    }

    public void saveResturant(Resturant resturant) {
        resturantRepository.save(resturant);
    }



}
