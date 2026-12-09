public class RemoteServerTarget extends SecurityTool {

    private String DomainName ; 

    public RemoteServerTarget(String TargetIp, String DomainName) {
        super(TargetIp, 500);
        this.DomainName = DomainName;
    }

    @Override
    public void generateReport() {
        System.out.println("--- Remote Server Security Report for " + DomainName + " ---");
        super.generateReport();


        for (int port : openports) {
            if (port == 22 ) {
                System.out.println("[WARNING]-- SSH port 22 is open. Ensure secure configuration and strong passwords.");
            } else if (port == 80) {
                System.out.println("[INFO]--- Web server port 80 open. Ensure web applications are up-to-date and secure.");
            
            }else if (port == 3306) {
                System.out.println("[WARNING]-- Database port 3306 is open. Ensure database security and access controls.");
            } else if (port == 21) {
                System.out.println("[INFO]--- FTP port 21 is open. Ensure secure FTP configuration and strong credentials.");
            } else if (port == 25) {
                System.out.println("[INFO]--- SMTP port 25 is open. Ensure email server security and spam protection.");
            } else if (port == 53) {
                System.out.println("[INFO]--- DNS port 53 is open. Ensure DNS server security and proper configurations.");
            } else if (port == 443) {
                System.out.println("[INFO]--- HTTPS port 443 is open. Ensure SSL/TLS certificates are valid and up-to-date.");
            } else {
                System.out.println("[INFO]--- Port " + port + " is open. Review services running on this port for security best practices.");
            }
        }
    }
}
