import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("1 = LocalHost, 2 = Remote Server: ");
        int choice = input.nextInt();
        input.nextLine();

        SecurityTool target;

        if (choice == 1) {
            System.out.print("OS Name: ");
            String os = input.nextLine();
            target = new LocalIP(os);
        } else {
            System.out.print("Target IP: ");
            String ip = input.nextLine();
            System.out.print("Domain Name: ");
            String domain = input.nextLine();
            target = new RemoteServerTarget(ip, domain);
        }

        System.out.print("Start Port: ");
        int start = input.nextInt();
        System.out.print("End Port: ");
        int end = input.nextInt();

        target.scan(start, end);
        target.generateReport();

        input.close();
    }
}