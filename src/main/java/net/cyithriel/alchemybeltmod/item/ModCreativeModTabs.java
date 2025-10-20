package net.cyithriel.alchemybeltmod.item;

import net.cyithriel.alchemybeltmod.AlchemyBeltMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AlchemyBeltMod.MOD_ID);

    //1 tane Creative Tab alanı
    public static final RegistryObject<CreativeModeTab> ALCHEMYBELT_ITEMS_TAB = CREATIVE_MODE_TABS.register("alchemybelt_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ALCHEMYBELT.get()))
                    .title(Component.translatable("creativetab.alchemybeltmod.alchemybelt_items"))
                    .displayItems((itemDisplayParameters, output) ->{
                        output.accept(ModItems.ALCHEMYBELT.get());
                        output.accept(ModItems.HERBPOUCH.get());
                        output.accept(ModItems.INGREDIENTPOUCH.get());
                        output.accept(ModItems.MINERSPOUCH.get());

                    }).build());


    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }


}
