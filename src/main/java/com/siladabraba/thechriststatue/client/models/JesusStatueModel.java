// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

package com.siladabraba.thechriststatue.client.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.siladabraba.thechriststatue.TheChristStatue;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

public class JesusStatueModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(TheChristStatue.MOD_ID, "jesus_statue_model"), "main");
	private final ModelPart Cross;
	private final ModelPart Christ;
	private final ModelPart Hips;
	private final ModelPart Rightleg;
	private final ModelPart Leftleg;
	private final ModelPart leftarm;
	private final ModelPart Chest;
	private final ModelPart RightArm;
	private final ModelPart beard;
	private final ModelPart hair;
	private final ModelPart crown;
	private final ModelPart cloth;
	private final ModelPart bb_main;

	public JesusStatueModel(ModelPart root) {
		this.Cross = root.getChild("Cross");
		this.Christ = root.getChild("Christ");
		this.Hips = this.Christ.getChild("Hips");
		this.Rightleg = this.Christ.getChild("Rightleg");
		this.Leftleg = this.Christ.getChild("Leftleg");
		this.leftarm = this.Christ.getChild("leftarm");
		this.Chest = this.Christ.getChild("Chest");
		this.RightArm = this.Christ.getChild("RightArm");
		this.beard = this.Christ.getChild("beard");
		this.hair = this.Christ.getChild("hair");
		this.crown = root.getChild("crown");
		this.cloth = root.getChild("cloth");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Cross = partdefinition.addOrReplaceChild("Cross", CubeListBuilder.create().texOffs(64, 58).addBox(-10.0F, -15.0F, -10.0F, 20.0F, 17.0F, 20.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-8.0F, -117.0F, -8.0F, 16.0F, 106.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(64, 0).addBox(0.0F, -130.0F, -8.0F, 57.0F, 13.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(64, 95).addBox(-8.0F, -165.0F, -8.0F, 16.0F, 35.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(64, 29).addBox(-57.0F, -130.0F, -8.0F, 57.0F, 13.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Christ = partdefinition.addOrReplaceChild("Christ", CubeListBuilder.create().texOffs(124, 209).addBox(-3.2668F, -97.8948F, -7.4496F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.7332F, -9.1052F, -11.5504F));

		PartDefinition head_r1 = Christ.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(0, 122).addBox(-11.0F, -8.0F, -8.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7332F, -104.8948F, -3.4496F, 0.2618F, 0.0F, -0.3054F));

		PartDefinition Hips = Christ.addOrReplaceChild("Hips", CubeListBuilder.create().texOffs(108, 148).addBox(-14.0F, 24.0F, -4.0F, 14.0F, 15.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(198, 122).addBox(-15.0F, 23.0F, -4.0F, 15.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(186, 166).addBox(-16.0F, 21.0F, -4.0F, 16.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(162, 179).addBox(-17.0F, 19.0F, -4.0F, 17.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(144, 73).addBox(-18.0F, 9.0F, -7.0F, 12.0F, 8.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(64, 146).addBox(0.0F, 24.0F, -4.0F, 14.0F, 15.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(192, 189).addBox(0.0F, 22.0F, -4.0F, 15.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(112, 179).addBox(0.0F, 19.0F, -4.0F, 17.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(190, 82).addBox(6.0F, 17.0F, -6.0F, 12.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(0, 154).addBox(6.0F, 9.0F, -7.0F, 12.0F, 8.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 173).addBox(-13.0F, 39.0F, -4.0F, 13.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(198, 94).addBox(-4.0F, 1.0F, -6.0F, 4.0F, 18.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(0, 221).addBox(-6.0F, 17.0F, -6.0F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(28, 200).addBox(-18.0F, 17.0F, -6.0F, 12.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(98, 209).addBox(-6.0F, 1.0F, -7.0F, 2.0F, 16.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(186, 148).addBox(0.0F, 39.0F, -4.0F, 13.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.7332F, -88.8948F, -3.4496F));

		PartDefinition Rightleg = Christ.addOrReplaceChild("Rightleg", CubeListBuilder.create().texOffs(202, 133).addBox(-4.5F, -11.4068F, -0.2931F, 9.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.7668F, -13.4881F, -14.1564F));

		PartDefinition leg_r1 = Rightleg.addOrReplaceChild("leg_r1", CubeListBuilder.create().texOffs(0, 191).addBox(-2.5F, -6.235F, 1.6614F, 8.0F, 24.4068F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(212, 178).addBox(-1.5F, 18.1718F, 2.6614F, 6.0F, 6.5932F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.1631F, 0.0705F, -0.2972F));

		PartDefinition cube_r1 = Rightleg.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(124, 227).addBox(-4.5F, 18.1718F, 2.6614F, 6.0F, 6.5932F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0F, 0.0F, 0.0F, 0.1631F, -0.0705F, 0.2972F));

		PartDefinition femur_r1 = Rightleg.addOrReplaceChild("femur_r1", CubeListBuilder.create().texOffs(152, 148).addBox(-12.0F, -1.0F, -4.0F, 9.0F, 23.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -30.4068F, 10.7069F, -0.3491F, 0.0F, 0.0F));

		PartDefinition Leftleg = Christ.addOrReplaceChild("Leftleg", CubeListBuilder.create().texOffs(156, 209).addBox(3.0F, 19.0F, -11.0F, 9.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(190, 73).addBox(0.0F, -24.0F, -4.0F, 16.0F, 1.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(192, 199).addBox(0.0F, -44.0F, -6.0F, 4.0F, 18.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.7332F, -43.8948F, -3.4496F));

		PartDefinition cube_r2 = Leftleg.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(44, 212).addBox(-3.75F, -1.6229F, -4.1352F, 6.0F, 8.5932F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7332F, 43.8948F, 3.4496F, 0.3842F, 0.067F, -0.2533F));

		PartDefinition feet_r1 = Leftleg.addOrReplaceChild("feet_r1", CubeListBuilder.create().texOffs(210, 32).addBox(-2.25F, -1.6229F, -4.1352F, 6.0F, 8.5932F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7332F, 43.8948F, 3.4496F, 0.3842F, -0.067F, 0.2533F));

		PartDefinition femur_r2 = Leftleg.addOrReplaceChild("femur_r2", CubeListBuilder.create().texOffs(46, 169).addBox(3.0F, -1.0F, -4.0F, 9.0F, 23.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition leg_r2 = Leftleg.addOrReplaceChild("leg_r2", CubeListBuilder.create().texOffs(80, 171).addBox(-4.5F, -6.235F, 2.6614F, 8.0F, 23.4068F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 30.4068F, -10.7069F, 0.3842F, -0.067F, 0.2533F));

		PartDefinition leftarm = Christ.addOrReplaceChild("leftarm", CubeListBuilder.create().texOffs(128, 95).addBox(6.0F, 1.0F, -7.0F, 24.0F, 8.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.7332F, -88.8948F, -3.4496F));

		PartDefinition hand_r1 = leftarm.addOrReplaceChild("hand_r1", CubeListBuilder.create().texOffs(218, 47).addBox(26.0F, -3.0F, -3.5F, 5.0F, 6.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(128, 133).addBox(-2.0F, -3.0F, -4.5F, 28.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(30.0F, 5.0F, -1.5F, 0.0F, -0.1745F, -0.3491F));

		PartDefinition Chest = Christ.addOrReplaceChild("Chest", CubeListBuilder.create().texOffs(72, 202).addBox(4.0F, 1.0F, -7.0F, 2.0F, 16.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(156, 223).addBox(4.0F, 17.0F, -6.0F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.7332F, -88.8948F, -3.4496F));

		PartDefinition RightArm = Christ.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(128, 114).addBox(0.0F, -4.0F, -5.5F, 24.0F, 8.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(-29.2668F, -83.8948F, -4.9496F));

		PartDefinition cube_r3 = RightArm.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(144, 58).addBox(-26.0F, -3.0F, -4.5F, 28.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(218, 60).addBox(-31.0F, -3.0F, -3.5F, 5.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.1745F, 0.3491F));

		PartDefinition beard = Christ.addOrReplaceChild("beard", CubeListBuilder.create(), PartPose.offset(0.7332F, -86.8948F, 1.5504F));

		PartDefinition cube_r4 = beard.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(106, 202).addBox(6.0F, -2.0F, -1.0F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(28, 191).addBox(3.0F, -3.0F, -1.0F, 3.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(92, 229).addBox(2.0F, -4.0F, -1.0F, 1.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(234, 111).addBox(-1.0F, -1.0F, -1.0F, 3.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(160, 235).addBox(-3.0F, -1.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(236, 154).addBox(-1.0F, -5.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(236, 204).addBox(-3.0F, -5.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 47).addBox(-5.0F, -4.0F, -1.0F, 2.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(38, 191).addBox(-7.0F, -3.0F, -1.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(98, 236).addBox(6.0F, -2.0F, 0.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(152, 235).addBox(6.0F, -2.0F, 2.0F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(106, 236).addBox(6.0F, -2.0F, 4.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(236, 147).addBox(6.0F, -2.0F, 6.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(236, 158).addBox(-10.0F, -2.0F, 6.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(236, 140).addBox(-10.0F, -2.0F, 4.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(168, 235).addBox(-10.0F, -2.0F, 2.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(236, 133).addBox(-10.0F, -2.0F, 0.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(114, 236).addBox(-9.0F, -2.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, -13.0F, 0.2618F, 0.0F, -0.3054F));

		PartDefinition hair = Christ.addOrReplaceChild("hair", CubeListBuilder.create(), PartPose.offset(-6.2668F, -96.8948F, -1.9496F));

		PartDefinition cube_r5 = hair.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(234, 166).addBox(11.0F, -1.0F, 1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(234, 98).addBox(11.0F, -1.0F, 3.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(54, 154).addBox(11.0F, -1.0F, 5.0F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 233).addBox(11.0F, -1.0F, 7.0F, 2.0F, 15.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(228, 219).addBox(11.0F, -1.0F, 9.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(8, 233).addBox(11.0F, -1.0F, 11.0F, 2.0F, 15.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(196, 227).addBox(11.0F, -1.0F, 13.0F, 2.0F, 19.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(204, 227).addBox(11.0F, -1.0F, 15.0F, 2.0F, 19.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(44, 227).addBox(11.0F, -1.0F, 17.0F, 2.0F, 23.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(28, 212).addBox(9.0F, -1.0F, 17.0F, 2.0F, 31.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(220, 199).addBox(7.0F, -1.0F, 17.0F, 2.0F, 27.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(60, 227).addBox(5.0F, -1.0F, 17.0F, 2.0F, 21.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(180, 223).addBox(3.0F, -1.0F, 17.0F, 2.0F, 24.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(228, 199).addBox(6.0F, -1.0F, 19.0F, 2.0F, 18.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(68, 229).addBox(-3.0F, -1.0F, 19.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(234, 82).addBox(1.0F, -1.0F, 19.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(36, 212).addBox(1.0F, -1.0F, 17.0F, 2.0F, 29.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(212, 227).addBox(-1.0F, -1.0F, 17.0F, 2.0F, 19.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(52, 227).addBox(-3.0F, -1.0F, 17.0F, 2.0F, 21.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(226, 94).addBox(-5.0F, -1.0F, 17.0F, 2.0F, 23.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(188, 227).addBox(-6.0F, -1.0F, 15.0F, 2.0F, 19.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(144, 227).addBox(-6.0F, -1.0F, 13.0F, 2.0F, 19.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(84, 229).addBox(-6.0F, -1.0F, 11.0F, 2.0F, 15.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(228, 147).addBox(-6.0F, -1.0F, 9.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(76, 229).addBox(-7.0F, -1.0F, 7.0F, 2.0F, 15.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 24).addBox(-5.0F, -3.0F, 5.0F, 17.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 28).addBox(-5.0F, -3.0F, -1.0F, 16.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 16).addBox(-6.0F, -3.0F, 1.0F, 18.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 8).addBox(-6.0F, -3.0F, 3.0F, 19.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 4).addBox(-6.0F, -3.0F, 7.0F, 19.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 12).addBox(-6.0F, -3.0F, 9.0F, 18.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 0).addBox(-6.0F, -3.0F, 11.0F, 19.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(210, 20).addBox(-5.0F, -3.0F, 13.0F, 17.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(112, 171).addBox(-5.0F, -3.0F, 15.0F, 17.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(46, 154).addBox(-7.0F, -1.0F, 5.0F, 2.0F, 13.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(234, 32).addBox(-7.0F, -1.0F, 3.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(16, 233).addBox(-7.0F, -1.0F, 1.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(220, 228).addBox(-6.0F, -1.0F, -1.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(236, 199).addBox(7.0F, -1.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(232, 178).addBox(9.0F, -1.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(98, 202).addBox(-4.0F, -1.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, -13.0F, 0.2618F, -0.0469F, -0.3054F));

		PartDefinition crown = partdefinition.addOrReplaceChild("crown", CubeListBuilder.create(), PartPose.offset(-5.2365F, -119.5965F, -28.9462F));

		PartDefinition cube_r6 = crown.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(152, 189).addBox(10.5F, -0.5F, 1.0F, 1.0F, 1.0F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(112, 189).addBox(-11.5F, -0.5F, 1.0F, 1.0F, 1.0F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(198, 131).addBox(-11.5F, -0.5F, 20.0F, 23.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2618F, -0.0469F, -0.3054F));

		PartDefinition cube_r7 = crown.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(232, 238).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.166F, -2.3695F, 1.3274F, 0.2364F, -0.1227F, -0.0084F));

		PartDefinition cube_r8 = crown.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(236, 238).addBox(7.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(240, 178).addBox(1.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(240, 220).addBox(-8.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6393F, 0.6342F, 0.859F, 0.2618F, -0.0469F, -0.3054F));

		PartDefinition cube_r9 = crown.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(24, 239).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3553F, -1.168F, 1.14F, -2.4435F, -0.0469F, -0.3054F));

		PartDefinition cube_r10 = crown.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(92, 240).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.45F, -0.5673F, 1.0463F, -2.7053F, -0.0469F, -0.3054F));

		PartDefinition cube_r11 = crown.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(240, 208).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.266F, 1.235F, 0.7653F, 0.0873F, -0.0469F, -0.3054F));

		PartDefinition cube_r12 = crown.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(240, 214).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1714F, 1.8357F, 0.6716F, 0.416F, -0.1124F, -0.0511F));

		PartDefinition cube_r13 = crown.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(240, 226).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8874F, 3.638F, 0.3905F, 0.6199F, -0.3627F, -0.9102F));

		PartDefinition cube_r14 = crown.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(228, 238).addBox(10.0F, -8.0F, 19.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2365F, 6.5965F, 2.4462F, 0.2618F, -0.0469F, -0.3054F));

		PartDefinition cube_r15 = crown.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(138, 238).addBox(8.0F, -8.0F, 19.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(130, 238).addBox(4.0F, -8.0F, 19.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(238, 73).addBox(-8.0F, -8.0F, 19.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2365F, 4.5965F, 2.4462F, 0.2618F, -0.0469F, -0.3054F));

		PartDefinition cube_r16 = crown.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(238, 188).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5358F, -4.9908F, 20.1437F, -0.0964F, -0.0227F, -0.0446F));

		PartDefinition cube_r17 = crown.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(134, 238).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7251F, -5.7893F, 19.9563F, 0.0478F, -0.0548F, -0.4433F));

		PartDefinition cube_r18 = crown.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(126, 238).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1803F, -3.1885F, 19.8626F, -0.0436F, -0.0469F, -0.3054F));

		PartDefinition cube_r19 = crown.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(122, 238).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9909F, -3.987F, 19.6752F, -0.1273F, 0.4235F, -0.7895F));

		PartDefinition cube_r20 = crown.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(68, 212).addBox(0.5F, -2.5F, -2.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.8016F, 0.2145F, 20.4878F, -0.2032F, -0.0927F, -0.5193F));

		PartDefinition cube_r21 = crown.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(176, 235).addBox(-8.0F, -8.0F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(236, 208).addBox(-8.0F, -8.0F, 6.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(236, 226).addBox(-8.0F, -8.0F, 14.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.2365F, 0.5965F, 3.4462F, 0.2618F, -0.0469F, -0.3054F));

		PartDefinition cube_r22 = crown.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(42, 179).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0131F, -3.287F, 6.0149F, 0.0041F, -0.0012F, -0.474F));

		PartDefinition cube_r23 = crown.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(236, 214).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5292F, -4.22F, 9.8743F, 0.6109F, -0.0469F, -0.3054F));

		PartDefinition cube_r24 = crown.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(236, 220).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0453F, -5.1529F, 13.7338F, 0.2364F, -0.1227F, -0.0084F));

		PartDefinition cube_r25 = crown.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(236, 232).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5613F, -6.0858F, 17.5932F, 0.4596F, -0.1124F, -0.0511F));

		PartDefinition cube_r26 = crown.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(152, 227).addBox(-8.0F, -8.0F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7635F, 8.5965F, 3.4462F, 0.2618F, -0.0469F, -0.3054F));

		PartDefinition cube_r27 = crown.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(24, 233).addBox(-8.0F, -8.0F, 6.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(24, 221).addBox(-8.0F, -8.0F, 12.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(186, 176).addBox(-8.0F, -7.0F, -2.0F, 23.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7635F, 6.5965F, 3.4462F, 0.2618F, -0.0469F, -0.3054F));

		PartDefinition cube_r28 = crown.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(24, 227).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.7128F, 1.3136F, 11.804F, -0.0432F, 0.0444F, -0.6425F));

		PartDefinition cube_r29 = crown.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(68, 218).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.1967F, 0.3807F, 15.6635F, 0.7506F, -0.2574F, -0.3634F));

		PartDefinition cube_r30 = crown.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(42, 173).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9869F, 2.713F, 6.0149F, 0.2049F, -0.1707F, 0.2068F));

		PartDefinition cube_r31 = crown.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(42, 185).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.14F, 4.3456F, -0.7392F, 0.2657F, 0.0102F, -0.5161F));

		PartDefinition cloth = partdefinition.addOrReplaceChild("cloth", CubeListBuilder.create().texOffs(344, 239).addBox(-26.5F, -4.0116F, -7.4086F, 28.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(366, 233).addBox(-0.5F, -4.0F, -6.0F, 3.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(347, 239).addBox(-25.5F, -4.0F, 1.0F, 28.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(365, 231).addBox(-27.5F, -4.0F, -7.0F, 2.0F, 6.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(371, 237).addBox(-27.5F, 2.0F, -1.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(370, 236).addBox(-27.5F, 2.0F, -6.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(351, 239).addBox(-21.5F, 6.0F, 1.0F, 24.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(355, 239).addBox(-17.5F, 8.0F, 1.0F, 20.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(358, 239).addBox(-14.5F, 10.0F, 1.0F, 17.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(12.5F, -54.9884F, -12.5914F));

		PartDefinition cube_r32 = cloth.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(366, 233).addBox(6.5F, -1.0F, 1.0F, 3.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(362, 239).addBox(-3.5F, 4.0F, -1.0F, 13.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(358, 239).addBox(-7.5F, 2.0F, -1.0F, 17.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(353, 239).addBox(-12.5F, -1.0F, -1.0F, 22.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0F, 2.9884F, -6.4086F, -0.3491F, 0.0F, 0.0F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r33 = bb_main.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(253, 92).addBox(-15.0F, -6.0F, -0.5F, 30.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -161.0F, -9.5F, 0.0F, 0.0F, -0.1745F));

		return LayerDefinition.create(meshdefinition, 512, 512);
	}

	/*
	 * @Override public void setupAnim(Object entity, float limbSwing, float
	 * limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	 * 
	 * }
	 */

	public void renderAll(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Cross.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		Christ.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		crown.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cloth.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}