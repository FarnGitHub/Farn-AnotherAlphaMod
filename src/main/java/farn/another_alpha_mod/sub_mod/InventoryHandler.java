package farn.another_alpha_mod.sub_mod;

import farn.another_alpha_mod.mixin.convenient_inventory.ChestScreenAccessor;
import farn.another_alpha_mod.unique_getter.StackDecreaser;
import net.minecraft.client.gui.screen.inventory.menu.*;
import net.minecraft.entity.living.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.slot.InventorySlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;

import java.util.List;

public class InventoryHandler {

	private static List<InventorySlot> menu;

	public static ItemStack sendClick(InventoryMenuScreen instance, List<InventorySlot> menuRaw, int slotIndex, int mouseButton, boolean shiftclick, PlayerEntity playerEntity) {
		menu = menuRaw;
		if(menu == null || instance == null) return null;

		ItemStack itemStack5 = null;
		if(mouseButton == 0 || mouseButton == 1) {
			PlayerInventory inventoryPlayer6 = playerEntity.inventory;
			if(slotIndex == -999) {
				if(inventoryPlayer6.cursorStack != null) {
					if(mouseButton == 0) {
						playerEntity.dropItem(inventoryPlayer6.cursorStack);
						inventoryPlayer6.cursorStack = null;
					}

					if(mouseButton == 1) {
						playerEntity.dropItem(inventoryPlayer6.cursorStack.split(1));
						if(inventoryPlayer6.cursorStack.size == 0) {
							inventoryPlayer6.cursorStack = null;
						}
					}
				}
			} else {
				int i10;
				if(shiftclick) {
					ItemStack itemStack7 = getStackInSlot(instance, slotIndex);
					if(itemStack7 != null) {
						int i8 = itemStack7.itemId;
						itemStack5 = itemStack7.copy();
						InventorySlot slot9 = menu.get(slotIndex);
						if(slot9 != null && slot9.getStack() != null && slot9.getStack().itemId == i8) {
							reClick(instance, slotIndex, mouseButton, shiftclick, playerEntity);
						}
					}
				} else {
					InventorySlot slot12 = menu.get(slotIndex);
					if(slot12 != null) {
						slot12.markDirty();
						ItemStack itemStack13 = slot12.getStack();
						ItemStack itemStack14 = inventoryPlayer6.cursorStack;
						if(itemStack13 != null) {
							itemStack5 = itemStack13.copy();
						}

						if(itemStack13 == null) {
							if(itemStack14 != null && slot12.canSetStack(itemStack14)) {
								i10 = mouseButton == 0 ? itemStack14.size : 1;
								if(i10 > slot12.inventory.getMaxStackSize()) {
									i10 = slot12.inventory.getMaxStackSize();
								}

								slot12.setStack(itemStack14.split(i10));
								if(itemStack14.size == 0) {
									inventoryPlayer6.cursorStack = null;
								}
							}
						} else if(itemStack14 == null) {
							i10 = mouseButton == 0 ? itemStack13.size : (itemStack13.size + 1) / 2;
							ItemStack itemStack11 = ((StackDecreaser)slot12).decrStackSize(i10);
							inventoryPlayer6.cursorStack = itemStack11;
							if(itemStack13.size == 0) {
								slot12.setStack((ItemStack)null);
							}

							slot12.onStackRemovedByPlayer();
						} else if(slot12.canSetStack(itemStack14)) {
							if(itemStack13.itemId == itemStack14.itemId) {
								i10 = mouseButton == 0 ? itemStack14.size : 1;
								if(i10 > slot12.inventory.getMaxStackSize() - itemStack13.size) {
									i10 = slot12.inventory.getMaxStackSize() - itemStack13.size;
								}

								if(i10 > itemStack14.getMaxSize() - itemStack13.size) {
									i10 = itemStack14.getMaxSize() - itemStack13.size;
								}

								itemStack14.split(i10);
								if(itemStack14.size == 0) {
									inventoryPlayer6.cursorStack = null;
								}

								itemStack13.size += i10;
							} else if(itemStack14.size <= slot12.inventory.getMaxStackSize()) {
								slot12.setStack(itemStack14);
								inventoryPlayer6.cursorStack = null;
							}
						} else if(itemStack13.itemId == itemStack14.itemId && itemStack14.getMaxSize() > 1) {
							i10 = itemStack13.size;
							if(i10 > 0 && i10 + itemStack14.size <= itemStack14.getMaxSize()) {
								itemStack14.size += i10;
								itemStack13.split(i10);
								if(itemStack13.size == 0) {
									slot12.setStack((ItemStack)null);
								}

								slot12.onStackRemovedByPlayer();
							}
						}
						slot12.markDirty();
					}
				}
			}
		}

		return itemStack5;
	}

