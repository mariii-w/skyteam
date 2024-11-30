package hochschule.model;

public class Altitude{
        private int altitude;
        private Token rerollToken;
    
        Altitude(){
            altitude=6000;
            rerollToken=new Token("reroll", 1);
        }
    
        public void adjustAltitude(int currentRoundNumber){
            if(currentRoundNumber == 5){
                altitude-=1000;
                rerollToken.setQuantity(rerollToken.getQuantity()+1);
            }
            else{
                altitude-=1000;
            }
        }

        public int getAltitudeValue(){
            return altitude;
        }
        
        public void setAltitude(int altitude){
            this.altitude = altitude;
        }

        public Token getRerollToken(){
            return rerollToken;
        }
}