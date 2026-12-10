package xpathimwy5o;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.*;

public class xPathQueryIMWY5O {
    public static void main(String[] args) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(new File("studentIMWY5O.xml"));
        doc.getDocumentElement().normalize();
        XPath xpath = XPathFactory.newInstance().newXPath();
        String imwy5o;
        // A 12 külön lekérdezési utasítás (futtatás után megjegyzésben):
        // 1. imwy5o = "/class/student";
        // 2. imwy5o = "//student[@id='02']";
        // 3. imwy5o = "//student";
        // 4. imwy5o = "/class/student[2]";
        // 5. imwy5o = "/class/student[last()]";
        // 6. imwy5o = "/class/student[last()-1]";
        // 7. imwy5o = "/class/student[position() <= 2]";
        // 8. imwy5o = "/class/*";
        // 9. imwy5o = "//student[@*]";
        // 10. imwy5o = "//*";
        // 11. imwy5o = "/class/student[kor > 20]";
        // 12. imwy5o = "//student/keresztnev | //student/vezeteknev";
        String[] lekerdezesek = {
            "/class/student",
            "//student[@id='02']",
            "//student",
            "/class/student[2]",
            "/class/student[last()]",
            "/class/student[last()-1]",
            "/class/student[position() <= 2]",
            "/class/*",
            "//student[@*]",
            "//*",
            "/class/student[kor > 20]",
            "//student/keresztnev | //student/vezeteknev"
        };
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
        for (int i = 0; i < lekerdezesek.length; i++) {
            imwy5o = lekerdezesek[i];
            NodeList lista = (NodeList) xpath.evaluate(imwy5o, doc, XPathConstants.NODESET);
            System.out.println("\n" + (i + 1) + ". " + imwy5o + " (" + lista.getLength() + " találat)");
            for (int j = 0; j < lista.getLength(); j++) {
                transformer.transform(new DOMSource(lista.item(j)), new StreamResult(System.out));
                System.out.println();
            }
        }
    }
}
