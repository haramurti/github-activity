import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class activity {

    private static String extractValue(String json, String key) {
        String searchKey = "\"" + key + "\":\"";
        
        int start = json.indexOf(searchKey);        

        if (start == -1) {
            return null; 
        }

        start = start + searchKey.length();

        int end = json.indexOf("\"", start);

        return json.substring(start, end);
    }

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
        System.out.println("after translation");

        if (response.statusCode()==200){
            String json = response.body();
            if (json.equals("[]")) {
                    System.out.println("no activity");
                    return; 
                }

                String content = json.trim().substring(1, json.length() - 1);

                String[] events = content.split("(?<=\\}),(?=\\{)");

                System.out.println("=== Recent Activity for " + username + " ===");
                

                int limit = Math.min(events.length, 999);

                for (int i = 0; i < limit; i++) {
                    String event = events[i];
                    

                    String type = extractValue(event, "type");
                    String repoName = extractValue(event, "name");


                    if (type == null || repoName == null) continue;


                    String action;
                    switch (type) {
                        case "PushEvent":
                            action = "Pushed commits to";
                            break;
                        case "IssuesEvent":
                            action = "Opened a new issue in";
                            break;
                        case "WatchEvent":
                            action = "Starred";
                            break;
                        case "CreateEvent":
                            action = "Created a repository";
                            break;
                        case "ForkEvent":
                            action = "Forked";
                            break;
                        case "PullRequestEvent":
                            action = "Opened a Pull Request in";
                            break;
                        default:
                            action = type;
                            break;
                    }

                    System.out.println("- " + action + " " + repoName);
                }

        }
        }catch (Exception e) {
            System.out.println("cannot get request" + e.getMessage());
        }
    }

}

