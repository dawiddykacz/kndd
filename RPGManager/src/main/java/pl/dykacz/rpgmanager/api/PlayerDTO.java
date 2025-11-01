package pl.dykacz.rpgmanager.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PlayerDTO {
    private String name;
    private int level;
    private double experience;
    private double nextLevelExperience;
    private String rank;
}
