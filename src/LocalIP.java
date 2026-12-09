public class LocalIP extends SecurityTool {

    private String OsName ;
    
    
    public LocalIP(String OsName) {
        super("127.0.0.1" , 100 );
        this.OsName = OsName; }

    @Override 
    public void generateReport(){
        System.out.println("--- Local Host Securty  Report " + OsName +" --- " ); 
        super.generateReport();


     if (!openports.isEmpty()) {
            System.out.println("[WARNING]-- Open ports detected on your local machine! Review running services.");
        } else {
            System.out.println("[SAFE]--- No open ports found in the scanned range.");
        }
    }

    
}