package IMWY5O;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.FileWriter;

import java.nio.charset.StandardCharsets;



public class JSONWrite {
    public static void main(String args[]) {
        try {
            JSONParser parser = new JSONParser();
            JSONArray outputArray = new JSONArray();

            JSONObject jsonObject = (JSONObject) parser.parse(
                    new FileReader("orarend_IMWY5O.json", StandardCharsets.UTF_8));

            JSONObject orarend = (JSONObject) jsonObject.get("orarend");
            JSONArray oraArray = (JSONArray) orarend.get("ora");

            System.out.println("IMWY5O Órarend 2026 tavasz\n");

            for (Object obj : oraArray) {
                JSONObject ora = (JSONObject) obj;

                System.out.println("Tárgy:" + ora.get("targy"));

                JSONObject idopont = (JSONObject) ora.get("idopont");

                System.out.println("Időpont:");
                System.out.println("Nap:" + idopont.get("nap"));
                System.out.println("Tól:" + idopont.get("tol"));
                System.out.println("Ig:" + idopont.get("ig"));
                System.out.println("Helyszin:" + ora.get("helyszin"));

                System.out.println();
                System.out.println();
                System.out.println();

                outputArray.add(ora);
            }

            JSONObject newJsonObject = new JSONObject();
            newJsonObject.put("orarend", new JSONObject());

            ((JSONObject) newJsonObject.get("orarend"))
                    .put("ora", outputArray);

            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            String formattedJson = gson.toJson(newJsonObject);

            System.out.println("Formázott JSON:\n");
            System.out.println(formattedJson);

            try (FileWriter fileWriter = new FileWriter(
                    "orarend_IMWY5O.json", StandardCharsets.UTF_8)) {

                fileWriter.write(formattedJson);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
