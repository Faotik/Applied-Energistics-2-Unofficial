package appeng.client.gui.implementations;

import appeng.client.gui.AEBaseGui;
import appeng.client.gui.IGuiSub;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.container.implementations.ContainerCraftingStatistic;
import appeng.core.sync.GuiBridge;
import appeng.core.sync.network.NetworkHandler;
import appeng.core.sync.packets.PacketSwitchGuis;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.entity.player.InventoryPlayer;

public class GuiCraftingStatistic extends AEBaseGui implements IGuiSub {

    private final ContainerCraftingStatistic container;
    private final Object host;

    GuiButton primaryGuiButton;

    public GuiCraftingStatistic(final InventoryPlayer ip, final Object te) {
        this(new ContainerCraftingStatistic(ip, te));
    }

    public GuiCraftingStatistic(final ContainerCraftingStatistic container) {
        super(container);

        this.container = container;
        this.host = this.container.getHost();

        this.container.setGuiLink(this);
    }

    @Override
    public void initGui() {
        super.initGui();

        if (container.getPrimaryGuiIcon() != null) initPrimaryGuiButton();
    }

    @Override
    protected void actionPerformed(final GuiButton btn) {
        super.actionPerformed(btn);

        if (btn == this.primaryGuiButton) {
            NetworkHandler.instance.sendToServer(new PacketSwitchGuis(GuiBridge.getGuiByContainerClass(host.getClass())));
        }
    }

    @Override
    public void drawFG(int offsetX, int offsetY, int mouseX, int mouseY) {

    }

    @Override
    public void drawBG(int offsetX, int offsetY, int mouseX, int mouseY) {

    }

    @Override
    public void initPrimaryGuiButton() {
        this.primaryGuiButton = new GuiTabButton(
                        this.guiLeft + this.xSize - 25,
                        this.guiTop - 4,
                        container.getPrimaryGuiIcon(),
                        container.getPrimaryGuiIcon().getDisplayName(),
                        itemRender);
        this.buttonList.add(this.primaryGuiButton);
    }
}
