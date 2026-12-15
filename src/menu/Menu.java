package menu;

import exceptions.MenuItemNotFoundException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Menu {

    private String name;
    private final List<MenuItem> items;

    public Menu(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Menu name cannot be empty.");
        }
        this.name = name;
        this.items = new ArrayList<>();
    }

    public boolean addItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("The product to be added cannot be null.");
        }
        if (containsItem(item.getName())) {
            return false;
        }
        return items.add(item);
    }

    public MenuItem removeItem(String itemName) throws MenuItemNotFoundException {
        MenuItem item = findItem(itemName);
        items.remove(item);
        return item;
    }

    public MenuItem findItem(String itemName) throws MenuItemNotFoundException {
        if (itemName != null) {
            for (MenuItem item : items) {
                if (item.getName().equalsIgnoreCase(itemName.trim())) {
                    return item;
                }
            }
        }
        throw new MenuItemNotFoundException(itemName);
    }

    public boolean containsItem(String itemName) {
        if (itemName == null) {
            return false;
        }
        for (MenuItem item : items) {
            if (item.getName().equalsIgnoreCase(itemName.trim())) {
                return true;
            }
        }
        return false;
    }

    public List<MainCourse> getMainCourses() {
        return getItemsOfType(MainCourse.class);
    }

    public List<Drink> getDrinks() {
        return getItemsOfType(Drink.class);
    }

    public List<Dessert> getDesserts() {
        return getItemsOfType(Dessert.class);
    }

    private <T extends MenuItem> List<T> getItemsOfType(Class<T> type) {
        List<T> result = new ArrayList<>();
        for (MenuItem item : items) {
            if (type.isInstance(item)) {
                result.add(type.cast(item));
            }
        }
        return result;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Menu name can not be empty.");
        }
        this.name = name;
    }

    public List<MenuItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(name).append(" ===\n");
        if (items.isEmpty()) {
            sb.append("(Menu is empty)\n");
        } else {
            for (MenuItem item : items) {
                sb.append(item).append("\n");
            }
        }
        return sb.toString();
    }
}