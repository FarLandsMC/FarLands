package net.farlands.sanctuary.util;

import net.farlands.sanctuary.data.Rank;
import net.farlands.sanctuary.data.struct.OfflineFLPlayer;
import net.farlandsmc.componentutils.ComponentColor;
import net.farlandsmc.componentutils.ComponentUtils;
import net.farlandsmc.componentutils.MiniMessageWrapper;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TranslatableComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

import org.bukkit.Location;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * FarLands-specific component utities that don't fit into the ComponentUtils library.
 */
public class ComponentUtilsExt {

    public static MiniMessageWrapper farlandsParser(OfflineFLPlayer flp) {
        return MiniMessageWrapper.builder()
            .gradients(flp.rank.specialCompareTo(Rank.ADEPT) >= 0)
            .hexColors(flp.rank.specialCompareTo(Rank.ADEPT) >= 0)
            .standardColors(flp.rank.specialCompareTo(Rank.ADEPT) >= 0)
            .legacyColors(flp.rank.specialCompareTo(Rank.ADEPT) >= 0)
            .advancedTransformations(flp.rank.isStaff())
            .removeColors(true, NamedTextColor.BLACK)
            .removeTextDecorations(TextDecoration.OBFUSCATED)
            .placeholderResolver(TagResolver.empty())
            .preventLuminanceBelow(16)
            .build();
    }

    /**
     * Parse a string using MiniMessage or Legacy into components, depending on flp's permissions
     * <p>
     * (Adept+ and staff)
     *
     * @param message The message to parse
     * @param flp     The sender of the message
     */
    @Contract(pure = true)
    public static Component parse(String message, OfflineFLPlayer flp) {
        return ComponentUtilsExt.farlandsParser(flp).mmParse(message);
    }

    /**
     * Parse a string using MiniMessage or Legacy into components using all features
     *
     * @param message The message to parse
     */
    @Contract(pure = true)
    public static Component parse(String message) {
        return MiniMessageWrapper.builder()
            .gradients(true)
            .hexColors(true)
            .standardColors(true)
            .legacyColors(true)
            .advancedTransformations(true)
            .preventLuminanceBelow(0)
            .build()
            .mmParse(message);
    }

    /**
     * Get a component that does `/chain {gm3} {tl x y z}` for a location with `x y z` as the base
     *
     * @param loc The destination
     */
    @Contract(pure = true)
    public static Component staffTp(Location loc) {
        int x = loc.getBlockX();
        int y = loc.getBlockY();
        int z = loc.getBlockZ();
        return ComponentUtils.command(
            "/chain {gm3} {tl %d %d %d}".formatted(x, y, z),
            ComponentColor.aqua(x + " " + y + " " + z),
            Component.text("Click to teleport to this location")
        );
    }
}
