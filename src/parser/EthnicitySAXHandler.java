package parser;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import java.util.HashSet;
import java.util.Set;

public class EthnicitySAXHandler extends DefaultHandler {

    private Set<String> ethnicities = new HashSet<>();
    private StringBuilder content = new StringBuilder();

    private boolean isEthnicity = false;

    public Set<String> getEthnicities() {
        return ethnicities;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        content.setLength(0);

        if (qName.equalsIgnoreCase("ethcty")) {
            isEthnicity = true;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        content.append(ch, start, length);
    }

    @Override
    public void endElement(String uri, String localName, String qName) {

        if (qName.equalsIgnoreCase("ethcty")) {
            String value = content.toString().trim();

            if (!value.isEmpty()) {
                ethnicities.add(value);
            }

            isEthnicity = false;
        }
    }
}