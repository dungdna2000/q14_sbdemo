package uit.csbu112.sbdemo;

import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    private static Map<String,String> users = Map.of(
        "teo","4321",
        "ti","1234"
    );

    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    private String MY_SECRET = "SUPERSECRET";

    @PostMapping("login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        if (users.get(request.username).equals(request.password)) {
            try {
                String tokenSt = CipherHelper.encrypt(request.username, MY_SECRET);
                return ResponseEntity.ok(new LoginResponse(tokenSt));
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
            }
        }
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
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

    @PostMapping("odrders/add")
    public String addOrder(@RequestBody String entity) {
        return "Order added";
    }

    
    @PostMapping("odrders/update")
    public String updateOrder(@RequestBody String entity) {
        return "Order updated";
    }

}
