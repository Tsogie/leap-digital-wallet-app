package otgon.terminal.simulator;

import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TerminalSimulator {

    public static void main(String[] args) {
        try {
            
            File qrFile = new File("C:\\Users\\otgon\\OneDrive\\Desktop\\leap-digital-wallet-app\\Leap-wallet-reader-ui\\Terminal-Simulator\\src\\main\\resources\\code3.png");
            BufferedImage bufferedImage = ImageIO.read(qrFile);

            //Decode 
            LuminanceSource source = new BufferedImageLuminanceSource(bufferedImage);
            BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));
            Result result = new MultiFormatReader().decode(bitmap);

            String jwtToken = result.getText();
            System.out.println("Decoded JWT from QR: " + jwtToken);

            //amount to deduct
            double fareAmount = 2.99;

            //request
            HttpClient client = HttpClient.newHttpClient();
            String backendUrl = "http://localhost:3000/api/qrcode/redeem"; 

            String requestBody = "{ \"token\": \"" + jwtToken + "\", \"fare\": " + fareAmount + " }";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(backendUrl))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("Backend response: " + response.body());

        } catch (NotFoundException e) {
            System.err.println("QR code not found in the image!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
