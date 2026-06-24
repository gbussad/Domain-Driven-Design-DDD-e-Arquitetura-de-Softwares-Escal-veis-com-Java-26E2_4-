package br.infnet.almoxarifado;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.kafka.listener.auto-startup=false",
        "petfriends.kafka.admin.enabled=false"
})
class AlmoxarifadoApplicationTests {

    @Test
    void contextLoads() {
    }

}
