package farn.another_alpha_mod.sub_mod;

import farn.another_alpha_mod.AnotherAlphaMod;
import net.minecraft.entity.living.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtList;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class CommandsHandler {

	public static final Map<String, Integer> NAME_TO_ID = new HashMap<>();
	public static final Map<Integer, String> ID_TO_NAME = new HashMap<>();

	public static void executeCommands(String content, PlayerEntity inputPlayer) {
		if(content.startsWith("/")) {
			String newCommand = content.toLowerCase(Locale.ROOT).substring(1);
			String[] splitedCommand = newCommand.split(" ");
			if (splitedCommand.length >= 1) {
				switch (splitedCommand[0]) {
					case "give" :
						if (splitedCommand.length >= 2) {
							Item item = getItem(splitedCommand[1]);
							if (item != null) {
								ItemStack newStack = new ItemStack(item);
								newStack.size = parseInt(splitedCommand.length >= 3 ? splitedCommand[2] : "" + item.getMaxStackSize(), item.getMaxStackSize());
								if (!inputPlayer.inventory.insertStack(newStack)) {
									inputPlayer.dropItem(newStack);
								}
								AnotherAlphaMod.mc.gui.addChatMessage("Give Player " + ID_TO_NAME.getOrDefault(item.id, "NO_NAME"));
							}
						} else {
							AnotherAlphaMod.mc.gui.addChatMessage("Please type in item id");
						}
						break;
					case "kill":
						inputPlayer.damage(null, 999999999);
						break;
					default:
						AnotherAlphaMod.mc.gui.addChatMessage("Commands not found");
				}

			}
		}
	}

	public static void initItemMap() {
		ID_TO_NAME.put(1, "STONE");
		ID_TO_NAME.put(2, "GRASS");
		ID_TO_NAME.put(3, "DIRT");
		ID_TO_NAME.put(4, "COBBLESTONE");
		ID_TO_NAME.put(5, "PLANKS");
		ID_TO_NAME.put(6, "SAPLING");
		ID_TO_NAME.put(7, "BEDROCK");
		ID_TO_NAME.put(8, "FLOWING_WATER");
		ID_TO_NAME.put(9, "WATER");
		ID_TO_NAME.put(10, "FLOWING_LAVA");
		ID_TO_NAME.put(11, "LAVA");
		ID_TO_NAME.put(12, "SAND");
		ID_TO_NAME.put(13, "GRAVEL");
		ID_TO_NAME.put(14, "GOLD_ORE");
		ID_TO_NAME.put(15, "IRON_ORE");
		ID_TO_NAME.put(16, "COAL_ORE");
		ID_TO_NAME.put(17, "LOG");
		ID_TO_NAME.put(18, "LEAVES");
		ID_TO_NAME.put(19, "SPONGE");
		ID_TO_NAME.put(20, "GLASS");
		ID_TO_NAME.put(35, "WOOL");
		ID_TO_NAME.put(37, "YELLOW_FLOWER");
		ID_TO_NAME.put(38, "RED_FLOWER");
		ID_TO_NAME.put(39, "BROWN_MUSHROOM");
		ID_TO_NAME.put(40, "RED_MUSHROOM");
		ID_TO_NAME.put(41, "GOLD_BLOCK");
		ID_TO_NAME.put(42, "IRON_BLOCK");
		ID_TO_NAME.put(43, "DOUBLE_STONE_SLAB");
		ID_TO_NAME.put(44, "STONE_SLAB");
		ID_TO_NAME.put(45, "BRICKS");
		ID_TO_NAME.put(46, "TNT");
		ID_TO_NAME.put(47, "BOOKSHELF");
		ID_TO_NAME.put(48, "MOSSY_COBBLESTONE");
		ID_TO_NAME.put(49, "OBSIDIAN");
		ID_TO_NAME.put(50, "TORCH");
		ID_TO_NAME.put(51, "FIRE");
		ID_TO_NAME.put(52, "MOB_SPAWNER");
		ID_TO_NAME.put(53, "OAK_STAIRS");
		ID_TO_NAME.put(54, "CHEST");
		ID_TO_NAME.put(55, "REDSTONE_WIRE");
		ID_TO_NAME.put(56, "DIAMOND_ORE");
		ID_TO_NAME.put(57, "DIAMOND_BLOCK");
		ID_TO_NAME.put(58, "CRAFTING_TABLE");
		ID_TO_NAME.put(59, "WHEAT");
		ID_TO_NAME.put(60, "FARMLAND");
		ID_TO_NAME.put(61, "FURNACE");
		ID_TO_NAME.put(62, "LIT_FURNACE");
		ID_TO_NAME.put(63, "STANDING_SIGN");
		ID_TO_NAME.put(64, "WOODEN_DOOR");
		ID_TO_NAME.put(65, "LADDER");
		ID_TO_NAME.put(66, "RAIL");
		ID_TO_NAME.put(67, "STONE_STAIRS");
		ID_TO_NAME.put(68, "WALL_SIGN");
		ID_TO_NAME.put(69, "LEVER");
		ID_TO_NAME.put(70, "STONE_PRESSURE_PLATE");
		ID_TO_NAME.put(71, "IRON_DOOR");
		ID_TO_NAME.put(72, "WOODEN_PRESSURE_PLATE");
		ID_TO_NAME.put(73, "REDSTONE_ORE");
		ID_TO_NAME.put(74, "LIT_REDSTONE_ORE");
		ID_TO_NAME.put(75, "UNLIT_REDSTONE_TORCH");
		ID_TO_NAME.put(76, "REDSTONE_TORCH");
		ID_TO_NAME.put(77, "STONE_BUTTON");
		ID_TO_NAME.put(78, "SNOW_LAYER");
		ID_TO_NAME.put(79, "ICE");
		ID_TO_NAME.put(80, "SNOW");
		ID_TO_NAME.put(81, "CACTUS");
		ID_TO_NAME.put(82, "CLAY");
		ID_TO_NAME.put(83, "REEDS");
		ID_TO_NAME.put(84, "JUKEBOX");
		ID_TO_NAME.put(85, "FENCE");
		int offset = 256;
		ID_TO_NAME.put(offset, "IRON_SHOVEL");
		ID_TO_NAME.put(offset + 1, "IRON_PICKAXE");
		ID_TO_NAME.put(offset + 2, "IRON_AXE");
		ID_TO_NAME.put(offset + 3, "FLINT_AND_STEEL");
		ID_TO_NAME.put(offset + 4, "APPLE");
		ID_TO_NAME.put(offset + 5, "BOW");
		ID_TO_NAME.put(offset + 6, "ARROW");
		ID_TO_NAME.put(offset + 7, "COAL");
		ID_TO_NAME.put(offset + 8, "DIAMOND");
		ID_TO_NAME.put(offset + 9, "IRON_INGOT");
		ID_TO_NAME.put(offset + 10, "GOLD_INGOT");
		ID_TO_NAME.put(offset + 11, "IRON_SWORD");
		ID_TO_NAME.put(offset + 12, "WOODEN_SWORD");
		ID_TO_NAME.put(offset + 13, "WOODEN_SHOVEL");
		ID_TO_NAME.put(offset + 14, "WOODEN_PICKAXE");
		ID_TO_NAME.put(offset + 15, "WOODEN_AXE");
		ID_TO_NAME.put(offset + 16, "STONE_SWORD");
		ID_TO_NAME.put(offset + 17, "STONE_SHOVEL");
		ID_TO_NAME.put(offset + 18, "STONE_PICKAXE");
		ID_TO_NAME.put(offset + 19, "STONE_AXE");
		ID_TO_NAME.put(offset + 20, "DIAMOND_SWORD");
		ID_TO_NAME.put(offset + 21, "DIAMOND_SHOVEL");
		ID_TO_NAME.put(offset + 22, "DIAMOND_PICKAXE");
		ID_TO_NAME.put(offset + 23, "DIAMOND_AXE");
		ID_TO_NAME.put(offset + 24, "STICK");
		ID_TO_NAME.put(offset + 25, "BOWL");
		ID_TO_NAME.put(offset + 26, "MUSHROOM_STEW");
		ID_TO_NAME.put(offset + 27, "GOLDEN_SWORD");
		ID_TO_NAME.put(offset + 28, "GOLDEN_SHOVEL");
		ID_TO_NAME.put(offset + 29, "GOLDEN_PICKAXE");
		ID_TO_NAME.put(offset + 30, "GOLDEN_AXE");
		ID_TO_NAME.put(offset + 31, "STRING");
		ID_TO_NAME.put(offset + 32, "FEATHER");
		ID_TO_NAME.put(offset + 33, "GUNPOWDER");
		ID_TO_NAME.put(offset + 34, "WOODEN_HOE");
		ID_TO_NAME.put(offset + 35, "STONE_HOE");
		ID_TO_NAME.put(offset + 36, "IRON_HOE");
		ID_TO_NAME.put(offset + 37, "DIAMOND_HOE");
		ID_TO_NAME.put(offset + 38, "GOLDEN_HOE");
		ID_TO_NAME.put(offset + 39, "WHEAT_SEEDS");
		ID_TO_NAME.put(offset + 40, "WHEAT");
		ID_TO_NAME.put(offset + 41, "BREAD");
		ID_TO_NAME.put(offset + 42, "LEATHER_HELMET");
		ID_TO_NAME.put(offset + 43, "LEATHER_CHESTPLATE");
		ID_TO_NAME.put(offset + 44, "LEATHER_LEGGINGS");
		ID_TO_NAME.put(offset + 45, "LEATHER_BOOTS");
		ID_TO_NAME.put(offset + 46, "CHAINMAIL_HELMET");
		ID_TO_NAME.put(offset + 47, "CHAINMAIL_CHESTPLATE");
		ID_TO_NAME.put(offset + 48, "CHAINMAIL_LEGGINGS");
		ID_TO_NAME.put(offset + 49, "CHAINMAIL_BOOTS");
		ID_TO_NAME.put(offset + 50, "IRON_HELMET");
		ID_TO_NAME.put(offset + 51, "IRON_CHESTPLATE");
		ID_TO_NAME.put(offset + 52, "IRON_LEGGINGS");
		ID_TO_NAME.put(offset + 53, "IRON_BOOTS");
		ID_TO_NAME.put(offset + 54, "DIAMOND_HELMET");
		ID_TO_NAME.put(offset + 55, "DIAMOND_CHESTPLATE");
		ID_TO_NAME.put(offset + 56, "DIAMOND_LEGGINGS");
		ID_TO_NAME.put(offset + 57, "DIAMOND_BOOTS");
		ID_TO_NAME.put(offset + 58, "GOLDEN_HELMET");
		ID_TO_NAME.put(offset + 59, "GOLDEN_CHESTPLATE");
		ID_TO_NAME.put(offset + 60, "GOLDEN_LEGGINGS");
		ID_TO_NAME.put(offset + 61, "GOLDEN_BOOTS");
		ID_TO_NAME.put(offset + 62, "FLINT");
		ID_TO_NAME.put(offset + 63, "PORKCHOP");
		ID_TO_NAME.put(offset + 64, "COOKED_PORKCHOP");
		ID_TO_NAME.put(offset + 65, "PAINTING");
		ID_TO_NAME.put(offset + 66, "GOLDEN_APPLE");
		ID_TO_NAME.put(offset + 67, "SIGN");
		ID_TO_NAME.put(offset + 68, "WOODEN_DOOR");
		ID_TO_NAME.put(offset + 69, "BUCKET");
		ID_TO_NAME.put(offset + 70, "WATER_BUCKET");
		ID_TO_NAME.put(offset + 71, "LAVA_BUCKET");
		ID_TO_NAME.put(offset + 72, "MINECART");
		ID_TO_NAME.put(offset + 73, "SADDLE");
		ID_TO_NAME.put(offset + 74, "IRON_DOOR");
		ID_TO_NAME.put(offset + 75, "REDSTONE");
		ID_TO_NAME.put(offset + 76, "SNOWBALL");
		ID_TO_NAME.put(offset + 77, "BOAT");
		ID_TO_NAME.put(offset + 78, "LEATHER");
		ID_TO_NAME.put(offset + 79, "MILK_BUCKET");
		ID_TO_NAME.put(offset + 80, "BRICK");
		ID_TO_NAME.put(offset + 81, "CLAY");
		ID_TO_NAME.put(offset + 82, "REEDS");
		ID_TO_NAME.put(offset + 83, "PAPER");
		ID_TO_NAME.put(offset + 84, "BOOK");
		ID_TO_NAME.put(offset + 85, "SLIMEBALL");
		ID_TO_NAME.put(offset + 86, "CHEST_MINECART");
		ID_TO_NAME.put(offset + 87, "FURNACE_MINECART");
		ID_TO_NAME.put(offset + 88, "EGG");
		ID_TO_NAME.put(offset + 89, "COMPASS");
		ID_TO_NAME.put(offset + 90, "FISHING_ROD");
		ID_TO_NAME.put(offset + 2000, "RECORD_13");
		ID_TO_NAME.put(offset + 2001, "RECORD_CAT");

		for (Map.Entry<Integer, String> entry : ID_TO_NAME.entrySet()) {
			NAME_TO_ID.put(entry.getValue(), entry.getKey());
		}
	}

	private static Item getItem(String name) {
		try {
			return Item.BY_ID[NAME_TO_ID.get(name.toUpperCase())];
		} catch (RuntimeException e) {
			try {
				return Item.BY_ID[Integer.parseInt(name)];
			} catch (NumberFormatException ex) {
				return null;
			}
		}
	}

	private static int parseInt(String stg, int defaultValue) {
		try {
			return Integer.parseInt(stg);
		} catch (NumberFormatException e) {
			return defaultValue;
		}
	}

}
