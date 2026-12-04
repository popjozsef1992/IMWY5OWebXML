package hu.domparse.imwy5o;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class IMWY5ODOMModify {

    public static void main(String[] args) {
        String xmlPath = "IMWY5O_XML.xml";


        try {
            // DOM parser példányosítása és az XML dokumentum beolvasása
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File(xmlPath));
            doc.getDocumentElement().normalize();

            Element root = doc.getDocumentElement();

            //  Meglévő elem szövegtartalmának átírása (CPU órajel)

            System.out.println(" CPU orajel_ghz ertekenek modositasa ");
            String celCpuId = "cpu1";
            String ujOrajel = "4.6";
            NodeList cpus = root.getElementsByTagName("CPU");
            for (int i = 0; i < cpus.getLength(); i++) {
                Element cpu = (Element) cpus.item(i);
                if (celCpuId.equals(cpu.getAttribute("id"))) {
                    Element orajelElem = (Element) cpu.getElementsByTagName("orajel_ghz").item(0);
                    String regiOrajel = orajelElem.getTextContent().trim();
                    orajelElem.setTextContent(ujOrajel);
                    System.out.println("  CPU [" + celCpuId + "] orajel_ghz: " + regiOrajel + " -> " + ujOrajel);
                }
            }
            System.out.println();

            // Attribútum értékének módosítása (CPUhuto cpu_id)

            System.out.println("CPUhuto cpu_id attributumanak modositasa ");
            String celHutoId = "huto1";
            String ujHutoCpuId = "cpu2";
            NodeList hutok = root.getElementsByTagName("CPUhuto");
            for (int i = 0; i < hutok.getLength(); i++) {
                Element huto = (Element) hutok.item(i);
                if (celHutoId.equals(huto.getAttribute("id"))) {
                    String regiCpuId = huto.getAttribute("cpu_id");
                    huto.setAttribute("cpu_id", ujHutoCpuId);
                    System.out.println("  CPUhuto [" + celHutoId + "] cpu_id: " + regiCpuId + " -> " + ujHutoCpuId);
                }
            }
            System.out.println();

            // Új CPUTeszt elem létrehozása és hozzáadása

            System.out.println(" Uj CPUTeszt elem beszurasa:");
            Element ujTeszt = doc.createElement("CPUTeszt");
            ujTeszt.setAttribute("id", "teszt_uj_1");
            ujTeszt.setAttribute("cpu_id", "cpu1");

            Element tesztNevElem = doc.createElement("teszt_nev");
            tesztNevElem.setTextContent("Cinebench R24 Multi");
            ujTeszt.appendChild(tesztNevElem);

            Element eredmenyElem = doc.createElement("eredmeny");
            eredmenyElem.setTextContent("1180");
            ujTeszt.appendChild(eredmenyElem);

            root.appendChild(ujTeszt);
            System.out.println("  Uj CPUTeszt beszurva: id=teszt_uj_1, cpu_id=cpu1, teszt_nev=Cinebench R24 Multi, eredmeny=1180");
            System.out.println();


            //Meglévő CPUTeszt elem törlése azonosító alapján

            System.out.println(" Meglevo CPUTeszt elem torlese ");
            String torlendoTesztId = "teszt2";
            NodeList tesztek = root.getElementsByTagName("CPUTeszt");
            for (int i = 0; i < tesztek.getLength(); i++) {
                Element teszt = (Element) tesztek.item(i);
                if (torlendoTesztId.equals(teszt.getAttribute("id"))) {
                    Node parent = teszt.getParentNode();
                    parent.removeChild(teszt);
                    System.out.println("  Torolve a(z) '" + torlendoTesztId + "' azonositoju CPUTeszt elem.");
                    break;
                }
            }
            System.out.println();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

