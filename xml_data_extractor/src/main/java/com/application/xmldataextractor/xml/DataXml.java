package com.application.xmldataextractor.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "data")
@XmlAccessorType(XmlAccessType.FIELD)
public class DataXml {

    @XmlElement(name = "customers")
    private CustomersXml customers;

    @XmlElement(name = "users")
    private UsersXml users;

    public CustomersXml getCustomers() { return customers; }
    public void setCustomers(CustomersXml customers) { this.customers = customers; }

    public UsersXml getUsers() { return users; }
    public void setUsers(UsersXml users) { this.users = users; }
}
