import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.*;
import news.*;

public class Main {
    public static void main(String[] args) {

        NewsData newsData = new NewsData();

        List<List<String>> apis = Arrays.asList(
                List.of("https://newsapi.org/v2/everything?domains=wsj.com&apiKey=d2fda70eb68e46159bd8a48b9cd5af06", "news"),
                List.of("https://newsapi.org/v2/top-headlines?country=us&category=business&apiKey=d2fda70eb68e46159bd8a48b9cd5af06", "news"),
                List.of("https://newsapi.org/v2/everything?q=tesla&from=2025-09-02&sortBy=publishedAt&apiKey=d2fda70eb68e46159bd8a48b9cd5af06", "news"),
                List.of("https://newsapi.org/v2/everything?q=apple&from=2025-10-01&to=2025-10-01&sortBy=popularity&apiKey=d2fda70eb68e46159bd8a48b9cd5af06", "news"),
                List.of("https://newsapi.org/v2/top-headlines?sources=techcrunch&apiKey=d2fda70eb68e46159bd8a48b9cd5af06", "news"),
                List.of("https://gnews.io/api/v4/top-headlines?category=general&lang=en&country=us&max=10000&apikey=78d3237783056f8e4e4036b255788abc", "gnews")
        );

        List<CompletableFuture<NewsResponse>> responsesList =
                apis.stream().map(val -> newsData.fetchData(val.getFirst(), val.getLast())).toList();

        CompletableFuture.allOf(responsesList.toArray(new CompletableFuture[0]))
                .thenAccept(val -> {
                    List<NewsResponse> newsResponseList = responsesList.stream()
                            .map(CompletableFuture::join)
                            .filter(Objects::nonNull)
                            .toList();
                    for(NewsResponse news: newsResponseList) {
                        System.out.println("Source: " + news.getStatus() + ", Total Articles: " + news.getTotalResults());
                        for (Article article : news.getArticles()) {
                            System.out.println(" - " + article.getTitle());
                        }
                    }
                }).join();

    }
}