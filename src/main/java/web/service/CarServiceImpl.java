package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarServiceImpl implements CarService {

    @Override
    public List<Car> carList(Integer count) {
        List<Car> carList; {
            carList = new ArrayList<>();
            carList.add(new Car("Mersedes", "G63", 223));
            carList.add(new Car("Lada", "Niva", 279));
            carList.add(new Car("BMW", "M5", 589));
            carList.add(new Car("KIA", "K5", 119));
            carList.add(new Car("Zeekr", "001", 778));
        }
        return carList.stream().limit(count).collect(Collectors.toList());
    }
}
