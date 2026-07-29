package lol.echolotl.nine.client.gui.components

import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.WidgetSprites
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier

class SpriteChevronButton(
    x: Int, y: Int, width: Int, height: Int, message: Component, onPress: Button.OnPress,
    createNarration: CreateNarration
) : ExpandableButton(x, y, width, height, message, onPress, createNarration) {
    companion object {
        fun builder(message: Component, onPress: Button.OnPress): Builder {
            return Builder(message, onPress)
        }

        class Builder(private val message: Component, private val onPress: Button.OnPress) {
            private var width: Int = 20
            private var height: Int = 20
            private var contentWidth: Int = this.width - 3
            private var contentHeight: Int = this.height - 3
            private var createNarration: CreateNarration = DEFAULT_NARRATION
            private var sprite: WidgetSprites? = null

            fun width(width: Int): Builder {
                this.width = width
                return this
            }

            fun height(height: Int): Builder {
                this.height = height
                return this
            }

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

            fun sprite(sprite: Identifier): Builder {
                this.sprite = WidgetSprites(sprite)
                return this
            }

            fun build(): SpriteChevronButton {
                return SpriteChevronButton(0, 0, width, height, message, onPress, createNarration).apply {
                    this.contentWidth = this@Builder.contentWidth
                    this.contentHeight = this@Builder.contentHeight
                    this.sprite = this@Builder.sprite
                }
            }
        }
    }

    var sprite: WidgetSprites? = null

    override fun renderContent(graphics: GuiGraphicsExtractor) {
        val sprite = this.sprite ?: return
        graphics.blitSprite(
            RenderPipelines.GUI_TEXTURED,
            sprite.get(this.isActive, this.isHoveredOrFocused),
            this.x + 4,
            this.y + 4,
            this.contentWidth,
            this.contentHeight,
            0xFFFFFFFF.toInt()
        )
    }
}

