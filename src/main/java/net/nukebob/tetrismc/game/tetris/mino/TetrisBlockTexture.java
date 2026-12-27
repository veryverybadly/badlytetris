package net.nukebob.tetrismc.game.tetris.mino;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import net.nukebob.tetrismc.TetrisMC;

import java.io.InputStream;
import java.util.Base64;

public final class TetrisBlockTexture {
    public static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(TetrisMC.MOD_ID, "textures/block/face.png");
    private static boolean loaded;

    public static void load() {
        if (loaded) return;

        try (InputStream input = TetrisBlockTexture.class.getResourceAsStream("/assets/tetrismc/custom/face.png.b64")) {
            if (input == null) throw new IllegalStateException("Embedded block texture not found");

            byte[] imageBytes = Base64.getDecoder().decode(input.readAllBytes());
            NativeImage image = NativeImage.read(imageBytes);
            Minecraft.getInstance().getTextureManager().register(TEXTURE, new DynamicTexture(() -> "Tetris photo block", image));
            loaded = true;
        } catch (Exception e) {
            TetrisMC.LOGGER.error("Could not load embedded Tetris block texture", e);
        }
    }

    public static boolean isLoaded() {
        return loaded;
    }
}
