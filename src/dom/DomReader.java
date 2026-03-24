package dom;

import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class DomReader {

    public static void read(String fileName) {
        try {
            File file = new File(fileName);

            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(file);

            doc.getDocumentElement().normalize();

            NodeList list = doc.getElementsByTagName("baby");

            for (int i = 0; i < list.getLength(); i++) {
                Node node = list.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element el = (Element) node;

                    String name = el.getElementsByTagName("name").item(0).getTextContent();
                    String gender = el.getElementsByTagName("gender").item(0).getTextContent();
                    String count = el.getElementsByTagName("count").item(0).getTextContent();
                    String rank = el.getElementsByTagName("rank").item(0).getTextContent();

                    System.out.println("Ім'я: " + name);
                    System.out.println("Стать: " + gender);
                    System.out.println("Кількість: " + count);
                    System.out.println("Рейтинг: " + rank);
                    System.out.println("-----------------------");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}