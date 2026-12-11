package hu.domparse.imwy5o;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class DOMModify_IMWY5O {
    public static void main(String[] args) {

        try {
            // XML beolvasasa
            DocumentBuilderFactory dbf =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder db = dbf.newDocumentBuilder();
            Document dom = db.parse(new File("IMWY5O_XML.xml"));

            dom.getDocumentElement().normalize();

            Element root = dom.getDocumentElement();

            // CPU orajelenek modositasa
            NodeList cpu = dom.getElementsByTagName("CPU");

            for (int i = 0; i < cpu.getLength(); i++) {
                Element elem = (Element) cpu.item(i);

                if (elem.getAttribute("cpu_id").equals("C001")) {

                    Node orajel = elem.getElementsByTagName("orajel_ghz").item(0);
                    orajel.setTextContent("3.7");

                    System.out.println(elem.getElementsByTagName("model")
                            .item(0).getTextContent() + ": A processzor órajele "
                            + orajel.getTextContent() + " GHz-re változott");
                }
            }

            // CPU huto fordulatszamanak modositasa
            NodeList huto = dom.getElementsByTagName("CPU_huto");

            for (int i = 0; i < huto.getLength(); i++) {
                Element elem = (Element) huto.item(i);

                if (elem.getAttribute("cpu_huto_id").equals("HU003")) {

                    Node rpm = elem.getElementsByTagName("rpm").item(0);
                    rpm.setTextContent("3000");

                    System.out.println(elem.getElementsByTagName("tipus")
                            .item(0).getTextContent() + ": "
                            + rpm.getTextContent() + " RPM lett a hűtő motorjának a fordulatszáma");
                }
            }

            // Uj memoria felvetele
            Element memoria = dom.createElement("Memoria");
            memoria.setAttribute("mem_id", "M004");

            Element gyarto = dom.createElement("gyarto");
            gyarto.setTextContent("Kingston ");
            memoria.appendChild(gyarto);

            Element kapacitas = dom.createElement("kapacitas");
            kapacitas.setTextContent("32 ");
            memoria.appendChild(kapacitas);

            Element foglalat = dom.createElement("foglalat_tipus");
            foglalat.setTextContent("DDR4 ");
            memoria.appendChild(foglalat);

            Element orajel = dom.createElement("orajel");
            orajel.setTextContent("3200 lett hozzáadva");
            memoria.appendChild(orajel);

            Node hattertar = dom.getElementsByTagName("Kompatibilis_Hattertar")
                    .item(0);

            root.insertBefore(memoria, hattertar);

            System.out.println("Uj memoria: " + memoria.getTextContent());

            // Teszteles kapcsolat torlese
            NodeList teszteles = dom.getElementsByTagName("Teszteles");

            for (int i = 0; i < teszteles.getLength(); i++) {
                Element elem = (Element) teszteles.item(i);

                if (elem.getAttribute("teszt_id").equals("T002")) {
                    root.removeChild(elem);
                    break;
                }
            }

            // CPU teszt torlese
            NodeList teszt = dom.getElementsByTagName("CPU_Teszt");

            for (int i = 0; i < teszt.getLength(); i++) {
                Element elem = (Element) teszt.item(i);

                if (elem.getAttribute("teszt_id").equals("T002")) {

                    System.out.println("Törölt teszt: "
                            + elem.getElementsByTagName("teszt_nev")
                            .item(0).getTextContent());

                    root.removeChild(elem);
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
