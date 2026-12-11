package hu.domparse.imwy5o;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;


public class DOMRead_IMWY5O {
    public static void main(String[] args) {

        try {
            // XML beolvasasa
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document dom = db.parse(new File("IMWY5O_XML.xml"));

            Node root = dom.getDocumentElement();
            String szoveg = root.getNodeName() + "\n";
            NodeList lista = root.getChildNodes();

            // Elemek bejarasa
            for (int i = 0; i < lista.getLength(); i++) {
                Node elem = lista.item(i);

                if (elem.getNodeType() == Node.ELEMENT_NODE) {
                    szoveg += "\n" + elem.getNodeName() + "\n";

                    // Attributumok
                    for (int j = 0; j < elem.getAttributes().getLength(); j++) {
                        Node attr = elem.getAttributes().item(j);
                        szoveg += attr.getNodeName() + ": " + attr.getNodeValue() + "\n";
                    }

                    // Tulajdonsagok
                    NodeList gyerekek = elem.getChildNodes();

                    for (int j = 0; j < gyerekek.getLength(); j++) {
                        Node gyerek = gyerekek.item(j);

                        if (gyerek.getNodeType() == Node.ELEMENT_NODE) {
                            if (gyerek.getNodeName().equals("tesztelesi_datum")) {
                                NodeList datum = gyerek.getChildNodes();

                                for (int k = 0; k < datum.getLength(); k++) {
                                    Node adat = datum.item(k);

                                    if (adat.getNodeType() == Node.ELEMENT_NODE)
                                        szoveg += adat.getNodeName() + ": " + adat.getTextContent() + "\n";
                                }
                            } else {
                                szoveg += gyerek.getNodeName() + ": " + gyerek.getTextContent() + "\n";
                            }
                        }
                    }
                }
            }

            // Kiiras es mentes
            System.out.println(szoveg);
            PrintWriter writer = new PrintWriter("DOMReadIMWY5O.txt", "UTF-8");
            writer.print(szoveg);
            writer.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
