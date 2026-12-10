package imwy5o;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class DomQueryIMWY5O {
    public static void main(String[] args) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(new File("VendeglatasIMWY5O.xml"));
        doc.getDocumentElement().normalize();
        System.out.println("\nSzakközépiskolai végzettségű szakácsok:");
        NodeList szakacsLista = doc.getElementsByTagName("szakacs");
        for (int i = 0; i < szakacsLista.getLength(); i++) {
            Element elem = (Element) szakacsLista.item(i);
            NodeList ertekek = elem.getElementsByTagName("vegzettseg");
            for (int j = 0; j < ertekek.getLength(); j++) {
                if (ertekek.item(j).getTextContent().trim().equalsIgnoreCase("Szakközépiskola")) {
                    System.out.println(elem.getAttribute("szkod") + ": " +
                            elem.getElementsByTagName("nev").item(0).getTextContent());
                    break;
                }
            }
        }
        System.out.println("\nÖtcsillagos éttermek:");
        NodeList etteremLista = doc.getElementsByTagName("etterem");
        for (int i = 0; i < etteremLista.getLength(); i++) {
            Element elem = (Element) etteremLista.item(i);
            NodeList ertekek = elem.getElementsByTagName("csillag");
            for (int j = 0; j < ertekek.getLength(); j++) {
                if (ertekek.item(j).getTextContent().trim().equalsIgnoreCase("5")) {
                    System.out.println(elem.getAttribute("ekod") + ": " +
                            elem.getElementsByTagName("nev").item(0).getTextContent());
                    break;
                }
            }
        }
        System.out.println("\nDélutánra beosztott gyakornokok:");
        NodeList gyakornokLista = doc.getElementsByTagName("gyakornok");
        for (int i = 0; i < gyakornokLista.getLength(); i++) {
            Element elem = (Element) gyakornokLista.item(i);
            NodeList ertekek = elem.getElementsByTagName("muszak");
            for (int j = 0; j < ertekek.getLength(); j++) {
                if (ertekek.item(j).getTextContent().trim().equalsIgnoreCase("Délután")) {
                    System.out.println(elem.getAttribute("gykod") + ": " +
                            elem.getElementsByTagName("nev").item(0).getTextContent());
                    break;
                }
            }
        }

    }
}
