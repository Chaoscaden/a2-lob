package ca.yorku.cmg.lob.stockexchange.events;

import java.util.ArrayList;
import ca.yorku.cmg.lob.stockexchange.tradingagent.INewsObserver;

public abstract class Subject {

    private ArrayList<INewsObserver> observers;

    public Subject() {
        observers = new ArrayList<INewsObserver>();
    }

    public void registerObserver(INewsObserver o) {
        observers.add(o);
    }

    public void removeObserver(INewsObserver o) {
        observers.remove(o);
    }

    public void notifyObservers(Event e) {
        for (INewsObserver observer : observers) {
            observer.update(e);
        }
    }
}