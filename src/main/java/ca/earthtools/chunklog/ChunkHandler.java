package ca.earthtools.chunklog;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.ChunkEvent.Load;
import net.minecraftforge.event.world.ChunkEvent.Unload;

public class ChunkHandler {
  @SubscribeEvent
  public void chunkLoaded(Load cle) {
    Chunk c = cle.getChunk();
    int x = c.xPosition;
    int z = c.zPosition;

    int region_x = x >> 5;
    int region_z = z >> 5;

    boolean show = false;
    //if ((x == 14) && (z == 19)) show = true;
    //if ((x == 13) && (z == 18)) show = true;
    //if ((x == 9) && (z == 18)) show = true;
    if ((region_x == -2) && (region_z == -1)) show = false;

    if ((region_x == 0) && (region_z == 0)) show = true;

    if (!show) return;
    StackTraceElement stack[] = Thread.currentThread().getStackTrace();
    String output = "";
    String simple_output = null;
    boolean fully_hide = false;
    for (StackTraceElement s : stack) {
      String line = s.getClassName() + "." + s.getMethodName();
      output = output + line + "\n";
      if (s.getClassName() == "com.pam.harvestthenether.BlockNetherGarden") { fully_hide = true; simple_output = "Nether Garden"; }
      if (s.getClassName() == "net.bdew.ae2stuff.machines.wireless.TileWireless") simple_output = "AE2 Wireless Link";
      if (s.getClassName() == "net.minecraft.block.BlockMushroom") { fully_hide = true; simple_output = "Mushroom"; }
      if (s.getClassName() == "net.minecraft.block.BlockVine") { fully_hide = true; simple_output = "Vine"; };
      if (s.getClassName() == "net.minecraftforge.fluids.BlockFluidClassic") { fully_hide = true; simple_output = "forge fluid flowing"; }
      if (s.getClassName() == "thaumcraft.common.tiles.TileArcaneLamp") { fully_hide = true; simple_output = "Arcane Lamp"; }
      if ((s.getClassName() == "thaumcraft.common.tiles.TileNode") && (s.getMethodName() == "handlePureNode")) simple_output = "Pure Node Setting Biome";
      if (s.getClassName() == "thaumcraft.common.tiles.TileMirror") { fully_hide = true; simple_output = "Thaumcraft Mirror"; }
      if (s.getClassName() == "vazkii.botania.common.block.tile.mana.TileSpreader") simple_output = "Botania Mana Spreader";
    }

    if (fully_hide) return;

    if (simple_output == null) {
      System.out.println("Chunk Load " + x + "," + z + " region " + region_x + "," + region_z);
      System.out.print(output);
    } else {
      System.out.println("Chunk Load " + x + "," + z + " region " + region_x + "," + region_z + " caused by " + simple_output);
    }
  }
  @SubscribeEvent
  public void chunkUnloaded(Unload e) {
    Chunk c = e.getChunk();
    int x = c.xPosition;
    int z = c.zPosition;

    int region_x = x >> 5;
    int region_z = z >> 5;

    StackTraceElement stack[] = Thread.currentThread().getStackTrace();
    String output = "";
    for (StackTraceElement s : stack) {
      String line = s.getClassName() + "." + s.getMethodName();
      output = output + line + "\n";
    }
    if (false) {
      System.out.println("Chunk Unload " + x + "," + z + " region " + region_x + "," + region_z);
      System.out.print(output);
    }
  }
}
