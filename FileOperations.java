package FileHandling;

import java.io.File;

public class FileOperations {
    public static void main(String[] args) {

        /* // File Creation - basically used for creating file
        Scanner sc = new Scanner(System.in);
        String FileName = sc.nextLine();
        File file = new File(FileName);
        try {
            if (file.createNewFile()) {
                System.out.println("file created");
            } else {
                System.out.println("file already exits");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        //file write -- In File creation we create file that we use that is already in our path that file name is "FileCreation"
        try{
            FileWriter writer = new FileWriter("FileCreation.txt");
            writer.write("Tejas Created this file. \n And you are using it ");
            System.out.println("Content is written");
            writer.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }


        //Reading the content
        try{
            FileReader fr = new FileReader("FileCreation.txt");
            int ch;
            while ((ch = fr.read()) != -1){
                System.out.print((char) ch);
            }
            fr.close();

        }catch (IOException e){
            System.out.println(e.getMessage());
        }


        //BufferWriter - used for fast writing
        //File - in this we create file later add but In BufferWriter is file exits check it and update if not present directly create
        //so it is best for handling file
        try {
            //BufferedWriter bw = new BufferedWriter(new FileWriter("FileCreation.txt"));//In this if file present directly update all data by removing old data - Insert new data //If file is not present create new and - insert data
            BufferedWriter bw = new BufferedWriter(new FileWriter("FileCreation.txt",true));//It append the data
            //In this if file present donot removing old data - but at last append(Insert new data) at last //If file is not present create new and - insert data
            bw.write("Writing the BufferedWriter Content...");
            System.out.println("Writing is done ...");
            bw.close();

        }catch (IOException e){
            System.out.println(e.getMessage());
        }

        //BufferedReader - is used for fast reading content from file
        try{
            BufferedReader br = new BufferedReader(new FileReader("FileCreation.txt"));
            String content;
            while ((content = br.readLine()) != null){
                System.out.println(content);
            }
            br.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }


        //by scanner class we can read but BufferedReader is fast works well in multithreading
        try {
            File file = new File("FileCreation.txt");
            Scanner sc = new Scanner(file);
            String content;
            while (sc.hasNext()) {
                content = sc.nextLine();
                System.out.print(content);
            }
            sc.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

         */

        //deleting file
        File file = new File("FileCreation.txt");
        if(file.delete()){
            System.out.println("file deleted");
        }else{
            System.out.println("Not deleted");
        }


    }
}
