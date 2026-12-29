package exogenesis.content;

import exogenesis.content.effects.ExoChargeFx;
import exogenesis.content.effects.ExoHitFx;
import exogenesis.content.effects.ExoShootFx;
import exogenesis.entities.part.EffectSpawnPart;
import exogenesis.type.bullet.*;
import exogenesis.type.bullet.vanilla.*;
import exogenesis.type.weather.LightningStorm;
import exogenesis.world.blocks.unit.UnitCrafter;
import exogenesis.world.meta.ExoEnv;
import exogenesis.world.turrets.PowerShootTypeTurret;
import exogenesis.world.turrets.SpeedupTurret;
import exogenesis.graphics.ExoPal;
import arc.util.Tmp;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.math.geom.*;
import mindustry.entities.effect.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.bullet.*;
import mindustry.type.*;
import mindustry.type.unit.*;
import mindustry.entities.effect.MultiEffect;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.power.SolarGenerator;
import mindustry.world.blocks.production.BurstDrill;
import mindustry.world.blocks.production.GenericCrafter;
import mindustry.world.blocks.units.*;
import mindustry.world.consumers.ConsumeLiquid;
import mindustry.world.draw.*;
import mindustry.world.meta.Env;

import static arc.math.Angles.randLenVectors;
import static exogenesis.content.ExoDamageTypes.*;
import static mindustry.type.ItemStack.*;
import static arc.graphics.g2d.Draw.*;
import static arc.graphics.g2d.Lines.*;

public class ExoBlocks{
    public static Block
    //serpulo
    pine, ignition, guard, comet, forebode, enforcer, warden, javelin, orbit, indurance, avenger, weld, longinus, phantom, supercritical, augur, projectJupiter, nexusCannon, dread, fallout, testTurret,

    alephPad, dartPad, tauPad, tridentPad,
    //Production
     thermiteFactory, osmiumSmelter, nucleationFurnace, alloyKiln, voltriumFurnace, theWorldCracker,
    solarFarm, JupitiumReactor,

    //Erekir
    fusionTorch, oracle, levaithan, nuclearFury, gammaPulse,

    kilotonForge, voltriumBlastFurnace,

    omegaPad, exudePad, glaivePad,  javalinPad, deltaPad,

    //blocks
    astral, starFleet, cosmos, armada, astrology, stellar, coldPlasmaThrower, sagittarius, nebula, halley, magnetar, neutronMortar, biltzar,
    supernova, thuban, polaris, lunar, /*theia, constellation, tesseract, hypernovaBurst,*/
    genesisFactory,
    //erekir
    trueMechFabricator, supportFabricator, hoverFabricator, trueMechRefabricator, supportRefabricator, hoverRefabricator,
    zetaRefabricator, trueMechAssembler, supportAssembler, hoverAssembler, airTitanAssembler, groundTitanAssembler, leggedTitanAssembler,

    //test
    testShooter, heliumFlash;

