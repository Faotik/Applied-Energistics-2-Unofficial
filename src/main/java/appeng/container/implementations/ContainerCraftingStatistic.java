package appeng.container.implementations;

import appeng.api.AEApi;
import appeng.client.gui.IGuiSub;
import appeng.container.AEBaseContainer;
import appeng.container.PrimaryGui;
import appeng.container.interfaces.IContainerSubGui;
import appeng.container.slot.SlotInaccessible;
import appeng.core.sync.GuiBridge;
import appeng.parts.AEBasePart;
import appeng.parts.reporting.AbstractPartTerminal;
import appeng.parts.reporting.PartCraftingTerminal;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.util.Platform;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;

public class ContainerCraftingStatistic extends AEBaseContainer implements IContainerSubGui {

    private final Object host;

    public ContainerCraftingStatistic(final InventoryPlayer ip, final Object te) {
        super(ip, te);

        this.host = te;

        this.primaryGuiButtonIcon = new SlotInaccessible(new AppEngInternalInventory(null, 1), 0, 0, -9000);
        this.addSlotToContainer(this.primaryGuiButtonIcon);
    }

    public Object getHost() {
        return host;
    }

    private final Slot primaryGuiButtonIcon;

    @SideOnly(Side.CLIENT)
    private IGuiSub guiLink;

    @Override
    public void onSlotChange(Slot s) {
        if (Platform.isClient() && this.primaryGuiButtonIcon == s && this.primaryGuiButtonIcon.getHasStack()) {
            this.guiLink.initPrimaryGuiButton();
        }
    }

    @Override
    public void setPrimaryGui(PrimaryGui primaryGui) {
        if (this.host instanceof AbstractPartTerminal terminal) {
            PrimaryGui gui = new PrimaryGui(
                terminal.getGui(this.getInventoryPlayer().player),
                terminal.getItemStack(),
                terminal.getTile(),
                terminal.getSide()
            );

            super.setPrimaryGui(gui);
            this.primaryGuiButtonIcon.putStack(gui.getIcon());
        }
    }

    @SideOnly(Side.CLIENT)
    public ItemStack getPrimaryGuiIcon() {
        return this.primaryGuiButtonIcon.getStack();
    }

    @SideOnly(Side.CLIENT)
    public void setGuiLink(IGuiSub gs) {
        this.guiLink = gs;
    }
}
