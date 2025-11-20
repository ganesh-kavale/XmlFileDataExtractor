package com.application.xmldataextractor.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name = "customers")
@XmlAccessorType(XmlAccessType.FIELD)
public class CustomersXml {

    @XmlElement(name = "customer")
    private List<CustomerXml> customer;

    public List<CustomerXml> getCustomer() { return customer; }
    public void setCustomer(List<CustomerXml> customer) { this.customer = customer; }
}
