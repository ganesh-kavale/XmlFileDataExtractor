package com.application.xmldataextractor.xml;

import com.application.xmldataextractor.model.Customer;
import com.application.xmldataextractor.repository.CustomerRepository;
import jakarta.annotation.PostConstruct;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;

@Service
public class XmlLoaderServiceForCustomer1Table {

    private final CustomerRepository repository;

    public XmlLoaderServiceForCustomer1Table(CustomerRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void loadFromXmlOnStartup() {
        try {
            loadAndSave("customers1table.xml");
        } catch (Exception e) {
            // Log or handle
            System.err.println("Failed to load XML on startup: " + e.getMessage());
        }
    }

    public void loadAndSave(String resourcePath) throws Exception {
        ClassPathResource resource = new ClassPathResource(resourcePath);
        if (!resource.exists()) {
            System.out.println("Resource not found: " + resourcePath);
            return;
        }

        try (InputStream is = resource.getInputStream()) {
            JAXBContext jc = JAXBContext.newInstance(CustomersXml.class);
            Unmarshaller unmarshaller = jc.createUnmarshaller();
            CustomersXml customersXml = (CustomersXml) unmarshaller.unmarshal(is);
            List<CustomerXml> list = customersXml.getCustomer();
            if (list == null || list.isEmpty()) {
                System.out.println("No customers found in XML.");
                return;
            }

            for (CustomerXml cx : list) {
                // if id missing, you may want to generate or skip
                if (cx.getId() == null) {
                    System.out.println("Skipping customer with null id: " + cx.getName());
                    continue;
                }
                Customer entity = new Customer(cx.getId(), cx.getName(), cx.getEmail());
                repository.save(entity);
            }
            System.out.println("Loaded " + list.size() + " customers from " + resourcePath);
        }
    }
}
