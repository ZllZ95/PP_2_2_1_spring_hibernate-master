package hiber.dao;

import hiber.model.Car;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
public class CarDaoImp implements CarDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    @Override
    public void add(Car car) {
        sessionFactory.getCurrentSession().save(car);
    }

    @Transactional
    @Override
    public List<Car> listCars() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Car")
                .list();
    }
}
