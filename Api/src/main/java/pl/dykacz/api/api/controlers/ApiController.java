package pl.dykacz.api.api.controlers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.dykacz.api.api.PlayerResponse;

@RestController()
@RequestMapping("stats")
public class ApiController {
    @GetMapping
    public ResponseEntity<PlayerResponse> getStats(@RequestParam String name, @RequestParam int level, @RequestParam double exp) {
        if(Math.random() < 0.1) {
            throw new RuntimeException("Server error");
        }
        if(Math.random() < 0.1) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        return ResponseEntity.ok(new PlayerResponse(name,exp,level));
    }
}
