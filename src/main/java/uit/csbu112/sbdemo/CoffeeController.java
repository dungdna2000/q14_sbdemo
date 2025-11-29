package uit.csbu112.sbdemo;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class CoffeeController {

    private CoffeeService coffeeService;

    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    @GetMapping("drinks")
    public List<Drink> getDrinks() {
        return coffeeService.getAllDrinks();
    }   
}
