package uit.csbu112.sbdemo;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;


@RestController
public class CoffeeController {

    private CoffeeService coffeeService;

    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    @GetMapping("drinks")
    public ResponseEntity<List<Drink>> getDrinks(
        @RequestHeader("User") String user, 
        @RequestHeader("Password") String password) {

        if (user.equals("teo") && password.equals("4321")) {
            return ResponseEntity.ok(coffeeService.getAllDrinks());
        }

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
    }

    @PostMapping("drinks/add")
    public String addDrink(@RequestBody String entity) {
        coffeeService.addDrink(new Drink(6,"Salt coffee",30000));
        return "Ok";
    }
    
}
