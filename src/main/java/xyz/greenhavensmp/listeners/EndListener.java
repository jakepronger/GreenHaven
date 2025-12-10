package xyz.greenhavensmp.listeners;

import org.bukkit.PortalType;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPortalEnterEvent;

public class EndListener implements Listener {

    public static boolean ENTER_ALLOWED;

    @EventHandler
    public void onPortalEnter(EntityPortalEnterEvent e) {
        if (e.getEntityType() != EntityType.PLAYER || e.getPortalType() != PortalType.ENDER)
            return;
        e.setCancelled(!ENTER_ALLOWED);
    }

}
