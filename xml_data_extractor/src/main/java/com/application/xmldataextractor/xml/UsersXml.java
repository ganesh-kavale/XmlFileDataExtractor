package com.application.xmldataextractor.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name = "users")
@XmlAccessorType(XmlAccessType.FIELD)
public class UsersXml {

    @XmlElement(name = "user")
    private List<UserXml> user;

    public List<UserXml> getUser() {
        return user;
    }

    public void setUser(List<UserXml> user) {
        this.user = user;
    }

}
