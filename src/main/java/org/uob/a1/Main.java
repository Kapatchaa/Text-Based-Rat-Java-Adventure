package org.uob.a1;
import java.util.Scanner;
import org.uob.a1.gameobjects.*;
import org.uob.a1.parser.*;
public class Main {

// find . -type d -name ".ipynb_checkpoints" -exec rm -rf {} +
// mvn test
// mvn exec:java

    // Milestone one Finished Project - If this line is not here then it is an outdated version

    public static void main(String[] args) {
        Map map = new Map();
        Draw draw = new Draw();
        Parser parser = new Parser();

        String result = "look";
        String parseValue = parser.parse(map, result);
        
        while (map.isRunning()){
            Scanner input = new Scanner(System.in);
            System.out.print("Input Command:    ");
            result = input.nextLine();
            
            
            parseValue = parser.parse(map, result);
            System.out.println(parseValue);
        }
    }
}