	public static void reClick(InventoryMenuScreen instance, int i1, int i2, boolean z3, PlayerEntity entityPlayer4) {
		sendClick(instance, menu, i1, i2, z3, entityPlayer4);
	}

	public static ItemStack getStackInSlot(InventoryMenuScreen screen, int i1) {
		if(screen instanceof SurvivalInventoryScreen) {
			return getStackInSlotPlayerInventory(i1);
		} else if(screen instanceof CraftingTableScreen) {
			return getStackInSlotCraftingTable(i1);
		} else if(screen instanceof FurnaceScreen) {
			return getStackInSlotFurnace(i1);
		} else if(screen instanceof ChestScreen) {
			return getStackInSlotChest((ChestScreen) screen, i1);
		} else {
			InventorySlot slot2 = menu.get(i1);
			return slot2 != null ? slot2.getStack() : null;
		}
	}

	private static ItemStack getStackInSlotPlayerInventory(int i1) {
		ItemStack itemStack2 = null;
		InventorySlot slot3 = menu.get(i1);
		if (slot3 != null && slot3.getStack() != null) {
			ItemStack itemStack4 = slot3.getStack();
			itemStack2 = itemStack4.copy();

			if (i1 == 0) {
				// crafting result → move to main+hotbar
				if (!mergeStackLogic(itemStack4, 9, 45, true)) {
					return null;
				}
			} else if (i1 >= 1 && i1 <= 4) {
				// crafting grid slots → move to main+hotbar
				if (!mergeStackLogic(itemStack4, 9, 45, false)) {
					return null;
				}
			} else if (i1 >= 5 && i1 <= 8) {
				// armor slots → move to main+hotbar
				if (!mergeStackLogic(itemStack4, 9, 45, false)) {
					return null;
				}
			} else if (i1 >= 9 && i1 < 36) {
				// main inventory slot
				// 1) try crafting grid first
				if (!mergeStackLogic(itemStack4, 1, 5, false)) {
					// 2) then hotbar
					if (!mergeStackLogic(itemStack4, 36, 45, false)) {
						return null;
					}
				}
			} else if (i1 >= 36 && i1 < 45) {
				if (!mergeStackLogic(itemStack4, 1, 5, false)) {
					if (!mergeStackLogic(itemStack4, 9, 36, false)) {
						return null;
					}
				}
			} else {
				if (!mergeStackLogic(itemStack4, 9, 45, false)) {
					return null;
				}
			}

			if (itemStack4.size == 0) {
				slot3.setStack(null);
			} else {
				slot3.markDirty();
			}

			if (itemStack4.size == itemStack2.size) {
				return null;
			}

			slot3.onStackRemovedByPlayer();
		}

		return itemStack2;
	}

	private static ItemStack getStackInSlotCraftingTable(int i1) {
		ItemStack itemStack2 = null;
		InventorySlot slot3 = menu.get(i1);
		if(slot3 != null && slot3.getStack() != null) {
			ItemStack itemStack4 = slot3.getStack();
			itemStack2 = itemStack4.copy();
			if(i1 == 0) {
				if(!mergeStackLogic(itemStack4, 10, 46, true)) {
					return null;
				}
			} else if(i1 >= 10 && i1 < 37) {
				if(!mergeStackLogic(itemStack4, 37, 46, false)) {
					return null;
				}
			} else if(i1 >= 37 && i1 < 46) {
				if(!mergeStackLogic(itemStack4, 10, 37, false)) {
					return null;
				}
			} else if(!mergeStackLogic(itemStack4, 10, 46, false)) {
				return null;
			}

			if(itemStack4.size == 0) {
				slot3.setStack((ItemStack)null);
			} else {
				slot3.markDirty();
			}

			if(itemStack4.size == itemStack2.size) {
				return null;
			}

			slot3.onStackRemovedByPlayer();
		}

		return itemStack2;
	}

