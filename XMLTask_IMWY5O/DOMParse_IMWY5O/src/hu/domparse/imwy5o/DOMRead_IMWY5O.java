package hu.domparse.imwy5o;

import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class DOMRead_IMWY5O {
    public static void main(String[] args) {

        try {

            // XML dokumentum beolvasása
            File xmlFile = new File("IMWY5O_XML.xml");

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();

            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            Element root = doc.getDocumentElement();

            StringBuilder output = new StringBuilder();

            output.append("PC ALKATRÉSZEK ADATAI\n");
            output.append("============================\n");

            NodeList nodes = root.getChildNodes();
            NodeList cpuLista = doc.getElementsByTagName("CPU");

            // XML elemek feldolgozása
            for (int i = 0; i < nodes.getLength(); i++) {

                if (nodes.item(i).getNodeType() == Node.ELEMENT_NODE) {

                    Element elem = (Element) nodes.item(i);

                    String nev = elem.getTagName();

                    // Modellnév lekérése
                    if (elem.getElementsByTagName("model").getLength() > 0) {

                        nev = elem.getElementsByTagName("model")
                                .item(0).getTextContent();

                    } else if (elem.getTagName().equals("CPUteszt")
                            || elem.getTagName().equals("CPUhűtő")) {

                        // Kapcsolódó processzor modellnevének keresése
                        String cpuModel = "Ismeretlen processzor";

                        for (int j = 0; j < cpuLista.getLength(); j++) {

                            Element cpu = (Element) cpuLista.item(j);

                            if (cpu.getAttribute("cpu_id")
                                    .equals(elem.getAttribute("cpu_id"))) {

                                cpuModel = cpu.getElementsByTagName("model")
                                        .item(0).getTextContent();

                                break;
                            }
                        }

                        if (elem.getTagName().equals("CPUteszt")) {

                            nev = cpuModel + " - "
                                    + elem.getElementsByTagName("teszt_nev")
                                    .item(0).getTextContent();

                        } else {

                            nev = elem.getElementsByTagName("tipus")
                                    .item(0).getTextContent()
                                    + " - " + cpuModel;
                        }

                    } else if (elem.getElementsByTagName("gyarto")
                            .getLength() > 0) {

                        nev = elem.getElementsByTagName("gyarto")
                                .item(0).getTextContent();

                        if (elem.getElementsByTagName("kapacitas")
                                .getLength() > 0) {

                            nev += " " + elem.getElementsByTagName("kapacitas")
                                    .item(0).getTextContent() + " GB";
                        }
                    }

                    // Blokk fejlécének kiírása
                    output.append("\n----------------------------\n");
                    output.append(elem.getTagName())
                            .append(" - ").append(nev).append("\n");
                    output.append("----------------------------\n");

                    NodeList children = elem.getChildNodes();

                    // Gyermekelemek feldolgozása
                    for (int j = 0; j < children.getLength(); j++) {

                        if (children.item(j).getNodeType()
                                == Node.ELEMENT_NODE) {

                            Element child = (Element) children.item(j);

                            // Összetett dátum feldolgozása
                            if (child.getTagName()
                                    .equals("tesztelesi_datum")) {

                                String ev = child.getElementsByTagName("ev")
                                        .item(0).getTextContent();

                                String honap = child.getElementsByTagName("honap")
                                        .item(0).getTextContent();

                                String nap = child.getElementsByTagName("nap")
                                        .item(0).getTextContent();

                                output.append("Tesztelési dátum: ")
                                        .append(ev).append(".")
                                        .append(honap).append(".")
                                        .append(nap).append(".\n");

                            } else {

                                output.append(child.getTagName())
                                        .append(": ")
                                        .append(child.getTextContent())
                                        .append("\n");
                            }
                        }
                    }

                    // Azonosítók kiírása a blokk végén
                    NamedNodeMap attributes = elem.getAttributes();

                    for (int j = 0; j < attributes.getLength(); j++) {

                        Node attribute = attributes.item(j);

                        output.append(attribute.getNodeName())
                                .append(": ")
                                .append(attribute.getNodeValue())
                                .append("\n");
                    }
                }
            }

            // Konzolos megjelenítés
            System.out.println(output);

            // Adatok mentése szöveges fájlba
            try (PrintWriter writer = new PrintWriter(
                    "DOMReadIMWY5O.txt", "UTF-8")) {

                writer.print(output);
            }

            System.out.println("A fájl mentése sikeres!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
