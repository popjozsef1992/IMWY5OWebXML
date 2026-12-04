package hu.domparse.imwy5o;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class IMWY5ODOMRead {
public static void main() {
    String xmlPath = "IMWY5O_XML.xml";
    try {
        // DOM parser létrehozása és az XML dokumentum beolvasása
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new File(xmlPath));
        doc.getDocumentElement().normalize();

        StringBuilder sb = new StringBuilder();
        Element root = doc.getDocumentElement();
        sb.append("Gyökér elem: ").append(root.getTagName()).append("\n\n");

        // CPU elemek beolvasása beolvasása
        NodeList cpus = root.getElementsByTagName("CPU");
        for (int i = 0; i < cpus.getLength(); i++) {
            Element cpu = (Element) cpus.item(i);

            String gyarto = cpu.getElementsByTagName("gyarto").item(0).getTextContent().trim();
            String foglalat = cpu.getElementsByTagName("foglalat_tipus").item(0).getTextContent().trim();
            String magok = cpu.getElementsByTagName("magok_szama").item(0).getTextContent().trim();
            String orajel = cpu.getElementsByTagName("orajel_ghz").item(0).getTextContent().trim();

            sb.append("[CPU #").append(i + 1).append("]\n");
            sb.append("  id: ").append(cpu.getAttribute("id")).append("\n");
            sb.append("  gyarto: ").append(gyarto).append("\n");
            sb.append("  foglalat_tipus: ").append(foglalat).append("\n");
            sb.append("  magok_szama: ").append(magok).append("\n");
            sb.append("  orajel_ghz: ").append(orajel).append("\n\n");
        }

        // CPUhuto elemek beolvasása (1:1 kapcsolat)
        NodeList hutok = root.getElementsByTagName("CPUhuto");
        for (int i = 0; i < hutok.getLength(); i++) {
            Element huto = (Element) hutok.item(i);

            String gyarto = huto.getElementsByTagName("gyarto").item(0).getTextContent().trim();
            String tipus = huto.getElementsByTagName("tipus").item(0).getTextContent().trim();
            String rpm = huto.getElementsByTagName("rpm").item(0).getTextContent().trim();

            sb.append(" CPUhuto ").append(i + 1).append("\n");
            sb.append("  id: ").append(huto.getAttribute("id")).append("\n");
            sb.append("  cpu_id: ").append(huto.getAttribute("cpu_id")).append("\n");
            sb.append("  gyarto: ").append(gyarto).append("\n");
            sb.append("  tipus: ").append(tipus).append("\n");
            sb.append("  rpm: ").append(rpm).append("\n\n");

            System.out.println("" +sb.toString());
        }
    }catch (Exception e){
     System.out.println( ""+       e.getMessage());
    }

}
}
