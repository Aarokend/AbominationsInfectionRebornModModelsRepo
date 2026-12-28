// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class FlugzeugModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "flugzeugmodel"), "main");
	private final ModelPart waist;
	private final ModelPart movableewaistt;
	private final ModelPart ball;
	private final ModelPart appendage5;
	private final ModelPart appendagepart5;
	private final ModelPart last5;
	private final ModelPart appendage6;
	private final ModelPart appendagepart6;
	private final ModelPart last6;
	private final ModelPart Bomb;
	private final ModelPart Bomb3;
	private final ModelPart eye;
	private final ModelPart pupil;
	private final ModelPart eye6;
	private final ModelPart pupil6;
	private final ModelPart eye10;
	private final ModelPart pupil10;
	private final ModelPart eye7;
	private final ModelPart pupil7;
	private final ModelPart eye23;
	private final ModelPart pupil19;
	private final ModelPart eye9;
	private final ModelPart pupil9;
	private final ModelPart eye8;
	private final ModelPart pupil8;
	private final ModelPart eye11;
	private final ModelPart pupil11;
	private final ModelPart brain;
	private final ModelPart Bomb5;
	private final ModelPart Bomb7;
	private final ModelPart Bomb17;
	private final ModelPart Bomb18;
	private final ModelPart Bomb10;
	private final ModelPart Bomb8;
	private final ModelPart tenta2;
	private final ModelPart tentac2;
	private final ModelPart tentacl2;
	private final ModelPart brain2;
	private final ModelPart brain3;
	private final ModelPart brain5;
	private final ModelPart bone2;
	private final ModelPart bone3;
	private final ModelPart appendage2;
	private final ModelPart appendagepart2;
	private final ModelPart last2;
	private final ModelPart appendage3;
	private final ModelPart appendagepart3;
	private final ModelPart last3;
	private final ModelPart appendage4;
	private final ModelPart appendagepart4;
	private final ModelPart last4;
	private final ModelPart fin;
	private final ModelPart eye2;
	private final ModelPart pupil2;
	private final ModelPart teeth;
	private final ModelPart brain4;
	private final ModelPart tenta3;
	private final ModelPart tentac;
	private final ModelPart tentacl;
	private final ModelPart tentacle;
	private final ModelPart tenta4;
	private final ModelPart tentac3;
	private final ModelPart tentacl7;
	private final ModelPart tentacle2;
	private final ModelPart chest;
	private final ModelPart arm;
	private final ModelPart wahatevr;
	private final ModelPart hand;
	private final ModelPart finger;
	private final ModelPart finger2;
	private final ModelPart arm2;
	private final ModelPart wahatevr2;
	private final ModelPart hand2;
	private final ModelPart finger3;
	private final ModelPart finger4;
	private final ModelPart movehad;
	private final ModelPart head;
	private final ModelPart upper;
	private final ModelPart eye3;
	private final ModelPart pupil3;
	private final ModelPart bone7;
	private final ModelPart bone8;
	private final ModelPart bone9;
	private final ModelPart bone4;
	private final ModelPart bone5;
	private final ModelPart bone6;
	private final ModelPart bone10;
	private final ModelPart bone11;
	private final ModelPart bone12;
	private final ModelPart jaw;
	private final ModelPart fin2;
	private final ModelPart REALHEAD;
	private final ModelPart bone20;
	private final ModelPart tumor7;
	private final ModelPart tumor8;
	private final ModelPart movablehead;
	private final ModelPart head3;
	private final ModelPart eye12;
	private final ModelPart pupil12;
	private final ModelPart eye13;
	private final ModelPart pupil13;
	private final ModelPart eye14;
	private final ModelPart pupil14;
	private final ModelPart tentacl4;
	private final ModelPart tentacle3;
	private final ModelPart tentacler2;
	private final ModelPart tentacl5;
	private final ModelPart tentacle4;
	private final ModelPart tentacler3;
	private final ModelPart bone21;
	private final ModelPart tumor2;
	private final ModelPart tumor3;
	private final ModelPart movablehead2;
	private final ModelPart head4;
	private final ModelPart eye15;
	private final ModelPart pupil15;
	private final ModelPart eye17;
	private final ModelPart pupil17;
	private final ModelPart tentacl3;
	private final ModelPart tentacl6;
	private final ModelPart tentacle5;
	private final ModelPart tentacler5;
	private final ModelPart mouth;
	private final ModelPart mouthpart;
	private final ModelPart mouth3;
	private final ModelPart mouthpart3;
	private final ModelPart mouth2;
	private final ModelPart mouthpart2;
	private final ModelPart jaw3;
	private final ModelPart eye16;
	private final ModelPart pupil16;
	private final ModelPart arm5;
	private final ModelPart idk;
	private final ModelPart hand6;
	private final ModelPart tentac4;
	private final ModelPart tentacl8;
	private final ModelPart tentacle14;
	private final ModelPart tentac5;
	private final ModelPart tentacl9;
	private final ModelPart tentacle15;
	private final ModelPart tentac6;
	private final ModelPart tentacl10;
	private final ModelPart tentacle16;
	private final ModelPart idk2;
	private final ModelPart hand7;
	private final ModelPart tentac7;
	private final ModelPart tentacl11;
	private final ModelPart tentacle6;
	private final ModelPart tentac8;
	private final ModelPart tentacl12;
	private final ModelPart tentacle7;
	private final ModelPart tentacl13;
	private final ModelPart tentacle8;
	private final ModelPart tentacl15;
	private final ModelPart tentacle10;
	private final ModelPart tentacler7;
	private final ModelPart tentacl16;
	private final ModelPart tentacle11;
	private final ModelPart tentacler8;
	private final ModelPart fin3;
	private final ModelPart finpart;
	private final ModelPart head5;
	private final ModelPart eye18;
	private final ModelPart pupil18;
	private final ModelPart head7;
	private final ModelPart head6;
	private final ModelPart eye19;
	private final ModelPart arm6;
	private final ModelPart hand8;
	private final ModelPart finger5;
	private final ModelPart finger6;
	private final ModelPart finger7;
	private final ModelPart finger8;
	private final ModelPart arm7;
	private final ModelPart hand9;
	private final ModelPart finger9;
	private final ModelPart finger10;
	private final ModelPart finger11;
	private final ModelPart finger12;
	private final ModelPart arm9;
	private final ModelPart hand11;
	private final ModelPart arm10;
	private final ModelPart hand12;
	private final ModelPart hand13;
	private final ModelPart arm11;
	private final ModelPart brain6;
	private final ModelPart hand14;
	private final ModelPart finger17;
	private final ModelPart fingerdash;
	private final ModelPart bone26;
	private final ModelPart bone27;
	private final ModelPart bone28;
	private final ModelPart bone29;
	private final ModelPart bone30;
	private final ModelPart bone31;
	private final ModelPart arm12;
	private final ModelPart hand15;
	private final ModelPart finger18;
	private final ModelPart fingerdash2;
	private final ModelPart bone32;
	private final ModelPart bone34;
	private final ModelPart bone36;
	private final ModelPart bone38;
	private final ModelPart bone39;
	private final ModelPart bone40;
	private final ModelPart bone41;
	private final ModelPart bone42;
	private final ModelPart bone43;
	private final ModelPart jaw7;
	private final ModelPart t;
	private final ModelPart te;
	private final ModelPart ten;
	private final ModelPart tent;
	private final ModelPart tenta;
	private final ModelPart t3;
	private final ModelPart te3;
	private final ModelPart ten3;
	private final ModelPart tent3;
	private final ModelPart tenta7;
	private final ModelPart t2;
	private final ModelPart te2;
	private final ModelPart ten2;
	private final ModelPart tent2;
	private final ModelPart tenta6;
	private final ModelPart t4;
	private final ModelPart te4;
	private final ModelPart ten4;
	private final ModelPart tent4;
	private final ModelPart tenta8;

	public FlugzeugModel(ModelPart root) {
		this.waist = root.getChild("waist");
		this.movableewaistt = this.waist.getChild("movableewaistt");
		this.ball = this.movableewaistt.getChild("ball");
		this.appendage5 = this.ball.getChild("appendage5");
		this.appendagepart5 = this.appendage5.getChild("appendagepart5");
		this.last5 = this.appendagepart5.getChild("last5");
		this.appendage6 = this.ball.getChild("appendage6");
		this.appendagepart6 = this.appendage6.getChild("appendagepart6");
		this.last6 = this.appendagepart6.getChild("last6");
		this.Bomb = this.ball.getChild("Bomb");
		this.Bomb3 = this.ball.getChild("Bomb3");
		this.eye = this.ball.getChild("eye");
		this.pupil = this.eye.getChild("pupil");
		this.eye6 = this.ball.getChild("eye6");
		this.pupil6 = this.eye6.getChild("pupil6");
		this.eye10 = this.ball.getChild("eye10");
		this.pupil10 = this.eye10.getChild("pupil10");
		this.eye7 = this.ball.getChild("eye7");
		this.pupil7 = this.eye7.getChild("pupil7");
		this.eye23 = this.ball.getChild("eye23");
		this.pupil19 = this.eye23.getChild("pupil19");
		this.eye9 = this.ball.getChild("eye9");
		this.pupil9 = this.eye9.getChild("pupil9");
		this.eye8 = this.ball.getChild("eye8");
		this.pupil8 = this.eye8.getChild("pupil8");
		this.eye11 = this.ball.getChild("eye11");
		this.pupil11 = this.eye11.getChild("pupil11");
		this.brain = this.ball.getChild("brain");
		this.Bomb5 = this.ball.getChild("Bomb5");
		this.Bomb7 = this.ball.getChild("Bomb7");
		this.Bomb17 = this.ball.getChild("Bomb17");
		this.Bomb18 = this.Bomb17.getChild("Bomb18");
		this.Bomb10 = this.ball.getChild("Bomb10");
		this.Bomb8 = this.ball.getChild("Bomb8");
		this.tenta2 = this.ball.getChild("tenta2");
		this.tentac2 = this.tenta2.getChild("tentac2");
		this.tentacl2 = this.tentac2.getChild("tentacl2");
		this.brain2 = this.ball.getChild("brain2");
		this.brain3 = this.ball.getChild("brain3");
		this.brain5 = this.ball.getChild("brain5");
		this.bone2 = this.ball.getChild("bone2");
		this.bone3 = this.bone2.getChild("bone3");
		this.appendage2 = this.bone3.getChild("appendage2");
		this.appendagepart2 = this.appendage2.getChild("appendagepart2");
		this.last2 = this.appendagepart2.getChild("last2");
		this.appendage3 = this.bone3.getChild("appendage3");
		this.appendagepart3 = this.appendage3.getChild("appendagepart3");
		this.last3 = this.appendagepart3.getChild("last3");
		this.appendage4 = this.bone3.getChild("appendage4");
		this.appendagepart4 = this.appendage4.getChild("appendagepart4");
		this.last4 = this.appendagepart4.getChild("last4");
		this.fin = this.bone3.getChild("fin");
		this.eye2 = this.bone3.getChild("eye2");
		this.pupil2 = this.eye2.getChild("pupil2");
		this.teeth = this.bone2.getChild("teeth");
		this.brain4 = this.bone2.getChild("brain4");
		this.tenta3 = this.ball.getChild("tenta3");
		this.tentac = this.tenta3.getChild("tentac");
		this.tentacl = this.tentac.getChild("tentacl");
		this.tentacle = this.tentacl.getChild("tentacle");
		this.tenta4 = this.ball.getChild("tenta4");
		this.tentac3 = this.tenta4.getChild("tentac3");
		this.tentacl7 = this.tentac3.getChild("tentacl7");
		this.tentacle2 = this.tentacl7.getChild("tentacle2");
		this.chest = this.ball.getChild("chest");
		this.arm = this.chest.getChild("arm");
		this.wahatevr = this.arm.getChild("wahatevr");
		this.hand = this.wahatevr.getChild("hand");
		this.finger = this.hand.getChild("finger");
		this.finger2 = this.hand.getChild("finger2");
		this.arm2 = this.chest.getChild("arm2");
		this.wahatevr2 = this.arm2.getChild("wahatevr2");
		this.hand2 = this.wahatevr2.getChild("hand2");
		this.finger3 = this.hand2.getChild("finger3");
		this.finger4 = this.hand2.getChild("finger4");
		this.movehad = this.chest.getChild("movehad");
		this.head = this.movehad.getChild("head");
		this.upper = this.head.getChild("upper");
		this.eye3 = this.upper.getChild("eye3");
		this.pupil3 = this.eye3.getChild("pupil3");
		this.bone7 = this.upper.getChild("bone7");
		this.bone8 = this.bone7.getChild("bone8");
		this.bone9 = this.bone8.getChild("bone9");
		this.bone4 = this.upper.getChild("bone4");
		this.bone5 = this.bone4.getChild("bone5");
		this.bone6 = this.bone5.getChild("bone6");
		this.bone10 = this.upper.getChild("bone10");
		this.bone11 = this.bone10.getChild("bone11");
		this.bone12 = this.bone11.getChild("bone12");
		this.jaw = this.head.getChild("jaw");
		this.fin2 = this.ball.getChild("fin2");
		this.REALHEAD = this.ball.getChild("REALHEAD");
		this.bone20 = this.REALHEAD.getChild("bone20");
		this.tumor7 = this.bone20.getChild("tumor7");
		this.tumor8 = this.bone20.getChild("tumor8");
		this.movablehead = this.bone20.getChild("movablehead");
		this.head3 = this.movablehead.getChild("head3");
		this.eye12 = this.head3.getChild("eye12");
		this.pupil12 = this.eye12.getChild("pupil12");
		this.eye13 = this.head3.getChild("eye13");
		this.pupil13 = this.eye13.getChild("pupil13");
		this.eye14 = this.head3.getChild("eye14");
		this.pupil14 = this.eye14.getChild("pupil14");
		this.tentacl4 = this.head3.getChild("tentacl4");
		this.tentacle3 = this.tentacl4.getChild("tentacle3");
		this.tentacler2 = this.tentacle3.getChild("tentacler2");
		this.tentacl5 = this.head3.getChild("tentacl5");
		this.tentacle4 = this.tentacl5.getChild("tentacle4");
		this.tentacler3 = this.tentacle4.getChild("tentacler3");
		this.bone21 = this.REALHEAD.getChild("bone21");
		this.tumor2 = this.bone21.getChild("tumor2");
		this.tumor3 = this.bone21.getChild("tumor3");
		this.movablehead2 = this.bone21.getChild("movablehead2");
		this.head4 = this.movablehead2.getChild("head4");
		this.eye15 = this.head4.getChild("eye15");
		this.pupil15 = this.eye15.getChild("pupil15");
		this.eye17 = this.head4.getChild("eye17");
		this.pupil17 = this.eye17.getChild("pupil17");
		this.tentacl3 = this.head4.getChild("tentacl3");
		this.tentacl6 = this.head4.getChild("tentacl6");
		this.tentacle5 = this.tentacl6.getChild("tentacle5");
		this.tentacler5 = this.tentacle5.getChild("tentacler5");
		this.mouth = this.ball.getChild("mouth");
		this.mouthpart = this.mouth.getChild("mouthpart");
		this.mouth3 = this.ball.getChild("mouth3");
		this.mouthpart3 = this.mouth3.getChild("mouthpart3");
		this.mouth2 = this.ball.getChild("mouth2");
		this.mouthpart2 = this.mouth2.getChild("mouthpart2");
		this.jaw3 = this.ball.getChild("jaw3");
		this.eye16 = this.jaw3.getChild("eye16");
		this.pupil16 = this.eye16.getChild("pupil16");
		this.arm5 = this.ball.getChild("arm5");
		this.idk = this.arm5.getChild("idk");
		this.hand6 = this.idk.getChild("hand6");
		this.tentac4 = this.hand6.getChild("tentac4");
		this.tentacl8 = this.tentac4.getChild("tentacl8");
		this.tentacle14 = this.tentacl8.getChild("tentacle14");
		this.tentac5 = this.hand6.getChild("tentac5");
		this.tentacl9 = this.tentac5.getChild("tentacl9");
		this.tentacle15 = this.tentacl9.getChild("tentacle15");
		this.tentac6 = this.hand6.getChild("tentac6");
		this.tentacl10 = this.tentac6.getChild("tentacl10");
		this.tentacle16 = this.tentacl10.getChild("tentacle16");
		this.idk2 = this.arm5.getChild("idk2");
		this.hand7 = this.idk2.getChild("hand7");
		this.tentac7 = this.hand7.getChild("tentac7");
		this.tentacl11 = this.tentac7.getChild("tentacl11");
		this.tentacle6 = this.tentacl11.getChild("tentacle6");
		this.tentac8 = this.hand7.getChild("tentac8");
		this.tentacl12 = this.tentac8.getChild("tentacl12");
		this.tentacle7 = this.tentacl12.getChild("tentacle7");
		this.tentacl13 = this.ball.getChild("tentacl13");
		this.tentacle8 = this.tentacl13.getChild("tentacle8");
		this.tentacl15 = this.ball.getChild("tentacl15");
		this.tentacle10 = this.tentacl15.getChild("tentacle10");
		this.tentacler7 = this.tentacle10.getChild("tentacler7");
		this.tentacl16 = this.ball.getChild("tentacl16");
		this.tentacle11 = this.tentacl16.getChild("tentacle11");
		this.tentacler8 = this.tentacle11.getChild("tentacler8");
		this.fin3 = this.ball.getChild("fin3");
		this.finpart = this.fin3.getChild("finpart");
		this.head5 = this.ball.getChild("head5");
		this.eye18 = this.head5.getChild("eye18");
		this.pupil18 = this.eye18.getChild("pupil18");
		this.head7 = this.ball.getChild("head7");
		this.head6 = this.ball.getChild("head6");
		this.eye19 = this.head6.getChild("eye19");
		this.arm6 = this.ball.getChild("arm6");
		this.hand8 = this.arm6.getChild("hand8");
		this.finger5 = this.hand8.getChild("finger5");
		this.finger6 = this.hand8.getChild("finger6");
		this.finger7 = this.hand8.getChild("finger7");
		this.finger8 = this.hand8.getChild("finger8");
		this.arm7 = this.ball.getChild("arm7");
		this.hand9 = this.arm7.getChild("hand9");
		this.finger9 = this.hand9.getChild("finger9");
		this.finger10 = this.hand9.getChild("finger10");
		this.finger11 = this.hand9.getChild("finger11");
		this.finger12 = this.hand9.getChild("finger12");
		this.arm9 = this.ball.getChild("arm9");
		this.hand11 = this.arm9.getChild("hand11");
		this.arm10 = this.ball.getChild("arm10");
		this.hand12 = this.arm10.getChild("hand12");
		this.hand13 = this.arm10.getChild("hand13");
		this.arm11 = this.ball.getChild("arm11");
		this.brain6 = this.arm11.getChild("brain6");
		this.hand14 = this.arm11.getChild("hand14");
		this.finger17 = this.hand14.getChild("finger17");
		this.fingerdash = this.finger17.getChild("fingerdash");
		this.bone26 = this.hand14.getChild("bone26");
		this.bone27 = this.bone26.getChild("bone27");
		this.bone28 = this.hand14.getChild("bone28");
		this.bone29 = this.bone28.getChild("bone29");
		this.bone30 = this.hand14.getChild("bone30");
		this.bone31 = this.bone30.getChild("bone31");
		this.arm12 = this.ball.getChild("arm12");
		this.hand15 = this.arm12.getChild("hand15");
		this.finger18 = this.hand15.getChild("finger18");
		this.fingerdash2 = this.finger18.getChild("fingerdash2");
		this.bone32 = this.hand15.getChild("bone32");
		this.bone34 = this.bone32.getChild("bone34");
		this.bone36 = this.hand15.getChild("bone36");
		this.bone38 = this.bone36.getChild("bone38");
		this.bone39 = this.hand15.getChild("bone39");
		this.bone40 = this.bone39.getChild("bone40");
		this.bone41 = this.ball.getChild("bone41");
		this.bone42 = this.bone41.getChild("bone42");
		this.bone43 = this.bone42.getChild("bone43");
		this.jaw7 = this.ball.getChild("jaw7");
		this.t = this.movableewaistt.getChild("t");
		this.te = this.t.getChild("te");
		this.ten = this.te.getChild("ten");
		this.tent = this.ten.getChild("tent");
		this.tenta = this.tent.getChild("tenta");
		this.t3 = this.movableewaistt.getChild("t3");
		this.te3 = this.t3.getChild("te3");
		this.ten3 = this.te3.getChild("ten3");
		this.tent3 = this.ten3.getChild("tent3");
		this.tenta7 = this.tent3.getChild("tenta7");
		this.t2 = this.movableewaistt.getChild("t2");
		this.te2 = this.t2.getChild("te2");
		this.ten2 = this.te2.getChild("ten2");
		this.tent2 = this.ten2.getChild("tent2");
		this.tenta6 = this.tent2.getChild("tenta6");
		this.t4 = this.movableewaistt.getChild("t4");
		this.te4 = this.t4.getChild("te4");
		this.ten4 = this.te4.getChild("ten4");
		this.tent4 = this.ten4.getChild("tent4");
		this.tenta8 = this.tent4.getChild("tenta8");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition waist = partdefinition.addOrReplaceChild("waist", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition movableewaistt = waist.addOrReplaceChild("movableewaistt", CubeListBuilder.create(), PartPose.offset(-0.48F, -0.8F, -0.08F));

		PartDefinition ball = movableewaistt.addOrReplaceChild("ball", CubeListBuilder.create().texOffs(0, 111).addBox(-23.9893F, -46.478F, -26.9346F, 49.0F, 9.0F, 54.0F, new CubeDeformation(0.0F))
		.texOffs(85, 238).addBox(-1.2893F, -47.478F, -37.0346F, 0.0F, 17.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(100, 228).addBox(-36.9893F, -46.478F, 18.0654F, 13.0F, 15.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-31.2176F, -38.0F, -32.7063F, 62.0F, 38.0F, 65.0F, new CubeDeformation(0.0F))
		.texOffs(212, 108).addBox(-8.0F, -52.6F, -25.0F, 9.0F, 2.0F, 51.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.48F, 0.8F, 0.08F, 0.0F, 1.5708F, 0.0F));

		PartDefinition tet_r1 = ball.addOrReplaceChild("tet_r1", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(29.9228F, -15.5025F, -3.2085F, 3.1123F, 1.2862F, -1.9717F));

		PartDefinition tet_r2 = ball.addOrReplaceChild("tet_r2", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(29.3228F, -14.8025F, 1.6915F, 1.0005F, 1.2028F, 2.2278F));

		PartDefinition tet_r3 = ball.addOrReplaceChild("tet_r3", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(30.5228F, -14.8025F, -0.9085F, -0.1761F, 1.3722F, 1.0168F));

		PartDefinition tet_r4 = ball.addOrReplaceChild("tet_r4", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(30.5228F, -31.8025F, -0.3085F, -2.9415F, 1.2309F, -1.7483F));

		PartDefinition tet_r5 = ball.addOrReplaceChild("tet_r5", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(30.3228F, -32.5025F, -3.2085F, -1.1034F, 1.3578F, 0.1538F));

		PartDefinition cube_r1 = ball.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(128, 174).addBox(-1.28F, -0.33F, 0.0F, 12.0F, 21.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.064F, -3.5F, 9.58F, 2.9075F, 0.1371F, 2.8556F));

		PartDefinition cube_r2 = ball.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(127, 174).addBox(-6.0F, -10.5F, 0.0F, 12.0F, 21.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4636F, 9.625F, 10.0491F, 2.7357F, 0.4082F, 2.942F));

		PartDefinition cube_r3 = ball.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(116, 174).addBox(-12.28F, -0.33F, 0.0F, 23.0F, 21.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.864F, 0.0F, -0.02F, 2.6236F, -1.5287F, -3.1359F));

		PartDefinition cube_r4 = ball.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(114, 174).addBox(-12.28F, -0.33F, 0.0F, 25.0F, 21.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.836F, -0.5F, -1.52F, -2.6232F, 1.5115F, -2.3737F));

		PartDefinition cube_r5 = ball.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(114, 174).addBox(-12.28F, -0.33F, 0.0F, 25.0F, 21.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.636F, 0.0F, -11.22F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r6 = ball.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 103).addBox(-11.0F, -4.0F, -27.0F, 22.0F, 8.0F, 54.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.9893F, -47.478F, 0.3654F, 0.0F, 0.0F, -0.2182F));

		PartDefinition cube_r7 = ball.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(22, 103).addBox(-13.5F, -4.0F, -27.0F, 27.0F, 8.0F, 54.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.5107F, -48.478F, 0.2654F, 0.0F, 0.0175F, 0.1309F));

		PartDefinition appendage5 = ball.addOrReplaceChild("appendage5", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5947F, -10.3026F, 31.7405F, -1.9581F, -0.018F, -2.2967F));

		PartDefinition tet_r6 = appendage5.addOrReplaceChild("tet_r6", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -2.1999F, -0.949F, 1.9344F, -0.0808F, 1.8228F));

		PartDefinition tet_r7 = appendage5.addOrReplaceChild("tet_r7", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -3.4999F, -0.949F, 1.4509F, 0.0804F, 1.9109F));

		PartDefinition tet_r8 = appendage5.addOrReplaceChild("tet_r8", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -0.6999F, -0.949F, 1.6435F, -0.0076F, 1.298F));

		PartDefinition tet_r9 = appendage5.addOrReplaceChild("tet_r9", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -3.4999F, -0.949F, 1.6326F, -0.1815F, -1.3493F));

		PartDefinition tet_r10 = appendage5.addOrReplaceChild("tet_r10", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -2.1999F, -0.949F, 1.808F, 0.0797F, -1.3672F));

		PartDefinition tet_r11 = appendage5.addOrReplaceChild("tet_r11", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -0.6999F, -0.949F, 1.5026F, 0.0797F, -1.3672F));

		PartDefinition cube_r8 = appendage5.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(324, 90).addBox(-5.0F, -4.0F, -1.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.5F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r9 = appendage5.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(303, 90).addBox(-1.0F, -4.0F, -1.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.1F, 0.0F, 0.1745F, 0.0F));

		PartDefinition appendagepart5 = appendage5.addOrReplaceChild("appendagepart5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -4.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition tet_r12 = appendagepart5.addOrReplaceChild("tet_r12", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -2.3999F, -0.449F, 1.4801F, 0.044F, 1.3796F));

		PartDefinition tet_r13 = appendagepart5.addOrReplaceChild("tet_r13", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -1.0999F, -0.449F, 1.4889F, 0.0388F, 1.8183F));

		PartDefinition tet_r14 = appendagepart5.addOrReplaceChild("tet_r14", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -2.3999F, -0.449F, 1.7414F, -0.1736F, -1.7939F));

		PartDefinition tet_r15 = appendagepart5.addOrReplaceChild("tet_r15", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -1.0999F, -0.449F, 1.6338F, -0.2686F, -1.3549F));

		PartDefinition cube_r10 = appendagepart5.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(254, 92).addBox(-3.82F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.41F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r11 = appendagepart5.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(262, 92).addBox(-0.72F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.082F, 0.0F, 0.1745F, 0.0F));

		PartDefinition last5 = appendagepart5.addOrReplaceChild("last5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.0F, -0.4F, 0.3058F, 0.0395F, 0.0184F));

		PartDefinition tet_r16 = last5.addOrReplaceChild("tet_r16", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5825F, -0.1999F, -0.049F, 1.2313F, 0.3956F, 1.5702F));

		PartDefinition tet_r17 = last5.addOrReplaceChild("tet_r17", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0825F, -2.1999F, -0.049F, 1.7326F, 0.3968F, 2.3777F));

		PartDefinition tet_r18 = last5.addOrReplaceChild("tet_r18", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0175F, -2.2999F, -0.049F, 2.1455F, 0.4397F, 3.0148F));

		PartDefinition tet_r19 = last5.addOrReplaceChild("tet_r19", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0175F, -1.0999F, -0.049F, 2.019F, -0.0294F, -1.8563F));

		PartDefinition cube_r12 = last5.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(270, 92).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2481F, -1.3706F, -0.0166F, 0.0F, -0.0873F, 0.0F));

		PartDefinition appendage6 = ball.addOrReplaceChild("appendage6", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.5947F, -4.3026F, 31.0405F, -1.8379F, 0.018F, 0.8449F));

		PartDefinition tet_r20 = appendage6.addOrReplaceChild("tet_r20", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -2.1999F, -0.949F, 1.9344F, -0.0808F, 1.8228F));

		PartDefinition tet_r21 = appendage6.addOrReplaceChild("tet_r21", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -3.4999F, -0.949F, 1.4509F, 0.0804F, 1.9109F));

		PartDefinition tet_r22 = appendage6.addOrReplaceChild("tet_r22", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -0.6999F, -0.949F, 1.6435F, -0.0076F, 1.298F));

		PartDefinition tet_r23 = appendage6.addOrReplaceChild("tet_r23", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -3.4999F, -0.949F, 1.6326F, -0.1815F, -1.3493F));

		PartDefinition tet_r24 = appendage6.addOrReplaceChild("tet_r24", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -2.1999F, -0.949F, 1.808F, 0.0797F, -1.3672F));

		PartDefinition tet_r25 = appendage6.addOrReplaceChild("tet_r25", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -0.6999F, -0.949F, 1.5026F, 0.0797F, -1.3672F));

		PartDefinition cube_r13 = appendage6.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(324, 90).addBox(-5.0F, -4.0F, -1.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.5F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r14 = appendage6.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(303, 90).addBox(-1.0F, -4.0F, -1.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.1F, 0.0F, 0.1745F, 0.0F));

		PartDefinition appendagepart6 = appendage6.addOrReplaceChild("appendagepart6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -4.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition tet_r26 = appendagepart6.addOrReplaceChild("tet_r26", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -2.3999F, -0.449F, 1.4801F, 0.044F, 1.3796F));

		PartDefinition tet_r27 = appendagepart6.addOrReplaceChild("tet_r27", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -1.0999F, -0.449F, 1.4889F, 0.0388F, 1.8183F));

		PartDefinition tet_r28 = appendagepart6.addOrReplaceChild("tet_r28", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -2.3999F, -0.449F, 1.7414F, -0.1736F, -1.7939F));

		PartDefinition tet_r29 = appendagepart6.addOrReplaceChild("tet_r29", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -1.0999F, -0.449F, 1.6338F, -0.2686F, -1.3549F));

		PartDefinition cube_r15 = appendagepart6.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(254, 92).addBox(-3.82F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.41F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r16 = appendagepart6.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(262, 92).addBox(-0.72F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.082F, 0.0F, 0.1745F, 0.0F));

		PartDefinition last6 = appendagepart6.addOrReplaceChild("last6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.0F, -0.4F, 0.3058F, 0.0395F, 0.0184F));

		PartDefinition tet_r30 = last6.addOrReplaceChild("tet_r30", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5825F, -0.1999F, -0.049F, 1.2313F, 0.3956F, 1.5702F));

		PartDefinition tet_r31 = last6.addOrReplaceChild("tet_r31", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0825F, -2.1999F, -0.049F, 1.7326F, 0.3968F, 2.3777F));

		PartDefinition tet_r32 = last6.addOrReplaceChild("tet_r32", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0175F, -2.2999F, -0.049F, 2.1455F, 0.4397F, 3.0148F));

		PartDefinition tet_r33 = last6.addOrReplaceChild("tet_r33", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0175F, -1.0999F, -0.049F, 2.019F, -0.0294F, -1.8563F));

		PartDefinition cube_r17 = last6.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(270, 92).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2481F, -1.3706F, -0.0166F, 0.0F, -0.0873F, 0.0F));

		PartDefinition Bomb = ball.addOrReplaceChild("Bomb", CubeListBuilder.create().texOffs(198, 174).addBox(-4.5F, -2.5F, 0.1F, 7.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 2.8615F, -13.6707F, 1.4835F, 0.0F, 0.0F));

		PartDefinition Bomb3 = ball.addOrReplaceChild("Bomb3", CubeListBuilder.create().texOffs(198, 174).addBox(-3.5F, -3.0F, -3.5F, 7.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6602F, 1.4479F, -14.9327F, 1.6053F, -0.2577F, -1.334F));

		PartDefinition eye = ball.addOrReplaceChild("eye", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.49F, -20.708F, -31.7431F, 1.7449F, 0.0059F, -3.0449F));

		PartDefinition cube_r18 = eye.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(206, 110).addBox(-1.4922F, -1.5001F, -1.4003F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2974F, -3.6929F, 0.0552F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r19 = eye.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(206, 103).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4262F, 5.828F, 1.7325F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil = eye.addOrReplaceChild("pupil", CubeListBuilder.create(), PartPose.offset(-0.4276F, -5.4062F, 0.2905F));

		PartDefinition cube_r20 = pupil.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(206, 117).addBox(-0.1589F, -12.7457F, -1.1908F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye6 = ball.addOrReplaceChild("eye6", CubeListBuilder.create(), PartPose.offsetAndRotation(29.41F, -20.708F, -26.7431F, -2.3507F, 1.3498F, -0.8033F));

		PartDefinition cube_r21 = eye6.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(206, 110).addBox(-1.4922F, -1.5001F, -1.4003F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2974F, -3.6929F, 0.0552F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r22 = eye6.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(206, 103).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4262F, 5.828F, 1.7325F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil6 = eye6.addOrReplaceChild("pupil6", CubeListBuilder.create(), PartPose.offset(-0.4276F, -5.4062F, 0.2905F));

		PartDefinition cube_r23 = pupil6.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(206, 117).addBox(-0.1589F, -12.7457F, -1.1908F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye10 = ball.addOrReplaceChild("eye10", CubeListBuilder.create(), PartPose.offsetAndRotation(29.41F, -28.708F, 30.7569F, -2.2493F, -0.0122F, -1.612F));

		PartDefinition cube_r24 = eye10.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(206, 110).addBox(-1.4922F, -1.5001F, -1.4003F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2974F, -3.6929F, 0.0552F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r25 = eye10.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(206, 103).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4262F, 5.828F, 1.7325F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil10 = eye10.addOrReplaceChild("pupil10", CubeListBuilder.create(), PartPose.offset(-0.4276F, -5.4062F, 0.2905F));

		PartDefinition cube_r26 = pupil10.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(206, 117).addBox(-0.1589F, -12.7457F, -1.1908F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye7 = ball.addOrReplaceChild("eye7", CubeListBuilder.create(), PartPose.offsetAndRotation(29.41F, -29.708F, -23.7431F, 3.0633F, 0.7161F, -1.6671F));

		PartDefinition cube_r27 = eye7.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(206, 110).addBox(-1.4922F, -1.5001F, -1.4003F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2974F, -3.6929F, 0.0552F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r28 = eye7.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(206, 103).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4262F, 5.828F, 1.7325F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil7 = eye7.addOrReplaceChild("pupil7", CubeListBuilder.create(), PartPose.offset(-0.4276F, -5.4062F, 0.2905F));

		PartDefinition cube_r29 = pupil7.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(206, 117).addBox(-0.1589F, -12.7457F, -1.1908F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye23 = ball.addOrReplaceChild("eye23", CubeListBuilder.create(), PartPose.offsetAndRotation(27.41F, -37.408F, -29.8432F, 2.4141F, 1.4478F, 2.501F));

		PartDefinition cube_r30 = eye23.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(206, 110).addBox(-1.4922F, -1.5001F, -1.4003F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2974F, -3.6929F, 0.0552F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r31 = eye23.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(206, 103).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4262F, 5.828F, 1.7325F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil19 = eye23.addOrReplaceChild("pupil19", CubeListBuilder.create(), PartPose.offset(-0.4276F, -5.4062F, 0.2905F));

		PartDefinition cube_r32 = pupil19.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(206, 117).addBox(-0.1589F, -12.7457F, -1.1908F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye9 = ball.addOrReplaceChild("eye9", CubeListBuilder.create(), PartPose.offsetAndRotation(29.41F, -16.708F, 23.9568F, 3.0757F, -0.4596F, -1.5864F));

		PartDefinition cube_r33 = eye9.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(206, 110).addBox(-1.4922F, -1.5001F, -1.4003F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2974F, -3.6929F, 0.0552F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r34 = eye9.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(206, 103).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4262F, 5.828F, 1.7325F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil9 = eye9.addOrReplaceChild("pupil9", CubeListBuilder.create(), PartPose.offset(-0.4276F, -5.4062F, 0.2905F));

		PartDefinition cube_r35 = pupil9.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(206, 117).addBox(-0.1589F, -12.7457F, -1.1908F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye8 = ball.addOrReplaceChild("eye8", CubeListBuilder.create(), PartPose.offsetAndRotation(29.41F, -9.708F, -19.7431F, 3.1013F, 0.7187F, -1.6093F));

		PartDefinition cube_r36 = eye8.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(206, 110).addBox(-1.4922F, -1.5001F, -1.4003F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2974F, -3.6929F, 0.0552F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r37 = eye8.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(206, 103).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4262F, 5.828F, 1.7325F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil8 = eye8.addOrReplaceChild("pupil8", CubeListBuilder.create(), PartPose.offset(-0.4276F, -5.4062F, 0.2905F));

		PartDefinition cube_r38 = pupil8.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(206, 117).addBox(-0.1589F, -12.7457F, -1.1908F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye11 = ball.addOrReplaceChild("eye11", CubeListBuilder.create(), PartPose.offsetAndRotation(29.41F, -24.708F, 23.9568F, 3.1078F, -0.4588F, -1.5678F));

		PartDefinition cube_r39 = eye11.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(206, 110).addBox(-1.4922F, -1.5001F, -1.4003F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2974F, -3.6929F, 0.0552F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r40 = eye11.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(206, 103).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4262F, 5.828F, 1.7325F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil11 = eye11.addOrReplaceChild("pupil11", CubeListBuilder.create(), PartPose.offset(-0.4276F, -5.4062F, 0.2905F));

		PartDefinition cube_r41 = pupil11.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(206, 117).addBox(-0.1589F, -12.7457F, -1.1908F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition brain = ball.addOrReplaceChild("brain", CubeListBuilder.create().texOffs(198, 187).addBox(-3.9597F, -2.6101F, -3.146F, 4.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.409F, -47.3213F, -19.1114F, -1.406F, -0.0345F, 0.0123F));

		PartDefinition cube_r42 = brain.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(198, 198).addBox(-2.24F, -2.36F, -2.2F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5203F, 0.9139F, -0.154F, 0.0F, 0.0F, 0.1745F));

		PartDefinition Bomb5 = ball.addOrReplaceChild("Bomb5", CubeListBuilder.create().texOffs(198, 174).addBox(-3.5F, -3.0F, -3.5F, 7.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6602F, -22.5521F, -32.9327F, 1.6053F, -0.2577F, -1.334F));

		PartDefinition Bomb7 = ball.addOrReplaceChild("Bomb7", CubeListBuilder.create().texOffs(198, 174).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.3398F, -29.5521F, -32.9327F, 0.2963F, -0.2577F, -1.334F));

		PartDefinition Bomb17 = ball.addOrReplaceChild("Bomb17", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8398F, -8.2521F, 31.6673F, 0.0F, 0.0F, 1.309F));

		PartDefinition Bomb18 = Bomb17.addOrReplaceChild("Bomb18", CubeListBuilder.create().texOffs(201, 174).addBox(-0.5F, -2.0F, -3.5F, 4.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.6489F, -0.2577F, -1.334F));

		PartDefinition Bomb10 = ball.addOrReplaceChild("Bomb10", CubeListBuilder.create().texOffs(198, 174).addBox(-3.5F, -2.0F, -3.5F, 7.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(30.2602F, -14.5521F, 10.7674F, 0.2963F, -0.2577F, -1.334F));

		PartDefinition Bomb8 = ball.addOrReplaceChild("Bomb8", CubeListBuilder.create().texOffs(198, 174).addBox(-3.5F, -3.0F, -3.5F, 5.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0398F, -23.5521F, -32.9327F, -0.4983F, 0.077F, -1.2337F));

		PartDefinition tenta2 = ball.addOrReplaceChild("tenta2", CubeListBuilder.create().texOffs(66, 88).addBox(-1.3215F, -1.5742F, -8.7124F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.911F, -19.0753F, -31.0613F, 0.4917F, -0.7864F, -1.8947F));

		PartDefinition tentac2 = tenta2.addOrReplaceChild("tentac2", CubeListBuilder.create().texOffs(106, 164).addBox(-1.2508F, -0.1512F, -6.0508F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5623F, 0.9176F, -7.9904F, -0.2086F, -0.2852F, -2.3775F));

		PartDefinition tentacl2 = tentac2.addOrReplaceChild("tentacl2", CubeListBuilder.create().texOffs(57, 206).addBox(-0.6102F, -0.6997F, -6.1618F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2523F, 0.6419F, -5.8079F, 0.0645F, 0.828F, -3.094F));

		PartDefinition brain2 = ball.addOrReplaceChild("brain2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2431F, -55.6632F, 6.4616F, -1.175F, 0.4442F, -0.0008F));

		PartDefinition cube_r43 = brain2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(243, 247).addBox(1.76F, 0.64F, -2.2F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1703F, 0.5139F, 0.546F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r44 = brain2.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(237, 246).addBox(-2.24F, -2.36F, -2.2F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5703F, 0.6139F, -0.154F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r45 = brain2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(236, 245).addBox(-4.0F, -1.48F, -0.88F, 4.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4097F, -1.4301F, -1.566F, -0.1739F, -0.0151F, -0.3477F));

		PartDefinition brain3 = ball.addOrReplaceChild("brain3", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.7569F, -35.6632F, -32.9384F, -0.411F, 0.3955F, 0.8625F));

		PartDefinition cube_r46 = brain3.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(243, 247).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1653F, -5.4454F, -1.1138F, 0.0F, 1.3526F, 0.1745F));

		PartDefinition cube_r47 = brain3.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(237, 246).addBox(-2.24F, -2.36F, -2.2F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5703F, -1.7861F, -0.154F, 0.0F, 0.0F, -0.6109F));

		PartDefinition cube_r48 = brain3.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(236, 245).addBox(-4.0F, -1.48F, -0.88F, 4.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4097F, -1.4301F, -1.566F, -0.1739F, -0.0151F, -0.3477F));

		PartDefinition brain5 = ball.addOrReplaceChild("brain5", CubeListBuilder.create(), PartPose.offsetAndRotation(30.4466F, -37.8774F, -8.2457F, -1.5047F, -0.1698F, 0.2577F));

		PartDefinition cube_r49 = brain5.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(240, 247).addBox(-2.5F, -2.0F, -2.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1263F, 0.53F, -0.9763F, 0.0F, 1.3526F, 0.1745F));

		PartDefinition bone2 = ball.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(294, 1).addBox(-5.0F, -15.0F, -5.0F, 9.0F, 15.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(294, 25).addBox(-4.6F, -14.4F, -5.6F, 8.0F, 14.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.0F, -5.0F, -28.5F, 2.0623F, 0.7874F, -0.0069F));

		PartDefinition bone3 = bone2.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4F, -14.0F, -1.0F, 1.0284F, -0.0066F, -0.0007F));

		PartDefinition tet_r34 = bone3.addOrReplaceChild("tet_r34", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0772F, -10.6025F, -0.2085F, 2.968F, 1.305F, 2.6814F));

		PartDefinition tet_r35 = bone3.addOrReplaceChild("tet_r35", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0228F, -10.6025F, -2.0085F, 0.3595F, -1.0358F, -0.1074F));

		PartDefinition tet_r36 = bone3.addOrReplaceChild("tet_r36", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4228F, -10.6025F, -3.1085F, 0.1253F, -0.3901F, 0.0423F));

		PartDefinition tet_r37 = bone3.addOrReplaceChild("tet_r37", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6772F, -10.6025F, -2.2085F, 0.3849F, 0.9298F, 0.1151F));

		PartDefinition tet_r38 = bone3.addOrReplaceChild("tet_r38", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0772F, -10.6025F, 2.6915F, 3.0559F, 0.6573F, 2.881F));

		PartDefinition cube_r50 = bone3.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(254, 61).addBox(-5.5F, -2.0F, -5.5F, 11.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -9.0F, -0.1F, 0.0F, 0.829F, 0.0F));

		PartDefinition cube_r51 = bone3.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(254, 44).addBox(-5.0F, -7.0F, -5.0F, 10.0F, 7.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7418F, 0.0F));

		PartDefinition appendage2 = bone3.addOrReplaceChild("appendage2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5947F, -9.3026F, 3.9405F, -1.3146F, -0.7409F, -0.0591F));

		PartDefinition tet_r39 = appendage2.addOrReplaceChild("tet_r39", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -2.1999F, -0.949F, 1.9344F, -0.0808F, 1.8228F));

		PartDefinition tet_r40 = appendage2.addOrReplaceChild("tet_r40", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -3.4999F, -0.949F, 1.4509F, 0.0804F, 1.9109F));

		PartDefinition tet_r41 = appendage2.addOrReplaceChild("tet_r41", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -0.6999F, -0.949F, 1.6435F, -0.0076F, 1.298F));

		PartDefinition tet_r42 = appendage2.addOrReplaceChild("tet_r42", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -3.4999F, -0.949F, 1.6326F, -0.1815F, -1.3493F));

		PartDefinition tet_r43 = appendage2.addOrReplaceChild("tet_r43", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -2.1999F, -0.949F, 1.808F, 0.0797F, -1.3672F));

		PartDefinition tet_r44 = appendage2.addOrReplaceChild("tet_r44", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -0.6999F, -0.949F, 1.5026F, 0.0797F, -1.3672F));

		PartDefinition cube_r52 = appendage2.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(324, 90).addBox(-5.0F, -4.0F, -1.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.5F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r53 = appendage2.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(303, 90).addBox(-1.0F, -4.0F, -1.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.1F, 0.0F, 0.1745F, 0.0F));

		PartDefinition appendagepart2 = appendage2.addOrReplaceChild("appendagepart2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -4.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition tet_r45 = appendagepart2.addOrReplaceChild("tet_r45", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -2.3999F, -0.449F, 1.4801F, 0.044F, 1.3796F));

		PartDefinition tet_r46 = appendagepart2.addOrReplaceChild("tet_r46", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -1.0999F, -0.449F, 1.4889F, 0.0388F, 1.8183F));

		PartDefinition tet_r47 = appendagepart2.addOrReplaceChild("tet_r47", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -2.3999F, -0.449F, 1.7414F, -0.1736F, -1.7939F));

		PartDefinition tet_r48 = appendagepart2.addOrReplaceChild("tet_r48", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -1.0999F, -0.449F, 1.6338F, -0.2686F, -1.3549F));

		PartDefinition cube_r54 = appendagepart2.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(254, 92).addBox(-3.82F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.41F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r55 = appendagepart2.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(262, 92).addBox(-0.72F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.082F, 0.0F, 0.1745F, 0.0F));

		PartDefinition last2 = appendagepart2.addOrReplaceChild("last2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.0F, -0.4F, 0.3058F, 0.0395F, 0.0184F));

		PartDefinition tet_r49 = last2.addOrReplaceChild("tet_r49", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5825F, -0.1999F, -0.049F, 1.2313F, 0.3956F, 1.5702F));

		PartDefinition tet_r50 = last2.addOrReplaceChild("tet_r50", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0825F, -2.1999F, -0.049F, 1.7326F, 0.3968F, 2.3777F));

		PartDefinition tet_r51 = last2.addOrReplaceChild("tet_r51", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0175F, -2.2999F, -0.049F, 2.1455F, 0.4397F, 3.0148F));

		PartDefinition tet_r52 = last2.addOrReplaceChild("tet_r52", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0175F, -1.0999F, -0.049F, 2.019F, -0.0294F, -1.8563F));

		PartDefinition cube_r56 = last2.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(270, 92).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2481F, -1.3706F, -0.0166F, 0.0F, -0.0873F, 0.0F));

		PartDefinition appendage3 = bone3.addOrReplaceChild("appendage3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.9947F, -9.4026F, -3.8595F, 1.7474F, -0.8291F, 3.1388F));

		PartDefinition tet_r53 = appendage3.addOrReplaceChild("tet_r53", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -2.1999F, -0.949F, 1.9344F, -0.0808F, 1.8228F));

		PartDefinition tet_r54 = appendage3.addOrReplaceChild("tet_r54", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -3.4999F, -0.949F, 1.4509F, 0.0804F, 1.9109F));

		PartDefinition tet_r55 = appendage3.addOrReplaceChild("tet_r55", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -0.6999F, -0.949F, 1.6435F, -0.0076F, 1.298F));

		PartDefinition tet_r56 = appendage3.addOrReplaceChild("tet_r56", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -3.4999F, -0.949F, 1.6326F, -0.1815F, -1.3493F));

		PartDefinition tet_r57 = appendage3.addOrReplaceChild("tet_r57", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -2.1999F, -0.949F, 1.808F, 0.0797F, -1.3672F));

		PartDefinition tet_r58 = appendage3.addOrReplaceChild("tet_r58", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -0.6999F, -0.949F, 1.5026F, 0.0797F, -1.3672F));

		PartDefinition cube_r57 = appendage3.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(324, 90).addBox(-5.0F, -4.0F, -1.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.5F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r58 = appendage3.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(303, 90).addBox(-1.0F, -4.0F, -1.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.1F, 0.0F, 0.1745F, 0.0F));

		PartDefinition appendagepart3 = appendage3.addOrReplaceChild("appendagepart3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -4.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition tet_r59 = appendagepart3.addOrReplaceChild("tet_r59", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -2.3999F, -0.449F, 1.4801F, 0.044F, 1.3796F));

		PartDefinition tet_r60 = appendagepart3.addOrReplaceChild("tet_r60", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -1.0999F, -0.449F, 1.4889F, 0.0388F, 1.8183F));

		PartDefinition tet_r61 = appendagepart3.addOrReplaceChild("tet_r61", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -2.3999F, -0.449F, 1.7414F, -0.1736F, -1.7939F));

		PartDefinition tet_r62 = appendagepart3.addOrReplaceChild("tet_r62", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -1.0999F, -0.449F, 1.6338F, -0.2686F, -1.3549F));

		PartDefinition cube_r59 = appendagepart3.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(254, 92).addBox(-3.82F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.41F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r60 = appendagepart3.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(262, 92).addBox(-0.72F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.082F, 0.0F, 0.1745F, 0.0F));

		PartDefinition last3 = appendagepart3.addOrReplaceChild("last3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.0F, -0.4F, 0.3058F, 0.0395F, 0.0184F));

		PartDefinition tet_r63 = last3.addOrReplaceChild("tet_r63", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5825F, -0.1999F, -0.049F, 1.2313F, 0.3956F, 1.5702F));

		PartDefinition tet_r64 = last3.addOrReplaceChild("tet_r64", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0825F, -2.1999F, -0.049F, 1.7326F, 0.3968F, 2.3777F));

		PartDefinition tet_r65 = last3.addOrReplaceChild("tet_r65", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0175F, -2.2999F, -0.049F, 2.1455F, 0.4397F, 3.0148F));

		PartDefinition tet_r66 = last3.addOrReplaceChild("tet_r66", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0175F, -1.0999F, -0.049F, 2.019F, -0.0294F, -1.8563F));

		PartDefinition cube_r61 = last3.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(270, 92).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2481F, -1.3706F, -0.0166F, 0.0F, -0.0873F, 0.0F));

		PartDefinition appendage4 = bone3.addOrReplaceChild("appendage4", CubeListBuilder.create(), PartPose.offsetAndRotation(3.7053F, -9.1026F, -3.9595F, 1.7073F, 0.7409F, 3.0825F));

		PartDefinition tet_r67 = appendage4.addOrReplaceChild("tet_r67", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -2.1999F, -0.949F, 1.9344F, -0.0808F, 1.8228F));

		PartDefinition tet_r68 = appendage4.addOrReplaceChild("tet_r68", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -3.4999F, -0.949F, 1.4509F, 0.0804F, 1.9109F));

		PartDefinition tet_r69 = appendage4.addOrReplaceChild("tet_r69", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1825F, -0.6999F, -0.949F, 1.6435F, -0.0076F, 1.298F));

		PartDefinition tet_r70 = appendage4.addOrReplaceChild("tet_r70", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -3.4999F, -0.949F, 1.6326F, -0.1815F, -1.3493F));

		PartDefinition tet_r71 = appendage4.addOrReplaceChild("tet_r71", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -2.1999F, -0.949F, 1.808F, 0.0797F, -1.3672F));

		PartDefinition tet_r72 = appendage4.addOrReplaceChild("tet_r72", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8175F, -0.6999F, -0.949F, 1.5026F, 0.0797F, -1.3672F));

		PartDefinition cube_r62 = appendage4.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(324, 90).addBox(-5.0F, -4.0F, -1.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.5F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r63 = appendage4.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(303, 90).addBox(-1.0F, -4.0F, -1.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0F, 0.1F, 0.0F, 0.1745F, 0.0F));

		PartDefinition appendagepart4 = appendage4.addOrReplaceChild("appendagepart4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, -4.0F, 0.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition tet_r73 = appendagepart4.addOrReplaceChild("tet_r73", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -2.3999F, -0.449F, 1.4801F, 0.044F, 1.3796F));

		PartDefinition tet_r74 = appendagepart4.addOrReplaceChild("tet_r74", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6825F, -1.0999F, -0.449F, 1.4889F, 0.0388F, 1.8183F));

		PartDefinition tet_r75 = appendagepart4.addOrReplaceChild("tet_r75", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -2.3999F, -0.449F, 1.7414F, -0.1736F, -1.7939F));

		PartDefinition tet_r76 = appendagepart4.addOrReplaceChild("tet_r76", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3175F, -1.0999F, -0.449F, 1.6338F, -0.2686F, -1.3549F));

		PartDefinition cube_r64 = appendagepart4.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(254, 92).addBox(-3.82F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.41F, 0.0F, -0.2618F, 0.0F));

		PartDefinition cube_r65 = appendagepart4.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(262, 92).addBox(-0.72F, -3.0F, -0.82F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.41F, 0.0F, 0.082F, 0.0F, 0.1745F, 0.0F));

		PartDefinition last4 = appendagepart4.addOrReplaceChild("last4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.0F, -0.4F, 0.3058F, 0.0395F, 0.0184F));

		PartDefinition tet_r77 = last4.addOrReplaceChild("tet_r77", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5825F, -0.1999F, -0.049F, 1.2313F, 0.3956F, 1.5702F));

		PartDefinition tet_r78 = last4.addOrReplaceChild("tet_r78", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0825F, -2.1999F, -0.049F, 1.7326F, 0.3968F, 2.3777F));

		PartDefinition tet_r79 = last4.addOrReplaceChild("tet_r79", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0175F, -2.2999F, -0.049F, 2.1455F, 0.4397F, 3.0148F));

		PartDefinition tet_r80 = last4.addOrReplaceChild("tet_r80", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0175F, -1.0999F, -0.049F, 2.019F, -0.0294F, -1.8563F));

		PartDefinition cube_r66 = last4.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(270, 92).addBox(-1.5F, -1.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2481F, -1.3706F, -0.0166F, 0.0F, -0.0873F, 0.0F));

		PartDefinition fin = bone3.addOrReplaceChild("fin", CubeListBuilder.create().texOffs(330, 20).addBox(0.0F, -7.6F, -4.0F, 0.0F, 8.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -7.0F, 7.0F, -1.5708F, 0.0436F, 0.0F));

		PartDefinition eye2 = bone3.addOrReplaceChild("eye2", CubeListBuilder.create(), PartPose.offsetAndRotation(5.5048F, -4.2367F, 4.1954F, -1.4978F, -0.7284F, 3.0151F));

		PartDefinition cube_r67 = eye2.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(206, 110).addBox(-1.6417F, -11.5459F, -2.3404F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2238F, 9.1869F, 0.3497F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r68 = eye2.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(339, 96).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9537F, 8.6619F, 1.1747F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil2 = eye2.addOrReplaceChild("pupil2", CubeListBuilder.create(), PartPose.offset(0.0999F, -2.3723F, -0.2673F));

		PartDefinition cube_r69 = pupil2.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(206, 117).addBox(-0.1667F, -12.7456F, -1.2905F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition teeth = bone2.addOrReplaceChild("teeth", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6772F, -8.0025F, -5.2085F, -0.4363F, 0.0F, 0.0F));

		PartDefinition tet_r81 = teeth.addOrReplaceChild("tet_r81", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 0.2F, 0.0F, 1.7618F, 0.3841F, -1.1619F));

		PartDefinition tet_r82 = teeth.addOrReplaceChild("tet_r82", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -1.4F, 0.0F, 1.5699F, 0.2783F, -1.9133F));

		PartDefinition tet_r83 = teeth.addOrReplaceChild("tet_r83", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, -3.3F, -1.0F, 1.5955F, -0.0111F, -3.0912F));

		PartDefinition tet_r84 = teeth.addOrReplaceChild("tet_r84", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -3.3F, -2.0F, 1.6721F, -0.3837F, 2.567F));

		PartDefinition tet_r85 = teeth.addOrReplaceChild("tet_r85", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.8F, 0.0F, 1.8769F, -0.2556F, 1.9362F));

		PartDefinition tet_r86 = teeth.addOrReplaceChild("tet_r86", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.0445F, -0.4025F, 1.6895F));

		PartDefinition brain4 = bone2.addOrReplaceChild("brain4", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8431F, -11.6632F, 5.9616F, -1.175F, 0.4442F, -0.0008F));

		PartDefinition cube_r70 = brain4.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(361, 72).addBox(1.76F, 0.64F, -2.2F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1703F, 1.0139F, 0.846F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r71 = brain4.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(355, 71).addBox(-2.24F, -2.36F, -2.2F, 4.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5703F, 0.6139F, -0.154F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r72 = brain4.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(354, 70).addBox(-4.0F, -1.48F, -0.88F, 4.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4097F, -1.4301F, -1.566F, -0.1739F, -0.0151F, -0.3477F));

		PartDefinition tenta3 = ball.addOrReplaceChild("tenta3", CubeListBuilder.create().texOffs(67, 51).addBox(-0.848F, -1.172F, -11.1697F, 2.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-30.35F, -13.1F, -1.5F, -1.9017F, 0.4586F, -1.7241F));

		PartDefinition tentac = tenta3.addOrReplaceChild("tentac", CubeListBuilder.create().texOffs(72, 54).addBox(-1.0396F, 0.3703F, -7.7575F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0484F, 1.1764F, -11.2697F, 0.0716F, -0.9151F, 3.0848F));

		PartDefinition tentacl = tentac.addOrReplaceChild("tentacl", CubeListBuilder.create().texOffs(71, 55).addBox(-1.0002F, -1.115F, -7.8998F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0612F, 1.2075F, -7.8306F, 0.0472F, 0.3923F, -3.1235F));

		PartDefinition tentacle = tentacl.addOrReplaceChild("tentacle", CubeListBuilder.create().texOffs(71, 45).addBox(-1.1836F, -1.1424F, -7.8902F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2782F, -0.2902F, -6.9553F, 0.0811F, -1.0021F, 3.0732F));

		PartDefinition tenta4 = ball.addOrReplaceChild("tenta4", CubeListBuilder.create().texOffs(67, 51).addBox(-0.8481F, -1.172F, -11.1697F, 2.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(28.25F, -17.5F, -5.7F, -1.175F, 0.8411F, 2.3401F));

		PartDefinition tentac3 = tenta4.addOrReplaceChild("tentac3", CubeListBuilder.create().texOffs(72, 54).addBox(-1.0396F, 0.3703F, -7.7575F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0484F, 1.1764F, -11.2697F, 0.0504F, 0.523F, -3.1164F));

		PartDefinition tentacl7 = tentac3.addOrReplaceChild("tentacl7", CubeListBuilder.create().texOffs(71, 55).addBox(-1.0002F, -1.115F, -7.8998F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0612F, 1.2075F, -7.8306F, 0.0472F, 0.3923F, -3.1235F));

		PartDefinition tentacle2 = tentacl7.addOrReplaceChild("tentacle2", CubeListBuilder.create().texOffs(71, 45).addBox(-1.1836F, -1.1424F, -7.8902F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2782F, -0.2902F, -6.9553F, 0.0811F, -1.0021F, 3.0732F));

		PartDefinition chest = ball.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(0, 11).addBox(-2.95F, -6.0F, -2.4F, 6.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.95F, -32.6F, -31.6F, 1.8451F, -0.1468F, -0.7298F));

		PartDefinition cube_r73 = chest.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(14, 37).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.3F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition arm = chest.addOrReplaceChild("arm", CubeListBuilder.create().texOffs(26, 0).addBox(-0.05F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.05F, -4.0F, 0.0F, -1.5489F, 0.551F, -0.7911F));

		PartDefinition wahatevr = arm.addOrReplaceChild("wahatevr", CubeListBuilder.create().texOffs(22, 30).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.95F, 0.0F, 0.0F, -2.4784F, -0.7856F, 1.9487F));

		PartDefinition hand = wahatevr.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(20, 43).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 0.0417F, 0.5272F, -1.5256F));

		PartDefinition finger = hand.addOrReplaceChild("finger", CubeListBuilder.create().texOffs(22, 44).addBox(-0.5F, -2.65F, -0.05F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 51).addBox(-0.5F, -4.65F, 0.95F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 7.65F, 1.05F, -2.7489F, 0.0F, 0.0F));

		PartDefinition finger2 = hand.addOrReplaceChild("finger2", CubeListBuilder.create().texOffs(22, 44).addBox(-0.5F, -2.65F, -0.05F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(53, 48).addBox(-0.5F, -4.65F, 0.95F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 7.65F, 1.05F, -2.7489F, 0.0F, 0.0F));

		PartDefinition arm2 = chest.addOrReplaceChild("arm2", CubeListBuilder.create().texOffs(26, 0).addBox(-0.05F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.95F, -4.0F, 0.0F, -1.5447F, -0.6384F, 2.8132F));

		PartDefinition wahatevr2 = arm2.addOrReplaceChild("wahatevr2", CubeListBuilder.create().texOffs(22, 30).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.95F, 0.0F, 0.0F, 2.5143F, 0.6062F, -2.3798F));

		PartDefinition hand2 = wahatevr2.addOrReplaceChild("hand2", CubeListBuilder.create().texOffs(20, 43).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.0F, 0.0F, 1.1384F, -0.0361F, 0.0242F));

		PartDefinition finger3 = hand2.addOrReplaceChild("finger3", CubeListBuilder.create().texOffs(22, 44).addBox(-0.5F, -2.65F, -0.05F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(23, 45).addBox(-0.5F, -4.65F, 0.95F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 7.65F, 1.05F));

		PartDefinition finger4 = hand2.addOrReplaceChild("finger4", CubeListBuilder.create().texOffs(22, 44).addBox(-0.5F, -2.65F, -0.05F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(23, 45).addBox(-0.5F, -4.65F, 0.95F, 1.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 7.65F, 1.05F));

		PartDefinition movehad = chest.addOrReplaceChild("movehad", CubeListBuilder.create(), PartPose.offset(0.0F, -5.7F, -2.0F));

		PartDefinition head = movehad.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.3526F, 0.0F, 0.0F));

		PartDefinition upper = head.addOrReplaceChild("upper", CubeListBuilder.create().texOffs(0, 37).addBox(-2.2989F, -1.4205F, -0.4919F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 31).addBox(-2.7989F, -1.4205F, -3.4919F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-2.7989F, -6.4205F, -5.4919F, 7.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 22).addBox(-2.2989F, -5.9205F, -5.0919F, 6.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(31, 37).addBox(-1.7989F, -5.4205F, -4.5919F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7011F, -0.5795F, 1.4919F, -0.1745F, 0.0F, 0.0F));

		PartDefinition tet_r87 = upper.addOrReplaceChild("tet_r87", CubeListBuilder.create().texOffs(20, 31).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3989F, -1.8205F, -4.9919F, -1.6378F, -1.1354F, 1.5038F));

		PartDefinition tet_r88 = upper.addOrReplaceChild("tet_r88", CubeListBuilder.create().texOffs(20, 31).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3011F, -1.8205F, -4.9919F, -1.5943F, -0.9348F, 1.7886F));

		PartDefinition tet_r89 = upper.addOrReplaceChild("tet_r89", CubeListBuilder.create().texOffs(20, 31).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2011F, -1.8205F, -4.8919F, -2.4444F, -0.997F, 2.3548F));

		PartDefinition tet_r90 = upper.addOrReplaceChild("tet_r90", CubeListBuilder.create().texOffs(20, 31).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9011F, -1.7205F, -3.8919F, -0.3396F, 0.0878F, -0.4554F));

		PartDefinition tet_r91 = upper.addOrReplaceChild("tet_r91", CubeListBuilder.create().texOffs(20, 31).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6011F, -2.3205F, -2.3919F, -0.248F, 0.0152F, -0.4077F));

		PartDefinition tet_r92 = upper.addOrReplaceChild("tet_r92", CubeListBuilder.create().texOffs(20, 31).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9011F, -1.7205F, -0.9919F, 0.0125F, 0.0998F, -0.4292F));

		PartDefinition tet_r93 = upper.addOrReplaceChild("tet_r93", CubeListBuilder.create().texOffs(20, 31).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7989F, -1.4205F, -0.9919F, 0.1745F, 0.0F, 0.1745F));

		PartDefinition tet_r94 = upper.addOrReplaceChild("tet_r94", CubeListBuilder.create().texOffs(20, 31).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1989F, -1.6205F, -4.1919F, -0.1339F, -0.0226F, 0.2608F));

		PartDefinition tet_r95 = upper.addOrReplaceChild("tet_r95", CubeListBuilder.create().texOffs(20, 31).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7989F, -1.4205F, -5.2919F, -0.5251F, -1.1243F, 0.4815F));

		PartDefinition eye3 = upper.addOrReplaceChild("eye3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.8277F, -3.8663F, -6.2977F, 1.6076F, 0.0906F, 0.1779F));

		PartDefinition cube_r74 = eye3.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(0, 31).addBox(-1.7413F, -10.8698F, -8.223F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.026F, 10.2198F, 6.6193F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil3 = eye3.addOrReplaceChild("pupil3", CubeListBuilder.create(), PartPose.offset(0.0962F, -0.85F, 0.0434F));

		PartDefinition cube_r75 = pupil3.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(32, 9).addBox(-0.2413F, -11.8698F, -7.223F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4222F, 11.8698F, 6.5759F, 0.0F, -0.1745F, 0.0F));

		PartDefinition bone7 = upper.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(5, 13).addBox(-0.34F, -0.34F, -6.6F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0011F, -2.2205F, -0.8919F, 0.1976F, -0.099F, -1.7143F));

		PartDefinition bone8 = bone7.addOrReplaceChild("bone8", CubeListBuilder.create().texOffs(5, 13).addBox(-0.5698F, -0.34F, -5.0872F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.3F, -6.6F, -0.4363F, -0.0436F, 3.1397F));

		PartDefinition bone9 = bone8.addOrReplaceChild("bone9", CubeListBuilder.create().texOffs(5, 13).addBox(-0.6464F, -1.0F, -5.0229F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2998F, -0.33F, -5.0872F, -0.6543F, 0.0872F, -3.1378F));

		PartDefinition bone4 = upper.addOrReplaceChild("bone4", CubeListBuilder.create().texOffs(5, 13).addBox(-0.34F, -0.34F, -6.6F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5011F, -2.2205F, -0.0919F, -0.1764F, -0.2424F, -2.3177F));

		PartDefinition bone5 = bone4.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(5, 13).addBox(-0.5698F, -0.34F, -5.0872F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.0F, -6.6F, 0.0883F, -0.0304F, 0.1562F));

		PartDefinition bone6 = bone5.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(5, 13).addBox(-0.6464F, -1.0F, -5.0229F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2998F, -0.33F, -5.0872F, -0.6543F, 0.0872F, -3.1378F));

		PartDefinition bone10 = upper.addOrReplaceChild("bone10", CubeListBuilder.create().texOffs(5, 13).addBox(-0.34F, -0.34F, -6.6F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9011F, -5.2205F, -3.2919F, -0.4405F, -0.0055F, -0.1783F));

		PartDefinition bone11 = bone10.addOrReplaceChild("bone11", CubeListBuilder.create().texOffs(19, 44).addBox(-0.5698F, -0.34F, -5.0872F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 0.0F, -6.6F, 0.6991F, -0.0304F, 0.1562F));

		PartDefinition bone12 = bone11.addOrReplaceChild("bone12", CubeListBuilder.create().texOffs(17, 32).addBox(-0.6464F, -0.5F, -5.0229F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(23, 34).addBox(-0.6464F, -1.0F, -2.0229F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2998F, -0.33F, -5.0872F, 0.7018F, 0.1217F, -3.1316F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(22, 17).addBox(-2.5F, -0.5F, -5.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(20, 34).addBox(-1.0F, -1.5F, -4.4F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(20, 34).addBox(0.5F, -1.5F, -4.4F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 1.0F, 0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1F, -1.0F, -4.6F, 0.0F, -0.6545F, 0.0F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1F, -1.0F, -3.6F, -0.0252F, 1.2649F, -0.111F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1F, -1.0F, -2.3F, -3.0543F, 1.4835F, 3.1416F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, -1.0F, -3.2F, -3.0543F, 1.4835F, 3.1416F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, -4.5F, 0.0F, 0.5672F, 0.0F));

		PartDefinition fin2 = ball.addOrReplaceChild("fin2", CubeListBuilder.create().texOffs(330, 20).addBox(0.0F, -7.6F, -4.0F, 0.0F, 8.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.9F, -9.0F, -32.9F, 1.5367F, 0.1264F, 2.8776F));

		PartDefinition REALHEAD = ball.addOrReplaceChild("REALHEAD", CubeListBuilder.create(), PartPose.offset(26.9F, -24.4F, -1.7F));

		PartDefinition bone20 = REALHEAD.addOrReplaceChild("bone20", CubeListBuilder.create().texOffs(383, 71).addBox(-7.9963F, -10.9131F, -7.5076F, 16.0F, 11.0F, 15.0F, new CubeDeformation(0.0F))
		.texOffs(445, 111).addBox(-0.9963F, -8.9131F, 7.4924F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(383, 100).addBox(-8.3963F, -10.0131F, -7.0076F, 17.0F, 10.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1F, 0.0F, 9.0F, -0.3143F, -0.0239F, 1.6706F));

		PartDefinition cube_r81 = bone20.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(445, 111).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0963F, -8.8131F, 7.9924F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r82 = bone20.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(445, 111).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0963F, -0.0131F, 7.7924F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r83 = bone20.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(417, 103).addBox(-2.5F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4963F, -6.2131F, 7.7924F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r84 = bone20.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(400, 90).addBox(-2.5F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8037F, -6.2131F, 7.7924F, 0.0F, -0.48F, -3.1416F));

		PartDefinition cube_r85 = bone20.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(400, 90).addBox(-4.0439F, -1.1F, -0.4292F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1706F, -2.3131F, 7.999F, 0.0003F, -0.4687F, 3.14F));

		PartDefinition cube_r86 = bone20.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(417, 103).addBox(-3.984F, -0.9F, -0.2131F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1706F, -2.3131F, 7.999F, -0.0003F, -0.6222F, -0.0013F));

		PartDefinition cube_r87 = bone20.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(445, 111).addBox(-1.167F, -1.6F, -0.5066F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1706F, -2.3131F, 7.999F, -0.0002F, -0.0113F, -0.0015F));

		PartDefinition tumor7 = bone20.addOrReplaceChild("tumor7", CubeListBuilder.create().texOffs(487, 132).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3963F, -2.5131F, 5.4924F, 0.0F, -0.2618F, 0.0F));

		PartDefinition tumor8 = bone20.addOrReplaceChild("tumor8", CubeListBuilder.create().texOffs(401, 89).addBox(0.0F, -1.5F, 4.0F, 5.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0037F, -4.6131F, -1.1076F));

		PartDefinition movablehead = bone20.addOrReplaceChild("movablehead", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -11.0F, -0.6F, 0.48F, 0.0F, 0.0F));

		PartDefinition head3 = movablehead.addOrReplaceChild("head3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition tet_r96 = head3.addOrReplaceChild("tet_r96", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5228F, -6.4025F, -4.3085F, 1.4851F, 0.2997F, 1.7962F));

		PartDefinition tet_r97 = head3.addOrReplaceChild("tet_r97", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -5.2025F, -3.9085F, 1.4739F, 0.0539F, -1.5444F));

		PartDefinition tet_r98 = head3.addOrReplaceChild("tet_r98", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -7.2025F, -3.9085F, 1.2528F, -0.25F, -1.5144F));

		PartDefinition tet_r99 = head3.addOrReplaceChild("tet_r99", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -8.9025F, -3.4085F, 1.2964F, -0.25F, -1.5144F));

		PartDefinition tet_r100 = head3.addOrReplaceChild("tet_r100", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -10.3025F, -2.9085F, 1.471F, -0.25F, -1.5144F));

		PartDefinition tet_r101 = head3.addOrReplaceChild("tet_r101", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -12.3025F, -2.9085F, 1.3905F, -0.3803F, -1.1718F));

		PartDefinition tet_r102 = head3.addOrReplaceChild("tet_r102", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7772F, -15.1025F, -2.4085F, 0.9033F, -0.095F, -0.2221F));

		PartDefinition tet_r103 = head3.addOrReplaceChild("tet_r103", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9228F, -15.4025F, -2.3085F, 1.0876F, -0.0346F, 0.0901F));

		PartDefinition tet_r104 = head3.addOrReplaceChild("tet_r104", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0228F, -13.0025F, -2.9085F, 1.3627F, 0.4183F, 1.1624F));

		PartDefinition tet_r105 = head3.addOrReplaceChild("tet_r105", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -11.7025F, -2.9085F, 1.5955F, 0.2739F, 1.5703F));

		PartDefinition tet_r106 = head3.addOrReplaceChild("tet_r106", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -9.7025F, -3.5085F, 1.4209F, 0.2739F, 1.5703F));

		PartDefinition tet_r107 = head3.addOrReplaceChild("tet_r107", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -7.9025F, -3.8085F, 1.616F, 0.2997F, 1.7962F));

		PartDefinition cube_r88 = head3.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(394, 103).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 2.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(422, 141).addBox(-8.0F, -13.0F, -7.0F, 16.0F, 13.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.6F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r89 = head3.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(436, 151).addBox(-7.5F, -1.0F, -1.0F, 15.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -3.7292F, 8.1627F, -0.7853F, -0.0123F, -0.0123F));

		PartDefinition cube_r90 = head3.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(432, 159).addBox(-7.5F, -3.5F, -1.5F, 15.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -7.3351F, 9.7032F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r91 = head3.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(384, 100).addBox(-4.0F, -2.0F, -7.0F, 8.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9F, -12.2F, 3.7F, -0.3414F, -0.0741F, -0.2054F));

		PartDefinition cube_r92 = head3.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(384, 100).addBox(-1.0F, -2.0F, -7.0F, 9.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.9F, 4.0F, -0.3414F, 0.0741F, 0.2054F));

		PartDefinition eye12 = head3.addOrReplaceChild("eye12", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.5952F, -16.0367F, 5.1954F, -0.7984F, 1.2473F, -1.0155F));

		PartDefinition cube_r93 = eye12.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(445, 97).addBox(-1.6417F, -11.5459F, -2.3404F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3238F, 9.3869F, 0.4497F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r94 = eye12.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(445, 90).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9537F, 8.6619F, 1.1747F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil12 = eye12.addOrReplaceChild("pupil12", CubeListBuilder.create(), PartPose.offset(0.3999F, -2.1723F, -0.0672F));

		PartDefinition cube_r95 = pupil12.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(32, 9).addBox(-0.1667F, -12.7456F, -1.2905F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye13 = head3.addOrReplaceChild("eye13", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0573F, -16.4554F, 7.6097F, -2.0003F, 1.172F, -2.0242F));

		PartDefinition cube_r96 = eye13.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(445, 97).addBox(-1.6417F, -11.5459F, -2.3404F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0072F, 9.7569F, 0.7399F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r97 = eye13.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(445, 90).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6228F, 9.032F, 1.4648F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil13 = eye13.addOrReplaceChild("pupil13", CubeListBuilder.create(), PartPose.offset(0.069F, -1.8023F, 0.2229F));

		PartDefinition cube_r98 = pupil13.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(32, 9).addBox(-0.1667F, -12.7456F, -1.2905F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye14 = head3.addOrReplaceChild("eye14", CubeListBuilder.create(), PartPose.offsetAndRotation(5.1573F, -16.4554F, 5.3097F, -2.0901F, 1.0551F, -2.1071F));

		PartDefinition cube_r99 = eye14.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(445, 97).addBox(-1.6417F, -11.5459F, -2.3404F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0072F, 9.7569F, 0.7399F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r100 = eye14.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(445, 90).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6228F, 9.032F, 1.4648F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil14 = eye14.addOrReplaceChild("pupil14", CubeListBuilder.create(), PartPose.offset(0.069F, -1.8023F, 0.2229F));

		PartDefinition cube_r101 = pupil14.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(32, 9).addBox(-0.1667F, -12.7456F, -1.2905F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition tentacl4 = head3.addOrReplaceChild("tentacl4", CubeListBuilder.create().texOffs(458, 120).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6F, -8.9F, 9.0F, -1.3269F, 0.1274F, -0.2783F));

		PartDefinition tentacle3 = tentacl4.addOrReplaceChild("tentacle3", CubeListBuilder.create().texOffs(485, 130).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 6.2F, -0.48F, 0.0F, 0.0F));

		PartDefinition tentacler2 = tentacle3.addOrReplaceChild("tentacler2", CubeListBuilder.create().texOffs(480, 110).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, 5.9F, -0.3491F, 0.0F, 0.0F));

		PartDefinition tentacl5 = head3.addOrReplaceChild("tentacl5", CubeListBuilder.create().texOffs(458, 120).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4F, -4.0F, 9.0F, -1.3761F, -0.318F, 0.3971F));

		PartDefinition tentacle4 = tentacl5.addOrReplaceChild("tentacle4", CubeListBuilder.create().texOffs(485, 130).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 6.2F, -0.48F, 0.0F, 0.0F));

		PartDefinition tentacler3 = tentacle4.addOrReplaceChild("tentacler3", CubeListBuilder.create().texOffs(480, 110).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, 5.9F, -0.3491F, 0.0F, 0.0F));

		PartDefinition bone21 = REALHEAD.addOrReplaceChild("bone21", CubeListBuilder.create().texOffs(383, 71).addBox(-7.9963F, -10.9131F, -7.5076F, 16.0F, 11.0F, 15.0F, new CubeDeformation(0.0F))
		.texOffs(445, 111).addBox(-0.9963F, -8.9131F, 7.4924F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(383, 100).addBox(-8.3963F, -10.0131F, -7.0076F, 17.0F, 10.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1F, 0.0F, -9.0F, 2.8892F, -0.0591F, -1.498F));

		PartDefinition cube_r102 = bone21.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(445, 111).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0963F, -8.8131F, 7.9924F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r103 = bone21.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(445, 111).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0963F, -0.0131F, 7.7924F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r104 = bone21.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(417, 103).addBox(-2.5F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4963F, -6.2131F, 7.7924F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r105 = bone21.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(400, 90).addBox(-2.5F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8037F, -6.2131F, 7.7924F, 0.0F, -0.48F, -3.1416F));

		PartDefinition cube_r106 = bone21.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(400, 90).addBox(-4.0439F, -1.1F, -0.4292F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1706F, -2.3131F, 7.999F, 0.0003F, -0.4687F, 3.14F));

		PartDefinition cube_r107 = bone21.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(417, 103).addBox(-3.984F, -0.9F, -0.2131F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1706F, -2.3131F, 7.999F, -0.0003F, -0.6222F, -0.0013F));

		PartDefinition cube_r108 = bone21.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(445, 111).addBox(-1.167F, -1.6F, -0.5066F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1706F, -2.3131F, 7.999F, -0.0002F, -0.0113F, -0.0015F));

		PartDefinition tumor2 = bone21.addOrReplaceChild("tumor2", CubeListBuilder.create().texOffs(487, 132).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3963F, -2.5131F, 5.4924F, 0.0F, -0.2618F, 0.0F));

		PartDefinition tumor3 = bone21.addOrReplaceChild("tumor3", CubeListBuilder.create().texOffs(401, 89).addBox(0.0F, -1.5F, 4.0F, 5.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0037F, -4.6131F, -1.1076F));

		PartDefinition movablehead2 = bone21.addOrReplaceChild("movablehead2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -11.0F, -0.6F, 0.48F, 0.0F, 0.0F));

		PartDefinition head4 = movablehead2.addOrReplaceChild("head4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition tet_r108 = head4.addOrReplaceChild("tet_r108", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5228F, -6.4025F, -4.3085F, 1.4851F, 0.2997F, 1.7962F));

		PartDefinition tet_r109 = head4.addOrReplaceChild("tet_r109", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -5.2025F, -3.9085F, 1.4739F, 0.0539F, -1.5444F));

		PartDefinition tet_r110 = head4.addOrReplaceChild("tet_r110", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -7.2025F, -3.9085F, 1.2528F, -0.25F, -1.5144F));

		PartDefinition tet_r111 = head4.addOrReplaceChild("tet_r111", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -10.3025F, -2.9085F, 1.471F, -0.25F, -1.5144F));

		PartDefinition tet_r112 = head4.addOrReplaceChild("tet_r112", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -12.3025F, -2.9085F, 1.3905F, -0.3803F, -1.1718F));

		PartDefinition tet_r113 = head4.addOrReplaceChild("tet_r113", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7772F, -14.3025F, -2.8085F, 0.9934F, -0.0488F, -0.5304F));

		PartDefinition tet_r114 = head4.addOrReplaceChild("tet_r114", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7772F, -15.1025F, -2.4085F, 0.9033F, -0.095F, -0.2221F));

		PartDefinition tet_r115 = head4.addOrReplaceChild("tet_r115", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0772F, -15.4025F, -1.0085F, 1.1865F, -0.1149F, -0.0653F));

		PartDefinition tet_r116 = head4.addOrReplaceChild("tet_r116", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9228F, -15.4025F, -2.3085F, 1.0876F, -0.0346F, 0.0901F));

		PartDefinition tet_r117 = head4.addOrReplaceChild("tet_r117", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0228F, -13.0025F, -2.9085F, 1.3627F, 0.4183F, 1.1624F));

		PartDefinition tet_r118 = head4.addOrReplaceChild("tet_r118", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -11.7025F, -2.9085F, 1.5955F, 0.2739F, 1.5703F));

		PartDefinition tet_r119 = head4.addOrReplaceChild("tet_r119", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -9.7025F, -3.5085F, 1.4209F, 0.2739F, 1.5703F));

		PartDefinition tet_r120 = head4.addOrReplaceChild("tet_r120", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -7.9025F, -3.8085F, 1.616F, 0.2997F, 1.7962F));

		PartDefinition cube_r109 = head4.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(394, 103).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 2.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(422, 141).addBox(-8.0F, -13.0F, -7.0F, 16.0F, 13.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.6F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r110 = head4.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(436, 151).addBox(-7.5F, -1.0F, -1.0F, 15.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -3.7292F, 8.1627F, -0.7853F, -0.0123F, -0.0123F));

		PartDefinition cube_r111 = head4.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(432, 159).addBox(-7.5F, -3.5F, -1.5F, 15.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -7.3351F, 9.7032F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r112 = head4.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(384, 100).addBox(-4.0F, -2.0F, -7.0F, 8.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9F, -12.2F, 3.7F, -0.3414F, -0.0741F, -0.2054F));

		PartDefinition cube_r113 = head4.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(384, 100).addBox(-1.0F, -2.0F, -7.0F, 9.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.9F, 4.0F, -0.3414F, 0.0741F, 0.2054F));

		PartDefinition eye15 = head4.addOrReplaceChild("eye15", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.5952F, -16.0367F, 5.1954F, -0.7984F, 1.2473F, -1.0155F));

		PartDefinition cube_r114 = eye15.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(445, 97).addBox(-1.6417F, -11.5459F, -2.3404F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3238F, 9.3869F, 0.4497F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r115 = eye15.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(445, 90).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9537F, 8.6619F, 1.1747F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil15 = eye15.addOrReplaceChild("pupil15", CubeListBuilder.create(), PartPose.offset(0.3999F, -2.1723F, -0.0673F));

		PartDefinition cube_r116 = pupil15.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(32, 9).addBox(-0.1667F, -12.7456F, -1.2905F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition eye17 = head4.addOrReplaceChild("eye17", CubeListBuilder.create(), PartPose.offsetAndRotation(5.1573F, -16.4554F, 5.3097F, -2.0901F, 1.0551F, -2.1071F));

		PartDefinition cube_r117 = eye17.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(445, 97).addBox(-1.6417F, -11.5459F, -2.3404F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0072F, 9.7569F, 0.7398F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r118 = eye17.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(445, 90).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6228F, 9.032F, 1.4648F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil17 = eye17.addOrReplaceChild("pupil17", CubeListBuilder.create(), PartPose.offset(0.069F, -1.8023F, 0.2229F));

		PartDefinition cube_r119 = pupil17.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(32, 9).addBox(-0.1667F, -12.7456F, -1.2905F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition tentacl3 = head4.addOrReplaceChild("tentacl3", CubeListBuilder.create().texOffs(458, 120).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6F, -8.9F, 9.0F, -1.3269F, 0.1274F, -0.2783F));

		PartDefinition tentacl6 = head4.addOrReplaceChild("tentacl6", CubeListBuilder.create().texOffs(458, 120).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4F, -8.9F, 9.0F, -1.3359F, -0.2901F, 0.2631F));

		PartDefinition tentacle5 = tentacl6.addOrReplaceChild("tentacle5", CubeListBuilder.create().texOffs(485, 130).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 6.2F, -0.48F, 0.0F, 0.0F));

		PartDefinition tentacler5 = tentacle5.addOrReplaceChild("tentacler5", CubeListBuilder.create().texOffs(480, 110).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, 5.9F, -0.3491F, 0.0F, 0.0F));

		PartDefinition mouth = ball.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(346, 107).addBox(-2.3F, -8.0F, -2.125F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(29.1031F, -4.2F, 0.9467F, -1.6028F, 0.7606F, 0.2736F));

		PartDefinition mouthpart = mouth.addOrReplaceChild("mouthpart", CubeListBuilder.create().texOffs(345, 107).addBox(-2.3F, -8.0F, -2.125F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(347, 113).addBox(-1.81F, -8.65F, -1.785F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(331, 106).addBox(-1.8F, -16.0F, 0.0F, 6.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.65F, -0.085F, 0.0F, 0.0F, 0.8727F));

		PartDefinition mouth3 = ball.addOrReplaceChild("mouth3", CubeListBuilder.create().texOffs(348, 109).addBox(-2.3F, -8.0F, -1.125F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(29.1031F, -9.2F, 9.9467F, -1.6028F, 0.7606F, 0.2736F));

		PartDefinition mouthpart3 = mouth3.addOrReplaceChild("mouthpart3", CubeListBuilder.create().texOffs(345, 107).addBox(-2.3F, -8.0F, -2.125F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(347, 113).addBox(-1.81F, -8.65F, -1.785F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(332, 106).addBox(-1.8F, -16.0F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.65F, -0.085F, 0.3171F, 0.7798F, 1.3093F));

		PartDefinition cube_r120 = mouthpart3.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(332, 106).addBox(-1.0F, -16.0F, 0.0F, 5.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, 0.3F, 3.0F, 0.48F, 0.0F, 0.0F));

		PartDefinition mouth2 = ball.addOrReplaceChild("mouth2", CubeListBuilder.create().texOffs(346, 107).addBox(-2.3F, -8.0F, -2.125F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(29.1031F, -4.2F, -6.0533F, 1.9949F, -0.6008F, -0.3844F));

		PartDefinition mouthpart2 = mouth2.addOrReplaceChild("mouthpart2", CubeListBuilder.create().texOffs(345, 107).addBox(-2.3F, -8.0F, -2.125F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(347, 113).addBox(-1.81F, -8.65F, -1.785F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(331, 106).addBox(-1.8F, -16.0F, 0.0F, 6.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.65F, -0.085F, 0.0F, 0.0F, 0.8727F));

		PartDefinition jaw3 = ball.addOrReplaceChild("jaw3", CubeListBuilder.create(), PartPose.offsetAndRotation(26.6031F, -1.2F, 28.9467F, -2.6004F, 0.6953F, -0.0651F));

		PartDefinition cube_r121 = jaw3.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6956F, -2.4142F, -0.3113F, 1.3254F, 1.5533F, 1.2928F));

		PartDefinition cube_r122 = jaw3.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1956F, -5.8142F, 0.5887F, -1.2161F, 1.4617F, -0.7298F));

		PartDefinition cube_r123 = jaw3.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1956F, -7.8142F, 0.5887F, -1.2161F, 1.4617F, -0.7298F));

		PartDefinition cube_r124 = jaw3.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1956F, -8.3142F, 1.1887F, -2.1761F, 1.4617F, -0.7298F));

		PartDefinition cube_r125 = jaw3.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4044F, -2.7142F, 1.2887F, -2.4479F, 1.3945F, 0.9662F));

		PartDefinition cube_r126 = jaw3.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4044F, -4.2142F, 0.5887F, 2.8769F, 1.4723F, -0.3059F));

		PartDefinition cube_r127 = jaw3.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4044F, -5.9142F, 0.5887F, -2.9409F, 1.2056F, 0.1351F));

		PartDefinition cube_r128 = jaw3.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4044F, -7.3142F, 0.5887F, -3.0924F, 1.4617F, -0.7298F));

		PartDefinition cube_r129 = jaw3.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6044F, -7.9142F, 0.5887F, -0.6255F, 1.3282F, 1.1537F));

		PartDefinition cube_r130 = jaw3.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0044F, -8.2142F, -0.0113F, -2.2087F, 1.2663F, -0.5367F));

		PartDefinition cube_r131 = jaw3.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(461, 70).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5956F, -8.5142F, -0.0113F, -2.9367F, 1.1721F, -1.4186F));

		PartDefinition cube_r132 = jaw3.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(193, 6).addBox(-6.0F, -9.0F, 2.0F, 6.0F, 9.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3023F, 0.0F, -2.2523F, 0.0F, -0.1309F, 0.0F));

		PartDefinition cube_r133 = jaw3.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(203, 7).addBox(-4.0F, -4.5F, -4.5F, 7.0F, 9.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6111F, -3.9F, 4.4447F, 0.0114F, 0.0865F, 0.1314F));

		PartDefinition eye16 = jaw3.addOrReplaceChild("eye16", CubeListBuilder.create(), PartPose.offsetAndRotation(3.1092F, -10.5509F, 4.3841F, 0.0113F, -1.3298F, 0.1679F));

		PartDefinition cube_r134 = eye16.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(0, 31).addBox(-1.6417F, -11.5459F, -2.3404F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2238F, 9.1869F, 0.3497F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r135 = eye16.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(18, 40).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9537F, 8.6619F, 1.1747F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil16 = eye16.addOrReplaceChild("pupil16", CubeListBuilder.create(), PartPose.offset(0.0999F, -2.4723F, -0.2672F));

		PartDefinition cube_r136 = pupil16.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(32, 9).addBox(-0.1667F, -12.7456F, -1.2905F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition arm5 = ball.addOrReplaceChild("arm5", CubeListBuilder.create().texOffs(322, 170).addBox(-1.1572F, -2.6584F, -0.1653F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.8053F, -17.7142F, 34.8877F, 1.9272F, -0.112F, 3.0462F));

		PartDefinition cube_r137 = arm5.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(359, 120).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1591F, -0.8456F, 0.8347F, 3.1416F, 0.0F, 0.0F));

		PartDefinition idk = arm5.addOrReplaceChild("idk", CubeListBuilder.create().texOffs(314, 170).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1572F, 8.3416F, 0.8347F, 1.4399F, 0.0F, 0.0F));

		PartDefinition hand6 = idk.addOrReplaceChild("hand6", CubeListBuilder.create().texOffs(359, 120).addBox(-3.0019F, 5.1128F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(314, 170).addBox(-1.0019F, -0.0872F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, -1.1343F, 0.0076F, 0.043F));

		PartDefinition tentac4 = hand6.addOrReplaceChild("tentac4", CubeListBuilder.create().texOffs(289, 211).addBox(-1.0464F, -0.138F, -5.8658F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9322F, 10.1797F, -1.9231F, -0.3705F, -0.5596F, 1.5873F));

		PartDefinition tentacl8 = tentac4.addOrReplaceChild("tentacl8", CubeListBuilder.create().texOffs(290, 211).addBox(-0.9565F, -0.5239F, -5.872F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0167F, 1.2661F, -6.001F, 0.0645F, 0.828F, -3.094F));

		PartDefinition tentacle14 = tentacl8.addOrReplaceChild("tentacle14", CubeListBuilder.create().texOffs(295, 211).addBox(-0.9476F, -1.0F, -5.9044F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(315, 199).addBox(-0.9476F, 0.0F, -11.9044F, 4.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0451F, 0.4361F, -5.5248F, 0.1029F, -1.1324F, 3.0483F));

		PartDefinition tentac5 = hand6.addOrReplaceChild("tentac5", CubeListBuilder.create().texOffs(289, 211).addBox(-1.0464F, -0.138F, -5.8658F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2678F, 10.1797F, -2.4231F, 0.6183F, -0.6305F, 1.2278F));

		PartDefinition tentacl9 = tentac5.addOrReplaceChild("tentacl9", CubeListBuilder.create().texOffs(290, 211).addBox(-0.9565F, -0.5239F, -5.872F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0167F, 1.2661F, -6.001F, 0.0645F, 0.828F, -3.094F));

		PartDefinition tentacle15 = tentacl9.addOrReplaceChild("tentacle15", CubeListBuilder.create().texOffs(295, 211).addBox(-0.9476F, -1.0F, -5.9044F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(315, 199).addBox(-0.9476F, 0.0F, -11.9044F, 4.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0451F, 0.4361F, -5.5248F, 0.1029F, -1.1324F, 3.0483F));

		PartDefinition tentac6 = hand6.addOrReplaceChild("tentac6", CubeListBuilder.create().texOffs(289, 211).addBox(-0.9373F, -1.1309F, -5.8189F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0678F, 10.1797F, 3.0769F, 3.0988F, 0.8777F, 1.4785F));

		PartDefinition tentacl10 = tentac6.addOrReplaceChild("tentacl10", CubeListBuilder.create().texOffs(290, 211).addBox(-0.9565F, -0.5239F, -5.872F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1257F, 0.2731F, -5.9541F, 0.0645F, 0.828F, -3.094F));

		PartDefinition tentacle16 = tentacl10.addOrReplaceChild("tentacle16", CubeListBuilder.create().texOffs(295, 211).addBox(-0.9476F, -1.0F, -5.9044F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(315, 199).addBox(-0.9476F, 0.0F, -11.9044F, 4.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0451F, 0.4361F, -5.5248F, 0.0504F, -0.523F, 3.1164F));

		PartDefinition idk2 = arm5.addOrReplaceChild("idk2", CubeListBuilder.create().texOffs(314, 170).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1572F, 8.3416F, 0.8347F, 3.0729F, 0.0797F, 2.1596F));

		PartDefinition hand7 = idk2.addOrReplaceChild("hand7", CubeListBuilder.create().texOffs(359, 120).addBox(-3.0019F, 5.1128F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(314, 170).addBox(-1.0019F, -0.0872F, -1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.0F, 0.0F, -1.1343F, 0.0076F, 0.043F));

		PartDefinition tentac7 = hand7.addOrReplaceChild("tentac7", CubeListBuilder.create().texOffs(289, 211).addBox(-1.0464F, -0.138F, -5.8658F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9322F, 10.1797F, -1.9231F, -0.9378F, -0.5596F, 1.5873F));

		PartDefinition tentacl11 = tentac7.addOrReplaceChild("tentacl11", CubeListBuilder.create().texOffs(290, 211).addBox(-0.9565F, -0.5239F, -5.872F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0167F, 1.2661F, -6.001F, 0.0645F, 0.828F, -3.094F));

		PartDefinition tentacle6 = tentacl11.addOrReplaceChild("tentacle6", CubeListBuilder.create().texOffs(295, 211).addBox(-0.9476F, -1.0F, -5.9044F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(315, 199).addBox(-0.9476F, 0.0F, -11.9044F, 4.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0451F, 0.4361F, -5.5248F, 0.1029F, -1.1324F, 3.0483F));

		PartDefinition tentac8 = hand7.addOrReplaceChild("tentac8", CubeListBuilder.create().texOffs(289, 211).addBox(-1.0464F, -0.138F, -5.8658F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2678F, 10.1797F, -2.4231F, 1.84F, -0.6305F, 1.2278F));

		PartDefinition tentacl12 = tentac8.addOrReplaceChild("tentacl12", CubeListBuilder.create().texOffs(290, 211).addBox(-0.9565F, -0.5239F, -5.872F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0167F, 1.2661F, -6.001F, 0.0645F, 0.828F, -3.094F));

		PartDefinition tentacle7 = tentacl12.addOrReplaceChild("tentacle7", CubeListBuilder.create().texOffs(295, 211).addBox(-0.9476F, -1.0F, -5.9044F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(315, 199).addBox(-0.9476F, 0.0F, -11.9044F, 4.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0451F, 0.4361F, -5.5248F, 0.1029F, -1.1324F, 3.0483F));

		PartDefinition tentacl13 = ball.addOrReplaceChild("tentacl13", CubeListBuilder.create().texOffs(458, 120).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, -29.5F, 30.6F, 0.4694F, -0.0067F, 0.5226F));

		PartDefinition tentacle8 = tentacl13.addOrReplaceChild("tentacle8", CubeListBuilder.create().texOffs(485, 130).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 6.2F, -0.48F, 0.0F, 0.0F));

		PartDefinition tentacl15 = ball.addOrReplaceChild("tentacl15", CubeListBuilder.create().texOffs(458, 120).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, -20.0F, 30.6F, 0.1587F, -0.1845F, -2.3723F));

		PartDefinition tentacle10 = tentacl15.addOrReplaceChild("tentacle10", CubeListBuilder.create().texOffs(485, 130).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 6.2F, -0.48F, 0.0F, 0.0F));

		PartDefinition tentacler7 = tentacle10.addOrReplaceChild("tentacler7", CubeListBuilder.create().texOffs(480, 110).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, 5.9F, -0.3491F, 0.0F, 0.0F));

		PartDefinition tet_r121 = tentacler7.addOrReplaceChild("tet_r121", CubeListBuilder.create().texOffs(334, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0228F, -0.2025F, 4.9915F, -1.7202F, -0.0519F, -0.8191F));

		PartDefinition tentacl16 = ball.addOrReplaceChild("tentacl16", CubeListBuilder.create().texOffs(458, 120).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, -20.4F, 30.6F, 0.385F, -0.2312F, 2.3008F));

		PartDefinition tentacle11 = tentacl16.addOrReplaceChild("tentacle11", CubeListBuilder.create().texOffs(485, 130).addBox(-2.0F, -1.5F, 0.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 6.2F, -0.48F, 0.0F, 0.0F));

		PartDefinition tentacler8 = tentacle11.addOrReplaceChild("tentacler8", CubeListBuilder.create().texOffs(480, 110).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, 5.9F, -0.3491F, 0.0F, 0.0F));

		PartDefinition fin3 = ball.addOrReplaceChild("fin3", CubeListBuilder.create().texOffs(400, 88).addBox(-5.0F, -2.278F, -2.46F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(-14, 117).addBox(-17.0F, -0.5F, -3.0F, 17.0F, 0.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6685F, -3.9081F, 30.4126F, -1.4571F, 0.6949F, -1.4978F));

		PartDefinition cube_r138 = fin3.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(400, 88).addBox(-10.69F, -4.0F, -2.46F, 7.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.353F, 1.722F, 0.615F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r139 = fin3.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(400, 88).addBox(-4.77F, -4.0F, -2.46F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.284F, 1.822F, -2.091F, 0.0F, -0.5672F, 0.0F));

		PartDefinition finpart = fin3.addOrReplaceChild("finpart", CubeListBuilder.create(), PartPose.offsetAndRotation(-17.4102F, -0.378F, -4.4334F, 0.0396F, -0.1248F, -0.3079F));

		PartDefinition cube_r140 = finpart.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(-15, 131).addBox(-19.0F, -0.3F, -1.0F, 21.0F, 0.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6F, 0.0F, 1.7F, 0.0F, 0.48F, 0.0F));

		PartDefinition cube_r141 = finpart.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(394, 88).addBox(-1.0F, -0.5F, -2.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.2372F, -0.5F, 10.5029F, 0.0F, 0.1309F, 0.0F));

		PartDefinition cube_r142 = finpart.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(395, 88).addBox(-16.92F, -3.0F, -2.46F, 12.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5336F, 1.5F, -0.6324F, 0.0F, 0.6545F, 0.0F));

		PartDefinition cube_r143 = finpart.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(397, 88).addBox(-9.8507F, -4.0F, -1.9102F, 10.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0626F, 2.0F, -0.7394F, 0.0F, 0.3054F, 0.0F));

		PartDefinition head5 = ball.addOrReplaceChild("head5", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.0F, -24.4F, 6.7F, -0.1309F, 0.0F, -1.5708F));

		PartDefinition tet_r122 = head5.addOrReplaceChild("tet_r122", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5228F, -6.5762F, -3.3237F, 1.4851F, 0.2997F, 1.7962F));

		PartDefinition tet_r123 = head5.addOrReplaceChild("tet_r123", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -5.3762F, -2.9237F, 1.4739F, 0.0539F, -1.5444F));

		PartDefinition tet_r124 = head5.addOrReplaceChild("tet_r124", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -7.3762F, -2.9237F, 1.2528F, -0.25F, -1.5144F));

		PartDefinition tet_r125 = head5.addOrReplaceChild("tet_r125", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -9.0762F, -2.4237F, 1.2964F, -0.25F, -1.5144F));

		PartDefinition tet_r126 = head5.addOrReplaceChild("tet_r126", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -10.4762F, -1.9237F, 1.471F, -0.25F, -1.5144F));

		PartDefinition tet_r127 = head5.addOrReplaceChild("tet_r127", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -12.4762F, -1.9237F, 1.3905F, -0.3803F, -1.1718F));

		PartDefinition tet_r128 = head5.addOrReplaceChild("tet_r128", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7772F, -14.4762F, -1.8237F, 0.9934F, -0.0488F, -0.5304F));

		PartDefinition tet_r129 = head5.addOrReplaceChild("tet_r129", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7772F, -15.2762F, -1.4237F, 0.9033F, -0.095F, -0.2221F));

		PartDefinition tet_r130 = head5.addOrReplaceChild("tet_r130", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0772F, -15.5762F, -0.0237F, 1.1865F, -0.1149F, -0.0653F));

		PartDefinition tet_r131 = head5.addOrReplaceChild("tet_r131", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9228F, -15.5762F, -1.3237F, 1.0876F, -0.0346F, 0.0901F));

		PartDefinition tet_r132 = head5.addOrReplaceChild("tet_r132", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7228F, -14.8762F, -0.6237F, 1.0885F, 0.0466F, 0.2447F));

		PartDefinition tet_r133 = head5.addOrReplaceChild("tet_r133", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0228F, -13.1762F, -1.9237F, 1.3627F, 0.4183F, 1.1624F));

		PartDefinition tet_r134 = head5.addOrReplaceChild("tet_r134", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -11.8762F, -1.9237F, 1.5955F, 0.2739F, 1.5703F));

		PartDefinition tet_r135 = head5.addOrReplaceChild("tet_r135", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -9.8762F, -2.5237F, 1.4209F, 0.2739F, 1.5703F));

		PartDefinition tet_r136 = head5.addOrReplaceChild("tet_r136", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -8.0762F, -2.8237F, 1.616F, 0.2997F, 1.7962F));

		PartDefinition cube_r144 = head5.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(397, 106).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(425, 144).addBox(-8.0F, -13.0F, -7.0F, 16.0F, 13.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1737F, 1.5848F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r145 = head5.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(435, 153).addBox(-7.5F, -1.0F, -3.0F, 15.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -3.3028F, 7.8475F, -0.829F, -0.0123F, -0.0123F));

		PartDefinition cube_r146 = head5.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(435, 153).addBox(-7.5F, -3.5F, -3.5F, 15.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -7.5088F, 10.688F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r147 = head5.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(387, 103).addBox(-4.0F, -2.0F, -7.0F, 8.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9F, -12.3737F, 4.6848F, -0.3414F, -0.0741F, -0.2054F));

		PartDefinition cube_r148 = head5.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(387, 103).addBox(-1.0F, -2.0F, -7.0F, 9.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0737F, 4.9848F, -0.3414F, 0.0741F, 0.2054F));

		PartDefinition eye18 = head5.addOrReplaceChild("eye18", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1048F, -16.2103F, 6.1802F, -1.127F, 1.1705F, -1.1335F));

		PartDefinition cube_r149 = eye18.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(445, 97).addBox(-1.6417F, -11.5459F, -2.3404F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3238F, 9.3869F, 0.4497F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r150 = eye18.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(445, 90).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9537F, 8.6619F, 1.1747F, 0.0F, -0.1745F, 0.0F));

		PartDefinition pupil18 = eye18.addOrReplaceChild("pupil18", CubeListBuilder.create(), PartPose.offset(0.3999F, -2.1723F, -0.0672F));

		PartDefinition cube_r151 = pupil18.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(32, 9).addBox(-0.1667F, -12.7456F, -1.2905F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5356F, 12.7041F, 0.3769F, 0.0F, -0.1745F, 0.0F));

		PartDefinition head7 = ball.addOrReplaceChild("head7", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.0F, -16.2F, -9.3F, -2.9259F, -1.0041F, 1.1247F));

		PartDefinition tet_r137 = head7.addOrReplaceChild("tet_r137", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5228F, -6.5762F, -3.3237F, 1.4851F, 0.2997F, 1.7962F));

		PartDefinition tet_r138 = head7.addOrReplaceChild("tet_r138", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -5.3762F, -2.9237F, 1.4739F, 0.0539F, -1.5444F));

		PartDefinition tet_r139 = head7.addOrReplaceChild("tet_r139", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -7.3762F, -2.9237F, 1.2528F, -0.25F, -1.5144F));

		PartDefinition tet_r140 = head7.addOrReplaceChild("tet_r140", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -9.0762F, -2.4237F, 1.2964F, -0.25F, -1.5144F));

		PartDefinition tet_r141 = head7.addOrReplaceChild("tet_r141", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -10.4762F, -1.9237F, 1.471F, -0.25F, -1.5144F));

		PartDefinition tet_r142 = head7.addOrReplaceChild("tet_r142", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -12.4762F, -1.9237F, 1.3905F, -0.3803F, -1.1718F));

		PartDefinition tet_r143 = head7.addOrReplaceChild("tet_r143", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5772F, -14.0762F, -1.8237F, 0.9934F, -0.0488F, -0.0505F));

		PartDefinition tet_r144 = head7.addOrReplaceChild("tet_r144", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5772F, -14.6762F, -1.4237F, 0.9033F, -0.095F, 0.2579F));

		PartDefinition tet_r145 = head7.addOrReplaceChild("tet_r145", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1228F, -14.9762F, -0.0237F, 1.1865F, -0.1149F, 0.4147F));

		PartDefinition tet_r146 = head7.addOrReplaceChild("tet_r146", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1228F, -13.8762F, -1.3237F, 1.0876F, -0.0346F, 0.5701F));

		PartDefinition tet_r147 = head7.addOrReplaceChild("tet_r147", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9228F, -14.0762F, -0.6237F, 1.0885F, 0.0466F, 0.7246F));

		PartDefinition tet_r148 = head7.addOrReplaceChild("tet_r148", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7772F, -14.4762F, -1.8237F, 0.9934F, -0.0488F, -0.5304F));

		PartDefinition tet_r149 = head7.addOrReplaceChild("tet_r149", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7772F, -15.2762F, -1.4237F, 0.9033F, -0.095F, -0.2221F));

		PartDefinition tet_r150 = head7.addOrReplaceChild("tet_r150", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0772F, -15.5762F, -0.0237F, 1.1865F, -0.1149F, -0.0653F));

		PartDefinition tet_r151 = head7.addOrReplaceChild("tet_r151", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9228F, -15.5762F, -1.3237F, 1.0876F, -0.0346F, 0.0901F));

		PartDefinition tet_r152 = head7.addOrReplaceChild("tet_r152", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7228F, -14.8762F, -0.6237F, 1.0885F, 0.0466F, 0.2447F));

		PartDefinition tet_r153 = head7.addOrReplaceChild("tet_r153", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0228F, -13.1762F, -1.9237F, 1.3627F, 0.4183F, 1.1624F));

		PartDefinition tet_r154 = head7.addOrReplaceChild("tet_r154", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -11.8762F, -1.9237F, 1.5955F, 0.2739F, 1.5703F));

		PartDefinition tet_r155 = head7.addOrReplaceChild("tet_r155", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -9.8762F, -2.5237F, 1.4209F, 0.2739F, 1.5703F));

		PartDefinition tet_r156 = head7.addOrReplaceChild("tet_r156", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9228F, -8.0762F, -2.8237F, 1.616F, 0.2997F, 1.7962F));

		PartDefinition cube_r152 = head7.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(397, 106).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(430, 149).addBox(-8.0F, -13.0F, -7.0F, 16.0F, 13.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1737F, 1.5848F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r153 = head7.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(435, 153).addBox(-7.5F, -1.0F, -3.0F, 15.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -3.3028F, 1.8475F, -0.829F, -0.0123F, -0.0123F));

		PartDefinition cube_r154 = head7.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(435, 153).addBox(-7.5F, -3.5F, -3.5F, 15.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -7.5088F, 4.688F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r155 = head7.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(392, 108).addBox(-4.0F, -2.0F, -7.0F, 8.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9F, -12.3737F, 4.6848F, -0.3414F, -0.0741F, -0.2054F));

		PartDefinition cube_r156 = head7.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(392, 108).addBox(-1.0F, -2.0F, -7.0F, 9.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0737F, 4.9848F, -0.3414F, 0.0741F, 0.2054F));

		PartDefinition head6 = ball.addOrReplaceChild("head6", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.0F, -30.1F, -7.3F, -3.1319F, 1.0004F, 2.1177F));

		PartDefinition tet_r157 = head6.addOrReplaceChild("tet_r157", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8228F, -6.5762F, -3.3237F, 1.4851F, 0.2997F, 1.7962F));

		PartDefinition tet_r158 = head6.addOrReplaceChild("tet_r158", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -5.3762F, -2.9237F, 1.4739F, 0.0539F, -1.5444F));

		PartDefinition tet_r159 = head6.addOrReplaceChild("tet_r159", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -7.3762F, -2.9237F, 1.2528F, -0.25F, -1.5144F));

		PartDefinition tet_r160 = head6.addOrReplaceChild("tet_r160", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -9.0762F, -2.4237F, 1.2964F, -0.25F, -1.5144F));

		PartDefinition tet_r161 = head6.addOrReplaceChild("tet_r161", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -10.4762F, -1.9237F, 1.471F, -0.25F, -1.5144F));

		PartDefinition tet_r162 = head6.addOrReplaceChild("tet_r162", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5772F, -12.4762F, -1.9237F, 1.3905F, -0.3803F, -1.1718F));

		PartDefinition tet_r163 = head6.addOrReplaceChild("tet_r163", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7772F, -14.4762F, -1.8237F, 0.9934F, -0.0488F, -0.5304F));

		PartDefinition tet_r164 = head6.addOrReplaceChild("tet_r164", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7772F, -15.2762F, -1.4237F, 0.9033F, -0.095F, -0.2221F));

		PartDefinition tet_r165 = head6.addOrReplaceChild("tet_r165", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0772F, -15.5762F, -0.0237F, 1.1865F, -0.1149F, -0.0653F));

		PartDefinition tet_r166 = head6.addOrReplaceChild("tet_r166", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9228F, -15.5762F, -1.3237F, 1.0876F, -0.0346F, 0.0901F));

		PartDefinition tet_r167 = head6.addOrReplaceChild("tet_r167", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2228F, -14.8762F, -1.2237F, 1.0885F, 0.0466F, 0.2447F));

		PartDefinition tet_r168 = head6.addOrReplaceChild("tet_r168", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7228F, -14.8762F, -0.6237F, 1.0885F, 0.0466F, 0.2447F));

		PartDefinition tet_r169 = head6.addOrReplaceChild("tet_r169", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3228F, -13.1762F, -1.9237F, 1.3627F, 0.4183F, 1.1624F));

		PartDefinition tet_r170 = head6.addOrReplaceChild("tet_r170", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7228F, -12.8762F, -1.9237F, 1.5955F, 0.2739F, 1.5703F));

		PartDefinition tet_r171 = head6.addOrReplaceChild("tet_r171", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7228F, -10.8762F, -2.5237F, 1.4209F, 0.2739F, 1.5703F));

		PartDefinition tet_r172 = head6.addOrReplaceChild("tet_r172", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7228F, -9.0762F, -2.8237F, 1.616F, 0.2997F, 1.7962F));

		PartDefinition tet_r173 = head6.addOrReplaceChild("tet_r173", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2228F, -11.8762F, -1.9237F, 1.5955F, 0.2739F, 1.5703F));

		PartDefinition tet_r174 = head6.addOrReplaceChild("tet_r174", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2228F, -9.8762F, -2.5237F, 1.4209F, 0.2739F, 1.5703F));

		PartDefinition tet_r175 = head6.addOrReplaceChild("tet_r175", CubeListBuilder.create().texOffs(509, 90).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2228F, -8.0762F, -2.8237F, 1.616F, 0.2997F, 1.7962F));

		PartDefinition cube_r157 = head6.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(397, 106).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(425, 144).addBox(-8.0F, -13.0F, -7.0F, 14.0F, 13.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1736F, 1.5848F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r158 = head6.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(435, 153).addBox(-7.5F, -1.0F, -3.0F, 13.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -3.3028F, 7.8475F, -0.829F, -0.0123F, -0.0123F));

		PartDefinition cube_r159 = head6.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(435, 153).addBox(-7.5F, -3.5F, -3.5F, 13.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -7.5088F, 10.688F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r160 = head6.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(387, 103).addBox(-4.0F, -2.0F, -7.0F, 8.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9F, -12.3736F, 4.6848F, -0.3414F, -0.0741F, -0.2054F));

		PartDefinition cube_r161 = head6.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(387, 103).addBox(-1.0F, -2.0F, -7.0F, 7.0F, 3.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0737F, 4.9848F, -0.3414F, 0.0741F, 0.2054F));

		PartDefinition eye19 = head6.addOrReplaceChild("eye19", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1048F, -16.2103F, 6.1802F, -1.127F, 1.1705F, -1.1335F));

		PartDefinition cube_r162 = eye19.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(445, 90).addBox(-2.954F, -8.4407F, -3.4313F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9537F, 8.6619F, 1.1747F, 0.0F, 0.48F, 0.0F));

		PartDefinition arm6 = ball.addOrReplaceChild("arm6", CubeListBuilder.create().texOffs(21, 231).addBox(-0.75F, -2.15F, -2.1F, 14.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.15F, -19.75F, 16.4F, -1.7706F, -0.4598F, 3.0144F));

		PartDefinition hand8 = arm6.addOrReplaceChild("hand8", CubeListBuilder.create().texOffs(21, 231).addBox(-0.1F, -2.3F, -1.9F, 14.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.35F, 0.15F, -0.2F, 0.4193F, -0.8413F, 0.5083F));

		PartDefinition finger5 = hand8.addOrReplaceChild("finger5", CubeListBuilder.create().texOffs(1, 230).addBox(-0.3972F, -7.9699F, 0.0F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1F, -1.7F, 0.1F, 0.0416F, 0.0131F, 0.9602F));

		PartDefinition finger6 = hand8.addOrReplaceChild("finger6", CubeListBuilder.create().texOffs(1, 230).addBox(-0.3972F, -7.9699F, 0.0F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1F, -1.7F, 1.6F, -0.2727F, -0.1393F, 1.1536F));

		PartDefinition finger7 = hand8.addOrReplaceChild("finger7", CubeListBuilder.create().texOffs(1, 230).addBox(-0.3972F, -7.9699F, 0.0F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1F, -1.7F, -1.1F, 0.3361F, 0.2071F, 1.0825F));

		PartDefinition finger8 = hand8.addOrReplaceChild("finger8", CubeListBuilder.create().texOffs(1, 230).addBox(-0.3972F, -5.9699F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1F, 0.7F, -1.5F, 3.0604F, -0.0657F, -0.3029F));

		PartDefinition arm7 = ball.addOrReplaceChild("arm7", CubeListBuilder.create().texOffs(21, 231).addBox(-0.75F, -2.15F, -2.1F, 14.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.15F, -6.75F, -4.6F, 1.9695F, -0.3979F, 2.8349F));

		PartDefinition hand9 = arm7.addOrReplaceChild("hand9", CubeListBuilder.create().texOffs(21, 231).addBox(-0.1F, -2.3F, -1.9F, 14.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.35F, 0.15F, -0.2F, 0.4193F, -0.8413F, 0.5083F));

		PartDefinition finger9 = hand9.addOrReplaceChild("finger9", CubeListBuilder.create().texOffs(1, 230).addBox(-0.3972F, -7.9699F, 0.0F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1F, -1.7F, 0.1F, 0.0416F, 0.0131F, 0.9602F));

		PartDefinition finger10 = hand9.addOrReplaceChild("finger10", CubeListBuilder.create().texOffs(1, 230).addBox(-0.3972F, -7.9699F, 0.0F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1F, -1.7F, 1.6F, -0.2727F, -0.1393F, 1.1536F));

		PartDefinition finger11 = hand9.addOrReplaceChild("finger11", CubeListBuilder.create().texOffs(1, 230).addBox(-0.3972F, -7.9699F, 0.0F, 3.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1F, -1.7F, -1.1F, 0.3361F, 0.2071F, 1.0825F));

		PartDefinition finger12 = hand9.addOrReplaceChild("finger12", CubeListBuilder.create().texOffs(1, 230).addBox(-0.3972F, -5.9699F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1F, 0.7F, -1.5F, 3.0604F, -0.0657F, -0.3029F));

		PartDefinition arm9 = ball.addOrReplaceChild("arm9", CubeListBuilder.create().texOffs(21, 231).addBox(-0.75F, -2.15F, -2.1F, 14.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.05F, -34.25F, -21.4F, -0.9856F, 0.1504F, -1.6944F));

		PartDefinition hand11 = arm9.addOrReplaceChild("hand11", CubeListBuilder.create().texOffs(21, 231).addBox(-0.1F, -2.3F, -1.9F, 14.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.35F, 0.15F, -0.2F, -1.8715F, -1.3014F, -2.7554F));

		PartDefinition arm10 = ball.addOrReplaceChild("arm10", CubeListBuilder.create().texOffs(415, 51).addBox(-1.5F, 1.48F, -1.5F, 3.0F, 7.52F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(429, 28).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.8953F, -21.32F, 28.0886F, 0.4416F, -1.1091F, 0.1578F));

		PartDefinition hand12 = arm10.addOrReplaceChild("hand12", CubeListBuilder.create().texOffs(393, 62).addBox(-1.0F, -0.02F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(439, 0).addBox(-1.5F, 5.86F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(401, 40).addBox(0.0F, 11.86F, -1.5F, 0.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(401, 62).addBox(-0.5F, 10.88F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.02F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition hand13 = arm10.addOrReplaceChild("hand13", CubeListBuilder.create().texOffs(393, 62).addBox(-1.0F, -0.02F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(439, 0).addBox(-1.5F, 5.86F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(401, 40).addBox(0.0F, 10.86F, -1.5F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 9.02F, 0.0F, -0.3554F, 0.3931F, 0.8012F));

		PartDefinition arm11 = ball.addOrReplaceChild("arm11", CubeListBuilder.create().texOffs(0, 244).addBox(-1.0F, -3.0F, -3.0F, 19.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.0F, -3.0F, 12.0F, -1.7321F, -0.2603F, 1.2325F));

		PartDefinition brain6 = arm11.addOrReplaceChild("brain6", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0F, -0.2907F, 3.654F, 0.213F, -0.2148F, 1.3921F));

		PartDefinition cube_r163 = brain6.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(0, 296).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.4752F, -0.1383F, -0.2271F));

		PartDefinition cube_r164 = brain6.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(54, 288).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.2182F, 0.0F, 0.3491F));

		PartDefinition hand14 = arm11.addOrReplaceChild("hand14", CubeListBuilder.create().texOffs(0, 256).addBox(-1.0F, -3.0F, -3.0F, 19.0F, 6.0F, 6.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(18.0F, 0.0F, 0.0F, -0.4822F, 0.669F, -0.4277F));

		PartDefinition finger17 = hand14.addOrReplaceChild("finger17", CubeListBuilder.create().texOffs(18, 288).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, 2.0F, -3.0F, 2.7912F, -0.8482F, -2.3755F));

		PartDefinition fingerdash = finger17.addOrReplaceChild("fingerdash", CubeListBuilder.create().texOffs(36, 288).addBox(-0.5F, 0.0F, -8.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition bone26 = hand14.addOrReplaceChild("bone26", CubeListBuilder.create().texOffs(18, 288).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0F, 2.0F, 0.0F, 2.4515F, -0.1889F, -1.2469F));

		PartDefinition bone27 = bone26.addOrReplaceChild("bone27", CubeListBuilder.create().texOffs(36, 288).addBox(-0.5F, 0.0F, -8.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition bone28 = hand14.addOrReplaceChild("bone28", CubeListBuilder.create().texOffs(18, 288).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, -2.0F, -3.0F, -2.8926F, -0.8535F, 2.4044F));

		PartDefinition bone29 = bone28.addOrReplaceChild("bone29", CubeListBuilder.create().texOffs(36, 288).addBox(-0.5F, 0.0F, -8.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition bone30 = hand14.addOrReplaceChild("bone30", CubeListBuilder.create().texOffs(18, 288).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.0F, 0.0F, -3.0F, 0.0F, -1.7453F, 0.0F));

		PartDefinition bone31 = bone30.addOrReplaceChild("bone31", CubeListBuilder.create().texOffs(36, 288).addBox(-0.5F, 0.0F, -8.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition arm12 = ball.addOrReplaceChild("arm12", CubeListBuilder.create().texOffs(0, 244).addBox(-1.0F, -3.0F, -3.0F, 14.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.0F, -3.0F, -17.0F, 1.9331F, -0.2603F, 1.2325F));

		PartDefinition hand15 = arm12.addOrReplaceChild("hand15", CubeListBuilder.create().texOffs(0, 256).addBox(-1.0F, -3.0F, -3.0F, 19.0F, 6.0F, 6.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(13.6F, 0.0F, 0.0F, -0.024F, 0.5293F, -0.6965F));

		PartDefinition finger18 = hand15.addOrReplaceChild("finger18", CubeListBuilder.create().texOffs(18, 288).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -0.4F, 2.0F, 2.9118F, 0.0787F, -2.6615F));

		PartDefinition fingerdash2 = finger18.addOrReplaceChild("fingerdash2", CubeListBuilder.create().texOffs(36, 288).addBox(-0.5F, 0.0F, -8.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition bone32 = hand15.addOrReplaceChild("bone32", CubeListBuilder.create().texOffs(18, 288).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0F, 0.0F, 2.0F, 3.1326F, -0.0568F, -2.5832F));

		PartDefinition bone34 = bone32.addOrReplaceChild("bone34", CubeListBuilder.create().texOffs(36, 288).addBox(-0.5F, 0.0F, -8.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition bone36 = hand15.addOrReplaceChild("bone36", CubeListBuilder.create().texOffs(18, 288).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.7F, -2.0F, 1.8F, -2.9776F, -0.1255F, 2.573F));

		PartDefinition bone38 = bone36.addOrReplaceChild("bone38", CubeListBuilder.create().texOffs(36, 288).addBox(-0.5F, 0.0F, -8.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition bone39 = hand15.addOrReplaceChild("bone39", CubeListBuilder.create().texOffs(18, 288).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.2F, 2.9255F, -0.7939F, -0.1112F));

		PartDefinition bone40 = bone39.addOrReplaceChild("bone40", CubeListBuilder.create().texOffs(36, 288).addBox(-0.5F, 0.0F, -8.0F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -8.0F, 0.0F, -0.829F, 0.0F));

		PartDefinition bone41 = ball.addOrReplaceChild("bone41", CubeListBuilder.create().texOffs(5, 13).addBox(-0.34F, -0.34F, -6.6F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.75F, -37.1F, -29.5F, 0.4939F, -1.146F, -2.1507F));

		PartDefinition bone42 = bone41.addOrReplaceChild("bone42", CubeListBuilder.create().texOffs(5, 13).addBox(-0.5698F, -0.34F, -5.0872F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, -6.6F, -0.4363F, -0.0436F, 3.1397F));

		PartDefinition bone43 = bone42.addOrReplaceChild("bone43", CubeListBuilder.create().texOffs(5, 13).addBox(-0.6464F, -1.0F, -5.0229F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2998F, -0.33F, -5.0872F, -0.6543F, 0.0872F, -3.1378F));

		PartDefinition jaw7 = ball.addOrReplaceChild("jaw7", CubeListBuilder.create().texOffs(22, 17).addBox(-2.5F, -0.5F, -5.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(20, 34).addBox(-1.0F, -1.5F, -4.4F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(20, 34).addBox(0.5F, -1.5F, -4.4F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.95F, -43.8F, -15.6F, -1.5867F, 1.4486F, 2.1973F));

		PartDefinition cube_r165 = jaw7.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1F, -1.0F, -4.6F, 0.0F, -0.6545F, 0.0F));

		PartDefinition cube_r166 = jaw7.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1F, -1.0F, -3.6F, -0.0252F, 1.2649F, -0.111F));

		PartDefinition cube_r167 = jaw7.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1F, -1.0F, -2.3F, -3.0543F, 1.4835F, 3.1416F));

		PartDefinition cube_r168 = jaw7.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, -1.0F, -3.2F, -3.0543F, 1.4835F, 3.1416F));

		PartDefinition cube_r169 = jaw7.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(20, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, -4.5F, 0.0F, 0.5672F, 0.0F));

		PartDefinition t = movableewaistt.addOrReplaceChild("t", CubeListBuilder.create().texOffs(36, 174).addBox(-5.6F, 0.1F, -4.725F, 11.0F, 35.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(13, 187).addBox(0.0F, 0.1F, -9.275F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.12F, -0.2F, 15.48F, 0.4363F, -0.7418F, 0.0F));

		PartDefinition cube_r170 = t.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8947F, 32.6568F, -4.3367F, -2.4793F, 1.1401F, -2.5804F));

		PartDefinition cube_r171 = t.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1053F, 33.5568F, -2.3367F, -0.5597F, 1.0661F, -0.5569F));

		PartDefinition cube_r172 = t.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 17.6F, 6.625F, 0.0F, 3.1416F, 0.0F));

		PartDefinition cube_r173 = t.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8F, 17.6F, -0.275F, 0.0F, -1.6144F, 0.0F));

		PartDefinition cube_r174 = t.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9F, 17.6F, -0.275F, 0.0F, 1.5708F, 0.0F));

		PartDefinition te = t.addOrReplaceChild("te", CubeListBuilder.create().texOffs(76, 174).addBox(-5.6F, -0.3F, -4.185F, 11.0F, 30.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 35.1F, 0.135F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r175 = te.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 25.0568F, -3.0717F, 3.1307F, 1.0965F, -2.9104F));

		PartDefinition cube_r176 = te.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 29.0568F, -3.7717F, -3.0053F, 1.1699F, -2.3424F));

		PartDefinition cube_r177 = te.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 1.0568F, -3.7717F, -1.1758F, 1.2152F, -0.7377F));

		PartDefinition cube_r178 = te.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 3.0568F, -2.7717F, 3.0089F, 1.3082F, 3.0382F));

		PartDefinition cube_r179 = te.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 5.0568F, -3.7717F, 2.9832F, 1.3514F, 3.0116F));

		PartDefinition cube_r180 = te.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 7.0568F, -3.7717F, 3.0518F, 1.1781F, 3.0833F));

		PartDefinition cube_r181 = te.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 11.0568F, -3.7717F, 2.8139F, 1.3943F, 2.9724F));

		PartDefinition cube_r182 = te.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 9.0568F, -1.7717F, 3.0962F, 1.3082F, 3.0382F));

		PartDefinition cube_r183 = te.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 13.0568F, -3.7717F, 1.1436F, 1.247F, 1.1835F));

		PartDefinition cube_r184 = te.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 17.0568F, -3.7717F, 3.0602F, 1.1346F, 3.0925F));

		PartDefinition cube_r185 = te.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 27.0568F, -2.7717F, -1.7272F, 1.2965F, -1.6953F));

		PartDefinition cube_r186 = te.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 29.0568F, -3.7717F, -1.8644F, 1.4245F, -1.8352F));

		PartDefinition cube_r187 = te.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 25.0568F, -3.7717F, -0.1529F, 1.2166F, -0.1151F));

		PartDefinition cube_r188 = te.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 19.0568F, -3.7717F, -1.8644F, 1.4245F, -1.8352F));

		PartDefinition cube_r189 = te.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 17.0568F, -3.7717F, 1.2197F, 1.4413F, 1.238F));

		PartDefinition cube_r190 = te.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 21.0568F, -2.7717F, 3.0273F, 1.2649F, 3.0573F));

		PartDefinition cube_r191 = te.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 13.0568F, -2.7717F, 1.7382F, 1.3148F, 1.759F));

		PartDefinition cube_r192 = te.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 15.0568F, -3.7717F, 3.0411F, 1.2215F, 3.0718F));

		PartDefinition cube_r193 = te.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 9.0568F, -3.7717F, 0.2548F, 1.4341F, 0.2772F));

		PartDefinition cube_r194 = te.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 11.0568F, -1.7717F, 2.4585F, 1.5164F, 2.484F));

		PartDefinition cube_r195 = te.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 7.0568F, -3.7717F, 0.1919F, 1.4426F, -0.0029F));

		PartDefinition cube_r196 = te.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 5.0568F, -2.7717F, -2.887F, 1.2113F, -2.8333F));

		PartDefinition cube_r197 = te.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 3.0568F, -2.4717F, 2.4585F, 1.5164F, 2.484F));

		PartDefinition cube_r198 = te.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7947F, 1.0568F, -3.7717F, -2.4567F, 0.9362F, -2.2859F));

		PartDefinition ten = te.addOrReplaceChild("ten", CubeListBuilder.create().texOffs(164, 174).addBox(-4.14F, 0.0F, -4.185F, 9.0F, 27.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 29.7F, 0.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r199 = ten.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7053F, 0.6568F, -3.7717F, -2.8565F, 1.0956F, 0.4699F));

		PartDefinition cube_r200 = ten.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9053F, 3.0568F, -2.4717F, 1.7247F, 1.2711F, -1.4296F));

		PartDefinition cube_r201 = ten.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 5.4568F, -2.7717F, 2.6614F, 1.189F, -0.4242F));

		PartDefinition cube_r202 = ten.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3053F, 8.1568F, -3.7717F, 1.3554F, 1.2854F, -2.0416F));

		PartDefinition cube_r203 = ten.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 10.1568F, -3.7717F, 1.1768F, 1.2493F, -2.0036F));

		PartDefinition cube_r204 = ten.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 16.1568F, -3.7717F, 2.4183F, 1.1142F, -0.6899F));

		PartDefinition cube_r205 = ten.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 14.1568F, -2.7717F, 1.6626F, 1.0544F, -1.4968F));

		PartDefinition cube_r206 = ten.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 22.1568F, -2.7717F, 2.3549F, 1.146F, -0.76F));

		PartDefinition cube_r207 = ten.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 25.1568F, -3.7717F, 1.4758F, 1.1857F, -1.6975F));

		PartDefinition cube_r208 = ten.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 20.1568F, -3.7717F, 1.9276F, 1.4408F, -1.2227F));

		PartDefinition cube_r209 = ten.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 21.3568F, -3.7717F, -1.8644F, 1.4245F, -2.1843F));

		PartDefinition cube_r210 = ten.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 19.3568F, -3.7717F, 1.2197F, 1.4413F, 0.8889F));

		PartDefinition cube_r211 = ten.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 23.3568F, -2.7717F, 3.0273F, 1.2649F, 2.7082F));

		PartDefinition cube_r212 = ten.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 15.3568F, -2.7717F, 1.7382F, 1.3148F, 1.41F));

		PartDefinition cube_r213 = ten.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 17.3568F, -3.7717F, 3.0411F, 1.2215F, 2.7228F));

		PartDefinition cube_r214 = ten.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 11.3568F, -3.7717F, 0.2548F, 1.4341F, -0.0719F));

		PartDefinition cube_r215 = ten.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 13.3568F, -1.7717F, 2.4585F, 1.5164F, 2.1349F));

		PartDefinition cube_r216 = ten.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7947F, 9.3568F, -3.7717F, 0.1919F, 1.4426F, -0.352F));

		PartDefinition cube_r217 = ten.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 7.3568F, -2.7717F, -2.887F, 1.2113F, 3.1008F));

		PartDefinition cube_r218 = ten.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1947F, 4.2568F, -2.4717F, 2.4585F, 1.5164F, 2.1349F));

		PartDefinition cube_r219 = ten.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3947F, 1.8568F, -3.7717F, -2.4567F, 0.9362F, -2.635F));

		PartDefinition tent = ten.addOrReplaceChild("tent", CubeListBuilder.create().texOffs(114, 195).addBox(-3.14F, -0.05F, -4.185F, 8.0F, 23.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.675F, 27.0F, 0.675F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r220 = tent.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9803F, 0.6568F, -3.2467F, 3.1115F, 1.1117F, 0.139F));

		PartDefinition cube_r221 = tent.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 4.1568F, -2.4467F, 1.7676F, 1.4026F, -1.302F));

		PartDefinition cube_r222 = tent.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 5.3568F, -2.7467F, 3.0161F, 1.2342F, -0.0059F));

		PartDefinition cube_r223 = tent.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5803F, 7.3568F, -3.7467F, 0.9712F, 1.3841F, -2.33F));

		PartDefinition cube_r224 = tent.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 9.3568F, -2.7467F, 0.8684F, 1.354F, -2.2156F));

		PartDefinition cube_r225 = tent.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 11.3568F, -1.7467F, 1.7676F, 1.4026F, -1.302F));

		PartDefinition cube_r226 = tent.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 13.3568F, -2.7467F, 1.6582F, 1.1863F, -1.4151F));

		PartDefinition cube_r227 = tent.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 15.3568F, -3.7467F, 2.6771F, 1.1955F, -0.367F));

		PartDefinition cube_r228 = tent.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 17.3568F, -3.7467F, 1.3663F, 1.3132F, -1.7158F));

		PartDefinition cube_r229 = tent.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2803F, 19.3568F, -3.7467F, -2.859F, 1.5367F, 0.3575F));

		PartDefinition cube_r230 = tent.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5803F, 22.5568F, -2.7467F, 2.2929F, 1.122F, -0.7809F));

		PartDefinition cube_r231 = tent.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 21.3568F, -2.7467F, 2.5537F, 1.203F, 2.775F));

		PartDefinition cube_r232 = tent.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 19.3568F, -3.7467F, -1.8644F, 1.4245F, -1.6171F));

		PartDefinition cube_r233 = tent.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 17.3568F, -3.7467F, 1.2197F, 1.4413F, 1.4562F));

		PartDefinition cube_r234 = tent.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 15.3568F, -3.7467F, 3.0411F, 1.2215F, -2.9932F));

		PartDefinition cube_r235 = tent.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 13.3568F, -2.7467F, 1.7382F, 1.3148F, 1.9772F));

		PartDefinition cube_r236 = tent.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 11.3568F, -1.7467F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r237 = tent.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 9.3568F, -2.7467F, 0.2548F, 1.4341F, 0.4954F));

		PartDefinition cube_r238 = tent.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 7.3568F, -3.7467F, 0.1919F, 1.4426F, 0.2152F));

		PartDefinition cube_r239 = tent.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 5.3568F, -2.7467F, -2.887F, 1.2113F, -2.6151F));

		PartDefinition cube_r240 = tent.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 2.2568F, -2.4467F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r241 = tent.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0197F, 1.3568F, -3.2467F, -2.8951F, 1.0775F, -2.582F));

		PartDefinition tenta = tent.addOrReplaceChild("tenta", CubeListBuilder.create().texOffs(144, 195).addBox(-1.49F, -0.05F, -2.835F, 5.0F, 23.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 22.95F, -0.675F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r242 = tenta.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 20.7068F, -0.8717F, 2.5537F, 1.203F, 2.775F));

		PartDefinition cube_r243 = tenta.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 18.7068F, -1.8717F, -1.8644F, 1.4245F, -1.6171F));

		PartDefinition cube_r244 = tenta.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 16.7068F, -1.8717F, 1.2197F, 1.4413F, 1.4562F));

		PartDefinition cube_r245 = tenta.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 14.7068F, -1.8717F, 3.0411F, 1.2215F, -2.9932F));

		PartDefinition cube_r246 = tenta.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 12.7068F, -0.8717F, 1.7382F, 1.3148F, 1.9772F));

		PartDefinition cube_r247 = tenta.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 10.7068F, 0.1283F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r248 = tenta.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 8.7068F, -0.8717F, 0.2548F, 1.4341F, 0.4954F));

		PartDefinition cube_r249 = tenta.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 6.7068F, -1.8717F, 0.1919F, 1.4426F, 0.2152F));

		PartDefinition cube_r250 = tenta.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 4.7068F, -0.8717F, -2.887F, 1.2113F, -2.6151F));

		PartDefinition cube_r251 = tenta.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 1.6068F, -0.5717F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r252 = tenta.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3803F, 0.7068F, -1.3717F, -2.8951F, 1.0775F, -2.582F));

		PartDefinition t3 = movableewaistt.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(36, 174).addBox(-5.6F, 0.1F, -4.725F, 11.0F, 35.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(13, 187).addBox(0.0F, 0.1F, -9.275F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.88F, -0.2F, 15.48F, 0.4363F, 0.829F, 0.0F));

		PartDefinition cube_r253 = t3.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8947F, 32.6568F, -4.3367F, -2.4793F, 1.1401F, -2.5804F));

		PartDefinition cube_r254 = t3.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1053F, 33.5568F, -2.3367F, -0.5597F, 1.0661F, -0.5569F));

		PartDefinition cube_r255 = t3.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 17.6F, 6.625F, 0.0F, 3.1416F, 0.0F));

		PartDefinition cube_r256 = t3.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8F, 17.6F, -0.275F, 0.0F, -1.6144F, 0.0F));

		PartDefinition cube_r257 = t3.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9F, 17.6F, -0.275F, 0.0F, 1.5708F, 0.0F));

		PartDefinition te3 = t3.addOrReplaceChild("te3", CubeListBuilder.create().texOffs(76, 174).addBox(-5.6F, -0.3F, -4.185F, 11.0F, 30.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 35.1F, 0.135F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r258 = te3.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 25.0568F, -3.0717F, 3.1307F, 1.0965F, -2.9104F));

		PartDefinition cube_r259 = te3.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 23.0568F, -2.6717F, 0.1133F, 1.2621F, 0.1327F));

		PartDefinition cube_r260 = te3.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 29.0568F, -3.7717F, -3.0053F, 1.1699F, -2.3424F));

		PartDefinition cube_r261 = te3.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9053F, 27.0568F, -3.7717F, -3.1402F, 0.7912F, -2.8565F));

		PartDefinition cube_r262 = te3.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 1.0568F, -3.7717F, -1.1758F, 1.2152F, -0.7377F));

		PartDefinition cube_r263 = te3.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 3.0568F, -2.7717F, 3.0089F, 1.3082F, 3.0382F));

		PartDefinition cube_r264 = te3.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 5.0568F, -3.7717F, 2.9832F, 1.3514F, 3.0116F));

		PartDefinition cube_r265 = te3.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 7.0568F, -3.7717F, 3.0518F, 1.1781F, 3.0833F));

		PartDefinition cube_r266 = te3.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 11.0568F, -3.7717F, 2.8139F, 1.3943F, 2.9724F));

		PartDefinition cube_r267 = te3.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 9.0568F, -1.7717F, 3.0962F, 1.3082F, 3.0382F));

		PartDefinition cube_r268 = te3.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 15.0568F, -3.7717F, 2.464F, 1.0907F, 2.5821F));

		PartDefinition cube_r269 = te3.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 13.0568F, -3.7717F, 1.1436F, 1.247F, 1.1835F));

		PartDefinition cube_r270 = te3.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 21.3568F, -1.9717F, -1.4267F, 1.2121F, -1.4462F));

		PartDefinition cube_r271 = te3.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 17.0568F, -3.7717F, 3.0602F, 1.1346F, 3.0925F));

		PartDefinition cube_r272 = te3.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6053F, 19.0568F, -3.7717F, -1.275F, 1.0336F, -1.3663F));

		PartDefinition cube_r273 = te3.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 27.0568F, -2.7717F, -1.7272F, 1.2965F, -1.6953F));

		PartDefinition cube_r274 = te3.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 29.0568F, -3.7717F, -1.8644F, 1.4245F, -1.8352F));

		PartDefinition cube_r275 = te3.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 25.0568F, -3.7717F, -0.1529F, 1.2166F, -0.1151F));

		PartDefinition cube_r276 = te3.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 19.0568F, -3.7717F, -1.8644F, 1.4245F, -1.8352F));

		PartDefinition cube_r277 = te3.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 17.0568F, -3.7717F, 1.2197F, 1.4413F, 1.238F));

		PartDefinition cube_r278 = te3.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 21.0568F, -2.7717F, 3.0273F, 1.2649F, 3.0573F));

		PartDefinition cube_r279 = te3.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 13.0568F, -2.7717F, 1.7382F, 1.3148F, 1.759F));

		PartDefinition cube_r280 = te3.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 15.0568F, -3.7717F, 3.0411F, 1.2215F, 3.0718F));

		PartDefinition cube_r281 = te3.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 9.0568F, -3.7717F, 0.2548F, 1.4341F, 0.2772F));

		PartDefinition cube_r282 = te3.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 11.0568F, -1.7717F, 2.4585F, 1.5164F, 2.484F));

		PartDefinition cube_r283 = te3.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 7.0568F, -3.7717F, 0.1919F, 1.4426F, -0.0029F));

		PartDefinition cube_r284 = te3.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 5.0568F, -2.7717F, -2.887F, 1.2113F, -2.8333F));

		PartDefinition cube_r285 = te3.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 3.0568F, -2.4717F, 2.4585F, 1.5164F, 2.484F));

		PartDefinition cube_r286 = te3.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7947F, 1.0568F, -3.7717F, -2.4567F, 0.9362F, -2.2859F));

		PartDefinition ten3 = te3.addOrReplaceChild("ten3", CubeListBuilder.create().texOffs(164, 174).addBox(-4.14F, 0.0F, -4.185F, 9.0F, 27.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 29.7F, 0.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r287 = ten3.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7053F, 0.6568F, -3.7717F, -2.8565F, 1.0956F, 0.4699F));

		PartDefinition cube_r288 = ten3.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9053F, 3.0568F, -2.4717F, 1.7247F, 1.2711F, -1.4296F));

		PartDefinition cube_r289 = ten3.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 5.4568F, -2.7717F, 2.6614F, 1.189F, -0.4242F));

		PartDefinition cube_r290 = ten3.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3053F, 8.1568F, -3.7717F, 1.3554F, 1.2854F, -2.0416F));

		PartDefinition cube_r291 = ten3.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 10.1568F, -3.7717F, 1.1768F, 1.2493F, -2.0036F));

		PartDefinition cube_r292 = ten3.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 16.1568F, -3.7717F, 2.4183F, 1.1142F, -0.6899F));

		PartDefinition cube_r293 = ten3.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 14.1568F, -2.7717F, 1.6626F, 1.0544F, -1.4968F));

		PartDefinition cube_r294 = ten3.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 22.1568F, -2.7717F, 2.3549F, 1.146F, -0.76F));

		PartDefinition cube_r295 = ten3.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 25.1568F, -3.7717F, 1.4758F, 1.1857F, -1.6975F));

		PartDefinition cube_r296 = ten3.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 20.1568F, -3.7717F, 1.9276F, 1.4408F, -1.2227F));

		PartDefinition cube_r297 = ten3.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 21.3568F, -3.7717F, -1.8644F, 1.4245F, -2.1843F));

		PartDefinition cube_r298 = ten3.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 19.3568F, -3.7717F, 1.2197F, 1.4413F, 0.8889F));

		PartDefinition cube_r299 = ten3.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 23.3568F, -2.7717F, 3.0273F, 1.2649F, 2.7082F));

		PartDefinition cube_r300 = ten3.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 15.3568F, -2.7717F, 1.7382F, 1.3148F, 1.41F));

		PartDefinition cube_r301 = ten3.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 17.3568F, -3.7717F, 3.0411F, 1.2215F, 2.7228F));

		PartDefinition cube_r302 = ten3.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 11.3568F, -3.7717F, 0.2548F, 1.4341F, -0.0719F));

		PartDefinition cube_r303 = ten3.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 13.3568F, -1.7717F, 2.4585F, 1.5164F, 2.1349F));

		PartDefinition cube_r304 = ten3.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7947F, 9.3568F, -3.7717F, 0.1919F, 1.4426F, -0.352F));

		PartDefinition cube_r305 = ten3.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 7.3568F, -2.7717F, -2.887F, 1.2113F, 3.1008F));

		PartDefinition cube_r306 = ten3.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1947F, 4.2568F, -2.4717F, 2.4585F, 1.5164F, 2.1349F));

		PartDefinition cube_r307 = ten3.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3947F, 1.8568F, -3.7717F, -2.4567F, 0.9362F, -2.635F));

		PartDefinition tent3 = ten3.addOrReplaceChild("tent3", CubeListBuilder.create().texOffs(114, 195).addBox(-3.14F, -0.05F, -4.185F, 8.0F, 23.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.675F, 27.0F, 0.675F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r308 = tent3.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9803F, 0.6568F, -3.2467F, 3.1115F, 1.1117F, 0.139F));

		PartDefinition cube_r309 = tent3.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 4.1568F, -2.4467F, 1.7676F, 1.4026F, -1.302F));

		PartDefinition cube_r310 = tent3.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 5.3568F, -2.7467F, 3.0161F, 1.2342F, -0.0059F));

		PartDefinition cube_r311 = tent3.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5803F, 7.3568F, -3.7467F, 0.9712F, 1.3841F, -2.33F));

		PartDefinition cube_r312 = tent3.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 9.3568F, -2.7467F, 0.8684F, 1.354F, -2.2156F));

		PartDefinition cube_r313 = tent3.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 11.3568F, -1.7467F, 1.7676F, 1.4026F, -1.302F));

		PartDefinition cube_r314 = tent3.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 13.3568F, -2.7467F, 1.6582F, 1.1863F, -1.4151F));

		PartDefinition cube_r315 = tent3.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 15.3568F, -3.7467F, 2.6771F, 1.1955F, -0.367F));

		PartDefinition cube_r316 = tent3.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 17.3568F, -3.7467F, 1.3663F, 1.3132F, -1.7158F));

		PartDefinition cube_r317 = tent3.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2803F, 19.3568F, -3.7467F, -2.859F, 1.5367F, 0.3575F));

		PartDefinition cube_r318 = tent3.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5803F, 22.5568F, -2.7467F, 2.2929F, 1.122F, -0.7809F));

		PartDefinition cube_r319 = tent3.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 21.3568F, -2.7467F, 2.5537F, 1.203F, 2.775F));

		PartDefinition cube_r320 = tent3.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 19.3568F, -3.7467F, -1.8644F, 1.4245F, -1.6171F));

		PartDefinition cube_r321 = tent3.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 17.3568F, -3.7467F, 1.2197F, 1.4413F, 1.4562F));

		PartDefinition cube_r322 = tent3.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 15.3568F, -3.7467F, 3.0411F, 1.2215F, -2.9932F));

		PartDefinition cube_r323 = tent3.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 13.3568F, -2.7467F, 1.7382F, 1.3148F, 1.9772F));

		PartDefinition cube_r324 = tent3.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 11.3568F, -1.7467F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r325 = tent3.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 9.3568F, -2.7467F, 0.2548F, 1.4341F, 0.4954F));

		PartDefinition cube_r326 = tent3.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 7.3568F, -3.7467F, 0.1919F, 1.4426F, 0.2152F));

		PartDefinition cube_r327 = tent3.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 5.3568F, -2.7467F, -2.887F, 1.2113F, -2.6151F));

		PartDefinition cube_r328 = tent3.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 2.2568F, -2.4467F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r329 = tent3.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0197F, 1.3568F, -3.2467F, -2.8951F, 1.0775F, -2.582F));

		PartDefinition tenta7 = tent3.addOrReplaceChild("tenta7", CubeListBuilder.create().texOffs(144, 195).addBox(-1.49F, -0.05F, -2.835F, 5.0F, 23.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 22.95F, -0.675F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r330 = tenta7.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 20.7068F, -0.8717F, 2.5537F, 1.203F, 2.775F));

		PartDefinition cube_r331 = tenta7.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 18.7068F, -1.8717F, -1.8644F, 1.4245F, -1.6171F));

		PartDefinition cube_r332 = tenta7.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 16.7068F, -1.8717F, 1.2197F, 1.4413F, 1.4562F));

		PartDefinition cube_r333 = tenta7.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 14.7068F, -1.8717F, 3.0411F, 1.2215F, -2.9932F));

		PartDefinition cube_r334 = tenta7.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 12.7068F, -0.8717F, 1.7382F, 1.3148F, 1.9772F));

		PartDefinition cube_r335 = tenta7.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 10.7068F, 0.1283F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r336 = tenta7.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 8.7068F, -0.8717F, 0.2548F, 1.4341F, 0.4954F));

		PartDefinition cube_r337 = tenta7.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 6.7068F, -1.8717F, 0.1919F, 1.4426F, 0.2152F));

		PartDefinition cube_r338 = tenta7.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 4.7068F, -0.8717F, -2.887F, 1.2113F, -2.6151F));

		PartDefinition cube_r339 = tenta7.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 1.6068F, -0.5717F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r340 = tenta7.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3803F, 0.7068F, -1.3717F, -2.8951F, 1.0775F, -2.582F));

		PartDefinition t2 = movableewaistt.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(36, 174).addBox(-5.6F, 0.1F, -4.725F, 11.0F, 35.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(13, 187).addBox(0.0F, 0.1F, -9.275F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.12F, -0.2F, -17.52F, -2.8362F, -0.829F, 3.1416F));

		PartDefinition cube_r341 = t2.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8947F, 32.6568F, -4.3367F, -2.4793F, 1.1401F, -2.5804F));

		PartDefinition cube_r342 = t2.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1053F, 33.5568F, -2.3367F, -0.5597F, 1.0661F, -0.5569F));

		PartDefinition cube_r343 = t2.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 17.6F, 6.625F, 0.0F, 3.1416F, 0.0F));

		PartDefinition cube_r344 = t2.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8F, 17.6F, -0.275F, 0.0F, -1.6144F, 0.0F));

		PartDefinition cube_r345 = t2.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9F, 17.6F, -0.275F, 0.0F, 1.5708F, 0.0F));

		PartDefinition te2 = t2.addOrReplaceChild("te2", CubeListBuilder.create().texOffs(76, 174).addBox(-5.6F, -0.3F, -4.185F, 11.0F, 30.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 35.1F, 0.135F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r346 = te2.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 25.0568F, -3.0717F, 3.1307F, 1.0965F, -2.9104F));

		PartDefinition cube_r347 = te2.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 23.0568F, -2.6717F, 0.1133F, 1.2621F, 0.1327F));

		PartDefinition cube_r348 = te2.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 29.0568F, -3.7717F, -3.0053F, 1.1699F, -2.3424F));

		PartDefinition cube_r349 = te2.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9053F, 27.0568F, -3.7717F, -3.1402F, 0.7912F, -2.8565F));

		PartDefinition cube_r350 = te2.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 1.0568F, -3.7717F, -1.1758F, 1.2152F, -0.7377F));

		PartDefinition cube_r351 = te2.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 3.0568F, -2.7717F, 3.0089F, 1.3082F, 3.0382F));

		PartDefinition cube_r352 = te2.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 5.0568F, -3.7717F, 2.9832F, 1.3514F, 3.0116F));

		PartDefinition cube_r353 = te2.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 7.0568F, -3.7717F, 3.0518F, 1.1781F, 3.0833F));

		PartDefinition cube_r354 = te2.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 11.0568F, -3.7717F, 2.8139F, 1.3943F, 2.9724F));

		PartDefinition cube_r355 = te2.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 9.0568F, -1.7717F, 3.0962F, 1.3082F, 3.0382F));

		PartDefinition cube_r356 = te2.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 15.0568F, -3.7717F, 2.464F, 1.0907F, 2.5821F));

		PartDefinition cube_r357 = te2.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 13.0568F, -3.7717F, 1.1436F, 1.247F, 1.1835F));

		PartDefinition cube_r358 = te2.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 21.3568F, -1.9717F, -1.4267F, 1.2121F, -1.4462F));

		PartDefinition cube_r359 = te2.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 17.0568F, -3.7717F, 3.0602F, 1.1346F, 3.0925F));

		PartDefinition cube_r360 = te2.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6053F, 19.0568F, -3.7717F, -1.275F, 1.0336F, -1.3663F));

		PartDefinition cube_r361 = te2.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 27.0568F, -2.7717F, -1.7272F, 1.2965F, -1.6953F));

		PartDefinition cube_r362 = te2.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 29.0568F, -3.7717F, -1.8644F, 1.4245F, -1.8352F));

		PartDefinition cube_r363 = te2.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 25.0568F, -3.7717F, -0.1529F, 1.2166F, -0.1151F));

		PartDefinition cube_r364 = te2.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 19.0568F, -3.7717F, -1.8644F, 1.4245F, -1.8352F));

		PartDefinition cube_r365 = te2.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 17.0568F, -3.7717F, 1.2197F, 1.4413F, 1.238F));

		PartDefinition cube_r366 = te2.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 21.0568F, -2.7717F, 3.0273F, 1.2649F, 3.0573F));

		PartDefinition cube_r367 = te2.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 13.0568F, -2.7717F, 1.7382F, 1.3148F, 1.759F));

		PartDefinition cube_r368 = te2.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 15.0568F, -3.7717F, 3.0411F, 1.2215F, 3.0718F));

		PartDefinition cube_r369 = te2.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 9.0568F, -3.7717F, 0.2548F, 1.4341F, 0.2772F));

		PartDefinition cube_r370 = te2.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 11.0568F, -1.7717F, 2.4585F, 1.5164F, 2.484F));

		PartDefinition cube_r371 = te2.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 7.0568F, -3.7717F, 0.1919F, 1.4426F, -0.0029F));

		PartDefinition cube_r372 = te2.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 5.0568F, -2.7717F, -2.887F, 1.2113F, -2.8333F));

		PartDefinition cube_r373 = te2.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 3.0568F, -2.4717F, 2.4585F, 1.5164F, 2.484F));

		PartDefinition cube_r374 = te2.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7947F, 1.0568F, -3.7717F, -2.4567F, 0.9362F, -2.2859F));

		PartDefinition ten2 = te2.addOrReplaceChild("ten2", CubeListBuilder.create().texOffs(164, 174).addBox(-4.14F, 0.0F, -4.185F, 9.0F, 27.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 29.7F, 0.0F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r375 = ten2.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7053F, 0.6568F, -3.7717F, -2.8565F, 1.0956F, 0.4699F));

		PartDefinition cube_r376 = ten2.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9053F, 3.0568F, -2.4717F, 1.7247F, 1.2711F, -1.4296F));

		PartDefinition cube_r377 = ten2.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 5.4568F, -2.7717F, 2.6614F, 1.189F, -0.4242F));

		PartDefinition cube_r378 = ten2.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3053F, 8.1568F, -3.7717F, 1.3554F, 1.2854F, -2.0416F));

		PartDefinition cube_r379 = ten2.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 10.1568F, -3.7717F, 1.1768F, 1.2493F, -2.0036F));

		PartDefinition cube_r380 = ten2.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 16.1568F, -3.7717F, 2.4183F, 1.1142F, -0.6899F));

		PartDefinition cube_r381 = ten2.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 14.1568F, -2.7717F, 1.6626F, 1.0544F, -1.4968F));

		PartDefinition cube_r382 = ten2.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 22.1568F, -2.7717F, 2.3549F, 1.146F, -0.76F));

		PartDefinition cube_r383 = ten2.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 25.1568F, -3.7717F, 1.4758F, 1.1857F, -1.6975F));

		PartDefinition cube_r384 = ten2.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 20.1568F, -3.7717F, 1.9276F, 1.4408F, -1.2227F));

		PartDefinition cube_r385 = ten2.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 21.3568F, -3.7717F, -1.8644F, 1.4245F, -2.1843F));

		PartDefinition cube_r386 = ten2.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 19.3568F, -3.7717F, 1.2197F, 1.4413F, 0.8889F));

		PartDefinition cube_r387 = ten2.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 23.3568F, -2.7717F, 3.0273F, 1.2649F, 2.7082F));

		PartDefinition cube_r388 = ten2.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 15.3568F, -2.7717F, 1.7382F, 1.3148F, 1.41F));

		PartDefinition cube_r389 = ten2.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 17.3568F, -3.7717F, 3.0411F, 1.2215F, 2.7228F));

		PartDefinition cube_r390 = ten2.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 11.3568F, -3.7717F, 0.2548F, 1.4341F, -0.0719F));

		PartDefinition cube_r391 = ten2.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 13.3568F, -1.7717F, 2.4585F, 1.5164F, 2.1349F));

		PartDefinition cube_r392 = ten2.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7947F, 9.3568F, -3.7717F, 0.1919F, 1.4426F, -0.352F));

		PartDefinition cube_r393 = ten2.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 7.3568F, -2.7717F, -2.887F, 1.2113F, 3.1008F));

		PartDefinition cube_r394 = ten2.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1947F, 4.2568F, -2.4717F, 2.4585F, 1.5164F, 2.1349F));

		PartDefinition cube_r395 = ten2.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3947F, 1.8568F, -3.7717F, -2.4567F, 0.9362F, -2.635F));

		PartDefinition tent2 = ten2.addOrReplaceChild("tent2", CubeListBuilder.create().texOffs(114, 195).addBox(-3.14F, -0.05F, -4.185F, 8.0F, 23.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.675F, 27.0F, 0.675F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r396 = tent2.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9803F, 0.6568F, -3.2467F, 3.1115F, 1.1117F, 0.139F));

		PartDefinition cube_r397 = tent2.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 4.1568F, -2.4467F, 1.7676F, 1.4026F, -1.302F));

		PartDefinition cube_r398 = tent2.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 5.3568F, -2.7467F, 3.0161F, 1.2342F, -0.0059F));

		PartDefinition cube_r399 = tent2.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5803F, 7.3568F, -3.7467F, 0.9712F, 1.3841F, -2.33F));

		PartDefinition cube_r400 = tent2.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 9.3568F, -2.7467F, 0.8684F, 1.354F, -2.2156F));

		PartDefinition cube_r401 = tent2.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 11.3568F, -1.7467F, 1.7676F, 1.4026F, -1.302F));

		PartDefinition cube_r402 = tent2.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 13.3568F, -2.7467F, 1.6582F, 1.1863F, -1.4151F));

		PartDefinition cube_r403 = tent2.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 15.3568F, -3.7467F, 2.6771F, 1.1955F, -0.367F));

		PartDefinition cube_r404 = tent2.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 17.3568F, -3.7467F, 1.3663F, 1.3132F, -1.7158F));

		PartDefinition cube_r405 = tent2.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2803F, 19.3568F, -3.7467F, -2.859F, 1.5367F, 0.3575F));

		PartDefinition cube_r406 = tent2.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5803F, 22.5568F, -2.7467F, 2.2929F, 1.122F, -0.7809F));

		PartDefinition cube_r407 = tent2.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 21.3568F, -2.7467F, 2.5537F, 1.203F, 2.775F));

		PartDefinition cube_r408 = tent2.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 19.3568F, -3.7467F, -1.8644F, 1.4245F, -1.6171F));

		PartDefinition cube_r409 = tent2.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 17.3568F, -3.7467F, 1.2197F, 1.4413F, 1.4562F));

		PartDefinition cube_r410 = tent2.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 15.3568F, -3.7467F, 3.0411F, 1.2215F, -2.9932F));

		PartDefinition cube_r411 = tent2.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 13.3568F, -2.7467F, 1.7382F, 1.3148F, 1.9772F));

		PartDefinition cube_r412 = tent2.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 11.3568F, -1.7467F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r413 = tent2.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 9.3568F, -2.7467F, 0.2548F, 1.4341F, 0.4954F));

		PartDefinition cube_r414 = tent2.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 7.3568F, -3.7467F, 0.1919F, 1.4426F, 0.2152F));

		PartDefinition cube_r415 = tent2.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 5.3568F, -2.7467F, -2.887F, 1.2113F, -2.6151F));

		PartDefinition cube_r416 = tent2.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 2.2568F, -2.4467F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r417 = tent2.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0197F, 1.3568F, -3.2467F, -2.8951F, 1.0775F, -2.582F));

		PartDefinition tenta6 = tent2.addOrReplaceChild("tenta6", CubeListBuilder.create().texOffs(144, 195).addBox(-1.49F, -0.05F, -2.835F, 5.0F, 23.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 22.95F, -0.675F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r418 = tenta6.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 20.7068F, -0.8717F, 2.5537F, 1.203F, 2.775F));

		PartDefinition cube_r419 = tenta6.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 18.7068F, -1.8717F, -1.8644F, 1.4245F, -1.6171F));

		PartDefinition cube_r420 = tenta6.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 16.7068F, -1.8717F, 1.2197F, 1.4413F, 1.4562F));

		PartDefinition cube_r421 = tenta6.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 14.7068F, -1.8717F, 3.0411F, 1.2215F, -2.9932F));

		PartDefinition cube_r422 = tenta6.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 12.7068F, -0.8717F, 1.7382F, 1.3148F, 1.9772F));

		PartDefinition cube_r423 = tenta6.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 10.7068F, 0.1283F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r424 = tenta6.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 8.7068F, -0.8717F, 0.2548F, 1.4341F, 0.4954F));

		PartDefinition cube_r425 = tenta6.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 6.7068F, -1.8717F, 0.1919F, 1.4426F, 0.2152F));

		PartDefinition cube_r426 = tenta6.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 4.7068F, -0.8717F, -2.887F, 1.2113F, -2.6151F));

		PartDefinition cube_r427 = tenta6.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 1.6068F, -0.5717F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r428 = tenta6.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3803F, 0.7068F, -1.3717F, -2.8951F, 1.0775F, -2.582F));

		PartDefinition t4 = movableewaistt.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(36, 174).addBox(-5.6F, 0.1F, -4.725F, 11.0F, 35.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(13, 187).addBox(0.0F, 0.1F, -9.275F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.88F, -0.2F, -18.52F, -2.7925F, 0.7418F, 3.1416F));

		PartDefinition cube_r429 = t4.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8947F, 32.6568F, -4.3367F, -2.4793F, 1.1401F, -2.5804F));

		PartDefinition cube_r430 = t4.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1053F, 33.5568F, -2.3367F, -0.5597F, 1.0661F, -0.5569F));

		PartDefinition cube_r431 = t4.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 17.6F, 6.625F, 0.0F, 3.1416F, 0.0F));

		PartDefinition cube_r432 = t4.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8F, 17.6F, -0.275F, 0.0F, -1.6144F, 0.0F));

		PartDefinition cube_r433 = t4.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(13, 187).addBox(0.0F, -17.5F, -2.5F, 0.0F, 35.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9F, 17.6F, -0.275F, 0.0F, 1.5708F, 0.0F));

		PartDefinition te4 = t4.addOrReplaceChild("te4", CubeListBuilder.create().texOffs(76, 174).addBox(-5.6F, -0.3F, -4.185F, 11.0F, 30.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 35.1F, 0.135F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r434 = te4.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 25.0568F, -3.0717F, 3.1307F, 1.0965F, -2.9104F));

		PartDefinition cube_r435 = te4.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 23.0568F, -2.6717F, 0.1133F, 1.2621F, 0.1327F));

		PartDefinition cube_r436 = te4.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 29.0568F, -3.7717F, -3.0053F, 1.1699F, -2.3424F));

		PartDefinition cube_r437 = te4.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9053F, 27.0568F, -3.7717F, -3.1402F, 0.7912F, -2.8565F));

		PartDefinition cube_r438 = te4.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 1.0568F, -3.7717F, -1.1758F, 1.2152F, -0.7377F));

		PartDefinition cube_r439 = te4.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 3.0568F, -2.7717F, 3.0089F, 1.3082F, 3.0382F));

		PartDefinition cube_r440 = te4.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 5.0568F, -3.7717F, 2.9832F, 1.3514F, 3.0116F));

		PartDefinition cube_r441 = te4.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 7.0568F, -3.7717F, 3.0518F, 1.1781F, 3.0833F));

		PartDefinition cube_r442 = te4.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 11.0568F, -3.7717F, 2.8139F, 1.3943F, 2.9724F));

		PartDefinition cube_r443 = te4.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 9.0568F, -1.7717F, 3.0962F, 1.3082F, 3.0382F));

		PartDefinition cube_r444 = te4.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 15.0568F, -3.7717F, 2.464F, 1.0907F, 2.5821F));

		PartDefinition cube_r445 = te4.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 13.0568F, -3.7717F, 1.1436F, 1.247F, 1.1835F));

		PartDefinition cube_r446 = te4.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 21.3568F, -1.9717F, -1.4267F, 1.2121F, -1.4462F));

		PartDefinition cube_r447 = te4.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6053F, 17.0568F, -3.7717F, 3.0602F, 1.1346F, 3.0925F));

		PartDefinition cube_r448 = te4.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6053F, 19.0568F, -3.7717F, -1.275F, 1.0336F, -1.3663F));

		PartDefinition cube_r449 = te4.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 27.0568F, -2.7717F, -1.7272F, 1.2965F, -1.6953F));

		PartDefinition cube_r450 = te4.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 29.0568F, -3.7717F, -1.8644F, 1.4245F, -1.8352F));

		PartDefinition cube_r451 = te4.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 25.0568F, -3.7717F, -0.1529F, 1.2166F, -0.1151F));

		PartDefinition cube_r452 = te4.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 19.0568F, -3.7717F, -1.8644F, 1.4245F, -1.8352F));

		PartDefinition cube_r453 = te4.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 17.0568F, -3.7717F, 1.2197F, 1.4413F, 1.238F));

		PartDefinition cube_r454 = te4.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 21.0568F, -2.7717F, 3.0273F, 1.2649F, 3.0573F));

		PartDefinition cube_r455 = te4.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 13.0568F, -2.7717F, 1.7382F, 1.3148F, 1.759F));

		PartDefinition cube_r456 = te4.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 15.0568F, -3.7717F, 3.0411F, 1.2215F, 3.0718F));

		PartDefinition cube_r457 = te4.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 9.0568F, -3.7717F, 0.2548F, 1.4341F, 0.2772F));

		PartDefinition cube_r458 = te4.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 11.0568F, -1.7717F, 2.4585F, 1.5164F, 2.484F));

		PartDefinition cube_r459 = te4.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 7.0568F, -3.7717F, 0.1919F, 1.4426F, -0.0029F));

		PartDefinition cube_r460 = te4.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 5.0568F, -2.7717F, -2.887F, 1.2113F, -2.8333F));

		PartDefinition cube_r461 = te4.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9947F, 3.0568F, -2.4717F, 2.4585F, 1.5164F, 2.484F));

		PartDefinition cube_r462 = te4.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7947F, 1.0568F, -3.7717F, -2.4567F, 0.9362F, -2.2859F));

		PartDefinition ten4 = te4.addOrReplaceChild("ten4", CubeListBuilder.create().texOffs(164, 174).addBox(-4.14F, 0.0F, -4.185F, 9.0F, 27.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 29.7F, 0.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r463 = ten4.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7053F, 0.6568F, -3.7717F, -2.8565F, 1.0956F, 0.4699F));

		PartDefinition cube_r464 = ten4.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9053F, 3.0568F, -2.4717F, 1.7247F, 1.2711F, -1.4296F));

		PartDefinition cube_r465 = ten4.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 5.4568F, -2.7717F, 2.6614F, 1.189F, -0.4242F));

		PartDefinition cube_r466 = ten4.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3053F, 8.1568F, -3.7717F, 1.3554F, 1.2854F, -2.0416F));

		PartDefinition cube_r467 = ten4.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 10.1568F, -3.7717F, 1.1768F, 1.2493F, -2.0036F));

		PartDefinition cube_r468 = ten4.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 16.1568F, -3.7717F, 2.4183F, 1.1142F, -0.6899F));

		PartDefinition cube_r469 = ten4.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 14.1568F, -2.7717F, 1.6626F, 1.0544F, -1.4968F));

		PartDefinition cube_r470 = ten4.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 22.1568F, -2.7717F, 2.3549F, 1.146F, -0.76F));

		PartDefinition cube_r471 = ten4.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 25.1568F, -3.7717F, 1.4758F, 1.1857F, -1.6975F));

		PartDefinition cube_r472 = ten4.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5053F, 20.1568F, -3.7717F, 1.9276F, 1.4408F, -1.2227F));

		PartDefinition cube_r473 = ten4.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 21.3568F, -3.7717F, -1.8644F, 1.4245F, -2.1843F));

		PartDefinition cube_r474 = ten4.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 19.3568F, -3.7717F, 1.2197F, 1.4413F, 0.8889F));

		PartDefinition cube_r475 = ten4.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 23.3568F, -2.7717F, 3.0273F, 1.2649F, 2.7082F));

		PartDefinition cube_r476 = ten4.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 15.3568F, -2.7717F, 1.7382F, 1.3148F, 1.41F));

		PartDefinition cube_r477 = ten4.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 17.3568F, -3.7717F, 3.0411F, 1.2215F, 2.7228F));

		PartDefinition cube_r478 = ten4.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 11.3568F, -3.7717F, 0.2548F, 1.4341F, -0.0719F));

		PartDefinition cube_r479 = ten4.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 13.3568F, -1.7717F, 2.4585F, 1.5164F, 2.1349F));

		PartDefinition cube_r480 = ten4.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7947F, 9.3568F, -3.7717F, 0.1919F, 1.4426F, -0.352F));

		PartDefinition cube_r481 = ten4.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5947F, 7.3568F, -2.7717F, -2.887F, 1.2113F, 3.1008F));

		PartDefinition cube_r482 = ten4.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1947F, 4.2568F, -2.4717F, 2.4585F, 1.5164F, 2.1349F));

		PartDefinition cube_r483 = ten4.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3947F, 1.8568F, -3.7717F, -2.4567F, 0.9362F, -2.635F));

		PartDefinition tent4 = ten4.addOrReplaceChild("tent4", CubeListBuilder.create().texOffs(114, 195).addBox(-3.14F, -0.05F, -4.185F, 8.0F, 23.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.675F, 27.0F, 0.675F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r484 = tent4.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9803F, 0.6568F, -3.2467F, 3.1115F, 1.1117F, 0.139F));

		PartDefinition cube_r485 = tent4.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 4.1568F, -2.4467F, 1.7676F, 1.4026F, -1.302F));

		PartDefinition cube_r486 = tent4.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 5.3568F, -2.7467F, 3.0161F, 1.2342F, -0.0059F));

		PartDefinition cube_r487 = tent4.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5803F, 7.3568F, -3.7467F, 0.9712F, 1.3841F, -2.33F));

		PartDefinition cube_r488 = tent4.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 9.3568F, -2.7467F, 0.8684F, 1.354F, -2.2156F));

		PartDefinition cube_r489 = tent4.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 11.3568F, -1.7467F, 1.7676F, 1.4026F, -1.302F));

		PartDefinition cube_r490 = tent4.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 13.3568F, -2.7467F, 1.6582F, 1.1863F, -1.4151F));

		PartDefinition cube_r491 = tent4.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 15.3568F, -3.7467F, 2.6771F, 1.1955F, -0.367F));

		PartDefinition cube_r492 = tent4.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7803F, 17.3568F, -3.7467F, 1.3663F, 1.3132F, -1.7158F));

		PartDefinition cube_r493 = tent4.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2803F, 19.3568F, -3.7467F, -2.859F, 1.5367F, 0.3575F));

		PartDefinition cube_r494 = tent4.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5803F, 22.5568F, -2.7467F, 2.2929F, 1.122F, -0.7809F));

		PartDefinition cube_r495 = tent4.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 21.3568F, -2.7467F, 2.5537F, 1.203F, 2.775F));

		PartDefinition cube_r496 = tent4.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 19.3568F, -3.7467F, -1.8644F, 1.4245F, -1.6171F));

		PartDefinition cube_r497 = tent4.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 17.3568F, -3.7467F, 1.2197F, 1.4413F, 1.4562F));

		PartDefinition cube_r498 = tent4.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 15.3568F, -3.7467F, 3.0411F, 1.2215F, -2.9932F));

		PartDefinition cube_r499 = tent4.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 13.3568F, -2.7467F, 1.7382F, 1.3148F, 1.9772F));

		PartDefinition cube_r500 = tent4.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 11.3568F, -1.7467F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r501 = tent4.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 9.3568F, -2.7467F, 0.2548F, 1.4341F, 0.4954F));

		PartDefinition cube_r502 = tent4.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4197F, 7.3568F, -3.7467F, 0.1919F, 1.4426F, 0.2152F));

		PartDefinition cube_r503 = tent4.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2197F, 5.3568F, -2.7467F, -2.887F, 1.2113F, -2.6151F));

		PartDefinition cube_r504 = tent4.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8197F, 2.2568F, -2.4467F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r505 = tent4.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0197F, 1.3568F, -3.2467F, -2.8951F, 1.0775F, -2.582F));

		PartDefinition tenta8 = tent4.addOrReplaceChild("tenta8", CubeListBuilder.create().texOffs(144, 195).addBox(-1.49F, -0.05F, -2.835F, 5.0F, 23.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 22.95F, -0.675F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r506 = tenta8.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 20.7068F, -0.8717F, 2.5537F, 1.203F, 2.775F));

		PartDefinition cube_r507 = tenta8.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 18.7068F, -1.8717F, -1.8644F, 1.4245F, -1.6171F));

		PartDefinition cube_r508 = tenta8.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 16.7068F, -1.8717F, 1.2197F, 1.4413F, 1.4562F));

		PartDefinition cube_r509 = tenta8.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 14.7068F, -1.8717F, 3.0411F, 1.2215F, -2.9932F));

		PartDefinition cube_r510 = tenta8.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 12.7068F, -0.8717F, 1.7382F, 1.3148F, 1.9772F));

		PartDefinition cube_r511 = tenta8.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 10.7068F, 0.1283F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r512 = tenta8.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 8.7068F, -0.8717F, 0.2548F, 1.4341F, 0.4954F));

		PartDefinition cube_r513 = tenta8.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9803F, 6.7068F, -1.8717F, 0.1919F, 1.4426F, 0.2152F));

		PartDefinition cube_r514 = tenta8.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1803F, 4.7068F, -0.8717F, -2.887F, 1.2113F, -2.6151F));

		PartDefinition cube_r515 = tenta8.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 1.6068F, -0.5717F, 2.4585F, 1.5164F, 2.7021F));

		PartDefinition cube_r516 = tenta8.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(206, 116).addBox(0.0F, -0.5F, 0.0F, 4.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3803F, 0.7068F, -1.3717F, -2.8951F, 1.0775F, -2.582F));

		return LayerDefinition.create(meshdefinition, 512, 512);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		waist.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}