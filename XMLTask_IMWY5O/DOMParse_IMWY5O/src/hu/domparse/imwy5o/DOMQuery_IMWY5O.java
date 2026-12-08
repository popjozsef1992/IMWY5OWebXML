package hu.domparse.imwy5o;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class DOMQuery_IMWY5O {
    public static void main(String[] args) {

        try {

            // XML dokumentum beolvasása
            File xmlFile = new File("IMWY5O_XML.xml");

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();

            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList cpuLista = doc.getElementsByTagName("CPU");

            // 1. lekérdezés: AMD processzorok

            System.out.println("\n1. AMD processzorok");
            System.out.println("============================");

            for (int i = 0; i < cpuLista.getLength(); i++) {

                Element cpu = (Element) cpuLista.item(i);

                String gyarto = cpu.getElementsByTagName("gyarto")
                        .item(0).getTextContent();

                if (gyarto.equals("AMD")) {

                    System.out.println("Modell: "
                            + cpu.getElementsByTagName("model")
                            .item(0).getTextContent());

                    System.out.println("Gyártó: " + gyarto);

                    System.out.println("Foglalat: "
                            + cpu.getElementsByTagName("foglalat_tipus")
                            .item(0).getTextContent());

                    System.out.println("Magok száma: "
                            + cpu.getElementsByTagName("magok_szama")
                            .item(0).getTextContent());

                    System.out.println("Órajel: "
                            + cpu.getElementsByTagName("orajel_ghz")
                            .item(0).getTextContent() + " GHz");

                    System.out.println("Azonosító: "
                            + cpu.getAttribute("cpu_id"));

                    System.out.println("----------------------------");
                }
            }

            // 2. lekérdezés: Legalább 32 GB-os memóriák

            System.out.println("\n2. Legalább 32 GB-os memóriák");
            System.out.println("============================");

            NodeList memoriaLista = doc.getElementsByTagName("Memória");

            for (int i = 0; i < memoriaLista.getLength(); i++) {

                Element memoria = (Element) memoriaLista.item(i);

                int kapacitas = Integer.parseInt(
                        memoria.getElementsByTagName("kapacitas")
                                .item(0).getTextContent());

                if (kapacitas >= 32) {

                    System.out.println("Gyártó: "
                            + memoria.getElementsByTagName("gyarto")
                            .item(0).getTextContent());

                    System.out.println("Kapacitás: " + kapacitas + " GB");

                    System.out.println("Foglalat: "
                            + memoria.getElementsByTagName("foglalat_tipus")
                            .item(0).getTextContent());

                    System.out.println("Órajel: "
                            + memoria.getElementsByTagName("orajel")
                            .item(0).getTextContent() + " MHz");

                    System.out.println("Azonosító: "
                            + memoria.getAttribute("mem_id"));

                    System.out.println("----------------------------");
                }
            }

            // A C001 processzor modelljének és foglalatának keresése

            String cpuModel = "";
            String cpuFoglalat = "";

            for (int i = 0; i < cpuLista.getLength(); i++) {

                Element cpu = (Element) cpuLista.item(i);

                if (cpu.getAttribute("cpu_id").equals("C001")) {

                    cpuModel = cpu.getElementsByTagName("model")
                            .item(0).getTextContent();

                    cpuFoglalat = cpu.getElementsByTagName("foglalat_tipus")
                            .item(0).getTextContent();

                    break;
                }
            }

            if (cpuModel.isEmpty()) {

                System.out.println("A processzor nem található!");
                return;
            }

            // 3. lekérdezés: Processzor teszteredményei

            System.out.println("\n3. " + cpuModel + " teszteredményei");
            System.out.println("============================");

            NodeList tesztLista = doc.getElementsByTagName("CPUteszt");

            for (int i = 0; i < tesztLista.getLength(); i++) {

                Element teszt = (Element) tesztLista.item(i);

                if (teszt.getAttribute("cpu_id").equals("C001")) {

                    System.out.println("Processzor: " + cpuModel);

                    System.out.println("Teszt neve: "
                            + teszt.getElementsByTagName("teszt_nev")
                            .item(0).getTextContent());

                    System.out.println("Eredmény: "
                            + teszt.getElementsByTagName("eredmeny")
                            .item(0).getTextContent());

                    // Összetett dátum lekérése
                    String ev = teszt.getElementsByTagName("ev")
                            .item(0).getTextContent();

                    String honap = teszt.getElementsByTagName("honap")
                            .item(0).getTextContent();

                    String nap = teszt.getElementsByTagName("nap")
                            .item(0).getTextContent();

                    System.out.println("Dátum: "
                            + ev + "." + honap + "." + nap + ".");

                    System.out.println("Teszt azonosító: "
                            + teszt.getAttribute("teszt_id"));

                    System.out.println("----------------------------");
                }
            }

            // 4. lekérdezés: Foglalat alapján illeszkedő alaplapok

            System.out.println("\n4. " + cpuModel
                    + " processzorhoz illeszkedő alaplapok");

            System.out.println("============================");

            NodeList alaplapLista = doc.getElementsByTagName("Alaplap");

            for (int i = 0; i < alaplapLista.getLength(); i++) {

                Element alaplap = (Element) alaplapLista.item(i);

                String alaplapFoglalat =
                        alaplap.getElementsByTagName("cpu_foglalat")
                                .item(0).getTextContent();

                if (cpuFoglalat.equals(alaplapFoglalat)) {

                    System.out.println("Modell: "
                            + alaplap.getElementsByTagName("model")
                            .item(0).getTextContent());

                    System.out.println("Gyártó: "
                            + alaplap.getElementsByTagName("gyarto")
                            .item(0).getTextContent());

                    System.out.println("CPU foglalat: "
                            + alaplapFoglalat);

                    System.out.println("Memória foglalat: "
                            + alaplap.getElementsByTagName("memoria_foglalat")
                            .item(0).getTextContent());

                    System.out.println("Háttértár csatlakozó: "
                            + alaplap.getElementsByTagName("hattertar_csatlakozo")
                            .item(0).getTextContent());

                    System.out.println("Azonosító: "
                            + alaplap.getAttribute("alaplap_id"));

                    System.out.println("----------------------------");
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