    public static void load(){
        thermiteFactory = new GenericCrafter("thermite-factory"){{
            requirements(Category.crafting, with(Items.lead, 50, Items.titanium, 30));
            researchCostMultiplier = 0.1f;
            craftEffect = Fx.none;
            outputItem = new ItemStack(ExoItems.thermite, 3);
            craftTime = 100f;
            size = 3;
            hasPower = hasLiquids = hasItems = true;
            drawer = new DrawMulti(new DrawRegion(),
                    new DrawDefault(),
                    new DrawRegion(){{
                        suffix = "-piece1";
                        spinSprite = true;
                        rotateSpeed = 1f;
                    }},
                    new DrawRegion(){{
                        suffix = "-piece2";
                        spinSprite = true;
                        rotateSpeed = 0.5f;
            }}
            );
            ambientSound = Sounds.loopMachineSpin;
            ambientSoundVolume = 0.07f;
            consumeItems(with(Items.pyratite, 2, Items.copper, 1));
            consumePower(0.40f);
        }};
        osmiumSmelter = new GenericCrafter("osmium-smelter"){{
            requirements(Category.crafting, with(Items.silicon, 80, Items.lead, 115, Items.graphite, 60, Items.titanium, 80));
            craftEffect = Fx.ballfire;
            updateEffect = Fx.none;
            outputItems = ItemStack.with( ExoItems.osmium, 4);
            craftTime = 380f;
            itemCapacity = 30;
            size = 4;
            hasPower = hasItems = true;
            drawer = new DrawMulti(new DrawRegion(), new DrawDefault(),
                    new DrawFlame() {{
                        flameRadiusIn = flameRadius = 0;
                    }},
                    new DrawCrucibleFlame(){{
                        flameColor = Color.valueOf("fc8e6d");
                        particleSize = 4.2f;
                        particleRad = 13;
                        particleLife = 40.0F;
                        particles = 60;
                    }},
                    new DrawGlowRegion("-heat"){{
                        color = Color.valueOf("fc8e6d");
                        glowIntensity = 0.1f;
                        alpha = 0.8f;
                    }}
            );
            ambientSound = Sounds.loopSmelter;
            ambientSoundVolume = 0.07f;
            consumeItems(with(ExoItems.thermite, 1, Items.copper, 8));
            consumePower(4.60f);
        }};
        alloyKiln = new GenericCrafter("alloy-kiln"){{
            requirements(Category.crafting, with(Items.silicon, 180, Items.titanium, 100, Items.lead, 380, ExoItems.jupitium, 70));
            craftEffect = Fx.smeltsmoke;
            outputItem = new ItemStack(Items.surgeAlloy, 3);
            craftTime = 85f;
            size = 4;
            hasPower = true;
            itemCapacity = 30;
            drawer = new DrawMulti(new DrawDefault(), new DrawFlame());

            consumePower(4f);
            consumeItems(with(ExoItems.thermite, 3, Items.copper, 2, Items.lead, 2, Items.titanium, 3, Items.silicon, 2));
        }};
        nucleationFurnace = new GenericCrafter("nucliation-furnace"){{
            requirements(Category.crafting, with(Items.silicon, 100, Items.titanium, 115, Items.graphite, 100, Items.thorium, 80));
            craftEffect = Fx.none;
            updateEffect = Fx.smokePuff;
            outputItems = ItemStack.with( ExoItems.jupitium, 1, ExoItems.fissleMaterial, 2);
            craftTime = 280f;
            itemCapacity = 30;
            liquidCapacity = 40;
            size = 3;
            hasPower = hasItems = hasLiquids = true;
            drawer = new DrawMulti(new DrawRegion("-bottom"),
                    new DrawLiquidRegion(),
                    new DrawDefault(),
                    new DrawFlame() {{
                        flameRadiusIn = flameRadius = 0;
                        flameRadiusMag = flameRadiusInMag = 0;
                    }}
            );
            ambientSound = Sounds.loopSmelter;
            ambientSoundVolume = 0.07f;
            consumeLiquid(Liquids.water, 0.26f);
            consumeItems(with(Items.thorium, 1));
            consumePower(4.60f);
        }};
        voltriumFurnace = new GenericCrafter("voltirium-forge"){{
            requirements(Category.crafting, with(Items.silicon, 200, Items.plastanium, 350, Items.surgeAlloy, 350, ExoItems.jupitium, 150, Items.titanium, 550, Items.thorium, 80));
            craftEffect = ExoFx.lightErnExplosion.wrap(Color.valueOf("848ef6"));
            updateEffect = Fx.none;
            outputItems = ItemStack.with( ExoItems.voltriumAlloy, 2);
            craftTime = 280f;
            itemCapacity = 30;
            liquidCapacity = 50;
            size = 5;
            hasPower = hasItems = hasLiquids = true;
            drawer = new DrawMulti(new DrawRegion(),
                    new DrawDefault(),
                    new DrawGlowRegion("-heat"){{
                        color = Color.valueOf("d6230a");
                        glowIntensity = 0.8f;
                        glowScale = 30f;
                        alpha = 0.8f;
                    }},
                    new DrawFlame() {{
                        flameRadius = 6;
                        flameRadiusInMag = 3;
                        flameColor = Color.valueOf("848ef6");
            }}
            );
            ambientSound = Sounds.loopSmelter;
            ambientSoundVolume = 0.07f;
            consumeLiquid(Liquids.cryofluid, 0.26f);
            consumeItems(with(ExoItems.osmium, 1, Items.surgeAlloy, 3));
            consumePower(8.60f);
        }};

        theWorldCracker = new BurstDrill("Worldcracker-drill"){{
            requirements(Category.production, with(Items.silicon, 300, Items.oxide, 20, Items.tungsten, 250, Items.thorium, 150));
            drillTime = 461.25f;
            size = 8;
            hasPower = true;
            tier = 100;
            speedCurve = Interp.slowFast;
            drillEffectRnd = 0f;
            drillEffect = Fx.bigShockwave;
            drillEffect = new MultiEffect(
                    ExoFx.odinNukeStar.wrap(Pal.surgeAmmoBack, 30f),
                    Fx.reactorsmoke.wrap(Pal.meltdownHit),
                    new RadialEffect() {{
                        effect = Fx.dynamicSpikes.wrap(Pal.meltdownHit, 30f);
                        amount = 8;
                        rotationSpacing = 45;
                        lengthOffset = 18;
                    }}
            );
            shake = 34f;
            itemCapacity = 1000;
            arrowColor = glowColor = Color.valueOf("feb380");
            baseArrowColor = Color.valueOf("4a4b53");
            arrowOffset = 5f;
            arrowSpacing = 9f;
            arrows = 3;

            drillMultipliers.put(Items.beryllium, 2f);
            liquidBoostIntensity = 2f;

            //TODO different requirements
            consumePower(6f);
            consumeLiquid(Liquids.water, 4f / 60f);
            consumeLiquid(Liquids.cryofluid, 0.75f / 60f).boost();
        }};

        solarFarm = new SolarGenerator("solar-farm"){{
            requirements(Category.power, with(Items.lead, 100, Items.titanium, 40, Items.silicon, 50));
            size = 8;
            powerProduction = 6.4f;
        }};

        testShooter = new PowerShootTypeTurret("sus-turret"){{
            requirements(Category.turret, with(Items.copper, 100, Items.silicon, 100, Items.graphite, 60));
            range = 200f;

            shoot.firstShotDelay = 45f;

            recoil = 2f;
            reload = 60f;
            shake = 2f;
            shootEffect = Fx.lancerLaserShoot;
            smokeEffect = Fx.none;
            heatColor = Color.red;
            size = 2;
            scaledHealth = 280;
            targetAir = false;
            moveWhileCharging = false;
            accurateDelay = false;
            shootSound = Sounds.shootLaser;
            coolant = consumeCoolant(0.2f);

            consumePower(6f);

            ammo(
                    new ExoArtilleryBulletType() {{
                        addDamageMultiplier(
                                ExoDamageTypes.kinetic, 1f,
                                ExoDamageTypes.energy, 0.25f
                        );
                        speed = 3;
                        damage = 45f;
                        chargeEffect = new MultiEffect(Fx.lancerLaserCharge, Fx.lancerLaserChargeBegin);
                        backColor = hitColor = trailColor = Pal.lancerLaser;
                        sprite = "circle-bullet";
                        frontColor = Color.white;
                        trailWidth = 2f;
                        trailLength = 6;
                        trailChance = 1;
                        width = height = 9;
                        shrinkX = shrinkY = 0;
                        homingRange = 100;
                        homingPower = 0.1f;
                        splashDamageRadius = 20;
                        splashDamage = 20;
                        lifetime = 70;
                        hitEffect = despawnEffect = new MultiEffect(Fx.producesmoke, Fx.hitLaser);
                    }}, "sus-ammo",
                    shootType = new ExoBasicBulletType(8.5f, 95){{
                        addDamageMultiplier(
                                ExoDamageTypes.kinetic, 1f,
                                ExoDamageTypes.energy, 0.25f
                        );
                        width = 14;
                        height = 22;
                        shrinkY = 0.3f;
                        parts.addAll(
                                new FlarePart(){{
                                    progress = PartProgress.life;
                                    color1 = ExoPal.indigoBack;
                                    sides = 2;
                                    radius = 32;
                                    radiusTo = 32;
                                    stroke = 1.5f;
                                }}
                        );
                        backSprite = "large-bomb-back";
                        sprite = "mine-bullet";
                        trailWidth = 2f;
                        trailLength = 4;
                        velocityRnd = 0.11f;
                        shootEffect = Fx.shootBigColor;
                        smokeEffect = Fx.shootSmokeDisperse;
                        frontColor = ExoPal.indigoFront;
                        backColor = trailColor = hitColor = ExoPal.indigoBack;
                        lifetime = 34f;

                        hitEffect = despawnEffect = Fx.hitBulletColor;
                    }}, "aresususususu-ammo"

            );
        }};
        heliumFlash = new UnitCargoLoader("Helium-flash-pad"){{
            requirements(Category.turret, with(Items.silicon, 80, Items.surgeAlloy, 50, Items.oxide, 20));
            unitType = ExoVanillaUnitTypes.heliumFlashTurret;
            size = 5;
            health = 50000;
            armor = 20;
            polyColor = Pal.meltdownHit;
            polyRadius = 25f;
            polySides = 360;
            polyStroke = 3f;
            unitBuildTime = 60f * 8f;
            hasItems = true;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered
            consumeLiquid(ExoLiquids.helium, 10f / 60f);

            itemCapacity = 1;
            researchCost = with(Items.silicon, 1500, Items.surgeAlloy, 20, Items.oxide, 30);
        }};

        dartPad = new UnitCargoLoader("dart-pad"){{
            requirements(Category.effect, with(Items.silicon, 100, Items.copper, 100, Items.graphite, 50));
            unitType = ExoVanillaUnitTypes.dartShip;
            size = 3;
            health = 1000;
            armor = 6;
            polyColor = Pal.sapBullet;
            polyRadius = 11f;
            polySides = 360;
            polyStroke = 1.2f;
            unitBuildTime = 60f * 4f;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered

            itemCapacity = 1;
            researchCost = with(Items.copper, 1000, Items.silicon, 400, Items.graphite, 500);
        }};
        alephPad = new UnitCargoLoader("aleph-pad"){{
            requirements(Category.effect, with(Items.silicon, 100, Items.copper, 100, Items.graphite, 50));
            unitType = ExoVanillaUnitTypes.alephMech;
            size = 3;
            health = 1000;
            armor = 6;
            polyColor = Pal.bulletYellowBack;
            polyRadius = 11f;
            polySides = 360;
            polyStroke = 1.2f;
            unitBuildTime = 60f * 4f;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered

            itemCapacity = 1;
            researchCost = with(Items.copper, 1000, Items.silicon, 400, Items.graphite, 500);
        }};
        tauPad = new UnitCargoLoader("tau-pad"){{
            requirements(Category.effect, with(Items.silicon, 200, Items.copper, 400, Items.titanium, 200));
            unitType = ExoVanillaUnitTypes.tauMech;
            size = 3;
            health = 1000;
            armor = 6;
            polyColor = Pal.techBlue;
            polyRadius = 11f;
            polySides = 360;
            polyStroke = 1.2f;
            unitBuildTime = 60f * 4f;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered

            itemCapacity = 1;
            researchCost = with(Items.copper, 1000, Items.silicon, 400, Items.graphite, 500);
        }};
        tridentPad = new UnitCargoLoader("trident-pad"){{
            requirements(Category.effect, with(Items.silicon, 200, Items.copper, 400, Items.titanium, 200));
            unitType = ExoVanillaUnitTypes.tridentShip;
            size = 3;
            health = 1000;
            armor = 6;
            polyColor = Pal.heal;
            polyRadius = 11f;
            polySides = 360;
            polyStroke = 1.2f;
            unitBuildTime = 60f * 4f;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered

            itemCapacity = 1;
            researchCost = with(Items.copper, 1000, Items.silicon, 400, Items.graphite, 500);
        }};

        omegaPad = new UnitCargoLoader("omega-pad"){{
            requirements(Category.effect, with(Items.silicon, 100, Items.copper, 100, Items.graphite, 50));
            unitType = ExoVanillaUnitTypes.legionMech;
            size = 7;
            health = 2500;
            armor = 10;
            polyColor = Pal.meltdownHit;
            polyRadius = 15f;
            polySides = 360;
            polyStroke = 1.2f;
            unitBuildTime = 60f * 4f;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered

            itemCapacity = 1;
            researchCost = with(Items.copper, 1000, Items.silicon, 400, Items.graphite, 500);
        }};
        exudePad = new UnitCargoLoader("exude-pad"){{
            requirements(Category.effect, with(Items.silicon, 100, Items.copper, 100, Items.graphite, 50));
            unitType = ExoVanillaUnitTypes.exudeShip;
            size = 7;
            health = 2500;
            armor = 10;
            polyColor = Pal.meltdownHit;
            polyRadius = 18f;
            polySides = 360;
            polyStroke = 1.2f;
            unitBuildTime = 60f * 4f;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered

            itemCapacity = 1;
            researchCost = with(Items.copper, 1000, Items.silicon, 400, Items.graphite, 500);
        }};

        glaivePad = new UnitCargoLoader("glaive-pad"){{
            requirements(Category.effect, with(Items.silicon, 100, Items.copper, 100, Items.graphite, 50));
            unitType = UnitTypes.evoke;
            size = 4;
            health = 2500;
            armor = 10;
            polyColor = Pal.sapBullet;
            polyRadius = 15f;
            polySides = 360;
            polyStroke = 1.2f;
            unitBuildTime = 60f * 4f;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered

            itemCapacity = 1;
            researchCost = with(Items.copper, 1000, Items.silicon, 400, Items.graphite, 500);
        }};
        javalinPad = new UnitCargoLoader("javalin-pad"){{
            requirements(Category.effect, with(Items.silicon, 200, Items.beryllium, 400, Items.tungsten, 200));
            unitType = ExoVanillaUnitTypes.directorShip;
            size = 4;
            health = 2500;
            armor = 10;
            polyColor = Pal.techBlue;
            polyRadius = 15f;
            polySides = 360;
            polyStroke = 1.2f;
            unitBuildTime = 60f * 4f;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered

            itemCapacity = 1;
            researchCost = with(Items.copper, 1000, Items.silicon, 400, Items.graphite, 500);
        }};
        deltaPad = new UnitCargoLoader("delta-pad"){{
            requirements(Category.effect, with(Items.silicon, 200, Items.copper, 400, Items.titanium, 200));
            unitType = ExoVanillaUnitTypes.suppresserMech;
            size = 4;
            health = 2500;
            armor = 10;
            polyColor = Pal.surge;
            polyRadius = 15f;
            polySides = 360;
            polyStroke = 1.2f;
            unitBuildTime = 60f * 4f;
            consumePower(8f / 60f);

            //intentionally set absurdly high to make this block not overpowered

            itemCapacity = 1;
            researchCost = with(Items.copper, 1000, Items.silicon, 400, Items.graphite, 500);
        }};

        //serpul
        pine = new ItemTurret("pine-missile"){{
            requirements(Category.turret, with(Items.copper, 45, Items.lead, 45));
            ammo(
                    Items.copper, new BasicBulletType(0f, 0) {{
                        shootEffect = Fx.shootSmall;
                        smokeEffect = Fx.shootSmallSmoke;
                        spawnUnit = new MissileUnitType("missile-pine") {{
                            speed = 2.6f;
                            maxRange = 16f;
                            lifetime = 60f;
                            drawCell = false;
                            outlineColor = Pal.darkOutline;
                            engineColor = trailColor = Pal.lightishOrange;
                            engineSize = 1.4f;
                            engineOffset = 4f;
                            rotateSpeed = 6.45f;
                            trailLength = 3;
                            lowAltitude = true;

                            deathSound = Sounds.explosion;
                            targetAir = true;
                            health = 210;
                            weapons.add(new Weapon() {{
                                shootCone = 360f;
                                mirror = false;
                                reload = 1f;
                                deathExplosionEffect = Fx.fireHit;
                                shootOnDeath = true;

                                shake = 1f;
                                bullet = new ExoExplosionBulletType() {{
                                    hitColor = Pal.lightishOrange;
                                    shootEffect = new MultiEffect(Fx.hitBulletBig, Fx.smokeCloud, new WaveEffect() {{
                                        lifetime = 10f;
                                        strokeFrom = 2f;
                                        sizeTo = 30f;
                                    }});
                                    addDamageMultiplier(
                                            explosive, 1f
                                    );
                                    collidesAir = true;
                                    splashDamage = 12;
                                    splashDamageRadius = 10;
                                    buildingDamageMultiplier = 0.3f;

                                    ammoMultiplier = 1f;
                                }};
                            }});
                        }};
                    }}
            );
            recoil = 1f;
            reload = 100f;
            range = 280;
            shootCone = 15f;
            ammoPerShot = 5;
            shootSound = Sounds.shootMissile;
            size = 1;
            ammoUseEffect = Fx.casing1;
            health = 250;
            rotateSpeed = 5f;
            coolant = consumeCoolant(0.1f);
            researchCostMultiplier = 0.05f;
            drawer = new DrawTurret() {{
                parts.addAll(
                        new RegionPart("-missile"){{
                            progress = PartProgress.reload.curve(Interp.pow2In);
                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;
                        }}
                );
            }};
        }};
        ignition = new ItemTurret("ignition"){{
            requirements(Category.turret, with(Items.copper, 25, Items.lead, 65));
            recoil = 1f;
            reload = 30f;
            float brange = range + 10f;
            range = 60;
            shootCone = 15f;
            cooldownTime = 60;
            ammoPerShot = 1;
            shootSound = Sounds.shootFuse;
            size = 1;
            ammoUseEffect = Fx.casing1;
            health = 250;
            rotateSpeed = 5f;
            coolant = consumeCoolant(0.1f);
            shoot = new ShootSpread(2, 20f);

            shootCone = 30;
            researchCostMultiplier = 0.05f;
            ammo(
                    Items.copper, new ExoShrapnelBulletType(){{
                        length = brange;
                        addDamageMultiplier(
                                ExoDamageTypes.pierce, 1f
                        );
                        damage = 12f;
                        ammoMultiplier = 4f;
                        serrations = 4;
                        width = 17f;
                        hitEffect = ExoFx.hitMeltColor;
                        fromColor = ExoPal.copperFront;
                        toColor = ExoPal.copperBack;
                    }},
                    Items.lead, new ExoShrapnelBulletType(){{
                        length = brange;
                        addDamageMultiplier(
                                ExoDamageTypes.pierce, 1f
                        );
                        damage = 8f;
                        ammoMultiplier = 4f;
                        serrations = 2;
                        width = 17f;
                        hitEffect = ExoFx.hitMeltColor;
                        fromColor = ExoPal.leadFront;
                        toColor = ExoPal.leadBack;
                        reloadMultiplier = 1.5f;
                    }}
            );
        }};
        guard = new PowerTurret("guardTurret"){{
            requirements(Category.turret, with(Items.copper, 100, Items.lead, 50, Items.silicon, 50, Items.graphite, 60));
            range = 160f;

            shoot.firstShotDelay = 40f;

            recoil = 2f;
            reload = 90f;
            shake = 2f;
            shootY = 6;
            shootEffect = Fx.lancerLaserShoot;
            smokeEffect = ExoShootFx.neutronShoot;
            heatColor = Color.red;
            size = 2;
            scaledHealth = 280;
            targetAir = false;
            moveWhileCharging = false;
            accurateDelay = false;
            shootSound = Sounds.shootLancer;
            chargeSound = Sounds.chargeLancer;
            coolant = consumeCoolant(0.2f);

            consumePower(6f);

            shootType = new ArrowBulletType(8f, 85) {{
                chargeEffect = new MultiEffect(Fx.lancerLaserCharge, Fx.lancerLaserChargeBegin);
                backColor = hitColor = trailColor = Pal.lancerLaser;
                status = StatusEffects.shocked;
                statusDuration = 50;
                frontColor = Color.white;
                addDamageMultiplier(
                        energy, 1f
                );
                pierceArmor = true;
                pierce = true;
                knockback = 60;
                impact = true;
                pierceCap = 1;
                trailWidth = 4f;
                trailLength = 6;
                width = 6;
                height = 15;
                shrinkX = shrinkY = 0;
                shieldDamageMultiplier = 1.25f;
                lifetime = 20.1f;
                hitEffect = despawnEffect = new MultiEffect(Fx.circleColorSpark);
            }};
        }};
        comet = new PowerTurret("comet"){{
            requirements(Category.turret, with(Items.copper, 100, Items.silicon, 100, Items.graphite, 60));
            range = 200f;

            shoot.firstShotDelay = 45f;

            recoil = 2f;
            reload = 75f;
            shake = 2f;
            shootEffect = Fx.lancerLaserShoot;
            smokeEffect = Fx.none;
            heatColor = Color.red;
            size = 2;
            scaledHealth = 280;
            targetAir = false;
            moveWhileCharging = false;
            accurateDelay = false;
            shootSound = Sounds.shootLancer;
            coolant = consumeCoolant(0.2f);

            consumePower(6f);

            shootType = new ArtilleryBulletType(3f, 45) {{
                chargeEffect = new MultiEffect(Fx.lancerLaserCharge, Fx.lancerLaserChargeBegin);
                backColor = hitColor = trailColor = Pal.lancerLaser;
                sprite = "circle-bullet";
                frontColor = Color.white;
                trailWidth = 2f;
                trailLength = 6;
                trailChance = 1;
                width = height = 9;
                shrinkX = shrinkY = 0;
                homingRange = 100;
                homingPower = 0.1f;
                splashDamageRadius = 20;
                splashDamage = 20;
                lifetime = 70;
                hitEffect = despawnEffect = new MultiEffect(Fx.producesmoke, Fx.hitLaser);
            }};
        }};
        enforcer = new PowerTurret("enforcer"){{
            requirements(Category.turret, with(Items.lead, 900, Items.silicon, 300, Items.surgeAlloy, 250, Items.plastanium, 175, Items.thorium, 250));
            reload = 100f;
            recoilTime = reload * 2f;
            coolantMultiplier = 0.5f;
            ammoUseEffect = Fx.none;
            range = 280f;
            inaccuracy = 7f;
            recoil = 2f;
            shoot = new ShootPattern(){{
                shots = 5;
                shotDelay = 3;
            }};
            shake = 2f;
            size = 4;
            shootCone = 24f;
            shootSound = Sounds.shootSpectre;

            scaledHealth = 160;
            coolant = consumeCoolant(1f);

            consumePower(16f);

            shootType = new PointBulletType() {{
                smokeEffect = Fx.none;
                shootEffect = Fx.lancerLaserShoot;
                damage = 80;
                pierceArmor = true;
                hitSize = 4f;
                range = 280;
                speed = 280;
                buildingDamageMultiplier = 0.3f;
                scaledSplashDamage = true;
                lightningColor = hitColor = trailColor = Pal.lancerLaser;
                lightning = 5;
                lightningLength = 5;
                lightningLengthRand = 7;
                lightningDamage = 10;
                trailEffect = ExoFx.railTrail;
                trailWidth = 1f;
                trailLength = 4;
                despawnEffect = hitEffect =  new MultiEffect(ExoFx.empyreanStarHitSmall);
            }};
        }};

        javelin = new PowerTurret("javelin"){{
            requirements(Category.turret, with(Items.copper, 1200, Items.lead, 350, Items.graphite, 300, Items.surgeAlloy, 325, Items.silicon, 325));
            range = 235f;
            shoot.firstShotDelay = 40f;
            recoil = 0f;
            reload = 180f;
            shake = 2f;
            shootEffect = new MultiEffect(Fx.lancerLaserShoot, ExoFx.hitEmpColorSpark);
            smokeEffect = Fx.none;
            heatColor = Color.red;
            size = 4;
            cooldownTime = 160;
            recoilTime = 200;
            scaledHealth = 280;
            targetAir = false;
            moveWhileCharging = false;
            accurateDelay = false;
            chargeSound = Sounds.chargeLancer;
            shootSound = ExoSounds.heavyEnergyCannon;
            shootSoundVolume = 0.6f;
            coolant = consumeCoolant(0.5f);
            consumePower(24.0f);
            drawer = new DrawTurret(){{
                parts.addAll(
                        new RegionPart("-body"){{
                            progress = PartProgress.recoil.curve(Interp.slowFast);
                            moveY = -4.5f;
                            mirror = false;
                        }},
                        new RegionPart("-glow"){{
                            progress = PartProgress.heat;
                            colorTo = Pal.lancerLaser;
                            moveY = -4.5f;
                            color = Color.valueOf("000000");
                            blending = Blending.additive;
                            outline = mirror = false;
                        }}
                );
            }};

            shootType = new FancyLaserBulletType(){{
                colors = new Color[]{Pal.lancerLaser.cpy().a(0.4f), Pal.lancerLaser, Color.white};
                //TODO merge
                addDamageMultiplier(
                        energy, 1f
                );
                shootEffect = new MultiEffect(Fx.lancerLaserShoot,
                        new WrapEffect() {{
                            effect = ExoFx.hitEmpColorSpark;
                            color = Pal.lancerLaser;
                        }}
                );
                chargeEffect = new MultiEffect(Fx.lancerLaserCharge, Fx.lancerLaserChargeBegin);
                damage = 540;
                boltNum = 5;
                sideAngle = 45f;
                hitColor = Pal.lancerLaser;
                shootEffect = ExoFx.colorSparkShoot;
                buildingDamageMultiplier = 0.25f;
                hitEffect = ExoFx.coloredHitLarge;
                hitSize = 4;
                lifetime = 16f;
                drawSize = 400f;
                collidesAir = false;
                length = 240f;
                ammoMultiplier = 1f;
                pierceCap = 4;
            }};
        }};
        longinus = new PowerTurret("longinus"){{
            requirements(Category.turret, with(Items.copper, 1200, Items.lead, 350, Items.graphite, 300, Items.surgeAlloy, 325, Items.silicon, 325));
            range = 185f;
            recoil = 0f;
            reload = 320f;
            rotateSpeed = 0.8f;
            shake = 2f;
            shootEffect = new MultiEffect(ExoShootFx.HaborymShootColor,
                    new WrapEffect() {{
                        effect = ExoFx.hitEmpColorSpark;
                        color = ExoPal.empyreanIndigo;
                    }}
            );
            smokeEffect = Fx.none;
            heatColor = Color.red;
            size = 5;
            scaledHealth = 280;
            recoilTime = 300;
            cooldownTime = 380;
            targetAir = false;
            shootSound = ExoSounds.energyCannon;
            shootSoundVolume = 0.5f;
            coolant = consumeCoolant(0.6f);
            consumePower(42.0f);
            drawer = new DrawTurret(){{
                parts.addAll(
                        new RegionPart("-body"){{
                            progress = PartProgress.smoothReload.curve(Interp.slowFast);
                            moveY = -10.5f;
                            under = true;
                            mirror = false;
                        }}
                );
            }};

            shootType = new AcceleratingLaserBulletType(200f) {{
                lifetime = 80f;
                maxLength = 205;
                laserSpeed = 85f;
                pierceArmor = true;
                collidesAir = false;
                accel = 5;
                fadeInTime = 8f;
                fadeTime = 30f;
                oscOffset = 0.3f;
                width = 20f;
                collisionWidth = 10f;
                colors = new Color[]{ExoPal.empyreanIndigo.cpy().a(0.4f), ExoPal.empyreanIndigo, ExoPal.empyreanIndigoLight, Color.white};
                hitEffect = ExoFx.hitEmpColorSpark;
                hitColor = ExoPal.empyreanIndigo;
            }};
        }};

        warden = new PowerTurret("warden"){{
            requirements(Category.turret, with(Items.lead, 900, Items.silicon, 300, Items.surgeAlloy, 250, Items.plastanium, 175, Items.thorium, 250));
            range = 220f;
            recoil = 3f;
            reload = 160f;
            shake = 2f;
            shootEffect = new MultiEffect(Fx.lancerLaserShoot, Fx.shootBig);
            smokeEffect = ExoShootFx.neutronShoot;
            heatColor = Color.red;
            size = 4;
            shootY = 5;
            scaledHealth = 160;
            inaccuracy = 3;
            targetAir = false;
            moveWhileCharging = false;
            accurateDelay = false;
            shootSound = Sounds.shootPulsar;
            coolant = consumeCoolant(1f);
            shoot = new ShootPattern(){{
                shots = 3;
                firstShotDelay = 40f;
                shotDelay = 10;
            }};

            consumePower(18f);

            shootType = new RicochetBulletType(5f, 185) {{
                chargeEffect = new MultiEffect(ExoChargeFx.energyLaserCharge, ExoChargeFx.energyLaserChargeBegin);
                backColor = lightningColor = hitColor = trailColor = Pal.lancerLaser;
                sprite = "large-orb";
                addDamageMultiplier(
                        energy, 1f,
                        kinetic, 0.2f
                );
                maxJumps = 2;
                jumpRange = 90;
                lightning = 5;
                lightningLength = 5;
                lightningLengthRand = 7;
                lightningDamage = 10;
                buildingDamageMultiplier = 0.25f;
                status = StatusEffects.shocked;
                statusDuration = 50;
                frontColor = Color.white;
                knockback = 20;
                trailWidth = 2f;
                trailLength = 6;
                width = height = 16;
                shrinkX = shrinkY = 0;
                shieldDamageMultiplier = 1.25f;
                lifetime = 50;
                hitEffect = despawnEffect = new MultiEffect(Fx.hitLancer, ExoFx.hitEmpColorSpark);
            }};
        }};
        indurance = new PowerTurret("thermic-blaster"){{
            requirements(Category.turret, with(Items.silicon, 400, Items.surgeAlloy, 250, Items.titanium, 475, Items.thorium, 350));
            range = 180f;

            shoot = new ShootAlternate(){{
                shots = 1;
                barrels = 2;
                spread = 11;
            }};
            shootY = 14;
            recoil = 2f;
            reload = 8f;
            shake = 1.5f;
            cooldownTime = 80;
            shootEffect = new MultiEffect(Fx.shootBigColor, ExoShootFx.colorSparkShootSmall);
            heatColor = Color.red;
            size = 4;
            recoils = 2;
            scaledHealth = 160;
            shootSound = Sounds.shootLancer;
            coolant = consumeCoolant(1f);

            consumePower(18f);
            drawer = new DrawTurret(){{
                for(int i = 0; i < 2; i++){
                    int f = i;
                    parts.add(new RegionPart("-barrel-" + (i == 0 ? "r" : "l")){{
                        progress = heatProgress = PartProgress.recoil;
                        recoilIndex = f;

                        moveY = 0f;
                    }});
                }
                new RegionPart("-glow"){{
                    progress = PartProgress.warmup;
                    colorTo = Color.red;
                    moveY = 0f;
                    color = Color.valueOf("000000");
                    blending = Blending.additive;
                    outline = mirror = false;
                }};
            }};
            shootType = new ExoBasicBulletType(18.5f, 45){{
                addDamageMultiplier(
                        thermal, 1f
                );
                pierceCap = 3;
                pierce = pierceArmor = true;
                width = 11;
                height = 17;
                shrinkY = 0.3f;
                sprite = "exogenesis-plasma";
                trailWidth = 2f;
                trailLength = 4;
                velocityRnd = 0.11f;
                smokeEffect = Fx.shootSmokeDisperse;
                frontColor = Pal.lighterOrange;
                lightColor = Color.orange;
                lightOpacity = 0.7f;
                backColor = trailColor = hitColor = Pal.meltdownHit;
                lifetime = 12f;

                hitEffect = despawnEffect = Fx.hitBulletColor;
                fragBullet = new ExoBasicBulletType(8.5f, 15){{
                    addDamageMultiplier(
                            thermal, 1f
                    );
                    pierceCap = 1;
                    pierce = pierceArmor = true;
                    width = 5;
                    height = 10;
                    shrinkY = 0.3f;
                    sprite = "exogenesis-plasma";
                    trailWidth = 2f;
                    trailLength = 4;
                    smokeEffect = Fx.shootSmokeDisperse;
                    mixColorTo = Pal.slagOrange;
                    mixColorFrom = Pal.lightFlame;
                    frontColor = Pal.lighterOrange;
                    lightOpacity = 0.7f;
                    backColor = trailColor = hitColor = Pal.meltdownHit;
                    lifetime = 14f;

                    hitEffect = despawnEffect = Fx.hitBulletColor;
                }};
                fragBullets = 5;
                fragRandomSpread = 5;
                fragVelocityMin = 0.75f;
                fragVelocityMax = 1.2f;
                fragLifeMax = 1.1f;
            }};
        }};
        weld = new ItemTurret("weld"){{
            requirements(Category.turret, with(ExoItems.osmium, 345, Items.graphite, 400, Items.surgeAlloy, 350, ExoItems.voltriumAlloy, 175, Items.thorium, 250));

            reload = 55f;
            shake = 4f;
            range = 160f;
            maxAmmo = 100;
            recoil = 5f;
            shootY = 10;

            shoot = new ShootSpread(5, 20f);

            shootCone = 45;
            size = 5;
            envEnabled |= Env.space;

            scaledHealth = 220;
            shootSound = Sounds.shootFuse;
            coolant = consumeCoolant(1f);

            float brange = range + 10f;

            ammo(
                    Items.titanium, new ExoShrapnelBulletType(){{
                        length = brange;
                        damage = 136f;
                        hitLarge = true;
                        addDamageMultiplier(
                                ExoDamageTypes.pierce, 1f
                        );
                        ammoMultiplier = 5f;
                        serrationWidth = 9;
                        serrationSpacing = 14;
                        serrationFadeOffset = 0.1f;
                        serrations = 8;
                        width = 30f;
                        reloadMultiplier = 1.3f;
                        smokeEffect = Fx.none;
                        hitColor = Pal.lancerLaser;
                        shootEffect = new MultiEffect(ExoShootFx.weldSpark);
                    }},
                    Items.thorium, new ExoShrapnelBulletType(){{
                        length = brange;
                        damage = 185f;
                        pierceArmor = true;
                        addDamageMultiplier(
                                ExoDamageTypes.radiation, 0.5f,
                                ExoDamageTypes.pierce, 1f

                        );
                        ammoMultiplier = 6f;
                        serrationWidth = 9;
                        serrationSpacing = 14;
                        serrationFadeOffset = 0.1f;
                        serrations = 8;
                        width = 30f;
                        smokeEffect = Fx.none;
                        toColor = hitColor = Pal.thoriumPink;
                        shootEffect = new MultiEffect(ExoShootFx.weldSpark);
                    }},
                    Items.plastanium, new ExoShrapnelBulletType(){{
                        rangeOverride = 100;
                        length = 120;
                        damage = 145f;
                        addDamageMultiplier(
                                ExoDamageTypes.explosive, 0.5f,
                                ExoDamageTypes.pierce, 1f

                        );
                        pierceCap = 3;
                        reloadMultiplier = 4f;
                        ammoMultiplier = 3f;
                        serrationWidth = 9;
                        serrationSpacing = 14;
                        serrationFadeOffset = 0.1f;
                        serrations = 8;
                        width = 30f;
                        fromColor = Pal.plastaniumFront;
                        toColor = hitColor = Pal.plastaniumBack;
                        smokeEffect = Fx.none;
                        shootEffect = new MultiEffect(ExoShootFx.weldSpark);
                    }},
                    Items.surgeAlloy, new ExoShrapnelBulletType(){{
                        length = brange;
                        lightning = 2;
                        lightningLength = 10;
                        lightningLengthRand = 14;
                        lightningCone = 50;
                        lightningDamage = 40;
                        addDamageMultiplier(
                                ExoDamageTypes.energy, 0.5f,
                                ExoDamageTypes.pierce, 1f


                        );
                        status = StatusEffects.shocked;
                        statusDuration = 50;
                        damage = 205f;
                        ammoMultiplier = 7f;
                        serrationWidth = 9;
                        serrationSpacing = 14;
                        serrationFadeOffset = 0.1f;
                        serrations = 8;
                        width = 35f;
                        serrationLenScl = 15f;
                        smokeEffect = Fx.none;
                        fromColor = Pal.surgeAmmoFront;
                        toColor = hitColor = lightningColor = Pal.surgeAmmoBack;
                        shootEffect = new MultiEffect(ExoShootFx.weldSpark);
                    }},
                    ExoItems.quantumCrytsal, new ExoShrapnelBulletType(){{
                        length = brange;
                        status = StatusEffects.slow;
                        statusDuration = 50;
                        damage = 155f;
                        addDamageMultiplier(
                                ExoDamageTypes.graviton, 0.5f,
                                ExoDamageTypes.pierce, 1f

                        );
                        ammoMultiplier = 7f;
                        serrationWidth = 12;
                        serrationSpacing = 14;
                        serrationFadeOffset = 0.1f;
                        serrations = 8;
                        lifesteal = 0.05f;
                        width = 35f;
                        serrationLenScl = 25f;
                        smokeEffect = Fx.none;
                        fromColor = ExoPal.indigoFront;
                        toColor = hitColor = lightningColor = ExoPal.indigoBack;
                        shootEffect = new MultiEffect(ExoShootFx.weldSpark);
                    }}
            );
        }};
        phantom = new SpeedupTurret("phantom"){{
            requirements(Category.turret, with(ExoItems.osmium, 345, Items.graphite, 400, Items.surgeAlloy, 350, ExoItems.voltriumAlloy, 175, Items.thorium, 250));
            shootY = 17.5f;
            shoot = new ShootAlternate(){{
                shots = 1;
                barrels = 6;
                spread = 4;
            }};

            recoils = 2;
            consumePower(20f);

            shootType = new ExoBasicBulletType(8.5f, 95){{
                addDamageMultiplier(
                        ExoDamageTypes.kinetic, 1f,
                        ExoDamageTypes.energy, 0.25f
                );
                width = 14;
                height = 22;
                shrinkY = 0.3f;
                parts.addAll(
                        new FlarePart(){{
                            progress = PartProgress.life;
                            color1 = ExoPal.voltriumBack;
                            sides = 2;
                            radius = 32;
                            radiusTo = 32;
                            stroke = 1.5f;
                        }}
                );
                backSprite = "large-bomb-back";
                sprite = "mine-bullet";
                trailWidth = 2f;
                trailLength = 4;
                velocityRnd = 0.11f;
                shootEffect = Fx.shootBigColor;
                smokeEffect = Fx.shootSmokeDisperse;
                frontColor = ExoPal.voltriumFront;
                backColor = trailColor = hitColor = ExoPal.voltriumBack;
                lifetime = 34f;

                hitEffect = despawnEffect = Fx.hitBulletColor;
            }};
            maxSpeedupScl = 24f;
            speedupPerShoot = 0.3f;
            inaccuracyUp = 0.3f;
            overheatTime = 600f;
            reload = 70f;
            range = 280f;
            size = 5;
            recoil = 1.5f;
            recoilTime = 10;
            rotateSpeed = 5f;
            inaccuracy = 3f;
            shootCone = 30f;
            shootSound = Sounds.shootElude;
            coolant = consumeCoolant(1f);

            scaledHealth = 145;
        }};
        supercritical = new PowerTurret("supercritical"){{
            requirements(Category.turret, with(Items.copper, 1200, Items.lead, 550, Items.graphite, 300, Items.surgeAlloy, 525, ExoItems.voltriumAlloy, 300, Items.silicon, 525));
            shootCone = 10f;
            recoil = 0f;
            size = 5;
            shake = 2f;
            range = 300f;
            reload = 150f;
            shootY = 17;
            rotateSpeed = 5f;;
            shootSound = ExoSounds.energyShoot2;
            chargeSound = Sounds.chargeVela;
            shootEffect = new MultiEffect(
                    new Effect(10, e -> {
                        color(ExoPal.cronusRedlight, ExoPal.cronusRed, e.fin());
                        float w = 1.2f + 7 * e.fout();

                        Drawf.tri(e.x, e.y, w, 45f * e.fout(), e.rotation);
                        color(ExoPal.cronusRedlight, ExoPal.cronusRed, e.fin());

                        for(int i : Mathf.signs){
                            Drawf.tri(e.x, e.y, w * 0.9f, 18f * e.fout(), e.rotation + i * 90f);
                        }

                        Drawf.tri(e.x, e.y, w, 4f * e.fout(), e.rotation + 180f);
                    }),
                    Fx.shootBigColor,
                    ExoFx.hitEmpColorSpark
            );
            envEnabled |= Env.space;
            moveWhileCharging = false;
            accurateDelay = false;
            shoot.firstShotDelay = 60f;

            drawer = new DrawTurret(){{
                    parts.addAll(
                            new RegionPart("-bodyside"){{
                                progress = PartProgress.warmup.curve(Interp.slowFast);
                                moveX = 1f;
                                y = 0;
                                moves.add(new PartMove(PartProgress.recoil, 1f, -2f, 0f));
                                mirror = true;
                            }},
                            new RegionPart("-body"){{
                                progress = PartProgress.charge.curve(Interp.slowFast);
                                moves.add(new PartMove(PartProgress.recoil, 0, -5.5f, 0f));
                                moveY = -5.5f;
                                y = 0;
                                under = true;
                                mirror = false;
                            }});
                }};
            scaledHealth = 200;
            coolant = consumeCoolant(0.5f);
            consumePower(17f);

            shootType = new DecayBulletType(3.5f, 424f){{
                drag = 0.006f;
                lifetime = 88f;

                chargeEffect = new MultiEffect(ExoChargeFx.superCriticalCharge, ExoChargeFx.superCriticalChargeBegin);
                addDamageMultiplier(
                        thermal, 0.8f,
                        energy, 0.2f

                );
                backRadius = 10f;
                frontRadius = 6.75f;
                sprite = "circle-bullet";
                hittable = absorbable = collides = false;
                backColor = trailColor = hitColor = lightColor = ExoPal.cronusRed;
                minInterval = 1.75f;
                maxInterval = 3.75f;
                shootEffect = smokeEffect = Fx.none;
                hitEffect = Fx.colorSparkBig;
                despawnEffect = new MultiEffect(ExoHitFx.lightHitLarge, ExoFx.hitEmpColorSpark, Fx.flakExplosion);
                frontColor = ExoPal.cronusRedlight;
                decayEffect = ExoFx.decayEffectLong;
                height = 18f;
                width = 12f;
                decayBullet = new ExoBasicBulletType(4.8f, 84f){{
                        drag = 0.04f;
                        lifetime = 18f;
                        weaveMag = 2f;
                        weaveScale = 3;
                        addDamageMultiplier(
                                thermal, 0.8f,
                                energy, 0.2f

                        );
                        sprite = "circle-bullet";
                        pierce = true;
                        pierceCap = 1;
                        height = width = 11f;
                        backColor = trailColor = hitColor = lightColor = ExoPal.cronusRed;
                        hitEffect = Fx.hitLancer;
                        despawnEffect = ExoHitFx.decayHitEffect;
                        frontColor = ExoPal.cronusRedlight;
                        hittable = false;
                    }
                    @Override
                    public void draw(Bullet b){
                        Draw.color(backColor);
                        Fill.circle(b.x, b.y, 2.5f + (b.fout() * 3f));
                        Draw.color(frontColor);
                        Fill.circle(b.x, b.y, 1.75f + (b.fout() * 2.75f));
                    }
                    @Override
                    public void update(Bullet b){
                        super.update(b);
                        if(Mathf.chance(0.8f)){
                            ExoFx.decayEffect.at(b, b.rotation() + 180f);
                        }
                    }
                };
                fragBullet = new ExoBasicBulletType(4.8f, 84f){{
                    drag = 0.04f;
                    lifetime = 18f;
                    weaveMag = 3.5f;
                    weaveScale = 3;
                    addDamageMultiplier(
                            thermal, 0.8f,
                            energy, 0.2f

                    );
                    sprite = "circle-bullet";
                    pierce = true;
                    pierceCap = 1;
                    height = width = 11f;
                    backColor = trailColor = hitColor = lightColor = ExoPal.cronusRed;
                    hitEffect = Fx.hitLancer;
                    despawnEffect = ExoHitFx.decayHitEffect;
                    frontColor = ExoPal.cronusRedlight;
                    hittable = false;
                }
                    @Override
                    public void draw(Bullet b){
                        Draw.color(backColor);
                        Fill.circle(b.x, b.y, 2.5f + (b.fout() * 3f));
                        Draw.color(frontColor);
                        Fill.circle(b.x, b.y, 1.75f + (b.fout() * 2.75f));
                    }
                    @Override
                    public void update(Bullet b){
                        super.update(b);
                        if(Mathf.chance(0.8f)){
                            ExoFx.decayEffect.at(b, b.rotation() + 180f);
                        }
                    }
                };
                fragBullets = 12;
                fragVelocityMin = 0.75f;
                fragVelocityMax = 1.25f;
                fragLifeMin = 1.2f;
                fragLifeMax = 1.3f;
            }};
        }};
        dread = new ItemTurret("dread"){{
            requirements(Category.turret, with(ExoItems.osmium, 345, Items.graphite, 400, Items.surgeAlloy, 350, ExoItems.voltriumAlloy, 175, Items.thorium, 250));
            shootY = 0f;
            recoils = 3;
            shoot = new ShootBarrel() {{
                shots = 3;
                barrels = new float[]{
                        -13f, 27.5f, 0f,
                        0f, 22.5f, 0f,
                        13f, 27.5f, 0f,
                };
            }};
            drawer = new DrawTurret(){{
                parts.addAll(
                        new RegionPart("-barrel-side"){{
                            progress = PartProgress.warmup.delay(0.15f);
                            moves.add(new PartMove(PartProgress.recoil, 0f, -5f, 0f));
                            moveX = 4.5f;
                            under = true;
                            mirror = true;
                        }},
                        new RegionPart("-barrel-top"){{
                            progress = PartProgress.warmup;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -4f, 0f));
                            moveY = -4.5f;
                            mirror = false;
                        }},
                        new RegionPart("-barrel-wing"){{
                            progress = PartProgress.warmup;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            moveX = -2.5f;
                            moveY = 2;
                            under = true;
                            mirror = true;
                        }}
                );
            }};
            shootWarmupSpeed = 0.095f;
            minWarmup = 0.85f;
            reload = 200f;
            maxAmmo = 40;
            ammoPerShot = 5;
            float brange = range = 400f;
            minRange = 150;
            drawMinRange = true;
            size = 8;
            recoil = 3.5f;
            rotateSpeed = 3f;
            shootCone = 25f;
            ammoUseEffect = ExoFx.casingLarge;
            shootSound = Sounds.shootForeshadow;
            coolant = consumeCoolant(1f);
            scaledHealth = 145;
            ammo(
                    ExoItems.voltriumAlloy, new RailBulletType(){{
                        length = brange;
//                        addDamageMultiplier(
//                                energy, 0.5f,
//                                kinetic, 0.5f
//                        );
                        damage = 1000f;
                        pointEffectSpace = 30f;
                        hitColor = ExoPal.voltriumBack;
                        hitEffect = ExoFx.ColorRailHit;
                        shootEffect = new MultiEffect(
                                ExoFx.instShootExo,
                                ExoFx.shootGiant
                        );
                        pierceDamageFactor = 0.8f;
                        smokeEffect = Fx.colorSpark;
                        endEffect = new Effect(14f, e -> {
                            color(ExoPal.voltriumFront, ExoPal.voltriumBack, e.fin());
                            Drawf.tri(e.x, e.y, e.fout() * 7.5f, 10f, e.rotation);
                        });
                        lineEffect = new Effect(20f, e -> {
                            if(!(e.data instanceof Vec2 v)) return;

                            color(ExoPal.voltriumFront, ExoPal.voltriumBack, e.fin());
                            stroke(e.fout() * 0.9f + 0.6f);

                            Fx.rand.setSeed(e.id);
                            for(int i = 0; i < 7; i++){
                                Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                                Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                            }

                            e.scaled(14f, b -> {
                                stroke(b.fout() * 7.5f);
                                color(ExoPal.voltriumFront, ExoPal.voltriumBack, e.fin());
                                Lines.line(e.x, e.y, v.x, v.y);
                            });
                        });
                    }}
            );
        }};
        projectJupiter = new ItemTurret("project-jupiter"){{
            requirements(Category.turret, with(ExoItems.osmium, 345, Items.graphite, 400, Items.surgeAlloy, 350, ExoItems.voltriumAlloy, 175, Items.thorium, 250));
            ammo(
                    Items.copper, new ExoBasicBulletType(16f, 30){{
                        addDamageMultiplier(
                                kinetic, 1f
                        );
                        collidesTiles = false;
                        sprite = "exogenesis-gauss-bullet";
                        width = 25;
                        height = 30;
                        ammoPerShot = 5;
                        reloadMultiplier = 8;
                        shootEffect = new MultiEffect(ExoFx.polarisShoot, new Effect(7, e -> {
                            color(e.color);
                            float w = 1.2f + 4 * e.fout();

                            for(int i : Mathf.signs){
                                Drawf.tri(e.x, e.y, w * 1.3f, 18f * e.fout(), e.rotation + i * 90f);
                            }

                            Drawf.tri(e.x, e.y, w, 4f * e.fout(), e.rotation + 180f);
                        }));
                        smokeEffect = new Effect(30,e->{
                            Draw.z(Layer.effect);
                            Draw.color(e.color,e.fout());
                            Tmp.v1.trns(e.rotation, e.fin()*20f);
                            Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y , 1.1f*e.fin()+0.1f, 16,27, e.rotation);
                            Lines.stroke(4f*e.fout());
                        });
                        hitEffect = Fx.flakExplosionBig;
                        fragLifeMin = 0.8f;
                        fragBullets = 23;
                        fragRandomSpread = 35f;
                        fragVelocityMin = 0.7f;
                        fragBullet = new ExoBasicBulletType(9f, 12){{
                            addDamageMultiplier(
                                    kinetic, 1f
                            );

                            width = 5f;
                            height = 12f;
                            shrinkY = 1f;
                            trailWidth = 2;
                            trailLength = 10;
                            fragBullets = 4;
                            collidesTiles = false;
                            backColor = hitColor = trailColor = Pal.bulletYellowBack;
                            frontColor = Pal.bulletYellow;
                            mixColorFrom = new Color(1f, 1f, 1f, 0f);
                            mixColorTo = new Color(1f, 1f, 1f, 0f);
                            lifetime = 20f;
                            despawnEffect = Fx.none;
                        }};
                        trailWidth = 2;
                        trailLength = 10;
                        fragBullets = 4;
                        collidesGround = true;
                        backColor = hitColor = trailColor = Pal.bulletYellowBack;
                        frontColor = Pal.bulletYellow;
                        mixColorFrom = new Color(1f, 1f, 1f, 0f);
                        mixColorTo = new Color(1f, 1f, 1f, 0f);
                        despawnEffect = Fx.hitBulletColor;
                    }},
                    Items.titanium, new ExoBasicBulletType(16f, 600){{
                        ammoMultiplier = 2f;
                        addDamageMultiplier(
                                kinetic, 0.5f,
                                ExoDamageTypes.pierce, 0.5f
                        );
                        pierceArmor = true;
                        pierceCap = 2;
                        pierce = true;
                        collidesTiles = false;
                        shootEffect = new MultiEffect(ExoFx.polarisShoot, new Effect(13, e -> {
                            color(e.color);
                            float w = 1.2f + 7 * e.fout();

                            Drawf.tri(e.x, e.y, w, 45f * e.fout(), e.rotation);
                            color(e.color);

                            for(int i : Mathf.signs){
                                Drawf.tri(e.x, e.y, w * 3.3f, 18f * e.fout(), e.rotation + i * 90f);
                            }

                            Drawf.tri(e.x, e.y, w, 4f * e.fout(), e.rotation + 180f);
                        }));
                        smokeEffect = new Effect(30,e->{
                            Draw.z(Layer.effect);
                            Draw.color(e.color,e.fout());
                            Tmp.v1.trns(e.rotation, e.fin()*20f);
                            Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y , 1.1f*e.fin()+0.1f, 16,27, e.rotation);
                            Lines.stroke(4f*e.fout());
                        });
                        sprite = "exogenesis-gauss-bullet";
                        width = 25;
                        height = 30;
                        hitEffect = Fx.flakExplosionBig;
                        fragLifeMin = 0.8f;
                        fragBullets = 3;
                        fragRandomSpread = 20f;
                        fragVelocityMin = 0.7f;
                        fragBullet = new BasicBulletType(3f, 12, "bullet"){{
                            width = 5f;
                            height = 12f;
                            shrinkY = 1f;
                            trailWidth = 2;
                            trailLength = 10;
                            fragBullets = 4;
                            collidesTiles = false;
                            frontColor = Color.white;
                            backColor = trailColor = hitColor = Pal.lancerLaser;
                            lifetime = 20f;
                            despawnEffect = Fx.none;
                        }};
                        trailWidth = 2;
                        trailLength = 10;
                        fragBullets = 4;
                        collidesGround = true;
                        frontColor = Color.white;
                        backColor = trailColor = hitColor = Pal.lancerLaser;
                        despawnEffect = Fx.hitBulletColor;
                    }},
                    Items.thorium, new ExoBasicBulletType(16f, 1500){{
                        ammoMultiplier = 2f;
                        reloadMultiplier = 0.6f;
                        addDamageMultiplier(
                                kinetic, 0.8f,
                                ExoDamageTypes.pierce, 0.2f
                        );
                        pierceArmor = true;
                        collidesTiles = false;
                        shootEffect = new MultiEffect(ExoFx.polarisShoot, new Effect(13, e -> {
                            color(e.color);
                            float w = 1.2f + 7 * e.fout();

                            Drawf.tri(e.x, e.y, w, 45f * e.fout(), e.rotation);
                            color(e.color);

                            for(int i : Mathf.signs){
                                Drawf.tri(e.x, e.y, w * 3.3f, 18f * e.fout(), e.rotation + i * 90f);
                            }

                            Drawf.tri(e.x, e.y, w, 4f * e.fout(), e.rotation + 180f);
                        }));
                        smokeEffect = new Effect(30,e->{
                            Draw.z(Layer.effect);
                            Draw.color(e.color,e.fout());
                            Tmp.v1.trns(e.rotation, e.fin()*20f);
                            Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y , 1.1f*e.fin()+0.1f, 16,27, e.rotation);
                            Lines.stroke(4f*e.fout());
                        });
                        sprite = "exogenesis-gauss-bullet";
                        width = 25;
                        height = 30;
                        hitEffect = Fx.flakExplosionBig;
                        fragLifeMin = 0.8f;
                        fragBullets = 10;
                        fragRandomSpread = 20f;
                        fragVelocityMin = 0.7f;

                        fragBullet = new BasicBulletType(8.1f, 227f){{
                            lifetime = 8f;
                            width = 11f;
                            height = 14f;
                            hitSize = 7f;
                            ammoMultiplier = 1;
                            reloadMultiplier = 1f;
                            pierceCap = 2;
                            pierce = true;
                            pierceBuilding = true;
                            hitColor = backColor = trailColor = Color.valueOf("ab8ec5");
                            frontColor = Color.white;
                            trailWidth = 1.8f;
                            trailLength = 11;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                            buildingDamageMultiplier = 0.2f;
                        }};
                        collidesGround = true;
                        frontColor = Color.white;
                        backColor = hitColor = trailColor = Color.valueOf("ab8ec5");
                        despawnEffect = Fx.hitBulletColor;
                    }}
            );
            shootY = -13.75f;
            ammoPerShot = 20;
            cooldownTime = 300;
            targetBlocks = false;
            ammoUseEffect = ExoFx.casingLarge;
            shootWarmupSpeed = 0.095f;
            minWarmup = 0.85f;
            reload = 200f;
            range = 800f;
            minRange = 200;
            drawMinRange = true;
            size = 8;
            recoil = 9.5f;
            rotateSpeed = 0.75f;
            shootCone = 10f;
            shootSound = Sounds.shootConquer;
            coolant = consumeCoolant(1f);
            scaledHealth = 145;
        }};
        nexusCannon = new PowerTurret("nexus-cannon"){{
            requirements(Category.turret, with(ExoItems.osmium, 345, Items.graphite, 400, Items.surgeAlloy, 350, ExoItems.voltriumAlloy, 175, Items.thorium, 250));
            shootY = 15.5f;
            inaccuracy = 5;
            outlineColor = Color.valueOf("202020");
            shoot = new ShootPattern(){{
                shots = 6;
                shotDelay = 4.5f;
            }};
            consumePower(20f);
            drawer = new DrawTurret(){{
                parts.addAll(
                        new RegionPart("-underbody"){{
                            under = true;
                            mirror = false;
                        }},
                        new RegionPart("-sidebody"){{
                            progress = PartProgress.warmup.curve(Interp.pow4Out);
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            moves.add(new PartMove(PartProgress.warmup.delay(0.35f), 0f, -2f, 0f));
                            moveX = 2.5f;
                            mirror = under = true;
                        }},
                        new RegionPart("-barrel"){{
                            progress = PartProgress.recoil.curve(Interp.pow4Out);
                            moveY = -6.5f;
                            mirror = false;
                        }}
                );
            }};

            shootType = new ExoBasicBulletType(8.5f, 95){{
                addDamageMultiplier(
                        ExoDamageTypes.kinetic, 0.2f,
                        ExoDamageTypes.energy, 0.8f
                );

                width = 14;
                height = 28;
                shrinkY = 0f;

                parts.addAll(
                        new FlarePart(){{
                            progress = PartProgress.life;
                            color1 = Color.valueOf("5b81ff");
                            sides = 2;
                            radius = 32;
                            radiusTo = 32;
                            stroke = 1.5f;
                        }}
                );
                backSprite = "large-bomb-back";
                sprite = "mine-bullet";
                velocityRnd = 0.35f;
                homingRange = 70;
                homingPower = 0.01f;
                weaveScale = 2;
                weaveMag = 10;
                trailWidth = 3f;
                trailLength = 8;
                trailEffect = Fx.disperseTrail;
                trailInterval = 2f;
                trailRotation = true;
                shootEffect = Fx.shootBigColor;
                smokeEffect = ExoFx.hitEmpColorSpark;
                frontColor = Color.white;
                backColor = trailColor = hitColor = Color.valueOf("5b81ff");
                lifetime = 34f;
                fragBullet = new LaserBulletType(65f){{
                    colors = new Color[]{Color.valueOf("5b81ff"), Color.valueOf("9dbfff"), Color.white};
                    buildingDamageMultiplier = 0.25f;
                    width = 19f;
                    hitEffect = Fx.hitLancer;
                    sideAngle = 175f;
                    sideWidth = 1f;
                    sideLength = 40f;
                    lifetime = 22f;
                    drawSize = 400f;
                    length = 80f;
                    pierceCap = 2;
                    optimalLifeFract = 1f;
                }};
                fragSpread = fragRandomSpread = intervalRandomSpread = 0f;

                hitEffect = despawnEffect = new MultiEffect(ExoFx.coloredHitLarge, ExoFx.empyreanStarHitSmall);
            }};
            reload = 90f;
            range = 300f;
            size = 8;
            recoil = 0f;
            recoilTime = 50;
            rotateSpeed = 5f;
            inaccuracy = 1f;
            shootCone = 30f;
            shootSound = Sounds.shootReign;
            coolant = consumeCoolant(1f);

            scaledHealth = 145;
        }};

        fusionTorch = new ContinuousLiquidTurret("fusion-torch"){{
            requirements(Category.turret, with(Items.tungsten, 150, Items.silicon, 200, Items.oxide, 40, Items.beryllium, 400));
            flammabilityScale = 0;
            drawer = new DrawTurret("reinforced-"){{

                Color heatc = Color.valueOf("ff923f");
                heatColor = heatc;
                parts.addAll(
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = false;
                            progress = PartProgress.recoil;
                            y = 4.25f;
                            width = 8;
                            randomEffectRot = 10;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 2;
                                length = 130;
                                lifetime = 36;
                                sizeFrom = 5f;
                                sizeTo = 1.3f;
                                cone = 4;
                                offset = -120;
                                useRotation = true;
                                interp = Interp.pow4Out;
                                sizeInterp = Interp.pow2In;
                                colorFrom = Color.valueOf("91b3ff");
                                colorTo = Pal.darkFlame.cpy().a(0.6f);
                                layer = 100.3F;
                            }};
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = false;
                            progress = PartProgress.recoil;
                            y = 4.25f;
                            width = 8;
                            randomEffectRot = 15;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 2;
                                length = 160;
                                lifetime = 36;
                                sizeFrom = 5f;
                                sizeTo = 0.3f;
                                cone = 4;
                                offset = -120;
                                useRotation = true;
                                interp = Interp.pow4Out;
                                sizeInterp = Interp.pow2In;
                                colorFrom = Color.valueOf("91b3ff");
                                colorTo = Color.valueOf("ff8d42").cpy().a(0.6f);
                                layer = 100.3F;
                            }};
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = false;
                            width = 5;
                            progress = PartProgress.recoil;
                            y = 4.25f;
                            randomEffectRot = 6;
                            effectRot = 1;
                            effect = ExoShootFx.sparkLargeHelium;
                            effectChance = 0.3f;
                        }},

                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = false;
                            progress = PartProgress.recoil;
                            y = 4.25f;
                            width = 8;
                            randomEffectRot = 7;
                            effectRot = 1;
                            effect = ExoShootFx.fusionTorchSpark;
                            effectChance = 0.4f;
                        }},

                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = true;
                            progress = PartProgress.heat;
                            y = -10.25f;
                            x = -7;
                            randomEffectRot = 1;
                            rotation = 135;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 2;
                                length = 30;
                                lifetime = 30;
                                sizeFrom = 4.9f;
                                sizeTo = 2;
                                cone = 4;
                                offset = -120;
                                useRotation = true;
                                interp = Interp.pow4Out;
                                sizeInterp = Interp.pow10In;
                                colorFrom = Color.valueOf("91b3ff");
                                colorTo = Color.valueOf("ff8d42").cpy().a(0.4f);
