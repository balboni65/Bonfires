package wehavecookies56.bonfires.client.gui.widgets;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.gui.widget.ExtendedButton;
import wehavecookies56.bonfires.bonfire.Bonfire;
import wehavecookies56.bonfires.client.gui.BonfireScreen;

public class BonfireButton extends ExtendedButton {

    private final BonfireScreen parent;
    private Bonfire bonfire;

    public BonfireButton(BonfireScreen parent, int id, int x, int y) {
        super(x, y, 93, Minecraft.getInstance().font.lineHeight + 4, Component.empty(), button -> parent.action(id));
        this.parent = parent;
    }

    public Bonfire getBonfire() {
        return bonfire;
    }

    public void setBonfire(Bonfire bonfire) {
        this.bonfire = bonfire;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        if (bonfire == null) {
            visible = false;
            setMessage(Component.empty());
            return;
        }

        if (!bonfire.getDimension().equals(parent.tabs[parent.dimTabSelected - 5].getDimension())) {
            return;
        }

        setMessage(Component.translatable(bonfire.getName()));

        if (!visible) {
            return;
        }

        Font font = Minecraft.getInstance().font;
        int color = 0xFFFFFF;

        if (parent.bonfireSelected >= parent.BONFIRE1
                && parent.bonfires != null
                && parent.bonfires.get(parent.tabs[parent.dimTabSelected - 5].getDimension()) != null
                && parent.bonfires.get(parent.tabs[parent.dimTabSelected - 5].getDimension()).get(parent.bonfirePage) != null
                && parent.bonfires.get(parent.tabs[parent.dimTabSelected - 5].getDimension()).get(parent.bonfirePage).size() > (parent.bonfireSelected - 11)) {

            Bonfire selected = parent.bonfires
                    .get(parent.tabs[parent.dimTabSelected - 5].getDimension())
                    .get(parent.bonfirePage)
                    .get(parent.bonfireSelected - 11);

            if (bonfire == selected) {
                color = 46339;
                guiGraphics.fill(getX(), getY(), getX() + width, getY() + height, 0xFF777777);
            }
        }

        if (mouseX >= getX() && mouseX <= getX() + width && mouseY >= getY() && mouseY <= getY() + height) {
            guiGraphics.fill(getX(), getY(), getX() + width, getY() + height, 0xFF777777);
        }

        String text = getMessage().getString();
        guiGraphics.drawString(
                font,
                text,
                getX() + width / 2 - font.width(text) / 2,
                getY() + height / 2 - font.lineHeight / 2,
                color,
                false
        );
    }
}