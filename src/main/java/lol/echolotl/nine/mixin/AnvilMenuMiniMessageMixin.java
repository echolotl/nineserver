package lol.echolotl.nine.mixin;

import lol.echolotl.nine.util.MiniMessageUtil;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringUtil;
import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.regex.Pattern;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMiniMessageMixin {
    @Unique
    private static final Pattern NINE$MINI_MESSAGE_TAG = Pattern.compile("^</?[!?#a-zA-Z][^<>]*>$");

    @Redirect(
            method = "setItemName",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/inventory/AnvilMenu;validateName(Ljava/lang/String;)Ljava/lang/String;"
            )
    )
    private static String nine$validateNameWithoutTagPenalty(String input) {
        String filtered = StringUtil.filterText(input);
        return nine$visibleLengthWithoutTags(filtered) <= 50 ? filtered : null;
    }

    @Unique
    private static int nine$visibleLengthWithoutTags(String input) {
        int length = 0;
        int index = 0;
        while (index < input.length()) {
            if (input.charAt(index) == '<') {
                int close = input.indexOf('>', index + 1);
                if (close != -1) {
                    String candidate = input.substring(index, close + 1);
                    if (NINE$MINI_MESSAGE_TAG.matcher(candidate).matches()) {
                        index = close + 1;
                        continue;
                    }
                }
            }
            length++;
            index++;
        }
        return length;
    }

    @Redirect(
            method = "createResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/network/chat/Component;literal(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;"
            )
    )
    private MutableComponent nine$formatAnvilResultName(String name) {
        return MiniMessageUtil.Companion.deserialize(name).copy();
    }
}
