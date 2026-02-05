package org.example.test.program.karat;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class VehicleJourneysCount {

    public static void main(String[] args){


        String logFile = "src/main/java/org/example/test/program/karat/VehicleJourneysCount.txt"; // Your log file path
        Map<String, Integer> completedJourneys = new HashMap<>();
        Set<String> inTransit = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(logFile))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] parts  = line.split(",");
                if(parts.length<2)
                    continue;

                String vehicleId = parts[0].trim();
                String action = parts[1].trim().toUpperCase();

                if(action.equals("ENTRY")){
                    inTransit.add(vehicleId);
                } else if (action.equals("EXIT")) {
                    if (inTransit.contains(vehicleId)) {
                        completedJourneys.put(vehicleId,completedJourneys.getOrDefault(vehicleId,0)+1);
                        inTransit.remove(vehicleId);
                    }
                }


            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        completedJourneys.forEach((key,value)->System.out.println(key+" - "+value));

    }


}
