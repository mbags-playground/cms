package com.aem.car.servlet;

import com.aem.car.model.Car;
import com.aem.car.service.CarService;
import com.aem.car.service.CarService.FuelStats;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

/**
 * Manual Servlet implementation for retrieving fuel statistics.
 * Mapped to /servlet/fuel-stats.
 */
public class FuelStatsServlet extends HttpServlet {

    /** Service for business logic operations. */
    private final CarService carService;
    
    /** JSON mapper for response serialization. */
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Constructor for dependency injection.
     * @param carService the car service
     */
    public FuelStatsServlet(CarService carService) {
        this.carService = carService;
    }

    /**
     * Handles HTTP GET requests.
     * Expects a 'carId' query parameter.
     *
     * @param req the HttpServletRequest
     * @param resp the HttpServletResponse
     * @throws ServletException if a servlet error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String carIdParam = req.getParameter("carId");

        if (carIdParam == null || carIdParam.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing carId parameter");
            return;
        }

        try {
            Long carId = Long.parseLong(carIdParam);
            Optional<Car> car = carService.getCar(carId);

            if (car.isPresent()) {
                FuelStats stats = carService.calculateStats(car.get());
                
                resp.setContentType("application/json");
                resp.setStatus(HttpServletResponse.SC_OK);
                objectMapper.writeValue(resp.getWriter(), stats);
            } else {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Car not found");
            }

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid carId format");
        }
    }
}
