package news;
public interface Converter<R> {
    public NewsResponse convert(R val);
}
