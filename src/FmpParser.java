import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
class FmpParser {
     private static final Gson gson = new Gson();

public static <T> List<T> parseList(String json, Class<T> cls) {
        Type type = TypeToken.getParameterized(List.class, cls).getType();
        return gson.fromJson(json, type);
    }

    public static <T> T parseObject(String json, Class<T> cls) {
        return gson.fromJson(json, cls);
    }
}

