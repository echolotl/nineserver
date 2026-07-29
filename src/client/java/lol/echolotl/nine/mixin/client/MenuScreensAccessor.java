package lol.echolotl.nine.mixin.client;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.inventory.MenuType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

// Because you can't register over a menu type, we just have to forcibly replace it.
// This is so we can access the screens field=
@Mixin(MenuScreens.class)
public interface MenuScreensAccessor {
    @Accessor("SCREENS")
    static Map<MenuType<?>, MenuScreens.ScreenConstructor<?, ?>> nine$getScreens() {
        throw new AssertionError(); // The mixin is defined in the json, so this will never be triggered
    }
}
