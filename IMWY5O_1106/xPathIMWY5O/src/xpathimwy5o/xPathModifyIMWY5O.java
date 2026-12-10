package xpathimwy5o;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.*;

public class xPathModifyIMWY5O {
    public static void main(String[] args) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(new File("studentIMWY5O.xml"));
        doc.getDocumentElement().normalize();
        XPath xpath = XPathFactory.newInstance().newXPath();
        String imwy5o = "/class/student[@id='01']/vezeteknev";
        Node vezeteknev = (Node) xpath.evaluate(imwy5o, doc, XPathConstants.NODE);
        if (vezeteknev != null) {
            vezeteknev.setTextContent("Szabó");
        }
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.transform(new DOMSource(doc), new StreamResult(System.out));
        transformer.transform(new DOMSource(doc), new StreamResult(new File("studentIMWY5O_modositott.xml")));
    }
}
