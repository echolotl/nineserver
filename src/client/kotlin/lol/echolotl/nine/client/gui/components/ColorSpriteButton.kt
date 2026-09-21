package lol.echolotl.nine.client.gui.components

import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.network.chat.Component

class ColorSpriteButton(
    x: Int, y: Int, width: Int, height: Int, message: Component, onPress: OnPress,
    createNarration: CreateNarration
) : ExpandableButton(x, y, width, height, message, onPress, createNarration) {
    companion object {
        fun builder(message: Component, onPress: OnPress): Builder {
            return Builder(message, onPress)
        }

        class Builder(private val message: Component, private val onPress: OnPress) {
            private var width: Int = 20
            private var height: Int = 20
            private var contentWidth: Int = this.width - 3
            private var contentHeight: Int = this.height - 3
            private var createNarration: CreateNarration = DEFAULT_NARRATION


            fun spriteSize(width: Int, height: Int): Builder {
                this.contentWidth = width
                this.contentHeight = height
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
                return ColorSpriteButton(0, 0, width, height, message, onPress, createNarration).apply {
                    this.contentWidth = this@Builder.contentWidth
                    this.contentHeight = this@Builder.contentHeight
                }
            }
        }
    }

    var color: Int? = null
    var isShadow: Boolean = false

    override fun renderContent(graphics: GuiGraphicsExtractor) {
        if (isShadow) {
            graphics.outline(
                this.x + 3,
                this.y + 3,
                this.contentWidth - 3,
                this.contentHeight - 3,
                color ?: 0x99FFFFFF.toInt()
            )
        } else {
            graphics.fill(
                this.x + 4,
                this.y + 4,
                this.x + this.contentWidth,
                this.y + this.contentHeight,
                color ?: 0xFFFFFFFF.toInt()
            )
        }
    }
}