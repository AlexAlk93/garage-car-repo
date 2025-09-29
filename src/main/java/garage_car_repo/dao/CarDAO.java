package garage_car_repo.dao;

import garage_car_repo.entity.Car;
import java.util.List;

public interface CarDAO {
    void saveCar(Car car);
    void saveCars(List<Car> cars);
}