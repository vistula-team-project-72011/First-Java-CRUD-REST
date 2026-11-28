package pl.edu.vistula.firstjavacrudrest;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FirstJavaCrudRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(FirstJavaCrudRestApplication.class, args);
    }

    @Bean
    CommandLineRunner initCustomers(CustomerRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Customer("Anna", "Kowalska", "anna.kowalska@example.com"));
                repository.save(new Customer("Jan", "Nowak", "jan.nowak@example.com"));
            }
        };
    }
}