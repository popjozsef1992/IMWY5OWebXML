package IMWY5O;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.nio.charset.StandardCharsets;

public class jsonRead {
    public static void main(String[] args) {

        try (FileReader reader = new FileReader(
                "orarend_IMWY5O.json", StandardCharsets.UTF_8)) {

            JSONParser jsonParser = new JSONParser();
            JSONObject jsonObject = (JSONObject) jsonParser.parse(reader);

            JSONObject root = (JSONObject) jsonObject.get("orarend");
            JSONArray orarend = (JSONArray) root.get("ora");

            System.out.println("IMWY5O Órarend 2026 tavasz\n");

            for (int i = 0; i < orarend.size(); i++) {

                JSONObject ora = (JSONObject) orarend.get(i);
                JSONObject time = (JSONObject) ora.get("idopont");

                System.out.println("Szak: " + ora.get("szak"));

                System.out.println("Tárgy: " +
                        ora.getOrDefault("targy", "Nincs megadva"));

                System.out.println("Időpont: " +
                        time.getOrDefault("nap", "Nincs megadva") + " " +
                        time.get("tol") + "-" + time.get("ig"));

                System.out.println("Helyszín: " + ora.get("helyszin"));
                System.out.println("Oktató: " + ora.get("oktato"));

                System.out.println();
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
