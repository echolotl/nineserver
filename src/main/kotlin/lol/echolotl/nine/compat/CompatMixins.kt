package lol.echolotl.nine.compat

import net.fabricmc.loader.api.FabricLoader
import org.objectweb.asm.tree.ClassNode
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin
import org.spongepowered.asm.mixin.extensibility.IMixinInfo

class CompatMixins : IMixinConfigPlugin {
    override fun onLoad(mixinPackage: String?) {
        return;
    }

    override fun getRefMapperConfig(): String? {
        return null
    }

    override fun shouldApplyMixin(targetClassName: String?, mixinClassName: String?): Boolean {
        return when (mixinClassName) {
            "lol.echolotl.nine.compat.discordmcchat.mixin.MixinChatMessage" -> {
                val fabricLoader = FabricLoader.getInstance();
                if (fabricLoader.isModLoaded("discordmcchat")) {
                    if (fabricLoader.getModContainer("discordmcchat").get().metadata.version.toString()
                            .startsWith("3.0.0-beta")
                    ) {
                        return true;
                    } else {
                        lol.echolotl.nine.Nine.LOGGER.warn("DMCC is not a compatible version! Please use a 3.0.0-beta version.");
                        return false;
                    }
                } else {
                    return false;
                }
            }

            else -> true
        }
    }

    override fun acceptTargets(
        myTargets: Set<String?>?,
        otherTargets: Set<String?>?
    ) {
        return;
    }

    override fun getMixins(): List<String?>? {
        return null
    }

    override fun preApply(
        targetClassName: String?,
        targetClass: ClassNode?,
        mixinClassName: String?,
        mixinInfo: IMixinInfo?
    ) {
        return;
    }

    override fun postApply(
        targetClassName: String?,
        targetClass: ClassNode?,
        mixinClassName: String?,
        mixinInfo: IMixinInfo?
    ) {
        return
    }
}