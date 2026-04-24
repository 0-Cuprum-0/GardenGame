package garden;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Soil {
    List<String> statesPossible = new ArrayList<String>(List.of("DEAD", "BAD", "FINE","NORMAL","GREAT"));
    int stateGrade;
    String state;
    int waterMax;
    int waterCurrent;
    int mineralsMax;
    int mineralsCurrent;

    Soil(){
        Random r = new Random();
        int startingState = r.nextInt(6)+ 5;//max = 10; min = 5;
        if(startingState == 5 || startingState == 6){
            state = "FINE";
        }if(startingState == 7 || startingState == 8){
            state = "NORMAL";
        }if(startingState == 9 || startingState == 10){
            state = "GREAT";
        }
        int waterMax = r.nextInt(6)+ 5;//max = 10; min = 5;
        waterCurrent = waterMax;
        int mineralsMax = r.nextInt(6)+ 5;//max = 10; min = 5;
        mineralsCurrent = mineralsMax;




    }

  
    
}
