import java.io.*;
import java.net.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.lang.*;
import java.util.Scanner;

class TCPClient
{
  public static void main(String args[]) throws Exception
  {
   String sentence,sentence1;
   String modifiedSentence;
   Socket clientSocket = new Socket("localhost", 1562);
   //String fileName = null;
 //  while(true){
   BufferedReader inFromUser = new BufferedReader( new InputStreamReader(System.in));
   BufferedReader inFromUser1 = new BufferedReader( new InputStreamReader(System.in));
  // ObjectInputStream ois = new ObjectInputStream(clientSocket.getInputStream());
   DataOutputStream outToServer = new DataOutputStream(clientSocket.getOutputStream());
   DataOutputStream outToServer1 = new DataOutputStream(clientSocket.getOutputStream());
  // ObjectOutputStream oos = new ObjectOutputStream(clientSocket.getOutputStream());
   BufferedReader inFromServer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
   System.out.println("************************************************");
   System.out.println("***** Connect to Intranet File Server *******");
   System.out.println("************************************************");
   Console console = System.console();
   String username = console.readLine("Enter your Username :");
   char pswd[] = console.readPassword("Enter your Password :");
   String upwd=new String(pswd);
   
   while (true) 
           { 
   outToServer.writeBytes(username + '\n');
   outToServer1.writeBytes(upwd + '\n');
   modifiedSentence = inFromServer.readLine();
   System.out.println("FROM SERVER:" + modifiedSentence);
   String userchoice = console.readLine("Enter your choice :"); 
   int choice= Integer.parseInt(userchoice);
  switch (choice){  
  case 1:
  String arg[] = null;
  String fileName = null;
try {
            fileName =  arg[0];
    } 
catch (Exception e) {
       // while(true) {
        System.out.println("Enter the name of the file :");
        Scanner scanner = new Scanner(System.in);
        String file_name = scanner.nextLine();
        String user_name = username; //new
        File file = new File(file_name);
        Socket socket = new Socket("localhost", 3353);
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        ObjectOutputStream user_dir = new ObjectOutputStream(socket.getOutputStream()); //new
        oos.writeObject(file.getName());
        user_dir.writeObject(username); // new
        FileInputStream fis = new FileInputStream(file);
        byte [] buffer = new byte[Server.BUFFER_SIZE];
        Integer bytesRead = 0;

        while ((bytesRead = fis.read(buffer)) > 0) {
            oos.writeObject(bytesRead);
            oos.writeObject(Arrays.copyOf(buffer, buffer.length));
        }

        // oos.close();
       // ois.close();
      // System.exit(0);
//}        
}

  break;
  case 2: // for viewing files in the client's directory
  Socket mysocket = new Socket("localhost", 6111);
  String user_name = username;
  //BufferedReader inFromUser3 = new BufferedReader( new InputStreamReader(user_name));
  DataOutputStream outToServer2= new DataOutputStream(mysocket.getOutputStream());
  outToServer2.writeBytes(user_name + '\n');
  BufferedReader inFromServer2 = new BufferedReader(new InputStreamReader(mysocket.getInputStream()));
  String line = null;
while ((line = inFromServer2.readLine()) != null) {
   System.out.println(line);
}
//  String list = inFromServer2.readLine();
 // System.out.println("FROM SERVER - LIST OF FILES:" + list);
  
  break;
  case 3: // for downloading the files from his/ her directory from server
  Socket s=null;
        BufferedInputStream get=null;
        PrintWriter put=null;
        try
        { 
            s=new Socket("127.0.0.1",8086);
            get=new BufferedInputStream(s.getInputStream());
            put=new PrintWriter(s.getOutputStream(),true);
            String myuser_name = username; //new
            String f;
            int u;
            System.out.println("Enter the file name to transfer from server:");
            DataInputStream dis=new DataInputStream(System.in);
            DataOutputStream outToServer3= new DataOutputStream(s.getOutputStream());
            outToServer3.writeBytes(myuser_name + '\n');
            f=dis.readLine();
            put.println(f);
            File f1=new File(f);
            String str = "/home/proj/";
            FileOutputStream  fs=new FileOutputStream(new File(str,f1.toString()));
             
            byte jj[]=new byte[1024];
            while((u=get.read(jj,0,1024))!=-1)
            { 
                fs.write(jj,0,u);
            } 
            fs.close();
            System.out.println("File received");
            s.close();
        }catch(Exception e)
        {
            e.printStackTrace();
            System.exit(0);
        }
 
  
  break;
  case 4: // for password change
  
  break;
  case 5: // for log out from IFS console application
  System.out.println("Enter the number five="+ choice);
  break;
  default:
  System.out.println("Invalid Entry!");

} 
/*try {
            fileName = args[0];
        } catch (Exception e) { 
        System.out.println("Enter the name of the file :");
        Scanner scanner = new Scanner(System.in);
        String file_name = scanner.nextLine();
         
        File file = new File(file_name);
        //Socket socket = new Socket("localhost", 3338);
        ObjectInputStream ois = new ObjectInputStream(clientSocket.getInputStream());
        ObjectOutputStream oos = new ObjectOutputStream(clientSocket.getOutputStream());

        oos.writeObject(file.getName());

        FileInputStream fis = new FileInputStream(file);
        byte [] buffer = new byte[TCPServer.BUFFER_SIZE];
        Integer bytesRead = 0;

        while ((bytesRead = fis.read(buffer)) > 0) {
            oos.writeObject(bytesRead);
            oos.writeObject(Arrays.copyOf(buffer, buffer.length));
        } */

   /*     //oos.close();
        //ois.close();
        //System.exit(0);  */  
//}
//sentence = inFromUser.readLine(":"); // sentence1 = inFromUser.readLine();// sentence1 = console.readLine("Want to quit? :");
/*case:2 String user_name = username;
  Socket socket = new Socket("localhost", 3347);
  ObjectOutputStream user_dir_name = new ObjectOutputStream(socket.getOutputStream()); //new
  user_dir_name.writeObject(username); // new
  ObjectInputStream ois1 = new ObjectInputStream(socket.getInputStream()); 
  //BufferedReader inFromServer3 = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
  //String list = ois1.readObject();
  ois1.readObject();
  System.out.println("FROM SERVER:" + ois1); */
     } } }
   
