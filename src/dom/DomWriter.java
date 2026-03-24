package dom;

import model.BabyName;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.util.List;

public class DomWriter {

    public static void write(List<BabyName> list, String fileName) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element root = doc.createElement("results");
        doc.appendChild(root);

        for (BabyName b : list) {
            Element baby = doc.createElement("baby");

            Element name = doc.createElement("name");
            name.appendChild(doc.createTextNode(b.getName()));

            Element gender = doc.createElement("gender");
            gender.appendChild(doc.createTextNode(b.getGender()));

            Element count = doc.createElement("count");
            count.appendChild(doc.createTextNode(String.valueOf(b.getCount())));

            Element rank = doc.createElement("rank");
            rank.appendChild(doc.createTextNode(String.valueOf(b.getRank())));

            baby.appendChild(name);
            baby.appendChild(gender);
            baby.appendChild(count);
            baby.appendChild(rank);

            root.appendChild(baby);
        }

        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.transform(new DOMSource(doc), new StreamResult(fileName));
    }
}