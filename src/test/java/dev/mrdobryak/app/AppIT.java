package dev.mrdobryak.app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest //Поднять контекст приложение
@Testcontainers //Включить поддержку тестконтейнер в джиюнит
public class AppIT {
    @Container //этим полем управляет тестконтейнер
    @ServiceConnection // адрес контейнера для спринга
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17-alpine");

    @Test
    public void contextLoads(){
        System.out.println("sdsd");
    }
}
