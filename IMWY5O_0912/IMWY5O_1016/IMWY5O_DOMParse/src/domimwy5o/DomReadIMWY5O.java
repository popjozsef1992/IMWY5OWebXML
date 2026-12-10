package domimwy5o;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayDeque;

public class DomReadIMWY5O {
    public static void main(String[] args) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        Document doc = factory.newDocumentBuilder().parse(new File("IMWY5OXML.xml"));
        doc.getDocumentElement().normalize();
        System.out.println("Vendéglátás – IMWY5O\n");
        NodeList blocks = doc.getDocumentElement().getChildNodes();
        for (int i = 0; i < blocks.getLength(); i++) {
            if (!(blocks.item(i) instanceof Element block)) continue;
            System.out.println("=== " + block.getTagName() + " ===");
            // DOM-fa bejárása, minden attribútum és levélelem kiírása.
            ArrayDeque<Node> nodes = new ArrayDeque<>();
            ArrayDeque<Integer> depths = new ArrayDeque<>();
            nodes.push(block); depths.push(0);
            while (!nodes.isEmpty()) {
                Element element = (Element) nodes.pop();
                int depth = depths.pop();
                String indent = "  ".repeat(depth);
                NamedNodeMap attributes = element.getAttributes();
                for (int a = 0; a < attributes.getLength(); a++) {
                    Node attr = attributes.item(a);
                    System.out.println(indent + attr.getNodeName() + ": " + attr.getNodeValue());
                }
                NodeList children = element.getChildNodes();
                boolean hasElements = false;
                for (int j = 0; j < children.getLength(); j++) {
                    if (children.item(j) instanceof Element) hasElements = true;
                }
                if (!hasElements) {
                    System.out.println(indent + element.getTagName() + ": " + element.getTextContent().trim());
                } else {
                    if (depth > 0) System.out.println(indent + element.getTagName() + ":");
                    for (int j = children.getLength() - 1; j >= 0; j--) {
                        if (children.item(j) instanceof Element) {
                            nodes.push(children.item(j)); depths.push(depth + 1);
                        }
                    }
                }
            }
            System.out.println();
        }
    }
}
