package xyz.greenhavensmp.managers;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SpawnManager {

    //private final JavaPlugin plugin;

    //private final Config config;
    //private final Logger logger;

    private boolean ON_REJOIN;
    private boolean CORRECT_LOCATION;

    private boolean USE_MESSAGE;
    private String MESSAGE;

    private boolean USE_SOUND;
    private Sound SOUND;

    private Location LOCATION;

    private String SPAWN_OTHERS;

    private boolean USE_WORLD_SPAWN;

    public SpawnManager() {
        //this.config = lib.getConfig();
        //this.logger = lib.getLogger();
        //this.plugin = lib.getPlugin();
        //this.chunkManager = chunkManager;
        load();
    }

    public boolean spawnOnRejoin() {
        return ON_REJOIN;
    }

    public Location getLocation() {
        return LOCATION;
    }

    public String getSpawnOthersPerm() {
        return SPAWN_OTHERS;
    }

    public void load() {

        /*USE_WORLD_SPAWN = config.getBoolean("spawn.world-spawn", false);

        SPAWN_OTHERS = config.getString("spawn.others", "fncore.spawn");

        ON_REJOIN = config.getBoolean("spawn.rejoin", false);
        CORRECT_LOCATION = config.getBoolean("spawn.correction", true);

        USE_MESSAGE = config.getBoolean("spawn.message.use", true);
        if (USE_MESSAGE) {
            MESSAGE = Text.format(config.getString("spawn.message.value", "&a►► &7You were teleported to spawn!"));
        }

        USE_SOUND = config.getBoolean("spawn.sound.use", true);
        if (USE_SOUND) {
            SOUND = config.getSound("spawn.sound.value", Sound.BLOCK_NOTE_BLOCK_PLING);
        }

        String worldName = config.getString("spawn.location.world", "world");

        World world = Bukkit.getWorld(worldName);
        if (world == null) {
            logger.warn("Couldn't find spawn world named: " + worldName);
            useDefaultSpawn();
            return;
        } else if (USE_WORLD_SPAWN) {
            useDefaultSpawn();
            return;
        }

        double x = config.getDouble("spawn.location.position.x", 1.5);
        double y = config.getDouble("spawn.location.position.y", 18);
        double z = config.getDouble("spawn.location.position.z", -4.5);

        float yaw;

        double yawD = config.getDouble("spawn.location.direction.yaw", 0);
        if (yawD > Float.MAX_VALUE || yawD < -Float.MAX_VALUE) {
            logger.warn("Yaw value for spawn is out of float range. Using def: " + 0);
            yaw = 0f;
        } else yaw = (float) yawD;

        float pitch;

        double pitchD = config.getDouble("spawn.location.direction.pitch", 0);
        if (pitchD > Float.MAX_VALUE || pitchD < -Float.MAX_VALUE) {
            logger.warn("Pitch value for spawn is out of float range. Using def: " + 0);
            pitch = 0f;
        } else pitch = (float) pitchD;

        LOCATION = new Location(world, x, y, z, yaw, pitch);*/
    }

    private void useDefaultSpawn() {
        /*LOCATION = null;
        List<World> worlds = Bukkit.getWorlds();

        if (worlds.isEmpty()) {
            logger.error("No worlds found for a spawn.");
            logger.error("Where do you expect your players to spawn? In their own basement?");
        } else {
            World world = worlds.get(0);
            if (world != null) {
                LOCATION = world.getSpawnLocation();
                logger.info("&aUsing default world spawn location.");
            }
        }*/
    }

    public void teleport(Player p) {
        teleport(p, true, true);
    }

    public void teleport(Player p, boolean effects, boolean message) {

        // If location couldn't be set
        Location spawn = p.getWorld().getSpawnLocation();
        if (LOCATION != null) {
            spawn = LOCATION;
        }

        p.teleportAsync(spawn, PlayerTeleportEvent.TeleportCause.PLUGIN).thenRun(() -> {
            if (effects) {
                effects(p, message);
            }
        });
    }

    public void effects(Player p, boolean m) {
        if (USE_SOUND && SOUND != null) {
            p.playSound(p, SOUND, 1, 1);
        }

        if (m && USE_MESSAGE && MESSAGE != null) {
            p.sendMessage(MESSAGE);
        }

        // todo: particles?
    }

    public CompletableFuture<Boolean> set(Location loc) {

        return CompletableFuture.supplyAsync(() -> {

            String worldName = loc.getWorld().getName();

            double x = truncateTo3Decimals(loc.getX());
            double y = truncateTo3Decimals(loc.getY());
            double z = truncateTo3Decimals(loc.getZ());

            double yaw = truncateTo1Decimal(loc.getYaw());
            double pitch = truncateTo1Decimal(loc.getPitch());

            if (CORRECT_LOCATION) {
                // Round x, y, z coordinates to the nearest 0.5
                x = roundToNearestHalf(x);
                y = roundToNearestHalf(y);
                z = roundToNearestHalf(z);

                // Snap yaw and pitch angles to the nearest multiple of 45 degrees
                // This ensures player rotation aligns to standard increments for consistent orientation
                yaw = snapToNearest45(yaw);
                pitch = snapToNearest45(pitch);

                // Ensure yaw and pitch are in valid ranges
                yaw = Math.max(-180.0, Math.min(180.0, snapToNearest45(yaw)));
                pitch = Math.max(-90.0, Math.min(90.0, snapToNearest45(pitch)));
            }

            // Update values in config
            /*config.set("spawn.location.world", worldName);
            config.set("spawn.location.position.x", x);
            config.set("spawn.location.position.y", y);
            config.set("spawn.location.position.z", z);
            config.set("spawn.location.direction.yaw", yaw);
            config.set("spawn.location.direction.pitch", pitch);

            config.save();*/

            return true;

        }).thenCompose(success -> {
            CompletableFuture<Boolean> future = new CompletableFuture<>();

            /*Bukkit.getScheduler().runTask(plugin, () -> {
                load();  // runs on main thread
                future.complete(success);
            });*/

            return future;
        });
    }

    private static double truncateTo3Decimals(double value) {
        return ((int)(value * 1000)) / 1000.0;
    }

    private static double truncateTo1Decimal(double value) {
        return ((int)(value * 10)) / 10.0;
    }

    private double snapToNearest45(double angle) {
        return Math.round(angle / 45.0) * 45.0;
    }

    private double roundToNearestHalf(double value) {
        double base = Math.floor(value);
        double decimal = value - base;

        if (decimal < 0.25) {
            return base;
        } else if (decimal < 0.75) {
            return base + 0.5;
        } else {
            return base + 1;
        }
    }

}
