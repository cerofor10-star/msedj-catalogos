package mx.gob.imss.edj.catalogos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class CatalogosApplication {

    public static final String ZONA_HORARIA = "America/Mexico_City";

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone(ZONA_HORARIA));
        SpringApplication.run(CatalogosApplication.class, args);
    }
}
