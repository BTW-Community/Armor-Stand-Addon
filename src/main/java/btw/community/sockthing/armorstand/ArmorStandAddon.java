package btw.community.sockthing.armorstand;

import btw.AddonHandler;
import btw.BTWAddon;
import btw.community.sockthing.armorstand.entity.ASAEntities;
import btw.community.sockthing.armorstand.item.ASAItems;

public class ArmorStandAddon extends BTWAddon {
    private static ArmorStandAddon instance;

    public ArmorStandAddon() {
        super();
    }

    @Override
    public void initialize() {
        AddonHandler.logMessage(this.getName() + " Version " + this.getVersionString() + " Initializing...");

        ASAItems.initItems();
        ASAEntities.initEntities();
    }

}