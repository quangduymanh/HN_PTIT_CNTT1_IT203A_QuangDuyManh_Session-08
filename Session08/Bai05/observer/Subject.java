package Session08.Bai05.observer;

public interface Subject {
    void attach(Observer o);
    void notifyObservers();
}