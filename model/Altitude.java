package model;

public class Altitude{
        private int altitude;
        private Token rerollToken;
    
        Altitude(){
            altitude=6000;
        }
    
        public void adjustAltitude(int currentRoundNumber){
            if(currentRoundNumber==2){
                rerollToken=new Token("reroll", 1);
                altitude-=1000;
            }
            else{
                altitude-=1000;
            }
        }

        public int getAltitude(){
            return altitude;
        }
        
        public void setAltitude(int altitude){
            this.altitude=altitude;
        }
}