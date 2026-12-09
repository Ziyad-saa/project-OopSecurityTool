import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;

public class SecurityTool {

    private String TargetIp;
    private int TimeOut;
    protected ArrayList<Integer> openports;

    
    public SecurityTool(String TargetIp, int TimeOut) {
        setTargetIp(TargetIp);
        setTimeOut(TimeOut);
        this.openports = new ArrayList<Integer>();
    }

    
    public SecurityTool(String TargetIp) {
        this(TargetIp, 200);
    }

    // Getters and Setters - Encapsulation (Lab 4)
    public String getTargetIp() {
        return TargetIp;
    }

    public void setTargetIp(String targetIp) {
        if (targetIp == null || targetIp.isEmpty()) {
            throw new IllegalArgumentException("Target IP cannot be empty");
        } else {
            TargetIp = targetIp;
        }
    }

    public int getTimeOut() {
        return TimeOut;
    }

    public void setTimeOut(int timeOut) {
        if (timeOut < 0) {
            throw new IllegalArgumentException("Timeout cannot be negative");
        } else {
            TimeOut = timeOut;
        }
    }


    public boolean scan(int port) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(TargetIp, port), TimeOut);
            openports.add(port);
            return true; // Port is open
        } catch (Exception e) {
        return false;
        }
    }

    //overload
    public void scan(int startPort, int endPort) {
        for (int port = startPort; port <= endPort; port++) {
            scan(port);
        }
    }

    // override lab 7 
    public void generateReport() {
        System.out.println("Target IP: " + TargetIp);
        System.out.println("Open Ports: " + openports);
    }
}