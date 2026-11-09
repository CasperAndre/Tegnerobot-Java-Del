/**
 * This class sends a drawing to the PLC one command at a time.
 */
import java.util.ArrayList;

public class SendToPLC {
    /**
     * This method connects to the PLC and sends the drawing by one command each time the PLC says READY.
     * If a command already ends with | it is sent just as it is.
     */
    public static void send(ArrayList<ArrayList<String>> syntaxList, String hostname, int port) {
        RobotClient client = new RobotClient(hostname, port);
        client.connect();
        if (!client.isConnected()) {
            System.out.println("Could not connect to the PLC at " + hostname + ", port " + port);
            return;
        } System.out.println("Connected to the PLC");

        int commandsSent = 0;
        for (int i = 0; i < syntaxList.size(); i++) {
            for (int j = 0; j < syntaxList.get(i).size(); j++) {
                if (!waitForReady(client)) {
                    client.disconnect();
                    return;
                }
                String command = syntaxList.get(i).get(j);
                client.write(command);
                commandsSent++;
                System.out.println("Command " + commandsSent + " sent: " + command);
            }
        }

        if (waitForReady(client)) {
            client.write("DONE|");
            System.out.println("All " + commandsSent + " commands sent. Told the PLC: DONE");
        } client.disconnect();
    }
    /**
     * Here we wait until the PLC says READY.
     * returns true if the PLC said READY and false if something else happened.
     */
    private static boolean waitForReady(RobotClient client) {
        String answer = client.read();
        if (answer == null) {
            System.out.println("The PLC hung up");
            return false;
        }
        if (!answer.equals("READY")) {
            System.out.println("Expected READY from the PLC, but got: " + answer);
            return false;
        }
        return true;
    }
}
