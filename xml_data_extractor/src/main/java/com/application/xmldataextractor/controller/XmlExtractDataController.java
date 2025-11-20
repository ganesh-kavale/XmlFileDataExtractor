package com.application.xmldataextractor.controller;


import com.application.xmldataextractor.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class XmlExtractDataController {

    @Autowired
    public CustomerService customerService;


    @GetMapping("/test")
    public void getAPICall(){

        customerService.setXMLDataToTable();


    }

}
