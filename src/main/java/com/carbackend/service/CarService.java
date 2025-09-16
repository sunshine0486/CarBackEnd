package com.carbackend.service;

import com.carbackend.domain.Car;
import com.carbackend.domain.repository.CarRepository;
import com.carbackend.dto.CarDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;

@Service
@RequiredArgsConstructor
@Transactional
public class CarService
{
    private final CarRepository carRepository;

    public List<CarDto> findAll()
    {
        List<CarDto> carDtos = new ArrayList<>();
        for(Car car: carRepository.findAll())
        {
            CarDto carDto = CarDto.builder()
                    .id(car.getId())
                    .brand(car.getBrand())
                    .model(car.getModel())
                    .color(car.getColor())
                    .registrationNumber(car.getRegistrationNumber())
                    .modelYear(car.getModelYear())
                    .price(car.getPrice())
                    .build();
            carDtos.add(carDto);
        }
        return carDtos;
    }

    public CarDto addCar(CarDto carDto)
    {
        Car car = Car.builder()
                     .brand(carDto.getBrand())
                     .model(carDto.getModel())
                     .color(carDto.getColor())
                     .modelYear(carDto.getModelYear())
                     .registrationNumber(carDto.getRegistrationNumber())
                     .price(carDto.getPrice())
                     .build();
        Car savedCar = carRepository.save(car);
        carDto.setId(savedCar.getId());
        return carDto;
    }

    public CarDto updateCar(CarDto carDto)
    {
        //id를 영속성컨텍스트로 끌고와서 더티체킹
        Car car = carRepository.findById(carDto.getId())
                .orElseThrow(EntityNotFoundException::new);
        // 영속성 컨텍스트로 끌고온거의 필드값 변경
        car.updateCar(carDto);
        return  carDto;
    }

    public Long deleteCar(Long carId)
    {
        carRepository.deleteById(carId);
        return carId;
    }
}
