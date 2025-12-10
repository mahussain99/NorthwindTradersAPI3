package com.pluralsight.NorthwindTradersAPI3.controllers;

import com.pluralsight.NorthwindTradersAPI3.dao.interfaces.ICategoryDAO;
import com.pluralsight.NorthwindTradersAPI3.models.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
    public class CategoriesController {

    private final ICategoryDAO categoryDAO;

@Autowired
    public CategoriesController(ICategoryDAO categoryDAO) {
        this.categoryDAO = categoryDAO;
    }

        @RequestMapping(path = "/categories", method = RequestMethod.GET)
        public List<Category> getAllCatergories() {
            return categoryDAO.getAllCatergory();
        }
        @RequestMapping(path = "/categories/{categoryId}", method = RequestMethod.GET)
        public Category getCategoriesById(@PathVariable int categoryId){
                    return categoryDAO.getById(categoryId);

                }


    }

