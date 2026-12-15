
package com.hcl.hospital;

import com.hcl.hospital.config.HospitalProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@ConfigurationPropertiesScan
public class HospitalServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner displayHospitalProperties(HospitalProperties properties) {
        return args -> {
            System.out.println("Hospital Name: " + properties.getName());
            System.out.println("Hospital City: " + properties.getCity());
            System.out.println("Maximum Appointments: " + properties.getMaxAppointments());
        };
    }
}
