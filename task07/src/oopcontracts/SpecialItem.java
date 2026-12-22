package oopcontracts;

public class SpecialItem extends BaseItem {
    public String label = "Special";

    @Override
    public String info() {
        return "SpecialItem: " + label;
    }
}
