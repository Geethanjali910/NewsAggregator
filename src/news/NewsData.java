package news;
import Gnews.GnewsConverter;
import Gnews.GnewsResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;


public class NewsData {

    private final HttpClient httpClient = HttpClient.newHttpClient();

    public CompletableFuture<NewsResponse> fetchData(String url, String source) {
        try {
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .GET()
                    .uri(URI.create(url))
                    .build();
            return httpClient.sendAsync(
                    httpRequest, HttpResponse.BodyHandlers.ofString())
                    .thenApply(HttpResponse::body)
                    .thenApply(val -> this.parseData(val, source))
                    .exceptionally(e -> {
                        System.out.println("Exception occured "+e);
                        return null;
                    });
        } catch(Exception e) {
            System.out.println("Failed to get data");
            return null;
        }
    }

    private <T> NewsResponse parseData(String jsonString, String source) {
        try {
            Class<T> classObj = NewsFactory.getNewsClass(source);
            ObjectMapper objectMapper = new ObjectMapper();
            T news = objectMapper.readValue(jsonString, classObj);
            Converter<T> converterFactory = NewsFactory.getConverterObject(source);
            return converterFactory.convert(news);
        } catch (JsonProcessingException e) {
            System.out.println("Failed to parse "+source+" data "+e);
            return null;
        }
    }

}
