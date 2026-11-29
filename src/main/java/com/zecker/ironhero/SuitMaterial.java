package com.zecker.ironhero;
import net.minecraft.sounds.SoundEvent; import net.minecraft.world.item.*; import net.minecraft.world.item.crafting.Ingredient;
public class SuitMaterial implements ArmorMaterial{
 private final String n;private final int d,e;private final float t,k; public SuitMaterial(String n,int d,float t,float k,int e){this.n=n;this.d=d;this.t=t;this.k=k;this.e=e;}
 public int getDurabilityForType(ArmorItem.Type x){return d*x.getDurabilityMultiplier();} public int getDefenseForType(ArmorItem.Type x){return switch(x){case HELMET->3;case CHESTPLATE->8;case LEGGINGS->6;case BOOTS->3;};} public int getEnchantmentValue(){return e;} public SoundEvent getEquipSound(){return net.minecraft.sounds.SoundEvents.ARMOR_EQUIP_IRON;} public Ingredient getRepairIngredient(){return Ingredient.of(Items.IRON_INGOT);} public String getName(){return IronHero.MODID+":"+n;} public float getToughness(){return t;} public float getKnockbackResistance(){return k;}
}
