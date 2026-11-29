package github.jodevnull.emitweaks;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.util.GsonHelper;

import java.util.List;

public class EmitUtils
{
    public static List<String> getStringList(JsonObject object, String key) {
        if (object.has(key)) {
            final var value = object.get(key);

            if (GsonHelper.isStringValue(value))
                return List.of(value.getAsString());

            else if (value.isJsonArray())
                return value.getAsJsonArray()
                    .asList()
                    .stream()
                    .map(JsonElement::getAsString).toList();
        }

        return List.of();
    }
}
