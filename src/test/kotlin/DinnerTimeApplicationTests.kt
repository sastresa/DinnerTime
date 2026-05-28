package org.sastresa

import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.Test

@SpringBootTest(
    properties = [
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration",
    ],
)
class DinnerTimeApplicationTests {
    @Test
    fun contextLoads() {
    }
}