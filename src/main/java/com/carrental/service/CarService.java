package com.carrental.service;

import com.carrental.dto.CarRequest;
import com.carrental.dto.CarResponse;
import com.carrental.entity.Car;
import com.carrental.entity.UserRole;
import com.carrental.exception.BadRequestException;
import com.carrental.exception.ResourceNotFoundException;
import com.carrental.repository.CarRepository;
import com.carrental.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private final UserRepository userRepository; // Added to check user roles

    /**
     * Helper method to verify if the user is an ADMIN.
     */
    private void validateAdmin(Long requesterId) {
        var user = userRepository.findById(requesterId)
                .orElseThrow(() -> new ResourceNotFoundException("User", requesterId));

        if (user.getRole() != UserRole.ADMIN) {
            throw new BadRequestException("Access Denied: Only administrators can perform this action.");
        }
    }

    public CarResponse addCar(Long adminId, CarRequest request) {
        validateAdmin(adminId); // Admin check

        if (carRepository.existsByRegistrationNumber(request.getRegistrationNumber())) {
            throw new BadRequestException("Car with registration number '" + request.getRegistrationNumber() + "' already exists");
        }

        Car car = Car.builder()
                .brand(request.getBrand())
                .model(request.getModel())
                .year(request.getYear())
                .pricePerDay(request.getPricePerDay())
                .availability(request.getAvailability() != null ? request.getAvailability() : true)
                .registrationNumber(request.getRegistrationNumber())
                .build();

        return mapToResponse(carRepository.save(car));
    }

    public CarResponse updateCar(Long adminId, Long id, CarRequest request) {
        validateAdmin(adminId); // Admin check

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car", id));

        if (!car.getRegistrationNumber().equals(request.getRegistrationNumber())
                && carRepository.existsByRegistrationNumber(request.getRegistrationNumber())) {
            throw new BadRequestException("Car with registration number '" + request.getRegistrationNumber() + "' already exists");
        }

        car.setBrand(request.getBrand());
        car.setModel(request.getModel());
        car.setYear(request.getYear());
        car.setPricePerDay(request.getPricePerDay());
        car.setAvailability(request.getAvailability() != null ? request.getAvailability() : car.getAvailability());
        car.setRegistrationNumber(request.getRegistrationNumber());

        return mapToResponse(carRepository.save(car));
    }

    public void deleteCar(Long adminId, Long id) {
        validateAdmin(adminId); // Admin check

        if (!carRepository.existsById(id)) {
            throw new ResourceNotFoundException("Car", id);
        }
        carRepository.deleteById(id);
    }

    public CarResponse updateAvailability(Long adminId, Long id, boolean availability) {
        validateAdmin(adminId); // Admin check

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car", id));
        car.setAvailability(availability);
        return mapToResponse(carRepository.save(car));
    }

    // --- Standard Read Operations (No Admin Check Needed) ---

    public CarResponse getCarById(Long id) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car", id));
        return mapToResponse(car);
    }

    public List<CarResponse> getAllCars() {
        return carRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<CarResponse> getAvailableCars() {
        return carRepository.findByAvailabilityTrue()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<CarResponse> searchCars(String keyword) {
        return carRepository.findByBrandContainingIgnoreCaseOrModelContainingIgnoreCase(keyword, keyword)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private CarResponse mapToResponse(Car car) {
        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .model(car.getModel())
                .year(car.getYear())
                .pricePerDay(car.getPricePerDay())
                .availability(car.getAvailability())
                .registrationNumber(car.getRegistrationNumber())
                .build();
    }
}