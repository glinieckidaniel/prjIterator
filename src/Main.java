import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


    System.out.println("Esercizio 1 : \n");

    List<Integer> lista1 = new LinkedList<Integer>();

    for(int i =0;i<100;i++){
        lista1.add(i);
    }

        ListIterator<Integer> li = lista1.listIterator();

    while(li.hasNext()){
        Integer n = li.next();
        if(n%3 == 0 && n%2 != 0){
            System.out.println(n);
        }

    }

    System.out.println("Esercizio 2 : \n");

    ArrayList<String> lista2 = new ArrayList<String>();

    Scanner scanner = new Scanner(System.in);
    for(int i =0;i<20;i++){
        String t = scanner.nextLine();
        lista2.add(t);
    }

    ListIterator<String> li2 = lista2.listIterator();

    while(li2.hasNext()){
        String s = li2.next();
        if(s.contains("R") | s.contains("r")){
            System.out.println(s);
        }

    }


      System.out.println("Esercizio 3 : \n");

    List<Integer> lista3 = new LinkedList<Integer>();

        for(int i =0;i<30;i++){
            lista3.add(i);
        }

        ListIterator<Integer> li3 = lista3.listIterator();

    while(li3.hasNext()){
        Integer n1 = li3.next();
        int i = 2;

        while(n1%i != 0 && i<n1){
            //li3.remove();

            System.out.println(n1);

            i++;
        }
    }




        System.out.println("Esercizio 4 : \n");

        List<Integer> lista4 = new LinkedList<Integer>();

        for (int i = 0; i < 20; i++) {
            lista4.add(i);
        }

        ListIterator<Integer> li4 = lista4.listIterator();

        while (li4.hasNext()) {
            Integer n = li4.next();
            System.out.println(n);
            if (n % 2 != 0) {
                System.out.println(0);
            }
        }


        System.out.println("Esercizio 5 : \n");

        List<Integer> lista5 = new LinkedList<Integer>();

        for (int i = 0; i < 20; i++) {
            lista5.add(i);
        }

        ListIterator<Integer> li5 = lista5.listIterator();

        while (li5.hasNext()) {
            Integer n = li5.next();
            if (n % 2 != 0) {
                System.out.println(0);
            }
            System.out.println(n);

        }


    }
}
