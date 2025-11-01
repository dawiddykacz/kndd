package pl.dykacz.api.api;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Random;

@ToString
@Getter
@Setter
public class PlayerResponse {
    private String playerName;
    private String id;
    private String i;

    private double exp;
    private double experience;
    private String experienceS;
    private String expS;
    private int level;

    private double nextExp;
    private double nextExperience;

    private String rank;
    private PlayerStats.Rank rang;

    public PlayerResponse(String name,double exp,int lvl){
        buildExp(new Random().nextInt(10)+exp);
        calculateNextExp(lvl);

        this.level = lvl;
        buildRank();
        buildName(name);
    }

    public void buildRank(){
        if(Math.random() < 0.25){
            this.rang = PlayerStats.Rank.getRank();
            return;
        }

        this.rank = PlayerStats.Rank.getRank().toString();
    }

    private void calculateNextExp(int level) {
        double nextExp = level * 100;

        if(Math.random() < 0.5){
            this.nextExp = nextExp;
            return;
        }
        this.nextExperience = nextExp;
    }

    private void buildName(String name){
        double d = Math.random();
        if(d < 0.25){
            this.playerName = name;
            return;
        }
        if(d < 0.5){
            this.id = name;
            return;
        }
        if(d < 0.75){
            this.i = name;
            return;
        }
        if(Math.random() < 0.5){
            this.playerName = "dmsdmfdmfmgmfgkm"+Math.random();
        }
        if(Math.random() < 0.5){
            this.id = "dssdgfvgbf%sisid%"+Math.random();
        }
        this.i = name;
    }

    private void buildExp(double exp){
        if(Math.random() < 0.25){
            this.exp = exp;
            return;
        }
        if(Math.random() < 0.5){
            this.expS = replExp(exp);
            return;
        }
        if(Math.random() < 0.75){
            this.experienceS = replExp(exp);
            return;
        }

        this.experience = exp;
    }

    private String replExp(double expD){
        String exp = expD+"";
        if(Math.random() < 0.5){
            exp = exp.replace(".", ",");
        }
        if(Math.random() < 0.5){
            exp = "E:"+exp;
        }

        return exp;
    }
}
