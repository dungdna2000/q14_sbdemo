package uit.csbu112.sbdemo;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CoffeeService {
    private DrinkRepository drinkRepository;

    public CoffeeService(DrinkRepository drinkRepository) {
        this.drinkRepository = drinkRepository;
    }
    
    public List<Drink> getAllDrinks() {
        return drinkRepository.findAll();
    } 

    public void addDrink(Drink drink) {
        drinkRepository.save(drink);
    }
}
