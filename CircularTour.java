/* Given a set of petrol pumps with petrol and distance to the next pump, determine the starting 
point for completing a circular tour.
Hint: Use a queue to simulate the tour, keeping track of surplus petrol at each pump.
 */

import java.util.*;
public class CircularTour {
    public static void main(String[] args) {

        int petrol[]  = {6, 3, 7};
        int dist[]    = {4, 6, 3};

        int n = petrol.length;
        int start = 0;     
        int balance = 0;    
        int deficit = 0;  

        for (int i = 0; i < n; i++) {
            balance += petrol[i] - dist[i];
            if (balance < 0) {
                deficit += balance;   
                start = i + 1;        
                balance = 0;         
            }
        }

        if (balance + deficit >= 0) {
            System.out.println("Start from pump: " + start);
        } else {
            System.out.println("No possible start point");
        }
    }
}

    

