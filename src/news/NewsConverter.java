package news;

public class NewsConverter implements Converter<NewsResponse>{

    @Override
    public NewsResponse convert(NewsResponse newsResponse) {
        return newsResponse;
    }
}
