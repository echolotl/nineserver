package lol.echolotl.nine.client.gui.screens

import lol.echolotl.nine.Nine
import lol.echolotl.nine.client.gui.components.ColorSpriteButton
import lol.echolotl.nine.client.gui.components.ExpandableButton
import lol.echolotl.nine.client.gui.components.SpriteChevronButton
import lol.echolotl.nine.mixin.client.AnvilScreenAccessor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.SpriteIconButton
import net.minecraft.client.gui.components.Tooltip
import net.minecraft.client.gui.screens.inventory.AnvilScreen
import net.minecraft.client.input.MouseButtonEvent
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.inventory.AnvilMenu

class TextFormattingAnvilScreen(menu: AnvilMenu, inventory: Inventory, title: Component) :
    AnvilScreen(menu, inventory, title) {

    sealed class FormatType {
        object Bold : FormatType()
        object Italic : FormatType()
        object Underline : FormatType()
        object Strikethrough : FormatType()
        object Obfuscated : FormatType()
        data class Color(val color: Int) : FormatType()
        data class ShadowColor(val color: Int) : FormatType()
        data class Gradient(val colors: List<Color>, val phase: Float?) : FormatType()
        data class Rainbow(val phase: Float) : FormatType()
        data class Pride(val flag: String, val phase: Float) : FormatType()
    }

    sealed class InsertType {
        data class Player(val username: String) : InsertType()
        data class Item(val itemId: String) : InsertType()
        object Newline : InsertType()
    }

    private var colorBtnColor: Int? = null
    private var shadowBtnColor: Int? = null
    private var activeColorButton: ExpandableButton? = null

    override fun mouseClicked(event: MouseButtonEvent, doubleClick: Boolean): Boolean {
        val result = super.mouseClicked(event, doubleClick)
        // deselect the buttons
        focused = null
        return result
    }

    override fun init() {
        super.init()
        // Allow MiniMessage tags beyond vanilla's 50-char raw input cap.
        anvilNameBox().setMaxLength(1024)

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
        lateinit var shadowColor: ColorSpriteButton
        lateinit var gradient: SpriteChevronButton
        lateinit var insert: SpriteChevronButton

        color = ColorSpriteButton.builder(Component.literal("Color")) { _ ->
            if (activeColorButton == color) {
                color.open = !color.open
            } else {
                shadowColor.open = false
                gradient.open = false
                insert.open = false
                color.open = true
                activeColorButton = color
            }
            formatText(FormatType.Color(colorBtnColor ?: 0xFFFFFF))
        }.size(24, 16).spriteSize(12, 12).build()

        color.color = colorBtnColor
        color.setTooltip(Tooltip.create(Component.literal("Color")))
        color.showChevron = true

        shadowColor = ColorSpriteButton.builder(Component.literal("Shadow Color")) { _ ->
            if (activeColorButton == shadowColor) {
                shadowColor.open = !shadowColor.open
            } else {
                color.open = false
                gradient.open = false
                insert.open = false
                shadowColor.open = true
                activeColorButton = shadowColor
            }
            formatText(FormatType.ShadowColor(shadowBtnColor ?: 0xFFFFFF))
        }.size(24, 16).spriteSize(13, 13).build()

        shadowColor.color = shadowBtnColor
        shadowColor.setTooltip(Tooltip.create(Component.literal("Shadow Color")))
        shadowColor.showChevron = true
        shadowColor.isShadow = true

        gradient = SpriteChevronButton.builder(Component.literal("Gradient")) { _ ->
            if (activeColorButton == gradient) {
                gradient.open = !gradient.open
            } else {
                color.open = false
                shadowColor.open = false
                insert.open = false
                gradient.open = true
                activeColorButton = gradient
            }
        }.size(24, 16).spriteSize(8, 8).sprite(Identifier.fromNamespaceAndPath(Nine.MOD_ID, "gradient"))
            .build()

        gradient.setTooltip(Tooltip.create(Component.literal("Gradient")))
        gradient.showChevron = true

        insert = SpriteChevronButton.builder(Component.literal("Insert")) { _ ->
            if (activeColorButton == insert) {
                insert.open = !insert.open
            } else {
                color.open = false
                shadowColor.open = false
                gradient.open = false
                insert.open = true
                activeColorButton = insert
            }
        }.size(24, 16).spriteSize(8, 8).sprite(Identifier.fromNamespaceAndPath(Nine.MOD_ID, "insert"))
            .build()

        insert.setTooltip(Tooltip.create(Component.literal("Insert")))
        insert.showChevron = true


        bold.setPosition(this.leftPos + this.imageWidth + 4, this.topPos + 4)
        italic.setPosition(bold.x, bold.y + bold.height + 2)
        underline.setPosition(italic.x, italic.y + italic.height + 2)
        strikethrough.setPosition(underline.x, underline.y + underline.height + 2)
        obfuscated.setPosition(strikethrough.x, strikethrough.y + strikethrough.height + 2)
        color.setPosition(obfuscated.x, obfuscated.y + obfuscated.height + 2)
        shadowColor.setPosition(color.x, color.y + color.height + 2)
        gradient.setPosition(shadowColor.x, shadowColor.y + shadowColor.height + 2)
        insert.setPosition(gradient.x, gradient.y + gradient.height + 2)

        this.addRenderableWidget(bold)
        this.addRenderableWidget(italic)
        this.addRenderableWidget(underline)
        this.addRenderableWidget(strikethrough)
        this.addRenderableWidget(obfuscated)
        this.addRenderableWidget(color)
        this.addRenderableWidget(shadowColor)
        this.addRenderableWidget(gradient)
        this.addRenderableWidget(insert)
    }


    private fun anvilNameBox() = (this as AnvilScreenAccessor).`nine$getName`()

    private fun colorHex(color: Int): String = "#%06X".format(color and 0xFFFFFF)

    private fun insertTag(prefix: String, suffix: String = prefix) {
        val editBox = anvilNameBox()
        val selectedText = editBox.highlighted
        if (selectedText.isEmpty()) return
        val wrappedText = "$prefix$selectedText$suffix"
        editBox.insertText(wrappedText)
    }

    fun formatText(formatType: FormatType) {
        when (formatType) {
            FormatType.Bold -> insertTag("<b>", "</b>")
            FormatType.Italic -> insertTag("<i>", "</i>")
            FormatType.Underline -> insertTag("<u>", "</u>")
            FormatType.Strikethrough -> insertTag("<st>", "</st>")
            FormatType.Obfuscated -> insertTag("<obf>", "</obf>")
            is FormatType.Color -> insertTag("<color:${colorHex(formatType.color)}>", "</color>")
            is FormatType.ShadowColor -> insertTag("<shadow:${colorHex(formatType.color)}>", "</shadow>")
            is FormatType.Gradient -> {
                if (formatType.colors.isEmpty()) return
                val gradientColors = formatType.colors.joinToString(":") { colorHex(it.color) }
                val phaseSuffix = formatType.phase?.let { ":$it" }.orEmpty()
                insertTag("<gradient:$gradientColors$phaseSuffix>", "</gradient>")
            }

            is FormatType.Rainbow -> insertTag("<rainbow:${formatType.phase}>", "</rainbow>")
            is FormatType.Pride -> insertTag("<pride:${formatType.flag}:${formatType.phase}>", "</pride>")
        }
    }
}