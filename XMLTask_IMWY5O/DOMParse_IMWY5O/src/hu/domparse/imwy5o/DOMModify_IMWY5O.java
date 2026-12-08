package hu.domparse.imwy5o;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class DOMModify_IMWY5O {
    public static void main(String[] args) {

        try {

            // XML dokumentum beolvasása
            File xmlFile = new File("IMWY5O_XML.xml");

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();

            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            System.out.println("PC ALKATRÉSZEK MÓDOSÍTÁSA");
            System.out.println("============================");

            NodeList cpuLista = doc.getElementsByTagName("CPU");

            // 1. módosítás: Processzor órajele

            System.out.println("\n1. Processzor órajelének módosítása");
            System.out.println("============================");

            for (int i = 0; i < cpuLista.getLength(); i++) {

                Element cpu = (Element) cpuLista.item(i);

                if (cpu.getAttribute("cpu_id").equals("C001")) {

                    String model = cpu.getElementsByTagName("model")
                            .item(0).getTextContent();

                    Element orajel = (Element) cpu
                            .getElementsByTagName("orajel_ghz").item(0);

                    System.out.println("Modell: " + model);

                    System.out.println("Régi órajel: "
                            + orajel.getTextContent() + " GHz");

                    // Új órajel beállítása
                    orajel.setTextContent("3.9");

                    System.out.println("Új órajel: "
                            + orajel.getTextContent() + " GHz");

                    System.out.println("Azonosító: "
                            + cpu.getAttribute("cpu_id"));

                    break;
                }
            }

            // 2. módosítás: Memória kapacitása

            System.out.println("\n2. Memória kapacitásának módosítása");
            System.out.println("============================");

            NodeList memoriaLista = doc.getElementsByTagName("Memória");

            for (int i = 0; i < memoriaLista.getLength(); i++) {

                Element memoria = (Element) memoriaLista.item(i);

                if (memoria.getAttribute("mem_id").equals("M001")) {

                    String gyarto = memoria.getElementsByTagName("gyarto")
                            .item(0).getTextContent();

                    String tipus = memoria.getElementsByTagName("foglalat_tipus")
                            .item(0).getTextContent();

                    Element kapacitas = (Element) memoria
                            .getElementsByTagName("kapacitas").item(0);

                    System.out.println("Memória: " + gyarto + " " + tipus);

                    System.out.println("Régi kapacitás: "
                            + kapacitas.getTextContent() + " GB");

                    // Új kapacitás beállítása
                    kapacitas.setTextContent("32");

                    System.out.println("Új kapacitás: "
                            + kapacitas.getTextContent() + " GB");

                    System.out.println("Azonosító: "
                            + memoria.getAttribute("mem_id"));

                    break;
                }
            }

            // 3. módosítás: CPUhűtő fordulatszáma

            System.out.println("\n3. CPUhűtő fordulatszámának módosítása");
            System.out.println("============================");

            NodeList hutoLista = doc.getElementsByTagName("CPUhűtő");

            for (int i = 0; i < hutoLista.getLength(); i++) {

                Element huto = (Element) hutoLista.item(i);

                if (huto.getAttribute("cpu_huto_id").equals("CH002")) {

                    String tipus = huto.getElementsByTagName("tipus")
                            .item(0).getTextContent();

                    String cpuModel = "Ismeretlen processzor";

                    // Kapcsolódó processzor modelljének keresése
                    for (int j = 0; j < cpuLista.getLength(); j++) {

                        Element cpu = (Element) cpuLista.item(j);

                        if (cpu.getAttribute("cpu_id")
                                .equals(huto.getAttribute("cpu_id"))) {

                            cpuModel = cpu.getElementsByTagName("model")
                                    .item(0).getTextContent();

                            break;
                        }
                    }

                    Element rpm = (Element) huto
                            .getElementsByTagName("rpm").item(0);

                    System.out.println("Hűtő: " + tipus);
                    System.out.println("Processzor: " + cpuModel);

                    System.out.println("Régi fordulatszám: "
                            + rpm.getTextContent() + " RPM");

                    // Új fordulatszám beállítása
                    rpm.setTextContent("3200");

                    System.out.println("Új fordulatszám: "
                            + rpm.getTextContent() + " RPM");

                    System.out.println("Azonosító: "
                            + huto.getAttribute("cpu_huto_id"));

                    break;
                }
            }

            // 4. módosítás: Processzor teszteredménye

            System.out.println("\n4. CPU teszteredményének módosítása");
            System.out.println("============================");

            NodeList tesztLista = doc.getElementsByTagName("CPUteszt");

            for (int i = 0; i < tesztLista.getLength(); i++) {

                Element teszt = (Element) tesztLista.item(i);

                if (teszt.getAttribute("teszt_id").equals("T001")) {

                    String cpuModel = "Ismeretlen processzor";

                    // Kapcsolódó processzor modelljének keresése
                    for (int j = 0; j < cpuLista.getLength(); j++) {

                        Element cpu = (Element) cpuLista.item(j);

                        if (cpu.getAttribute("cpu_id")
                                .equals(teszt.getAttribute("cpu_id"))) {

                            cpuModel = cpu.getElementsByTagName("model")
                                    .item(0).getTextContent();

                            break;
                        }
                    }

                    String tesztNev = teszt.getElementsByTagName("teszt_nev")
                            .item(0).getTextContent();

                    Element eredmeny = (Element) teszt
                            .getElementsByTagName("eredmeny").item(0);

                    System.out.println("Processzor: " + cpuModel);
                    System.out.println("Teszt neve: " + tesztNev);

                    System.out.println("Régi eredmény: "
                            + eredmeny.getTextContent());

                    // Új teszteredmény beállítása
                    eredmeny.setTextContent("12500");

                    System.out.println("Új eredmény: "
                            + eredmeny.getTextContent());

                    System.out.println("Azonosító: "
                            + teszt.getAttribute("teszt_id"));

                    break;
                }
            }

            // Módosított XML dokumentum mentése
            TransformerFactory transformerFactory =
                    TransformerFactory.newInstance();

            Transformer transformer =
                    transformerFactory.newTransformer();

            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");

            DOMSource source = new DOMSource(doc);

            StreamResult result = new StreamResult(
                    new File("XMLModifyIMWY5O.xml"));

            transformer.transform(source, result);

            System.out.println("\nA módosítások mentése sikeres!");
            System.out.println("Fájl: XMLModifyIMWY5O.xml");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
