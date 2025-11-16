package net.foxy.xaerotrainmap;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.client.event.InputEvent;

@Mod.EventBusSubscriber(value = Dist.CLIENT, modid = XaeroTrainMap.MODID)
public class XaeroTrainMapEvents {

	@SubscribeEvent
	public static void tick(TickEvent.ClientTickEvent event) {
		if (event.phase != TickEvent.Phase.END)
			return;
		
		Minecraft mc = Minecraft.getInstance();
		if (mc.level == null)
			return;

		TrainMap.tick();
	}

	@SubscribeEvent
	public static void mouseClick(InputEvent.MouseButton.Pre event) {
		if (event.getAction() != InputConstants.PRESS)
			return;

		TrainMap.mouseClick(event);
	}

}
