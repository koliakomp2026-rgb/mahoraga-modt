// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class mahoraga<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "mahoraga"), "main");
	private final ModelPart Root;
	private final ModelPart Head;
	private final ModelPart Head_body_parts;
	private final ModelPart Body_part;
	private final ModelPart Body_part2;
	private final ModelPart Body_part50;
	private final ModelPart Head_Parts;
	private final ModelPart Wing;
	private final ModelPart Body_part3;
	private final ModelPart Body_part4;
	private final ModelPart Body_part5;
	private final ModelPart Body_part6;
	private final ModelPart Wing4;
	private final ModelPart Body_part15;
	private final ModelPart Body_part16;
	private final ModelPart Body_part17;
	private final ModelPart Body_part18;
	private final ModelPart Wing2;
	private final ModelPart Body_part7;
	private final ModelPart Body_part8;
	private final ModelPart Body_part9;
	private final ModelPart Body_part10;
	private final ModelPart Wing3;
	private final ModelPart Body_part11;
	private final ModelPart Body_part12;
	private final ModelPart Body_part13;
	private final ModelPart Body_part14;
	private final ModelPart Head_Tail;
	private final ModelPart long_bone;
	private final ModelPart long_bone2;
	private final ModelPart long_bone3;
	private final ModelPart long_bone4;
	private final ModelPart Adapt_Wheel;
	private final ModelPart Body_part27;
	private final ModelPart Body_part28;
	private final ModelPart Body_part59;
	private final ModelPart Body_part60;
	private final ModelPart Circle_Thing;
	private final ModelPart Body_part19;
	private final ModelPart Body_part20;
	private final ModelPart Body_part21;
	private final ModelPart Body_part22;
	private final ModelPart Body_part23;
	private final ModelPart Body_part24;
	private final ModelPart Body_part25;
	private final ModelPart Body_part26;
	private final ModelPart Body;
	private final ModelPart Top_Body_Parts;
	private final ModelPart Body_part29;
	private final ModelPart Body_part30;
	private final ModelPart Body_part31;
	private final ModelPart Body_part33;
	private final ModelPart Body_part32;
	private final ModelPart Body_part34;
	private final ModelPart Body_part35;
	private final ModelPart Body_part57;
	private final ModelPart Body_part51;
	private final ModelPart Body_part54;
	private final ModelPart Body_part55;
	private final ModelPart Body_part58;
	private final ModelPart Body_part52;
	private final ModelPart Body_part53;
	private final ModelPart Body_part56;
	private final ModelPart Lower_Body_Parts;
	private final ModelPart Body_part36;
	private final ModelPart Body_part40;
	private final ModelPart Body_part42;
	private final ModelPart Body_part37;
	private final ModelPart Body_part41;
	private final ModelPart Body_part43;
	private final ModelPart Body_part38;
	private final ModelPart Body_part39;
	private final ModelPart Waist;
	private final ModelPart Body_part44;
	private final ModelPart Body_part45;
	private final ModelPart Body_part46;
	private final ModelPart Body_part47;
	private final ModelPart Body_part48;
	private final ModelPart Body_part49;
	private final ModelPart RightArm;
	private final ModelPart LeftArm;
	private final ModelPart RightLeg;
	private final ModelPart LeftLeg;

	public mahoraga(ModelPart root) {
		this.Root = root.getChild("Root");
		this.Head = this.Root.getChild("Head");
		this.Head_body_parts = this.Head.getChild("Head_body_parts");
		this.Body_part = this.Head_body_parts.getChild("Body_part");
		this.Body_part2 = this.Head_body_parts.getChild("Body_part2");
		this.Body_part50 = this.Head_body_parts.getChild("Body_part50");
		this.Head_Parts = this.Head.getChild("Head_Parts");
		this.Wing = this.Head_Parts.getChild("Wing");
		this.Body_part3 = this.Wing.getChild("Body_part3");
		this.Body_part4 = this.Body_part3.getChild("Body_part4");
		this.Body_part5 = this.Body_part4.getChild("Body_part5");
		this.Body_part6 = this.Body_part5.getChild("Body_part6");
		this.Wing4 = this.Head_Parts.getChild("Wing4");
		this.Body_part15 = this.Wing4.getChild("Body_part15");
		this.Body_part16 = this.Body_part15.getChild("Body_part16");
		this.Body_part17 = this.Body_part16.getChild("Body_part17");
		this.Body_part18 = this.Body_part17.getChild("Body_part18");
		this.Wing2 = this.Head_Parts.getChild("Wing2");
		this.Body_part7 = this.Wing2.getChild("Body_part7");
		this.Body_part8 = this.Body_part7.getChild("Body_part8");
		this.Body_part9 = this.Body_part8.getChild("Body_part9");
		this.Body_part10 = this.Body_part9.getChild("Body_part10");
		this.Wing3 = this.Head_Parts.getChild("Wing3");
		this.Body_part11 = this.Wing3.getChild("Body_part11");
		this.Body_part12 = this.Body_part11.getChild("Body_part12");
		this.Body_part13 = this.Body_part12.getChild("Body_part13");
		this.Body_part14 = this.Body_part13.getChild("Body_part14");
		this.Head_Tail = this.Head_Parts.getChild("Head_Tail");
		this.long_bone = this.Head_Tail.getChild("long_bone");
		this.long_bone2 = this.long_bone.getChild("long_bone2");
		this.long_bone3 = this.long_bone2.getChild("long_bone3");
		this.long_bone4 = this.long_bone3.getChild("long_bone4");
		this.Adapt_Wheel = this.Head.getChild("Adapt_Wheel");
		this.Body_part27 = this.Adapt_Wheel.getChild("Body_part27");
		this.Body_part28 = this.Adapt_Wheel.getChild("Body_part28");
		this.Body_part59 = this.Adapt_Wheel.getChild("Body_part59");
		this.Body_part60 = this.Adapt_Wheel.getChild("Body_part60");
		this.Circle_Thing = this.Adapt_Wheel.getChild("Circle_Thing");
		this.Body_part19 = this.Circle_Thing.getChild("Body_part19");
		this.Body_part20 = this.Body_part19.getChild("Body_part20");
		this.Body_part21 = this.Body_part20.getChild("Body_part21");
		this.Body_part22 = this.Body_part21.getChild("Body_part22");
		this.Body_part23 = this.Body_part22.getChild("Body_part23");
		this.Body_part24 = this.Body_part23.getChild("Body_part24");
		this.Body_part25 = this.Body_part24.getChild("Body_part25");
		this.Body_part26 = this.Body_part25.getChild("Body_part26");
		this.Body = this.Root.getChild("Body");
		this.Top_Body_Parts = this.Body.getChild("Top_Body_Parts");
		this.Body_part29 = this.Top_Body_Parts.getChild("Body_part29");
		this.Body_part30 = this.Top_Body_Parts.getChild("Body_part30");
		this.Body_part31 = this.Top_Body_Parts.getChild("Body_part31");
		this.Body_part33 = this.Body_part31.getChild("Body_part33");
		this.Body_part32 = this.Top_Body_Parts.getChild("Body_part32");
		this.Body_part34 = this.Body_part32.getChild("Body_part34");
		this.Body_part35 = this.Body_part34.getChild("Body_part35");
		this.Body_part57 = this.Top_Body_Parts.getChild("Body_part57");
		this.Body_part51 = this.Body_part57.getChild("Body_part51");
		this.Body_part54 = this.Body_part57.getChild("Body_part54");
		this.Body_part55 = this.Body_part57.getChild("Body_part55");
		this.Body_part58 = this.Top_Body_Parts.getChild("Body_part58");
		this.Body_part52 = this.Body_part58.getChild("Body_part52");
		this.Body_part53 = this.Body_part58.getChild("Body_part53");
		this.Body_part56 = this.Body_part58.getChild("Body_part56");
		this.Lower_Body_Parts = this.Body.getChild("Lower_Body_Parts");
		this.Body_part36 = this.Lower_Body_Parts.getChild("Body_part36");
		this.Body_part40 = this.Lower_Body_Parts.getChild("Body_part40");
		this.Body_part42 = this.Lower_Body_Parts.getChild("Body_part42");
		this.Body_part37 = this.Lower_Body_Parts.getChild("Body_part37");
		this.Body_part41 = this.Lower_Body_Parts.getChild("Body_part41");
		this.Body_part43 = this.Lower_Body_Parts.getChild("Body_part43");
		this.Body_part38 = this.Lower_Body_Parts.getChild("Body_part38");
		this.Body_part39 = this.Lower_Body_Parts.getChild("Body_part39");
		this.Waist = this.Body.getChild("Waist");
		this.Body_part44 = this.Waist.getChild("Body_part44");
		this.Body_part45 = this.Waist.getChild("Body_part45");
		this.Body_part46 = this.Waist.getChild("Body_part46");
		this.Body_part47 = this.Waist.getChild("Body_part47");
		this.Body_part48 = this.Waist.getChild("Body_part48");
		this.Body_part49 = this.Waist.getChild("Body_part49");
		this.RightArm = this.Root.getChild("RightArm");
		this.LeftArm = this.Root.getChild("LeftArm");
		this.RightLeg = this.Root.getChild("RightLeg");
		this.LeftLeg = this.Root.getChild("LeftLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Root = partdefinition.addOrReplaceChild("Root", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Head = Root.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(26, 130).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(61, 140).addBox(-4.0F, -9.0F, -5.0F, 8.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(70, 18).addBox(-3.75F, -3.0F, -4.8F, 7.5F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(133, 108).addBox(-4.0F, -2.25F, -4.225F, 8.0F, 2.1F, 9.45F, new CubeDeformation(0.0F))
		.texOffs(106, 108).addBox(-4.25F, -9.0F, -4.1F, 8.5F, 6.75F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(129, 49).addBox(-4.5F, -8.0F, -1.0F, 9.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -21.75F, -1.0F));

		PartDefinition Head_body_parts = Head.addOrReplaceChild("Head_body_parts", CubeListBuilder.create(), PartPose.offset(0.0F, -2.0F, -1.0F));

		PartDefinition Body_part = Head_body_parts.addOrReplaceChild("Body_part", CubeListBuilder.create().texOffs(73, 119).addBox(-3.975F, 0.0F, 0.0F, 7.95F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition Body_part2 = Head_body_parts.addOrReplaceChild("Body_part2", CubeListBuilder.create().texOffs(33, 97).addBox(-3.975F, -0.7654F, -0.1522F, 7.95F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition Body_part50 = Head_body_parts.addOrReplaceChild("Body_part50", CubeListBuilder.create().texOffs(26, 53).addBox(-3.975F, -1.425F, 0.0F, 7.95F, 1.425F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, -4.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Head_Parts = Head.addOrReplaceChild("Head_Parts", CubeListBuilder.create(), PartPose.offset(4.0F, -4.0F, -1.0F));

		PartDefinition Wing = Head_Parts.addOrReplaceChild("Wing", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, -0.525F, 0.0F, 2.0F, 1.05F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -0.5F, -4.0F, -0.1745F, -1.2217F, 0.0F));

		PartDefinition Body_part3 = Wing.addOrReplaceChild("Body_part3", CubeListBuilder.create().texOffs(19, 21).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.6981F, 0.0F));

		PartDefinition Body_part4 = Body_part3.addOrReplaceChild("Body_part4", CubeListBuilder.create().texOffs(103, 26).addBox(-5.0F, -0.525F, 0.0F, 5.0F, 1.05F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(144, 14).addBox(-8.0F, 0.0F, 1.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition Body_part5 = Body_part4.addOrReplaceChild("Body_part5", CubeListBuilder.create().texOffs(0, 21).addBox(-3.0F, -0.5F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.6109F, 0.0F));

		PartDefinition Body_part6 = Body_part5.addOrReplaceChild("Body_part6", CubeListBuilder.create().texOffs(0, 8).addBox(-3.0F, -0.525F, 0.0F, 3.0F, 1.05F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.5672F, 0.0F));

		PartDefinition Wing4 = Head_Parts.addOrReplaceChild("Wing4", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, -0.525F, 0.0F, 2.0F, 1.05F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -0.5F, -4.0F, 0.1745F, -1.2217F, 3.1416F));

		PartDefinition Body_part15 = Wing4.addOrReplaceChild("Body_part15", CubeListBuilder.create().texOffs(19, 21).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.6981F, 0.0F));

		PartDefinition Body_part16 = Body_part15.addOrReplaceChild("Body_part16", CubeListBuilder.create().texOffs(103, 26).addBox(-5.0F, -0.525F, 0.0F, 5.0F, 1.05F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 49).addBox(-8.0F, -1.0F, 1.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition Body_part17 = Body_part16.addOrReplaceChild("Body_part17", CubeListBuilder.create().texOffs(0, 21).addBox(-3.0F, -0.5F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.6109F, 0.0F));

		PartDefinition Body_part18 = Body_part17.addOrReplaceChild("Body_part18", CubeListBuilder.create().texOffs(0, 8).addBox(-3.0F, -0.525F, 0.0F, 3.0F, 1.05F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.5672F, 0.0F));

		PartDefinition Wing2 = Head_Parts.addOrReplaceChild("Wing2", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, -0.525F, 0.0F, 2.0F, 1.05F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -3.5F, -4.0F, 0.1745F, -1.2217F, 0.0F));

		PartDefinition Body_part7 = Wing2.addOrReplaceChild("Body_part7", CubeListBuilder.create().texOffs(19, 21).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.6981F, 0.0F));

		PartDefinition Body_part8 = Body_part7.addOrReplaceChild("Body_part8", CubeListBuilder.create().texOffs(103, 26).addBox(-5.0F, -0.525F, 0.0F, 5.0F, 1.05F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(144, 14).addBox(-8.0F, 0.0F, 1.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition Body_part9 = Body_part8.addOrReplaceChild("Body_part9", CubeListBuilder.create().texOffs(0, 21).addBox(-3.0F, -0.5F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.6109F, 0.0F));

		PartDefinition Body_part10 = Body_part9.addOrReplaceChild("Body_part10", CubeListBuilder.create().texOffs(0, 8).addBox(-3.0F, -0.525F, 0.0F, 3.0F, 1.05F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.5672F, 0.0F));

		PartDefinition Wing3 = Head_Parts.addOrReplaceChild("Wing3", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, -0.525F, 0.0F, 2.0F, 1.05F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -3.5F, -4.0F, -0.1745F, -1.2217F, 3.1416F));

		PartDefinition Body_part11 = Wing3.addOrReplaceChild("Body_part11", CubeListBuilder.create().texOffs(19, 21).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.6981F, 0.0F));

		PartDefinition Body_part12 = Body_part11.addOrReplaceChild("Body_part12", CubeListBuilder.create().texOffs(103, 26).addBox(-5.0F, -0.525F, 0.0F, 5.0F, 1.05F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 49).addBox(-8.0F, -1.0F, 1.0F, 10.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, 0.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition Body_part13 = Body_part12.addOrReplaceChild("Body_part13", CubeListBuilder.create().texOffs(0, 21).addBox(-3.0F, -0.5F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.0F, 0.6109F, 0.0F));

		PartDefinition Body_part14 = Body_part13.addOrReplaceChild("Body_part14", CubeListBuilder.create().texOffs(0, 8).addBox(-3.0F, -0.525F, 0.0F, 3.0F, 1.05F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.5672F, 0.0F));

		PartDefinition Head_Tail = Head_Parts.addOrReplaceChild("Head_Tail", CubeListBuilder.create().texOffs(32, 141).addBox(-3.975F, 0.0F, -2.0F, 7.95F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -6.2F, 8.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition long_bone = Head_Tail.addOrReplaceChild("long_bone", CubeListBuilder.create().texOffs(137, 153).addBox(-3.0F, 0.0F, 0.0F, 6.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition long_bone2 = long_bone.addOrReplaceChild("long_bone2", CubeListBuilder.create().texOffs(83, 18).addBox(-2.25F, 0.0F, 0.0F, 4.5F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5F, 6.0F, -0.6109F, 0.0F, 0.0F));

		PartDefinition long_bone3 = long_bone2.addOrReplaceChild("long_bone3", CubeListBuilder.create().texOffs(121, 139).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 6.0F, -0.7418F, 0.0F, 0.0F));

		PartDefinition long_bone4 = long_bone3.addOrReplaceChild("long_bone4", CubeListBuilder.create().texOffs(125, 49).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(11, 21).addBox(-1.0F, 0.0F, 2.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition Adapt_Wheel = Head.addOrReplaceChild("Adapt_Wheel", CubeListBuilder.create().texOffs(155, 0).addBox(-2.5F, -2.5F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -19.5F, -0.5F));

		PartDefinition Body_part27 = Adapt_Wheel.addOrReplaceChild("Body_part27", CubeListBuilder.create().texOffs(98, 150).addBox(-2.5F, -2.5F, -17.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 21).addBox(-1.0F, -1.0F, -13.0F, 2.0F, 2.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(98, 150).addBox(-2.5F, -2.5F, 12.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Body_part28 = Adapt_Wheel.addOrReplaceChild("Body_part28", CubeListBuilder.create().texOffs(98, 150).addBox(-2.5F, -2.5F, -17.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 21).addBox(-1.0F, -1.0F, -13.0F, 2.0F, 2.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(98, 150).addBox(-2.5F, -2.5F, 12.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition Body_part59 = Adapt_Wheel.addOrReplaceChild("Body_part59", CubeListBuilder.create().texOffs(98, 150).addBox(-2.5F, -2.5F, -17.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 21).addBox(-1.0F, -1.0F, -13.0F, 2.0F, 2.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(98, 150).addBox(-2.5F, -2.5F, 12.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3562F, 0.0F));

		PartDefinition Body_part60 = Adapt_Wheel.addOrReplaceChild("Body_part60", CubeListBuilder.create().texOffs(98, 150).addBox(-2.5F, -2.5F, -17.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 21).addBox(-1.0F, -1.0F, -13.0F, 2.0F, 2.0F, 26.0F, new CubeDeformation(0.0F))
		.texOffs(98, 150).addBox(-2.5F, -2.5F, 12.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition Circle_Thing = Adapt_Wheel.addOrReplaceChild("Circle_Thing", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Body_part19 = Circle_Thing.addOrReplaceChild("Body_part19", CubeListBuilder.create().texOffs(83, 29).addBox(-4.0F, -1.075F, 6.0F, 8.0F, 2.15F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 1.75F));

		PartDefinition Body_part20 = Body_part19.addOrReplaceChild("Body_part20", CubeListBuilder.create().texOffs(83, 29).addBox(0.0F, -1.05F, -2.0F, 8.0F, 2.1F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, 0.0F, 8.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Body_part21 = Body_part20.addOrReplaceChild("Body_part21", CubeListBuilder.create().texOffs(83, 29).addBox(0.0F, -1.075F, -2.0F, 8.0F, 2.15F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Body_part22 = Body_part21.addOrReplaceChild("Body_part22", CubeListBuilder.create().texOffs(83, 29).addBox(0.0F, -1.05F, -2.0F, 8.0F, 2.1F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Body_part23 = Body_part22.addOrReplaceChild("Body_part23", CubeListBuilder.create().texOffs(83, 29).addBox(0.0F, -1.075F, -2.0F, 8.0F, 2.15F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Body_part24 = Body_part23.addOrReplaceChild("Body_part24", CubeListBuilder.create().texOffs(83, 29).addBox(0.0F, -1.05F, -2.0F, 8.0F, 2.1F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Body_part25 = Body_part24.addOrReplaceChild("Body_part25", CubeListBuilder.create().texOffs(83, 29).addBox(0.0F, -1.075F, -2.0F, 8.0F, 2.15F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Body_part26 = Body_part25.addOrReplaceChild("Body_part26", CubeListBuilder.create().texOffs(83, 29).addBox(0.0F, -1.05F, -2.0F, 8.0F, 2.1F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition Body = Root.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 0).addBox(-12.0F, 0.0F, -5.25F, 24.0F, 10.0F, 11.5F, new CubeDeformation(0.0F))
		.texOffs(47, 57).addBox(-9.25F, 10.0F, -5.15F, 18.5F, 1.0F, 11.4F, new CubeDeformation(0.0F))
		.texOffs(0, 56).addBox(-9.35F, 11.0F, -5.05F, 18.6F, 1.0F, 11.3F, new CubeDeformation(0.0F))
		.texOffs(45, 39).addBox(-9.25F, 12.0F, -4.95F, 18.5F, 6.0F, 11.2F, new CubeDeformation(0.0F))
		.texOffs(33, 68).addBox(-6.1F, -3.0F, -3.9F, 2.0F, 3.0F, 8.9F, new CubeDeformation(0.0F))
		.texOffs(33, 91).addBox(-6.5F, 3.0F, -6.5F, 13.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(59, 0).addBox(4.1F, -3.0F, -3.9F, 2.0F, 3.0F, 8.9F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -22.0F, 0.0F));

		PartDefinition Top_Body_Parts = Body.addOrReplaceChild("Top_Body_Parts", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Body_part29 = Top_Body_Parts.addOrReplaceChild("Body_part29", CubeListBuilder.create().texOffs(132, 139).addBox(0.0F, 0.0F, -4.0F, 7.0F, 5.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(53, 147).addBox(0.5382F, 0.637F, -4.25F, 6.0F, 5.0F, 9.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.48F));

		PartDefinition Body_part30 = Top_Body_Parts.addOrReplaceChild("Body_part30", CubeListBuilder.create().texOffs(140, 94).addBox(-7.0F, 0.0F, -4.0F, 7.0F, 4.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(147, 119).addBox(-6.5382F, 0.637F, -4.25F, 6.0F, 4.0F, 9.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.48F));

		PartDefinition Body_part31 = Top_Body_Parts.addOrReplaceChild("Body_part31", CubeListBuilder.create().texOffs(98, 138).addBox(0.0F, 0.0F, -2.0F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, 0.0F, -3.0F, 0.0F, 0.0F, -0.0873F));

		PartDefinition Body_part33 = Body_part31.addOrReplaceChild("Body_part33", CubeListBuilder.create().texOffs(109, 150).addBox(-1.0F, 0.0F, -2.025F, 3.0F, 2.0F, 11.05F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

		PartDefinition Body_part32 = Top_Body_Parts.addOrReplaceChild("Body_part32", CubeListBuilder.create().texOffs(75, 137).addBox(-6.0F, 0.0F, -5.0F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0873F));

		PartDefinition Body_part34 = Body_part32.addOrReplaceChild("Body_part34", CubeListBuilder.create().texOffs(30, 109).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 2.0F, 0.0F));

		PartDefinition Body_part35 = Body_part34.addOrReplaceChild("Body_part35", CubeListBuilder.create().texOffs(0, 150).addBox(-2.0F, 0.0F, -2.025F, 3.0F, 2.0F, 11.05F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -2.0F, -3.0F, 0.0F, 0.0F, 0.2618F));

		PartDefinition Body_part57 = Top_Body_Parts.addOrReplaceChild("Body_part57", CubeListBuilder.create(), PartPose.offsetAndRotation(6.0F, 6.0F, 6.6F, 0.0F, 0.0873F, 0.0F));

		PartDefinition Body_part51 = Body_part57.addOrReplaceChild("Body_part51", CubeListBuilder.create().texOffs(30, 39).addBox(-2.0F, -5.0F, -1.0F, 9.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, 0.0F, -1.0F, 0.0F, 0.0F, 0.0436F));

		PartDefinition Body_part54 = Body_part57.addOrReplaceChild("Body_part54", CubeListBuilder.create().texOffs(108, 82).addBox(-2.0F, -6.0F, -1.0F, 8.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7F, 4.0F, -1.1F, 0.0F, 0.0F, 0.1309F));

		PartDefinition Body_part55 = Body_part57.addOrReplaceChild("Body_part55", CubeListBuilder.create().texOffs(156, 137).addBox(-3.5F, -4.625F, -1.0F, 7.0F, 9.25F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3806F, 8.442F, -1.2F, 3.1416F, 0.0F, -3.098F));

		PartDefinition Body_part58 = Top_Body_Parts.addOrReplaceChild("Body_part58", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.0F, 6.0F, 6.7F, 0.0F, -0.0873F, 0.0F));

		PartDefinition Body_part52 = Body_part58.addOrReplaceChild("Body_part52", CubeListBuilder.create().texOffs(30, 39).addBox(-7.0F, -5.0F, -1.0F, 9.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 0.0F, -1.0F, 0.0F, 0.0F, -0.0436F));

		PartDefinition Body_part53 = Body_part58.addOrReplaceChild("Body_part53", CubeListBuilder.create().texOffs(108, 82).addBox(-6.0F, -6.0F, -1.0F, 8.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.65F, 4.0F, -1.1F, 0.0F, 0.0F, -0.1309F));

		PartDefinition Body_part56 = Body_part58.addOrReplaceChild("Body_part56", CubeListBuilder.create().texOffs(156, 137).addBox(-3.5F, -4.625F, -1.0F, 7.0F, 9.25F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3305F, 8.442F, -1.2F, 3.1416F, 0.0F, 3.098F));

		PartDefinition Lower_Body_Parts = Body.addOrReplaceChild("Lower_Body_Parts", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Body_part36 = Lower_Body_Parts.addOrReplaceChild("Body_part36", CubeListBuilder.create().texOffs(150, 37).addBox(-2.0F, -4.0F, -1.0F, 10.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 5.25F, -5.0F, 0.0038F, 0.0435F, 0.0873F));

		PartDefinition Body_part40 = Lower_Body_Parts.addOrReplaceChild("Body_part40", CubeListBuilder.create().texOffs(61, 91).addBox(3.2391F, -3.0F, -0.7502F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 13.0F, -4.5F, 0.0F, 0.0436F, 0.0F));

		PartDefinition Body_part42 = Lower_Body_Parts.addOrReplaceChild("Body_part42", CubeListBuilder.create().texOffs(129, 63).addBox(4.4782F, -3.0F, -0.5005F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, 18.0F, -4.5F, 0.0F, 0.0436F, 0.0F));

		PartDefinition Body_part37 = Lower_Body_Parts.addOrReplaceChild("Body_part37", CubeListBuilder.create().texOffs(150, 37).addBox(-8.0F, -4.0F, -1.0F, 10.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 5.25F, -5.0F, 0.0038F, -0.0435F, -0.0873F));

		PartDefinition Body_part41 = Lower_Body_Parts.addOrReplaceChild("Body_part41", CubeListBuilder.create().texOffs(61, 91).addBox(-8.2391F, -3.0F, -0.7502F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 13.0F, -4.5F, 0.0F, -0.0436F, 0.0F));

		PartDefinition Body_part43 = Lower_Body_Parts.addOrReplaceChild("Body_part43", CubeListBuilder.create().texOffs(73, 123).addBox(-8.4782F, -3.0F, -0.5005F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, 18.0F, -4.5F, 0.0F, -0.0436F, 0.0F));

		PartDefinition Body_part38 = Lower_Body_Parts.addOrReplaceChild("Body_part38", CubeListBuilder.create().texOffs(83, 149).addBox(0.0F, 0.0F, -5.2F, 2.0F, 4.0F, 11.4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, 10.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition Body_part39 = Lower_Body_Parts.addOrReplaceChild("Body_part39", CubeListBuilder.create().texOffs(148, 75).addBox(-2.0F, 0.0F, -5.2F, 2.0F, 4.0F, 11.4F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 10.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition Waist = Body.addOrReplaceChild("Waist", CubeListBuilder.create().texOffs(30, 21).addBox(-10.1F, -2.0F, -6.1F, 20.2F, 5.0F, 13.2F, new CubeDeformation(0.0F))
		.texOffs(91, 119).addBox(-3.0F, -4.0F, -6.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(26, 49).addBox(-4.0F, -2.0F, -7.0F, 8.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 20.0F, 0.0F));

		PartDefinition Body_part44 = Waist.addOrReplaceChild("Body_part44", CubeListBuilder.create().texOffs(30, 21).addBox(-1.0F, -1.0F, -0.5F, 4.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 1.0F, -6.4F, -0.1745F, 0.0F, 0.2182F));

		PartDefinition Body_part45 = Waist.addOrReplaceChild("Body_part45", CubeListBuilder.create().texOffs(30, 21).addBox(-1.0F, -1.0F, -0.4F, 4.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.0F, -6.4F, -0.1745F, 0.0F, -0.0436F));

		PartDefinition Body_part46 = Waist.addOrReplaceChild("Body_part46", CubeListBuilder.create().texOffs(58, 115).addBox(0.0F, -1.0F, -6.0F, 1.0F, 12.0F, 13.0F, new CubeDeformation(0.0F))
		.texOffs(20, 30).addBox(1.0F, 0.0F, -6.0F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 30).addBox(1.0F, 0.0F, 6.0F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, 3.0F, 0.0F, 0.0F, 0.0F, 0.1745F));

		PartDefinition Body_part47 = Waist.addOrReplaceChild("Body_part47", CubeListBuilder.create().texOffs(58, 115).addBox(-1.0F, -1.0F, -6.0F, 1.0F, 12.0F, 13.0F, new CubeDeformation(0.0F))
		.texOffs(20, 30).addBox(-2.0F, 0.0F, -6.0F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 30).addBox(-2.0F, 0.0F, 6.0F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, 3.0F, 0.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition Body_part48 = Waist.addOrReplaceChild("Body_part48", CubeListBuilder.create().texOffs(86, 125).addBox(-9.0F, 0.0F, -1.0F, 18.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 30).addBox(-10.0F, 0.119F, -2.0272F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 30).addBox(9.0F, 0.119F, -2.0272F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, 7.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition Body_part49 = Waist.addOrReplaceChild("Body_part49", CubeListBuilder.create().texOffs(86, 125).addBox(-9.0F, 0.0F, 0.0F, 18.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 30).addBox(-10.0F, 0.0F, 1.0F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 30).addBox(9.0F, 0.0F, 1.0F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.0F, -6.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition RightArm = Root.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(0, 91).addBox(-10.0F, -5.0F, -5.0F, 11.0F, 7.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(78, 81).addBox(-9.75F, 2.0F, -4.75F, 10.5F, 16.0F, 10.5F, new CubeDeformation(0.0F))
		.texOffs(0, 136).addBox(-9.0F, 2.0F, -5.0F, 5.0F, 3.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(155, 46).addBox(-10.0F, 2.0F, -5.0F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 4).addBox(-4.0F, 2.0F, 5.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(77, 70).addBox(-10.0F, -6.0F, -4.0F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(92, 45).addBox(-10.25F, 7.0F, -5.25F, 11.5F, 1.0F, 11.5F, new CubeDeformation(0.0F))
		.texOffs(73, 107).addBox(-10.25F, 9.0F, -5.25F, 11.5F, 1.0F, 11.5F, new CubeDeformation(0.0F))
		.texOffs(0, 124).addBox(-6.25F, 10.0F, -5.25F, 7.5F, 1.0F, 11.5F, new CubeDeformation(0.0F))
		.texOffs(29, 115).addBox(-9.25F, 11.0F, -5.25F, 10.5F, 1.0F, 11.5F, new CubeDeformation(0.0F))
		.texOffs(125, 37).addBox(-10.25F, 12.0F, -5.25F, 7.5F, 1.0F, 11.5F, new CubeDeformation(0.0F))
		.texOffs(124, 125).addBox(-10.25F, 15.0F, -5.25F, 6.5F, 3.25F, 11.5F, new CubeDeformation(0.0F))
		.texOffs(107, 96).addBox(-10.25F, 13.0F, -5.25F, 11.5F, 1.0F, 11.5F, new CubeDeformation(0.0F))
		.texOffs(93, 57).addBox(-10.5F, 14.0F, -5.5F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(92, 28).addBox(-10.0F, 8.0F, -5.0F, 11.0F, 6.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 21).addBox(-10.3F, 15.0F, -4.0F, 1.0F, 17.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(-13.0F, -17.0F, 0.0F));

		PartDefinition LeftArm = Root.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(70, 0).addBox(-5.0F, -5.0F, -5.0F, 11.0F, 7.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 109).addBox(-4.75F, 2.0F, -4.75F, 10.5F, 5.0F, 10.5F, new CubeDeformation(0.0F))
		.texOffs(44, 69).addBox(-5.0F, 7.0F, -5.0F, 11.0F, 11.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-4.0F, 2.0F, 5.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(134, 0).addBox(0.0F, 2.0F, -5.0F, 5.0F, 3.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(11, 21).addBox(5.0F, 2.0F, -5.0F, 1.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(77, 70).addBox(-5.0F, -6.0F, -4.0F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(93, 57).addBox(-5.5F, 14.0F, -5.5F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(17.0F, -17.0F, 0.0F));

		PartDefinition RightLeg = Root.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(0, 68).addBox(-2.0F, 0.0F, -6.0F, 11.0F, 12.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(118, 82).addBox(-1.75F, 12.0F, -5.75F, 10.5F, 2.0F, 10.5F, new CubeDeformation(0.0F))
		.texOffs(103, 0).addBox(-2.05F, 13.5F, -1.55F, 11.1F, 2.0F, 6.35F, new CubeDeformation(0.0F))
		.texOffs(141, 63).addBox(0.5F, 12.0F, -5.85F, 6.0F, 2.5F, 10.5F, new CubeDeformation(0.0F))
		.texOffs(104, 8).addBox(-1.75F, 15.0F, -5.75F, 10.5F, 8.0F, 10.5F, new CubeDeformation(0.0F))
		.texOffs(125, 26).addBox(-1.5F, 14.0F, -5.5F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(155, 21).addBox(-3.0F, 6.0F, -4.0F, 1.0F, 6.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(21, 156).addBox(9.0F, 0.0F, -4.0F, 1.0F, 12.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(108, 70).addBox(-2.25F, 18.0F, -6.25F, 11.5F, 1.0F, 11.5F, new CubeDeformation(0.0F)), PartPose.offset(-7.9F, 1.0F, 1.0F));

		PartDefinition LeftLeg = Root.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(0, 68).addBox(-2.0F, 0.0F, -6.0F, 11.0F, 12.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(118, 82).addBox(-1.75F, 12.0F, -5.75F, 10.5F, 2.0F, 10.5F, new CubeDeformation(0.0F))
		.texOffs(103, 0).addBox(-2.05F, 13.5F, -1.55F, 11.1F, 2.0F, 6.35F, new CubeDeformation(0.0F))
		.texOffs(141, 63).addBox(0.5F, 12.0F, -5.85F, 6.0F, 2.5F, 10.5F, new CubeDeformation(0.0F))
		.texOffs(44, 97).addBox(-1.75F, 15.0F, -5.75F, 10.5F, 8.0F, 10.5F, new CubeDeformation(0.0F))
		.texOffs(125, 26).addBox(-1.5F, 14.0F, -5.5F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(21, 156).addBox(-3.0F, 0.0F, -4.0F, 1.0F, 12.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(37, 156).addBox(9.0F, 7.0F, -4.0F, 1.0F, 5.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(108, 70).mirror().addBox(-2.25F, 18.0F, -6.25F, 11.5F, 1.0F, 11.5F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.0F, 1.0F, 1.0F));

		return LayerDefinition.create(meshdefinition, 192, 192);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}