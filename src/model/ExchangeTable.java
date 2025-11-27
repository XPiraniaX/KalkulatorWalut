package model;


import observer.Observer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExchangeTable implements Iterable<Rate> {

    private List<Rate> rates = new ArrayList<>();
    private Observer observer;

    public void addRate(Rate r) {
        rates.add(r);
    }

    public void setObserver(Observer o) {
        observer = o;
    }

    public void notifyObserver() {
        if (observer != null) observer.update();
    }

    public Rate find(String code) {
        for (Rate r : rates)
            if (r.code.equals(code)) return r;
        return null;
    }

    public double convert(double amount, String from, String to) {
        Rate a = find(from);
        Rate b = find(to);
        if (a == null || b == null) throw new RuntimeException("Zła waluta");

        double pln = amount * a.value;
        return pln / b.value;
    }

    // uzycie iteratora
    public Iterator<Rate> iterator() {
        return rates.iterator();
    }
}
