import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Practicum2 {

    public static void main(String[] args) throws IOException {
        Map<String, Integer> frequencyMap = new HashMap<>();
        FileReader reader = new FileReader("src\\result.txt");
        BufferedReader br = new BufferedReader(reader);

        while(br.ready()){
            String vote = br.readLine();
            if(frequencyMap.containsKey(vote)){
                frequencyMap.put(vote,frequencyMap.get(vote) + 1);
            }
            else{
                frequencyMap.put(vote,1);
            }

        }
        for(Map.Entry i : frequencyMap.entrySet()){
            System.out.println(i.getKey() + ": " + i.getValue());
        }
        br.close();
        reader.close();
    }
}