import java.util.*;

class HashCode{
    private int size = 10;
    private LinkedList<Integer>[] table;
    
    HashCode(){
        table = (LinkedList<Integer>[]) new LinkedList[size];
        for(int i=0; i<size; i++){
            table[i] = new LinkedList<>();
        }
    }
    public int hash(int data){
        return data % 10;
    }
    public void insert(int data){
        int index = hash(data);
        table[index].add(data);
    }
    public void display(){
        for (int i=0; i<size; i++){
            System.out.println(table[i]+"->"+i);
        }
    }
}

public class HashTable {
    public static void main(String[] args) {
        HashCode h = new HashCode();
        
        h.insert(10);
        h.insert(20);
        h.insert(33);
        h.insert(14);
        h.insert(24);
        h.insert(18);
        h.insert(10);
        h.insert(33);
        h.insert(24);
        h.insert(30);
        h.display();
    }
}