package strategy;

import model.ExchangeTable;

public class DefaultConverter implements Converter {

    private ExchangeTable table;

    public DefaultConverter(ExchangeTable table) {
        this.table = table;
    }

    public double convert(double amount, String from, String to) {
        return table.convert(amount, from, to);
    }
}
