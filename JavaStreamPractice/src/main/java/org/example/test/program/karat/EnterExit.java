package org.example.test.program.karat;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EnterExit {

    public static void main(String[] args){


        String[][] logs = {{"Sarah", "john", "Sarah", "Mike", "Abdul", "Sarah"},
                            {"enter", "exit", "enter", "enter", "enter", "exit"}};


        findName(logs);

    }

    public static void findName(String[][] logs){

        HashMap<String, List<String>> hm = new HashMap<>();

        Set<String> inside = new HashSet<>();
        Set<String> exitWithoutEnter = new HashSet<>();
        Set<String> enteredWithoutExit = new HashSet<>();

           for(int i=0;i<logs[0].length;i++){
                   String user = logs[0][i];
                   String action = logs[1][i];

                   if(action.equals("enter")){

                       if(inside.contains(user)){ //enter without exit
                           enteredWithoutExit.add(user);
                       }else{
                           inside.add(user);
                       }

                   }else if(action.equals("exit")){
                       if(inside.contains(user)){
                           inside.remove(user);
                       }else{
                           exitWithoutEnter.add(user);
                       }
                   }

           }

        // Anyone left in the set at the end failed to exit
        enteredWithoutExit.addAll(inside);
        System.out.println("Entered without exit: " + enteredWithoutExit);
        System.out.println("Exit without enter: " + exitWithoutEnter);

    }


}
