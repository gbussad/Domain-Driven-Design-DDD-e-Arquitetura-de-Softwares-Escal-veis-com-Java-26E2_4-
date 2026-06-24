package br.infnet.transporte;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.kafka.listener.auto-startup=false",
        "petfriends.kafka.admin.enabled=false"
})
class TransporteApplicationTests {

    @Test
    void contextLoads() {
    }

}
