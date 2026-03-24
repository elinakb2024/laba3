import dom.DomReader;
import dom.DomWriter;
import model.BabyName;
import parser.EthnicitySAXHandler;
import sax.TopNamesHandler;
import sax.SaxParserDemo;
import validation.XmlValidator;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.*;

public class Main {

    private static final String XML_FILE = "Popular_Baby_Names_NY.xml";
    private static final String XSD_FILE = "src/schema.xsd";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== МЕНЮ =====");
            System.out.println("1. Вивести частину XML (SAX)");
            System.out.println("2. Перевірити XML по XSD");
            System.out.println("3. Вивести всі етнічні групи (SAX)");
            System.out.println("4. ТОП імена за етнічною групою");
            System.out.println("0. Вихід");
            System.out.print("Обери пункт: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Введи число!");
                continue;
            }

            try {
                switch (choice) {

                    case 1:
                        // 🔹 SAX demo
                        SaxParserDemo.parse(XML_FILE);
                        break;

                    case 2:
                        // 🔹 XSD валідація
                        XmlValidator.validate(XML_FILE, XSD_FILE);
                        break;

                    case 3:
                        // 🔹 Всі етнічні групи
                        showEthnicities();
                        break;

                    case 4:
                        // 🔹 ТОП імена
                        processTopNames(scanner);
                        break;

                    case 0:
                        System.out.println("Вихід...");
                        return;

                    default:
                        System.out.println("Невірний вибір!");
                }

            } catch (Exception e) {
                System.out.println("Помилка: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    // =========================
    // Пункт 3
    // =========================
    private static void showEthnicities() throws Exception {

        SAXParserFactory factory = SAXParserFactory.newInstance();
        factory.setValidating(false);

        SAXParser saxParser = factory.newSAXParser();

        EthnicitySAXHandler handler = new EthnicitySAXHandler();

        saxParser.parse(new File(XML_FILE), handler);

        System.out.println("\nУнікальні етнічні групи:");

        for (String eth : handler.getEthnicities()) {
            System.out.println(eth);
        }
    }

    // =========================
    // Пункт 4
    // =========================
    private static void processTopNames(Scanner scanner) throws Exception {

        System.out.print("Введи етнічну групу (наприклад HISPANIC): ");
        String ethnicity = scanner.nextLine();

        System.out.print("Скільки топ імен вивести?: ");
        int topN;

        try {
            topN = Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Невірне число!");
            return;
        }

        SAXParser parser = SAXParserFactory.newInstance().newSAXParser();

        TopNamesHandler handler = new TopNamesHandler(ethnicity);
        parser.parse(new File(XML_FILE), handler);

        List<BabyName> list = handler.getList();

        Map<String, BabyName> uniqueMap = new HashMap<>();

        for (BabyName b : list) {
            String key = (b.getName() + "_" + b.getGender()).toLowerCase();

            if (!uniqueMap.containsKey(key) ||
                    b.getCount() > uniqueMap.get(key).getCount()) {
                uniqueMap.put(key, b);
            }
        }

        list = new ArrayList<>(uniqueMap.values());

        list.sort(Comparator.comparingInt(BabyName::getRank));

        list = list.subList(0, Math.min(topN, list.size()));

        DomWriter.write(list, "result.xml");

        System.out.println("\n===== РЕЗУЛЬТАТ =====");
        DomReader.read("result.xml");
    }
}