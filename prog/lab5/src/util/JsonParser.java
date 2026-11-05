package util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.MusicBand;

/**
 * Util for working with JSON using Gson
 */
public class JsonParser {
    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(java.time.LocalDateTime.class, new LocalDateTimeAdapter())
            .setPrettyPrinting()
            .create();

    /**
     * @param bands array of MusicBand objects to serialize
     * @return JSON string
     */
    public static String toJson(MusicBand[] bands){
        return gson.toJson(bands);
    }

    /**
     * @param band MusicBand object to serialize
     * @return JSON string representation of the object
     */
    public static String toJson(MusicBand band) {
        return gson.toJson(band);
    }

    /**
     * @param json JSON string to deserialize
     * @return array of MusicBand objects parsed from JSON
     */
    public static MusicBand[] fromJsonArray(String json) {
        return gson.fromJson(json, MusicBand[].class);
    }

    /**
     * @param json JSON string to deserialize
     * @return MusicBand object parsed from JSON
     */
    public static MusicBand fromJson(String json) {
        return gson.fromJson(json, MusicBand.class);
    }


}
