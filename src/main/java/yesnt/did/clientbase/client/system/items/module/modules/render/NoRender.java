package yesnt.did.clientbase.client.system.items.module.modules.render;

import yesnt.did.clientbase.client.system.items.module.ToggleableModule;
import yesnt.did.clientbase.client.system.items.setting.settings.BooleanSetting;
import yesnt.did.clientbase.client.system.items.setting.settings.NullSetting;

public class NoRender extends ToggleableModule {
    NullSetting world = new NullSetting("World", "World renders.");
    NullSetting ui = new NullSetting("UI", "UI renders.");
    NullSetting particle = new NullSetting("Particle", "Particle renders.");
    NullSetting entity = new NullSetting("Entity", "Entity renders.");

    // World
    public BooleanSetting fog = new BooleanSetting("Fog", "Removes fog.", false);
    public BooleanSetting weather = new BooleanSetting("Weather", "Lets you control the weather. WIP", false);

    // UI
    public BooleanSetting uiBg = new BooleanSetting("Background", "Removes inventory darkness.", false);
    public BooleanSetting effects = new BooleanSetting("Effects", "Removes effect icons.", false);
    public BooleanSetting selectedItem = new BooleanSetting("SelectedItemName", "Removes selected item name text.", false);
    public BooleanSetting xpLevel = new BooleanSetting("XpLevel", "Removes the experience level.", false);
    public BooleanSetting saveIndicator = new BooleanSetting("SaveIndicator", "Removes the saving indicator.", false);
    public BooleanSetting scoreboard = new BooleanSetting("Scoreboard", "Removes the scoreboard sidebar.", false);
    public BooleanSetting hotbarItems = new BooleanSetting("HotbarItems", "Makes items in your hotbar invisible.", false);
    public BooleanSetting hotbar = new BooleanSetting("Hotbar", "Hides your hotbar and others.", false);

    // Overlays
    public NullSetting overlays = new NullSetting("Overlays", "Overlay renders.");
    public BooleanSetting portal = new BooleanSetting("Portal", "Removes the portal overlay.", false);
    public BooleanSetting vignette = new BooleanSetting("Vignette", "Removes the vignette darkness.", false);
    public BooleanSetting nausea = new BooleanSetting("Nausea", "Removes the nausea effect.", false);
    public BooleanSetting sleep = new BooleanSetting("sleep", "Removes the sleep screen darkening effect.", false);
    public BooleanSetting spyglass = new BooleanSetting("Spyglass", "Removes the spyglass overlay.", false);
    public BooleanSetting cameraOverlays = new BooleanSetting("CameraOverlays", "Removes camera overlays. (freezing/nasuea overlay)", false);
    public BooleanSetting title = new BooleanSetting("Title", "Removes big titles from the middle of the screen.", false);
    public BooleanSetting messageOverlays = new BooleanSetting("MessageOverlays", "Removes message overlays.", false);
    public BooleanSetting crosshair = new BooleanSetting("Crosshair", "Removes the crosshair.", false);

    // Bars
    public NullSetting bars = new NullSetting("Bars", "Bar renders.");
    public BooleanSetting armor = new BooleanSetting("Armor", "Removes the armor bar.", false);
    public BooleanSetting airBubbles = new BooleanSetting("AirBubbles", "Removes air bubbles.", false);
    public BooleanSetting xpBar = new BooleanSetting("XpBar", "Removes the experience bar.", false);
    public BooleanSetting health = new BooleanSetting("Health", "Removes the health bar.", false);
    public BooleanSetting vehicleHealth = new BooleanSetting("VehicleHealth", "Removes the vehicle health bar.", false);
    public BooleanSetting hunger = new BooleanSetting("Hunger", "Removes the hunger bar.", false);
    public BooleanSetting jumpMeter = new BooleanSetting("JumpMeter", "Removes the jump meter while riding mobs.", false);

    // Particle
    public BooleanSetting particles = new BooleanSetting("Particles", "Removes particles.", false);

    // Entity


    public NoRender() {
        super("NoRender", "Disables rendering for various things.", ModuleCategory.RENDER);

        world.registerSubSettings(
                fog,
                weather
        );
        ui.registerSubSettings(
                uiBg,
                effects,
                selectedItem,
                xpLevel,
                saveIndicator,
                scoreboard,
                hotbarItems,
                hotbar,
                overlays,
                bars
        );
        particle.registerSubSettings(
                particles
        );
        overlays.registerSubSettings(
                portal,
                vignette,
                nausea,
                sleep,
                spyglass,
                cameraOverlays,
                title,
                messageOverlays,
                crosshair
        );
        bars.registerSubSettings(
                armor,
                xpBar,
                airBubbles,
                health,
                vehicleHealth,
                hunger,
                jumpMeter
        );

        registerSettings(
                world,
                ui,
                particle,
                entity
        );
    }
}
