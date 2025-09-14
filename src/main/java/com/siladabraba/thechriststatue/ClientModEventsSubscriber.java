package com.siladabraba.thechriststatue;

import com.siladabraba.thechriststatue.blocks.baseBlockEntity.JesusStatueBlockEntityRegister;
import com.siladabraba.thechriststatue.blocks.baseBlockEntity.JesusStatueBlockEntityRenderer;
import com.siladabraba.thechriststatue.client.models.JesusStatueModel;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TheChristStatue.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEventsSubscriber {
	
	@SubscribeEvent
	public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(JesusStatueModel.LAYER_LOCATION, JesusStatueModel::createBodyLayer);
	}
	
	@SubscribeEvent
	public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(JesusStatueBlockEntityRegister.STATUE_BLOCK_ENTITY.get(), JesusStatueBlockEntityRenderer::new);
    }
}
