package org.sastresa

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DinnerTimeApplication {
    fun main(args: Array<String>) {
        runApplication<DinnerTimeApplication>(*args)
    }

}