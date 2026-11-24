package yesnt.did.clientbase.core.util.utils;

import yesnt.did.clientbase.client.system.items.module.Module;
import yesnt.did.clientbase.core.util.Util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListUtils extends Util {
    List<String> objectNames = new ArrayList<>();
    List<Object> objects = new ArrayList<>();
    List<Object> newObjects = new ArrayList<>();

    public List<Integer> sortNumerically(List<Integer> list) {
        Collections.sort(list);
        return list;
    }
    public List<String> sortAlphabetically(List<String> list) {
        Collections.sort(list);
        return list;
    }






    public List<?> sortObjectAlphabetically(List<Object> objectList) {
        objects = objectList;
        for (Object object : objectList) {
            objectNames.add(object.toString());
        }
        Collections.sort(objectNames);

        prepSort();

        return newObjects;
    }
    public void prepSort() {
        newObjects.clear();

        sortByLength();
    }
    public void sortByLength() {
        if (objects.isEmpty()) return;

        String alphabeticallyHighest = objectNames.getFirst();

        for (Object object : objects) {
            if (object.toString().equals(alphabeticallyHighest)) {
                newObjects.add(object);
            }
        }

        objects.removeFirst();

        if (!objects.isEmpty()) sortByLength();
    }
}
