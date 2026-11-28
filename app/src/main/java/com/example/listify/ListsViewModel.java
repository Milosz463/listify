package com.example.listify;

import androidx.lifecycle.ViewModel;

import com.example.listify.placeholder.ShoppingListClass;

import java.util.ArrayList;

public class ListsViewModel extends ViewModel {

    private ArrayList<ShoppingListClass> namesOfLists = new ArrayList<>();

    public ArrayList<ShoppingListClass> getNamesOfLists() {
        return namesOfLists;
    }

    public ArrayList<String> ListOfListsNames(){
        ArrayList<String>listsNames=new ArrayList<>();
        for(ShoppingListClass shoppingListClass:namesOfLists)
        listsNames.add(shoppingListClass.getName());
        return listsNames;
    }

    public void addList(ShoppingListClass list) {
        namesOfLists.add(list);
    }
}
