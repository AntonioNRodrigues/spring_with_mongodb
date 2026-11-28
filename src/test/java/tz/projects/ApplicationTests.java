package tz.projects;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "logging.level.org.mongodb.driver.cluster=OFF")
class ApplicationTests {

    @Test
    void contextLoads() {
    }
}
