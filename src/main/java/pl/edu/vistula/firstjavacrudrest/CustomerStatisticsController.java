package pl.edu.vistula.firstjavacrudrest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Statistics endpoint – contributed by student 73799 through a Pull Request.
 *
 * GET /api/customers/statistics
 * {"totalCustomers": 5, "contributorStudentId": "73799"}
 *
 * The total is counted in the database on every request (SELECT COUNT(*)), it is not hardcoded.
 * "/api/customers/statistics" is a fixed path, so Spring matches it before "/api/customers/{id}".
 */
@RestController
public class CustomerStatisticsController {

    private static final String CONTRIBUTOR_STUDENT_ID = "73799";

    private final CustomerRepository customerRepository;

    public CustomerStatisticsController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public record CustomerStatisticsResponse(long totalCustomers, String contributorStudentId) {}

    @GetMapping("/api/customers/statistics")
    public CustomerStatisticsResponse getStatistics() {
        return new CustomerStatisticsResponse(customerRepository.count(), CONTRIBUTOR_STUDENT_ID);
    }
}
