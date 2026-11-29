package github.jodevnull.emitweaks.mixin.emi;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.config.SidebarType;
import dev.emi.emi.runtime.EmiSidebars;
import github.jodevnull.emitweaks.features.EmiCategories;
import org.spongepowered.asm.mixin.Mixin;

import java.util.List;

@Mixin(value = EmiSidebars.class, remap = false)
public class MixinEmiSidebars
{
    @WrapMethod(method = "getStacks")
    private static List<? extends EmiIngredient> getStacks(SidebarType type, Operation<List<? extends EmiIngredient>> original) {
        final var result = original.call(type);

        if (result.isEmpty() && type.ordinal() == 8 /* may break */) {
            return EmiCategories.categories;
        }

        return result;
    }
}
