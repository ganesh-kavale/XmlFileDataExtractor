package com.application.xmldataextractor.xml;

import com.application.xmldataextractor.model.Customer;
import com.application.xmldataextractor.model.User;
import com.application.xmldataextractor.repository.CustomerRepository;
import com.application.xmldataextractor.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;

@Service
public class XmlLoaderServiceForMultipleTables {

    private final CustomerRepository repository;

    private final UserRepository userRepository;


    public XmlLoaderServiceForMultipleTables(CustomerRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void loadFromXmlOnStartup() {
        try {
            loadAndSave("multiple_tables.xml");
        } catch (Exception e) {
            // Log or handle
            System.err.println("Failed to load XML on startup: " + e.getMessage());
        }
    }

    // Main method to load any resource path in classpath
    public void loadAndSave(String resourcePath) throws Exception {
        ClassPathResource resource = new ClassPathResource(resourcePath);
        if (!resource.exists()) {
            System.out.println("Resource not found: " + resourcePath);
            return;
        }

        try (InputStream is = resource.getInputStream()) {
            JAXBContext jc = JAXBContext.newInstance(DataXml.class);
            Unmarshaller unmarshaller = jc.createUnmarshaller();
            DataXml dataXml = (DataXml) unmarshaller.unmarshal(is);
            List<CustomerXml> list = dataXml.getCustomers().getCustomer();
            List<UserXml> listOfUsers = dataXml.getUsers().getUser();

            if (list == null || list.isEmpty()) {
                System.out.println("No customers found in XML.");

            }

            if (listOfUsers == null || listOfUsers.isEmpty()) {
                System.out.println("No User found in XML.");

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


            for (UserXml cx : listOfUsers) {
                // if id missing, you may want to generate or skip
                if (cx.getId() == null) {
                    System.out.println("Skipping customer with null id: " + cx.getName());
                    continue;
                }
                User entity = new User(cx.getId(), cx.getName(), cx.getEmail());
                userRepository.save(entity);
            }



        }
    }
}
