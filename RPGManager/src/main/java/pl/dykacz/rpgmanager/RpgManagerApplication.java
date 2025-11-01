package pl.dykacz.rpgmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import pl.dykacz.rpgmanager.api.Connector;

@SpringBootApplication
public class RpgManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RpgManagerApplication.class, args);
    }

}
