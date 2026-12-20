package me.selfhealthindicator.command;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.context.CommandContext;
import me.selfhealthindicator.config.ModConfig;
import me.shedaniel.autoconfig.AutoConfig;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.text.Text;

public class ModCommand {
    private final ModConfig config;

    public ModCommand(ModConfig config) {
        this.config = config;
        this.register();
    }

    private void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("selfhealthindicator")
                .then(ClientCommandManager.literal("toggle").executes(ctx -> {
                    this.config.enabled = !this.config.enabled;
                    String msg = this.config.enabled ? "§aМод включён" : "§cМод выключен";
                    this.sendText(ctx, msg);
                    return 1;
                }))
                .then(ClientCommandManager.literal("relativeX")
                    .then(ClientCommandManager.argument("value", FloatArgumentType.floatArg(0.0f, 1.0f))
                        .executes(ctx -> {
                            this.config.relativeX = ctx.getArgument("value", Float.class);
                            this.sendText(ctx, this.setValueText(this.config.relativeX));
                            return 1;
                        })))
                .then(ClientCommandManager.literal("relativeY")
                    .then(ClientCommandManager.argument("value", FloatArgumentType.floatArg(0.0f, 1.0f))
                        .executes(ctx -> {
                            this.config.relativeY = ctx.getArgument("value", Float.class);
                            this.sendText(ctx, this.setValueText(this.config.relativeY));
                            return 1;
                        })))
                .then(ClientCommandManager.literal("normalScale")
                    .then(ClientCommandManager.argument("value", FloatArgumentType.floatArg())
                        .executes(ctx -> {
                            this.config.normalScale = ctx.getArgument("value", Float.class);
                            this.sendText(ctx, this.setValueText(this.config.normalScale));
                            return 1;
                        })))
                .then(ClientCommandManager.literal("lowHpScale")
                    .then(ClientCommandManager.argument("value", FloatArgumentType.floatArg())
                        .executes(ctx -> {
                            this.config.lowHpScale = ctx.getArgument("value", Float.class);
                            this.sendText(ctx, this.setValueText(this.config.lowHpScale));
                            return 1;
                        })))
                .then(ClientCommandManager.literal("targetDelay")
                    .then(ClientCommandManager.argument("value", LongArgumentType.longArg())
                        .executes(ctx -> {
                            this.config.targetDelay = ctx.getArgument("value", Long.class);
                            this.sendText(ctx, this.setValueText((float) this.config.targetDelay));
                            return 1;
                        })))
                .then(ClientCommandManager.literal("help").executes(ctx -> {
                    String prefix = "*";
                    String help = prefix + "toggle - вкл/выкл мод;\n"
                        + prefix + "relativeX <float value> - относительные координаты по ширине, на которых будет отображаться индикатор.\n"
                        + " Например: если установить значение 0.5 - это будет центр экрана по ширине, 0.0 - это левый край экрана\n"
                        + prefix + "relativeY <float value> - относительные координаты по высоте, на которых будет отображаться индикатор.\n"
                        + " Например: если установить значение 0.5 - это будет центр экрана по высоте, 0.0 - это верхняя точка экрана\n"
                        + prefix + "normalScale <float value> - это масштаб индикатора когда у тебя >= 10 HP.\n"
                        + prefix + "lowHpScale <float value> - это соответственно масштаб индикатора когда у тебя < 10 HP.\n"
                        + prefix + "targetDelay <long value> - это время отображения твоего индикатора после удара по игроку. Указывается в миллисекундах. (10000 миллисекунд - это 10 сек.)";
                    this.sendText(ctx, help);
                    return 1;
                }))
            );

            dispatcher.register(ClientCommandManager.literal("shi")
                .redirect(dispatcher.getRoot().getChild("selfhealthindicator")));
        });
    }

    private String setValueText(float value) {
        return "Установлено значение: " + value;
    }

    private void sendText(CommandContext<FabricClientCommandSource> ctx, String text) {
        ctx.getSource().sendFeedback(Text.literal(text));
        this.saveConfig();
    }

    private void saveConfig() {
        AutoConfig.getConfigHolder(ModConfig.class).save();
    }
}
