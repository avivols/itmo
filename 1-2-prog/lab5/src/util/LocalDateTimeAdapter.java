package util;

import com.google.gson.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Adapter between LocalDateTime and Gson
 */
public class LocalDateTimeAdapter implements JsonSerializer<LocalDateTime>, JsonDeserializer<LocalDateTime>{

    // format of the date 2026-03-02T15:40:00
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    /**
     * serializes LocalDateTime object to a Json string
     * @param date the object to serialize
     * @param type the type of the source object
     * @param context serialization context
     * @return JsonPrimitive
     */
    @Override
    public JsonElement serialize(LocalDateTime date, Type type, JsonSerializationContext context){
        return new JsonPrimitive(date.format(FORMATTER));
    }

    /**
     * deserializes a Json string to a LocalDateTime object
     * @param json the JsonElement containing date string
     * @param type type of final object
     * @param context deserialization context
     * @return LocalDateTime
     */
    @Override
    public LocalDateTime deserialize(JsonElement json, Type type, JsonDeserializationContext context){
        return LocalDateTime.parse(json.getAsString(), FORMATTER);
    }
}
