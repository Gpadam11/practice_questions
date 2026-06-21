import java.util.ArrayList;
import java.util.Collections;

public class ArrayLists {
public static void main(String[] args) {
    ArrayList<Integer> list= new ArrayList<>();
list.add(0);
list.add(15);
list.add(10);
System.out.println(list);
System.out.println(list.get(1));
list.set(0,1);
list.add(1,20);
System.out.println(list);
list.remove(3);
System.out.println(list);

// System.out.println(list.size());
//loop through list
for(int i=0;i<list.size();i++){
    System.out.println(list.get(i));
}
list.add(55);
list.add(25);
//sorting
//Collections.sort(list);
System.out.println(list);
//sorting without collection:
int temp;
for (int i=0;i<list.size();i++)
    {
    for (int j=0;j<list.size()-1-i;j++) //
        {
        if (list.get(j)>list.get(j+1)){
            temp=list.get(j);
            list.set(j, list.get(j+1)); //in array we do arr[j]=arr[j+1] but in arraylist we use set method to update the value at a specific index
            list.set(j+1, temp); //in array we do arr[j+1]=temp but in arraylist we use set method to update the value at a specific index

        }
    }
}
System.out.println(list);

//searching
int index= Collections.binarySearch(list, 15);
System.out.println("Index of 15: " + index);

}
}



//we use arraylist when we want to store a list of items and we want to be able to add or remove items from the list easily. Arraylist is a resizable array, which means that it can grow or shrink in size as needed. This makes it a good choice for storing a list of items that may change in size over time. Additionally, arraylist provides methods for sorting and searching the list, which can be useful for managing the items in the list.
//array better or arraylist in terms of time complexity and space complexity?

