package ru.group.lab3;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.group.lab3.dto.CarCreateDTO;
import ru.group.lab3.entity.Car;
import ru.group.lab3.entity.Owner;
import ru.group.lab3.repository.CarRepository;
import ru.group.lab3.repository.OwnerRepository;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CarServiceTest {
    @Mock private CarRepository carRepository;
    @Mock private OwnerRepository ownerRepository;
    @InjectMocks private CarService carService;
    private Owner owner;
    private Car car;

    @BeforeEach
    void setUp() {
        owner = new Owner();
        owner.setId(5L);
        owner.setSurname("Иванов");
        car = new Car();
        car.setId(10L);
        car.setBrand("Toyota");
        car.setPlateNumber("А123АА");
        car.setPassportNumber("ТС123456");
        owner.addCar(car);
    }

    @Test
    @DisplayName("Получение существующего автомобиля по ID")
    void getCarById_shouldReturnCar() {
        when(carRepository.findById(10L)).thenReturn(Optional.of(car));

        Car result = carService.getCarById(10L);

        assertNotNull(result);
        assertAll(() -> assertEquals(10L, result.getId()),
                () -> assertEquals("Toyota", result.getBrand()),
                () -> assertEquals("А123АА", result.getPlateNumber()));
    }

    @Test
    @DisplayName("Ошибка при получении отсутствующего автомобиля")
    void getCarById_shouldThrowWhenCarNotFound() {

        when(carRepository.findById(7L)).thenReturn(Optional.empty());

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> carService.getCarById(7L));
        assertTrue(exception.getMessage().contains("7"));
    }

    @Test
    @DisplayName("Получение списка автомобилей")
    void getAllCars_shouldReturnCars() {

        Car secondCar = new Car();
        secondCar.setBrand("BMW");
        when(carRepository.findAll()).thenReturn(List.of(car, secondCar));

        List<Car> result = carService.getAllCars();

        assertEquals(2, result.size());
        assertAll(() -> assertEquals("Toyota", result.get(0).getBrand()),
                () -> assertEquals("BMW", result.get(1).getBrand()));
    }

    @Test
    @DisplayName("Пустой список, если автомобилей нет")
    void getAllCars_shouldReturnEmptyList() {

        when(carRepository.findAll()).thenReturn(List.of());

        List<Car> result = carService.getAllCars();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Создание автомобиля сохраняет его в репозитории")
    void createCar_shouldSaveCar() {
        // Arrange
        CarCreateDTO dto = createDto();
        when(ownerRepository.findById(5L)).thenReturn(Optional.of(owner));
        when(carRepository.save(any(Car.class))).thenAnswer(invocation -> invocation.getArgument(0));
        // Act
        Car result = carService.createCar(dto);
        // Assert
        assertNotNull(result);
        assertEquals("Toyota", result.getBrand());
        assertSame(owner, result.getOwner());
        verify(carRepository, times(1)).save(any(Car.class));
    }

    @Test
    @DisplayName("Нельзя создать автомобиль для отсутствующего владельца")
    void createCar_shouldThrowWhenOwnerNotFound() {
        // Arrange
        CarCreateDTO dto = createDto();
        when(ownerRepository.findById(5L)).thenReturn(Optional.empty());
        // Act и Assert
        assertThrows(EntityNotFoundException.class, () -> carService.createCar(dto));
        verify(carRepository, never()).save(any(Car.class));
    }

    @Test
    @DisplayName("Удаление существующего автомобиля")
    void deleteCar_shouldDeleteCar() {
        // Arrange
        when(carRepository.findById(10L)).thenReturn(Optional.of(car));
        // Act
        carService.deleteCar(10L);
        // Assert
        verify(carRepository, times(1)).delete(car);
    }

    @Test
    @DisplayName("Нельзя удалить отсутствующий автомобиль")
    void deleteCar_shouldNotDeleteWhenCarNotFound() {
        // Arrange
        when(carRepository.findById(99L)).thenReturn(Optional.empty());
        // Act и Assert
        assertThrows(EntityNotFoundException.class, () -> carService.deleteCar(99L));
        verify(carRepository, never()).delete(any(Car.class));
    }

    private CarCreateDTO createDto() {
        CarCreateDTO dto = new CarCreateDTO();
        dto.setBrand("Toyota");
        dto.setPlateNumber("А123АА");
        dto.setPassportNumber("ТС123456");
        dto.setOwnerId(5L);
        return dto;
    }
}
