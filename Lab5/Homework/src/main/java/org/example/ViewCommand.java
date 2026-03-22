package org.example;


public class ViewCommand implements Command {

    private Item item;

    public ViewCommand(Item item) {
        this.item = item;
    }

    @Override
    public void execute() throws Exception {
        CatalogUtils.view(item);
    }
}
