package github.jodevnull.emitweaks.features;

import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import dev.emi.emi.api.stack.TagEmiIngredient;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;

import java.util.List;

public class EmiCategories
{
    public static final List<EmiCategory> categories = Lists.newArrayList();

    public static JsonArray save() {
        JsonArray arr = new JsonArray();

        for (EmiCategory cat : categories) {
            final var stack = cat.getStack();

            if (stack != null) {
                arr.add(stack.key.location().toString());
            }
        }

        return arr;
    }

    public static void load(JsonArray arr) {
        categories.clear();

        for (JsonElement el : arr) {
            final String tag = el.getAsString();

            final var ingredient = new TagEmiIngredient(TagKey.create(Registries.ITEM, ResourceLocation.parse(tag)), 1);

            if (ingredient.isEmpty())
                continue;

            categories.add(new EmiCategory(ingredient));
        }
    }
}