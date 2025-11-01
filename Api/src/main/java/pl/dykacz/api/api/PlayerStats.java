package pl.dykacz.api.api;

public class PlayerStats {
    public enum Rank{
        PLAYER("gracz"),
        VIP(),
        VIP_PLUS,
        SPONSOR;

        private final String name;

        Rank(){
            this.name = this.name().toLowerCase();
        }

        Rank(String name){
            this.name = name;
        }

        private String getName(String name){
            if(Math.random() < 0.5){
                return name.toLowerCase();
            }
            return name.toUpperCase();
        }

        private String getName(){
            double r = Math.random();

            if(r < 0.33){
                return getName(name);
            }
            else if(r < 0.66){
                return getName(name());
            }

            if(this == VIP_PLUS) return getName("v");
            return getName(name().split("")[0]);
        }

        @Override
        public String toString() {
            double random = Math.random();
            if(random < 0.25){
                return ordinal()+"";
            }

            return getName();
        }

        public static Rank getRank(){
            if(Math.random() < 0.5){
                return Rank.PLAYER;
            }
            if(Math.random() < 0.5){
                return Rank.VIP;
            }
            if(Math.random() < 0.5){
                return Rank.VIP_PLUS;
            }
            return Rank.SPONSOR;
        }
    }
}
