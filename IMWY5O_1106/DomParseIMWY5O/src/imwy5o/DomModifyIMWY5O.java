package imwy5o;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

public class DomModifyIMWY5O {
    public static void main(String[] args) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(new File("VendeglatasIMWY5O.xml"));
        doc.getDocumentElement().normalize();
        NodeList vendegek = doc.getElementsByTagName("vendeg");
        for (int i = 0; i < vendegek.getLength(); i++) {
            Element vendeg = (Element) vendegek.item(i);
            if (vendeg.getAttribute("vkod").equals("v1")) {
                vendeg.getElementsByTagName("nev").item(0).setTextContent("Nagy Péter");
                vendeg.getElementsByTagName("eletkor").item(0).setTextContent("40");
            }
        }
        NodeList gyakornokok = doc.getElementsByTagName("gyakornok");
        for (int i = 0; i < gyakornokok.getLength(); i++) {
            Element gyakornok = (Element) gyakornokok.item(i);
            gyakornok.setAttribute("e_gy", "e3");
        }
        NodeList rendelesek = doc.getElementsByTagName("rendeles");
        while (rendelesek.getLength() > 0) {
            Node rendeles = rendelesek.item(0);
            rendeles.getParentNode().removeChild(rendeles);
        }
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.transform(new DOMSource(doc), new StreamResult(System.out));
        transformer.transform(new DOMSource(doc), new StreamResult(new File("VendeglatasIMWY5O_modositott.xml")));
    }
}
