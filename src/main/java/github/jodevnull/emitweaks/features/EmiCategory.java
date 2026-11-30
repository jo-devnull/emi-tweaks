package github.jodevnull.emitweaks.features;

import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.stack.TagEmiIngredient;
import dev.emi.emi.runtime.EmiDrawContext;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;

import java.util.List;

public class EmiCategory implements EmiIngredient
{
    private final TagEmiIngredient stack;

    public EmiCategory(TagEmiIngredient stack) {
        this.stack = stack;
    }

    public TagEmiIngredient getStack() {
        return this.stack;
    }

    @Override
    public List<EmiStack> getEmiStacks() {
        return stack.getEmiStacks();
    }

    @Override
    public EmiIngredient copy() {
        return new EmiCategory(stack);
    }

    @Override
    public long getAmount() {
        return stack.getAmount();
    }

    @Override
    public EmiIngredient setAmount(long l) {
        return this;
    }

    @Override
    public float getChance() {
        return stack.getChance();
    }

    @Override
    public EmiIngredient setChance(float v) {
        return this;
    }

    @Override
    public void render(GuiGraphics raw, int x, int y, float delta, int flags) {
        EmiDrawContext context = EmiDrawContext.wrap(raw);
        this.stack.render(context.raw(), x, y, delta, flags);
    }

    @Override
    public List<ClientTooltipComponent> getTooltip() {
        return stack.getTooltip();
    }
}