package lol.echolotl.nine.client.gui.components

import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.AbstractSliderButton
import net.minecraft.client.gui.components.AbstractWidget
import net.minecraft.client.gui.narration.NarrationElementOutput
import net.minecraft.network.chat.Component

class HSLPicker(x: Int, y: Int, message: Component) : AbstractWidget(x, y, 200, 200, message) {
    var h: Float;
    var s: Float;
    var l: Float;

    var hSlider: AbstractSliderButton = AbstractSliderButton(x, y, 200, 24, message, 0.5);
    var sSlider: AbstractSliderButton;
    var lSlider: AbstractSliderButton;

    override fun extractWidgetRenderState(
        graphics: GuiGraphicsExtractor?,
        mouseX: Int,
        mouseY: Int,
        a: Float
    ) {
        TODO("Not yet implemented")
    }

    override fun updateWidgetNarration(output: NarrationElementOutput?) {
        TODO("Not yet implemented")
    }

    fun toHexString(): String {

    }

}