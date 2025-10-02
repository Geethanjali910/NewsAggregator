package Gnews;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class GnewsResponse {
    public Information information;
    public int totalArticles;
    public List<Article> articles;
}

@Getter
@Setter
@ToString
@EqualsAndHashCode
class Information {
    public RealTimeArticles realTimeArticles;
}

@Getter
@Setter
@ToString
@EqualsAndHashCode
class RealTimeArticles {
    public String message;
}

@Getter
@Setter
@ToString
@EqualsAndHashCode
class Article {
    public String id;
    public String title;
    public String description;
    public String content;
    public String url;
    public String image;
    public String publishedAt;
    public String lang;
    public Source source;
}

@Getter
@Setter
@ToString
@EqualsAndHashCode
class Source {
    public String id;
    public String name;
    public String url;
    public String country;
}

