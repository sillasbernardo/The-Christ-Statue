package com.siladabraba.thechriststatue.blocks.baseBlockEntity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Vector3f;
import com.siladabraba.thechriststatue.TheChristStatue;
import com.siladabraba.thechriststatue.client.models.JesusStatueModel;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

// Renders BlockEntity using the 3D model

public class JesusStatueBlockEntityRenderer implements BlockEntityRenderer<JesusStatueTileEntity> {
	private static final ResourceLocation TEXTURE = 
			new ResourceLocation(TheChristStatue.MOD_ID, TheChristStatue.TEXTURE_LOCATION);
	
	private final JesusStatueModel model;
	
	public JesusStatueBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
		this.model = new JesusStatueModel(context.bakeLayer(JesusStatueModel.LAYER_LOCATION));
	}
	
	@Override
	public void render(JesusStatueTileEntity tileEntity, float partialTicks, PoseStack poseStack,
			MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
		
		BlockState state = tileEntity.getBlockState();
		Direction facing = state.getValue(JesusStatueBlockEntity.FACING);
		
        // Push a new transformation matrix
        poseStack.pushPose();

        // Center the model (optional, depends on your model's pivot)
        poseStack.translate(0.5f, 1.5f, 0.5f); // Minecraft block center
        poseStack.scale(1.0F, -1.0F, -1.0F); // flip vertically (important for models)

        float yRot;
        switch(facing) {
        	case NORTH: 
        		yRot = 180f;
        		break;
        	case SOUTH: 
        		yRot = 0f;
        		break;
        	case WEST: 
        		yRot = 90f;
        		break;
        	case EAST: 
        		yRot = -90f;
        		break;
        	default:
        		yRot = 0f;
        		break;
        };
        
        // Rotate if needed (0-360 degrees)
        poseStack.mulPose(Vector3f.YP.rotationDegrees(yRot)); // Rotate to face front

        // Get the vertex buffer for your texture
        VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE));

        int light = 0xF000F0;
        
        // Render your model
        model.renderAll(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);

        // Pop matrix to clean up
        poseStack.popPose();
	}
}
