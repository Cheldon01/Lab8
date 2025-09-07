import java.util.Scanner;
import java.io.*;

public class Main{

     public static void main(String[] args) {
        Main.exam2();
    }
    public static void exam1(){
        Scanner input = new Scanner(System.in);
        System.out.println("Please input csv file name : ");
        String filename = input.nextLine();
        System.out.println("Please input string : ");
        String searchString = input.nextLine();
        File f = null ;
        FileReader  fr = null ;
        BufferedReader br = null ;
        try {
            f = new File("./File/"+filename+".csv");
            fr = new FileReader(f);
            br = new BufferedReader(fr);
            String s ;
            while ((s=br.readLine()) !=null) {
                if(s.contains(searchString) )//searchstring in s ? (contrains)
                System.out.println(s);
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally{
            try {
                br.close(); fr.close();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
     }
    
     public static void exam2(){
        File f = null ;
        FileWriter fw = null ;
        BufferedWriter bw = null ;
        try {
            f = new File("./File/Text1.txt");//การสร้างไฟล์เพื่อบันทึกข้อมูล
            fw = new FileWriter(f);
            bw = new BufferedWriter(fw);
            Scanner input = new Scanner(System.in);
            int count = 1 ;
            while (true) {
                System.out.print("Please input name : ");
                String name = input.nextLine();
                if(name.equals("Q"))
                break;
                bw.write("Name["+ count + "] : "+ name);
                bw.newLine();
                count++ ;
            }
        } catch (Exception e) {
            System.out.println(e);
        }finally{
            try {
                bw.close();fw.close();
            } catch (Exception e) {
               System.out.println(e);
            }
        }
    }
}