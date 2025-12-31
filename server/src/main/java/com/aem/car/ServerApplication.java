package com.aem.car;

import com.aem.car.service.CarService;
import com.aem.car.servlet.FuelStatsServlet;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServerApplication.class, args);
    }

    @Bean
    public ServletRegistrationBean<FuelStatsServlet> fuelStatsServlet(CarService carService) {
        ServletRegistrationBean<FuelStatsServlet> bean = new ServletRegistrationBean<>(
                new FuelStatsServlet(carService), "/servlet/fuel-stats");
        bean.setLoadOnStartup(1);
        return bean;
    }
}
