package lol.echolotl.nine.client.gui.components

import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.network.chat.Component

abstract class ExpandableButton(
    x: Int, y: Int, width: Int, height: Int, message: Component, onPress: OnPress,
    createNarration: CreateNarration
) : Button(x, y, width, height, message, onPress, createNarration) {
    var open: Boolean = false
    var showChevron: Boolean = false
    var contentWidth: Int = this.width - 3
    var contentHeight: Int = this.height - 3
    protected var minecraft: Minecraft = Minecraft.getInstance()

    final override fun extractContents(
        graphics: GuiGraphicsExtractor,
        mouseX: Int,
        mouseY: Int,
        a: Float
    ) {
        this.extractDefaultSprite(graphics)

        renderContent(graphics)

        if (showChevron) {
            graphics.text(
                minecraft.font,
                if (this.open) "<" else ">",
                this.x + this.width - 8,
                this.y + this.height / 2 - minecraft.font.lineHeight / 2,
                0xFFFFFFFF.toInt()
            )
        }
    }

    protected abstract fun renderContent(graphics: GuiGraphicsExtractor)
}

