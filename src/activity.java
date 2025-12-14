import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class activity {

    public static void main(String[] args) {
        //tempat untuk kita bisa simpan username 
        String username = "";

        //buat bagian awal argsnya di cli 
        if (args.length == 0) {
            System.out.println("please input cmd");
            return;
        } else {
            username = args[0];
        }

        //url buat kita hit.
        String url = "https://api.github.com/users/" + username+ "/events";

        //disni kia mulai buat client atau 'kurrir'
        HttpClient Client = HttpClient.newHttpClient();

        //disni kita bikin paketnay mau kayak gimana requestany 
        HttpRequest req = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .header("Accept","application/json")
            .GET()
            .build();

        //disini kita bikin resonsenya mau kayak gimana

        try {
            HttpResponse<String> response = Client.send(
            req, 
            HttpResponse.BodyHandlers.ofString()
        );
        System.out.println("Status Code: " + response.statusCode());
            System.out.println("Isi Body: " + response.body());
        }catch (Exception e) {
            System.out.println("cannot get request" + e.getMessage());
        }
    }

}
