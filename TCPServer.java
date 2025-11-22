import java.io.*;
import java.net.*;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.File;
import java.lang.StringBuffer;
import java.sql.*;

class TCPServer extends Thread
{   
public static final int BUFFER_SIZE = 100;
        @Override
        public void run() {
        try {
            String clientSentence,clientpassword,clientfilepath;
            String capitalizedSentence;
            ServerSocket welcomeSocket = new ServerSocket(1562);
            Connection con = null;
          String url = "jdbc:mysql://localhost:3306/";
          String db = "users";
          String driver = "com.mysql.jdbc.Driver";
          String user = "root";
          String pass = "";
          System.out.println("************************************************");
          System.out.println("*** Intranet File Server has been started ***");
          System.out.println("************************************************");

            while (true) {
             System.out.println("Waiting for new connection ...");
             
             Socket connectionSocket = welcomeSocket.accept();
            
             BufferedReader inFromClient = new BufferedReader(new InputStreamReader(connectionSocket.getInputStream()));
             BufferedReader inFromClient1 = new BufferedReader(new InputStreamReader(connectionSocket.getInputStream()));
             DataOutputStream outToClient = new DataOutputStream(connectionSocket.getOutputStream());
             clientSentence = inFromClient.readLine(); 
             clientpassword = inFromClient.readLine();
             //String viewfilereq = inFromClient1.readLine();
             
             //ObjectInputStream inFromClient3 = new ObjectInputStream(connectionSocket.getInputStream());
             
             System.out.println("Received User Name: " + clientSentence);
             System.out.println("Received Password: " + clientpassword);
             //System.out.println("Received view directory request from " + viewfilereq);
             
             Class.forName(driver).newInstance();
             con = DriverManager.getConnection(url+db, user, pass);
             Statement st = con.createStatement(); //should not use WHERE EML='clientSentence' AND PSW='clientpassword'
			 ResultSet res = st.executeQuery("SELECT * FROM  visitor WHERE EML = '" + clientSentence + "' AND PSW = '" +clientpassword + "'");
              
             /*String path = "/home/proj/Desktop/";
             String com = path.concat(clientSentence);
             File folder=new File(com); */
             while (res.next()) { 
             String u = res.getString("EML");
             String p = res.getString("PSW");
             if (clientSentence.equals(u) && clientpassword.equals(p)){
             capitalizedSentence = "Welcome "+clientSentence+" to Intranet File Server. Choose your options : 1-Upload 2-View files 3-Download 4-Change password 5-Logout\n";
             System.out.println(clientSentence+" is logged in...");
             outToClient.writeBytes(capitalizedSentence); 
           //saveFile(clientfilepath);
             } // if ends
            
            else{
             System.out.println(clientSentence+" is not an authorized user...");
             capitalizedSentence = "Sorry \n";
             outToClient.writeBytes(capitalizedSentence); 
            }    // else ends
      

          } // can we add file transfer code here ? // db while loop ends
         con.close();
     }
   } 
      catch (Exception e) {
        e.printStackTrace();
        }
    }
 
 private void saveFile(Socket clientfilepath) throws Exception {
        ObjectOutputStream oos = new ObjectOutputStream(clientfilepath.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(clientfilepath.getInputStream());
        FileOutputStream fos = null;
        FileOutputStream location = null;
        byte [] buffer = new byte[BUFFER_SIZE];

        // 1. Read file name.
        Object o = ois.readObject();

        if (o instanceof String) { 
            // here append the dir path + dir name of user for example - "/home/proj/Desktop/ + Abhilash/"
            File dir = new File("/home/proj/Desktop/");
            fos = new FileOutputStream(new File(dir,o.toString()));
            //location = new FileOutputStream(new File(dir,fos));
            
        } else {
            throwException("Something is wrong");
        }

        // 2. Read file to the end.
        Integer bytesRead = 0;

        do {
            o = ois.readObject();

            if (!(o instanceof Integer)) {
                throwException("Something is wrong");
            }

            bytesRead = (Integer)o;

            o = ois.readObject();

            if (!(o instanceof byte[])) {
                throwException("Something is wrong");
            }

            buffer = (byte[])o;

            // 3. Write data to output file.
            fos.write(buffer, 0, bytesRead);
          
        } while (bytesRead == BUFFER_SIZE);
        
        System.out.println("File transfer success");
        
        fos.close();

        ois.close();
        oos.close();
    } 

 public static void throwException(String message) throws Exception {
        throw new Exception(message);
    }

    public static void main(String[] args) {
        new TCPServer().start();
    }
} // class ends
