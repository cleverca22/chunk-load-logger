package ca.earthtools.chunklog;

import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.network.NetworkCheckHandler;
import cpw.mods.fml.relauncher.Side;
import java.util.Map;
import net.minecraftforge.common.MinecraftForge;

@Mod(modid = "chunk-load-log", name = "Chunk Load Log", version = "0.1")
public class ChunkLog {
  @EventHandler
  public void init(FMLInitializationEvent event) {
    MinecraftForge.EVENT_BUS.register(new ChunkHandler());
  }
  @NetworkCheckHandler
  public final boolean networkCheck(Map<String, String> remoteVersions, Side side) {
    return true;
  }
}
