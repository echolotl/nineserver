package lol.echolotl.nine.client.gui.screens

import lol.echolotl.nine.Nine
import lol.echolotl.nine.client.gui.components.ColorSpriteButton
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.SpriteIconButton
import net.minecraft.client.gui.components.Tooltip
import net.minecraft.client.gui.screens.inventory.AnvilScreen
import net.minecraft.client.input.MouseButtonEvent
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.inventory.AnvilMenu
import kotlin.random.Random

class TextFormattingAnvilScreen(menu: AnvilMenu, inventory: Inventory, title: Component) :
    AnvilScreen(menu, inventory, title) {

    sealed class FormatType {
        object Bold : FormatType()
        object Italic : FormatType()
        object Underline : FormatType()
        object Strikethrough : FormatType()
        object Obfuscated : FormatType()
        data class Color(val color: Int) : FormatType()
    }

    override fun mouseClicked(event: MouseButtonEvent, doubleClick: Boolean): Boolean {
        val result = super.mouseClicked(event, doubleClick)
        // deselect the buttons
        focused = null
        return result
    }

    override fun init() {
        super.init()

        fun buildButton(text: Component, sprite: Identifier, onPress: Button.OnPress): SpriteIconButton {
            // TODO: add translatable components and narration
            val button: SpriteIconButton =
                SpriteIconButton.builder(text, onPress, true).size(16, 16).sprite(sprite, 8, 8).build()
            button.setTooltip(Tooltip.create(text))
            return button
        }

        val bold = buildButton(Component.literal("Bold"), Identifier.fromNamespaceAndPath(Nine.MOD_ID, "bold")) { _ ->
            formatText(
                FormatType.Bold
            )
        }
        val italic =
            buildButton(Component.literal("Italic"), Identifier.fromNamespaceAndPath(Nine.MOD_ID, "italic")) { _ ->
                formatText(
                    FormatType.Italic
                )
            }
        val underline = buildButton(
            Component.literal("Underline"),
            Identifier.fromNamespaceAndPath(Nine.MOD_ID, "underline")
        ) { _ -> formatText(FormatType.Underline) }
        val strikethrough = buildButton(
            Component.literal("Strikethrough"),
            Identifier.fromNamespaceAndPath(Nine.MOD_ID, "strikethrough")
        ) { _ -> formatText(FormatType.Strikethrough) }
        val obfuscated = buildButton(
            Component.literal("Obfuscated"),
            Identifier.fromNamespaceAndPath(Nine.MOD_ID, "obfuscated")
        ) { _ -> formatText(FormatType.Obfuscated) }

        // Now we build the color button manually
        lateinit var color: ColorSpriteButton
        color = ColorSpriteButton.builder(Component.literal("Color")) { _ ->
            val randomColor = 0xFF000000.toInt() or Random.nextInt(0x1000000)
            color.setColor(randomColor)
            formatText(FormatType.Color(randomColor))
        }.size(16, 16).build()
        color.setTooltip(Tooltip.create(Component.literal("Color")))
        bold.setPosition(this.leftPos + this.imageWidth + 4, this.topPos + 4)
        italic.setPosition(bold.x, bold.y + bold.height + 2)
        underline.setPosition(italic.x, italic.y + italic.height + 2)
        strikethrough.setPosition(underline.x, underline.y + underline.height + 2)
        obfuscated.setPosition(strikethrough.x, strikethrough.y + strikethrough.height + 2)
        color.setPosition(obfuscated.x, obfuscated.y + obfuscated.height + 2)

        this.addRenderableWidget(bold)
        this.addRenderableWidget(italic)
        this.addRenderableWidget(underline)
        this.addRenderableWidget(strikethrough)
        this.addRenderableWidget(obfuscated)
        this.addRenderableWidget(color)
    }


    fun formatText(formatType: FormatType) {
        when (formatType) {
            is FormatType.Color -> Unit
            else -> Unit
        }
    }
}