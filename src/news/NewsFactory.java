package news;

import Gnews.GnewsConverter;
import Gnews.GnewsResponse;

public class NewsFactory {

    public static Converter getConverterObject(String source) {
        return switch (source) {
            case "gnews" -> new GnewsConverter();
            case "news" -> new NewsConverter();
            default -> new NewsConverter();
        };
    }

    public static Class getNewsClass(String source) {
        return switch (source) {
            case "gnews" ->  GnewsResponse.class;
            case "news" -> NewsResponse.class;
            default ->  NewsResponse.class;
        };
    }
}
