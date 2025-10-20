package net.cyithriel.alchemybeltmod.item;

import net.cyithriel.alchemybeltmod.AlchemyBeltMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems
{
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AlchemyBeltMod.MOD_ID);


    public static final RegistryObject<Item> ALCHEMYBELT = ITEMS.register("alchemybelt",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> HERBPOUCH = ITEMS.register("herb_pouch",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> INGREDIENTPOUCH = ITEMS.register("ingredient_pouch",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MINERSPOUCH = ITEMS.register("miners_pouch",
            () -> new Item(new Item.Properties()));





    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);

    }


}