	private static ItemStack getStackInSlotFurnace(int i1) {
		ItemStack itemStack2 = null;
		InventorySlot slot3 = menu.get(i1);
		if(slot3 != null && slot3.getStack() != null) {
			ItemStack itemStack4 = slot3.getStack();
			itemStack2 = itemStack4.copy();
			if(i1 == 2) {
				if(!mergeStackLogic(itemStack4, 3, 39, true)) {
					return null;
				}
			} else if(i1 >= 3 && i1 < 30) {
				if(!mergeStackLogic(itemStack4, 30, 39, false)) {
					return null;
				}
			} else if(i1 >= 30 && i1 < 39) {
				if(!mergeStackLogic(itemStack4, 3, 30, false)) {
					return null;
				}
			} else if(!mergeStackLogic(itemStack4, 3, 39, false)) {
				return null;
			}

			if(itemStack4.size == 0) {
				slot3.setStack((ItemStack)null);
			} else {
				slot3.markDirty();
			}

			if(itemStack4.size == itemStack2.size) {
				return null;
			}

			slot3.onStackRemovedByPlayer();
		}

		return itemStack2;
	}

	private static ItemStack getStackInSlotChest(ChestScreen screen, int i1) {
		ItemStack itemStack2 = null;
		InventorySlot slot3 = menu.get(i1);
		int numRows = ((ChestScreenAccessor)screen).getRow();
		if(slot3 != null && slot3.getStack() != null) {
			ItemStack itemStack4 = slot3.getStack();
			itemStack2 = itemStack4.copy();
			if(i1 < numRows * 9) {
				if(!mergeStackLogic(itemStack4, numRows * 9, menu.size(), true)) {
					return null;
				}
			} else if(!mergeStackLogic(itemStack4, 0, numRows * 9, false)) {
				return null;
			}

			if(itemStack4.size == 0) {
				slot3.setStack((ItemStack)null);
			} else {
				slot3.markDirty();
			}
		}

		return itemStack2;
	}



	private static boolean mergeStackLogic(ItemStack itemStack1, int i2, int i3, boolean z4) {
		boolean z5 = false;
		int i6 = i2;
		if(z4) {
			i6 = i3 - 1;
		}

		InventorySlot slot7;
		ItemStack itemStack8;
		if(itemStack1.getMaxSize() > 1) {
			while(itemStack1.size > 0 && (!z4 && i6 < i3 || z4 && i6 >= i2)) {
				slot7 = menu.get(i6);
				itemStack8 = slot7.getStack();
				if(itemStack8 != null && itemStack8.itemId == itemStack1.itemId) {
					int i9 = itemStack8.size + itemStack1.size;
					if(i9 <= itemStack1.getMaxSize()) {
						itemStack1.size = 0;
						itemStack8.size = i9;
						slot7.markDirty();
						z5 = true;
					} else if(itemStack8.size < itemStack1.getMaxSize()) {
						itemStack1.size -= itemStack1.getMaxSize() - itemStack8.size;
						itemStack8.size = itemStack1.getMaxSize();
						slot7.markDirty();
						z5 = true;
					}
				}

				if(z4) {
					--i6;
				} else {
					++i6;
				}
			}
		}

		if(itemStack1.size > 0) {
			if(z4) {
				i6 = i3 - 1;
			} else {
				i6 = i2;
			}

			while(!z4 && i6 < i3 || z4 && i6 >= i2) {
				slot7 = menu.get(i6);
				itemStack8 = slot7.getStack();
				if(itemStack8 == null) {
					slot7.setStack(itemStack1.copy());
					slot7.markDirty();
					itemStack1.size = 0;
					z5 = true;
					break;
				}

				if(z4) {
					--i6;
				} else {
					++i6;
				}
			}
		}

		return z5;
	}

}
