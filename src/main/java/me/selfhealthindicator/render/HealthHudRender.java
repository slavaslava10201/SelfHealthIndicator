package me.selfhealthindicator.render;

import me.selfhealthindicator.config.ModConfig;
import me.selfhealthindicator.util.ColorUtil;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EntityType;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

public class HealthHudRender {
    private long lastAttack = 0L;
    private final ModConfig config;
    private final MinecraftClient client;

    public HealthHudRender(ModConfig config) {
        this.config = config;
        this.client = MinecraftClient.getInstance();
        this.register();
    }

    public void register() {
        HudElementRegistry.addFirst(
            Identifier.of("selfhealthindicator", "self_health_render"),
            this::render
        );
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (entity.getType() != EntityType.PLAYER) {
                this.lastAttack = 0L;
                return ActionResult.PASS;
            }
            this.lastAttack = System.currentTimeMillis();
            return ActionResult.PASS;
        });
    }

    private void render(DrawContext context, RenderTickCounter tickCounter) {
        if (!this.config.enabled) {
            return;
        }
        if (this.getLeft() > this.config.targetDelay) {
            return;
        }
        if (this.client.player == null) {
            return;
        }

        int hp = (int) this.client.player.getHealth();
        Text text = Text.literal(String.valueOf(hp)).formatted(ColorUtil.getColor(hp));

        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();
        int halfTextWidth = this.client.textRenderer.getWidth(text) / 2;
        int halfTextHeight = this.client.textRenderer.fontHeight / 2;
        int x = (int) (width * this.config.relativeX);
        int y = (int) (height * this.config.relativeY);
        float scale = hp < 10 ? this.config.lowHpScale : this.config.normalScale;

        Matrix3x2fStack matrices = context.getMatrices();
        matrices.pushMatrix();
        matrices.translate(x, y);
        matrices.scale(scale);
        matrices.translate(-x, -y);
        context.drawTextWithShadow(this.client.textRenderer, text, x - halfTextWidth, y - halfTextHeight, -1);
        matrices.popMatrix();
    }

    private long getLeft() {
        return System.currentTimeMillis() - this.lastAttack;
    }
}
