package Array;

import java.util.ArrayList;

/*
 * ArrayList in Java is a resizable array provided in the java.util.package.
 * Unlike normal arrays its size can grow or shrink dynamically as elements are
 * added or removed
 * Elements can be accessed using their indices,similar to arrays;
 * Duplicate are allowd;
 * ELements are store in the order they are inserted;
 * ArryaList in not thread-safe.To make it thread-safe,we must wrap it
 * manually using Collections.synchronizedList().
 * */
class ArrayListExample{
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(1);
        a.add(2);
        System.out.println(a);
    }
}
