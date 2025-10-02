package news;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.*;

@Getter
@Builder
@ToString
@EqualsAndHashCode
@JsonDeserialize(builder = Source.SourceBuilder.class)
public class Source {
    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
}
