import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class IMWY5ODOMQuery {
    public static void main() {
        String xmlPath = "IMWY5O_XML.xml";

        try {
            // DOM parser példányosítása és az XML dokumentum beolvasása
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File(xmlPath));
            doc.getDocumentElement().normalize();

            Element root = doc.getDocumentElement();

            //A legalább 8 magos procik listázása
            System.out.println("A legalább 8 magos processzorok listázása");
            int minMagok = 8;
            NodeList cpus = root.getElementsByTagName("CPU");
            for (int i = 0; i < cpus.getLength(); i++) {
                Element cpu = (Element) cpus.item(i);
                String magokStr = cpu.getElementsByTagName("magok_szama").item(0).getTextContent().trim();
                int magok = Integer.parseInt(magokStr);

                if (magok >= minMagok) {
                    String id = cpu.getAttribute("id");
                    String gyarto = cpu.getElementsByTagName("gyarto").item(0).getTextContent().trim();
                    String foglalat = cpu.getElementsByTagName("foglalat_tipus").item(0).getTextContent().trim();
                    String orajel = cpu.getElementsByTagName("orajel_ghz").item(0).getTextContent().trim();

                    System.out.println("  CPU [" + id + "] - " + gyarto + " (" + foglalat + "), " + magok + " mag, " + orajel + " GHz");
                }
            }
            System.out.println();

            // Az adott cpu_id-hoz tartozó teszt kiírása
            String keresettCpuId = "cpu1";
            System.out.println("= A(z) '" + keresettCpuId + "' azonositoju CPU tesztjei:");
            NodeList tesztek = root.getElementsByTagName("CPUTeszt");

            for (int i = 0; i < tesztek.getLength(); i++) {
                Element teszt = (Element) tesztek.item(i);
                String cpuIdAttr = teszt.getAttribute("cpu_id");

                if (keresettCpuId.equals(cpuIdAttr)) {
                    String tesztId = teszt.getAttribute("id");
                    String tesztNev = teszt.getElementsByTagName("teszt_nev").item(0).getTextContent().trim();
                    String eredmeny = teszt.getElementsByTagName("eredmeny").item(0).getTextContent().trim();
                    System.out.println("" + tesztId + ": " + tesztNev + " -> eredmeny: " + eredmeny);
                }
            }
            System.out.println();

            //Az adott CPU-hoz csomagolt cpu hűtő
            System.out.println("" + keresettCpuId + "' azonositoju CPU hutoje:");
            NodeList hutok = root.getElementsByTagName("CPUhuto");
            for (int i = 0; i < hutok.getLength(); i++) {
                Element huto = (Element) hutok.item(i);
                String cpuIdAttr = huto.getAttribute("cpu_id");

                if (keresettCpuId.equals(cpuIdAttr)) {
                    String hutoId = huto.getAttribute("id");
                    String gyarto = huto.getElementsByTagName("gyarto").item(0).getTextContent().trim();
                    String tipus = huto.getElementsByTagName("tipus").item(0).getTextContent().trim();
                    String rpm = huto.getElementsByTagName("rpm").item(0).getTextContent().trim();

                    System.out.println("  Huto [" + hutoId + "] - " + gyarto + " (" + tipus + "), max fordulat: " + rpm + " RPM");
                }
            }
            System.out.println();


            // Adott alaplap_id-val kompatibilis CPU-k (N:M kapcsolat)

            String keresettAlaplapId = "alaplap1";
            System.out.println(" A(z) '" + keresettAlaplapId + " alaplappal kompatibilis CPU-k :");
            NodeList kompCpuLista = root.getElementsByTagName("Kompatibilis_CPU");
            for (int i = 0; i < kompCpuLista.getLength(); i++) {
                Element komp = (Element) kompCpuLista.item(i);
                String alaplapIdAttr = komp.getAttribute("alaplap_id");

                if (keresettAlaplapId.equals(alaplapIdAttr)) {
                    String kompCpuId = komp.getAttribute("cpu_id");

                    // Alaplap-CPU kompatibilitás keresése
                    for (int j = 0; j < cpus.getLength(); j++) {
                        Element cpu = (Element) cpus.item(j);
                        if (kompCpuId.equals(cpu.getAttribute("id"))) {
                            String gyarto = cpu.getElementsByTagName("gyarto").item(0).getTextContent().trim();
                            String foglalat = cpu.getElementsByTagName("foglalat_tipus").item(0).getTextContent().trim();
                            System.out.println("  Kompatibilis CPU  - " + gyarto + " (" + foglalat + ")");
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("" + e.getMessage());
        }
    }
}
