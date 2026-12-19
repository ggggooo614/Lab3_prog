package space;

import enums.Size;
import enums.View;
import interfaces.SpaceElement;

// Це окно и оно содержит только маленький элемент
public class Window extends Space {
    private boolean open;
    private final View view;

    public Window(String name, View view, boolean open) {
        super(name, Size.MEDIUM);
        this.view = view;
        this.open = open;
    }

    public void open() {
        open = true;
        System.out.println("Окно (" + name + ") открывается.");
    }

    public void close() {
        open = false;
        System.out.println("Окно (" + name + ") закрывается.");
    }




    public boolean isOpen() {
        return open;
    }

    public View getView() {
        return view;
    }



    @Override
    protected boolean canContain(SpaceElement e) {
        return getContents().isEmpty() && e.getSize() == Size.SMALL;
    }
}
