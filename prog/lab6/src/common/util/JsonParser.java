package common.util;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import common.model.MusicBand;

/**
 * gson based util for serializing MusicBand arrays to/from json
 * uses custom adapter for LocalDateTime fields
 */
public class JsonParser {

    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(java.time.LocalDateTime.class, new LocalDateTimeAdapter())
            .setPrettyPrinting()
            .create();

    /**
     * converts array of bands to json string for file storage
     * @param bands array of MusicBand objects
     * @return formatted json string
     */
    public static String toJson(MusicBand[] bands) { return gson.toJson(bands); }

    /**
     * parses json string into array of MusicBand objects
     * @param json input string in valid json format
     * @return deserialized array of bands
     */
    public static MusicBand[] fromJsonArray(String json) { return gson.fromJson(json, MusicBand[].class); }
}