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
            // XML beolvasasa
            DocumentBuilderFactory dbf =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder db = dbf.newDocumentBuilder();
            Document dom = db.parse(new File("IMWY5O_XML.xml"));

            dom.getDocumentElement().normalize();

            // Hatmagos processzorok
            System.out.println("Hatmagos processzorok:");

            NodeList cpu = dom.getElementsByTagName("CPU");

            for (int i = 0; i < cpu.getLength(); i++) {
                Element elem = (Element) cpu.item(i);

                int mag = Integer.parseInt(elem.getElementsByTagName("magok_szama")
                        .item(0).getTextContent());

                if (mag == 6) {
                    System.out.println(elem.getElementsByTagName("model")
                            .item(0).getTextContent());
                }
            }

            // 2600 RPM feletti hutok
            System.out.println("\nAzok a hűtők amelyek motorjának a fordulat száma nagyobb, mint 2600 RPM:");

            NodeList huto = dom.getElementsByTagName("CPU_huto");

            for (int i = 0; i < huto.getLength(); i++) {
                Element elem = (Element) huto.item(i);

                int rpm = Integer.parseInt(elem.getElementsByTagName("rpm")
                        .item(0).getTextContent());

                if (rpm > 2600) {
                    System.out.println(elem.getElementsByTagName("tipus")
                            .item(0).getTextContent() + " " + rpm + " RPM");
                }
            }

            // 10000 pont feletti tesztek
            System.out.println("\n10000 pont feletti tesztek:");

            NodeList teszt = dom.getElementsByTagName("CPU_Teszt");

            for (int i = 0; i < teszt.getLength(); i++) {
                Element elem = (Element) teszt.item(i);

                int eredmeny = Integer.parseInt(elem.getElementsByTagName("eredmeny")
                        .item(0).getTextContent());

                if (eredmeny > 10000) {
                    System.out.println(elem.getElementsByTagName("teszt_nev")
                            .item(0).getTextContent() + " " + eredmeny);
                }
            }

            // 8 GB-nal nagyobb memoriak
            System.out.println("\n8 GB-nal nagyobb memoriak:");

            NodeList memoria = dom.getElementsByTagName("Memoria");

            for (int i = 0; i < memoria.getLength(); i++) {
                Element elem = (Element) memoria.item(i);

                int kapacitas = Integer.parseInt(elem.getElementsByTagName("kapacitas")
                        .item(0).getTextContent());

                if (kapacitas > 8) {
                    System.out.println(elem.getElementsByTagName("gyarto")
                            .item(0).getTextContent() + " " + kapacitas + " GB");
                }
            }

            // Legalabb 1000 GB-os hattertarak
            System.out.println("\nLegalabb 1000 GB-os hattertarak:");

            NodeList hattertar = dom.getElementsByTagName("Hattertar");

            for (int i = 0; i < hattertar.getLength(); i++) {
                Element elem = (Element) hattertar.item(i);

                int kapacitas = Integer.parseInt(elem.getElementsByTagName("kapacitas")
                        .item(0).getTextContent());

                if (kapacitas >= 1000) {
                    System.out.println(elem.getElementsByTagName("gyarto")
                            .item(0).getTextContent() + " " + kapacitas + " GB");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
