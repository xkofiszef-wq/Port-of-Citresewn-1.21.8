package shcm.shsupercm.fabric.citresewn.cit;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1937;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5321;
import net.minecraft.class_6880;

/**
 * Holds momentary information to be used for CITs' condition matching and type effects.
 */
public class CITContext {
    /**
     * The main item stack to check for the CIT.
     */
    public final class_1799 stack;

    /**
     * The item's containing world(defaults to {@link class_310#field_1687} if null)
     */
    public final class_1937 world;

    /**
     * The item's associated living entity if present. (null if not relevant)
     */
    public final class_1309 entity;

    /**
     * Cached enchantment map from {@link #stack}.
     * @see #enchantments()
     */
    private Map<class_2960, Integer> enchantments = null;

    public CITContext(class_1799 stack, class_1937 world, class_1309 entity) {
        this.stack = stack;
        this.world = world == null ? class_310.method_1551().field_1687 : world;
        this.entity = entity;
    }

    /**
     * @see #enchantments
     * @return a map of this context item's enchantments
     */
    public Map<class_2960, Integer> enchantments() {
        if (this.enchantments == null) {
            this.enchantments = new LinkedHashMap<>();
            /*? <1.21 {*/
            /*for (NbtElement nbtElement : stack.isOf(Items.ENCHANTED_BOOK) ? EnchantedBookItem.getEnchantmentNbt(stack) : stack.getEnchantments())
                this.enchantments.put(EnchantmentHelper.getIdFromNbt((NbtCompound) nbtElement), EnchantmentHelper.getLevelFromNbt((NbtCompound) nbtElement));
            *//*?} else {*/
            for (Map.Entry<class_6880<class_1887>, Integer> entry : class_1890.method_57532(stack).method_57539())
                this.enchantments.put(entry.getKey().method_40230().map(class_5321::method_29177).orElseGet(() -> class_2960.method_60654("unregistered")), entry.getValue());
            /*?}*/

        }
        return this.enchantments;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof CITContext that &&
                Objects.equals(this.stack, that.stack) &&
                Objects.equals(this.world, that.world) &&
                Objects.equals(this.entity, that.entity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stack, world, entity);
    }
}
