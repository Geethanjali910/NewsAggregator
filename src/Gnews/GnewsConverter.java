package Gnews;
import news.NewsResponse;
import news.Converter;

import java.util.ArrayList;
import java.util.List;

public class GnewsConverter implements Converter<Gnews.GnewsResponse>{

    @Override
    public NewsResponse convert(GnewsResponse gNews) {
        List<news.Article> articleList = new ArrayList<>();
        for(Article article: gNews.getArticles()) {
            Source source = article.getSource();
            news.Source newSource = news.Source.builder()
                    .id(source.getId())
                    .name(source.getName())
                    .build();
            news.Article newArticle = news.Article.builder()
                    .title(article.getTitle())
                    .description(article.getDescription())
                    .url(article.getUrl())
                    .urlToImage(article.getImage())
                    .publishedAt(article.getPublishedAt())
                    .content(article.getContent())
                    .source(newSource)
                    .build();
            articleList.add(newArticle);
        }
        return NewsResponse.builder()
                .totalResults(gNews.getTotalArticles())
                .articles(articleList)
                .build();
    }

}
