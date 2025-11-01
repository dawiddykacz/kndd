package pl.dykacz.rpgmanager.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.dykacz.rpgmanager.api.PlayerDTO;

import java.util.HashMap;

@RestController
@RequestMapping("v1/addexp")
public class ExpController {
    private static final HashMap<String,Double> expMap = new HashMap<>();
    private static final HashMap<String,Integer> lvlMap = new HashMap<>();
    private static final HashMap<String,String> rankMap = new HashMap<>();

    @GetMapping
    public ResponseEntity<PlayerDTO> addExp(String username, double exp) {
        String rank = rankMap.getOrDefault(username,"player");

        double multiplier = switch (rank) {
            case "vip" -> 1.5;
            case "vip+" -> 1.75;
            case "sponsor" -> 2;
            default -> 1;
        };

        int lvl = lvlMap.getOrDefault(username,1);
        double nextExp = 100*lvl;

        exp = expMap.getOrDefault(username,0.) + exp*multiplier;

        while (exp > nextExp){
            exp = exp - nextExp;
            lvl++;
            nextExp = 100*lvl;

        }

        expMap.put(username,exp);
        lvlMap.put(username,lvl);

        return ResponseEntity.ok(new PlayerDTO(username,lvl,exp,nextExp,rank));
    }
}
