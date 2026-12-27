package cargocat.poofsound.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.network.chat.Component;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parentScreen -> YetAnotherConfigLib.createBuilder()
                .save(PoofConfig.HANDLER::save)
                .title(Component.translatable("poofsounds.name"))
                .category(ConfigCategory.createBuilder()
                        .name(Component.translatable("poofsounds.sound_options"))
                        .tooltip(Component.translatable("poofsounds.sound_options.tooltip"))
                        .group(OptionGroup.createBuilder()
                                .name(Component.translatable("poofsounds.group.sound.title"))
                                .description(OptionDescription.of(Component.translatable("poofsounds.group.sound.description")))
                                .option(Option.<Boolean>createBuilder()
                                        .name(Component.translatable("poofsounds.name"))
                                        .description(OptionDescription.of(Component.translatable("poofsounds.option.enabled")))
                                        .binding(true, () -> PoofConfig.HANDLER.instance().poofSoundsEnabled, newVal -> PoofConfig.HANDLER.instance().poofSoundsEnabled = newVal)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build()
                                )
                                .option(Option.<Integer>createBuilder()
                                        .name(Component.translatable("poofsounds.name.volume"))
                                        .description(OptionDescription.of(Component.translatable("poofsounds.option.volume")))
                                        .binding(100, () -> PoofConfig.HANDLER.instance().poofVolume, newVal -> PoofConfig.HANDLER.instance().poofVolume = newVal)
                                        .controller(opt -> IntegerSliderControllerBuilder.create(opt)
                                                .range(0, 200)
                                                .step(1)
                                                .formatValue(value -> Component.literal(value + "%"))
                                        )
                                        .build()
                                )
                                .build())
                        .build()
                )
                .build()
                .generateScreen(parentScreen);
    }
}
