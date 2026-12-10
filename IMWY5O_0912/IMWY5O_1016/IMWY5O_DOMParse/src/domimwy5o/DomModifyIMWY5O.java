package domimwy5o;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class DomModifyIMWY5O {
    public static void main(String[] args) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        Document doc = factory.newDocumentBuilder().parse(new File("IMWY5OXML.xml"));
        doc.getDocumentElement().normalize();

        // 1. A v1 vendég nevének és korának módosítása.
        NodeList vendegek = doc.getElementsByTagName("vendeg");
        boolean found = false;
        for (int i = 0; i < vendegek.getLength(); i++) {
            Element vendeg = (Element) vendegek.item(i);
            if (vendeg.getAttribute("vkod").equals("v1")) {
                vendeg.getElementsByTagName("nev").item(0).setTextContent("Nagy Péter");
                vendeg.getElementsByTagName("kor").item(0).setTextContent("40");
                found = true;
            }
        }
        if (!found) throw new IllegalStateException("A v1 vendég nem található.");

        // 2. A gyakornok e_gy attribútumának módosítása.
        NodeList gyakornokok = doc.getElementsByTagName("gyakornok");
        for (int i = 0; i < gyakornokok.getLength(); i++) {
            ((Element) gyakornokok.item(i)).setAttribute("e_gy", "e3");
        }

        // 3. Az összes rendelés törlése (a NodeList élő lista).
        NodeList rendelesek = doc.getElementsByTagName("rendeles");
        while (rendelesek.getLength() > 0) {
            Node rendeles = rendelesek.item(0);
            rendeles.getParentNode().removeChild(rendeles);
        }

        // 4. A módosított XML kiírása és külön fájlba mentése.
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.transform(new DOMSource(doc), new StreamResult(System.out));
        transformer.transform(new DOMSource(doc), new StreamResult(new File("IMWY5O_modified.xml")));
    }
}
