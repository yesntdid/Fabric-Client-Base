package yesnt.did.clientbase.client.system.items;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import yesnt.did.clientbase.core.Globals;

public class Item implements Globals {
    protected String name, displayname, description;
    public boolean hiddenGui, hiddenList;

    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDisplayName() {
        return displayname;
    }
    public void setDisplayname(String displayname) {
        this.displayname = displayname;
    }
    public String getDescription() {
        return this.description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    //public boolean isHiddenGui() {
    //    return hiddenGui;
    //}
    //public void setHiddenGui(boolean hidden) {
    //    hiddenGui = hidden;
    //}
    //public boolean isHiddenList() {
    //    return hiddenList;
    //}
    //public void setHiddenList(boolean hidden) {
    //    hiddenList = hidden;
    //}
    public void onTick() {}
    public void onRender3D(WorldRenderContext context) {}
}
