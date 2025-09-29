package garage_car_repo;

import garage_car_repo.dao.CarDAO;
import garage_car_repo.entity.Car;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class GarageCarRepoApplication implements CommandLineRunner {

    private final CarDAO carDAO;

    public GarageCarRepoApplication(CarDAO carDAO) {
        this.carDAO = carDAO;
    }

    public static void main(String[] args) {
        SpringApplication.run(GarageCarRepoApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(CarDAO carDAO) {
        return args -> {
            createCar(carDAO);
        };
    }

    private void createCar(CarDAO carDAO) {
        System.out.println("=== Salvăm o singură mașină ===");
        Car car1 = new Car("Dacia", "Logan", 2018, 6500);
        carDAO.saveCar(car1);
    }

    @Override
    public void run(String... args) {
        System.out.println("=== Salvăm o singură mașină ===");
        Car car1 = new Car("Dacia", "Logan", 2018, 6500);
        carDAO.saveCar(car1);

        System.out.println("=== Salvăm 3 mașini ===");
        Car car2 = new Car("BMW", "X5", 2020, 45000);
        Car car3 = new Car("Audi", "A4", 2019, 27000);
        Car car4 = new Car("Toyota", "Corolla", 2021, 21000);

        carDAO.saveCars(Arrays.asList(car2, car3, car4));

    }
}