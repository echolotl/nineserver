package lol.echolotl.nine.client.gui.components

import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.network.chat.Component

class ColorSpriteButton(
    x: Int, y: Int, width: Int, height: Int, message: Component, onPress: Button.OnPress,
    createNarration: CreateNarration
) : Button(x, y, width, height, message, onPress, createNarration) {
    companion object {
        fun builder(message: Component, onPress: Button.OnPress): Builder {
            return Builder(message, onPress)
        }

        class Builder(private val message: Component, private val onPress: Button.OnPress) {
            private var width: Int = 20
            private var height: Int = 20
            private var createNarration: CreateNarration = DEFAULT_NARRATION

            fun width(width: Int): Builder {
                this.width = width
                return this
            }

            fun height(height: Int): Builder {
                this.height = height
                return this
            }

            fun size(width: Int, height: Int): Builder {
                this.width = width
                this.height = height
                return this
            }

            fun createNarration(createNarration: CreateNarration): Builder {
                this.createNarration = createNarration
                return this
            }

            fun build(): ColorSpriteButton {
                return ColorSpriteButton(0, 0, width, height, message, onPress, createNarration)
            }
        }
    }

    var color: Int? = null
    override fun extractContents(
        graphics: GuiGraphicsExtractor,
        mouseX: Int,
        mouseY: Int,
        a: Float
    ) {
        this.extractDefaultSprite(graphics)
        graphics.fill(
            this.x + 3,
            this.y + 3,
            this.x + this.width - 3,
            this.y + this.height - 3,
            color ?: 0xFFFFFFFF.toInt()
        )
    }

    fun setColor(color: Int) {
        this.color = color
    }


}