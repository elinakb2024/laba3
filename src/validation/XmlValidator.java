package validation;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.*;

import java.io.File;

public class XmlValidator {

    public static void validate(String xmlFile, String xsdFile) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);

            Schema schema = factory.newSchema(new File(xsdFile));
            Validator validator = schema.newValidator();

            validator.validate(new StreamSource(new File(xmlFile)));

            System.out.println("XML is valid ✅");

        } catch (Exception e) {
            System.out.println("XML is NOT valid ❌");
            System.out.println("Error: " + e.getMessage());
        }
    }
}