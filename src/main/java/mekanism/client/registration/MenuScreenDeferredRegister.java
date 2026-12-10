package mekanism.client.registration;

import mekanism.client.gui.machine.GuiAdvancedElectricMachine;
import mekanism.client.gui.machine.GuiElectricMachine;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.registration.MekanismDeferredHolder;
import mekanism.common.registration.impl.ContainerTypeRegistryObject;
import mekanism.common.tile.prefab.TileEntityAdvancedElectricMachine;
import mekanism.common.tile.prefab.TileEntityElectricMachine;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class MenuScreenDeferredRegister extends MekanismDeferredDependentRegister<MenuType<?>, MenuScreens.ScreenConstructor<?, ?>> {

    public MenuScreenDeferredRegister(String namespace) {
        super(ClientRegistries.MENU_SCREEN, namespace);
    }

    public <MENU extends AbstractContainerMenu, SCREEN extends Screen & MenuAccess<MENU>>
    MekanismDeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<MENU, SCREEN>> register(
          ContainerTypeRegistryObject<MENU> holder, MenuScreens.ScreenConstructor<MENU, SCREEN> constructor) {
        return register(holder, () -> constructor);
    }

    public <TILE extends TileEntityElectricMachine<?, ?>, MENU extends MekanismTileContainer<TILE>>
    MekanismDeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<MENU, GuiElectricMachine<TILE, MENU>>> registerElectric(
          ContainerTypeRegistryObject<MENU> holder) {
        return register(holder, () -> GuiElectricMachine::new);
    }

    public <TILE extends TileEntityAdvancedElectricMachine<?, ?>, MENU extends MekanismTileContainer<TILE>>
    MekanismDeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<MENU, GuiAdvancedElectricMachine<TILE, MENU>>> registerAdvancedElectric(
          ContainerTypeRegistryObject<MENU> holder) {
        return register(holder, () -> GuiAdvancedElectricMachine::new);
    }
}