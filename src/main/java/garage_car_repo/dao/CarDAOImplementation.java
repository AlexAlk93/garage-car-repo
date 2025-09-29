package garage_car_repo.dao;

import garage_car_repo.entity.Car;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CarDAOImplementation implements CarDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void saveCar(Car car) {
        entityManager.persist(car);
    }

    @Override
    @Transactional
    public void saveCars(List<Car> cars) {
        for (Car car : cars) {
            entityManager.persist(car);
        }
    }
}