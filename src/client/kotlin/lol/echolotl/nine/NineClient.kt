package lol.echolotl.nine

import lol.echolotl.nine.client.gui.screens.TextFormattingAnvilScreen
import lol.echolotl.nine.mixin.client.MenuScreensAccessor
import net.fabricmc.api.ClientModInitializer
import net.minecraft.client.gui.screens.MenuScreens
import net.minecraft.world.inventory.AnvilMenu
import net.minecraft.world.inventory.MenuType

class NineClient : ClientModInitializer {

    override fun onInitializeClient() {
        val screens = MenuScreensAccessor.getScreens()
        screens[MenuType.ANVIL] =
            MenuScreens.ScreenConstructor<AnvilMenu, TextFormattingAnvilScreen> { menu, inv, title ->
                TextFormattingAnvilScreen(menu, inv, title)
            }
    }
}