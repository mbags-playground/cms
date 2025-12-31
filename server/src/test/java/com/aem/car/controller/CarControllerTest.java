package com.aem.car.controller;

import com.aem.car.model.Car;
import com.aem.car.service.CarService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class CarControllerTest {

    // Manual Stub for CarService to avoid Mockito/ByteBuddy issues on JDK 25
    static class StubCarService extends CarService {
        public StubCarService() {
            super(null);
        }

        @Override
        public Car createCar(String brand, String model, int year) {
            Car car = new Car();
            car.setId(1L);
            car.setBrand(brand);
            car.setModel(model);
            car.setYear(year);
            return car;
        }

        @Override
        public List<Car> getAllCars() {
            Car car1 = new Car(); car1.setId(1L); car1.setBrand("A");
            Car car2 = new Car(); car2.setId(2L); car2.setBrand("B");
            return List.of(car1, car2);
        }
    }

    @Test
    void testCreateCar() throws Exception {
        CarService manualMockService = new StubCarService();
        CarController controller = new CarController(manualMockService);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        mockMvc.perform(post("/api/cars")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"brand\":\"Tesla\", \"model\":\"Model Y\", \"year\":2023}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.brand").value("Tesla"));
    }

    @Test
    void testListCars() throws Exception {
        CarService manualMockService = new StubCarService();
        CarController controller = new CarController(manualMockService);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        mockMvc.perform(get("/api/cars"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
