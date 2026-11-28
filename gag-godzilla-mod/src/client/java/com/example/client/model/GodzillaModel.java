package com.example.client.model;

import com.example.GAG;
import com.example.client.render.GodzillaRenderState;
import com.example.entity.Ability;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/**
 * Godzilla-Modell (2019-Stil). Die Quader stammen aus dem Modell-Generator (55 Teile:
 * Körper, Kopf mit Zähnen, Arme mit Krallen, Beine, 7-teiliger Schwanz und drei Reihen Rückenplatten).
 */
public class GodzillaModel extends EntityModel<GodzillaRenderState> {
	public static final ModelLayerLocation LAYER = new ModelLayerLocation(GAG.id("godzilla"), "main");

	private final ModelPart pelvis, torso, neck, head, jaw;
	private final ModelPart armL, armR, forearmL, forearmR, handL, handR;
	private final ModelPart thighL, thighR, shinL, shinR, footL, footR;
	private final ModelPart[] tail = new ModelPart[7];

	private record Base(ModelPart p, float x, float y, float z, float rx, float ry, float rz) {
		void reset() {
			p.x = x; p.y = y; p.z = z;
			p.xRot = rx; p.yRot = ry; p.zRot = rz;
		}
	}

	private final List<Base> bases = new ArrayList<>();

	private ModelPart reg(ModelPart p) {
		bases.add(new Base(p, p.x, p.y, p.z, p.xRot, p.yRot, p.zRot));
		return p;
	}

	public GodzillaModel(ModelPart root) {
		super(root);
		this.pelvis = reg(root.getChild("pelvis"));
		this.torso = reg(pelvis.getChild("torso"));
		this.neck = reg(torso.getChild("neck"));
		this.head = reg(neck.getChild("head"));
		this.jaw = reg(head.getChild("jaw"));
		this.armL = reg(torso.getChild("armL"));
		this.armR = reg(torso.getChild("armR"));
		this.forearmL = reg(armL.getChild("forearmL"));
		this.forearmR = reg(armR.getChild("forearmR"));
		this.handL = reg(forearmL.getChild("handL"));
		this.handR = reg(forearmR.getChild("handR"));
		this.thighL = reg(pelvis.getChild("thighL"));
		this.thighR = reg(pelvis.getChild("thighR"));
		this.shinL = reg(thighL.getChild("shinL"));
		this.shinR = reg(thighR.getChild("shinR"));
		this.footL = reg(shinL.getChild("footL"));
		this.footR = reg(shinR.getChild("footR"));
		ModelPart prev = pelvis;
		for (int i = 0; i < 7; i++) {
			tail[i] = reg(prev.getChild("tail" + i));
			prev = tail[i];
		}
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		PartDefinition pelvis = root.addOrReplaceChild("pelvis", CubeListBuilder.create()
					.texOffs(37, 53).addBox(-14F, -10F, -10F, 28F, 20F, 22F)
					.texOffs(74, 106).addBox(-12F, -6F, 8F, 24F, 14F, 8F)
					.texOffs(111, 11).addBox(-16F, -4F, -6F, 5F, 14F, 14F)
					.texOffs(10, 64).addBox(11F, -4F, -6F, 5F, 14F, 14F),
					PartPose.offset(0F, -26.853F, 0F));
		
				PartDefinition torso = pelvis.addOrReplaceChild("torso", CubeListBuilder.create()
					.texOffs(41, 127).addBox(-15F, -14F, -11F, 30F, 16F, 22F)
					.texOffs(6, 56).addBox(-18F, -32F, -12F, 36F, 20F, 25F)
					.texOffs(67, 63).addBox(-12F, -37F, -6F, 24F, 6F, 16F)
					.texOffs(185, 216).addBox(-9F, -13F, -12.2F, 18F, 14F, 1.2F)
					.texOffs(176, 233).addBox(-10F, -31F, -13.2F, 20F, 18F, 1.2F)
					.texOffs(94, 62).addBox(-21F, -31F, -7F, 7F, 8F, 12F)
					.texOffs(131, 115).addBox(14F, -31F, -7F, 7F, 8F, 12F),
					PartPose.offsetAndRotation(0F, -9F, -1F, 0.3F, 0F, 0F));
		
				PartDefinition neck = torso.addOrReplaceChild("neck", CubeListBuilder.create()
					.texOffs(108, 52).addBox(-8F, -12F, -8F, 16F, 14F, 16F)
					.texOffs(201, 205).addBox(-5F, -11F, -9F, 10F, 12F, 1.2F),
					PartPose.offsetAndRotation(0F, -33F, -5F, -0.4F, 0F, 0F));
		
				PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
					.texOffs(70, 7).addBox(-8F, -12F, -12F, 16F, 13F, 16F)
					.texOffs(83, 40).addBox(-7F, -9F, -26F, 14F, 10F, 15F)
					.texOffs(24, 28).addBox(-4F, -11F, -25F, 8F, 3F, 9F)
					.texOffs(45, 86).addBox(-10F, -13F, -14F, 6F, 4F, 9F)
					.texOffs(82, 139).addBox(4F, -13F, -14F, 6F, 4F, 9F)
					.texOffs(87, 41).addBox(-10F, -5F, -10F, 3F, 7F, 8F)
					.texOffs(124, 94).addBox(7F, -5F, -10F, 3F, 7F, 8F)
					.texOffs(57, 209).addBox(-3.5F, -8F, -26.6F, 2F, 1.5F, 1F)
					.texOffs(4, 217).addBox(1.5F, -8F, -26.6F, 2F, 1.5F, 1F)
					.texOffs(79, 249).addBox(-8.6F, -8F, -15F, 1.2F, 2.5F, 3.5F)
					.texOffs(72, 242).addBox(7.4F, -8F, -15F, 1.2F, 2.5F, 3.5F)
					.texOffs(55, 199).addBox(-8.6F, -4F, -2F, 1.2F, 3F, 3F)
					.texOffs(5, 210).addBox(7.4F, -4F, -2F, 1.2F, 3F, 3F)
					.texOffs(15, 191).addBox(-6.5F, 1F, -25F, 13F, 0.8F, 23F)
					.texOffs(33, 224).addBox(-7F, 1F, -25F, 1.2F, 2.8F, 1.2F)
					.texOffs(11, 249).addBox(5.8F, 1F, -25F, 1.2F, 2.8F, 1.2F)
					.texOffs(48, 246).addBox(-7F, 1F, -22.9F, 1.2F, 2.8F, 1.2F)
					.texOffs(26, 243).addBox(5.8F, 1F, -22.9F, 1.2F, 2.8F, 1.2F)
					.texOffs(4, 240).addBox(-7F, 1F, -20.8F, 1.2F, 2.8F, 1.2F)
					.texOffs(41, 237).addBox(5.8F, 1F, -20.8F, 1.2F, 2.8F, 1.2F)
					.texOffs(19, 234).addBox(-7F, 1F, -18.7F, 1.2F, 2.8F, 1.2F)
					.texOffs(56, 231).addBox(5.8F, 1F, -18.7F, 1.2F, 2.8F, 1.2F)
					.texOffs(34, 228).addBox(-7F, 1F, -16.6F, 1.2F, 2.8F, 1.2F)
					.texOffs(12, 225).addBox(5.8F, 1F, -16.6F, 1.2F, 2.8F, 1.2F)
					.texOffs(49, 250).addBox(-7F, 1F, -14.5F, 1.2F, 2.8F, 1.2F)
					.texOffs(27, 247).addBox(5.8F, 1F, -14.5F, 1.2F, 2.8F, 1.2F)
					.texOffs(5, 244).addBox(-7F, 1F, -12.4F, 1.2F, 2.8F, 1.2F)
					.texOffs(42, 241).addBox(5.8F, 1F, -12.4F, 1.2F, 2.8F, 1.2F)
					.texOffs(20, 236).addBox(-5.4F, 1F, -26.2F, 1.2F, 3F, 1.2F)
					.texOffs(57, 235).addBox(-3.5F, 1F, -26.2F, 1.2F, 3F, 1.2F)
					.texOffs(35, 234).addBox(-1.6F, 1F, -26.2F, 1.2F, 3F, 1.2F)
					.texOffs(13, 233).addBox(0.3F, 1F, -26.2F, 1.2F, 3F, 1.2F)
					.texOffs(50, 232).addBox(2.2F, 1F, -26.2F, 1.2F, 3F, 1.2F)
					.texOffs(28, 231).addBox(4.1F, 1F, -26.2F, 1.2F, 3F, 1.2F),
					PartPose.offsetAndRotation(0F, -11F, -2F, 0.2F, 0F, 0F));
		
				PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
					.texOffs(80, 144).addBox(-6.5F, 0F, -23F, 13F, 4F, 22F)
					.texOffs(13, 47).addBox(-5F, 1F, -25F, 10F, 3F, 3F)
					.texOffs(0, 194).addBox(-5.2F, -0.8F, -21F, 10.4F, 0.9F, 19F)
					.texOffs(58, 239).addBox(-6.2F, -2.4F, -23F, 1.1F, 2.4F, 1.1F)
					.texOffs(36, 236).addBox(5.1F, -2.4F, -23F, 1.1F, 2.4F, 1.1F)
					.texOffs(14, 233).addBox(-6.2F, -2.4F, -20.6F, 1.1F, 2.4F, 1.1F)
					.texOffs(51, 230).addBox(5.1F, -2.4F, -20.6F, 1.1F, 2.4F, 1.1F)
					.texOffs(29, 227).addBox(-6.2F, -2.4F, -18.2F, 1.1F, 2.4F, 1.1F)
					.texOffs(7, 224).addBox(5.1F, -2.4F, -18.2F, 1.1F, 2.4F, 1.1F)
					.texOffs(44, 249).addBox(-6.2F, -2.4F, -15.8F, 1.1F, 2.4F, 1.1F)
					.texOffs(22, 246).addBox(5.1F, -2.4F, -15.8F, 1.1F, 2.4F, 1.1F)
					.texOffs(0, 243).addBox(-6.2F, -2.4F, -13.4F, 1.1F, 2.4F, 1.1F)
					.texOffs(37, 240).addBox(5.1F, -2.4F, -13.4F, 1.1F, 2.4F, 1.1F)
					.texOffs(15, 237).addBox(-6.2F, -2.4F, -11F, 1.1F, 2.4F, 1.1F)
					.texOffs(52, 234).addBox(5.1F, -2.4F, -11F, 1.1F, 2.4F, 1.1F)
					.texOffs(30, 231).addBox(-4F, -2.2F, -24.6F, 1.1F, 2.2F, 1.1F)
					.texOffs(8, 228).addBox(-2.2F, -2.2F, -24.6F, 1.1F, 2.2F, 1.1F)
					.texOffs(45, 225).addBox(-0.4F, -2.2F, -24.6F, 1.1F, 2.2F, 1.1F)
					.texOffs(23, 250).addBox(1.4F, -2.2F, -24.6F, 1.1F, 2.2F, 1.1F)
					.texOffs(1, 247).addBox(3.2F, -2.2F, -24.6F, 1.1F, 2.2F, 1.1F),
					PartPose.offset(0F, 0F, -1F));
		
				PartDefinition armL = torso.addOrReplaceChild("armL", CubeListBuilder.create()
					.texOffs(84, 29).addBox(-6F, -3F, -6F, 12F, 21F, 12F)
					.texOffs(33, 92).addBox(-7F, -4F, -7F, 14F, 7F, 14F),
					PartPose.offsetAndRotation(-22F, -27F, -3F, 0F, 0F, 0.1F));
		
				PartDefinition forearmL = armL.addOrReplaceChild("forearmL", CubeListBuilder.create()
					.texOffs(82, 60).addBox(-5.5F, -1F, -5.5F, 11F, 19F, 11F)
					.texOffs(67, 19).addBox(-6F, 2F, -6F, 12F, 8F, 12F),
					PartPose.offsetAndRotation(0F, 19F, 0F, -0.55F, 0F, 0F));
		
				PartDefinition handL = forearmL.addOrReplaceChild("handL", CubeListBuilder.create()
					.texOffs(108, 90).addBox(-4F, 0F, -4.5F, 8F, 5F, 9F)
					.texOffs(45, 28).addBox(-3.8F, 4F, -4.5F, 2.4F, 6F, 2.4F)
					.texOffs(82, 81).addBox(-0.8F, 4F, -4.5F, 2.4F, 6F, 2.4F)
					.texOffs(119, 134).addBox(2.2F, 4F, -4.5F, 2.4F, 6F, 2.4F)
					.texOffs(19, 248).addBox(-3.5F, 9.5F, -4.2F, 1.6F, 3.5F, 1.6F)
					.texOffs(56, 249).addBox(-0.5F, 9.5F, -4.2F, 1.6F, 3.5F, 1.6F)
					.texOffs(36, 224).addBox(2.5F, 9.5F, -4.2F, 1.6F, 3.5F, 1.6F),
					PartPose.offsetAndRotation(0F, 18F, 0F, -0.15F, 0F, 0F));
		
				PartDefinition armR = torso.addOrReplaceChild("armR", CubeListBuilder.create()
					.texOffs(107, 40).addBox(-6F, -3F, -6F, 12F, 21F, 12F)
					.texOffs(80, 55).addBox(-7F, -4F, -7F, 14F, 7F, 14F),
					PartPose.offsetAndRotation(22F, -27F, -3F, 0F, 0F, -0.1F));
		
				PartDefinition forearmR = armR.addOrReplaceChild("forearmR", CubeListBuilder.create()
					.texOffs(93, 59).addBox(-5.5F, -1F, -5.5F, 11F, 19F, 11F)
					.texOffs(90, 134).addBox(-6F, 2F, -6F, 12F, 8F, 12F),
					PartPose.offsetAndRotation(0F, 19F, 0F, -0.55F, 0F, 0F));
		
				PartDefinition handR = forearmR.addOrReplaceChild("handR", CubeListBuilder.create()
					.texOffs(89, 25).addBox(-4F, 0F, -4.5F, 8F, 5F, 9F)
					.texOffs(120, 110).addBox(-3.8F, 4F, -4.5F, 2.4F, 6F, 2.4F)
					.texOffs(157, 163).addBox(-0.8F, 4F, -4.5F, 2.4F, 6F, 2.4F)
					.texOffs(28, 49).addBox(2.2F, 4F, -4.5F, 2.4F, 6F, 2.4F)
					.texOffs(27, 233).addBox(-3.5F, 9.5F, -4.2F, 1.6F, 3.5F, 1.6F)
					.texOffs(7, 234).addBox(-0.5F, 9.5F, -4.2F, 1.6F, 3.5F, 1.6F)
					.texOffs(44, 235).addBox(2.5F, 9.5F, -4.2F, 1.6F, 3.5F, 1.6F),
					PartPose.offsetAndRotation(0F, 18F, 0F, -0.15F, 0F, 0F));
		
				PartDefinition thighL = pelvis.addOrReplaceChild("thighL", CubeListBuilder.create()
					.texOffs(66, 34).addBox(-10F, -4F, -10F, 20F, 28F, 20F)
					.texOffs(39, 111).addBox(-9F, -2F, 6F, 18F, 18F, 6F),
					PartPose.offsetAndRotation(-14F, 5F, 1F, -0.22F, 0F, 0F));
		
				PartDefinition shinL = thighL.addOrReplaceChild("shinL", CubeListBuilder.create()
					.texOffs(44, 11).addBox(-8F, 0F, -8F, 16F, 21F, 16F)
					.texOffs(129, 115).addBox(-6F, -3F, -10.5F, 12F, 6F, 4F),
					PartPose.offsetAndRotation(0F, 22F, -1F, 0.42F, 0F, 0F));
		
				PartDefinition footL = shinL.addOrReplaceChild("footL", CubeListBuilder.create()
					.texOffs(78, 150).addBox(-9F, 0F, -11F, 18F, 5F, 20F)
					.texOffs(105, 85).addBox(-8.1F, 0.5F, -17F, 4.2F, 4.5F, 6F)
					.texOffs(16, 237).addBox(-7.2F, 2F, -20.5F, 2.4F, 2.6F, 3.5F)
					.texOffs(24, 26).addBox(-2.1F, 0.5F, -17F, 4.2F, 4.5F, 6F)
					.texOffs(38, 243).addBox(-1.2F, 2F, -20.5F, 2.4F, 2.6F, 3.5F)
					.texOffs(98, 132).addBox(3.9F, 0.5F, -17F, 4.2F, 4.5F, 6F)
					.texOffs(8, 224).addBox(4.8F, 2F, -20.5F, 2.4F, 2.6F, 3.5F)
					.texOffs(57, 145).addBox(-2F, 1F, 7F, 4F, 4F, 4F),
					PartPose.offsetAndRotation(0F, 20F, 0F, -0.2F, 0F, 0F));
		
				PartDefinition thighR = pelvis.addOrReplaceChild("thighR", CubeListBuilder.create()
					.texOffs(30, 30).addBox(-10F, -4F, -10F, 20F, 28F, 20F)
					.texOffs(99, 139).addBox(-9F, -2F, 6F, 18F, 18F, 6F),
					PartPose.offsetAndRotation(14F, 5F, 1F, -0.22F, 0F, 0F));
		
				PartDefinition shinR = thighR.addOrReplaceChild("shinR", CubeListBuilder.create()
					.texOffs(40, 91).addBox(-8F, 0F, -8F, 16F, 21F, 16F)
					.texOffs(141, 87).addBox(-6F, -3F, -10.5F, 12F, 6F, 4F),
					PartPose.offsetAndRotation(0F, 22F, -1F, 0.42F, 0F, 0F));
		
				PartDefinition footR = shinR.addOrReplaceChild("footR", CubeListBuilder.create()
					.texOffs(22, 31).addBox(-9F, 0F, -11F, 18F, 5F, 20F)
					.texOffs(84, 61).addBox(-8.1F, 0.5F, -17F, 4.2F, 4.5F, 6F)
					.texOffs(44, 248).addBox(-7.2F, 2F, -20.5F, 2.4F, 2.6F, 3.5F)
					.texOffs(3, 2).addBox(-2.1F, 0.5F, -17F, 4.2F, 4.5F, 6F)
					.texOffs(14, 229).addBox(-1.2F, 2F, -20.5F, 2.4F, 2.6F, 3.5F)
					.texOffs(77, 108).addBox(3.9F, 0.5F, -17F, 4.2F, 4.5F, 6F)
					.texOffs(36, 235).addBox(4.8F, 2F, -20.5F, 2.4F, 2.6F, 3.5F)
					.texOffs(21, 109).addBox(-2F, 1F, 7F, 4F, 4F, 4F),
					PartPose.offsetAndRotation(0F, 20F, 0F, -0.2F, 0F, 0F));
		
				PartDefinition tail0 = pelvis.addOrReplaceChild("tail0", CubeListBuilder.create()
					.texOffs(18, 78).addBox(-10F, -8F, 0F, 20F, 16F, 18F),
					PartPose.offsetAndRotation(0F, 0F, 12F, -0.26F, 0F, 0F));
		
				PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
					.texOffs(95, 47).addBox(-9F, -7F, 0F, 18F, 14F, 18F),
					PartPose.offsetAndRotation(0F, 0F, 18F, -0.14F, 0F, 0F));
		
				PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
					.texOffs(80, 16).addBox(-8F, -6F, 0F, 16F, 12F, 18F),
					PartPose.offsetAndRotation(0F, 0F, 18F, -0.06F, 0F, 0F));
		
				PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
					.texOffs(73, 133).addBox(-7F, -5F, 0F, 14F, 10F, 18F),
					PartPose.offset(0F, 0F, 18F));
		
				PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
					.texOffs(74, 145).addBox(-6F, -4.5F, 0F, 12F, 9F, 18F),
					PartPose.offsetAndRotation(0F, 0F, 18F, 0.03F, 0F, 0F));
		
				PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
					.texOffs(11, 116).addBox(-4.5F, -3.5F, 0F, 9F, 7F, 18F),
					PartPose.offsetAndRotation(0F, 0F, 18F, 0.05F, 0F, 0F));
		
				PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
					.texOffs(84, 5).addBox(-3F, -2.5F, 0F, 6F, 5F, 16F),
					PartPose.offsetAndRotation(0F, 0F, 18F, 0.06F, 0F, 0F));
		
				PartDefinition plateT0 = torso.addOrReplaceChild("plateT0", CubeListBuilder.create()
					.texOffs(148, 203).addBox(-1.5F, -5F, 0F, 3F, 10F, 7.44F)
					.texOffs(121, 202).addBox(-1.5F, -3.4F, 7.44F, 3F, 6.8F, 3.12F)
					.texOffs(97, 245).addBox(-1.5F, -1.6F, 10.56F, 3F, 3.2F, 1.68F),
					PartPose.offsetAndRotation(0F, -27F, 10.5F, 0.55F, 0F, 0F));
		
				PartDefinition plateTL0 = torso.addOrReplaceChild("plateTL0", CubeListBuilder.create()
					.texOffs(140, 220).addBox(-1.5F, -3.5F, 0F, 3F, 7F, 4.836F)
					.texOffs(98, 231).addBox(-1.5F, -2.38F, 4.836F, 3F, 4.76F, 2.028F)
					.texOffs(143, 242).addBox(-1.5F, -1.12F, 6.864F, 3F, 2.24F, 1.092F),
					PartPose.offsetAndRotation(-9F, -26F, 9.5F, 0.45F, -0.55F, 0F));
		
				PartDefinition plateTR0 = torso.addOrReplaceChild("plateTR0", CubeListBuilder.create()
					.texOffs(123, 243).addBox(-1.5F, -3.5F, 0F, 3F, 7F, 4.836F)
					.texOffs(140, 244).addBox(-1.5F, -2.38F, 4.836F, 3F, 4.76F, 2.028F)
					.texOffs(112, 249).addBox(-1.5F, -1.12F, 6.864F, 3F, 2.24F, 1.092F),
					PartPose.offsetAndRotation(9F, -26F, 9.5F, 0.45F, 0.55F, 0F));
		
				PartDefinition plateT1 = torso.addOrReplaceChild("plateT1", CubeListBuilder.create()
					.texOffs(104, 176).addBox(-1.5F, -7F, 0F, 3F, 14F, 12.4F)
					.texOffs(155, 229).addBox(-1.5F, -4.76F, 12.4F, 3F, 9.52F, 5.2F)
					.texOffs(152, 188).addBox(-1.5F, -2.24F, 17.6F, 3F, 4.48F, 2.8F),
					PartPose.offsetAndRotation(0F, -19F, 10.5F, 0.55F, 0F, 0F));
		
				PartDefinition plateTL1 = torso.addOrReplaceChild("plateTL1", CubeListBuilder.create()
					.texOffs(115, 219).addBox(-1.5F, -4.9F, 0F, 3F, 9.8F, 8.06F)
					.texOffs(96, 240).addBox(-1.5F, -3.332F, 8.06F, 3F, 6.664F, 3.38F)
					.texOffs(121, 206).addBox(-1.5F, -1.568F, 11.44F, 3F, 3.136F, 1.82F),
					PartPose.offsetAndRotation(-9F, -18F, 9.5F, 0.45F, -0.55F, 0F));
		
				PartDefinition plateTR1 = torso.addOrReplaceChild("plateTR1", CubeListBuilder.create()
					.texOffs(112, 192).addBox(-1.5F, -4.9F, 0F, 3F, 9.8F, 8.06F)
					.texOffs(140, 192).addBox(-1.5F, -3.332F, 8.06F, 3F, 6.664F, 3.38F)
					.texOffs(162, 215).addBox(-1.5F, -1.568F, 11.44F, 3F, 3.136F, 1.82F),
					PartPose.offsetAndRotation(9F, -18F, 9.5F, 0.45F, 0.55F, 0F));
		
				PartDefinition plateT2 = torso.addOrReplaceChild("plateT2", CubeListBuilder.create()
					.texOffs(135, 193).addBox(-1.5F, -8F, 0F, 3F, 16F, 14.88F)
					.texOffs(152, 218).addBox(-1.5F, -5.44F, 14.88F, 3F, 10.88F, 6.24F)
					.texOffs(154, 194).addBox(-1.5F, -2.56F, 21.12F, 3F, 5.12F, 3.36F),
					PartPose.offsetAndRotation(0F, -10F, 10.5F, 0.55F, 0F, 0F));
		
				PartDefinition plateTL2 = torso.addOrReplaceChild("plateTL2", CubeListBuilder.create()
					.texOffs(112, 209).addBox(-1.5F, -5.6F, 0F, 3F, 11.2F, 9.672F)
					.texOffs(122, 207).addBox(-1.5F, -3.808F, 9.672F, 3F, 7.616F, 4.056F)
					.texOffs(111, 186).addBox(-1.5F, -1.792F, 13.728F, 3F, 3.584F, 2.184F),
					PartPose.offsetAndRotation(-9F, -9F, 9.5F, 0.45F, -0.55F, 0F));
		
				PartDefinition plateTR2 = torso.addOrReplaceChild("plateTR2", CubeListBuilder.create()
					.texOffs(115, 191).addBox(-1.5F, -5.6F, 0F, 3F, 11.2F, 9.672F)
					.texOffs(103, 230).addBox(-1.5F, -3.808F, 9.672F, 3F, 7.616F, 4.056F)
					.texOffs(153, 197).addBox(-1.5F, -1.792F, 13.728F, 3F, 3.584F, 2.184F),
					PartPose.offsetAndRotation(9F, -9F, 9.5F, 0.45F, 0.55F, 0F));
		
				PartDefinition plateT3 = torso.addOrReplaceChild("plateT3", CubeListBuilder.create()
					.texOffs(115, 180).addBox(-1.5F, -6F, 0F, 3F, 12F, 11.16F)
					.texOffs(105, 234).addBox(-1.5F, -4.08F, 11.16F, 3F, 8.16F, 4.68F)
					.texOffs(138, 242).addBox(-1.5F, -1.92F, 15.84F, 3F, 3.84F, 2.52F),
					PartPose.offsetAndRotation(0F, -1F, 10.5F, 0.55F, 0F, 0F));
		
				PartDefinition plateTL3 = torso.addOrReplaceChild("plateTL3", CubeListBuilder.create()
					.texOffs(137, 179).addBox(-1.5F, -4.2F, 0F, 3F, 8.4F, 7.254F)
					.texOffs(159, 209).addBox(-1.5F, -2.856F, 7.254F, 3F, 5.712F, 3.042F)
					.texOffs(157, 185).addBox(-1.5F, -1.344F, 10.296F, 3F, 2.688F, 1.638F),
					PartPose.offsetAndRotation(-9F, 0F, 9.5F, 0.45F, -0.55F, 0F));
		
				PartDefinition plateTR3 = torso.addOrReplaceChild("plateTR3", CubeListBuilder.create()
					.texOffs(130, 210).addBox(-1.5F, -4.2F, 0F, 3F, 8.4F, 7.254F)
					.texOffs(136, 226).addBox(-1.5F, -2.856F, 7.254F, 3F, 5.712F, 3.042F)
					.texOffs(128, 194).addBox(-1.5F, -1.344F, 10.296F, 3F, 2.688F, 1.638F),
					PartPose.offsetAndRotation(9F, 0F, 9.5F, 0.45F, 0.55F, 0F));
		
				PartDefinition plateP0 = pelvis.addOrReplaceChild("plateP0", CubeListBuilder.create()
					.texOffs(127, 209).addBox(-1.5F, -7F, 0F, 3F, 14F, 9.92F)
					.texOffs(157, 234).addBox(-1.5F, -4.76F, 9.92F, 3F, 9.52F, 4.16F)
					.texOffs(114, 208).addBox(-1.5F, -2.24F, 14.08F, 3F, 4.48F, 2.24F),
					PartPose.offsetAndRotation(0F, -5F, 10.5F, 0.55F, 0F, 0F));
		
				PartDefinition plateP1L = pelvis.addOrReplaceChild("plateP1L", CubeListBuilder.create()
					.texOffs(99, 208).addBox(-1.5F, -4.5F, 0F, 3F, 9F, 6.2F)
					.texOffs(137, 189).addBox(-1.5F, -3.06F, 6.2F, 3F, 6.12F, 2.6F)
					.texOffs(126, 212).addBox(-1.5F, -1.44F, 8.8F, 3F, 2.88F, 1.4F),
					PartPose.offsetAndRotation(-8F, -3F, 10F, 0.45F, -0.55F, 0F));
		
				PartDefinition plateP1R = pelvis.addOrReplaceChild("plateP1R", CubeListBuilder.create()
					.texOffs(149, 239).addBox(-1.5F, -4.5F, 0F, 3F, 9F, 6.2F)
					.texOffs(112, 206).addBox(-1.5F, -3.06F, 6.2F, 3F, 6.12F, 2.6F)
					.texOffs(166, 221).addBox(-1.5F, -1.44F, 8.8F, 3F, 2.88F, 1.4F),
					PartPose.offsetAndRotation(8F, -3F, 10F, 0.45F, 0.55F, 0F));
		
				PartDefinition plateN0 = neck.addOrReplaceChild("plateN0", CubeListBuilder.create()
					.texOffs(100, 197).addBox(-1.5F, -3.5F, 0F, 3F, 7F, 5.58F)
					.texOffs(134, 243).addBox(-1.5F, -2.38F, 5.58F, 3F, 4.76F, 2.34F)
					.texOffs(135, 188).addBox(-1.5F, -1.12F, 7.92F, 3F, 2.24F, 1.26F),
					PartPose.offsetAndRotation(0F, -4F, 7F, 0.55F, 0F, 0F));
		
				PartDefinition plateK0 = tail0.addOrReplaceChild("plateK0", CubeListBuilder.create()
					.texOffs(139, 208).addBox(-1.5F, -7.5F, 0F, 3F, 15F, 13.64F)
					.texOffs(124, 226).addBox(-1.5F, -5.1F, 13.64F, 3F, 10.2F, 5.72F)
					.texOffs(125, 239).addBox(-1.5F, -2.4F, 19.36F, 3F, 4.8F, 3.08F),
					PartPose.offsetAndRotation(0F, -7F, 9F, 1.25F, 0F, 0F));
		
				PartDefinition plateKL0 = tail0.addOrReplaceChild("plateKL0", CubeListBuilder.create()
					.texOffs(133, 203).addBox(-1.5F, -5.25F, 0F, 3F, 10.5F, 8.457F)
					.texOffs(161, 237).addBox(-1.5F, -3.57F, 8.457F, 3F, 7.14F, 3.546F)
					.texOffs(164, 222).addBox(-1.5F, -1.68F, 12.003F, 3F, 3.36F, 1.91F),
					PartPose.offsetAndRotation(-7F, -6F, 9F, 1.2F, -0.35F, 0F));
		
				PartDefinition plateKR0 = tail0.addOrReplaceChild("plateKR0", CubeListBuilder.create()
					.texOffs(130, 179).addBox(-1.5F, -5.25F, 0F, 3F, 10.5F, 8.457F)
					.texOffs(140, 189).addBox(-1.5F, -3.57F, 8.457F, 3F, 7.14F, 3.546F)
					.texOffs(135, 233).addBox(-1.5F, -1.68F, 12.003F, 3F, 3.36F, 1.91F),
					PartPose.offsetAndRotation(7F, -6F, 9F, 1.2F, 0.35F, 0F));
		
				PartDefinition plateK1 = tail1.addOrReplaceChild("plateK1", CubeListBuilder.create()
					.texOffs(116, 176).addBox(-1.5F, -7F, 0F, 3F, 14F, 12.4F)
					.texOffs(104, 238).addBox(-1.5F, -4.76F, 12.4F, 3F, 9.52F, 5.2F)
					.texOffs(160, 212).addBox(-1.5F, -2.24F, 17.6F, 3F, 4.48F, 2.8F),
					PartPose.offsetAndRotation(0F, -6F, 9F, 1.25F, 0F, 0F));
		
				PartDefinition plateKL1 = tail1.addOrReplaceChild("plateKL1", CubeListBuilder.create()
					.texOffs(123, 221).addBox(-1.5F, -4.9F, 0F, 3F, 9.8F, 7.688F)
					.texOffs(130, 232).addBox(-1.5F, -3.332F, 7.688F, 3F, 6.664F, 3.224F)
					.texOffs(147, 200).addBox(-1.5F, -1.568F, 10.912F, 3F, 3.136F, 1.736F),
					PartPose.offsetAndRotation(-6F, -5F, 9F, 1.2F, -0.35F, 0F));
		
				PartDefinition plateKR1 = tail1.addOrReplaceChild("plateKR1", CubeListBuilder.create()
					.texOffs(118, 194).addBox(-1.5F, -4.9F, 0F, 3F, 9.8F, 7.688F)
					.texOffs(107, 181).addBox(-1.5F, -3.332F, 7.688F, 3F, 6.664F, 3.224F)
					.texOffs(118, 209).addBox(-1.5F, -1.568F, 10.912F, 3F, 3.136F, 1.736F),
					PartPose.offsetAndRotation(6F, -5F, 9F, 1.2F, 0.35F, 0F));
		
				PartDefinition plateK2 = tail2.addOrReplaceChild("plateK2", CubeListBuilder.create()
					.texOffs(99, 226).addBox(-1.5F, -6F, 0F, 3F, 12F, 10.54F)
					.texOffs(97, 224).addBox(-1.5F, -4.08F, 10.54F, 3F, 8.16F, 4.42F)
					.texOffs(120, 192).addBox(-1.5F, -1.92F, 14.96F, 3F, 3.84F, 2.38F),
					PartPose.offsetAndRotation(0F, -5F, 9F, 1.25F, 0F, 0F));
		
				PartDefinition plateKL2 = tail2.addOrReplaceChild("plateKL2", CubeListBuilder.create()
					.texOffs(106, 236).addBox(-1.5F, -4.2F, 0F, 3F, 8.4F, 6.535F)
					.texOffs(159, 217).addBox(-1.5F, -2.856F, 6.535F, 3F, 5.712F, 2.74F)
					.texOffs(100, 227).addBox(-1.5F, -1.344F, 9.275F, 3F, 2.688F, 1.476F),
					PartPose.offsetAndRotation(-5F, -4F, 9F, 1.2F, -0.35F, 0F));
		
				PartDefinition plateKR2 = tail2.addOrReplaceChild("plateKR2", CubeListBuilder.create()
					.texOffs(97, 200).addBox(-1.5F, -4.2F, 0F, 3F, 8.4F, 6.535F)
					.texOffs(134, 234).addBox(-1.5F, -2.856F, 6.535F, 3F, 5.712F, 2.74F)
					.texOffs(140, 236).addBox(-1.5F, -1.344F, 9.275F, 3F, 2.688F, 1.476F),
					PartPose.offsetAndRotation(5F, -4F, 9F, 1.2F, 0.35F, 0F));
		
				PartDefinition plateK3 = tail3.addOrReplaceChild("plateK3", CubeListBuilder.create()
					.texOffs(124, 194).addBox(-1.5F, -5F, 0F, 3F, 10F, 8.68F)
					.texOffs(125, 198).addBox(-1.5F, -3.4F, 8.68F, 3F, 6.8F, 3.64F)
					.texOffs(142, 236).addBox(-1.5F, -1.6F, 12.32F, 3F, 3.2F, 1.96F),
					PartPose.offsetAndRotation(0F, -4F, 9F, 1.25F, 0F, 0F));
		
				PartDefinition plateKL3 = tail3.addOrReplaceChild("plateKL3", CubeListBuilder.create()
					.texOffs(151, 204).addBox(-1.5F, -3.5F, 0F, 3F, 7F, 5.382F)
					.texOffs(113, 192).addBox(-1.5F, -2.38F, 5.382F, 3F, 4.76F, 2.257F)
					.texOffs(149, 189).addBox(-1.5F, -1.12F, 7.638F, 3F, 2.24F, 1.215F),
					PartPose.offsetAndRotation(-4F, -3F, 9F, 1.2F, -0.35F, 0F));
		
				PartDefinition plateKR3 = tail3.addOrReplaceChild("plateKR3", CubeListBuilder.create()
					.texOffs(136, 229).addBox(-1.5F, -3.5F, 0F, 3F, 7F, 5.382F)
					.texOffs(155, 207).addBox(-1.5F, -2.38F, 5.382F, 3F, 4.76F, 2.257F)
					.texOffs(118, 196).addBox(-1.5F, -1.12F, 7.638F, 3F, 2.24F, 1.215F),
					PartPose.offsetAndRotation(4F, -3F, 9F, 1.2F, 0.35F, 0F));
		
				PartDefinition plateK4 = tail4.addOrReplaceChild("plateK4", CubeListBuilder.create()
					.texOffs(121, 186).addBox(-1.5F, -4F, 0F, 3F, 8F, 6.82F)
					.texOffs(102, 231).addBox(-1.5F, -2.72F, 6.82F, 3F, 5.44F, 2.86F)
					.texOffs(125, 197).addBox(-1.5F, -1.28F, 9.68F, 3F, 2.56F, 1.54F),
					PartPose.offsetAndRotation(0F, -3.5F, 9F, 1.25F, 0F, 0F));
		
				PartDefinition plateK5 = tail5.addOrReplaceChild("plateK5", CubeListBuilder.create()
					.texOffs(112, 229).addBox(-1.5F, -3F, 0F, 3F, 6F, 4.96F)
					.texOffs(101, 230).addBox(-1.5F, -2.04F, 4.96F, 3F, 4.08F, 2.08F)
					.texOffs(127, 210).addBox(-1.5F, -0.96F, 7.04F, 3F, 1.92F, 1.12F),
					PartPose.offsetAndRotation(0F, -2.5F, 9F, 1.25F, 0F, 0F));
		
				PartDefinition plateK6 = tail6.addOrReplaceChild("plateK6", CubeListBuilder.create()
					.texOffs(131, 199).addBox(-1.5F, -2F, 0F, 3F, 4F, 3.1F)
					.texOffs(130, 237).addBox(-1.5F, -1.36F, 3.1F, 3F, 2.72F, 1.3F)
					.texOffs(129, 233).addBox(-1.5F, -0.64F, 4.4F, 3F, 1.28F, 0.7F),
					PartPose.offsetAndRotation(0F, -1.5F, 8F, 1.25F, 0F, 0F));

		return LayerDefinition.create(mesh, 256, 256);
	}

	// ------------------------------------------------------------------
	// Animation
	// ------------------------------------------------------------------
	private static float smooth(float x, float a, float b) {
		float v = Mth.clamp((x - a) / (b - a), 0.0F, 1.0F);
		return v * v * (3.0F - 2.0F * v);
	}

	/** Weicher Ein- und Ausblend-Verlauf: steigt in {@code in} Ticks auf 1, fällt in den letzten {@code out} Ticks. */
	private static float env(float t, float duration, float in, float out) {
		return smooth(t, 0.0F, in) * (1.0F - smooth(t, duration - out, duration));
	}

	@Override
	public void setupAnim(GodzillaRenderState s) {
		super.setupAnim(s);
		for (Base b : bases) {
			b.reset();
		}
		final float deg = (float) Math.PI / 180F;
		float t = s.ageInTicks;
		float ph = s.stridePhase;
		float amp = s.walkAmp;
		Ability ability = Ability.byId(s.ability);
		float at = s.abilityTime;

		// ---- Kopf folgt dem Blick ----
		head.yRot += Mth.clamp(s.yRot, -60.0F, 60.0F) * deg;
		head.xRot += Mth.clamp(s.xRot, -40.0F, 40.0F) * deg;

		// ---- Atmen / Idle ----
		torso.xRot += Mth.sin(t * 0.06F) * 0.012F;
		head.yRot += Mth.sin(t * 0.02F) * 0.03F;
		jaw.xRot += 0.03F + Mth.sin(t * 0.06F) * 0.02F;

		// ---- Laufen ----
		float sw = Mth.sin(ph);
		float cw = Mth.cos(ph);
		float swing = 0.50F * amp;
		float liftL = Math.max(0.0F, cw) * amp;
		float liftR = Math.max(0.0F, -cw) * amp;
		float thL = -sw * swing - liftL * 0.35F;
		float thR = sw * swing - liftR * 0.35F;
		float shL = liftL * 0.9F;
		float shR = liftR * 0.9F;
		thighL.xRot += thL;
		thighR.xRot += thR;
		shinL.xRot += shL;
		shinR.xRot += shR;
		footL.xRot += -(thL + shL);
		footR.xRot += -(thR + shR);
		pelvis.y += Mth.cos(2.0F * ph) * 1.2F * amp;
		pelvis.zRot += sw * 0.035F * amp;
		torso.yRot += sw * 0.07F * amp;
		armL.xRot += sw * 0.35F * amp;
		armR.xRot += -sw * 0.35F * amp;
		forearmL.xRot += -0.15F * amp;
		forearmR.xRot += -0.15F * amp;
		for (int i = 0; i < 7; i++) {
			tail[i].yRot += Mth.sin(t * 0.045F - i * 0.55F) * (0.03F + 0.05F * amp);
		}

		float spin = 0.0F;

		// ---- Fähigkeiten ----
		switch (ability) {
			case ROAR -> {
				float e = env(at, ability.duration, 12.0F, 12.0F);
				torso.xRot += -0.30F * e;
				neck.xRot += -0.45F * e;
				head.xRot += -0.35F * e;
				jaw.xRot += (0.75F + 0.07F * Mth.sin(at * 1.9F)) * e;
				armL.zRot += 0.6F * e;
				armR.zRot += -0.6F * e;
				forearmL.xRot += -0.5F * e;
				forearmR.xRot += -0.5F * e;
				torso.zRot += Mth.sin(at * 2.4F) * 0.015F * e;
				tail[0].xRot += 0.25F * e;
			}
			case ATOMIC_BREATH -> {
				float e = env(at, ability.duration, 40.0F, 12.0F);
				float fire = smooth(at, Ability.BREATH_CHARGE_TICKS, Ability.BREATH_CHARGE_TICKS + 4) * e;
				torso.xRot += -0.18F * e;
				neck.xRot += -0.22F * e;
				jaw.xRot += (0.15F + 0.55F * smooth(at, 25.0F, 50.0F)) * e;
				armL.zRot += 0.25F * e;
				armR.zRot += -0.25F * e;
				tail[0].xRot += 0.2F * e;
				head.xRot += Mth.sin(at * 2.7F) * 0.015F * fire;
				torso.xRot += Mth.sin(at * 3.1F) * 0.01F * fire;
			}
			case CLAW -> {
				float a;
				float tw;
				if (at < 9.0F) {
					float k = smooth(at, 0.0F, 9.0F);
					a = Mth.lerp(k, 0.0F, 2.1F);
					tw = Mth.lerp(k, 0.0F, -0.45F);
				} else if (at < 15.0F) {
					float k = smooth(at, 9.0F, 15.0F);
					a = Mth.lerp(k, 2.1F, -1.4F);
					tw = Mth.lerp(k, -0.45F, 0.45F);
				} else {
					float k = smooth(at, 15.0F, 30.0F);
					a = Mth.lerp(k, -1.4F, 0.0F);
					tw = Mth.lerp(k, 0.45F, 0.0F);
				}
				armR.xRot += a;
				forearmR.xRot += a < 0.0F ? -0.2F : 0.3F;
				torso.yRot += tw;
			}
			case BITE -> {
				float rise = smooth(at, 0.0F, 10.0F) * (1.0F - smooth(at, 10.0F, 14.0F));
				float lunge = smooth(at, 10.0F, 15.0F) * (1.0F - smooth(at, 20.0F, 34.0F));
				float open = Math.max(smooth(at, 0.0F, 8.0F), lunge) * (1.0F - smooth(at, 16.0F, 19.0F)) + 0.0F;
				neck.xRot += -0.30F * rise + 0.55F * lunge;
				torso.xRot += 0.30F * lunge;
				jaw.xRot += 0.8F * open;
			}
			case STOMP -> {
				float lift = smooth(at, 0.0F, 20.0F) * (1.0F - smooth(at, 20.0F, 24.0F));
				float recover = 1.0F - smooth(at, 24.0F, 50.0F);
				float up = lift * recover;
				thighR.xRot += -0.9F * up;
				shinR.xRot += 1.0F * up;
				footR.xRot += -(0.1F * up);
				torso.xRot += -0.15F * up;
				armL.zRot += 0.3F * up;
				armR.zRot += -0.3F * up;
			}
			case TAIL_WHIP -> {
				float k = smooth(at, 4.0F, 38.0F);
				spin = k * (float) (Math.PI * 2.0);
				torso.xRot += 0.10F * env(at, ability.duration, 8.0F, 8.0F);
				for (int i = 0; i < 7; i++) {
					tail[i].yRot += 0.12F * env(at, ability.duration, 10.0F, 10.0F);
				}
			}
			default -> {
			}
		}
		this.root.yRot = spin;

		// ---- Auftauchen: Modell steigt aus der Tiefe ----
		this.root.y = (1.0F - s.emerge) * 118.0F;
	}
}