//                                colorFrom = Color.valueOf("afb5bb").cpy().a(0.6f);
//                                colorTo = Color.valueOf("767676").cpy().a(0);
                                layer = 100.3F;
                            }};
                            effectChance = 0.3f;
                        }},

                        new HaloPart(){{
                            progress = PartProgress.recoil;
                            colorTo = Color.valueOf("ff5941");
                            color = Color.valueOf("ff923f00");
                            layer = Layer.effect;
                            y = -11;
                            x = -8;
                            haloRotation = -45f;
                            shapeRotation = 180;
                            shapes = 2;
                            stroke = 0;
                            strokeTo = 2;
                            triLength = 0f;
                            triLengthTo = 18f;
                            haloRadius = haloRotateSpeed = haloRadiusTo = 0;
                            tri =
                            mirror = false;
                            radius = 3.7f;
                        }},
                        new RegionPart("-barrel"){{
                            progress = PartProgress.warmup.blend(PartProgress.heat, 0.45f);
                            moves.add(new PartMove(PartProgress.warmup.delay(0.5f), 2.7f, 0f, 0f));
                            children.addAll(
                                new RegionPart("-barrelglow"){{
                                    progress = PartProgress.recoil.blend(PartProgress.heat, 0.45f);
                                    layerOffset = 0.001f;
                                    colorTo = Color.valueOf("ff923f");
                                    color = Color.valueOf("ff923f00");
                                    blending = Blending.additive;
                                    outline = mirror = false;
                                }});
                            mirror = true;
                            moveRot = -6.5f;
                            moveY = 6;
                            heatColor = heatc;
                        }},
                        new RegionPart("-exhaust-heat"){{
                            progress = PartProgress.heat.blend(PartProgress.recoil, 0.25f);
                            mirror = false;
                            outline = false;
                            layer = Layer.effect;
                            colorTo = Color.valueOf("ffffff");
                            color = Color.valueOf("ff923f00");
                        }},
                        new RegionPart("-glow"){{
                            progress = PartProgress.heat.blend(PartProgress.recoil, 0.25f);
                            mirror = false;
                            outline = false;
                            layer = 1;
                            blending = Blending.additive;
                            colorTo = Color.valueOf("ff923f");
                            color = Color.valueOf("ff923f00");
                        }},
                        new RegionPart("-exhaust-glow"){{
                            progress = PartProgress.heat.blend(PartProgress.recoil, 0.25f);
                            mirror = false;
                            outline = false;
                            layer = Layer.effect;
                            colorTo = Color.valueOf("ff5941");
                            color = Color.valueOf("ff594100");
                        }},
                        new RegionPart("-large-plate"){{
                            progress = PartProgress.warmup.blend(PartProgress.heat, 0.45f);
                            children.addAll(
                                    new RegionPart("-plateglow"){{
                                        progress = PartProgress.recoil.blend(PartProgress.heat, 0.45f);
                                        layerOffset = 0.001f;
                                        colorTo = Color.valueOf("ff923f");
                                        color = Color.valueOf("ff923f00");
                                        blending = Blending.additive;
                                        outline = mirror = false;
                                    }});
                            mirror = true;
                            layerOffset = -0.003f;
                            outlineLayerOffset = 0.001f;
                            moveY = -1.7f;
                            moveX = 1.7f;
                        }},
                        new RegionPart("-side"){{
                            progress = PartProgress.warmup.blend(PartProgress.heat, 0.45f);
                            children.addAll(
                                    new RegionPart("-sideglow"){{
                                        progress = PartProgress.recoil.blend(PartProgress.heat, 0.45f);
                                        layerOffset = 0.001f;
                                        colorTo = Color.valueOf("ff923f");
                                        color = Color.valueOf("ff923f00");
                                        blending = Blending.additive;
                                        outline = mirror = false;
                                    }});
                            mirror = true;
                            layerOffset = -0.005f;
                            outlineLayerOffset = 0.004f;
                            moveRot = -25.5f;
                            moveY = -2.5f;
                            moveX = 10.5f;
                        }},
                        new RegionPart("-side"){{
                            progress = PartProgress.warmup.blend(PartProgress.heat, 0.45f);
                            children.addAll(
                                    new RegionPart("-sideglow"){{
                                        progress = PartProgress.recoil.blend(PartProgress.heat, 0.45f);
                                        layerOffset = 0.001f;
                                        colorTo = Color.valueOf("ff923f");
                                        color = Color.valueOf("ff923f00");
                                        blending = Blending.additive;
                                        outline = mirror = false;
                                    }});
                            mirror = true;
                            layerOffset = -0.005f;
                            outlineLayerOffset = 0.004f;
                            moveRot = -54.5f;
                            moveY = -5.5f;
                            moveX = 12.5f;
                        }},
                        new ShapePart(){{
                            progress = PartProgress.warmup;
                            color = Color.valueOf("8ca9e8");
                            layer = Layer.effect;
                            circle = true;
                            hollow = true;
                            stroke = 0f;
                            strokeTo = 1.1f;
                            radius = radiusTo = 5f;
                            y = -23;
                        }},
                        new ShapePart(){{
                            progress = PartProgress.warmup.delay(0.2f);
                            color = Color.valueOf("8ca9e8");
                            layer = Layer.effect;
                            circle = true;
                            hollow = true;
                            stroke = 0f;
                            strokeTo = 1.9f;
                            radius = radiusTo = 9f;
                            y = -23;
                        }}
                );
            }};
            outlineColor = Pal.darkOutline;
            recoil = 1;
            shake = 7;
            cooldownTime = 240;
            heatRequirement = 20;
            maxHeatEfficiency = 1;
            liquidCapacity = 150f;
            liquidConsumed = 18f / 60f;
            targetInterval = 5f;
            newTargetInterval = 30f;
            targetUnderBlocks = false;
            shootY = 6f;
            consumePower(48f);

            loopSound = Sounds.shootSublimate;
            shootSound = Sounds.none;
            loopSoundVolume = 1.6f;

            ammo(
                    Liquids.hydrogen, new ExoContinuousFlameBulletType(){{
                        damage = 60f;
                        length = 110;
                        rangeChange = -90;
                        addDamageMultiplier(
                                thermal, 1f
                        );
                        drawFlare = false;
                        shootEffect = new MultiEffect(
                                ExoShootFx.shootHydrogenFlame,
                                ExoShootFx.sparkLargeHydrogen
                        );
                        ammoMultiplier = 1.2f;
                        hitColor = Color.valueOf("ff6623");
                        knockback = 1f;
                        pierceCap = 2;
                        width = 10.7f;
                        oscScl = 0.9f;
                        oscMag = 0.06f;
                        buildingDamageMultiplier = 0.3f;
                        intervalBullets = 3;
                        intervalRandomSpread = 30;
                        bulletInterval = 3;
                        intervalBullet = new FireBulletType(10.5f,10) {{
                            lifetime = 50;
                            velocityRnd = 0.7f;
                            incendChance = incendSpread = incendAmount = 0;

                            pierceCap = 1;
                            radius = 4;
                            collides = true;
                            absorbable = false;
                            fireEffectChance = 0.6f;
                            fireTrailChance = 0f;
                            trailEffect = ExoFx.ballfireHydrogen;
                            hitEffect = Fx.hitFlameSmall;
                            hitColor = Color.valueOf("ffa42e");
                            drag = 0.001f;
                            colorFrom = Color.valueOf("91b3ff");
                            colorMid = Color.valueOf("fff69b");
                            colorTo = Color.valueOf("ff6623").a(0.4f);
                        }};
                        timescaleDamage = true;
                        lengthWidthPans = new float[]{
                                1.12f, 1.3f, 0.32f,
                                1f, 1f, 0.3f,
                                0.8f, 0.9f, 0.2f,
                                0.5f, 0.8f, 0.15f,
                                0.25f, 0.7f, 0.1f
                        };
                        colors = new Color[]{
                                Color.valueOf("ff6623").a(0.6f),
                                Color.valueOf("ffa42e").a(0.4f),
                                Color.valueOf("ffd45b"),
                                Color.valueOf("fff69b"),
                                Color.valueOf("91b3ff")
                        };
                    }},
                    ExoLiquids.helium, new ExoContinuousFlameBulletType(){{
                        damage = 60f;
                        length = 200;
                        addDamageMultiplier(
                                thermal, 1f
                        );
                        drawFlare = false;
                        hitColor = Color.valueOf("ffa84a");
                        shootEffect = new MultiEffect(
                                ExoShootFx.shootHeliumFlame,
                                ExoShootFx.sparkLargeHelium
                        );
                        ammoMultiplier = 1.2f;
                        width = 8.7f;
                        oscScl = 1.2f;
                        oscMag = 0.05f;
                        knockback = 1f;
                        pierceCap = 4;
                        pierceArmor = true;
                        buildingDamageMultiplier = 0.3f;
                        intervalBullets = 1;
                        intervalRandomSpread = 20;
                        bulletInterval = 2;
                        intervalBullet = new FireBulletType(13.5f,15) {{
                            lifetime = 32;
                            pierceCap = 2;
                            radius = 3;
                            incendChance = 0;
                            collides = true;
                            absorbable = false;
                            hitEffect = ExoHitFx.hitFlamePlasmaColor;
                            fireEffectChance = 0.6f;
                            fireTrailChance = 0f;
                            trailEffect2 = ExoFx.ballfireHelium;
                            trailEffect = ExoFx.ballfireHelium;
                            hitColor = Color.valueOf("ffa84a");
                            drag = 0.0001f;
                            colorFrom = Color.valueOf("91b3ff");
                            colorMid = Color.valueOf("ffda71");
                            colorTo = Color.valueOf("ff5a37").a(0.6f);

                        }};
                        timescaleDamage = true;
                        lengthWidthPans = new float[]{
                                1.12f, 1.3f, 0.32f,
                                1f, 1f, 0.3f,
                                0.8f, 0.9f, 0.2f,
                                0.5f, 0.8f, 0.15f,
                                0.25f, 0.7f, 0.1f
                        };
                        colors = new Color[]{
                                Color.valueOf("ff5a37").a(0.4f),
                                Color.valueOf("ffa84a").a(0.6f),
                                Color.valueOf("ffda71"),
                                Color.valueOf("91b3ff"),
                                Color.valueOf("aceaff")
                        };
                    }}
            );

            scaledHealth = 210;
            size = 5;

            researchCost = with(Items.tungsten, 400, Items.silicon, 400, Items.oxide, 80, Items.beryllium, 800);
        }};

        levaithan = new ItemTurret("levaithen"){{
            requirements(Category.turret, with(Items.tungsten, 250, Items.silicon, 300, Items.thorium, 400));

            ammo(
                    //high caliber bullet, fast and heavy heating, single targeted
                    Items.tungsten, new ExoBasicBulletType(17.5f, 1350){{
                        hitEffect = new MultiEffect(Fx.titanExplosion, Fx.titanSmoke, ExoFx.colorSparkShoot);
                        despawnEffect = Fx.none;
                        addDamageMultiplier(
                                kinetic, 1f,
                                explosive, 0.2f

                        );
                        sprite = "shell";
                        knockback = 20f;
                        impact = true;
                        pierceArmor = true;
                        lifetime = 40f;
                        height = 47f;
                        width = 27f;
                        frontColor = Color.white;
                        backColor = trailColor = hitColor = Color.sky;
                        ammoMultiplier = 1f;
                        reloadMultiplier = 1.3f;
                        hitSound = Sounds.explosionReactor;

                        status = StatusEffects.blasted;

                        trailLength = 32;
                        trailWidth = 3.35f;
                        trailSinScl = 2.5f;
                        trailSinMag = 0.5f;
                        trailEffect = Fx.none;
                        despawnShake = 7f;

                        shootEffect = Fx.shootTitan;
                        smokeEffect = Fx.shootSmokeTitan;

                        trailInterp = v -> Math.max(Mathf.slope(v), 0.8f);
                        shrinkX = 0.2f;
                        shrinkY = 0.1f;
                        buildingDamageMultiplier = 0.3f;
                    }},
                    //bounce
                    ExoItems.osmium, new RicochetBulletType(6.5f, 250){{
                        hitEffect = new MultiEffect(Fx.titanExplosion, Fx.titanSmoke, ExoFx.colorSparkShoot);
                        despawnEffect = Fx.none;
                        addDamageMultiplier(
                                kinetic, 1f

                        );
                        jumpRange = 60;
                        maxJumps = 15;
                        sprite = "shell";
                        knockback = 10f;
                        impact = true;
                        lifetime = 120f;
                        height = 47f;
                        width = 27f;
                        frontColor = Color.white;
                        backColor = trailColor = hitColor = Color.valueOf("b4d6e0");
                        ammoMultiplier = 1f;
                        reloadMultiplier = 1.5f;
                        hitSound = Sounds.explosionReactor;

                        trailLength = 12;
                        trailWidth = 4.35f;
                        trailSinScl = 4.5f;
                        trailSinMag = 0.5f;
                        trailEffect = Fx.none;
                        despawnShake = 3f;

                        shootEffect = Fx.shootTitan;
                        smokeEffect = Fx.shootSmokeTitan;

                        trailInterp = v -> Math.max(Mathf.slope(v), 0.8f);
                        shrinkX = 0.2f;
                        shrinkY = 0.1f;
                        buildingDamageMultiplier = 0.3f;
                    }},
                    //Decaying carbide bullet, Malice will fear the incoming storm
                    Items.carbide, new ExoArtilleryBulletType(){{
                        hitEffect = new MultiEffect(Fx.titanExplosion, Fx.titanSmoke);
                        sprite = "shell";
                        speed = 2.5f;
                        damage = 800;
                        despawnEffect = Fx.none;
                        height = 47f;
                        width = 27f;
                        knockback = 3f;
                        lifetime = 180f;
                        bulletInterval = 3f;
                        intervalRandomSpread = 20f;
                        intervalBullets = 2;
                        intervalAngle = 180f;
                        intervalSpread = 300f;
                        addDamageMultiplier(
                                explosive, 1f

                        );
                        splashDamageRadius = 55f;
                        splashDamage = 650f;
                        scaledSplashDamage = true;
                        backColor = hitColor = trailColor = Color.valueOf("ab8ec5");
                        frontColor = Color.white;
                        ammoMultiplier = 1f;

                        hitSound = Sounds.explosionReactor;

                        status = StatusEffects.blasted;
                        intervalBullet = new ExoArtilleryBulletType(){{
                            hitEffect = new MultiEffect(ExoHitFx.titanExplosionFragExo, ExoHitFx.titanLightSmallExo, new WaveEffect(){{
                                lifetime = 8f;
                                strokeFrom = 1f;
                                sizeTo = 15f;
                            }});
                            sprite = "shell";
                            addDamageMultiplier(
                                    explosive, 1f

                            );
                            speed = 2.5f;
                            damage = 50;
                            despawnEffect = Fx.hitBulletColor;
                            width = 12f;
                            height = 18f;
                            lifetime = 50f;
                            knockback = 0.5f;
                            splashDamageRadius = 22f;
                            splashDamage = 90f;
                            scaledSplashDamage = true;
                            pierceArmor = true;
                            backColor = hitColor = Color.valueOf("ab8ec5");
                            frontColor = Color.white;
                            buildingDamageMultiplier = 0.25f;
                            shrinkY = 0.3f;
                        }};
                        trailLength = 52;
                        trailWidth = 3.35f;
                        trailSinScl = 2.5f;
                        trailSinMag = 1f;
                        trailEffect = Fx.disperseTrail;
                        trailInterval = 2f;
                        despawnShake = 7f;

                        shootEffect = Fx.shootTitan;
                        smokeEffect = Fx.shootSmokeTitan;
                        trailRotation = true;

                        trailInterp = v -> Math.max(Mathf.slope(v), 0.8f);
                        shrinkX = 0.2f;
                        shrinkY = 0.1f;
                        buildingDamageMultiplier = 0.2f;

                    }},
                    //Gass
                    Items.oxide, new ArtilleryBulletType(2.5f, 300, "shell"){{
                        hitEffect = new MultiEffect(Fx.titanExplosionLarge, Fx.titanSmokeLarge, Fx.smokeAoeCloud);
                        despawnEffect = Fx.none;
                        knockback = 2f;
                        lifetime = 190f;
                        height = 19f;
                        width = 17f;
                        reloadMultiplier = 0.8f;
                        splashDamageRadius = 110f;
                        rangeChange = 8f;
                        splashDamage = 300f;
                        scaledSplashDamage = true;
                        hitColor = backColor = trailColor = Color.valueOf("a0b380");
                        frontColor = Color.valueOf("e4ffd6");
                        ammoMultiplier = 1f;
                        hitSound = Sounds.explosionTitan;

                        status = StatusEffects.blasted;

                        trailLength = 32;
                        trailWidth = 3.35f;
                        trailSinScl = 2.5f;
                        trailSinMag = 0.5f;
                        trailEffect = Fx.vapor;
                        trailInterval = 3f;
                        despawnShake = 7f;

                        shootEffect = Fx.shootTitan;
                        smokeEffect = Fx.shootSmokeTitan;

                        trailInterp = v -> Math.max(Mathf.slope(v), 0.8f);
                        shrinkX = 0.2f;
                        shrinkY = 0.1f;
                        buildingDamageMultiplier = 0.25f;

                        fragBullets = 1;
                        fragBullet = new EmptyBulletType(){{
                            lifetime = 60f * 2.5f;
                            bulletInterval = 20f;
                            intervalBullet = new EmptyBulletType(){{
                                splashDamage = 30f;
                                collidesGround = true;
                                collidesAir = false;
                                collides = false;
                                hitEffect = Fx.none;
                                pierce = true;
                                instantDisappear = true;
                                splashDamageRadius = 90f;
                                buildingDamageMultiplier = 0.2f;
                            }};
                        }};
                    }}

            );

            shootSound = Sounds.shootConquer;
            ammoPerShot = 10;
            maxAmmo = ammoPerShot * 5;
            targetAir = false;
            shake = 6f;
            recoil = 1f;
            reload = 60f * 3.3f;
            shootY = 17f;
            rotateSpeed = 1f;
            minWarmup = 0.85f;

            newTargetInterval = 40f;
            shootWarmupSpeed = 0.07f;
            warmupMaintainTime = 120f;

            coolant = consume(new ConsumeLiquid(Liquids.water, 30f / 60f));
            coolantMultiplier = 3.75f;

            drawer = new DrawTurret(){{
                parts.addAll(
                        new RegionPart("-barrel"){{
                            progress = PartProgress.recoil.curve(Interp.pow2In);
                            moveY = -12;
                            moves.add(new PartMove(PartProgress.warmup, 0f, 6f, 0f));
                            heatColor = Color.valueOf("f03b0e");
                            mirror = false;
                        }},
                        new RegionPart("-side"){{
                            heatProgress = PartProgress.warmup;
                            progress = PartProgress.warmup;
                            mirror = true;
                            moveX = 2;
                            moveY = -5;
                            heatColor = Color.red.cpy();
                        }});
            }};

            shootWarmupSpeed = 0.08f;

            outlineColor = Pal.darkOutline;

            consumeLiquid(Liquids.hydrogen, 5f / 60f);

            scaledHealth = 250;
            range = 690f;
            size = 8;
        }};
        nuclearFury = new ItemTurret("nuclear-fury"){{
            requirements(Category.turret, with(Items.copper, 1200, Items.lead, 350, Items.graphite, 300, Items.surgeAlloy, 325, Items.silicon, 325));
            range = 450f;
            shoot.firstShotDelay = 100f;
            outlineColor = Color.valueOf("202020");
            recoil = 7f;
            reload = 680f;
            shake = 36f;
            smokeEffect = Fx.none;
            heatColor = Color.red;
            rotateSpeed = 0.85f;
            size = 8;
            shootY = 14;
            heatRequirement = 20;
            maxHeatEfficiency = 1;
            cooldownTime = 400;
            recoilTime = 200;
            scaledHealth = 280;
            targetAir = false;
            moveWhileCharging = false;
            accurateDelay = false;
            chargeSound = Sounds.chargeLancer;
            shootSound = ExoSounds.red;
            shootSoundVolume = 0.6f;
            coolant = consumeCoolant(0.5f);
            consumePower(24.0f);
            drawer = new DrawTurret("reinforced-"){{
                parts.addAll(
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = true;
                            progress = PartProgress.heat;
                            y = -23.0f;
                            x = 7;
                            rotation = -190;
                            randomEffectRot = 1;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 2;
                                length = 50;
                                lifetime = 130;
                                sizeFrom = 2.9f;
                                sizeTo = 5;
                                cone = 4;
                                offset = -120;
                                useRotation = true;
                                interp = Interp.pow4Out;
                                sizeInterp = Interp.pow2In;
                                colorFrom = Color.valueOf("afb5bb").cpy().a(0.6f);
                                colorTo = Color.valueOf("767676").cpy().a(0);
                                layer = 100.3F;
                            }};
                            effectChance = 0.3f;
                        }},
                        //streamfront
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = false;
                            progress = PartProgress.heat;
                            y = 14.0f;
                            x = 0;
                            randomEffectRot = 13;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 4;
                                length = 30;
                                lifetime = 130;
                                sizeFrom = 2.9f;
                                sizeTo = 5;
                                cone = 4;
                                offset = -120;
                                useRotation = true;
                                interp = Interp.pow4Out;
                                sizeInterp = Interp.pow2In;
                                colorFrom = Color.valueOf("afb5bb").cpy().a(0.6f);
                                colorTo = Color.valueOf("767676").cpy().a(0);
                                layer = 100.3F;
                            }};
                            effectChance = 0.1f;
                        }},

                        new RegionPart("-glowflash"){{
                            progress = PartProgress.warmup;
                            blending = Blending.additive;
                            y = 14;
                            xscl = yScl = 0;
                            growX = growY = 0.5f;
                            colorTo =  Color.valueOf("ffb98b");
                            color = Color.valueOf("ffb98b00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-glowflash"){{
                            progress = PartProgress.warmup;
                            y = 14;
                            blending = Blending.additive;
                            xscl = yScl = 0;
                            growX = growY = 0.75f;
                            colorTo =  Color.valueOf("ed594060");
                            color = Color.valueOf("ed594000");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-afterglow5"){{
                            progress = PartProgress.warmup.curve(Interp.fastSlow).delay(0.55f).blend(PartProgress.heat, 0.2f);
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-afterglow4"){{
                            progress = PartProgress.warmup.curve(Interp.fastSlow).delay(0.4f).blend(PartProgress.heat, 0.2f);
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-afterglow3"){{
                            progress = PartProgress.warmup.curve(Interp.fastSlow).delay(0.25f).blend(PartProgress.heat, 0.2f);
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-afterglow2"){{
                            progress = PartProgress.warmup.curve(Interp.fastSlow).delay(0.1f).blend(PartProgress.heat, 0.2f);
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-afterglow1"){{
                            progress = PartProgress.warmup.curve(Interp.fastSlow).blend(PartProgress.heat, 0.2f);
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},

                        new RegionPart("-afterglow5"){{
                            progress = PartProgress.warmup;
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-afterglow4"){{
                            progress = PartProgress.warmup;
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-afterglow3"){{
                            progress = PartProgress.warmup;
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-afterglow2"){{
                            progress = PartProgress.warmup;
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},
                        new RegionPart("-afterglow1"){{
                            progress = PartProgress.warmup;
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            colorTo =  Color.valueOf("ffffff");
                            color = Color.valueOf("ffffff00");
                            layer = Layer.effect;
                            outline = mirror = false;
                        }},

                        new RegionPart("-sides"){{
                            progress = PartProgress.warmup.curve(Interp.fastSlow).delay(0.1f);
                            moves.add(new PartMove(PartProgress.recoil, 0f, -2f, 0f));
                            moveY = -1.5f;
                            under = true;
                            mirror = false;
                        }},
                        new RegionPart("-under-barrel"){{
                            progress = PartProgress.warmup.curve(Interp.fastSlow).delay(0.2f);
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, -6f));
                            moves.add(new PartMove(PartProgress.warmup.delay(0.35f), 0f, 0f, -2f));
                            moveY = 2.5f;
                            under = true;
                            mirror = true;
                        }},
                        new RegionPart("-coolant-tank"){{
                            progress = PartProgress.warmup.delay(0.15f);
                            moveX = 2.5f;
                            under = true;
                            mirror = true;
                        }},
                        new RegionPart("-underbody"){{
                            under = true;
                            mirror = false;
                        }},
                        new RegionPart("-front-barrel"){{
                            progress = PartProgress.warmup.curve(Interp.fastSlow);
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, -6f));
                            moves.add(new PartMove(PartProgress.warmup.delay(0.35f), 0f, 0f, -2f));
                            moveX = 3.5f;
                            under = true;
                            mirror = true;
                        }},
                        new RegionPart("-core"){{
                            progress = PartProgress.warmup.curve(Interp.fastSlow).blend(PartProgress.smoothReload, 0.2f);
                            moveY = -2.5f;
                            moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f));
                            mirror = false;
                        }}
                );
            }};

            ammo(
                   Items.oxide, new ExoLaserBulletType(){{
                        damage = 200f;
                        length = 450f;
                        addDamageMultiplier(
                                thermal, 1f
                        );
                        shootEffect = new MultiEffect(ExoShootFx.instShootColor, ExoShootFx.nuclearFuryShoot);
                        hitEffect = ExoFx.coloredHitLarge;
                        lifetime = 20;
                        width = 40;
//                        intervalBullets = 10;
//                        intervalBullet = new FireBulletType(5.5f,30) {{
//                            lifetime = 30;
//                            radius = 3;
//                            collides = true;
//                            absorbable = false;
//                            hitEffect = ExoHitFx.fireHitColor;
//                            hitColor = Color.valueOf("7dbf5a");
//                            drag = 0.0001f;
//                            colorFrom = Color.valueOf("e4ffd6");
//                            colorMid = Color.valueOf("69cbff");
//                            colorTo = Color.valueOf("7dbf5a");
//                        }};
                        chargeEffect = new MultiEffect(ExoChargeFx.nuclearFuryChargeOxide);
                        hitColor = Color.valueOf("7dbf5a");
                        lifetime = 20;
                        knockback = 1f;
                        pierceCap = 5;
                        buildingDamageMultiplier = 0.3f;

                        colors = new Color[]{Color.valueOf("7dbf5a").a(0.55f), Color.valueOf("82ed78").a(0.7f), Color.valueOf("69cbff"), Color.valueOf("85f1d5"), Color.valueOf("b9ffe4")};
                    }},
                    Items.thorium, new ExoContinuousFlameBulletType(){{
                        colors = new Color[]{ExoPal.cronusRed.cpy().a(0.4f), ExoPal.cronusRedlight.cpy().a(0.6f), Color.valueOf("b4addb80"), Color.valueOf("64bcff"), Color.white};
                        addDamageMultiplier(
                                thermal, 1f
                        );
                        chargeEffect = new MultiEffect(ExoChargeFx.nuclearFuryChargeThorium, ExoChargeFx.nuclearChargeShort);
                        damage = 2540;
                        width = 12;
                        drawFlare = false;
                        shootEffect = new MultiEffect(
                                ExoShootFx.nuclearFuryShoot,
                                new ParticleEffect() {{
                                    colorFrom =  Color.valueOf("64bcff");
                                    colorTo = ExoPal.cronusRedlight;
                                    particles = 30;
                                    cone = 5;
                                    lifetime = 65;
                                    length = 425;
                                    interp = Interp.pow4Out;
                                    sizeInterp = Interp.pow2In;
                                    sizeFrom = 8;
                                    sizeTo = 0.3f;
                                }},
                                new ParticleEffect() {{
                                    colorFrom =  Color.valueOf("64bcff");
                                    colorTo = ExoPal.cronusRed;
                                    particles = 30;
                                    cone = 3;
                                    lifetime = 65;
                                    length = 525;
                                    interp = Interp.pow4Out;
                                    sizeInterp = Interp.pow2In;
                                    sizeFrom = 6;
                                    sizeTo = 0.3f;
                                }},
                                ExoFx.nuclearSpark,
                                ExoFx.nuclearSpark,
                                ExoFx.nuclearSpark,
                                ExoFx.nuclearSpark,
                                ExoFx.nuclearSpark,
                                ExoFx.nuclearSpark,
                                ExoFx.nuclearSpark,
                                ExoFx.nuclearSpark,
                                ExoFx.nuclearSpark,
                                ExoFx.nuclearSpark,
                                ExoFx.heliumStarFlash
                        );
                        buildingDamageMultiplier = 0.25f;
                        hitEffect = ExoFx.coloredHitLarge;
                        lightningColor = hitColor = ExoPal.cronusRed;
                        hitSize = 14;
                        lifetime = 12f;
                        drawSize = 100f;
                        collidesAir = false;
                        length = 470f;
                        ammoMultiplier = 1f;
                    }},
                    Items.surgeAlloy, new AcceleratingLaserBulletType(800f) {{
                        lifetime = 80f;
                        rangeChange = 350;
                        shootEffect = ExoShootFx.nuclearFuryShoot;
                        chargeEffect = new MultiEffect(ExoChargeFx.nuclearFuryChargeSurge);
                        maxLength = 350f;
                        laserSpeed = 85f;
                        pierceArmor = true;
                        knockback = 6;
                        lightningColor = hitColor = Pal.surge;
                        lightningLength = 3;
                        lightningLengthRand = 8;
                        lightningDamage = 50;
                        collidesAir = false;
                        accel = 10;
                        fadeInTime = 8f;
                        fadeTime = 30f;
                        oscOffset = 0.3f;
                        width = 20f;
                        collisionWidth = 20f;
                        colors = new Color[]{Pal.surgeAmmoBack.cpy().a(0.4f), Pal.surgeAmmoFront.cpy().a(0.8f), Pal.surge, ExoPal.starYellow, Color.white};
                        hitEffect = ExoFx.randLifeSparkCone;
                    }});
        }};
        gammaPulse = new PowerTurret("apex-atomizer"){{
            requirements(Category.turret, with(Items.beryllium, 900, Items.silicon, 300, Items.surgeAlloy, 250, Items.thorium, 175, Items.tungsten, 250));
            range = 220f;
            recoil = 0f;
            reload = 230f;
            shake = 2f;
            rotateSpeed = 1.3f;
            shootEffect = Fx.lancerLaserShoot;
            smokeEffect = ExoShootFx.neutronShoot;
            heatColor = Color.red;
            outlineColor = Color.valueOf("202020");
            size = 8;
            shootY = 39;
            scaledHealth = 160;
            targetAir = false;
            moveWhileCharging = false;
            accurateDelay = false;
            shoot.firstShotDelay = 100f;
            chargeSound = Sounds.chargeLancer;
            shootSound = ExoSounds.matter;
            minWarmup = 0.85f;

            shootWarmupSpeed = 0.07f;
            warmupMaintainTime = 120f;

            coolant = consume(new ConsumeLiquid(Liquids.hydrogen, 30f / 60f));
            consumePower(48f);
            drawer = new DrawTurret("reinforced-"){{
                parts.addAll(
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = false;
                            progress = PartProgress.charge.curve(Interp.fastSlow);
                            y = 27f;
                            width = 85;
                            height = 15;
                            effectColor = Color.valueOf("3df164");
                            effect = ExoFx.railgunSpark2;
                            randomEffectRot = 5;
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = true;
                            progress = PartProgress.charge.curve(Interp.fastSlow);
                            y = 37f;
                            width = 6;
                            height = 12;
                            effectColor = Color.valueOf("3df164");
                            effect = ExoFx.railgunSpark2;
                            rotation = 120;
                            randomEffectRot = 5;
                            effectChance = 0.2f;
                        }},
                        new FlarePart(){{
                            progress = PartProgress.charge.curve(Interp.fastSlow);
                            color1 = Color.valueOf("45ff3d");
                            y = 25;
                            rotation = 90;
                            layer = Layer.effect;
                            followRotation = true;
                            sides = 2;
                            radius = 0;
                            radiusTo = 16;
                            stroke = 2.5f;
                        }},
                        new RegionPart("-wing"){{
                            progress = PartProgress.warmup.curve(Interp.circleOut);
                            moves.add(new PartMove(PartProgress.recoil.delay(0.10f), 0f, -4.3f,  0f));
                            moves.add(new PartMove(PartProgress.recoil, 7f, 0f, 0f));
                            moveX = 5.5f;
                            under = true;
                            mirror = true;
                        }},
                        new RegionPart("-small-wing"){{
                            progress = PartProgress.warmup.curve(Interp.circleOut).delay(0.1f);
                            moves.add(new PartMove(PartProgress.recoil, 5f, 0f, 0f));
                            moves.add(new PartMove(PartProgress.recoil.delay(0.10f), 0f, -2f, 0f));
                            moveX = 3.5f;
                            moveY = 2;
                            under = true;
                            mirror = true;
                        }},
                        new RegionPart("-gamma-pulse"){{
                            progress = PartProgress.charge.curve(Interp.fastSlow);
                            moves.add(new PartMove(PartProgress.charge.delay(0.1f), 0f, -2f, 0f));
                            moves.add(new PartMove(PartProgress.charge.shorten(0.15f), 2f, -1f, 0f));
                            moves.add(new PartMove(PartProgress.charge.delay(0.12f), 1f, 0f, 2f));
                            moves.add(new PartMove(PartProgress.charge.shorten(0.2f), -2f, 1f, 1f));
                            moves.add(new PartMove(PartProgress.charge.delay(0.3f), -3f, 0f, -1f));
                            colorTo = Color.valueOf("c1ffbe");
                            mixColor = Color.valueOf("45ff3d");
                            color = Color.valueOf("3df164").cpy().a(0);
                            y = 23;
                            moveY = 16;
                            blending = Blending.additive;
                            outline = mirror = false;
                        }}
                );
            }};

            shootType = new ExoBasicBulletType (5.1f, 685) {{
                backColor = lightningColor = trailColor =Color.valueOf("12d625");
                hitColor =  Color.valueOf("3df164");
                addDamageMultiplier(
                        energy, 0.2f,
                        radiation, 0.8f

                );
                trailEffect = new ParticleEffect(){{
                    region = "exogenesis-gamma-pulse-back";
                    colorFrom = Color.valueOf("3df164");
                    colorTo = Color.valueOf("12d625").cpy().a(0f);
                    particles = 1;
                    offset = -90;
                    sizeTo = sizeFrom = 45;
                    length = 0;
                    lifetime = 32f;
                }};
                trailChance = 1;
                trailRotation = true;
                sprite = "exogenesis-gamma-pulse";
                buildingDamageMultiplier = 0.25f;
                status = StatusEffects.shocked;
                statusDuration = 50;
                frontColor = Color.white;
                knockback = 20;
                pierceArmor = true;
                pierce = true;
                width = height = 90;
                hitSize = 35;
                shrinkX = shrinkY = 0;
                shieldDamageMultiplier = 1.25f;
                lifetime = 50;
                hitEffect = despawnEffect = ExoFx.hitEmpColorSpark;
            }};
        }};


        testTurret = new ItemTurret("testTurret"){{
            requirements(Category.turret, with(Items.copper, 45, Items.lead, 45));
            ammo(
                    Items.graphite, new MissileBulletType(3f, 12.5f){{
                        width = 8f;
                        height = 12f;
                        lifetime = 60f;
                        rangeChange = 16f;
                        homingRange = 40;

                        hitEffect = despawnEffect = Fx.hitBulletColor;
                        hitColor = backColor = trailColor = Pal.graphiteAmmoBack;
                        frontColor = Pal.graphiteAmmoFront;
                    }},
                    Items.copper, LightningStorm.bulletType,
                    Items.titanium, new ExoBasicBulletType(3, 100){{
                        addDamageMultiplier(
                                ExoDamageTypes.kinetic, 1f
                        );
                        lifetime = 100f;
                    }},
                    Items.silicon, new RicochetBulletType(5, 100){{
                        addDamageMultiplier(ExoDamageTypes.kinetic, 1f);
                        lifetime = 600f;
                        maxJumps = 30;
                        maxRange = 30;
                        trailLength = 20;
                    }},
                    Items.lead, new FuseBombBulletType(){{
                        sprite = "large-orb";
                        lifetime = 600;

                        width = height = 32;
                    }}
            );
            recoil = 1f;
            reload = 80f;
            range = 280;
            shootCone = 15f;
            ammoPerShot = 1;
            shootSound = Sounds.shootMissile;
            size = 1;
            ammoUseEffect = Fx.casing1;
            health = 250;
            inaccuracy = 5f;
            rotateSpeed = 5f;
            coolant = consumeCoolant(0.1f);
            researchCostMultiplier = 0.05f;
        }};

        //genesis align
        //turrets Genesis Align
        //tier 1
        starFleet = new PowerTurret("starfleet"){{
            requirements(Category.turret, with(ExoItems.nickel, 35, ExoItems.curtuses, 100));
            squareSprite = false;
            range = 82f;
            reload = 35f;
            shootEffect = Fx.colorSpark;
            smokeEffect = Fx.none;
            outlineColor = Pal.darkOutline;
            shootY = 8;
            size = 1;
            xRand = 7;
            scaledHealth = 240;
            shootSound = Sounds.shootMerui;
            shoot = new ShootPattern(){{
                shots = 4;
                shotDelay = 3;
            }};
            rotateSpeed = 2.5f;
            coolant = consumeCoolant(0.2f);
            consumePower(1f);
            drawer = new DrawTurret("genesux-");
            shootType = new BasicBulletType(5, 5){{
                backColor = hitColor = trailColor = ExoPal.genesis;
                parts.addAll(
                        new FlarePart(){{
                            progress = PartProgress.life;
                            color1 = ExoPal.genesis;
                            spinSpeed = 3;
                            radius = 6;
                            radiusTo = 6;
                            stroke = 2f;
                        }}
                );
                weaveMag = 2.2f;
                weaveScale = 7;
                trailWidth = 1.5f;
                trailLength = 8;
                homingPower = 0.0789f;
                homingRange = 150;
                width = height = 0f;
                shrinkX = shootY = 0;
                lifetime = 20;
                hitEffect = despawnEffect = Fx.colorSpark;
            }};
        }};
        astral = new ItemTurret("astral"){{
            requirements(Category.turret, with(ExoItems.astrolite, 50, ExoItems.nickel, 80));
            squareSprite = false;
            range = 60f;
            recoil = 0.7f;
            reload = 35;
            shootEffect = Fx.colorSparkBig;
            smokeEffect = Fx.none;
            outlineColor = Pal.darkOutline;
            size = 1;
            scaledHealth = 240;
            maxAmmo = 15;
            shootSound = Sounds.shootDuo;
            rotateSpeed = 2.5f;
            coolant = consumeCoolant(0.2f);
            drawer = new DrawTurret("genesux-");
            ammo(
                    ExoItems.curtuses, new BasicBulletType(6f, 10) {{
                        backColor = hitColor = trailColor = ExoPal.letoColor;
                        frontColor = Color.white;
                        trailWidth = 2f;
                        trailLength = 6;
                        width = height = 9;
                        shrinkX = shrinkY = 0;
                        lifetime = 11;
                        hitEffect = despawnEffect = Fx.flakExplosion;
                    }},
                    ExoItems.astrolite, new BasicBulletType(4f, 14) {{
                        backColor = hitColor = trailColor = ExoPal.genesis;
                        frontColor = Color.white;
                        trailWidth = 2f;
                        trailLength = 6;
                        width = height = 9;
                        shrinkX = shrinkY = 0;
                        lifetime = 11;
                        hitEffect = despawnEffect = ExoFx.colorBombSmaller;
                    }},
                    ExoItems.nickel, new BasicBulletType(8f, 6) {{
                        backColor = hitColor = trailColor = Color.valueOf("8bc99e");
                        rangeChange = 20;
                        frontColor = Color.white;
                        reloadMultiplier = 4;
                        trailWidth = 2f;
                        trailLength = 6;
                        width = height = 9;
                        shrinkX = shrinkY = 0;
                        lifetime = 11;
                        hitEffect = despawnEffect = ExoFx.blastExplosionColor;
                    }}
            );
        }};
        cosmos = new ItemTurret("cosmos"){{
            requirements(Category.turret, with(ExoItems.nickel, 120, ExoItems.curtuses, 80, Items.silicon, 50));
            range = 160f;
            recoil = 2f;
            reload = 135;
            smokeEffect = Fx.none;
            outlineColor = Pal.darkOutline;
            size = 2;
            scaledHealth = 240;
            shootSound = Sounds.shootScepter;
            shootCone = 30f;
            rotateSpeed = 1.5f;
            coolant = consumeCoolant(0.2f);
            drawer = new DrawTurret("genesux-"){{
                new RegionPart("-back"){{
                    progress = PartProgress.recoil.curve(Interp.pow2In);
                    moveY = -2;
                    mirror = false;
                }};
            }};
            ammo(
                    ExoItems.curtuses, new ArtilleryBulletType(){{
                        speed = 5f;
                        ammoPerShot = 5;
                        trailWidth = 3f;
                        trailLength = 6;
                        shrinkX = shrinkY = 0;
                        splashDamage = 42;
                        splashDamageRadius = 55;
                        lifetime = 38;
                        width = 15;
                        height = 20;
                        backColor = hitColor = lightColor = trailColor = ExoPal.letoColor;
                        hitEffect = despawnEffect = new MultiEffect(ExoFx.coloredHitLarge);
                        smokeEffect = Fx.colorSpark;
                    }},
                    ExoItems.astrolite, new ArtilleryBulletType(){{
                        speed = 5f;
                        ammoPerShot = 5;
                        trailWidth = 3f;
                        trailLength = 6;
                        shrinkX = shrinkY = 0;
                        splashDamage = 25;
                        splashDamageRadius = 55;
                        lifetime = 38;
                        width = 15;
                        height = 20;
                        backColor = hitColor = lightColor = trailColor = ExoPal.genesis;
                        hitEffect = despawnEffect = new MultiEffect(ExoFx.coloredHitLarge);
                        smokeEffect = Fx.colorSpark;
                        fragRandomSpread = 360f;
                        fragBullets = 5;
                        fragVelocityMin = 1f;

                        fragBullet = new BasicBulletType(5, 9){{
                            width = 7f;
                            height = 7f;
                            lifetime = 8f;
                            backColor = hitColor = trailColor = ExoPal.genesis;
                            frontColor = Color.white;
                            trailWidth = 1.3f;
                            trailLength = 6;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                        }};
                    }}
            );
        }};
        armada = new PowerTurret("armada"){{
            requirements(Category.turret, with(ExoItems.nickel, 100, ExoItems.curtuses, 100, Items.graphite, 150));
            squareSprite = false;
            range = 140f;
            reload = 35f;
            shootEffect = ExoFx.colorSparkShoot;
            smokeEffect = Fx.none;
            outlineColor = Pal.darkOutline;
            shootY = 8;
            size = 2;
            xRand = 7;
            scaledHealth = 240;
            shootSound = Sounds.shootCleroi;
            shoot = new ShootMulti(new ShootSummon(0f, 0f, 12, 20f),
                    new ShootPattern(){{
                        shots = 2;
                        shotDelay = 3;
                    }}
            );
            rotateSpeed = 1.5f;
            coolant = consumeCoolant(0.2f);
            consumePower(1f);
            drawer = new DrawTurret("genesux-");
            shootType = new BasicBulletType(5, 10){{
                backColor = hitColor = trailColor = ExoPal.genesisDark;
                parts.addAll(
                        new FlarePart(){{
                            progress = PartProgress.life;
                            color1 = ExoPal.genesisDark;
                            spinSpeed = 3;
                            radius = 11;
                            radiusTo = 11;
                            stroke = 2.2f;
                        }}
                );
                weaveMag = 2.6f;
                weaveScale = 7;
                trailWidth = 1.5f;
                trailLength = 8;
                homingPower = 0.0789f;
                homingRange = 150;
                width = height = 0f;
                shrinkX = shootY = 0;
                lifetime = 35;
                hitEffect = despawnEffect = ExoFx.coloredHitLarge;
            }};
        }};
        sagittarius = new PowerTurret("sagittarius"){{
            requirements(Category.turret, with(ExoItems.nickel, 400, ExoItems.selfHealingAlloy, 250, ExoItems.curtuses, 800, ExoItems.stellarIron, 600, Items.silicon, 500));
            squareSprite = false;
            targetAir = true;
            targetGround = false;
            range = 280f;
            recoil = 2f;
            reload = 10;
            outlineColor = Pal.darkOutline;
            size = 4;
            shootY = 4;
            minWarmup = 0.85f;
            shootWarmupSpeed = 0.05f;
            scaledHealth = 240;
            shootSound = Sounds.shootCleroi;
            shoot = new ShootAlternate(){{
                shots = 3;
                barrels = 3;
                spread = 9;
            }};
            rotateSpeed = 2.5f;
            coolant = consumeCoolant(0.2f);
            consumePower(12f);
            drawer = new DrawTurret("genesux-"){{
                parts.addAll(
                        new RegionPart("-top"){{
                            mirror = false;
                            outlineLayerOffset = -0.004f;
                            layerOffset = 0.004f;
                        }},
                        new RegionPart("-side"){{
                            progress = PartProgress.warmup;
                            under = true;
                            moveX = 4f;
                            moveY = -2;
                            moveRot = -12;
                            outlineLayerOffset = -0.001f;
                            layerOffset = 0.001f;
                            mirror = true;
                            children.add(new RegionPart("-bottom"){{
                                mirror = true;
                                under = true;
                            }});
                        }},
                        new RegionPart("-body"){{
                            progress = PartProgress.warmup;
                            moveX = 1.5f;
                            moveRot = -8;
                            mirror = true;
                        }}
                );
            }};
            shootType = new BasicBulletType(6, 32){{
                sprite = "exogenesis-energy-projectile";
                homingRange = 100;
                homingPower = 0.075f;
                shrinkX = shrinkY = 0;
                lifetime = 50;
                width = 8;
                height = 15;
                pierce = true;
                hitColor = trailColor = ExoPal.genesisDark;
                trailWidth = 1.5f;
                trailLength = 8;
                shootEffect = ExoFx.square45_6_45;
                hitEffect = despawnEffect = ExoFx.hitMeltColor;
                smokeEffect = Fx.colorSpark;
            }};
        }};
        stellar = new ContinuousLiquidTurret("stellar"){{
            requirements(Category.turret, with(ExoItems.selfHealingAlloy, 200,  Items.silicon, 300, ExoItems.curtuses, 500, ExoItems.nickel, 400));
            drawer = new DrawTurret("genesux-");
            squareSprite = false;
            scaledHealth = 240;
            shootY = 0f;
            size = 3;
            outlineColor = Pal.darkOutline;

            liquidConsumed = 10f / 60f;
            targetInterval = 5f;
            targetUnderBlocks = false;

            float r = range = 130f;

            loopSound = Sounds.shootSublimate;
            shootSound = Sounds.none;
            loopSoundVolume = 1f;
            ammo(
                    ExoLiquids.coldPlasma, new ContinuousFlameBulletType(){{
                        damage = 60f;
                        length = r;
                        knockback = 1f;
                        pierceCap = 3;
                        buildingDamageMultiplier = 0.3f;
                        flareColor = ExoPal.genesis;
                        colors = new Color[]{Color.valueOf("6666ff").a(0.55f), ExoPal.genesisDark.a(0.7f), ExoPal.genesis.a(0.8f), ExoPal.genesisLight, Color.white};
                    }}
            );
        }};
        astrology = new PowerTurret("astrology"){{
            requirements(Category.turret, with(ExoItems.astrolite, 430, ExoItems.selfHealingAlloy, 300, Items.silicon, 350, ExoItems.stellarIron, 400));
            range = 200f;
            recoil = 0f;
            reload = 80f;
            squareSprite = false;
            shootEffect = Fx.colorSparkBig;
            outlineColor = Pal.darkOutline;
            size = 3;
            shootY = 8;
            inaccuracy = 100;
            shootCone = 100;
            rotateSpeed = 1.5f;
            scaledHealth = 240;
            shootSound = Sounds.shootLancer;
            shoot = new ShootPattern(){{
                shots = 4;
                shotDelay = 3;
            }};
            coolant = consumeCoolant(0.2f);
            consumePower(6f);
            shootType = new BasicBulletType(5, 20){{
                backColor = hitColor = trailColor = ExoPal.genesis;
                parts.addAll(
                        new FlarePart(){{
                            progress = PartProgress.life;
                            color1 = ExoPal.genesis;
                            spinSpeed = 3;
                            radius = 16;
                            radiusTo = 16;
                            stroke = 2.8f;
                        }}
                );
                drag = 0.07f;
                weaveMag = 5f;
                weaveScale = 6;
                trailWidth = 1.5f;
                trailLength = 8;
                width = height = 0f;
                lifetime = 65;
                hitEffect = despawnEffect = ExoFx.colorBombSmall;
                fragBullets = 1;
                fragBullet = new BasicBulletType(6, 55){{
                    backColor = hitColor = trailColor = ExoPal.genesis;
                    parts.addAll(
                            new FlarePart(){{
                                progress = PartProgress.life;
                                color1 = ExoPal.genesis;
                                spinSpeed = 6;
                                radius = 19;
                                radiusTo = 19;
                                stroke = 2.8f;
                            }}
                    );
                    weaveMag = 2.6f;
                    weaveScale = 7;
                    trailWidth = 2f;
                    trailLength = 8;
                    splashDamage = 15;
                    splashDamageRadius = 30;
                    homingPower = 0.0589f;
                    homingRange = 170;
                    width = height = 0f;
                    shrinkX = shootY = 0;
                    lifetime = 70;
                    hitEffect = despawnEffect = ExoFx.colorBombSmall;
                }};
            }};
        }};
        coldPlasmaThrower = new LiquidTurret("cold-plasmathrower"){{
            requirements(Category.turret, with(ExoItems.selfHealingAlloy, 600, ExoItems.nickel, 1000, ExoItems.stellarIron, 700, ExoItems.axionEnergyCell, 700, ExoItems.urbium, 300, ExoItems.axinvaxaAlloy, 400));
            range = 130f;
            recoil = 0;
            reload = 6f;
            squareSprite = false;
            targetAir = false;
            inaccuracy = 5f;
            heatColor = ExoPal.genesis;
            outlineColor = Pal.darkOutline;
            shootEffect = new MultiEffect(
                    new ParticleEffect(){{
                        particles = 2;
                        length = 140;
                        lifetime = 30;
                        interp = Interp.circleOut;
                        sizeInterp = Interp.pow5In;
                        sizeFrom = 5;
                        sizeTo = 1;
                        lightColor = ExoPal.genesis;
                        colorFrom = ExoPal.genesisLight;
                        colorTo = ExoPal.genesis;
                        cone = 10;
                    }},
                    new ParticleEffect(){{
                        particles = 2;
                        length = 100;
                        lifetime = 35;
                        interp = Interp.circleOut;
                        sizeInterp = Interp.pow5In;
                        sizeFrom = 6;
                        sizeTo = 1;
                        lightColor = ExoPal.genesis;
                        colorFrom = ExoPal.genesisLight;
                        colorTo = ExoPal.genesis;
                        cone = 15;
                    }},
                    new ParticleEffect(){{
                        particles = 2;
                        length = 110;
                        lifetime = 40;
                        interp = Interp.fastSlow;
                        sizeFrom = 6;
                        sizeTo = 1.5f;
                        lightColor = ExoPal.genesis;
                        colorFrom = ExoPal.genesis;
                        colorTo = ExoPal.genesisDark;
                        cone = 15;
                    }},
                    new ParticleEffect(){{
                        particles = 2;
                        length = 120;
                        lifetime = 50;
                        interp = Interp.fastSlow;
                        sizeFrom = 6;
                        sizeTo = 1.5f;
                        lightColor = ExoPal.genesis;
                        colorFrom = ExoPal.genesis;
                        colorTo = ExoPal.genesisDark;
                        cone = 10;
                    }});
            smokeEffect = new MultiEffect(
                    new ParticleEffect(){{
                        particles = 3;
                        length = 160;
                        lifetime = 50;
                        interp = Interp.fastSlow;
                        sizeFrom = 5;
                        sizeTo = 1;
                        lightColor = ExoPal.genesisDark;
                        colorFrom = ExoPal.genesisDark;
                        colorTo = ExoPal.genesisDarkAlpha;
                        cone = 15;
                    }},
                    new ParticleEffect(){{
                        particles = 3;
                        length = 180;
                        lifetime = 60;
                        interp = Interp.fastSlow;
                        sizeFrom = 7;
                        sizeTo = 1;
                        lightColor = ExoPal.genesisDark;
                        colorFrom = ExoPal.genesisDark;
                        colorTo = ExoPal.genesisDarkAlpha;
                        cone = 10;
                    }});
            size = 4;
            scaledHealth = 240;
            shootY = 3;
            shootSound = Sounds.shootFlamePlasma;
            coolant = consumeCoolant(0.2f);
            shoot = new ShootPattern(){{
                shots = 4;
                shotDelay = 1;
            }};
            drawer = new DrawTurret("genesux-");
            ammo(
                    ExoLiquids.coldPlasma, new BasicBulletType(5, 35){{
                        lightColor = hitColor = ExoPal.genesisDark;
                        statusDuration = 60;
                        status = StatusEffects.freezing;
                        height = width = 0;
                        hitSize = 9;
                        hittable = reflectable = false;
                        pierce = pierceBuilding = true;
                        pierceCap = 4;
                        lifetime = 27;
                        despawnEffect = Fx.none;
                        hitEffect = ExoFx.hitMeltColor;
                    }}
            );
        }};
        nebula = new ItemTurret("nebula"){{
            requirements(Category.turret, with(ExoItems.nickel, 800, ExoItems.selfHealingAlloy, 550, ExoItems.stellarIron, 450, ExoItems.curtuses, 350, Items.graphite, 550));
            range = 105f;
            recoil = 3f;
            reload = 70f;
            shake = 2f;
            squareSprite = false;
            outlineColor = Pal.darkOutline;
            shootEffect = Fx.shootBigColor;
            smokeEffect = Fx.shootSmokeSquareSparse;
            size = 4;
            scaledHealth = 240;
            velocityRnd = 0.25f;
            shootCone = 90;
            shootSound = Sounds.shootToxopidShotgun;
            ammoPerShot = 4;
            maxAmmo = 40;
            consumeAmmoOnce = true;
            shoot = new ShootSpread(18, 7f);
            coolant = consumeCoolant(0.4f);

            drawer = new DrawTurret("genesux-"){{
                parts.addAll(
                        new RegionPart("-side"){{
                            moveY = -2;
                            moveX = 1.5f;
                            moveRot =- 16;
                            progress = PartProgress.recoil;
                            mirror = true;
                        }}
                );
            }};
            ammo(
                    ExoItems.axinvaxaAlloy, new BasicBulletType(9f, 120){{
                        knockback = 4f;
                        width = 25f;
                        hitSize = 7f;
                        height = 20f;
                        ammoMultiplier = 1;
                        hitColor = backColor = trailColor = ExoPal.genesisDark;
                        frontColor = Color.white;
                        lifetime = 10;
                        trailWidth = 6f;
                        trailLength = 3;
                        hitEffect = despawnEffect = new MultiEffect( Fx.colorSpark,
                                new ExplosionEffect(){{
                                    smokes = 4;
                                    smokeSize = 4.7f;
                                    lifetime = 35;
                                    smokeSizeBase = 1.6f;
                                    smokeRad = 36;
                                    waveLife = 10;
                                    waveStroke = 4.1f;
                                    waveRad = 25;
                                    waveRadBase = 2.0f;
                                    sparkLen = 7;
                                    sparks = 12;
                                    lightColor = ExoPal.genesis;
                                    waveColor = sparkColor = ExoPal.genesis;
                                }});
                    }},
                    ExoItems.nickel, new BasicBulletType(9f, 40){{
                        knockback = 6f;
                        width = 25f;
                        hitSize = 7f;
                        height = 20f;
                        ammoMultiplier = 1;
                        hitColor = backColor = trailColor = Color.valueOf("8bc99e");
                        frontColor = Color.white;
                        lifetime = 10;
                        trailWidth = 6f;
                        trailLength = 3;
                        hitEffect = despawnEffect = shootEffect = new MultiEffect( Fx.colorSpark,
                                new ExplosionEffect(){{
                                    smokes = 4;
                                    smokeSize = 4.7f;
                                    lifetime = 35;
                                    smokeSizeBase = 1.6f;
                                    smokeRad = 36;
                                    waveLife = 10;
                                    waveStroke = 4.1f;
                                    waveRad = 25;
                                    waveRadBase = 2.0f;
                                    sparkLen = 7;
                                    sparks = 12;
                                    lightColor = Color.valueOf("8bc99e");
                                    waveColor = sparkColor = Color.valueOf("8bc99e");

                                }});
                    }}
            );
        }};
        thuban = new SpeedupTurret("thuban"){{
            requirements(Category.turret, with(ExoItems.nickel, 800, ExoItems.selfHealingAlloy, 550, ExoItems.stellarIron, 450, ExoItems.curtuses, 350, Items.graphite, 550));
            range = 175f;
            recoil = 0f;
            recoils = 2;
            reload = 70f;
            shake = 2f;
            squareSprite = false;
            outlineColor = Pal.darkOutline;
            shootEffect = Fx.shootBigColor;
            smokeEffect = Fx.shootSmokeSquareSparse;
            size = 5;
            scaledHealth = 240;
            warmupMaintainTime = 120f;
            maxSpeedupScl = 9f;
            speedupPerShoot = 0.095f;
            overheatTime = 800f;
            shootCone = 90;
            shootSound = Sounds.shootArc;
            ammoPerShot = 4;
            maxAmmo = 40;
            consumeAmmoOnce = true;
            shoot = new ShootAlternate(){{
                shots = 1;
                barrels = 2;
                spread = 16;
            }};
            coolant = consumeCoolant(0.4f);
            shoot = new ShootAlternate(3.5f);

            recoils = 2;
            drawer = new DrawTurret("genesux-"){{
                for(int i = 0; i < 2; i ++){
                    int f = i;
                    int finalI = i;
                    parts.add(new RegionPart("-side-" + (finalI == 0 ? "l" : "r")){{
                        progress = PartProgress.recoil;
                        recoilIndex = f;
                        mirror = true;
                        under = true;
                        moveRot = 19;
                        moveX = 5.5f;
                        moveY = 3.5f;
                        children.add(new RegionPart("-side2-" + (finalI == 0 ? "l" : "r")){{
                            recoilIndex = f;
                            progress = PartProgress.warmup.delay(0.6f);
                            moves.add(new PartMove(PartProgress.warmup.delay(0.5f), 0f, -3f, 0f));
                            mirror = true;
                            moveX = 2;
                            moveY = 9f;
                        }});
                    }});
                    new RegionPart("-bottom") {{
                        mirror = false;
                    }};
                }
            }};

            shootType = new ChainLightningBulletType() {{
                lightningColor = ExoPal.genesis;
                width = 12;
                shootEffect = new Effect(20,e->{
                    Draw.z(Layer.effect);
                    Draw.color(ExoPal.genesis,e.fout());
                    Tmp.v1.trns(e.rotation, e.fin()*20f);
                    Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y , 0.8f*e.fin()+0.1f, 8,16, e.rotation);
                    Tmp.v2.trns(e.rotation, e.fin()*10f);
                    Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y , 0.6f*e.fin()+0.1f,8f*0.75f, 12,  e.rotation);
                    Lines.stroke(6f*e.fout());
                });
                smokeEffect = new Effect(10, e -> {
                    color(e.color);
                    float w = 1.2f + 7 * e.fout();

                    Drawf.tri(e.x, e.y, w, 45f * e.fout(), e.rotation);
                    color(e.color);

                    for(int i : Mathf.signs){
                        Drawf.tri(e.x, e.y, w * 0.9f, 18f * e.fout(), e.rotation + i * 90f);
                    }

                    Drawf.tri(e.x, e.y, w, 4f * e.fout(), e.rotation + 180f);
                });
                range = 145;
                targetRange = 45;
                damage = 120;
                distanceDamageFalloff = 2;
                chainLightning = 2;
                segmentLength = 5;
            }};
        }};
        halley = new ContinuousTurret("halley"){{
            requirements(Category.turret, with(ExoItems.oltuxium, 15, ExoItems.cobolt, 20, ExoItems.quartz, 20));
            range = 100f;
            recoil = 0f;
            squareSprite = false;
            shootEffect = ExoFx.colorBombSmaller;
            smokeEffect = Fx.none;
            heatColor = Color.red;
            outlineColor = ExoPal.empyreanOutline;
            shootY = 4;
            size = 4;
            scaledHealth = 280;
            shootSound = Sounds.none;
            loopSoundVolume = 1f;
            loopSound = Sounds.beamLustre;

            shootWarmupSpeed = 0.08f;
            shootCone = 360f;

            rotateSpeed = 2.5f;
            coolant = consumeCoolant(0.2f);

            consumePower(6f);
            drawer = new DrawTurret("elecian-"){{
                parts.addAll(
                        new RegionPart("-front"){{
                            progress = PartProgress.warmup;
                            moveRot = -12;
                            moveX = 4;
                            mirror = true;
                        }}
                );
            }};
            shootType = new ExoPointLaserBulletType(){{
                hitColor = trailColor = ExoPal.empyreanIndigo;
                color = Color.white;
                sprite = "exogenesis-focal-point-laser";
                beamEffect = Fx.none;
                trailLength = 8;
                damage = 10;
                hitEffect = ExoFx.hitMeltColor;
                smokeEffect = Fx.colorSparkBig;
            }};
        }};
        lunar = new PowerTurret("lunar"){{
            requirements(Category.turret, with(ExoItems.rustyCopper, 420, Items.silicon, 300, ExoItems.osmium, 200, ExoItems.neodymium, 320, ExoItems.lightningStone, 250, ExoItems.vanstariumAlloy, 200, ExoItems.empyreanPlating, 300, ExoItems.litusiumAlloy, 150));
            range = 260f;
            recoil = 3f;
            reload = 100f;
            shootEffect = Fx.shootSmokeSmite;
            heatColor = Color.red;
            outlineColor = ExoPal.empyreanOutline;
            size = 4;
            minWarmup = 0.99f;
            shoot.firstShotDelay = 80;
            shootY = 9;
            scaledHealth = 280;
            cooldownTime = 320;
            shootSound = Sounds.explosionAfflict;
            shootCone = 65f;
            coolant = consumeCoolant(0.2f);
            consumePower(6f);
            drawer = new DrawTurret("genesux-"){{
                parts.add(
                        new RegionPart("-blade"){{
                            progress = PartProgress.charge.curve(Interp.pow2In);
                            moveX = 3.5f;
                            moveY = -4;
                            moveRot = 15;
                            mirror = true;
                        }},
                        new RegionPart("-cell"){{
                            progress = PartProgress.charge.curve(Interp.pow2In);
                            moveY = -2f;
                            moveRot = 7;
                            mirror = true;
                        }}
                );
            }};
            shootType = new BasicBulletType(8f, 207){{
                lifetime = 35f;
                backColor = lightColor = lightningColor = trailColor = hitColor = ExoPal.genesis;
                sprite = "exogenesis-plasma";
                hitSize = 18f;
                width = 45f;
                height = 45;
                smokeEffect = ExoFx.square45_6_45;
                hitEffect = ExoFx.square45_6_45;
                despawnEffect = new Effect(35f, 70f, e -> {
                    Draw.color(e.color, Color.white, e.fout() * 0.7f);
                    for(int i : Mathf.signs){

                        Drawf.tri(e.x, e.y, height * 1.5f * e.fout(), width * 0.885f * e.fout(), e.rotation + i * 90);
                        Drawf.tri(e.x, e.y, height * 0.8f * e.fout(), width * 0.252f * e.fout(), e.rotation + 90 + i * 90);
                    }
                });
                fragBullets = 8;
                fragSpread = 45;
                fragRandomSpread = 0;
                fragBullet = new BasicBulletType(6, 55){{
                    backColor = hitColor = trailColor = ExoPal.genesis;
                    parts.addAll(
                            new FlarePart(){{
                                progress = PartProgress.life;
                                color1 = ExoPal.genesis;
                                spinSpeed = 6;
                                radius = 15;
                                radiusTo = 15;
                                stroke = 2f;
                            }}
                    );
                    trailWidth = 2f;
                    trailLength = 8;
                    homingPower = 0.0889f;
                    homingRange = 170;
                    width = height = 0f;
                    shrinkX = shootY = 0;
                    lifetime = 60;
                    hitEffect = despawnEffect = ExoFx.colorBombSmall;
                }};
            }};
        }};
        magnetar = new LaserTurret("magnetar"){{
            requirements(Category.turret, with(ExoItems.cobolt, 350, Items.silicon, 280, ExoItems.osmium, 200, ExoItems.neodymium, 320, ExoItems.ameythystGeode, 250, ExoItems.iron, 170, ExoItems.empyreanPlating, 200, ExoItems.litusiumAlloy, 150, ExoItems.vastanium, 170, ExoItems.vanstariumAlloy, 180));
            range = 340f;
            recoil = 2f;
            shake = 4f;
            shootEffect = Fx.colorSparkBig;
            smokeEffect = Fx.none;
            heatColor = Color.red;
            outlineColor = ExoPal.genesisOutline;
            cooldownTime = 30;
            reload = 400;
            size = 5;
            minWarmup = 0.85f;
            shootWarmupSpeed = 0.07f;
            scaledHealth = 280;
            shootY = 10;
            shoot.firstShotDelay = 480;
            rotateSpeed = 0.8f;
            firingMoveFract = 0.35f;
            loopSound = ExoSounds.funnylaserloop;
            shootSound = ExoSounds.bigLaserShoot;
            chargeSound = Sounds.chargeVela;
            shootDuration = 800f;
            loopSoundVolume = 1.1f;
            coolant = consumeCoolant(0.2f);
            consumePower(26f);
            drawer = new DrawTurret("genesux-"){{
                parts.addAll(
                        new FlarePart(){{
                            progress = PartProgress.recoil;
                            color1 = ExoPal.genesis;
                            y = 9;
                            spinSpeed = 1.5f;
                            sides = 4;
                            radius = 0;
                            radiusTo = 150;
                            stroke = 2.5f;
                        }},
                        new FlarePart(){{
                            progress = PartProgress.recoil;
                            color1 = ExoPal.genesis;
                            y = 9;
                            spinSpeed = -1.9f;
                            sides = 4;
                            radius = 0;
                            radiusTo = 100;
                            stroke = 2.1f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress =  true;
                            y = 9f;
                            progress = PartProgress.heat;
                            effectColor = ExoPal.genesisDark;
                            effect = ExoFx.singleSpark;
                            height = 33;
                            width = 18;
                            randomEffectRot = 0f;
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.heat;
                            height = 33;
                            width = 18;
                            randomEffectRot = 0f;
                            y = 9f;
                            effect = new MultiEffect(
                            new ParticleEffect() {{
                                particles = 3;
                                cone = 1;
                                layer = 109;
                                length = 80;
                                interp = Interp.circleOut;
                                lifetime = 30;
                                sizeFrom = 4;
                                sizeTo = 0;
                                lightColor = colorFrom = ExoPal.genesis;
                                colorTo = ExoPal.genesisDark;
                            }},
                            new ParticleEffect() {{
                                particles = 3;
                                cone = 1;
                                layer = 109;
                                length = 120;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                lifetime = 20;
                                sizeFrom = 2;
                                sizeTo = 0;
                                lightColor = colorFrom = ExoPal.genesis;
                                colorTo = ExoPal.genesisDark;
                            }},
                            new ParticleEffect() {{
                                particles = 1;
                                line = true;
                                cone = 1;
                                layer = 109;
                                length = 60;
                                lifetime = 20;
                                lenFrom = 15;
                                lenTo = 8;
                                strokeFrom = 0.5f;
                                strokeTo = 1.5f;
                                lightColor = colorFrom = ExoPal.genesis;
                                colorTo = ExoPal.genesis;
                            }}
                            );
                            effectColor = ExoPal.genesis;
                            effectChance = 0.5f;
                        }},
                        //backstar effects
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.recoil;
                            y = -2.5f;
                            effect = new MultiEffect(
                                    new ParticleEffect() {{
                                        particles = 3;
                                        cone = 360;
                                        layer = 109;
                                        length = 80;
                                        interp = Interp.circleOut;
                                        lifetime = 30;
                                        sizeFrom = 4;
                                        sizeTo = 0;
                                        lightColor = colorFrom = ExoPal.genesisLight;
                                        colorTo = ExoPal.genesisDark;
                                    }}
                            );
                            effectColor = ExoPal.genesis;
                            randomEffectRot = 0;
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress =  true;
                            y = -2.5f;
                            progress = PartProgress.recoil;
                            effectColor = ExoPal.genesisDark;
                            effect = ExoFx.randLifeSparkExo;
                            randomEffectRot = 360f;
                            effectChance = 0.1f;
                        }},
                        /*
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.heat;
                            y = -5f;
                            effectColor = ExoPal.genesis;
                            effect = ExoFx.supernovaStarDecay;
                            randomEffectRot = 360;
                            effectChance = 0.5f;
                        }},
                        */
                        //charge effects
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.charge;
                            rotation = 180;
                            y = 9f;
                            effectColor = ExoPal.genesis;
                            effect = new ParticleEffect() {{
                                particles = 2;
                                line = true;
                                rotWithParent = true;
                                cone = 25;
                                length = 60;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                baseLength = -60;
                                lifetime = 10;
                                lenFrom = 7;
                                lenTo = 4;
                                strokeFrom = 0.5f;
                                strokeTo = 1.5f;
                                lightColor = colorFrom = ExoPal.genesis;
                                colorTo = ExoPal.genesisLight;
                            }};
                            randomEffectRot = 0;
                            effectChance = 0.25f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.charge;
                            rotation = 180;
                            y = 9f;
                            effectColor = ExoPal.genesis;
                            effect = new ParticleEffect() {{
                                particles = 1;
                                line = true;
                                rotWithParent = true;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                cone = 65;
                                length = 60;
                                baseLength = -60;
                                lifetime = 24;
                                lenFrom = 5;
                                lenTo = 4;
                                strokeFrom = 0.5f;
                                strokeTo = 1.8f;
                                lightColor = colorFrom = ExoPal.genesis;
                                colorTo = ExoPal.genesisLight;
                            }};
                            randomEffectRot = 0;
                            effectChance = 0.6f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.charge;
                            rotation = 180;
                            y = 9f;
                            effectColor = ExoPal.genesis;
                            effect = new ParticleEffect() {{
                                particles = 1;
                                line = true;
                                rotWithParent = true;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                cone = 10;
                                length = 80;
                                baseLength = -80;
                                lifetime = 28;
                                lenFrom = 15;
                                lenTo = 7;
                                strokeFrom = 0.5f;
                                strokeTo = 1f;
                                lightColor = colorFrom = ExoPal.genesis;
                                colorTo = ExoPal.genesisLight;
                            }};
                            randomEffectRot = 0;
                            effectChance = 0.6f;
                        }},
                        /*
                        new EffectSpawnPart() {{
                            useProgress = mirror = true;
                            progress = PartProgress.heat;
                            x = 4f;
                            effect = new WaveEffect() {{
                                lifetime = 40;
                                interp = Interp.sineOut;
                                strokeFrom = 0;
                                strokeTo = 4;
                                sizeFrom = 45;
                                sizeTo = 0f;
                                lightColor = colorFrom = ExoPal.starBlue;
                                colorTo = ExoPal.genesis;
                            }};
                            effectChance = 0.1f;
                        }},
                        */
                        //Star
                        new ShapePart() {{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            circle = true;
                            moveY = -5;
                            layer = 114;
                            radiusTo = 1.5f;
                            radius = 0f;
                            color = Color.white;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            circle = true;
                            moveY = -5;
                            layer = 110;
                            radiusTo = 2.5f;
                            radius = 0f;
                            color = ExoPal.genesis;
                        }},
                        //recoil
                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            circle = true;
                            moveY = -2.5f;
                            layer = 114;
                            radiusTo = 1.5f;
                            radius = 0f;
                            color = Color.white;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            circle = true;
                            moveY = -2.5f;
                            layer = 110;
                            radiusTo = 2.5f;
                            radius = 0f;
                            color = ExoPal.genesis;
                        }},
                        //StarFront
                        new EffectSpawnPart() {{
                            useProgress =  true;
                            progress = PartProgress.charge;
                            effectColor = ExoPal.genesisDark;
                            y = shootY;
                            height = 3;
                            width = 9;
                            effect = ExoFx.randLifeSparkExo;
                            randomEffectRot = 10f;
                            effectChance = 0.1f;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.charge;
                            circle = true;
                            y = shootY;
                            layer = 114;
                            radiusTo = 1.5f;
                            radius = 0f;
                            color = Color.white;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.charge;
                            circle = true;
                            y = shootY;
                            layer = 110;
                            radiusTo = 3;
                            radius = 0f;
                            color = ExoPal.genesis;
                        }},
                        new RegionPart("-barrel"){{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            outlineLayerOffset = -2;
                            layerOffset = 1;
                            moves.add(new PartMove(PartProgress.charge.delay(0.60f).blend(PartProgress.recoil, 0.5f), 0f, -4f, 0f));
                            moveX = 3f;
                            mirror = true;
                        }},
                        new RegionPart("-body-top"){{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            outlineLayerOffset = -2;
                            layerOffset = 1;
                            moveY = -5f;
                            mirror = false;
                        }},
                        new RegionPart("-body"){{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            moveY = -4f;
                            under = true;
                            mirror = false;
                        }},

                        new RegionPart("-bottom-seg"){{
                            outlineLayerOffset = -2;
                            layerOffset = 1;
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            moveY = -5;
                            moveRot = 9;
                            mirror = true;
                        }},
                        new RegionPart("-bodyseg2"){{
                            outlineLayerOffset = -2;
                            layerOffset = 1;
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            moveRot = -16;
                            moveY = -3;
                            moveX = 3;
                            under = true;
                            mirror = true;
                        }},
                        new RegionPart("-bodyseg1"){{
                            outlineLayerOffset = -2;
                            layerOffset = 1;
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            moveRot = -12;
                            moveY = 2.5f;
                            moveX = 2.5f;
                            under = true;
                            mirror = true;
                        }},
                        new RegionPart("-bottom-barrel"){{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            layerOffset = -1;
                            moveY = -4f;
                            mirror = false;
                        }}
                );
            }};
            shootType = new ContinuousLaserBulletType(){{
                hitColor = ExoPal.genesis;
                layer = Layer.effect;
                damage = 180f;
                pointyScaling = 0.5f;
                length = 340f;
                hitEffect = new MultiEffect(
                        new ParticleEffect(){{
                            line = true;
                            rotWithParent = true;
                            colorFrom = ExoPal.genesisLight;
                            colorTo = ExoPal.genesis;
                            cone = 35;
                            particles = 3;
                            length = 100;
                            lifetime = 21f;
                            lenFrom = 10;
                            lenTo = 7;
                            strokeFrom = 2f;
                            strokeTo = 0.8f;
                        }},
                        new ParticleEffect(){{
                            line = true;
                            rotWithParent = true;
                            colorFrom = ExoPal.genesisLight;
                            colorTo = ExoPal.genesis;
                            cone = 45;
                            particles = 2;
                            length = 85;
                            lifetime = 21f;
                            lenFrom = 10;
                            lenTo = 10;
                            strokeFrom = 2f;
                            strokeTo = 0.8f;
                        }});
                intervalBullet = new LightningBulletType(){{
                    damage = 16;
                    ammoMultiplier = 1f;
                    lightningColor = ExoPal.genesis;
                    lightningLength = 9;
                    lightningLengthRand = 14;
                }};
                intervalRandomSpread = 18;
                intervalBullets = 2;
                bulletInterval = 3f;

                drawSize = 260f;
                pointyScaling = 0.5f;
                shootEffect = new Effect(20,e->{
                    Draw.z(Layer.effect);
                    Draw.color(ExoPal.empyreanIndigo,e.fout());
                    Tmp.v1.trns(e.rotation, e.fin()*20f);
                    Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y , 0.8f*e.fin()+0.1f, 8,16, e.rotation);
                    Tmp.v2.trns(e.rotation, e.fin()*10f);
                    Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y , 0.6f*e.fin()+0.1f,8f*0.75f, 12,  e.rotation);
                    Lines.stroke(6f*e.fout());
                });
                oscScl = 0.5f;
                oscMag = 1.8f;
                width = 3.6f;
                shake = 2f;
                colors = new Color[]{ExoPal.starBlue.cpy().a(.6f), ExoPal.genesisDark.cpy().a(.8f), ExoPal.genesis, Color.white};
                despawnEffect = Fx.none;
            }};
        }};
        neutronMortar = new ItemTurret("neutron-mortar"){{
                requirements(Category.turret, with(ExoItems.rustyCopper, 420, Items.silicon, 300, ExoItems.osmium, 200, ExoItems.neodymium, 320, ExoItems.lightningStone, 250, ExoItems.vanstariumAlloy, 200, ExoItems.empyreanPlating, 300, ExoItems.litusiumAlloy, 150));
                range = 290f;
                recoil = 3f;
                reload = 450f;
                shake = 4f;
                rotateSpeed = 0.4f;
                shootEffect = Fx.shootSmokeSmite;
                heatColor = Color.red;
                outlineColor = ExoPal.genesisOutline;
                size = 7;
                shootY = 18;
                scaledHealth = 280;
                cooldownTime = 320;
                shootSound = Sounds.shootConquer;
                shootCone = 35f;
                minWarmup = 0.85f;
                shootWarmupSpeed = 0.02f;
                drawer = new DrawTurret("genesux-"){{
                    parts.addAll(
                            new RegionPart("-body"){{
                                progress = PartProgress.warmup;
                                outlineLayerOffset = -2;
                                layerOffset = 1;
                                mirror = false;
                            }},
                            new RegionPart("-side"){{
                                progress = PartProgress.warmup;
                                moveX = -2f;
                                moves.add(new PartMove(PartProgress.recoil, -2.5f, 0f, 0f));
                                mirror = true;
                            }},
                            new RegionPart("-barrel"){{
                                progress = PartProgress.warmup;
                                under = true;
                                moves.add(new PartMove(PartProgress.recoil, 0f, -10f, 0f));
                                moveY = 10f;
                                mirror = false;
                            }}
                    );
                }};
                coolant = consumeCoolant(0.2f);
                consumePower(6f);
                ammo(
                        ExoItems.axionCell, new ArtilleryBulletType(3.5f, 650, "shell") {{
                            hitEffect = despawnEffect = new MultiEffect(ExoFx.neutronMorterShockWave, ExoFx.empyreanStarHitLarge, ExoFx.odinNukeExplosion);
                            knockback = 8f;
                            lifetime = 140f;
                            height = 39f;
                            width = 37f;
                            splashDamageRadius = 65f;
                            splashDamage = 1150f;
                            scaledSplashDamage = true;
                            backColor = hitColor = trailColor = ExoPal.genesis;
                            frontColor = Color.white;
                            ammoMultiplier = 1f;
                            hitSound = Sounds.explosionTitan;

                            status = StatusEffects.blasted;
                            trailLength = 32;
                            trailWidth = 5.35f;
                            trailSinScl = 2.5f;
                            trailSinMag = 0.5f;
                            trailEffect = Fx.none;
                            despawnShake = 7f;

                            shootEffect = Fx.shootTitan;
                            smokeEffect = Fx.shootSmokeTitan;

                            trailInterp = v -> Math.max(Mathf.slope(v), 0.8f);
                            shrinkX = 0.2f;
                            shrinkY = 0.1f;
                            buildingDamageMultiplier = 0.3f;
                        }}
                );
            }};
        biltzar = new LaserTurret("blitzar"){{
            requirements(Category.turret, with(ExoItems.cobolt, 350, Items.silicon, 280, ExoItems.osmium, 200, ExoItems.neodymium, 320, ExoItems.ameythystGeode, 250, ExoItems.iron, 170, ExoItems.empyreanPlating, 200, ExoItems.litusiumAlloy, 150, ExoItems.vastanium, 170, ExoItems.vanstariumAlloy, 180));
            range = 550f;
            recoil = 2f;
            shake = 4f;
            shootEffect = Fx.colorSparkBig;
            smokeEffect = Fx.none;
            heatColor = Color.red;
            outlineColor = ExoPal.genesisOutline;
            cooldownTime = 30;
            reload = 400;
            size = 7;
            minWarmup = 0.85f;
            shootWarmupSpeed = 0.07f;
            scaledHealth = 280;
            shootY = 10;
            shoot.firstShotDelay = 220;
            shootDuration = 800;
            firingMoveFract = 0.35f;
            rotateSpeed = 0.5f;
            loopSound = ExoSounds.funnylaserloop;
            shootSound = ExoSounds.bigLaserShoot;
            chargeSound = Sounds.acceleratorCharge;
            loopSoundVolume = 1.1f;
            coolant = consumeCoolant(0.2f);
            consumePower(26f);
            drawer = new DrawTurret("genesux-"){{
                parts.addAll(
                        new EffectSpawnPart() {{
                            useProgress =  true;
                            y = -2f;
                            progress = PartProgress.charge;
                            effectColor = ExoPal.genesisDark;
                            effect = ExoFx.singleSparkIn;
                            height = 3;
                            width = 3;
                            randomEffectRot = 360f;
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress =  true;
                            y = -2f;
                            progress = PartProgress.charge;
                            effectColor = ExoPal.genesisDark;
                            effect = ExoFx.singleSparkLongIn;
                            height = 3;
                            width = 3;
                            randomEffectRot = 360f;
                            effectChance = 0.2f;
                        }},

                        new EffectSpawnPart() {{
                            useProgress =  true;
                            y = 9f;
                            progress = PartProgress.heat;
                            effectColor = ExoPal.genesisDark;
                            effect = ExoFx.singleSpark;
                            height = 33;
                            width = 18;
                            randomEffectRot = 0f;
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.heat;
                            height = 33;
                            width = 18;
                            randomEffectRot = 0f;
                            y = 9f;
                            effect = new MultiEffect(
                                    new ParticleEffect() {{
                                        particles = 1;
                                        cone = 1;
                                        layer = 109;
                                        length = 120;
                                        interp = Interp.circleOut;
                                        sizeInterp = Interp.pow5In;
                                        lifetime = 20;
                                        sizeFrom = 3;
                                        sizeTo = 0;
                                        lightColor = colorFrom = ExoPal.genesis;
                                        colorTo = ExoPal.genesisDark;
                                    }},
                                    new ParticleEffect() {{
                                        particles = 1;
                                        line = true;
                                        cone = 1;
                                        layer = 109;
                                        length = 140;
                                        lifetime = 20;
                                        interp = Interp.circleOut;
                                        lenFrom = 15;
                                        lenTo = 8;
                                        strokeFrom = 2.5f;
                                        strokeTo = 0.5f;
                                        lightColor = colorFrom = ExoPal.genesisLight;
                                        colorTo = ExoPal.genesisTitan;
                                    }}
                            );
                            effectColor = ExoPal.genesis;
                            effectChance = 0.5f;
                        }},
                        //backstar effects
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.recoil;
                            y = -2f;
                            effect = new MultiEffect(
                                    new ParticleEffect() {{
                                        particles = 1;
                                        cone = 360;
                                        layer = 109;
                                        length = 80;
                                        interp = Interp.circleOut;
                                        lifetime = 30;
                                        sizeFrom = 3;
                                        sizeTo = 0;
                                        lightColor = colorFrom = ExoPal.genesisLight;
                                        colorTo = ExoPal.genesisTitan;
                                    }}
                            );
                            effectColor = ExoPal.genesis;
                            randomEffectRot = 0;
                            effectChance = 0.1f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress =  true;
                            y = -2f;
                            mirror = true;
                            progress = PartProgress.recoil;
                            effectColor = ExoPal.genesisTitan;
                            effect = ExoFx.randLifeSparkExo;
                            rotation = 90;
                            randomEffectRot = 0f;
                            effectChance = 0.3f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress =  true;
                            y = -2f;
                            mirror = true;
                            progress = PartProgress.recoil;
                            effectColor = ExoPal.genesisTitan;
                            effect = ExoFx.singleSpark;
                            randomEffectRot = 360f;
                            effectChance = 0.5f;
                        }},
                        //Star
                        new ShapePart() {{
                            progress = PartProgress.charge;
                            circle = true;
                            y = -2;
                            layer = 114;
                            radiusTo = 1.5f;
                            radius = 0f;
                            color = Color.white;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.charge;
                            circle = true;
                            y = -2;
                            layer = 110;
                            radiusTo = 2.5f;
                            radius = 0f;
                            color = ExoPal.genesisTitan;
                        }},
                        //recoil
                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            circle = true;
                            y = -2;
                            layer = 114;
                            radiusTo = 0;
                            radius = 2f;
                            color = Color.white;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            circle = true;
                            y = -2;
                            layer = 110;
                            radiusTo = 0f;
                            radius = 3f;
                            color = ExoPal.genesisTitan;
                        }},

                        new RegionPart("-body"){{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            layerOffset = 1;
                            outlineLayerOffset = -2;
                            mirror = false;
                        }},

                        new RegionPart("-front"){{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            moveY = 4.5f;
                            mirror = false;
                        }},
                        new RegionPart("-wing"){{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            moveRot = 26;
                            x = -9;
                            y = -11;
                            mirror = true;
                        }},
                        new RegionPart("-back"){{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            moveY = -4.5f;
                            mirror = false;
                        }},
                        new RegionPart("-bit"){{
                            progress = PartProgress.charge.blend(PartProgress.recoil, 0.5f);
                            mirror = true;
                            moveRot = 26;
                            x = -9;
                            y = -11;
                        }}
                );
            }};
            shootType = new ContinuousLaserBulletType(){{
                hitColor = ExoPal.genesisTitan;
                layer = Layer.effect;
                damage = 180f;
                pointyScaling = 0.5f;
                length = 550f;
                hitEffect = new MultiEffect(
                        new ParticleEffect(){{
                            line = true;
                            rotWithParent = true;
                            colorFrom = ExoPal.genesisLight;
                            colorTo = ExoPal.genesisTitan;
                            cone = 35;
                            particles = 3;
                            length = 100;
                            lifetime = 21f;
                            lenFrom = 10;
                            lenTo = 7;
                            strokeFrom = 2f;
                            strokeTo = 0.8f;
                        }},
                        new ParticleEffect(){{
                            line = true;
                            rotWithParent = true;
                            colorFrom = ExoPal.genesisLight;
                            colorTo = ExoPal.genesisTitan;
                            cone = 45;
                            particles = 2;
                            length = 85;
                            lifetime = 21f;
                            lenFrom = 10;
                            lenTo = 10;
                            strokeFrom = 2f;
                            strokeTo = 0.8f;
                        }});
                intervalBullet = new LightningBulletType(){{
                    damage = 16;
                    ammoMultiplier = 1f;
                    lightningColor = ExoPal.genesisTitan;
                    lightningLength = 9;
                    lightningLengthRand = 14;
                }};
                intervalRandomSpread = 18;
                intervalBullets = 2;
                bulletInterval = 3f;

                drawSize = 260f;
                pointyScaling = 0.5f;
                shootEffect = new Effect(20,e->{
                    Draw.z(Layer.effect);
                    Draw.color(ExoPal.empyreanIndigo,e.fout());
                    Tmp.v1.trns(e.rotation, e.fin()*20f);
                    Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y , 0.8f*e.fin()+0.1f, 8,16, e.rotation);
                    Tmp.v2.trns(e.rotation, e.fin()*10f);
                    Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y , 0.6f*e.fin()+0.1f,8f*0.75f, 12,  e.rotation);
                    Lines.stroke(6f*e.fout());
                });
                oscScl = 0.5f;
                oscMag = 1.8f;
                width = 3.6f;
                shake = 2f;
                colors = new Color[]{ExoPal.genesisTitan.cpy().a(.6f), ExoPal.genesis.cpy().a(.8f), ExoPal.genesisLight, Color.white};
                despawnEffect = Fx.none;
        }};
        }};
        supernova = new LiquidTurret("supernova"){{
            requirements(Category.turret, with(ExoItems.cobolt, 400, ExoItems.rustyCopper, 300, ExoItems.osmium, 350, ExoItems.thermoCore, 300, ExoItems.iron, 400, ExoItems.neodymium, 200, ExoItems.vanstariumAlloy, 180, ExoItems.empyreanPlating, 150, ExoItems.litusiumAlloy, 250));
            range = 500f;
            squareSprite = false;
            loopSound = Sounds.none;
            extinguish = false;
            recoil = 0f;
            reload = 650f;
            shake = 4f;
            heatColor = Color.red;
            outlineColor = ExoPal.genesisOutline;
            size = 7;
            scaledHealth = 300;
            cooldownTime = 320;
            shoot.firstShotDelay = 100;
            liquidCapacity = 40f;
            moveWhileCharging = false;
            shootEffect = ExoFx.supernovaBlast;
            chargeSound = Sounds.acceleratorCharge;
            shootSound = Sounds.explosionReactorNeoplasm;

            warmupMaintainTime = 30f;
            minWarmup = 0.96f;
            shootWarmupSpeed = 0.03f;
            shootY = -4.75f;
            rotateSpeed = 1.5f;
            unitSort = UnitSorts.strongest;
            coolant = consume(new ConsumeLiquid(Liquids.cryofluid, 15f / 60f));
            consumePower(90f);
            drawer = new DrawTurret("genesux-"){{
                parts.addAll(
                new RegionPart("-glow") {{
                    progress = PartProgress.charge.add(-0.2f).add(p -> Mathf.sin(9f, 0.2f) * p.warmup);
                    color = Color.valueOf("000000");
                    colorTo = Color.red;
                    blending = Blending.additive;
                    outline = mirror = false;
                }},
                /*
                new EffectSpawnPart() {{
                    useProgress = true;
                    progress = PartProgress.charge;
                    y = -4.75f;
                   effectColor = ExoPal.genesis;
                   randomEffectRot = 360;
                   effectChance = 0.5f;
                }},
                new EffectSpawnPart() {{
                    useProgress = true;
                    y = -4.75f;
                    effectColor = ExoPal.genesis;
                    effect = ExoFx.singleSpark;
                    randomEffectRot = 360;
                    effectChance = 0.5f;
                }},
                new EffectSpawnPart() {{
                    useProgress = mirror = true;
                   progress = PartProgress.charge;
                    x = 4f;
                    effect = ExoFx.supernovaSpark;
                    effectChance = 0.5f;
                }},
                new ShapePart() {{
                    circle = true;
                    y = -4.75f;
                    layer = 114;
                    radiusTo = 1;
                    radius = 0.3f;
                    color = Color.white;
                }},
                new ShapePart() {{
                    circle = true;
                    y = -4.75f;
                    layer = 110;
                    radiusTo = 3;
                    radius = 0.45f;
                    color = ExoPal.genesis;
                }},
                */
                new RegionPart("-bodySide"){{
                    progress = PartProgress.warmup;
                    moveX = 6.5f;
                    mirror = under = true;
                }},
                new RegionPart("-backWing"){{
                    progress = PartProgress.warmup;
                    moveX = 12.5f;
                    moveY = -24.5f;
                    moveRot = 80;
                    under = mirror = true;
                }},
                new RegionPart("-backWing"){{
                    progress = PartProgress.warmup;
                    moveX = 6.5f;
                    moveY = -20.5f;
                    moveRot = 25;
                    under = mirror = true;
                }},
                new RegionPart("-backWing"){{
                    progress = PartProgress.warmup;
                    moveY = -17.5f;
                    under = mirror = true;
                }},
                new RegionPart("-wing"){{
                    progress = PartProgress.warmup;
                    y = -8.5f;
                    x = 14.25f;
                    moveRot = -10;
                    moveX = 4.5f;
                    under = mirror = true;
                }},
                new RegionPart("-bodySidePlate"){{
                    progress = PartProgress.warmup;
                    moveX = 4.5f;
                    mirror = true;
                }}
                );
            }};
            ammo(
            Liquids.hydrogen, new StarBulletType(1f, 225){{
                radius = 20;
                hitSound = Sounds.explosionReactor;
                realColor = hitColor = trailColor = ExoPal.cronusRed;
                rotationSpeed = 80;
                homingRange = 150;
                homingPower = 0.01f;

                trailRotation = true;
                lifetime = 400f;
                swirlEffects = 2;
                swirlEffect = ExoFx.redStarSwirl;
                splashDamage = 100;
                splashDamageRadius = 50;
                despawnHit = true;
                chargeEffect = new MultiEffect(ExoFx.starChargeRed);
                shootEffect = new MultiEffect(ExoFx.blastExplosionColor, ExoFx.hitEmpColorSpark);
                hitEffect = despawnEffect = ExoFx.hitEmpColorSpark;
                fragOnHit = false;
                fragLifeMin = 1f;
                fragBullets = 1;
                fragBullet = new BasicBulletType(){{
                    width = height = 0.001f;
                    instantDisappear = true;
                    fragLifeMin = 1f;
                    fragBullets = 1;
                    despawnUnit = new MissileUnitType("RedStarDeath") {{
                        speed = 0f;
                        maxRange = 1f;
                        lifetime = 125f;
                        lowAltitude = true;
                        drawCell = false;
                        isEnemy = false;
                        targetable = false;
                        hittable = false;
                        engineSize = 0f;
                        rotateSpeed = 0f;
                        missileAccelTime = 20f;
                        loopSound = Sounds.loopThoriumReactor;
                        deathSound = Sounds.explosionReactor;
                        parts.addAll(
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 110;
                                    radiusTo = 1;
                                    radius = 13f;
                                    color = Color.white;
                                }},
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 109;
                                    radiusTo = 3;
                                    radius = 20f;
                                    color = hitColor;
                                }},
                                new HoverPart() {{
                                    color = ExoPal.cronusRed;
                                    circles = 3;
                                    sides = 360;
                                    stroke = 3;
                                    phase = 50;
                                    radius = 38f;
                                    mirror = false;
                                    layer = Layer.effect;
                                    y = 0;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 80;
                                        lifetime = 30;
                                        interp = Interp.sineOut;
                                        sizeFrom = 6;
                                        sizeTo = 0;
                                        lightColor = colorFrom = ExoPal.cronusRed;
                                        colorTo = Color.valueOf("af041d");
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.6f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 60;
                                        lifetime = 40;
                                        interp = Interp.sineOut;
                                        sizeFrom = 3;
                                        sizeTo = 0;
                                        lightColor = colorFrom = hitColor;
                                        colorTo = Color.valueOf("af041d");
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.9f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = ExoFx.supernovaStarDecay;
                                    effectColor = hitColor;
                                    randomEffectRot = 0;
                                    effectChance = 1f;
                                }}
                        );
                        health = 1;
                        weapons.add(new Weapon() {{
                            shootCone = 360f;
                            mirror = false;
                            targetGround = targetAir = false;
                            reload = 1f;
                            y = shootY = 0;
                            deathExplosionEffect = shootEffect;
                            shootOnDeath = true;
                            shake = 10f;
                            bullet = new ExplosionBulletType(450f, 60f) {{
                                hitColor = ExoPal.cronusRed;
                                splashDamagePierce = true;
                                shootEffect = new MultiEffect(Fx.titanSmoke, ExoFx.PrometheusSmoke, ExoFx.empyreanExplosion, ExoFx.starExplodeRed, Fx.colorSpark);
                                collidesGround = true;
                                collidesTiles = false;
                            }};
                        }});
                    }};
                        }};
                intervalBullet = new FireBulletType(0.3f,75) {{
                    lifetime = 30;
                    radius = 6;
                    drag = -0.0001f;
                    colorFrom = ExoPal.cronusRedlight;
                    colorMid = ExoPal.cronusRed;
                    colorTo = ExoPal.cronusRedDark;
                }};
                intervalBullets = 3;
                bulletInterval = 2;
                trailSinScl = 6;
                trailSinMag = 0.3f;
                trailParam = 5;
                trailLength = 10;
                trailWidth = 3.5f;
            }},
            ExoLiquids.helium, new StarBulletType(1.3f, 425){{
                radius = 25;
                hitSound = Sounds.explosionReactor;
                realColor = hitColor = trailColor = ExoPal.starYellow;
                trailRotation = true;
                lifetime = 350f;
                homingRange = 150;
                homingPower = 0.01f;
                splashDamage = 150;
                splashDamageRadius = 50;
                despawnHit = true;
                rotationSpeed = 90;
                swirlEffect = ExoFx.yellowStarSwirl;
                chargeEffect = new MultiEffect(ExoFx.starChargeYellow);
                shootEffect = new MultiEffect(ExoFx.blastExplosionColor, ExoFx.hitEmpColorSpark);
                despawnEffect = hitEffect = ExoFx.hitEmpColorSpark;
                fragOnHit = false;
                fragLifeMin = 1f;
                fragBullets = 1;
                fragBullet = new BasicBulletType(){{
                    width = height = 0.001f;
                    instantDisappear = true;
                    fragLifeMin = 1f;
                    fragBullets = 1;
                    despawnUnit = new MissileUnitType("YellowStarDeath") {{
                        speed = 0f;
                        maxRange = 1f;
                        lifetime = 160f;
                        lowAltitude = true;
                        drawCell = false;
                        isEnemy = false;
                        targetable = false;
                        hittable = false;
                        engineSize = 0f;
                        rotateSpeed = 0f;
                        missileAccelTime = 0f;
                        loopSound = Sounds.loopThoriumReactor;
                        deathSound = Sounds.explosionReactor;
                        parts.addAll(
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 110;
                                    radiusTo = 1;
                                    radius = 13f;
                                    color = Color.white;
                                }},
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 109;
                                    radiusTo = 3;
                                    radius = 25f;
                                    color = ExoPal.starYellow;
                                }},
                                new HoverPart() {{
                                    color = ExoPal.starYellow;
                                    circles = 3;
                                    sides = 360;
                                    stroke = 3;
                                    phase = 50;
                                    radius = 42f;
                                    mirror = false;
                                    layer = Layer.effect;
                                    y = 0;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 100;
                                        baseLength = 20;
                                        lifetime = 30;
                                        interp = Interp.sineOut;
                                        sizeFrom = 6;
                                        sizeTo = 0;
                                        lightColor = colorFrom = ExoPal.starYellow;
                                        colorTo = Color.valueOf("ff8428");
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.6f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 80;
                                        baseLength = 20;
                                        lifetime = 40;
                                        interp = Interp.sineOut;
                                        sizeFrom = 3;
                                        sizeTo = 0;
                                        lightColor = colorFrom = ExoPal.starYellow;
                                        colorTo = Color.valueOf("ff8428");
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.9f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = ExoFx.supernovaStarDecay;
                                    effectColor = hitColor;
                                    randomEffectRot = 0;
                                    effectChance = 1f;
                                }}
                                );
                                health = 1;
                                weapons.add(new Weapon() {{
                                    shootCone = 360f;
                                    mirror = false;
                                    targetGround = targetAir = false;
                                    reload = 1f;
                                    y = shootY = 0;
                                    deathExplosionEffect = shootEffect;
                                    shootOnDeath = true;
                                    shake = 10f;
                                    bullet = new ExplosionBulletType(565f, 70f) {{
                                        hitColor = ExoPal.starYellow;
                                        splashDamagePierce = true;
                                        shootEffect = new MultiEffect(Fx.titanSmoke, ExoFx.PrometheusSmoke, ExoFx.empyreanExplosion, ExoFx.starExplodeTest, Fx.colorSpark);
                                        collidesGround = true;
                                        collidesTiles = false;
                                    }};
                                }});
                            }};
                        }};
                intervalBullet = new ChainLightningBulletType() {{
                    lightningColor = ExoPal.starYellow;
                    range = 180;
                    targetRange = 150;
                    hitSound = Sounds.none;
                    damage = 80;
                    width = 11;
                    distanceDamageFalloff = 4;
                    chainLightning = 1;
                    segmentLength = 1;
                }};
                intervalBullets = 2;
                bulletInterval = 3;
                trailSinScl = 6;
                trailSinMag = 0.3f;
                trailParam = 5;
                trailLength = 10;
                trailWidth = 3.5f;
            }},
            Liquids.ozone, new StarBulletType(1.3f, 535){{
                radius = 28;
                hitSound = Sounds.explosionReactor;
                realColor = hitColor = trailColor = ExoPal.starWhite;
                trailRotation = true;
                lifetime = 350f;
                homingRange = 150;
                homingPower = 0.01f;
                splashDamage = 150;
                splashDamageRadius = 50;
                despawnHit = true;
                rotationSpeed = 100;
                swirlEffect = ExoFx.whiteStarSwirl;
                chargeEffect = new MultiEffect(ExoFx.starChargeWhite);
                shootEffect = new MultiEffect(ExoFx.blastExplosionColor, ExoFx.hitEmpColorSpark);
                despawnEffect = hitEffect = ExoFx.hitEmpColorSpark;
                fragOnHit = false;
                fragLifeMin = 1f;
                fragBullets = 1;
                intervalBullets = 1;
                bulletInterval = 4;
                fragBullet = new BasicBulletType(){{
                    width = height = 0.001f;
                    instantDisappear = true;
                    fragLifeMin = 1f;
                    fragBullets = 1;
                    despawnUnit = new MissileUnitType("whiteStarDeath") {{
                        speed = 0f;
                        maxRange = 1f;
                        lifetime = 180f;
                        lowAltitude = true;
                        drawCell = false;
                        isEnemy = false;
                        targetable = false;
                        hittable = false;
                        engineSize = 0f;
                        rotateSpeed = 0f;
                        missileAccelTime = 0f;
                        loopSound = Sounds.loopThoriumReactor;
                        deathSound = Sounds.explosionReactor;
                        parts.addAll(
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 110;
                                    radiusTo = 3;
                                    radius = 13f;
                                    color = Color.white;
                                }},
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 109;
                                    radiusTo = 5;
                                    radius = 28f;
                                    color = ExoPal.starWhite;
                                }},
                                new HoverPart() {{
                                    color = ExoPal.starWhite;
                                    circles = 3;
                                    sides = 360;
                                    stroke = 4;
                                    phase = 70;
                                    radius = 49f;
                                    mirror = false;
                                    layer = Layer.effect;
                                    y = 0;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 110;
                                        baseLength = 20;
                                        lifetime = 30;
                                        interp = Interp.sineOut;
                                        sizeFrom = 6;
                                        sizeTo = 0;
                                        lightColor = colorFrom = ExoPal.starWhite;
                                        colorTo = Color.valueOf("a1b9e9");
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.6f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 90;
                                        baseLength = 20;
                                        lifetime = 40;
                                        interp = Interp.sineOut;
                                        sizeFrom = 3;
                                        sizeTo = 0;
                                        lightColor = colorFrom = ExoPal.starWhite;
                                        colorTo = Color.valueOf("a1b9e9");
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.9f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = ExoFx.supernovaStarDecay;
                                    effectColor = hitColor;
                                    randomEffectRot = 0;
                                    effectChance = 1f;
                                }}
                        );
                        health = 1;
                        weapons.add(new Weapon() {{
                            shootCone = 360f;
                            mirror = false;
                            targetGround = targetAir = false;
                            reload = 1f;
                            y = shootY = 0;
                            deathExplosionEffect = shootEffect;
                            shootOnDeath = true;
                            shake = 10f;
                            bullet = new ExplosionBulletType(645f, 70f) {{
                                hitColor = ExoPal.starWhite;
                                splashDamagePierce = true;
                                shootEffect = new MultiEffect(Fx.titanSmoke, ExoFx.PrometheusSmoke, ExoFx.empyreanExplosion, ExoFx.starExplodeTest, Fx.colorSpark);
                                collidesGround = true;
                                collidesTiles = false;
                            }};
                        }});
                    }};
                }};
                intervalBullet = new BasicBulletType(2f, 100){{
                    width = height = 7f;
                    sprite = "exogenesis-plasma";
                    shrinkY = shrinkX = 0f;
                    pierce = true;
                    pierceCap = 3;
                    drag = -0.03f;
                    hitEffect = despawnEffect = ExoFx.blastExplosionColor;
                    backColor = trailColor = hitColor = ExoPal.starWhite;
                    frontColor = lightningColor = lightColor = hitColor;
                    trailLength = 13;
                    homingRange = 200f;
                    homingPower = 0.07f;
                    status = StatusEffects.melting;
                    statusDuration = 60f;
                }};
            }},
            ExoLiquids.impurePlasma, new StarBulletType(1.3f, 585){{
                radius = 18;
                hitSound = Sounds.explosionReactor;
                realColor = hitColor = trailColor = ExoPal.radGreen;
                trailRotation = true;
                rotationSpeed = 60;
                parts.addAll(
                        new FlarePart(){{
                            progress = PartProgress.life;
                            color1 = ExoPal.radGreen;
                            spinSpeed = 13;
                            sides = 2;
                            radius = 16;
                            radiusTo = 16;
                            stroke = 4f;
                        }}
                );
                lifetime = 350f;
                homingRange = 150;
                homingPower = 0.04f;
                splashDamage = 150;
                splashDamageRadius = 50;
                swirlEffects = 3;
                swirlEffect = ExoFx.strangeStarSwirl;
                despawnHit = true;
                rotationSpeed = 100;
                chargeEffect = new MultiEffect(ExoFx.starChargeGreen);
                shootEffect = new MultiEffect(ExoFx.blastExplosionColor, ExoFx.hitEmpColorSpark);
                despawnEffect = hitEffect = ExoFx.hitEmpColorSpark;
                fragOnHit = false;
                fragLifeMin = 1f;
                fragBullets = 1;
                intervalBullets = 1;
                bulletInterval = 10;
                fragBullet = new BasicBulletType(){{
                    width = height = 0.001f;
                    instantDisappear = true;
                    fragLifeMin = 1f;
                    fragBullets = 1;
                    despawnUnit = new MissileUnitType("strangeStarDeath") {{
                        speed = 0f;
                        maxRange = 1f;
                        lifetime = 120f;
                        lowAltitude = true;
                        drawCell = false;
                        isEnemy = false;
                        targetable = false;
                        hittable = false;
                        engineSize = 0f;
                        rotateSpeed = 0f;
                        missileAccelTime = 0f;
                        loopSound = Sounds.loopThoriumReactor;
                        deathSound = Sounds.explosionReactor;
                        parts.addAll(
                        new ShapePart() {{
                            circle = true;
                            progress = PartProgress.life;
                            y = 0f;
                            layer = 110;
                            radiusTo = 3;
                            radius = 13f;
                            color = Color.white;
                        }},
                        new ShapePart() {{
                            circle = true;
                            progress = PartProgress.life;
                            y = 0f;
                            layer = 109;
                            radiusTo = 5;
                            radius = 18f;
                            color = hitColor;
                        }},
                        new HoverPart() {{
                            color = ExoPal.radGreen;
                            circles = 3;
                            sides = 360;
                            stroke = 2;
                            phase = 30;
                            radius = 49f;
                            mirror = false;
                            layer = Layer.effect;
                            y = 0;
                        }},
                        new EffectSpawnPart() {{
                            useProgress =  false;
                            mirror = true;
                            effectColor = ExoPal.radGreen;
                            effect = ExoFx.randLifeSparkExo;
                            rotation = 90;
                            randomEffectRot = 0f;
                            effectChance = 0.3f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = false;
                            y = 0f;
                            effect = new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                particles = 3;
                                length = 110;
                                baseLength = 20;
                                lifetime = 30;
                                interp = Interp.sineOut;
                                sizeFrom = 6;
                                sizeTo = 0;
                                lightColor = colorFrom = ExoPal.radGreen;
                                colorTo = Color.valueOf("15bd6d");
                            }};
                            effectColor = hitColor;
                            randomEffectRot = 360;
                            effectChance = 0.6f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = false;
                            y = 0f;
                            effect = new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                particles = 1;
                                length = 90;
                                baseLength = 20;
                                lifetime = 40;
                                interp = Interp.sineOut;
                                sizeFrom = 3;
                                sizeTo = 0;
                                lightColor = colorFrom = ExoPal.radGreen;
                                colorTo = Color.valueOf("15bd6d");
                            }};
                            effectColor = hitColor;
                            randomEffectRot = 360;
                            effectChance = 1f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = false;
                            y = 0f;
                            effect = ExoFx.strangeStarSparks;
                            effectColor = ExoPal.radGreen;
                            randomEffectRot = 0;
                            effectChance = 1f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = false;
                            y = 0f;
                            effect = ExoFx.strangeStarSparks;
                            effectColor = ExoPal.radGreen;
                            randomEffectRot = 0;
                            rotation = 180;
                            effectChance = 1f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = false;
                            y = 0f;
                            effect = ExoFx.supernovaStarDecay;
                            effectColor = ExoPal.radGreen;
                            randomEffectRot = 0;
                            effectChance = 1f;
                        }});
                        health = 1;
                        weapons.add(new Weapon() {{
                            shootCone = 360f;
                            mirror = false;
                            targetGround = targetAir = false;
                            reload = 1f;
                            y = shootY = 0;
                            deathExplosionEffect = shootEffect;
                            shootOnDeath = true;
                            shake = 10f;
                            bullet = new ExplosionBulletType(645f, 70f) {{
                                hitColor = ExoPal.radGreen;
                                splashDamagePierce = true;
                                fragBullets = 2;
                                fragLifeMin = 1;
                                fragRandomSpread = 0;
                                fragSpread = 180;
                                fragBullet = new RailBulletType(){{
                                    length = 1000;
                                    damage = 3250f;
                                    pierceArmor = true;
                                    pierce = true;
                                    shootEffect = ExoFx.ullarTipHit;
                                    hitColor = ExoPal.radGreen;
                                    hitEffect = ExoFx.coloredHitLarge;
                                    pierceDamageFactor = 1f;
                                    smokeEffect = Fx.colorSpark;
                                    endEffect = new Effect(32f, e -> {
                                        clipSize = 140;
                                        color(e.color);
                                        Drawf.tri(e.x, e.y, e.fout() * 12f, 25f, e.rotation);
                                        color(Color.white);
                                        Drawf.tri(e.x, e.y, e.fout() * 6f, 19f, e.rotation);
                                    });
                                    lineEffect = new Effect(20f, e -> {
                                        clipSize = 140;
                                        if(!(e.data instanceof Vec2 v)) return;

                                        color(e.color);
                                        stroke(e.fout() * 1.1f + 0.6f);

                                        Fx.rand.setSeed(e.id);
                                        for(int i = 0; i < 7; i++){
                                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                                        }
                                        e.scaled(32f, b -> {
                                            stroke(b.fout() * 12f);
                                            color(e.color);
                                            Lines.line(e.x, e.y, v.x, v.y);
                                        });
                                        e.scaled(32f, b -> {
                                            stroke(b.fout() * 8f);
                                            color(Color.white);
                                            Lines.line(e.x, e.y, v.x, v.y);
                                        });
                                    });
                                }};
                                shootEffect = new MultiEffect(Fx.titanSmoke, ExoFx.PrometheusSmoke, ExoFx.empyreanExplosion, ExoFx.starExplodeTest, Fx.colorSpark);
                                collidesGround = true;
                                collidesTiles = false;
                            }};
                        }});
                    }};
                }};
                /*
                intervalBullet = new ExoRailBulletType(){{
                    length = 400;
                    damage = 250f;
                    pierceArmor = true;
                    pierce = true;
                    pierceCap = 10;
                    damageType = radiation;
                    hitColor = ExoPal.radGreen;
                    hitEffect = ExoFx.coloredHitLarge;
                    pierceDamageFactor = 0.1f;
                    smokeEffect = Fx.colorSpark;
                    endEffect = new Effect(22f, e -> {
                        clipSize = 140;
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 7f, 25f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 4f, 19f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        clipSize = 140;
                        if(!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for(int i = 0; i < 7; i++){
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(22f, b -> {
                            stroke(b.fout() * 7f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(22f, b -> {
                            stroke(b.fout() * 4f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};

                 */
            }},
            ExoLiquids.coldPlasma, new StarBulletType(1.3f, 660){{
                radius = 28;
                trailWidth = 9.5f;
                trailLength = 57;
                trailSinScl = 3;
                trailSinMag = 0.4f;
                trailParam = 3.5f;
                chargeEffect = new MultiEffect(ExoFx.starChargeBlue);
                swirlEffect = ExoFx.blueStarSwirl;
                realColor = trailColor = hitColor = lightColor = lightningColor = ExoPal.genesis;
                scaleLife = false;
                hitSound = Sounds.explosionArtilleryShockBig;
                homingRange = 150;
                homingPower = 0.01f;
                splashDamageRadius = 80f;
                splashDamage = 170;
                despawnHit = true;
                intervalBullets = 1;
                bulletInterval = 4;
                intervalBullet = new FancyLaserBulletType(){{
                    damage = 175f;
                    sideAngle = 40f;
                    sideWidth = 1.5f;
                    sideLength = 30f;
                    width = 35f;
                    length = 80f;
                    colors = new Color[]{ExoPal.genesisDark.cpy().a(0.4f), ExoPal.genesis, Color.white};
                    hitEffect = ExoFx.coloredHitLarge;
                    hitColor = ExoPal.genesis;
                    shootEffect = ExoFx.colorBombSmall;
                }};
                pierce = false;
                collides = true;
                lifetime = 350;
                despawnEffect = hitEffect = ExoFx.hitEmpColorSpark;
                fragOnHit = false;
                fragLifeMin = 1f;
                fragBullets = 1;
                fragBullet = new BasicBulletType(){{
                    width = height = 0.001f;
                    instantDisappear = true;
                    fragLifeMin = 1f;
                    fragBullets = 1;
                    despawnUnit = new MissileUnitType("blueStarDeath") {{
                        speed = 0f;
                        maxRange = 1f;
                        lifetime = 185f;
                        lowAltitude = true;
                        drawCell = false;
                        isEnemy = false;
                        targetable = false;
                        hittable = false;
                        engineSize = 0f;
                        rotateSpeed = 0f;
                        missileAccelTime = 0f;
                        loopSound = Sounds.loopThoriumReactor;
                        deathSound = Sounds.explosionReactor;
                        parts.addAll(
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 110;
                                    radiusTo = 3;
                                    radius = 13f;
                                    color = Color.white;
                                }},
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 109;
                                    radiusTo = 5;
                                    radius = 28f;
                                    color = hitColor;
                                }},
                                new HoverPart() {{
                                    color = ExoPal.genesis;
                                    circles = 3;
                                    sides = 360;
                                    stroke = 4;
                                    phase = 70;
                                    radius = 49f;
                                    mirror = false;
                                    layer = Layer.effect;
                                    y = 0;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 110;
                                        baseLength = 20;
                                        lifetime = 30;
                                        interp = Interp.sineOut;
                                        sizeFrom = 6;
                                        sizeTo = 0;
                                        lightColor = colorFrom = ExoPal.genesis;
                                        colorTo = Color.valueOf("3d62ff");
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.6f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 90;
                                        baseLength = 20;
                                        lifetime = 40;
                                        interp = Interp.sineOut;
                                        sizeFrom = 3;
                                        sizeTo = 0;
                                        lightColor = colorFrom = hitColor;
                                        colorTo = Color.valueOf("3d62ff");
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.9f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = ExoFx.supernovaStarDecay;
                                    effectColor = hitColor;
                                    randomEffectRot = 0;
                                    effectChance = 1f;
                                }}
                        );
                        health = 1;
                        weapons.add(new Weapon() {{
                            shootCone = 360f;
                            mirror = false;
                            targetGround = targetAir = false;
                            reload = 1f;
                            y = shootY = 0;
                            deathExplosionEffect = shootEffect;
                            shootOnDeath = true;
                            shake = 10f;
                            bullet = new ExplosionBulletType(645f, 70f) {{
                                hitColor = ExoPal.genesis;
                                splashDamagePierce = true;
                                shootEffect = new MultiEffect(Fx.titanSmoke, ExoFx.PrometheusSmoke, ExoFx.empyreanExplosion, ExoFx.starExplodeTest, Fx.colorSpark);
                                collidesGround = true;
                                collidesTiles = false;
                            }};
                        }});
                    }};
                }};
            }},
            ExoLiquids.axinian, new StarBulletType(0.9f, 760){{
                radius = 35;
                rotationSpeed = 200;
                trailWidth = 10.5f;
                trailLength = 57;
                trailSinScl = 4;
                trailSinMag = 0.6f;
                trailParam = 3.5f;
                swirlEffects = 2;
                swirlEffect = ExoFx.darkBlueStarSwirl;
                chargeEffect = new MultiEffect(ExoFx.starChargeDeepBlue);
                realColor = trailColor = hitColor = lightColor = lightningColor = ExoPal.starBlue;

                scaleLife = false;
                hitSound = Sounds.acceleratorLaunch;
                homingRange = 180;
                homingPower = 0.01f;
                splashDamageRadius = 100f;
                splashDamage = 250;
                despawnHit = true;
                intervalBullets = 1;
                bulletInterval = 3;
                intervalBullet = new ContinuousFlameBulletType(){{
                    damage = 80f;
                    length = 80;
                    knockback = 1f;
                    width = 10;
                    pierceArmor = true;
                    pierceCap = 4;
                    buildingDamageMultiplier = 0.3f;
                    flareColor = ExoPal.starBlue;
                    colors = new Color[]{ExoPal.starBlue2.a(0.7f), ExoPal.starBlue.a(0.8f), ExoPal.genesisLight, Color.white};
                }};
                collides = true;
                lifetime = 420;
                despawnEffect = hitEffect = ExoFx.hitEmpColorSpark;
                fragOnHit = false;
                fragLifeMin = 1f;
                fragBullets = 1;
                fragBullet = new BasicBulletType(){{
                    width = height = 0.001f;
                    instantDisappear = true;
                    fragLifeMin = 1f;
                    fragBullets = 1;
                    despawnUnit = new MissileUnitType("BigBlueStarDeath") {{
                        speed = 0f;
                        maxRange = 1f;
                        lifetime = 235f;
                        lowAltitude = true;
                        drawCell = false;
                        isEnemy = false;
                        targetable = false;
                        hittable = false;
                        engineSize = 0f;
                        rotateSpeed = 0f;
                        missileAccelTime = 0f;
                        loopSound = Sounds.loopThoriumReactor;
                        deathSound = Sounds.explosionReactorNeoplasm;
                        parts.addAll(
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 110;
                                    radiusTo = 3;
                                    radius = 13f;
                                    color = Color.white;
                                }},
                                new ShapePart() {{
                                    circle = true;
                                    progress = PartProgress.life;
                                    y = 0f;
                                    layer = 109;
                                    radiusTo = 5;
                                    radius = 35f;
                                    color = hitColor;
                                }},
                                new HoverPart() {{
                                    color = ExoPal.starBlue;
                                    circles = 3;
                                    sides = 360;
                                    stroke = 6;
                                    phase = 160;
                                    radius = 89f;
                                    mirror = false;
                                    layer = Layer.effect;
                                    y = 0;
                                }},
                                new HoverPart() {{
                                    color = ExoPal.starBlue;
                                    circles = 1;
                                    sides = 360;
                                    stroke = 8;
                                    phase = 230;
                                    radius = 149f;
                                    mirror = false;
                                    layer = Layer.effect;
                                    y = 0;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 130;
                                        baseLength = 30;
                                        lifetime = 40;
                                        interp = Interp.sineOut;
                                        sizeFrom = 6;
                                        sizeTo = 0;
                                        lightColor = colorFrom = Pal.techBlue;
                                        colorTo = ExoPal.starBlue;
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.6f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        particles = 5;
                                        length = 100;
                                        baseLength = 30;
                                        lifetime = 47;
                                        interp = Interp.sineOut;
                                        sizeFrom = 3;
                                        sizeTo = 0;
                                        lightColor = colorFrom = hitColor;
                                        colorTo = Color.valueOf("5024db");
                                    }};
                                    effectColor = hitColor;
                                    randomEffectRot = 360;
                                    effectChance = 0.9f;
                                }},
                                new EffectSpawnPart() {{
                                    useProgress = false;
                                    y = 0f;
                                    effect = ExoFx.supernovaStarDecay;
                                    effectColor = hitColor;
                                    randomEffectRot = 0;
                                    effectChance = 1f;
                                }}
                        );
                        health = 1;
                        weapons.add(new Weapon() {{
                            shootCone = 360f;
                            mirror = false;
                            targetGround = targetAir = false;
                            reload = 1f;
                            y = shootY = 0;
                            deathExplosionEffect = shootEffect;
                            shootOnDeath = true;
                            shake = 10f;
                            bullet = new ExplosionBulletType(855f, 100f) {{
                                hitColor = ExoPal.starBlue;
                                splashDamagePierce = true;
                                fragOnHit = false;
                                /*
                                fragLifeMin = 1f;
                                fragBullets = 1;
                                fragBullet = new BlackHoleBulletType(0f, 1400f / 30f){{
                                    lifetime = 330f;
                                    growTime = 15;
                                    damageRadius = 30;
                                    swirlEffects = 5;
                                    swirlInterval = 3;
                                    color = hitColor = ExoPal.starBlue;
                                    lightRadius = 8f;
                                    lightOpacity = 0.7f;
                                    despawnEffect = hitEffect = ExoFx.singularityDespawn;
                                }};
                                 */
                                shootEffect = new MultiEffect(ExoFx.PrometheusSmoke, ExoFx.blueStarExplosionCloud, ExoFx.starExplodeBlue, ExoFx.empyreanExplosion, ExoFx.starExplodeBlue, Fx.colorSpark);
                                collidesGround = true;
                                collidesTiles = false;
                            }};
                        }});
                    }};
                }};
            }}
        );
        }};
        polaris = new ItemTurret("polaris"){{
            requirements(Category.turret, with(ExoItems.cobolt, 400, ExoItems.rustyCopper, 300, ExoItems.osmium, 350, ExoItems.thermoCore, 300, ExoItems.iron, 400, ExoItems.neodymium, 200, ExoItems.vanstariumAlloy, 180, ExoItems.empyreanPlating, 150, ExoItems.litusiumAlloy, 250));
            range = 1000f;
            recoil = 3f;
            reload = 500f;
            shake = 4f;
            heatColor = Color.red;
            outlineColor = ExoPal.genesisOutline;
            size = 7;
            scaledHealth = 280;
            cooldownTime = 2;
            maxAmmo = 200;
            shootSound = Sounds.shootForeshadow;
            shootEffect = new MultiEffect(ExoFx.polarisShoot, new Effect(22, e -> {
                color(e.color);
                float w = 1.2f + 7 * e.fout();

                Drawf.tri(e.x, e.y, w, 45f * e.fout(), e.rotation);
                color(e.color);

                for(int i : Mathf.signs){
                    Drawf.tri(e.x, e.y, w * 3.3f, 18f * e.fout(), e.rotation + i * 90f);
                }

                Drawf.tri(e.x, e.y, w, 4f * e.fout(), e.rotation + 180f);
            })
            );
            smokeEffect = new Effect(30,e->{
                Draw.z(Layer.effect);
                Draw.color(e.color,e.fout());
                Tmp.v1.trns(e.rotation, e.fin()*20f);
                Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y , 1.1f*e.fin()+0.1f, 16,27, e.rotation);
                Lines.stroke(4f*e.fout());
            });
            warmupMaintainTime = 30f;
            minWarmup = 0.96f;
            shootWarmupSpeed = 0.03f;
            shootY = -12.25f;
            rotateSpeed = 1;
            shootCone = 20f;
            unitSort = UnitSorts.strongest;
            coolant = consumeCoolant(0.2f);
            consumePower(6f);
            drawer = new DrawTurret("genesux-") {{
                parts.addAll(
                new RegionPart("-glow") {{
                    progress = PartProgress.warmup.add(-0.2f).add(p -> Mathf.sin(9f, 0.2f) * p.warmup);
                    color = Color.valueOf("000000");
                    colorTo = Color.red;
                    blending = Blending.additive;
                    outline = mirror = false;
                }},
                new EffectSpawnPart() {{
                    useProgress = mirror = true;
                    progress = PartProgress.heat;
                    y = -12.25f;
                    x = 3.5f;
                    effectColor = ExoPal.genesis;
                    effect = ExoFx.railgunSpark;
                    randomEffectRot = 0;
                    effectChance = 1f;
                }},
                new RegionPart("-rail") {{
                    progress = PartProgress.warmup.curve(Interp.pow2In);
                    heatProgress = PartProgress.warmup.add(-0.2f).add(p -> Mathf.sin(9f, 0.2f) * p.warmup);
                    moveY = 8;
                    mirror = false;
                }},
                new RegionPart("-wing") {{
                    progress = PartProgress.warmup.curve(Interp.pow2In);
                    moves.add(new PartMove(PartProgress.recoil, 0f, -8f, 0f), new PartMove(PartProgress.warmup.delay(0.6f), 0f, 5.5f, 0f));
                    heatColor = Color.red;
                    heatProgress = PartProgress.warmup.add(-0.2f).add(p -> Mathf.sin(9f, 0.2f) * p.warmup);
                    moveX = 2.6f;
                    children.add(
                    new RegionPart("-wingbit"){{
                        progress = PartProgress.warmup.delay(0.5f);
                        layerOffset = -0.001f;
                        mirror = true;
                        under = true;
                        moveY = 4.3f;
                    }},
                    new RegionPart("-wingbit2"){{
                        progress = PartProgress.warmup.delay(0.6f);
                        moves.add(new PartMove(PartProgress.recoil, 0f, -3f, 0f), new PartMove(PartProgress.warmup.delay(0.5f), 0f, -3f, 0f));
                        layerOffset = -0.001f;
                        mirror = true;
                        under = true;
                        moveX = 5f;
                    }});
                    mirror = under = true;
                }}
                );
            }};
            ammo(
            Items.tungsten, new RailBulletType(){{
                length = 1000;
                damage = 3000f;
                pierceArmor = true;
                pierce = true;
                ammoPerShot = 50;
                hitColor = ExoPal.genesis;
                hitEffect = ExoFx.coloredHitLarge;
                smokeEffect = Fx.colorSpark;
                endEffect = new Effect(22f,1040, e -> {
                    clipSize = 1040;
                    color(e.color);
                    Drawf.tri(e.x, e.y, e.fout() * 10f, 25f, e.rotation);
                    color(Color.white);
                    Drawf.tri(e.x, e.y, e.fout() * 4.8f, 19f, e.rotation);
                });
                lineEffect = new Effect(20f, 1040, e -> {
                    if(!(e.data instanceof Vec2 v)) return;

                    color(e.color);
                    stroke(e.fout() * 1.1f + 0.6f);

                    Fx.rand.setSeed(e.id);
                    for(int i = 0; i < 7; i++){
                        Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                        Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                    }

                    e.scaled(22f, b -> {
                        stroke(b.fout() * 10f);
                        color(e.color);
                        Lines.line(e.x, e.y, v.x, v.y);
                    });
                    e.scaled(22f, b -> {
                        stroke(b.fout() * 6.5f);
                        color(Color.white);
                        Lines.line(e.x, e.y, v.x, v.y);
                    });
                });
            }}
        );
        }};
        /*
        genesisFactory = new UnitFactory("genesis-factory"){{
            requirements(Category.units, with(ExoItems.astrolite, 50, Items.silicon, 100, ExoItems.curtuses, 50));
            plans = Seq.with(
                    new UnitPlan(ExoUnitTypes.orion, 60f * 15, with(Items.silicon, 15, ExoItems.curtuses, 50))
            );
            size = 3;
            consumePower(1.2f);
        }};
         */

        //erekir blocks
        trueMechFabricator = new UnitFactory("true-mech-fabricator"){{
            requirements(Category.units, with(Items.silicon, 200, Items.graphite, 300, Items.tungsten, 60));
            size = 3;
            configurable = false;
            plans.add(new UnitPlan(ExoVanillaUnitTypes.calm, 60f * 40f, with(Items.beryllium, 70, Items.silicon, 50)));
            regionSuffix = "-dark";
            fogRadius = 3;
            researchCostMultiplier = 0.65f;
            consumePower(2f);
        }};
        hoverFabricator = new UnitFactory("hover-fabricator"){{
            requirements(Category.units, with(Items.silicon, 200, Items.graphite, 300, Items.tungsten, 60));
            size = 3;
            configurable = false;
            plans.add(new UnitPlan(ExoVanillaUnitTypes.squall, 20f * 40f, with(Items.beryllium, 50, Items.silicon, 20)));
            regionSuffix = "-dark";
            fogRadius = 3;
            researchCostMultiplier = 0.65f;
            consumePower(2f);
        }};
        supportFabricator = new UnitFactory("support-fabricator"){{
            requirements(Category.units, with(Items.silicon, 200, Items.graphite, 300, Items.tungsten, 60));
            size = 3;
            configurable = false;
            plans.add(new UnitPlan(ExoVanillaUnitTypes.ivy, 60f * 40f, with(Items.beryllium, 40, Items.silicon, 50)));
            regionSuffix = "-dark";
            fogRadius = 3;
            researchCostMultiplier = 0.65f;
            consumePower(2f);
        }};
        trueMechRefabricator = new Reconstructor("true-mech-refabricator"){{
            requirements(Category.units, with(Items.beryllium, 200, Items.tungsten, 80, Items.silicon, 100));
            regionSuffix = "-dark";

            size = 3;
            consumePower(3f);
            consumeLiquid(Liquids.hydrogen, 3f / 60f);
            consumeItems(with(Items.silicon, 40, Items.tungsten, 30));

            constructTime = 60f * 30f;
            researchCostMultiplier = 0.75f;

            upgrades.addAll(
                    new UnitType[]{ExoVanillaUnitTypes.calm, ExoVanillaUnitTypes.serene}
            );
        }};
        hoverRefabricator = new Reconstructor("hover-refabricator"){{
            requirements(Category.units, with(Items.beryllium, 250, Items.tungsten, 120, Items.silicon, 150));
            regionSuffix = "-dark";

            size = 3;
            consumePower(2.5f);
            consumeLiquid(Liquids.hydrogen, 3f / 60f);
            consumeItems(with(Items.silicon, 50, Items.tungsten, 40));

            constructTime = 60f * 45f;
            researchCostMultiplier = 0.75f;

            upgrades.addAll(
                    new UnitType[]{ExoVanillaUnitTypes.squall, ExoVanillaUnitTypes.gust}
            );
        }};
        supportRefabricator = new Reconstructor("support-refabricator"){{
            requirements(Category.units, with(Items.beryllium, 200, Items.tungsten, 100, Items.silicon, 150, Items.oxide, 40));
            regionSuffix = "-dark";

            size = 3;
            consumePower(2.5f);
            consumeLiquid(Liquids.hydrogen, 3f / 60f);
            consumeItems(with(Items.silicon, 60, Items.tungsten, 40));

            constructTime = 60f * 50f;

            upgrades.addAll(
                    new UnitType[]{ExoVanillaUnitTypes.ivy, ExoVanillaUnitTypes.yew}
            );

            researchCost = with(Items.beryllium, 500, Items.tungsten, 200, Items.silicon, 300, Items.oxide, 80);
        }};
        zetaRefabricator = new Reconstructor("zeta-refabricator"){{
            requirements(Category.units, with(Items.thorium, 250, Items.oxide, 200, Items.tungsten, 200, Items.silicon, 400));
            regionSuffix = "-dark";

            researchCostMultipliers.put(Items.thorium, 0.2f);

            size = 5;
            consumePower(5f);
            consumeLiquid(Liquids.nitrogen, 10f / 60f);
            consumeItems(with(Items.thorium, 80, Items.silicon, 100));

            constructTime = 60f * 60f;

            upgrades.addAll(
                    new UnitType[]{ExoVanillaUnitTypes.serene, ExoVanillaUnitTypes.tranquil},
                    new UnitType[]{ExoVanillaUnitTypes.yew, ExoVanillaUnitTypes.lantana},
                    new UnitType[]{UnitTypes.avert, UnitTypes.obviate}
            );
        }};
        trueMechAssembler = new UnitAssembler("true-mech-assembler"){{
            requirements(Category.units, with(Items.thorium, 500, Items.oxide, 150, Items.carbide, 80, Items.silicon, 500));
            regionSuffix = "-dark";
            size = 5;
            plans.add(
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.sanctuary, 60f * 50f, PayloadStack.list(ExoVanillaUnitTypes.calm, 4, Blocks.tungstenWallLarge, 10)),
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.ataraxia, 60f * 60f * 3f, PayloadStack.list(ExoVanillaUnitTypes.serene, 6, Blocks.carbideWallLarge, 20))
            );
            areaSize = 13;
            researchCostMultiplier = 0.4f;

            consumePower(3f);
            consumeLiquid(Liquids.cyanogen, 9f / 60f);
        }};
        supportAssembler = new UnitAssembler("support-assembler"){{
            requirements(Category.units, with(Items.carbide, 100, Items.oxide, 200, Items.tungsten, 500, Items.silicon, 800, Items.thorium, 400));
            regionSuffix = "-dark";
            size = 5;
            plans.add(
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.kalmia, 60f * 60f, PayloadStack.list(ExoVanillaUnitTypes.ivy, 4, Blocks.berylliumWallLarge, 12)),
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.hemlock, 60f * 60f * 3f, PayloadStack.list(ExoVanillaUnitTypes.yew, 6, Blocks.carbideWallLarge, 20))
            );
            areaSize = 13;

            consumePower(3f);
            consumeLiquid(Liquids.cyanogen, 12f / 60f);
        }};
        hoverAssembler = new UnitAssembler("hover-assembler"){{
            requirements(Category.units, with(Items.carbide, 200, Items.thorium, 600, Items.oxide, 200, Items.tungsten, 500, Items.silicon, 900));
            regionSuffix = "-dark";
            size = 5;

            plans.add(
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.thunderstorm, 60f * 70f, PayloadStack.list(ExoVanillaUnitTypes.squall, 5, Blocks.tungstenWallLarge, 12)),
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.hurricane, 60f * 60f * 3f, PayloadStack.list(ExoVanillaUnitTypes.gust, 6, Blocks.carbideWallLarge, 20))
            );
            areaSize = 13;

            consumePower(3.5f);
            consumeLiquid(Liquids.cyanogen, 12f / 60f);
        }};
        groundTitanAssembler = new UnitCrafter("ground-titan-assembler"){{
            requirements(Category.units, with(Items.carbide, 100, Items.oxide, 200, Items.tungsten, 500, Items.silicon, 800, Items.thorium, 400));
            regionSuffix = "-dark";
            size = 6;
            plans.addAll(
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.nemesis, 60f * 60f * 5, PayloadStack.list(UnitTypes.quell, 8, Blocks.carbideWallLarge, 20, Blocks.reinforcedSurgeWallLarge, 20)),
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.atlas, 60f * 60f * 5f, PayloadStack.list(UnitTypes.tecta, 8, Blocks.carbideWallLarge, 20, Blocks.reinforcedSurgeWallLarge, 20)),
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.rhea, 60f * 60f * 5f, PayloadStack.list(ExoVanillaUnitTypes.kalmia, 8, Blocks.carbideWallLarge, 20, Blocks.reinforcedSurgeWallLarge, 20)),
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.hyperion, 60f * 60f * 5, PayloadStack.list(ExoVanillaUnitTypes.thunderstorm, 8, Blocks.carbideWallLarge, 20, Blocks.reinforcedSurgeWallLarge, 20)),
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.leto, 60f * 60f * 5, PayloadStack.list(ExoVanillaUnitTypes.sanctuary, 8, Blocks.carbideWallLarge, 20, Blocks.reinforcedSurgeWallLarge, 20)),
                    new AssemblerUnitPlan(ExoVanillaUnitTypes.cronus, 60f * 60f * 5, PayloadStack.list(UnitTypes.quell, 8, Blocks.carbideWallLarge, 20, Blocks.reinforcedSurgeWallLarge, 20))
            );

            addPlan(ExoVanillaUnitTypes.prometheus, 60f * 60f * 5f)
                    .item(ItemStack.with(Items.silicon, 10))
                    .liquid(LiquidStack.with(Liquids.water, 10/60f))
                    .payload(PayloadStack.list(UnitTypes.vanquish, 8));
            areaSize = 26;
            consumePower(3f);
            consumeLiquid(Liquids.cyanogen, 12f / 60f);
        }};
    }
}