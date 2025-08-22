
package controler;

public interface Workable<T> {
    public abstract void display();

    public abstract boolean create(T x);

    public  abstract boolean update(T x);

    public abstract boolean readFromFile();
    
    public abstract boolean saveToFile();

    public abstract T searchById(String id);
}
