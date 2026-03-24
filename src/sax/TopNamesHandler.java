package sax;

import model.BabyName;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.*;

import java.util.ArrayList;
import java.util.List;

public class TopNamesHandler extends DefaultHandler {

    private List<BabyName> list = new ArrayList<>();
    private String currentElement = "";

    private String name, gender, ethnicity;
    private int count, rank;

    private String targetEthnicity;

    public TopNamesHandler(String targetEthnicity) {
        this.targetEthnicity = targetEthnicity;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        currentElement = qName;
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        String value = new String(ch, start, length).trim();
        if (value.isEmpty()) return;

        switch (currentElement) {
            case "nm": name = value; break;
            case "gndr": gender = value; break;
            case "ethcty": ethnicity = value; break;
            case "cnt": count = Integer.parseInt(value); break;
            case "rnk": rank = Integer.parseInt(value); break;
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        if (qName.equals("row")) {
            if (ethnicity != null && ethnicity.equalsIgnoreCase(targetEthnicity)) {
                list.add(new BabyName(name, gender, ethnicity, count, rank));
            }
        }
    }

    public List<BabyName> getList() {
        return list;
    }
}