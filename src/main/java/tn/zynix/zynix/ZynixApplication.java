package tn.zynix.zynix;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ZynixApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZynixApplication.class, args);
    }

}
