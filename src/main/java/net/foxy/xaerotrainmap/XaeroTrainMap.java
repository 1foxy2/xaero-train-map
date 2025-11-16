package net.foxy.xaerotrainmap;

import net.minecraftforge.api.distmarker.Dist;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(value = XaeroTrainMap.MODID)
public class XaeroTrainMap {
    public static final String MODID = "xaerotrainmap";
    private static final Logger LOGGER = LogUtils.getLogger();

    public XaeroTrainMap() {}
}
