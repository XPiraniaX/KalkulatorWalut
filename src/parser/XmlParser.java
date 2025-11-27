package parser;

import model.ExchangeTable;
import model.Rate;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.*;

public class XmlParser {

    public ExchangeTable load(File file) throws Exception {

        ExchangeTable table = new ExchangeTable();

        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder().parse(file);

        NodeList list = doc.getElementsByTagName("pozycja");

        for (int i = 0; i < list.getLength(); i++) {

            Element e = (Element) list.item(i);

            String name = e.getElementsByTagName("nazwa_waluty")
                    .item(0).getTextContent();

            String code = e.getElementsByTagName("kod_waluty")
                    .item(0).getTextContent();

            String val = e.getElementsByTagName("kurs_sredni")
                    .item(0).getTextContent().replace(",", ".");

            int unit = Integer.parseInt(
                    e.getElementsByTagName("przelicznik")
                            .item(0).getTextContent()
            );

            double rate = Double.parseDouble(val) / unit;

            table.addRate(new Rate(code, name, rate));
        }

        table.addRate(new Rate("PLN", "Polski złoty", 1.0));

        // uzycie obserwatora
        table.notifyObserver();
        return table;
    }
}
