package sax;

import org.xml.sax.*;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.HashSet;
import java.util.Set;

public class SaxParserDemo {

    public static void parse(String fileName) throws Exception {

        SAXParser parser = SAXParserFactory.newInstance().newSAXParser();

        DefaultHandler handler = new DefaultHandler() {

            private Set<String> tags = new HashSet<>();
            private int rowCount = 0;
            private boolean print = false;

            @Override
            public void startElement(String uri, String localName, String qName, Attributes attributes) {

                tags.add(qName);

                if (qName.equals("row")) {
                    rowCount++;
                    if (rowCount <= 5) { // виводимо перші 5 записів
                        print = true;
                        System.out.println("\n--- ROW " + rowCount + " ---");
                    }
                }

                if (print) {
                    System.out.println("<" + qName + ">");
                }
            }

            @Override
            public void characters(char[] ch, int start, int length) {

                if (print) {
                    String value = new String(ch, start, length).trim();
                    if (!value.isEmpty()) {
                        System.out.println("   " + value);
                    }
                }
            }

            @Override
            public void endElement(String uri, String localName, String qName) {

                if (print) {
                    System.out.println("</" + qName + ">");
                }

                if (qName.equals("row") && rowCount <= 5) {
                    print = false;
                }
            }

            @Override
            public void endDocument() {
                System.out.println("\n=== ALL TAGS ===");
                for (String tag : tags) {
                    System.out.println(tag);
                }
            }
        };

        parser.parse(new File(fileName), handler);
    }
}