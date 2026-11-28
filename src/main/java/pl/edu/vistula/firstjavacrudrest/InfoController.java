package pl.edu.vistula.firstjavacrudrest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class InfoController {

    public record AppInfoResponse(
            String studentId,
            String applicationName,
            String version
    ) {}

    @GetMapping("/info")
    public AppInfoResponse getInfo(
            @Value("${app.student-id:72011}") String studentId,
            @Value("${spring.application.name:First-Java-CRUD-REST}") String applicationName,
            @Value("${app.version:0.0.1-SNAPSHOT}") String version) {
        return new AppInfoResponse(studentId, applicationName, version);
    }
}