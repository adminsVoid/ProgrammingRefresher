package oopcontracts;

public class BindingDemo {
    void main() {
        BaseItem item = new SpecialItem();
        IO.println(item.label);
        IO.println(item.info());
    }
}
