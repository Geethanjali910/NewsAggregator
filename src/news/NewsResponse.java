package news;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.*;

import java.util.List;

@Getter
@Builder
@ToString
@EqualsAndHashCode
@JsonDeserialize(builder = NewsResponse.NewsResponseBuilder.class)
public class NewsResponse {
    @JsonProperty("status")
    private String status;
    @JsonProperty("totalResults")
    private int totalResults;
    @JsonProperty("articles")
    private List<Article> articles;
}
