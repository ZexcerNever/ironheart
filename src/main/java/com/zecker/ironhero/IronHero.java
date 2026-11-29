package com.zecker.ironhero;

import com.zecker.ironhero.client.ClientEvents;
import com.zecker.ironhero.network.ModNetwork;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.*;

@Mod(IronHero.MODID)
public class IronHero {
 public static final String MODID="ironhero";
 public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,MODID);
 public static final SuitMaterial MARK50=new SuitMaterial("mark50",34,3.2f,.08f,18);
 public static final SuitMaterial MARK85=new SuitMaterial("mark85",38,3.8f,.10f,20);
 public static final SuitMaterial WAR_MACHINE=new SuitMaterial("war_machine",42,4.2f,.14f,22);
 public static final RegistryObject<Item> MARK50_HELMET=armor("mark50_helmet",MARK50,ArmorItem.Type.HELMET), MARK50_CHEST=armor("mark50_chest",MARK50,ArmorItem.Type.CHESTPLATE), MARK50_LEGS=armor("mark50_legs",MARK50,ArmorItem.Type.LEGGINGS), MARK50_BOOTS=armor("mark50_boots",MARK50,ArmorItem.Type.BOOTS);
 public static final RegistryObject<Item> MARK85_HELMET=armor("mark85_helmet",MARK85,ArmorItem.Type.HELMET), MARK85_CHEST=armor("mark85_chest",MARK85,ArmorItem.Type.CHESTPLATE), MARK85_LEGS=armor("mark85_legs",MARK85,ArmorItem.Type.LEGGINGS), MARK85_BOOTS=armor("mark85_boots",MARK85,ArmorItem.Type.BOOTS);
 public static final RegistryObject<Item> WM_HELMET=armor("war_machine_helmet",WAR_MACHINE,ArmorItem.Type.HELMET), WM_CHEST=armor("war_machine_chest",WAR_MACHINE,ArmorItem.Type.CHESTPLATE), WM_LEGS=armor("war_machine_legs",WAR_MACHINE,ArmorItem.Type.LEGGINGS), WM_BOOTS=armor("war_machine_boots",WAR_MACHINE,ArmorItem.Type.BOOTS);
 public static final RegistryObject<Item> GAMMA_CORE=ITEMS.register("gamma_core",()->new Item(new Item.Properties().stacksTo(1)));
 private static RegistryObject<Item> armor(String n,ArmorMaterial m,ArmorItem.Type t){return ITEMS.register(n,()->new ArmorItem(m,t,new Item.Properties().stacksTo(1)));}
 public IronHero(){IEventBus b=FMLJavaModLoadingContext.get().getModEventBus();ITEMS.register(b);ModNetwork.register();MinecraftForge.EVENT_BUS.register(new SuitEvents());MinecraftForge.EVENT_BUS.register(new ClientEvents());}
}
