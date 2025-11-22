import java.io.*;
import java.net.*;
import java.net.ServerSocket;
import java.lang.*;

    public class Server extends Thread {
    public static final int PORT = 3353;
    public static final int BUFFER_SIZE = 100;

    @Override
    public void run() {
        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            while (true) {
                Socket s = serverSocket.accept();
                saveFile(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveFile(Socket socket) throws Exception {
     
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        ObjectInputStream username = new ObjectInputStream(socket.getInputStream()); // new

        FileOutputStream fos = null;
        FileOutputStream location = null;
        byte [] buffer = new byte[BUFFER_SIZE];
        Object o = ois.readObject();
        Object usr = username.readObject(); //new 
        System.out.println("User directory is "+usr);
        String str = "/home/proj/Desktop/"; //new
        String path = str + usr;     //new

        if (o instanceof String) { 
            // here append the dir path + dir name of user for example - "/home/proj/Desktop/ + Abhilash/"
            File dir = new File(path);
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
        new Server().start();
    }
}  
