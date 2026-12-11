package hu.domparse.imwy5o;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;


public class DOMRead_IMWY5O {
     static void main(String[] args) {

        try {
            // XML beolvasasa
            DocumentBuilderFactory dbf =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder db = dbf.newDocumentBuilder();
            Document dom = db.parse(new File("IMWY5O_XML.xml"));

            Node root = dom.getDocumentElement();

            System.out.println(root.getNodeName());

            // Gyerekelemek bejarasa
            for (int i = 0; i < root.getChildNodes().getLength(); i++) {

                Node elem = root.getChildNodes().item(i);

                if (elem.getNodeType() == Node.ELEMENT_NODE) {

                    System.out.println("\n" + elem.getNodeName());

                    // Attributumok kiirasa
                    for (int j = 0; j < elem.getAttributes().getLength(); j++) {

                        Node attr = elem.getAttributes().item(j);

                        System.out.println(attr.getNodeName() + ": "
                                + attr.getNodeValue());
                    }

                    // Tulajdonsagok kiirasa
                    for (int j = 0; j < elem.getChildNodes().getLength(); j++) {

                        Node gyerek = elem.getChildNodes().item(j);

                        if (gyerek.getNodeType() == Node.ELEMENT_NODE) {

                            if (gyerek.getNodeName().equals("tesztelesi_datum")) {

                                System.out.println(gyerek.getNodeName());

                                for (int k = 0; k < gyerek.getChildNodes().getLength(); k++) {

                                    Node datum = gyerek.getChildNodes().item(k);

                                    if (datum.getNodeType() == Node.ELEMENT_NODE) {
                                        System.out.println(datum.getNodeName()
                                                + ": " + datum.getTextContent());
                                    }
                                }

                            } else {
                                System.out.println(gyerek.getNodeName()
                                        + ": " + gyerek.getTextContent());
                            }
                        }
                    }
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}
