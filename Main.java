import java.util.Scanner;

//kelas utama untuk menerima input pengguna dan mengeluarkan output
public class Main {

    private static boolean isNumeric(String str){
        try{
            Integer.parseInt(str);
            return true;
        } 
        catch (NumberFormatException e){
            return false;
        }
    }

    public static void main(String[] args) {
        Data.init();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("==================================================================");
        System.out.println("                        DJIKSTRA ALGORITHM                        ");
        System.out.println("==================================================================");
        System.out.print("Enter Start (number/name) : ");
        String s = sc.next().toUpperCase();

        System.out.print("Enter End (number/name)   : ");
        String e = sc.next().toUpperCase();

        if (!isNumeric(s) && !Data.nameToNode.containsKey(s)){
            System.out.println("\n==================================================================");
            System.out.println("                          INVALID  INPUT                          ");
            System.out.println("==================================================================");
            System.out.println("Unknown start node!");
            System.out.println("------------------------------------------------------------------");
            return;
        }
        if (!isNumeric(e) && !Data.nameToNode.containsKey(e)){
            System.out.println("\n==================================================================");
            System.out.println("                          INVALID  INPUT                          ");
            System.out.println("==================================================================");
            System.out.println("Unknown end node!");
            System.out.println("------------------------------------------------------------------");
            return;
        }

        int start = isNumeric(s) ? Integer.parseInt(s) : Data.nameToNode.get(s);
        int end = isNumeric(e) ? Integer.parseInt(e) : Data.nameToNode.get(e);

        Dijkstra dijkstra = new Dijkstra(Data.graph, Data.nodeToName);
        dijkstra.shortestPath(start, end);
    }
}
