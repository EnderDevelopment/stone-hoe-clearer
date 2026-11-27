package com.enderdevelopment.plugin;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;

public class GrassRemoverListener implements Listener {

    private static final List<Material> TARGET_BLOCKS = Arrays.asList(
            Material.SHORT_GRASS,
            Material.TALL_GRASS,
            Material.FERN,
            Material.VINE
    );

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        ItemStack item = event.getItem();
        if (item != null && item.getType() == Material.STONE_HOE) {
            Block clickedBlock = event.getClickedBlock();
            if (clickedBlock != null) {
                removeTargetBlocks(clickedBlock);
            }
        }
    }

    private void removeTargetBlocks(Block centerBlock) {
        int radius = 3; // 6x6x6 radius
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    Block block = centerBlock.getRelative(x, y, z);
                    if (TARGET_BLOCKS.contains(block.getType())) {
                        block.setType(Material.AIR);
                    }
                }
            }
        }
    }
}
