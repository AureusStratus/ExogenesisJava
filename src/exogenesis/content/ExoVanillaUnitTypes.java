package exogenesis.content;

import arc.graphics.Blending;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.graphics.g2d.Lines;
import arc.math.Angles;
import arc.math.Interp;
import arc.math.Mathf;
import arc.math.geom.Rect;
import arc.math.geom.Vec2;
import arc.struct.ObjectSet;
import arc.util.Time;
import arc.util.Tmp;

import exogenesis.content.effects.ExoChargeFx;
import exogenesis.content.effects.ExoHitFx;
import exogenesis.content.effects.ExoShootFx;
import exogenesis.entities.part.EffectSpawnPart;
import exogenesis.graphics.ExoPal;
import exogenesis.type.abilities.AccumulateAccelerate;
import exogenesis.type.abilities.ExoMoveLightningAbility;
import exogenesis.type.abilities.ExoRepairFieldAbility;
import exogenesis.type.abilities.TurretShield;
import exogenesis.type.bullet.*;
import exogenesis.type.bullet.vanilla.*;
import exogenesis.type.unit.HadroxUnitType;
import mindustry.ai.UnitCommand;
import mindustry.ai.types.CargoAI;
import mindustry.ai.types.DefenderAI;
import mindustry.ai.types.SuicideAI;
import mindustry.content.Fx;
import mindustry.content.StatusEffects;
import mindustry.entities.Effect;
import mindustry.entities.abilities.*;
import mindustry.entities.bullet.*;
import mindustry.entities.effect.*;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import mindustry.gen.*;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.UnitType;
import mindustry.type.Weapon;
import mindustry.type.unit.ErekirUnitType;
import mindustry.type.unit.MissileUnitType;
import mindustry.type.weapons.PointDefenseWeapon;
import mindustry.type.weapons.RepairBeamWeapon;
import mindustry.world.meta.BlockFlag;

import static arc.graphics.g2d.Draw.color;
import static arc.graphics.g2d.Lines.stroke;
import static exogenesis.content.ExoDamageTypes.*;
import static mindustry.Vars.tilePayload;
import static mindustry.Vars.tilesize;

public class ExoVanillaUnitTypes {
    public static UnitType

    muon, neutron, ursa, ullr, artemis,
    anvil, smith, empire, heimdall, apophis,
    paroxysm, sparassid, theraphosa, avicularia, vidar, anansi,
    selenelion, aphelion, twilight, odin,
    triton, cetus, notodoris, thor,
    guardian, warden, pantagruel, helios,
    siren, charybdis, orca, njord,

    alephMech, dartShip, tauMech, tridentShip,
    //Serpulo voltclass

    //erekir
    //erekir supportMech
    calm, serene, tranquil, sanctuary, ataraxia, leto,
    //support air
    ivy, yew, lantana, kalmia, hemlock, rhea,
    // Anti-unit Hover
    squall, gust, storm, thunderstorm, hurricane,  hyperion,
    // Swarm spiders
    cronus,

    legionMech, exudeShip, suppresserMech, directorShip, subsumeShip,

    prometheus, atlas, nemesis,

    //test Geocomplex unit
    bedrockBreaker, heliumFlashTurret;

    public static void load() {

        alephMech = new UnitType("aleph") {{
            constructor = MechUnit::create;
            controller = u -> new CargoAI();
            boostMultiplier = 3f;
            buildSpeed = 0.68f;
            canBoost = true;
            mineSpeed = 5.5f;
            mineTier = 1;
            armor = 10f;
            mechLandShake = 2f;
            itemCapacity = 10;
            riseSpeed = descentSpeed = 0.05f;
            speed = 0.82f;
            hitSize = 8f;
            health = 800f;
            researchCostMultiplier = 0f;

            weapons.add(new Weapon(name + "-weapon") {{
                top = false;
                shootY = 6.25f;
                reload = 44f;
                x = 6f;
                mirror = true;
                alternate = true;
                ejectEffect = Fx.casing1;
                shootCone = 20f;
                shoot = new ShootSpread(2, 10f);
                recoil = 2f;
                shootSound = Sounds.shootScepter;

                bullet = new ExoShrapnelBulletType(){{
                    length = 70;
                    damage = 16f;
                    pierceArmor = true;
                    addDamageMultiplier(
                            kinetic, 0.5f,
                            ExoDamageTypes.pierce, 0.5f
                    );
                    serrationWidth = 3;
                    serrationSpacing = 8;
                    serrationFadeOffset = 0.1f;
                    serrations = 2;
                    fromColor = Pal.bulletYellow;
                    toColor = Pal.bulletYellowBack;
                    width = 10f;
                    smokeEffect = Fx.none;
                    hitColor = Pal.orangeSpark;
                    shootEffect = new MultiEffect(ExoFx.colorSparkShoot, Fx.shootBig2);
                }};
            }});
        }};
        dartShip = new UnitType("dart") {{
            constructor = UnitEntity::create;
            controller = u -> new CargoAI();
            flying = true;
            faceTarget = true;
            buildSpeed = 0.75f;
            mineSpeed = 6.5f;
            mineTier = 1;
            itemCapacity = 20;
            drag = 0.05f;
            speed = 2.8f;
            rotateSpeed = 14f;
            accel = 0.1f;
            health = 330;
            engineOffset = 6.0f;
            engineSize = 3;
            hitSize = 9f;
            engineColor = Pal.sapBulletBack;
            lowAltitude = false;
            abilities.add(new SuppressionFieldAbility(){{
                reload = 60f * 4f;
                particles = 3;
                particleSize = 2;
                orbRadius = 1.6f;
                y = 6f;
            }});
            setEnginesMirror(
                    new UnitEngine(5.25f, -2.25f, 2f, 25f)
            );
            weapons.add(
                    new Weapon("dart-weapon") {{
                        top = false;
                        y = 3.5f;
                        x = 0f;
                        reload = 48f;
                        ejectEffect = Fx.none;
                        recoil = 0f;
                        showStatSprite = false;
                        shootSound = Sounds.shootCleroi;
                        alternate = mirror = false;
                        bullet = new ExoMissileBulletType() {{
                            homingPower = 0.008f;
                            sprite = "missile-large";
                            addDamageMultiplier(
                                    energy, 0.5f,
                                    explosive, 0.5f
                            );
                            speed = 5;
                            homingDelay = 5;
                            damage = 4;
                            weaveMag = 0.5f;
                            weaveScale = 2;
                            lifetime = 30f;
                            splashDamage = 4;
                            splashDamageRadius = 15;
                            height = 13;
                            width = 9;
                            keepVelocity = false;
                            status = StatusEffects.sapped;
                            statusDuration = 200;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                            frontColor = Color.white;
                            hitSound = Sounds.none;
                            trailLength = 6;
                            trailWidth = 2.5f;
                            hitColor = Pal.sap;
                            trailWidth = 2f;
                            frontColor = Pal.sapBullet;
                            trailChance = 0.3f;
                            trailEffect = new ParticleEffect() {{
                                particles = 1;
                                length = baseLength = 2.5f;
                                lifetime = 20f;
                                colorFrom = colorTo = Pal.sapBulletBack;
                                sizeFrom = 4f;
                                sizeTo = 0f;
                            }};
                            backColor = healColor = trailColor = Pal.sapBulletBack;
                        }};
                    }},
                    new Weapon("dart-weapon") {{
                        reload = 24.0f;
                        mirror = false;
                        x = 0;
                        y = 3.5f;
                        shootSound = Sounds.shootElude;
                        showStatSprite = false;
                        shoot = new ShootHelix(3, 1.1f);
                        shootY = 0;
                        recoil = 0;
                        bullet = new ExoBasicBulletType(5, 4) {{
                            width = height = 5f;
                            homingDelay = 5;
                            sprite = "circle-bullet";
                            addDamageMultiplier(
                                    energy, 1f
                            );
                            hitColor = Pal.sap;
                            keepVelocity = false;
                            frontColor = Pal.sapBullet;
                            backColor = healColor = trailColor = Pal.sapBulletBack;
                            status = StatusEffects.sapped;
                            statusDuration = 200;
                            lifetime = 30f;
                            shrinkY = shrinkX = 0;
                            homingPower = 0.0678f;
                            homingRange = 40;
                            trailLength = 4;
                            trailWidth = 1.5f;
                        }};
                    }});
        }};
        tauMech = new UnitType("tau") {{
            constructor = MechUnit::create;
            controller = u -> new CargoAI();
            boostMultiplier = 3f;
            buildSpeed = 0.82f;
            canBoost = true;
            mineSpeed = 8.3f;
            mineTier = 3;
            armor = 6f;
            mechLandShake = 2f;
            itemCapacity = 55;
            riseSpeed = descentSpeed = 0.05f;
            speed = 0.62f;
            hitSize = 13f;
            health = 700f;
            researchCostMultiplier = 0f;
            abilities.add(new EnergyFieldAbility(5f, 65f, 100f){{
                y = -4;
                hitUnits = false;
                status = StatusEffects.none;
                color = Pal.techBlue;
                healEffect = ExoFx.healColor;
                effectRadius = 2.5f;
                sectors = 4;
                maxTargets = 10;
                healPercent = 1f;
                sameTypeHealMult = 0.2f;
            }});

            weapons.add(new Weapon(name + "-weapon") {{
                top = true;
                shootY = 6.25f;
                reload = 44f;
                x = 6.25f;
                y = -1.5f;
                mirror = true;
                alternate = true;
                ejectEffect = Fx.none;
                shoot.firstShotDelay = 30;
                inaccuracy = 3;
                shootCone = 10f;
                recoil = 2f;
                shootSound = Sounds.shootAvert;
                parts.addAll(
                        new RegionPart("-bit") {{
                            mirror = false;
                            colorTo = color = new Color(1f, 1f, 1f, 0f);
                            progress = PartProgress.charge.curve(Interp.fastSlow);
                            xScl = yScl = 0;
                            y = 2;
                            moveY = 5;
                            children.addAll(
                                    new RegionPart("-shine") {{
                                        mirror = false;
                                        layer = Layer.effect;
                                        color = new Color(1f, 1f, 1f, 0f);
                                        colorTo = Pal.techBlue;
                                        progress = PartProgress.charge.curve(Interp.fastSlow);
                                    }},
                                    new ShapePart(){{
                                        progress = PartProgress.charge.curve(Interp.circleOut);
                                        color = new Color(1f, 1f, 1f, 0f);
                                        colorTo = Pal.techBlue.cpy().a(0.7f);
                                        layer = Layer.effect;
                                        circle = true;
                                        radius = 0;
                                        radiusTo = 3.5f;
                                    }},
                                    new ShapePart(){{
                                        progress = PartProgress.charge.curve(Interp.circleOut);
                                        color = Pal.techBlue;
                                        colorTo = Color.white;
                                        layer = Layer.effect;
                                        circle = true;
                                        radius = 0;
                                        radiusTo = 2f;
                                    }}
                            );
                        }}
                );
                bullet = new ExoEmpBulletType() {{
                    float rad = 30f;
                    radius = rad;
                    width = height = 5.3f;
                    speed = 6;
                    damage = 10;
                    scaleLife = true;
                    lightOpacity = 0.7f;
                    unitDamageScl = 0.8f;
                    timeIncrease = 1.3f;
                    timeDuration = 60f * 7f;
                    powerDamageScl = 1.5f;
                    addDamageMultiplier(
                            energy, 1f
                    );
                    sprite = "circle-bullet";
                    shrinkX = shrinkY = 0;
                    drag = 0.03f;
                    lifetime = 32f;
                    trailWidth = 1.8f;
                    trailLength = 5;
                    splashDamageRadius = 20;
                    splashDamage = 5;
                    collidesTeam = true;
                    healPercent = 3.5f;
                    hitEffect = despawnEffect = new MultiEffect(
                            Fx.circleColorSpark,
                            ExoFx.squarePulse,
                            Fx.hitBulletColor,
                            new Effect(50f, 100f, e -> {
                                e.scaled(7f, b -> {
                                    color(Pal.techBlue, b.fout());
                                    Fill.circle(e.x, e.y, rad);
                                });

                                color(Pal.techBlue);
                                stroke(e.fout() * 2f);
                                Lines.circle(e.x, e.y, rad);

                                int points = 4;
                                float offset = Mathf.randomSeed(e.id, 360f);
                                for (int i = 0; i < points; i++) {
                                    float angle = i * 360f / points + offset;
                                    //for(int s : Mathf.zeroOne){
                                    // Drawf.tri(e.x + Angles.trnsx(angle, rad), e.y + Angles.trnsy(angle, rad), 6f, 50f * e.fout(), angle/* + s*180f*/);
                                    // }
                                    // }

                                    Fill.circle(e.x, e.y, 6f * e.fout());
                                    color();
                                    Fill.circle(e.x, e.y, 1.5f * e.fout());
                                    Drawf.light(e.x, e.y, rad * 1.6f, Pal.techBlue, e.fout());
                                }
                            })
                    );
                    shootEffect = new MultiEffect(
                            ExoFx.squarePulse,
                            Fx.shootSmallColor
                    );
                    lightning = 3;
                    lightningLength = 6;
                    lightningColor = trailColor = hitColor = backColor = healColor = Pal.techBlue;
                    lightningDamage = 2;
                }};
            }});
        }};
        tridentShip = new UnitType("trident"){{
            controller = u -> new CargoAI();
            mineTier = 2;
            mineSpeed = 7.3f;
            health = 250;
            buildBeamOffset = 9;
            drag = 0.05f;
            speed = 3f;
            rotateSpeed = 11f;
            accel = 0.11f;
            itemCapacity = 100;
            lowAltitude = false;
            flying = true;
            engineOffset = 7.75f;
            engineColor = Pal.heal;
            faceTarget = false;
            hitSize = 12.05f;
            engineSize = 3.4f;
            payloadCapacity = (2 * 2) * tilePayload;
            buildSpeed = 0.82f;
            setEnginesMirror(
                    new UnitEngine(5f, 5f, 2.5f, -25f),
                    new UnitEngine(6f, -6f, 2.5f, 25f)
            );
            abilities.add(new ForceFieldAbility(20f, 3.7f, 600f, 60f, 8, 0));
            abilities.add(new RepairFieldAbility(0, 60f * 8, 80f, 2.5f));
            weapons.add(
                    new Weapon("trident") {{
                        top = false;
                        y = -4.25f;
                        x = 8.5f;
                        reload = 48f;
                        xRand = 3f;
                        shootY = 0;
                        shootCone = 360;
                        baseRotation = -135;
                        ejectEffect = Fx.none;
                        shoot.shotDelay = 5;
                        shoot.shots = 6;
                        recoil = 0f;
                        shootSound = Sounds.shootLaser;
                        alternate = false;
                        mirror = true;
                        bullet = new BasicBulletType(){{
                            sprite = "large-bomb";
                            speed = 4;
                            drag = 0.07f;
//                            addDamageMultiplier(
//                                    energy, 0.5f,
//                                    explosive, 0.5f
//                            );
                            width = height = 26.0f;
                            maxRange = 30f;
                            ignoreRotation = true;

                            backColor = hitColor = Pal.heal;
                            frontColor = Color.white;
                            mixColorTo = Color.white;
                            status = StatusEffects.slow;
                            statusDuration = 60f * 8;

                            hitSound = Sounds.explosionDull;
                            hitSoundVolume = 0.9f;

                            shootCone = 180f;
                            ejectEffect = Fx.none;
                            hitShake = 2f;

                            collidesAir = false;

                            lifetime = 60f;

                            despawnEffect = ExoFx.empyreanStarHitSmall;
                            hitEffect = new MultiEffect(
                                    Fx.flakExplosion,
                                    ExoFx.hitEmpColorSpark,
                                    ExoFx.empyreanStarHitSmall
                            );
                            keepVelocity = false;
                            spin = 2f;

                            shrinkX = shrinkY = 0.7f;

                            speed = 0f;
                            collides = false;

                            healPercent = 5f;
                            splashDamage = 30f;
                            splashDamageRadius = 22f;
                            damage = splashDamage;
                        }};
                    }});
        }};

        legionMech = new ErekirUnitType("legion") {{
            constructor = MechUnit::create;
            controller = u -> new CargoAI();
            fogRadius = 20;
            boostMultiplier = 2.3f;

            buildBeamOffset = 16;
            buildSpeed = 1f;
            mineSpeed = 5.4f;
            mineTier = 3;
            mineWalls = true;
            mineFloor = false;
            mineHardnessScaling = false;
            canBoost = true;

            armor = 20f;
            mechLandShake = 2f;
            engineSize = 4;
            engineColor = Pal.meltdownHit;
            engineOffset = 11;
            riseSpeed = descentSpeed = 0.05f;
            speed = 1f;
            rotateSpeed = 3;
            hitSize = 35f;
            health = 2800f;
            researchCostMultiplier = 0f;

            weapons.add(new Weapon(name + "-weapon") {{
                top = false;
                shootY = 6.25f;
                layerOffset = -0.001f;
                rotateSpeed = 4;
                x = 16.5f;
                y = -2.25f;
                mirror = true;
                rotate = true;
                rotationLimit = 40;
                alternate = false;
                ejectEffect = Fx.none;
                shootCone = 20f;
                cooldownTime = 200;
                recoilTime = 10;
                shootY = 20;
                recoil = 0f;
                continuous = true;
                alwaysContinuous = true;
                initialShootSound = Sounds.shootSublimate;
                shootSoundVolume = 0.5f;
                shootSound = Sounds.shootSublimate;
                parts.addAll(
                        new EffectSpawnPart() {{
                            useProgress = true;
                            parentizeEffects = true;
                            y = 20f;
                            effect = ExoShootFx.legionTorch;
                            progress = PartProgress.recoil;
                            randomEffectRot = 10;
                            effectChance = 0.2f;
                        }},
                        new RegionPart("-glow") {{
                            blending = Blending.additive;
                            colorTo = Color.red;
                            color = new Color(1f, 1f, 1f, 0f);
                            outline = mirror = false;
                            progress = PartProgress.heat;
                        }}
                );
                bullet = new ContinuousFlameBulletType(){{
                    damage = 45f;
                    length = 120;
                    lifetime = 35;
//                    addDamageMultiplier(
//                            thermal, 1f
//                    );
                    drawFlare = true;
                    flareColor = Color.valueOf("feb380");
                    hitColor = Color.valueOf("feb380");
                    shootEffect = Fx.none;
                    hitEffect = Fx.hitFlameBeam;
                    flareLength = 20;
                    flareWidth = 5;
                    width = 7.7f;
                    oscScl = 1.2f;
                    oscMag = 0.3f;
                    knockback = 1f;
                    pierceCap = 3;
                    pierceArmor = true;
                    buildingDamageMultiplier = 0.3f;
                    colors = new Color[]{
                            Color.valueOf("e8615f").cpy().a(0.5f),
                            Color.valueOf("feb380").cpy().a(0.7f),
                            Color.valueOf("ffd37f"),
                            Pal.techBlue,
                            Color.valueOf("f4f8ff")
                    };
                }};
            }});
        }};
        exudeShip = new ErekirUnitType("exude"){{
            constructor = ElevationMoveUnit::create;
            controller = u -> new CargoAI();
            hovering = true;
            canDrown = false;
            shadowElevation = 0.13f;
            canBoost = true;
            boostMultiplier = 2;

            mineWalls = true;
            mineHardnessScaling = false;
            mineTier = 3;
            mineSpeed = 7.3f;
            buildBeamOffset = 25.25f;
            buildSpeed = 1.2f;
            mineSpeed = 7.1f;

            drag = 0.07f;
            speed = 4.8f;
            rotateSpeed = 3f;

            accel = 0.09f;
            health = 1650f;
            armor = 7f;
            hitSize = 31f;
            engineOffset = 16.25f;
            engineSize = 5.4f;
            engineColor = ExoPal.erekirPink;
            itemCapacity = 150;
            useEngineElevation = false;
            moveSound = Sounds.loopHover;
            moveSoundVolume = 0.25f;
            moveSoundPitchMin = 0.7f;
            moveSoundPitchMax = 1.5f;
            abilities.add(new ForceFieldAbility(100f, 3.7f, 3000f, 60f, 8, 0));
            abilities.add(new ExoRepairFieldAbility() {{
                amount = 0;
                reload = 60f * 8;
                healPercent = 2.5f;
                parentizeEffects = true;
                healEffect = ExoFx.healPink;
                activeEffect = new WaveEffect() {{
                    colorFrom = ExoPal.erekirPinkLight;
                    colorTo = ExoPal.erekirPink;
                    interp = Interp.circleOut;
                    offsetY = -4.75f;
                    sizeFrom = 0;
                    sizeTo = 200f;
                    lifetime = 95f;
                    strokeTo = 0;
                    strokeFrom = 6f;
                }};
            range = 200;
            }});

            parts.addAll(
                    new HoverPart() {{
                        x = 12f;
                        y = 9;
                        mirror = true;
                        sides = 360;
                        radius = 6f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirPink;
                    }},
                    new HoverPart() {{
                        x = 21f;
                        y = -5.5f;
                        mirror = true;
                        sides = 360;
                        radius = 9f;
                        phase = 50f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirPink;
                    }},
                    new HoverPart() {{
                        x = 17.75f;
                        y = -19.0f;
                        mirror = true;
                        sides = 360;
                        radius = 6f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirPink;
                    }}
            );
            weapons.addAll(
                    new Weapon(name + "-weapon") {{
                        mirror = alternate = true;
                        top = true;
                        shootY = 6f;
                        y = -5.25f;
                        x = 20.75f;
                        reload = 65f;
                        recoil = 3f;
                        shootSound = Sounds.shootLancer;
                        bullet = new BasicBulletType(4f, 25) {{
                            width = height = 18f;
                            homingDelay = 4;
                            homingRange = 120;
                            homingPower = 0.01f;
                            sprite = "circle-bullet";
                            shrinkInterp = Interp.bounceIn;
                            shrinkX = 0.1f;
                            shrinkY = 0f;
                            lifetime = 65f;
                            trailWidth = 6f;
                            trailLength = 5;
                            splashDamageRadius = 50;
                            splashDamage = 25;
                            collidesTeam = true;
                            healPercent = 2;
                            pierce = true;
                            pierceCap = 2;
                            hitEffect = despawnEffect = new MultiEffect(Fx.circleColorSpark);
                            shootEffect = ExoFx.colorSparkShoot;
                            trailColor = hitColor = backColor = healColor = ExoPal.erekirPink;
                        }};
                    }},
                    new PointDefenseWeapon(name + "-node"){{
                        shootSound = Sounds.shootElude;
                        y = -4.75f;
                        x = 0;
                        top = true;
                        mirror = false;
                        reload = 7f;
                        ignoreRotation = true;
                        shootCone = 360f;
                        color = ExoPal.erekirPinkLight;

                        targetInterval = 4f;
                        targetSwitchInterval = 5f;
                        parts.addAll(
                                new RegionPart("-radar") {{
                                    mirror = false;
                                    colorTo = color = Color.white;
                                    progress = PartProgress.time.loop(480f);
                                    children.addAll(
                                            new RegionPart("-glow") {{
                                                blending = Blending.additive;
                                                colorTo = ExoPal.erekirPinkLight;
                                                color = new Color(1f, 1f, 1f, 0f);
                                                PartProgress.time.add(-0.2f).add(p -> Mathf.sin(5f, 0.8f)).loop(200);
                                                outline = mirror = false;
                                                heatColor = Color.red;
                                            }}
                                    );
                                    moveRot = 360;
                                }}
                        );
                        bullet = new BulletType(){{
                            shootSound = Sounds.shootLaser;
                            shootEffect = Fx.none;
                            hitEffect = Fx.pointHit;
                            maxRange = 200f;
                            damage = 50f;
                        }};
                    }}
            );
        }};
        suppresserMech = new ErekirUnitType("supressor") {{
            constructor = MechUnit::create;
            controller = u -> new CargoAI();
            boostMultiplier = 3f;

            buildBeamOffset = 9;
            buildSpeed = 1f;
            mineSpeed = 6f;
            mineTier = 3;
            mineWalls = true;
            mineFloor = false;
            mineHardnessScaling = false;

            fogRadius = 25;
            canBoost = true;
            armor = 10f;
            mechLandShake = 2f;
            itemCapacity = 10;
            engineSize = 3.3f;
            engineColor = Pal.surge;
            engineOffset = 9;
            riseSpeed = descentSpeed = 0.05f;
            speed = 1.32f;
            hitSize = 22f;
            health = 1000f;
            researchCostMultiplier = 0f;
            weapons.add(new Weapon("EMP") {{
                top = false;
                reload = 200;
                shootY = -9;
                x = 0f;
                mirror = false;
                ignoreRotation = true;
                ejectEffect = Fx.none;
                shootCone = 360f;
                parts.addAll(
                        new ShapePart(){{
                            progress = PartProgress.reload.curve(Interp.linear);
                            color = colorTo = ExoPal.erekirYellow;
                            layer = Layer.effect;
                            y = -9;
                            circle = true;
                            radius = 3;
                            radiusTo = 0f;
                        }},
                        new ShapePart(){{
                            progress = PartProgress.reload.curve(Interp.linear);
                            color = colorTo = Color.white;
                            layer = Layer.effect;
                            y = -9;
                            circle = true;
                            radius = 1.7f;
                            radiusTo = 0f;
                        }}
                );
                shootSound = Sounds.acceleratorLightning2;

                bullet = new ExoEmpBulletType(){{
                    float rad = 200f;
                    addDamageMultiplier(
                            energy, 1f
                    );
                    statusDuration = 65;
                    lightning = 10;
                    lightningLength = 20;
                    lightningColor = ExoPal.erekirYellow;
                    lightningDamage = 10;
                    instantDisappear = true;
                    lightOpacity = 0.7f;
                    unitDamageScl = 0.8f;
                    timeIncrease = 3f;
                    timeDuration = 60f * 20f;
                    range = 200;
                    powerDamageScl = 2f;
                    damage = 20;
                    hitColor = lightColor = ExoPal.erekirYellow;
                    lightRadius = 70f;
                    clipSize = 250f;
                    smokeEffect = Fx.none;
                    width = height = 0f;
                    speed = 0f;
                    splashDamage = 30f;
                    splashDamageRadius = 200;
                    status = StatusEffects.unmoving;
                    shootEffect = new Effect(30f, 100f, e -> {
                        e.scaled(25f, b -> {
                            color(ExoPal.erekirYellow, b.fout());
                            Fill.circle(e.x, e.y, rad);
                        });

                        color(ExoPal.erekirYellow);
                        stroke(e.fout() * 2f);
                        Lines.circle(e.x, e.y, rad);

                        int points = 10;
                        float offset = Mathf.randomSeed(e.id, 360f);
                        for(int i = 0; i < points; i++){
                            float angle = i* 360f / points + offset;
                            //for(int s : Mathf.zeroOne){
                            Drawf.tri(e.x + Angles.trnsx(angle, rad), e.y + Angles.trnsy(angle, rad), 3f, 30f * e.fout(), angle/* + s*180f*/);
                            //}
                        }
                        Drawf.light(e.x, e.y, rad * 1.6f, ExoPal.erekirYellow, e.fout());
                    });
                }};
            }});

            weapons.add(new Weapon(name + "-weapon") {{
                top = false;
                layerOffset = -0.0001f;
                shootY = 9.0f;
                reload = 44f;
                x = 9.75f;
                mirror = true;
                alternate = true;
                ejectEffect = Fx.none;
                shootCone = 40f;

                recoil = 2f;
                shootSound = Sounds.shootPulsar;

                bullet = new ChainLightningBulletType() {{
                    lightningColor = hitColor = ExoPal.erekirYellow;
                    range = 120;
                    width = 8;
                    shootEffect = new MultiEffect(Fx.colorSparkBig, Fx.shootBigColor);
                    hitEffect = Fx.hitBulletColor;
                    arc = 0.06f;
                    targetRange = 20;
                    damage = 123;
                    distanceDamageFalloff = 4;
                    chainLightning = 4;
                    segmentLength = 4;
                }};
            }});
        }};
        directorShip = new ErekirUnitType("director"){{
            controller = u -> new CargoAI();
            mineTier = 2;
            mineSpeed = 7.3f;
            health = 850;
            buildBeamOffset = 7;
            buildSpeed = 1.1f;
            mineSpeed = 6.1f;
            mineTier = 3;
            mineWalls = true;
            mineFloor = false;
            mineHardnessScaling = false;

            drag = 0.02f;
            speed = 12f;
            rotateSpeed = 1.7f;
            accel = 0.02f;
            itemCapacity = 55;
            lowAltitude = false;
            faceTarget = true;
            flying = true;
            engineOffset = 7.75f;
            engineColor = trailColor = Pal.techBlue;
            trailLength = 7;
            hitSize = 16.05f;
            engineSize = 3.4f;
            parts.addAll(
                    new RegionPart("-glow") {{
                        blending = Blending.additive;
                        outline = mirror = false;
                        color = Pal.techBlue;
                    }}
            );
            setEnginesMirror(
                    new UnitEngine(10.25f, 4.25f, 2.5f, -25f),
                    new UnitEngine(11.25f, -5f, 2.5f, 25f)
            );
            abilities.add(
                    new ExoMoveLightningAbility() {{
                        damage = 30;
                        length = 17;
                        y = 7f;
                        color = Pal.techBlue;
                        alternate = false;
                        heatRegion = "exogenesis-director-voltshock";
                        minSpeed = 1.8f;
                        maxSpeed = 2f;
                    }},
                    new ExoMoveLightningAbility() {{
                        damage = 10;
                        length = 17;
                        y = 7f;
                        color = Pal.techBlue;
                        alternate = false;
                        heatRegion = "exogenesis-director-voltshock";
                        minSpeed = 1.1f;
                        maxSpeed = 1.8f;
                    }},
                    new MoveEffectAbility() {{
                        minVelocity = 2;
                        interval = 1;
                        parentizeEffects = true;
                        rotateEffect = true;
                        rotation = 135;
                        x = -10.25f;
                        y = 7.25f;
                        color = Pal.techBlue;
                        effect = ExoFx.singleSpark;
                    }},
                    new MoveEffectAbility() {{
                        minVelocity = 2;
                        interval = 1;
                        parentizeEffects = true;
                        rotateEffect = true;
                        rotation = -135;
                        x = 10.25f;
                        y = 7.25f;
                        color = Pal.techBlue;
                        effect = ExoFx.singleSpark;
                    }}
            );
            weapons.add(
                    new Weapon(name + "-weapon") {{
                        top = false;
                        y = -4.25f;
                        x = 8.5f;
                        baseRotation = -135;
                        controllable = false;
                        alwaysShooting = true;
                        alwaysShootWhenMoving = true;
                        minShootVelocity = 1.25f;
                        continuous = true;
                        alwaysContinuous = true;
                        mirror = true;
                        rotate = false;
                        rotationLimit = 40;
                        alternate = false;
                        ejectEffect = Fx.none;
                        shootY = 0;
                        shootSound = Sounds.none;
                        parts.addAll(
                                new EffectSpawnPart() {{
                                    useProgress = true;
                                    parentizeEffects = true;
                                    y = 0f;
                                    effect = ExoShootFx.directorEngine;
                                    progress = PartProgress.recoil;
                                    randomEffectRot = 5;
                                    effectChance = 0.2f;
                                }}
                        );
                        bullet = new ContinuousFlameBulletType(){{
                            damage = 10f;
                            length = 90;
                            drawFlare = false;
                            hitColor = Pal.techBlue;
                            shootEffect = Fx.none;
                            hitEffect = Fx.hitFlameBeam;
                            width = 4.7f;
                            oscScl = 1.2f;
                            oscMag = 0.3f;
                            knockback = 1f;
                            colors = new Color[]{
                                    Color.valueOf("2645df").cpy().a(0.7f),
                                    Color.valueOf("2645df").cpy().a(0.5f),
                                    Color.valueOf("4f7ddf"),
                                    Pal.techBlue,
                                    Color.white
                            };
                        }};
                    }},
                    new Weapon(name + "-weapon") {{
                        top = false;
                        y = -7.75f;
                        x = 0f;
                        reload = 5;
                        baseRotation = -180;
                        controllable = false;
                        alwaysShooting = true;
                        alwaysShootWhenMoving = true;
                        minShootVelocity = 1.75f;
                        continuous = true;
                        alwaysContinuous = true;
                        mirror = false;
                        rotate = false;
                        alternate = false;
                        ejectEffect = Fx.none;
                        shootY = 0;
                        continuous = true;
                        shootSound = Sounds.none;
                        parts.addAll(
                                new EffectSpawnPart() {{
                                    useProgress = true;
                                    parentizeEffects = true;
                                    y = 0f;
                                    effect = ExoShootFx.directorEngine;
                                    progress = PartProgress.recoil;
                                    randomEffectRot = 5;
                                    effectChance = 0.2f;
                                }}
                        );
                        bullet = new ContinuousFlameBulletType(){{
                            damage = 15f;
                            length = 130;
                            lifetime = 5.5f;
                            drawFlare = false;
                            hitColor = Pal.techBlue;
                            shootEffect = Fx.none;
                            hitEffect = Fx.hitFlameBeam;
                            width = 6f;
                            oscScl = 1.2f;
                            oscMag = 0.3f;
                            knockback = 1f;
                            colors = new Color[]{
                                    Color.valueOf("2645df").cpy().a(0.7f),
                                    Color.valueOf("2645df").cpy().a(0.5f),
                                    Color.valueOf("4f7ddf"),
                                    Pal.techBlue,
                                    Color.white
                            };
                        }};
                    }}
            );
        }};

        bedrockBreaker = new HadroxUnitType("mt-mrk2-bedrock-breaker"){{
            constructor = LegsUnit::create;
            outlineRadius = 5;
            drag = 0.1f;
            speed = 0.35f;
            hitSize = 56;
            health = 67000;
            armor = 30f;
            drawShields = false;
            rotateSpeed = 1.2f;
            faceTarget= false;
            lockLegBase = true;
            legContinuousMove = true;
            legCount = 6;
            legLength = 50f;
            legSpeed = 0.8f;
            legMoveSpace = 0.85f;
            rippleScale = 3.2f;
            baseLegStraightness = 0.8f;
            stepShake = 1.5f;
            legPairOffset = 2;
            legExtension = -15f;
            legBaseOffset = 22f;
            legMaxLength = 1.6f;

            legSplashDamage = 172;
            legSplashRange = 32;
            drownTimeMultiplier = 2f;

            hovering = true;
            shadowElevation = 0.4f;
            groundLayer = Layer.legUnit;
            parts.addAll(

            );
            weapons.add(new Weapon("exogenesis-mt-mrk2-bedrock-breaker-weaponBody"){{
                shootSound = ExoSounds.jupiterShoot;
                mirror = false;
                shootCone = 30f;
                rotateSpeed = 0.5f;
                top = true;
                rotate = true;
                x = 0f;
                y = 0;
                recoils = 2;
                recoil = 0f;
                reload = 25f;
                shake = 3f;
                velocityRnd = 0.1f;
                inaccuracy = 2;
                heatColor = Color.red;
                parts.add(
                        new RegionPart("-barrels-1") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 1;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            moveY = -8f;
                        }},
                        new RegionPart("-barrels-2") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 0;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            moveY = -8f;
                        }}
                );
                shoot = new ShootBarrel() {{
                    barrels = new float[]{
                            7.0f, 44.0f, 0f,
                            -7.0f, 44.0f, 0f,
                    };
                }};
                bullet = new ExoBasicBulletType(29, 560){{
                    width = 30f;
                    height = 55f;
                    hitSize = 18f;
                    knockback = 5;
                    shrinkY = shrinkX = 0f;
                    addDamageMultiplier(
                            ExoDamageTypes.kinetic, 0.8f,
                            ExoDamageTypes.pierce, 0.2f
                    );
                    lifetime = 25;
                    pierceArmor = true;
                    pierce = true;
                    pierceCap = 1;
                    shootEffect = new MultiEffect(ExoFx.shootGiant, Fx.colorSparkBig);
                    hitEffect = despawnEffect = ExoFx.blastExplosionColor;
                    backColor = trailColor = hitColor = ExoPal.empyreanPinkDark;
                    lightningColor = lightColor = ExoPal.empyreanPinkDark;

                    trailChance = 1f;
                    trailEffect = Fx.missileTrail;
                    trailParam = 4f;
                    trailLength = 6;
                    trailWidth = 2f;
                    lightningDamage = 20;
                    lightning = 3;
                    lightningLength = 2;
                    lightningLengthRand = 1;
                    lightningCone = 35f;

                }};
            }});

        }};
        heliumFlashTurret = new ErekirUnitType("Helium-flash-turret"){{
            constructor = UnitEntity::create;
            shadowElevation = 2;
            physics = false;
            useUnitCap = false;
            wobble = false;
            speed = 0f;
            hitSize = 47f;
            lifetime = 300;
            health = 2650f;
            flying = true;
            faceTarget = true;
            lowAltitude = true;
            armor = 8;
            trailColor = engineColor = ExoPal.prometheusColor;
            rotateSpeed = 2.6f;
            engineSize = 0;
            engineOffset = 0;
            setEnginesMirror(
                    new UnitEngine(19.5f, -12, 5f, 315f),
                    new UnitEngine(9.5f, -21, 3f, 315f)
            );
            weapons.add(new Weapon("star") {{
                reload = 220f;
                mirror = false;
                x = 0;
                y = 0;
                top = false;
                shoot.firstShotDelay = 75;
                shootStatusDuration = 90;
                shootStatus = StatusEffects.unmoving;
                shootSound = Sounds.shootBeamPlasma;
                showStatSprite = false;
                parts.add(
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 1f;
                            effect = ExoChargeFx.heliumFlashChargeLines;
                            progress = PartProgress.charge;
                            effectColor = Color.white;
                            randomEffectRot = 360;
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 0f;
                            effect = ExoChargeFx.heliumFlashChargeLinesFast;
                            progress = PartProgress.charge;
                            effectColor = Color.white;
                            randomEffectRot = 360;
                            effectChance = 0.4f;
                        }}
                );
                recoil = 0;
                shake = 1f;
                bullet = new StarBulletType(18.8f, 185){{
                    radius = 23;
                    drag = 0.08f;
                    trailChance = 0.6f;
                    hitShake = 35;
                    trailEffect = new ParticleEffect() {{
                        colorFrom =  ExoPal.cronusRed;
                        colorTo = ExoPal.cronusRedDark.cpy().a(0.4f);
                        sizeChangeStart = 5f;
                        particles = 8;
                        cone = 360;
                        lifetime = 35;
                        region = "circle-shadow";
                        baseLength = 5;
                        length = 10;
                        interp = Interp.pow4Out;
                        sizeInterp = Interp.pow2In;
                        sizeFrom = 6;
                        sizeTo = 0.3f;
                    }};
                    chargeEffect = new MultiEffect(ExoChargeFx.heliumFlashCharge);
                    realColor1 = ExoPal.cronusRed;
                    realColor = ExoPal.cronusRedlight;
                    trailColor = hitColor = lightColor = ExoPal.cronusRed;
                    pierce = pierceBuilding = false;
                    scaleLife = false;
                    splashDamagePierce = true;
                    hitSound = Sounds.acceleratorLaunch;
                    splashDamageRadius = 100f;
                    splashDamage = 600;
                    despawnHit = true;
                    collides = true;
                    lifetime = 100;
                    despawnEffect = hitEffect = new MultiEffect(
                            new ParticleEffect() {{
                                colorFrom =  ExoPal.cronusRedlight;
                                colorTo = ExoPal.cronusRed.cpy().a(0.6f);
                                particles = 1;
                                randLength = false;
                                lifetime = 12;
                                clipSize = 200;
                                region = "circle-shadow";
                                sizeChangeStart = 4f;
                                length = 0;
                                interp = Interp.circleOut;
                                sizeFrom = 34;
                                sizeTo = 335f;
                            }},
                            new WaveEffect() {{
                                colorFrom = colorTo = Color.white;
                                lifetime = 10;
                                clipSize = 200;
                                interp = Interp.fastSlow;
                                strokeFrom = 15;
                                strokeTo = 5;
                                sizeFrom = 0;
                                sizeTo = 300f;
                            }},
                            new ParticleEffect() {{
                                colorFrom =  ExoPal.cronusRedlight;
                                colorTo = ExoPal.cronusRed;
                                sizeChangeStart = 13f;
                                particles = 1;
                                randLength = false;
                                lifetime = 35;
                                region = "circle";
                                clipSize = 200;
                                length = 0;
                                interp = Interp.pow4Out;
                                sizeFrom = 35;
                                sizeTo = 0.3f;
                            }},
                            new ParticleEffect() {{
                                colorFrom =  ExoPal.cronusRed;
                                colorTo = ExoPal.cronusRed.cpy().a(0.9f);
                                sizeChangeStart = 8f;
                                particles = 1;
                                randLength = false;
                                lifetime = 35;
                                region = "circle-shadow";
                                clipSize = 200;
                                length = 0;
                                interp = Interp.pow4Out;
                                sizeFrom = 45;
                                sizeTo = 0.3f;
                            }},
                            ExoFx.heliumStarFlash
                    );
                }};
            }});
        }};
        prometheus = new ErekirUnitType("prometheus") {{
            constructor = TankUnit::create;
            databaseTag = "titan-units";
            speed = 0.34f;
            hitSize = 110f;
            health = 80000f;
            outlineRadius = 6;
            fogRadius = 50;
            crushDamage = 1.5f;
            faceTarget = false;
            singleTarget = true;
            armor = 75;
            shadowElevation = 0.1f;
            omniMovement = false;
            treadPullOffset = 1;
            rotateSpeed = 0.45f;
            treadRects = new Rect[]{new Rect(65, 70, 131, 180), new Rect(46, -248, 85, 63), new Rect(166, -183.5f, 32, 39)};
            weapons.add(new Weapon("exogenesis-prometheus-weapon") {{
                shootSound = Sounds.shootConquer;
                shadow = 50f;
                heatColor = Color.valueOf("f9350f");
                top = rotate = true;
                mirror = false;
                shake = 14f;
                shootY = 0f;
                x = 0;
                y = -11;
                reload = 60f;
                recoils = 4;
                recoil = 3f;
                layerOffset = 1;
                rotateSpeed = 0.6f;
                cooldownTime = 350f;
                shoot = new ShootBarrel() {{
                    barrels = new float[]{
                            19.75f, 65.25f, 0f,
                            9f, 65.25f, 0f,
                            -9f, 65.25f, 0f,
                            -19.75f, 65.25f, 0f,
                    };
                }};

                parts.addAll(
                        new RegionPart("-tungsten-sink-1") {{
                            mirror = false;
                            recoilIndex = 3;
                            progress = PartProgress.recoil;
                            moveY = -6f;
                        }},
                        new RegionPart("-tungsten-sink-2") {{
                            mirror = false;
                            recoilIndex = 2;
                            progress = PartProgress.recoil;
                            moveY = -6f;
                        }},
                        new RegionPart("-tungsten-sink-3") {{
                            mirror = false;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -6f;
                        }},
                        new RegionPart("-tungsten-sink-4") {{
                            mirror = false;
                            recoilIndex = 0;
                            progress = PartProgress.recoil;
                            moveY = -6f;
                        }},
                        new RegionPart("-sink"){{
                            progress = PartProgress.warmup;
                            mirror = true;
                            heatProgress = p -> Mathf.absin(Time.time, 7f, 1f);
                            moves.add(new PartMove(PartProgress.recoil, 6/4f, 6/4f, 0f));
                            layerOffset = -0.01f;
                            heatLayerOffset = 0.005f;
                            heatColor = new Color(1f, 0.1f, 0.1f);
                            moveX = 37f / 4f;
                            moveY = -37f / 4f;
                        }},
                        new RegionPart("-barrel-1") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 3;
                            progress = PartProgress.recoil;
                            moveY = -8f;
                        }},
                        new RegionPart("-barrel-2") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 2;
                            progress = PartProgress.recoil;
                            moveY = -8f;
                        }},
                        new RegionPart("-barrel-3") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -8f;
                        }},
                        new RegionPart("-barrel-4") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 0;
                            progress = PartProgress.recoil;
                            moveY = -8f;
                        }}
                );
                bullet = new BasicBulletType(13f, 820) {{
                    sprite = "missile-large";
                    width = 19f;
                    height = 39f;
                    splashDamage = 157;
                    splashDamageRadius = 50;
                    pierceArmor = true;
                    hitSound = Sounds.explosionTitan;
                    hitShake = 8;
                    lifetime = 38f;
                    hitColor = trailColor = backColor = ExoPal.prometheusColor;
                    status = StatusEffects.blasted;
                    statusDuration = 100;
                    fragOnHit = false;
                    fragRandomSpread = 55f;
                    fragBullets = 9;
                    fragLifeMin = 0.45f;
                    fragVelocityMin = 0.75f;

                    fragBullet = new BasicBulletType(9f, 60){{
                        sprite = "missile";
                        width = 9f;
                        height = 16f;
                        lifetime = 28f;
                        hitSize = 11f;
                        backColor = hitColor = trailColor = ExoPal.prometheusColor;
                        frontColor = Color.white;
                        trailWidth = 2.5f;
                        trailLength = 6;
                        hitEffect = despawnEffect = Fx.blastExplosion;
                    }};
                    smokeEffect = new Effect(20, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(ExoPal.prometheusColor, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.8f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.6f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(6f * e.fout());
                    });
                    shootEffect = new MultiEffect(ExoFx.shootGiant, Fx.blastExplosion, Fx.shootSmokeTitan);
                    hitEffect = new MultiEffect(ExoFx.PrometheusSmoke, ExoFx.PrometheusExplosionSplash, Fx.flakExplosionBig);
                    trailEffect = new Effect(20, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(ExoPal.prometheusColor, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.8f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Lines.stroke(6f * e.fout());
                    });
                    trailRotation = true;
                    trailInterval = 8;
                    trailLength = 10;
                    trailWidth = 5.5f;
                }};
            }});
            weapons.add(new Weapon("exogenesis-prometheus-machine-gun") {{
                reload = 60f;
                mirror = rotate = true;
                cooldownTime = 80;
                rotateSpeed = 1.5f;
                x = 30;
                y = 24;
                shoot = new ShootPattern() {{
                    shots = 4;
                }};
                shootY = inaccuracy = 8;
                velocityRnd = 0.2f;
                shootSound = Sounds.shootArtillery;
                ejectEffect = Fx.casing2;
                heatColor = Color.valueOf("f9350f");
                recoil = 4;
                shake = 1.8f;
                parts.addAll(
                        new RegionPart("-glow") {{
                            color = Color.red;
                            colorTo = Color.red;
                            blending = Blending.additive;
                            outline = mirror = false;
                        }}
                );
                bullet = new ArtilleryBulletType() {{
                    damage = 115f;
                    hitEffect = Fx.massiveExplosion;
                    speed = 4.5f;
                    lifetime = 90;
                    shootEffect = new MultiEffect(Fx.shootBig2, Fx.shootBigSmoke);
                    status = StatusEffects.blasted;
                    statusDuration = 100;
                    width = height = 19;
                    splashDamage = 40f;
                    splashDamageRadius = 60;
                    trailLength = 10;
                    trailWidth = 3.5f;
                    backColor = trailColor = lightColor = Color.valueOf("feb380");
                }};
            }});
            weapons.add(new Weapon("exogenesis-prometheus-machine-gun") {{
                reload = 60f;
                mirror = rotate = true;
                cooldownTime = 80;
                rotateSpeed = 1.5f;
                x = 38;
                y = -15;
                shoot = new ShootPattern() {{
                    shots = 4;
                }};
                shootY = inaccuracy = 8;
                velocityRnd = 0.2f;
                shootSound = Sounds.shootArtillery;
                ejectEffect = Fx.casing2;
                heatColor = Color.valueOf("f9350f");
                recoil = 4;
                shake = 1.8f;
                parts.addAll(
                        new RegionPart("-glow") {{
                            color = Color.red;
                            colorTo = Color.red;
                            blending = Blending.additive;
                            outline = mirror = false;
                        }}
                );
                bullet = new ArtilleryBulletType() {{
                    damage = 115f;
                    hitEffect = Fx.massiveExplosion;
                    speed = 4.5f;
                    lifetime = 90;
                    shootEffect = new MultiEffect(Fx.shootBig2, Fx.shootBigSmoke);
                    status = StatusEffects.blasted;
                    statusDuration = 100;
                    width = height = 19;
                    splashDamage = 40f;
                    splashDamageRadius = 60;
                    trailLength = 10;
                    trailWidth = 3.5f;
                    backColor = trailColor = lightColor = Color.valueOf("feb380");
                }};
            }});
        }};
        atlas = new ErekirUnitType("atlas") {{
            constructor = LegsUnit::create;
            databaseTag = "titan-units";
            fogRadius = 50;
            speed = 0.40f;
            hitSize = 56f;
            health = 78000f;
            outlineRadius = 6;

            faceTarget = singleTarget = true;
            armor = 30;
            shadowElevation = 0.3f;
            allowLegStep = hovering = true;
            rotateSpeed = 0.5f;

            legStraightLength = 0.9f;
            legMaxLength = 1.2f;
            legStraightness = 0.6f;
            baseLegStraightness = 0.65f;
            legSpeed = 0.3f;
            legMoveSpace = 0.5f;
            legPhysicsLayer = false;
            legLength = 60;
            legCount = 6;
            legExtension = -4;
            legContinuousMove = lockLegBase = true;
            stepShake = 3;
            rippleScale = 6.8f;
            legPairOffset = 4;
            legBaseOffset = 46;
            legSplashDamage = 156;
            legSplashRange = 50;
            groundLayer = 77;

            for(int j = 0; j < 4; j++){
                int i = j;
                parts.add(new RegionPart("-spine"){{
                    layerOffset = -0.01f;
                    heatLayerOffset = 0.005f;
                    x = 13f;
                    y  = 7 * i;
                    moveX = 28f + i * 3.5f;
                    moveY = 22f + -24f * i;
                    moveRot = 50f - i * 15f;

                    mirror = true;
                    progress = PartProgress.warmup.delay(i * 0.2f);
                    heatProgress = p -> Mathf.absin(Time.time + i * 14f, 7f, 1f);

                    heatColor = Pal.techBlue;
                }});
            }
            /*
            weapons.add(new Weapon("atlas-boom") {{
                reload = 800f;
                mirror = false;
                x = 0;
                y = 4.5f;
                shootY = 0;
                shootStatus = StatusEffects.unmoving;
                shootStatusDuration = 150;
                shoot.firstShotDelay = 150;
                shootSound = ExoSounds.bigLaserShoot;
                smoothReloadSpeed = 0.15f;
                shootWarmupSpeed = 0.05f;
                minWarmup = 0.9f;
                recoilTime = 500;
                recoil = 0;
                shake = 1f;
                parts.addAll(
                        new HoverPart() {{
                            color = Pal.techBlue;
                            circles = 5;
                            stroke = 3f;
                            phase = 170;
                            radius = 28;
                            layer = Layer.effect;
                            y = 2.5f;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.warmup.delay(0.2f);
                            color = Pal.techBlue;
                            circle = hollow = true;
                            stroke = 0f;
                            strokeTo = 1.9f;
                            radius = radiusTo = 18;
                            layer = Layer.effect;
                            y = -42;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.warmup.delay(0.2f);
                            color = Pal.techBlue;
                            circle = hollow = true;
                            sides = 4;
                            rotateSpeed = 0.7f;
                            stroke = 0f;
                            strokeTo = 1.3f;
                            radius = radiusTo = 17;
                            layer = Layer.effect;
                            y = -42;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.warmup.delay(0.2f);
                            color = Pal.techBlue;
                            circle = hollow = true;
                            sides = 4;
                            rotateSpeed = -0.7f;
                            stroke = 0f;
                            strokeTo = 1.3f;
                            radius = radiusTo = 17;
                            layer = Layer.effect;
                            y = -42;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.warmup.delay(0.2f);
                            color = Pal.techBlue;
                            circle = hollow = true;
                            stroke = 0f;
                            strokeTo = 0.7f;
                            radius = radiusTo = 9;
                            layer = Layer.effect;
                            y = -42;
                        }},
                        new HaloPart() {{
                            progress = PartProgress.warmup.delay(0.2f);
                            color = Pal.techBlue;
                            tri = true;
                            haloRotateSpeed = -0.7f;
                            haloRadius = haloRadiusTo = 17.5f;
                            stroke = 0f;
                            strokeTo = 2f;
                            shapes = 2;
                            triLengthTo = 8;
                            triLength = 0;
                            radius = 4.6f;
                            layer = Layer.effect;
                            y = -42;
                        }},
                        new HaloPart() {{
                            progress = PartProgress.warmup.delay(0.2f);
                            color = Pal.techBlue;
                            tri = true;
                            haloRotateSpeed = 0.7f;
                            haloRadius = haloRadiusTo = 17.5f;
                            stroke = 0f;
                            strokeTo = 2f;
                            shapes = 2;
                            triLengthTo = 8;
                            triLength = 0;
                            radius = 4.6f;
                            layer = Layer.effect;
                            y = -42;
                        }},
                        // weapon parts
                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            color = Color.white;
                            circle = true;
                            radius = 10f;
                            radiusTo = 1.5f;
                            layer = 114;
                            y = 2.5f;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            color = Color.valueOf("aec6ff");
                            circle = true;
                            radius = 20;
                            radiusTo = 3;
                            layer = Layer.effect;
                            y = 2.5f;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            color = Color.valueOf("8ca9e855");
                            circle = true;
                            radius = 26;
                            radiusTo = 4;
                            layer = Layer.effect;
                            y = 2.5f;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            color = Color.valueOf("597cff45");
                            circle = true;
                            radius = 29f;
                            radiusTo = 4.2f;
                            layer = Layer.effect;
                            y = 2.5f;
                        }}
                );
                bullet = new EmpBulletType() {{
                    parts.addAll(
                            new ShapePart() {{
                                color = Color.white;
                                circle = true;
                                radius = radiusTo = 15;
                                layer = 114;
                            }},
                            new ShapePart() {{
                                color = Color.valueOf("aec6ff");
                                circle = true;
                                radius = radiusTo = 25;
                                layer = Layer.effect;
                            }},
                            new ShapePart() {{
                                color = Color.valueOf("8ca9e855");
                                circle = true;
                                radius = radiusTo = 31;
                                layer = Layer.effect;
                            }},
                            new ShapePart() {{
                                color = Color.valueOf("597cff45");
                                circle = true;
                                radius = radiusTo = 34;
                                layer = Layer.effect;
                            }},
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                haloRotateSpeed = -2.4f;
                                haloRadius = haloRadiusTo = 36f;
                                stroke = strokeTo = 2f;
                                shapes = 2;
                                triLengthTo = triLength = 9;
                                radius = 35f;
                                layer = Layer.effect;
                            }},
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                shapeRotation = 180;
                                haloRotateSpeed = -2.4f;
                                haloRadius = haloRadiusTo = 36f;
                                stroke = strokeTo = 2f;
                                shapes = 2;
                                triLengthTo = triLength = 6;
                                radius = 12f;
                                layer = Layer.effect;
                            }},
                            //1
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                haloRotateSpeed = -2.7f;
                                haloRadius = haloRadiusTo = 36f;
                                stroke = strokeTo = 2f;
                                shapes = 1;
                                triLengthTo = triLength = 9;
                                radius = 35f;
                                layer = Layer.effect;
                            }},
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                shapeRotation = 180;
                                haloRotateSpeed = -2.7f;
                                haloRadius = haloRadiusTo = 36f;
                                stroke = strokeTo = 2f;
                                shapes = 1;
                                triLengthTo = triLength = 6;
                                radius = 12f;
                                layer = Layer.effect;
                            }},
                            //2
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                haloRotateSpeed = -1.7f;
                                haloRadius = haloRadiusTo = 36f;
                                stroke = strokeTo = 2f;
                                shapes = 1;
                                triLengthTo = triLength = 9;
                                radius = 35f;
                                layer = Layer.effect;
                            }},
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                shapeRotation = 180;
                                haloRotateSpeed = -1.7f;
                                haloRadius = haloRadiusTo = 36f;
                                stroke = strokeTo = 2f;
                                shapes = 1;
                                triLengthTo = triLength = 6;
                                radius = 12f;
                                layer = Layer.effect;
                            }},
                            //3
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                haloRotateSpeed = 2f;
                                haloRadius = haloRadiusTo = 36f;
                                stroke = strokeTo = 2f;
                                shapes = 1;
                                triLengthTo = triLength = 9;
                                radius = 35f;
                                layer = Layer.effect;
                            }},
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                shapeRotation = 180;
                                haloRotateSpeed = 2f;
                                haloRadius = haloRadiusTo = 36f;
                                stroke = strokeTo = 2f;
                                shapes = 1;
                                triLengthTo = triLength = 6;
                                radius = 12f;
                                layer = Layer.effect;
                            }},
                            //4
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                haloRotateSpeed = 1.2f;
                                haloRadius = haloRadiusTo = 32f;
                                stroke = strokeTo = 2f;
                                shapes = 1;
                                triLengthTo = triLength = 9;
                                radius = 28f;
                                layer = Layer.effect;
                            }},
                            new HaloPart() {{
                                color = Pal.techBlue;
                                tri = true;
                                shapeRotation = 180;
                                haloRotateSpeed = 1.2f;
                                haloRadius = haloRadiusTo = 32f;
                                stroke = strokeTo = 2f;
                                shapes = 1;
                                triLengthTo = triLength = 6;
                                radius = 12f;
                                layer = Layer.effect;
                            }}
                            //5
                    );
                    width = height = 0;
                    backColor = hitColor = trailColor = Pal.techBlue;
                    lifetime = 160f;
                    scaleLife = scaledSplashDamage = true;
                    hitSound = Sounds.largeExplosion;
                    chargeEffect = new MultiEffect(
                            new WaveEffect() {{
                                colorFrom = Pal.techBlue;
                                colorTo = Color.valueOf("aec6ff");
                                sizeFrom = 180;
                                sizeTo = 0f;
                                lifetime = 150f;
                                strokeTo = 7;
                                strokeFrom = 0f;
                            }},
                            new WaveEffect() {{
                                colorFrom = Pal.techBlue;
                                colorTo = Color.valueOf("aec6ff");
                                interp = Interp.pow5Out;
                                sizeFrom = 180;
                                sizeTo = 0f;
                                lifetime = 150f;
                                strokeTo = 7;
                                strokeFrom = 0f;
                            }},
                            new WaveEffect() {{
                                colorFrom = Pal.techBlue;
                                colorTo = Color.valueOf("aec6ff");
                                sizeFrom = 150;
                                sizeTo = 0f;
                                lifetime = 130f;
                                strokeTo = 6;
                                strokeFrom = 0f;
                            }},
                            new WaveEffect() {{
                                colorFrom = Pal.techBlue;
                                colorTo = Color.valueOf("aec6ff");
                                sizeFrom = 120;
                                sizeTo = 0f;
                                lifetime = 120f;
                                strokeTo = 4;
                                strokeFrom = 0f;
                            }});
                    hitEffect = new MultiEffect(
                            new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                particles = 30;
                                length = 150;
                                baseLength = 30;
                                lifetime = 240;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                sizeFrom = 27;
                                sizeTo = 1;
                                lightColor = colorFrom = colorTo = Pal.techBlue;
                            }},
                            new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                particles = 30;
                                length = 180;
                                baseLength = 30;
                                lifetime = 60;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                sizeFrom = 15;
                                sizeTo = 1;
                                lightColor = colorFrom = colorTo = Pal.techBlue;
                            }},
                            new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                particles = 30;
                                length = 120;
                                baseLength = 30;
                                lifetime = 180;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                sizeFrom = 20;
                                sizeTo = 1;
                                lightColor = colorFrom = colorTo = Pal.techBlue;
                            }},
                            new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                particles = 20;
                                length = 180;
                                baseLength = 30;
                                lifetime = 220;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                sizeFrom = 35;
                                sizeTo = 1;
                                lightColor = colorFrom = colorTo = Pal.techBlue;
                            }},
                            new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                particles = 35;
                                layer = 99;
                                length = 160;
                                baseLength = 30;
                                lifetime = 160;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                sizeFrom = 21;
                                sizeTo = 10;
                                lightColor = colorFrom = colorTo = Color.valueOf("7d7d7d");
                            }},
                            new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                particles = 35;
                                layer = 99;
                                length = 160;
                                baseLength = 30;
                                lifetime = 180;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                sizeFrom = 25;
                                sizeTo = 18;
                                lightColor = colorFrom = colorTo = Color.valueOf("7d7d7d");
                            }},
                            new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                line = true;
                                particles = 35;
                                length = 275;
                                offset = 40;
                                strokeFrom = 5;
                                strokeTo = 0;
                                lifetime = 160;
                                lenFrom = 20;
                                lenTo = 10;
                                lightColor = colorFrom = Pal.techBlue;
                                colorTo = Color.valueOf("aec6ff");
                            }},
                            new WaveEffect() {{
                                colorTo = Pal.techBlue;
                                colorFrom = Color.valueOf("aec6ff");
                                interp = Interp.circleOut;
                                sizeFrom = 20;
                                sizeTo = 150f;
                                lifetime = 55;
                                strokeTo = 0;
                                strokeFrom = 10f;
                            }},
                            new WaveEffect() {{
                                colorTo = Pal.techBlue;
                                colorFrom = Color.valueOf("aec6ff");
                                interp = Interp.circleOut;
                                sizeFrom = 10;
                                sizeTo = 100f;
                                lifetime = 55;
                                strokeTo = 0;
                                strokeFrom = 7f;
                            }});
                    speed = 4f;
                    damage = 260f;
                    recoil = 0.6f;
                    splashDamage = 1275;
                    splashDamageRadius = 100;
                    buildingDamageMultiplier = 1.45f;
                    collidesTiles = true;
                    collidesAir = collidesGround = false;
                    radius = 150f;
                    lightRadius = 60;
                    timeIncrease = 0f;
                    powerDamageScl = 1;
                    powerSclDecrease = 0.3f;
                    unitDamageScl = 0.2f;
                    status = StatusEffects.freezing;
                    statusDuration = 100;
                    shootEffect = Fx.lightningShoot;
                    homingPower = 0.0678f;
                    homingRange = 40;
                    trailSinScl = 2.4f;
                    trailSinMag = 1.2f;
                    trailLength = 26;
                    trailWidth = 9f;
                    trailChance = 0.3f;
                    trailParam = 3.5f;
                    trailEffect = new ParticleEffect() {{
                        particles = 5;
                        length = baseLength = 13.5f;
                        lifetime = 30f;
                        cone = 360;
                        colorFrom = trailColor;
                        colorTo = Color.valueOf("8ca9e8AA");
                        sizeFrom = 10f;
                        sizeTo = 0f;
                    }};
                    intervalBullets = 1;
                    intervalRandomSpread = 60;
                    bulletInterval = 2;
                    intervalBullet = new EmpBulletType() {{
                        width = height = 15f;
                        hitPowerEffect = hitEffect = Fx.none;
                        lifetime = 35f;
                        radius = 140;
                        hitColor = backColor = trailColor = Pal.techBlue;
                        frontColor = Color.white;
                        unitDamageScl = 0.1f;
                        trailWidth = 2.1f;
                        trailLength = 5;
                        despawnHit = true;
                        collides = false;
                        instantDisappear = true;
                        lightningColor = Pal.techBlue;
                        lightning = 3;
                        lightningDamage = 32;
                        lightningLength = 4;
                        lightningCone = 360;
                        lightningLengthRand = 7;
                        buildingDamageMultiplier = 0.3f;
                        fragBullets = 1;
                        fragLifeMin = 0.3f;
                        fragBullet = new BasicBulletType(6f, 130) {{
                            parts.addAll(
                                    new ShapePart() {{
                                        color = Color.white;
                                        circle = true;
                                        radius = radiusTo = 1.5f;
                                        layer = 114;
                                    }},
                                    new ShapePart() {{
                                        color = Color.valueOf("aec6ff");
                                        circle = true;
                                        radius = radiusTo = 3.5f;
                                        layer = Layer.effect;
                                    }},
                                    new ShapePart() {{
                                        color = Color.valueOf("8ca9e855");
                                        circle = true;
                                        radius = radiusTo = 5.5f;
                                        layer = Layer.effect;
                                    }},
                                    new ShapePart() {{
                                        color = Color.valueOf("597cff45");
                                        circle = true;
                                        radius = radiusTo = 6;
                                        layer = Layer.effect;
                                    }}
                            );
                            width = height = 0f;
                            lifetime = 60f;
                            backColor = hitColor = trailColor = Pal.techBlue;
                            frontColor = Color.white;
                            hitSound = Sounds.explosion;
                            drag = 0.019f;
                            pierceBuilding = true;
                            pierceCap = 2;
                            pierce = despawnHit = true;
                            weaveMag = 2;
                            weaveScale = 8;
                            homingPower = 0.0002f;
                            homingRange = 100;
                            trailSinScl = 2.4f;
                            trailSinMag = 0.8f;
                            trailParam = 1.5f;
                            trailWidth = 2.5f;
                            trailLength = 9;
                            hitEffect = ExoFx.colorBombSmaller;
                        }};
                    }};
                    fragLifeMin = 0.2f;
                    fragBullets = 14;
                    fragBullet = new ArtilleryBulletType(5.4f, 32) {{
                        buildingDamageMultiplier = 1.3f;
                        parts.addAll(
                                new FlarePart() {{
                                    progress = PartProgress.life;
                                    color1 = Pal.techBlue;
                                    sides = 2;
                                    stroke = 3.5f;
                                    radius = radiusTo = 15;
                                    layer = Layer.effect;
                                }}
                        );
                        hitEffect = new MultiEffect(Fx.massiveExplosion, Fx.scatheSlash);
                        despawnHit = true;
                        knockback = 0.8f;
                        lifetime = 30f;
                        width = height = 18f;
                        splashDamageRadius = 50f;
                        splashDamage = 100f;
                        backColor = trailColor = hitColor = Pal.techBlue;
                        frontColor = Color.white;
                        despawnShake = 7f;
                        lightRadius = 30f;
                        lightColor = Pal.techBlue;
                        lightOpacity = 0.5f;
                        trailLength = 20;
                        trailWidth = 3.5f;
                        trailEffect = Fx.none;
                    }};
                }};
            }});
             */
            weapons.add(new Weapon("exogenesis-atlas-energy-mount") {{
                reload = 280f;
                mirror = rotate = true;
                shootCone = 45;
                cooldownTime = 80;
                layerOffset = 2;
                rotateSpeed = 2;
                x = 44;
                y = -5;
                smoothReloadSpeed = 0.15f;
                shootWarmupSpeed = 0.05f;
                minWarmup = 0.9f;
                alwaysShootWhenMoving = true;
                shootY = 7;
                shootSound = Sounds.shootMissileLarge;
                recoil = 3.5f;
                shake = 1.8f;

                parts.addAll(
                        new RegionPart("-front") {{
                            mirror = under = true;
                            layerOffset = -1;
                            outlineLayerOffset = 1;
                            x = 8;
                            y = 7;
                            moveX = 4;
                            progress = PartProgress.warmup;
                            moves.add(new PartMove(PartProgress.reload.shorten(0.5f), 0f, -5f, -33f));
                        }},
                        new RegionPart("-bottom") {{
                            mirror = under = true;
                            layerOffset = -2;
                            y = 3;
                            moveY = -3;
                            progress = PartProgress.warmup;
                            moves.add(new PartMove(PartProgress.reload.shorten(0.5f), 0f, -4f, 0f));
                            moveRot = -13f;
                        }}
                );
                bullet = new BulletType(){{
                    shootEffect = new MultiEffect(Fx.shootBigColor,
                            new Effect(9, e -> {
                        color(Color.white, e.color, e.fin());
                        stroke(0.7f + e.fout());
                        Lines.square(e.x, e.y, e.fin() * 5f, e.rotation + 45f);

                        Drawf.light(e.x, e.y, 23f, e.color, e.fout() * 0.7f);
                    }), new WaveEffect(){{
                        colorFrom = colorTo = Pal.techBlue;
                        sizeTo = 15f;
                        lifetime = 12f;
                        strokeFrom = 3f;
                    }});

                    smokeEffect = Fx.shootBigSmoke2;
                    shake = 2f;
                    speed = 0f;
                    keepVelocity = false;
                    inaccuracy = 2f;

                    spawnUnit = new MissileUnitType("big-thorium-missile"){{
                        speed = 5.6f;
                        databaseTag = "titan-units";
                        maxRange = 15f;
                        hitSize = 20;
                        lifetime = 250f;
                        parts.add(new FlarePart(){{
                            progress = PartProgress.life.slope().curve(Interp.pow2In);
                            radius = 0f;
                            radiusTo = 65f;
                            layer = Layer.effect;
                            stroke = 5f;
                            rotation = 45f;
                            y = -19;
                            followRotation = true;
                        }});
                        engineColor = trailColor = Pal.techBlue;
                        outlineColor = Color.valueOf("36363c");
                        engineLayer = Layer.effect;
                        engineSize = 5.3f;
                        engineOffset = 19f;
                        rotateSpeed = 0.9f;
                        missileAccelTime = 45;
                        trailLength = 22;
                        homingDelay = 5;
                        lowAltitude = true;
                        deathSound = Sounds.explosionReactor;
                        loopSound = Sounds.loopMissileTrail;
                        loopSoundVolume = 0.6f;
                        fogRadius = 0f;
                        health = 800;
                        abilities.add(new MoveEffectAbility(){{
                            effect = Fx.none;
                            rotation = 180f;
                            rotateEffect = true;
                            y = -17f;
                            color = Color.grays(0.6f).lerp(Pal.techBlue, 0.5f).a(0.4f);
                            interval = 3f;
                        }});
                        weapons.add(new Weapon(){{
                            shootCone = 360f;
                            reload = 1;
                            mirror = false;
                            deathExplosionEffect = shootEffect;
                            shootOnDeath = true;
                            shake = 4f;
                            bullet = new ExplosionBulletType(650f, 70f){{
                                hitColor = Pal.techBlue;
                                shootEffect = new MultiEffect(Fx.massiveExplosion, ExoFx.colorBomb, Fx.scatheExplosion, Fx.scatheLight, new WaveEffect() {{
                                    lifetime = 10f;
                                    strokeFrom = 4f;
                                    sizeTo = 130f;
                                }});

                                collidesAir = false;

                                ammoMultiplier = 1f;
                                fragLifeMin = 0.1f;
                                fragBullets = 12;
                                fragBullet = new ArtilleryBulletType(3.4f, 32) {{
                                    drag = 0.02f;
                                    hitEffect = Fx.massiveExplosion;
                                    despawnEffect = Fx.scatheSlash;
                                    knockback = 0.8f;
                                    lifetime = 23f;
                                    width = height = 18f;
                                    collidesTiles = false;
                                    splashDamageRadius = 40f;
                                    splashDamage = 110f;
                                    backColor = trailColor = hitColor = Pal.techBlue;
                                    frontColor = Color.white;
                                    smokeEffect = Fx.shootBigSmoke2;
                                    despawnShake = 7f;
                                    lightRadius = 30f;
                                    lightColor = Pal.techBlue;
                                    lightOpacity = 0.5f;

                                    trailLength = 20;
                                    trailWidth = 3.5f;
                                    trailEffect = Fx.none;
                                }};
                            }};
                        }});
                    }};
                }};
                /*
                bullet = new BasicBulletType() {{
                    shootEffect = Fx.shootBig;
                    hitColor = Pal.techBlue;
                    smokeEffect = Fx.none;
                    spawnUnit = new MissileUnitType("atlas-missile") {{
                        speed = 6;
                        maxRange = 15f;
                        lifetime = 105f;
                        targetable = false;
                        engineColor = trailColor = Pal.techBlue;
                        engineLayer = Layer.effect;
                        engineSize = 3f;
                        engineOffset = 6f;
                        rotateSpeed = 3.9f;
                        trailLength = 6;
                        homingDelay = 25;
                        outlines = drawCell = drawBody = false;
                        lowAltitude = true;
                        deathSound = Sounds.explosion;
                        fogRadius = 0f;
                        health = 100;
                        parts.addAll(
                                new FlarePart() {{
                                    progress = PartProgress.life.slope().curve(Interp.pow3Out);
                                    color1 = Pal.techBlue;
                                    stroke = 5.5f;
                                    radius = 0;
                                    radiusTo = 45;
                                    layer = Layer.effect;
                                }}
                        );
                        weapons.add(new Weapon() {{
                            shootCone = 360f;
                            mirror = false;
                            reload = 1f;
                            deathExplosionEffect = shootEffect;
                            shootOnDeath = true;
                            shake = 2f;
                            bullet = new ExplosionBulletType(140f, 58f) {{
                                hitColor = ExoPal.empyrean;
                                shootEffect = new MultiEffect(ExoFx.colorBombSmaller, new ExplosionEffect() {{
                                    waveColor = sparkColor = Pal.techBlue;
                                    smokes = 12;
                                    smokeSize = 4.7f;
                                    smokeSizeBase = 1.6f;
                                    waveLife = 10;
                                    waveStroke = 3.1f;
                                    waveRad = 65f;
                                    waveRadBase = 2;
                                    sparkLen = 5;
                                    sparks = 12;
                                }});
                                collidesGround = collidesAir = collidesTiles = true;
                                buildingDamageMultiplier = 0.6f;
                            }};
                        }});
                    }};
                }};
                 */
            }});

            weapons.add(new Weapon("exogenesis-atlas-flak-turret") {{
                x = 17.75f;
                y = 34.25f;
                rotateSpeed = 1.5f;
                reload = 130f;
                alternate = false;
                shootSound = Sounds.shootLancer;
                rotate = true;
                targetGround = false;
                recoil = 3f;
                shootY = 2.75f;
                parts.addAll(
                        new RegionPart("-arm") {{
                            mirror = under = true;
                            layerOffset = -1;
                            outlineLayerOffset = 1;
                            moveX = 3;
                            progress = PartProgress.recoil;
                        }}
                );
                bullet = new FlakBulletType(4f, 50) {{
                    width = height = 28f;
                    sprite = "large-bomb";
                    collidesGround = false;
                    shrinkX = shrinkY = 0;
                    spin = 4;
                    explodeDelay = 1;
                    explodeRange = 40;
                    homingDelay = 3f;
                    homingPower = 0.2f;
                    homingRange = 160f;
                    drag = 0.005f;
                    fragRandomSpread = 360f;
                    fragBullets = 7;
                    fragVelocityMin = 1f;

                    fragBullet = new BasicBulletType(8, 53){{
                        sprite = "missile";
                        width = 7f;
                        pierce = true;
                        pierceCap = 2;
                        homingRange = 45;
                        homingPower = 0.3f;
                        homingDelay = 0.6f;
                        height = 13f;
                        lifetime = 13f;
                        backColor = hitColor = trailColor = Pal.techBlue;
                        frontColor = Color.white;
                        trailWidth = 2f;
                        trailLength = 6;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                    }};
                    lifetime = 95f;
                    trailWidth = 6f;
                    trailLength = 5;
                    splashDamageRadius = 50;
                    splashDamage = 25;
                    hitEffect = despawnEffect = new MultiEffect(Fx.circleColorSpark, ExoFx.colorBombSmaller);
                    shootEffect = Fx.shootBig;
                    trailColor = hitColor = backColor = healColor = Pal.techBlue;
                }};
            }});
            weapons.add(new Weapon("exogenesis-atlas-flak-turret") {{
                x = 17.75f;
                y = -17.0f;
                rotateSpeed = 1.5f;
                reload = 130f;
                alternate = false;
                shootSound = Sounds.shootLancer;
                rotate = true;
                targetGround = false;
                recoil = 3f;
                shootY = 2.75f;
                parts.addAll(
                        new RegionPart("-arm") {{
                            mirror = under = true;
                            layerOffset = -1;
                            outlineLayerOffset = 1;
                            moveX = 3;
                            progress = PartProgress.recoil;
                        }}
                );
                bullet = new FlakBulletType(4f, 50) {{
                    width = height = 28f;
                    sprite = "large-bomb";
                    collidesGround = false;
                    shrinkX = shrinkY = 0;
                    spin = 4;
                    explodeDelay = 1;
                    explodeRange = 40;
                    homingDelay = 3f;
                    homingPower = 0.2f;
                    homingRange = 160f;
                    drag = 0.005f;
                    fragRandomSpread = 360f;
                    fragBullets = 7;
                    fragVelocityMin = 1f;

                    fragBullet = new BasicBulletType(8, 53){{
                        sprite = "missile";
                        width = 7f;
                        pierce = true;
                        pierceCap = 2;
                        homingRange = 45;
                        homingPower = 0.3f;
                        homingDelay = 0.6f;
                        height = 13f;
                        lifetime = 13f;
                        backColor = hitColor = trailColor = Pal.techBlue;
                        frontColor = Color.white;
                        trailWidth = 2f;
                        trailLength = 6;
                        hitEffect = despawnEffect = Fx.hitBulletColor;
                    }};
                    lifetime = 95f;
                    trailWidth = 6f;
                    trailLength = 5;
                    splashDamageRadius = 50;
                    splashDamage = 25;
                    hitEffect = despawnEffect = new MultiEffect(Fx.circleColorSpark, ExoFx.colorBombSmaller);
                    shootEffect = Fx.shootBig;
                    trailColor = hitColor = backColor = healColor = Pal.techBlue;
                }};
            }});

            weapons.add(new Weapon("exogenesis-atlas-assualt-weapon") {{
                x = 30.5f;
                y = 50.25f;
                rotateSpeed = 3f;
                reload = 35.1f;
                shootSound = Sounds.shootScepterSecondary;
                targetAir = false;
                alternate = false;
                rotate = true;
                recoil = 3f;
                shootY = 2.75f;
                bullet = new BasicBulletType(6.5f, 68f, "circle-bullet"){{
                    hitEffect = Fx.hitBulletColor;
                    despawnEffect = Fx.hitBulletColor;

                    lifetime = 53;
                    collidesAir = false;

                    shrinkX = shrinkY = 0f;
                    height = width = 5;

                    homingDelay = 1f;
                    homingPower = 0.2f;
                    homingRange = 120f;

                    backColor = trailColor = hitColor = Pal.techBlue;
                    trailWidth = 2.5f;
                    trailLength = 4;

                }
                    //I just didn't want to make a separate bulletType for one turret. (Maybe someday I will).
                    @Override
                    public void draw(Bullet b){
                        super.draw(b);
                        drawTrail(b);
                        int sides = 4;
                        float radius = 0f, radiusTo = 15f, stroke = 3f, innerScl = 0.5f, innerRadScl = 0.33f;
                        Color color1 = Pal.techBlue, color2 = Color.valueOf("d1efff");
                        float progress = b.fslope();
                        float rotation = 45f;
                        float layer = Layer.effect;

                        float z = Draw.z();
                        Draw.z(layer);

                        float rx = b.x, ry = b.y, rad = Mathf.lerp(radius, radiusTo, progress);

                        Draw.color(color1);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke, rad, j * 360f / sides + rotation);
                        }

                        Draw.color(color2);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke * innerScl, rad * innerRadScl, j * 360f / sides + rotation);
                        }

                        Draw.color();
                        Draw.z(z);
                    }};
            }});
            weapons.add(new Weapon("exogenesis-atlas-assualt-weapon") {{
                x = 37.75f;
                y = 36.5f;
                rotateSpeed = 3f;
                reload = 35.15f;
                shootSound = Sounds.shootScepterSecondary;
                alternate = false;
                targetAir = false;
                rotate = true;
                recoil = 3f;
                shootY = 2.75f;
                bullet = new BasicBulletType(6.5f, 68f, "circle-bullet"){{
                    hitEffect = Fx.hitBulletColor;
                    despawnEffect = Fx.hitBulletColor;

                    lifetime = 53;
                    collidesAir = false;

                    shrinkX = shrinkY = 0f;
                    height = width = 5;

                    homingDelay = 1f;
                    homingPower = 0.2f;
                    homingRange = 120f;

                    backColor = trailColor = hitColor = Pal.techBlue;
                    trailWidth = 2.5f;
                    trailLength = 4;

                }
                    //I just didn't want to make a separate bulletType for one turret. (Maybe someday I will).
                    @Override
                    public void draw(Bullet b){
                        super.draw(b);
                        drawTrail(b);
                        int sides = 4;
                        float radius = 0f, radiusTo = 15f, stroke = 3f, innerScl = 0.5f, innerRadScl = 0.33f;
                        Color color1 = Pal.techBlue, color2 = Color.valueOf("d1efff");
                        float progress = b.fslope();
                        float rotation = 45f;
                        float layer = Layer.effect;

                        float z = Draw.z();
                        Draw.z(layer);

                        float rx = b.x, ry = b.y, rad = Mathf.lerp(radius, radiusTo, progress);

                        Draw.color(color1);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke, rad, j * 360f / sides + rotation);
                        }

                        Draw.color(color2);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke * innerScl, rad * innerRadScl, j * 360f / sides + rotation);
                        }

                        Draw.color();
                        Draw.z(z);
                    }};
            }});
            weapons.add(new Weapon("exogenesis-atlas-assualt-weapon") {{
                x = 37.75f;
                y = 21.25f;
                rotateSpeed = 3f;
                reload = 35.2f;
                shootSound = Sounds.shootScepterSecondary;
                alternate = false;
                targetAir = false;
                rotate = true;
                recoil = 3f;
                shootY = 2.75f;
                bullet = new BasicBulletType(6.5f, 68f, "circle-bullet"){{
                    hitEffect = Fx.hitBulletColor;
                    despawnEffect = Fx.hitBulletColor;

                    lifetime = 53;
                    collidesAir = false;

                    shrinkX = shrinkY = 0f;
                    height = width = 5;

                    homingDelay = 1f;
                    homingPower = 0.2f;
                    homingRange = 120f;

                    backColor = trailColor = hitColor = Pal.techBlue;
                    trailWidth = 2.5f;
                    trailLength = 4;

                }
                    //I just didn't want to make a separate bulletType for one turret. (Maybe someday I will).
                    @Override
                    public void draw(Bullet b){
                        super.draw(b);
                        drawTrail(b);
                        int sides = 4;
                        float radius = 0f, radiusTo = 15f, stroke = 3f, innerScl = 0.5f, innerRadScl = 0.33f;
                        Color color1 = Pal.techBlue, color2 = Color.valueOf("d1efff");
                        float progress = b.fslope();
                        float rotation = 45f;
                        float layer = Layer.effect;

                        float z = Draw.z();
                        Draw.z(layer);

                        float rx = b.x, ry = b.y, rad = Mathf.lerp(radius, radiusTo, progress);

                        Draw.color(color1);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke, rad, j * 360f / sides + rotation);
                        }

                        Draw.color(color2);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke * innerScl, rad * innerRadScl, j * 360f / sides + rotation);
                        }

                        Draw.color();
                        Draw.z(z);
                    }};
            }});

            weapons.add(new Weapon("exogenesis-atlas-assualt-weapon") {{
                x = 31.25f;
                y = -27.5f;
                rotateSpeed = 3f;
                reload = 35.25f;
                shootSound = Sounds.shootScepterSecondary;
                alternate = false;
                targetAir = false;
                rotate = true;
                recoil = 3f;
                shootY = 2.75f;
                bullet = new BasicBulletType(6.5f, 58f, "circle-bullet"){{
                    hitEffect = Fx.hitBulletColor;
                    despawnEffect = Fx.hitBulletColor;

                    lifetime = 53;
                    collidesAir = false;

                    shrinkX = shrinkY = 0f;
                    height = width = 5;

                    homingDelay = 1f;
                    homingPower = 0.2f;
                    homingRange = 120f;

                    backColor = trailColor = hitColor = Pal.techBlue;
                    trailWidth = 2.5f;
                    trailLength = 4;

                }
                    //I just didn't want to make a separate bulletType for one turret. (Maybe someday I will).
                    @Override
                    public void draw(Bullet b){
                        super.draw(b);
                        drawTrail(b);
                        int sides = 4;
                        float radius = 0f, radiusTo = 15f, stroke = 3f, innerScl = 0.5f, innerRadScl = 0.33f;
                        Color color1 = Pal.techBlue, color2 = Color.valueOf("d1efff");
                        float progress = b.fslope();
                        float rotation = 45f;
                        float layer = Layer.effect;

                        float z = Draw.z();
                        Draw.z(layer);

                        float rx = b.x, ry = b.y, rad = Mathf.lerp(radius, radiusTo, progress);

                        Draw.color(color1);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke, rad, j * 360f / sides + rotation);
                        }

                        Draw.color(color2);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke * innerScl, rad * innerRadScl, j * 360f / sides + rotation);
                        }

                        Draw.color();
                        Draw.z(z);
                    }};
            }});
            weapons.add(new Weapon("exogenesis-atlas-assualt-weapon") {{
                x = 23.5f;
                y = -42.25f;
                rotateSpeed = 3f;
                reload = 35.3f;
                shootSound = Sounds.shootScepterSecondary;
                alternate = false;
                targetAir = false;
                rotate = true;
                recoil = 3f;
                shootY = 2.75f;
                bullet = new BasicBulletType(6.5f, 58f, "circle-bullet"){{
                    hitEffect = Fx.hitBulletColor;
                    despawnEffect = Fx.hitBulletColor;

                    lifetime = 53;
                    collidesAir = false;

                    shrinkX = shrinkY = 0f;
                    height = width = 5;

                    homingDelay = 1f;
                    homingPower = 0.2f;
                    homingRange = 120f;

                    backColor = trailColor = hitColor = Pal.techBlue;
                    trailWidth = 2.5f;
                    trailLength = 4;

                }
                    //I just didn't want to make a separate bulletType for one turret. (Maybe someday I will).
                    @Override
                    public void draw(Bullet b){
                        super.draw(b);
                        drawTrail(b);
                        int sides = 4;
                        float radius = 0f, radiusTo = 15f, stroke = 3f, innerScl = 0.5f, innerRadScl = 0.33f;
                        Color color1 = Pal.techBlue, color2 = Color.valueOf("d1efff");
                        float progress = b.fslope();
                        float rotation = 45f;
                        float layer = Layer.effect;

                        float z = Draw.z();
                        Draw.z(layer);

                        float rx = b.x, ry = b.y, rad = Mathf.lerp(radius, radiusTo, progress);

                        Draw.color(color1);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke, rad, j * 360f / sides + rotation);
                        }

                        Draw.color(color2);
                        for(int j = 0; j < sides; j++){
                            Drawf.tri(rx, ry, stroke * innerScl, rad * innerRadScl, j * 360f / sides + rotation);
                        }

                        Draw.color();
                        Draw.z(z);
                    }};
            }});
            /*
            weapons.add(new Weapon("exogenesis-atlas-blaster") {{
                reload = 80f;
                mirror = rotate = true;
                rotateSpeed = 1.5f;
                x = 35;
                y = 5f;
                shootSound = Sounds.bolt;
                shoot = new ShootPattern() {{
                    shots = 3;
                    shotDelay = 3.5f;
                }};
                shootCone = 15;
                layerOffset = 2.1f;
                shootY = 7;
                inaccuracy = 1.5f;
                recoil = 3;
                shake = 1f;
                bullet = new BasicBulletType(9f, 155) {{
                    width = 11f;
                    height = 17f;
                    sprite = "circle-bullet";
                    frontColor = Color.white;
                    backColor = hitColor = trailColor = Pal.techBlue;
                    lifetime = 50f;
                    hitEffect = new ParticleEffect() {{
                        particles = 7;
                        line = true;
                        length = 65f;
                        lifetime = 35f;
                        offset = 50;
                        cone = 30;
                        colorFrom = Pal.techBlue;
                        colorTo = Pal.techBlue;
                        lenFrom = lenTo = 8f;
                    }};
                    shrinkY = shrinkX = 0;
                    shootEffect = Fx.lightningShoot;
                    buildingDamageMultiplier = 1.15f;
                    despawnHit = true;
                    trailLength = 10;
                    trailWidth = 3.5f;
                    trailChance = 0.3f;
                    trailEffect = new ParticleEffect() {{
                        particles = 13;
                        length = baseLength = 2.5f;
                        lifetime = 20f;
                        cone = 360;
                        colorFrom = Pal.techBlue;
                        colorTo = Pal.techBlue;
                        sizeFrom = 3f;
                        sizeTo = 0f;
                    }};
                }};
            }});
             */
        }};
        /*
        nemesis = new ErekirUnitType("nemesis") {{
            constructor = UnitEntity::create;
            shadowElevation = 3f;
            fogRadius = 50;
            health = 46500;
            outlineRadius = 6;
            crashDamageMultiplier = 10;
            rotateSpeed = 0.7f;
            armor = 20f;
            speed = 0.88f;
            accel = 0.04f;
            drag = 0.04f;
            range = 200;
            flying = true;
            hitSize = lightRadius = 80f;
            engineSize = 0f;
            faceTarget = singleTarget = lowAltitude = true;
            abilities.add(new EnergyFieldAbility(25f, 45f, 280f){{
                statusDuration = 60f * 6f;
                sectors = 6;
                status = StatusEffects.sapped;
                color = Color.valueOf("a393fe");
                rotateSpeed = 2f;
                y = 25.5f;
                maxTargets = 35;
            }});
            abilities.add(new RegenAbility(){{
                amount = 10f;
            }});
            abilities.add(new SuppressionFieldAbility(){{
                orbRadius = 5.3f;
                reload = 40;
                range = 150;
                layer = 109;
                x = 29;
                y = -16f;
            }});
            abilities.add(new SuppressionFieldAbility(){{
                orbRadius = 5.3f;
                reload = 40;
                range = 150;
                layer = 109;
                x = -29;
                y = -16f;
            }});
            parts.addAll(
            new RegionPart("-glow1"){{
                mirror = false;
                under = true;
                layer = Layer.effect;
                color = colorTo = Color.valueOf("9681fb");
                blending = Blending.additive;
                outline = false;
                progress = PartProgress.warmup;
            }},
            new HoverPart(){{
                color = Color.valueOf("a393fe");
                circles = 3;
                phase = 50;
                radius = 15;
                sides = 360;
                mirror = false;
                layer = Layer.effect;
                y = 25.5f;
            }},
            new ShapePart(){{
                progress = PartProgress.recoil;
                color = Color.valueOf("a393fe");
                hollow = circle = mirror = true;
                stroke = strokeTo = 1.2f;
                radius = radiusTo = 8;
                layer = Layer.effect;
                x = 29;
                y = -16;
            }},
            new ShapePart(){{
                progress = PartProgress.recoil;
                color = Color.valueOf("a393fe");
                hollow = circle = mirror = true;
                stroke = strokeTo = 0.5f;
                radius = radiusTo = 5;
                layer = Layer.effect;
                x = 29;
                y = -16;
            }},
            new HaloPart(){{
                color = Color.valueOf("a393fe");
                tri = true;
                mirror = true;
                haloRotateSpeed = 1.7f;
                haloRadius = haloRadiusTo = 5f;
                stroke = strokeTo = 2f;
                shapes = 6;
                triLengthTo = triLength = 8;
                radius = 2f;
                layer = Layer.effect;
                x = 29;
                y = -16;
            }},
            new HaloPart(){{
                color = Color.valueOf("a393fe");
                tri = true;
                mirror = true;
                haloRotateSpeed = 0.7f;
                haloRadius = haloRadiusTo = 5f;
                stroke = strokeTo = 2f;
                shapes = 4;
                triLengthTo = triLength = 3;
                radius = 2.6f;
                layer = Layer.effect;
                x = 29;
                y = -16;
            }},
            new HaloPart(){{
                color = Color.valueOf("a393fe");
                tri = true;
                mirror = true;
                haloRotateSpeed = 0.6f;
                haloRadius = haloRadiusTo = 8f;
                stroke = strokeTo = 2f;
                shapes = 4;
                triLengthTo = triLength = 3;
                radius = 3f;
                layer = Layer.effect;
                x = 29;
                y = -16;
            }}
            );
            weapons.add(new Weapon("engine"){{
                mirror = alwaysContinuous = parentizeEffects = continuous = alwaysShooting = true;
                alternate = display = rotate = false;
                baseRotation = 180;
                x = 33;
                y = -39;
                shootY = 10;
                shootSound = Sounds.none;
                bullet = new ContinuousFlameBulletType(){{
                    damage = width = 4f;
                    layer = Layer.effect;
                    drawFlare = collides = false;
                    length = 27;
                    divisions = 20;
                    intervalBullets = 2;
                    intervalRandomSpread = 1;
                    bulletInterval = 2.7f;
                    intervalBullet = new BulletType(){{
                        despawnHit = true;
                        despawnEffect = Fx.none;
                        instantDisappear = true;
                        hitEffect = new ParticleEffect(){{
                            particles = 1;
                            line = true;
                            layer = 108;
                            length = 35f;
                            lifetime = 31f;
                            baseLength = 8;
                            cone = 20;
                            interp = Interp.circleOut;
                            colorFrom = colorTo = Color.valueOf("9681fb");
                            strokeFrom = 2;
                            lenFrom = 10;
                            lenTo = 0f;
                        }};
                    }};
                    colors = new Color[]{Color.valueOf("9681fb50"), Color.valueOf("9681fb"), Color.valueOf("bf92f9"), Color.white};
                }};
            }});
            weapons.add(new Weapon("engine2"){{
                mirror = alwaysContinuous = parentizeEffects = continuous = alwaysShooting = true;
                alternate = display = rotate = false;
                baseRotation = 224;
                x = 53;
                y = -35;
                shootY = 14;
                shootSound = Sounds.none;
                bullet = new ContinuousFlameBulletType(){{
                    damage = 4;
                    width = 5.3f;
                    layer = Layer.effect;
                    drawFlare = collides = false;
                    length = 20;
                    divisions = 20;
                    intervalBullets = 2;
                    intervalRandomSpread = 1;
                    bulletInterval = 2.7f;
                    intervalBullet = new BulletType(){{
                        despawnHit = true;
                        despawnEffect = Fx.none;
                        instantDisappear = true;
                        hitEffect = new ParticleEffect(){{
                            particles = 1;
                            line = true;
                            layer = 108;
                            length = 45f;
                            lifetime = 31f;
                            baseLength = 8;
                            cone = 25;
                            interp = Interp.circleOut;
                            colorFrom = colorTo = Color.valueOf("9681fb");
                            strokeFrom = 2;
                            lenFrom = 6;
                            lenTo = 0f;
                        }};
                    }};
                    colors = new Color[]{Color.valueOf("9681fb50"), Color.valueOf("9681fb"), Color.valueOf("bf92f9"), Color.white};
                }};
            }});
            weapons.add(new Weapon("exogenesis-big-missiles") {{
                reload = 230f;
                mirror = true;
                alternate = false;
                shootCone = 300;
                baseRotation = - 21;
                layerOffset = -1;
                x = 60;
                y = 8f;
                minWarmup = 0.85f;
                smoothReloadSpeed = 0.08f;
                shootWarmupSpeed = 0.02f;
                shootY = inaccuracy = 8;
                shootSound = Sounds.missileLaunch;
                recoil = 3.5f;
                shake = 1.8f;
                parts.addAll(
                new RegionPart("-missile"){{
                    mirror = false;
                    under = true;
                    layerOffset = -1;
                    outlineLayerOffset = 1;
                    progress = PartProgress.reload;
                    moveRot = -5f;
                }}
                );
                bullet = new BulletType(){{
                    shootEffect = smokeEffect = Fx.none;
                    spawnUnit = new MissileUnitType("big-thorium-missile"){{
                        speed = 5.6f;
                        maxRange = 15f;
                        hitSize = 20;
                        lifetime = 160f;
                        engineColor = trailColor = Color.valueOf("9681fb");
                        outlineColor = Color.valueOf("36363c");
                        engineLayer = Layer.effect;
                        engineSize = 5.3f;
                        engineOffset = 19f;
                        rotateSpeed = 0.9f;
                        missileAccelTime = 45;
                        trailLength = 22;
                        homingDelay = 5;
                        lowAltitude = true;
                        deathSound = Sounds.largeExplosion;
                        loopSound = Sounds.missileTrail;
                        loopSoundVolume = 0.6f;
                        fogRadius = 0f;
                        health = 800;
                        abilities.add(new MoveEffectAbility(){{
                            effect = Fx.none;
                            rotation = 180f;
                            rotateEffect = true;
                            y = -17f;
                            color = Color.grays(0.6f).lerp(Color.valueOf("9681fb"), 0.5f).a(0.4f);
                            interval = 3f;
                        }});
                        weapons.add(new Weapon(){{
                            shootCone = 360f;
                            mirror = false;
                            deathExplosionEffect = shootEffect;
                            shootOnDeath = true;
                            shake = 4f;
                            bullet = new ExplosionBulletType(500f, 70f){{
                                shootEffect = Fx.reactorExplosion;
                                killShooter = true;
                                suppressionRange = 70;
                                suppressionDuration = 150;
                                status = StatusEffects.blasted;
                                statusDuration = 100;
                                hitSoundVolume = 5;
                                collidesGround = collidesAir = collidesTiles = true;
                                buildingDamageMultiplier = 0.8f;
                            }};
                        }});
                    }};
                }};
            }});
            weapons.add(new Weapon("exogenesis-nemesis-weapon"){{
                reload = 30f;
                rotate = mirror = false;
                x = 0;
                y = 0;
                layerOffset = -0.0001f;
                shoot = new ShootMulti(new ShootBarrel(){{
                barrels = new float[]{
                        42f, 65f, 0f,
                        -42f, 65f, 0f,
                        42f, 64f, 0f,
                        -42f, 64f, 0f,
                };
                }}, new ShootHelix(){{
                    shots = 2;
                    scl = 2.7f;
                    mag = 2f;
                }});
                shootSound = Sounds.mediumCannon;
                recoils = 4;
                recoil = shootY = shootX = 0;
                shake = 2f;
                parts.add(
                        new RegionPart("-barrel-1"){{
                            mirror = false;
                            under = true;
                            outlineLayerOffset = 0.0001f;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -3.5f;
                        }},
                        new RegionPart("-barrel-2"){{
                            mirror = false;
                            under = true;
                            outlineLayerOffset = 0.0001f;
                            recoilIndex = 0;
                            progress = PartProgress.recoil;
                            moveY = -3.5f;
                        }},
                        new RegionPart("-barrel-3"){{
                            mirror = false;
                            under = true;
                            outlineLayerOffset = 0.0001f;
                            recoilIndex = 3;
                            progress = PartProgress.recoil;
                            moveY = -3.5f;
                        }},
                        new RegionPart("-barrel-4"){{
                            mirror = false;
                            under = true;
                            outlineLayerOffset = 0.0001f;
                            recoilIndex = 2;
                            progress = PartProgress.recoil;
                            moveY = -3.5f;
                        }}
                );
                bullet = new BasicBulletType(13.5f, 120){{
                    width = 15f;
                    height = 25f;
                    lifetime = 40f;
                    shootEffect = new MultiEffect(Fx.explosion, Fx.colorSparkBig);
                    shrinkY = shrinkX = 0;
                    hitEffect = new MultiEffect(Fx.sapExplosion, Fx.circleColorSpark, ExoFx.colorBombSmall);
                    despawnHit = true;
                    intervalRandomSpread = 50;
                    intervalBullets = 3;
                    intervalBullet = new LightningBulletType(){{
                        damage = 78;
                        lightningColor = Color.valueOf("9681fb");
                        lightningLength = 8;
                        lightningLengthRand = 11;
                        buildingDamageMultiplier = 0.25f;
                    }};
                    trailLength = 10;
                    trailWidth = 4.5f;
                    sprite = "missile-large";
                    hitColor = Color.valueOf("a393fe");
                    lightningColor = backColor = trailColor = Color.valueOf("a393fe");
                }};
            }});
        }};

         */
        nemesis = new ErekirUnitType("nemesis") {{
            constructor = UnitEntity::create;
            databaseTag = "titan-units";
            shadowElevation = 3f;
            fogRadius = 50;
            health = 46500;
            outlineRadius = 6;
            crashDamageMultiplier = 10;
            targetPriority = 4f;
            fallSpeed = 13000;
            faceTarget = false;
            rotateSpeed = 0.7f;
            armor = 20f;
            speed = 1.1f;
            accel = 0.04f;
            drag = 0.04f;
            flying = true;
            hitSize = 100;
            lightRadius = 80f;

            healColor = ExoPal.erekirPurple;
            engineSize = 0f;
            singleTarget = lowAltitude = true;
            abilities.add(new RegenAbility() {{
                amount = 4f;
            }});

            /*
            abilities.add(new BlackHoleAbility() {{
                suctionRadius = 350f;
                swirlEffects = 0;
                damageRadius = 180;
                force = 3;
                damage = 1F;
                y = 39.25f;
                bulletForce = 0.4f;
                lensingRadius = 20;
                horizonRadius = 15;
                color = ExoPal.erekirPurple;
            }});
            */

            abilities.add(new SuppressionFieldAbility() {{
                orbRadius = 0f;
                particleSize = 0;
                reload = 40;
                range = 350;
                layer = 109;
                y = 39.25f;
            }});
            weapons.add(new Weapon("exogenesis-cronus-rocket-launcher") {{
                reload = 12f;
                mirror = true;
                rotate = false;
                x = 34;
                y = 46.25f;
                shootSound = Sounds.shootElude;
                baseRotation = -65;
                shootY = 2;
                shoot = new ShootMulti(new ShootAlternate() {{
                    spread = 7;
                    shots = 1;
                    barrels = 3;
                }});
                velocityRnd = 0.2f;
                shootCone = 165;
                inaccuracy = 6;
                layerOffset = -0.001f;
                recoil = 0;
                shake = 0.5f;
                bullet = new BulletType(){{
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSparkBig);
                    smokeEffect = Fx.shootSmokeTitan;
                    hitColor = Pal.suppress;
                    shake = 1f;
                    speed = 0f;
                    keepVelocity = false;
                    collidesAir = true;
                    spawnUnit = new MissileUnitType("nemesis-missile"){{
                        targetAir = true;
                        speed = 9.6f;
                        rotateSpeed = 4;
                        maxRange = 5f;
                        outlineColor = Pal.darkOutline;
                        lifetime = 72.0f;
                        health = 70;
                        homingDelay = 3f;
                        lowAltitude = true;

                        engineSize = 2.1f;
                        engineColor = trailColor = Pal.sapBulletBack;
                        engineLayer = Layer.effect;
                        deathExplosionEffect = Fx.none;
                        loopSoundVolume = 0.1f;

                        parts.add(new ShapePart(){{
                            layer = Layer.effect;
                            circle = true;
                            y = -0.25f;
                            radius = 1.5f;
                            color = Pal.suppress;
                            colorTo = Color.white;
                            progress = PartProgress.life.curve(Interp.pow5In);
                        }});

                        weapons.add(new Weapon(){{
                            shootCone = 360f;
                            mirror = false;
                            reload = 1f;
                            shootOnDeath = true;
                            bullet = new ExplosionBulletType(40f, 45f){{
                                collidesAir = false;
                                suppressionRange = 140f;
                                shootEffect = new ExplosionEffect(){{
                                    lifetime = 50f;
                                    waveStroke = 5f;
                                    waveLife = 8f;
                                    waveColor = Color.white;
                                    sparkColor = smokeColor = Pal.suppress;
                                    waveRad = 40f;
                                    smokeSize = 4f;
                                    smokes = 7;
                                    smokeSizeBase = 0f;
                                    sparks = 10;
                                    sparkRad = 40f;
                                    sparkLen = 6f;
                                    sparkStroke = 2f;
                                }};
                            }};
                        }});
                    }};
                }};
            }});
            /*
            weapons.add(new Weapon("exogenesis-nemesis-singularity") {{
                reload = 680f;
                rotate = true;
                rotateSpeed = 15;
                mirror = false;
                x = 0;
                y = 39.25f;
                shootSound = Sounds.none;
                recoil = shootY = shootX = 0;
                shake = 2f;
                bullet = new BlackHoleBulletType(1f, 7f) {{
                    lifetime = 550f;
                    growTime = 0;
                    force = 10;
                    horizonRadius = 15;
                    lensingRadius = 24;
                    suctionRadius = 100;
                    damageRadius = 50;
                    swirlEffect = ExoFx.smolSwirl;
                    swirlEffects = 2;
                    swirlInterval = 3;
                    color = hitColor = ExoPal.erekirPurple;
                    lightRadius = 8f;
                    lightOpacity = 0.7f;
                    despawnEffect = hitEffect = ExoFx.singularityDespawn;
                }};
            }});
            weapons.add(new EnergyChargeWeapon("nemesis-weapon"){{
                reload = 150f;
                rotate = mirror = false;
                x = 0;
                y = 39.25f;
                shootSound = Sounds.mediumCannon;
                recoils = 4;
                recoil = shootY = shootX = 0;
                shake = 2f;

                float rad = 70f;
                drawCharge = (unit, mount, charge) -> {
                    float rotation = unit.rotation - 90f,
                            wx = unit.x + Angles.trnsx(rotation, x, y),
                            wy = unit.y + Angles.trnsy(rotation, x, y),
                            scl = Math.max(1f - (mount.reload / reload), 0f) / 2f;

                    Draw.color(ExoPal.erekirPurple);
                    ExoDrawf.shiningCircle(unit.id, Time.time, wx, wy, 20f * scl, 5, 70f, 15f, 4f * scl, 90f);
                    Draw.color(Color.white);
                    ExoDrawf.shiningCircle(unit.id, Time.time, wx, wy, 10f * scl, 5, 70f, 15f, 3f * scl, 90f);

                    Lines.stroke(2f);
                    Draw.color(ExoPal.erekirPurple);
                    ExoDrawf.dashCircleAngle(wx, wy, rad, Mathf.sin(Time.time + Mathf.randomSeed(unit.id, 0f, 6f), 90f, 30f));
                    Draw.reset();
                };
                chargeCondition = (unit, mount) -> {
                    ChargeMount m = (ChargeMount)mount;
                    if(mount.reload > 0f){
                        mount.reload = Math.max(mount.reload - Time.delta * unit.reloadMultiplier, 0);
                    }
                    if((m.timer += Time.delta) >= 5f){
                        float rotation = unit.rotation - 90f,
                                wx = unit.x + Angles.trnsx(rotation, x, y),
                                wy = unit.y + Angles.trnsy(rotation, x, y);

                        Units.nearbyEnemies(unit.team, wx, wy, rad, u -> {
                            u.damage(90f);
                            if(u.dead){
                                m.charge += Mathf.sqrt(u.maxHealth) * (u.isFlying() ? Mathf.clamp(u.type.fallSpeed * 5f) : 1f);
                                for(int i = 0; i < 4; i++){
                                    Time.run(i * 5f, () ->
                                            ExoFx.chargeTransfer.at(u.x, u.y, 0f, ExoPal.erekirPurple, unit));
                                }
                            }
                        });

                        m.timer = 0f;
                    }
                    if(m.charge > 0f){
                        float v = Math.min(m.charge, Time.delta * 2f);
                        m.charge -= v;
                        mount.reload -= v;
                    }
                    if(mount.reload < -250f){
                        mount.reload = -250f;
                        m.charge = 0f;
                    }
                };
                parts.add(
                        new RegionPart("-barrel-1"){{
                            mirror = false;
                            under = true;
                            outlineLayerOffset = 0.0001f;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -3.5f;
                        }}
                );
                bullet = new AcceleratingLaserBulletType(60f){{
                    maxLength = 400f;
                    maxRange = 400f;
                    oscOffset = 0.3f;
                    shootEffect = ExoFx.ullarTipHit;
                    status = ExoStatusEffects.energyZapped;
                    statusDuration = 400;
                    lifetime = 200;
                    width = 33f;
                    damageType = energy;
                    collisionWidth = 10f;
                    colors = new Color[]{ExoPal.erekirPurple.cpy().a(0.2f), ExoPal.erekirPurple, Color.white};
                    pierceCap = 3;
                    hitEffect = ExoFx.ullarTipHit;
                    hitColor = ExoPal.erekirPurple;
                }};
            }});
             */

        }};
        cronus = new ErekirUnitType("cronus") {{
            constructor = LegsUnit::create;
            databaseTag = "titan-units";
            fogRadius = 50;
            speed = 0.8f;
            hitSize = 76f;
            health = 78000f;
            outlineRadius = 6;
            faceTarget = singleTarget = true;
            armor = 38;
            shadowElevation = 0.3f;
            allowLegStep = hovering = true;
            rotateSpeed = 0.8f;
            legSpeed = 0.6f;
            legMoveSpace = 0.7f;
            baseLegStraightness = 0.8f;
            legPhysicsLayer = false;
            legLength = 120;

            legCount = 8;
            legExtension = -6;
            legContinuousMove = lockLegBase = true;
            legStraightness = 0.3f;
            rippleScale = 2.8f;
            legPairOffset = 2;
            legBaseOffset = 36;
            legSplashDamage = 156;
            legSplashRange = 10;
            groundLayer = 77;
            range = 300;
            abilities.add(new StatusFieldAbility(StatusEffects.overclock, 110f, 90f, 200f) {{
                parentizeEffects = true;
                effectY = 20f;
                activeEffect = new WaveEffect() {{
                    colorFrom = ExoPal.cronusRedlight;
                    colorTo = ExoPal.cronusRed;
                    interp = Interp.circle;
                    sizeFrom = 0;
                    sizeTo = 160f;
                    lifetime = 95f;
                    strokeTo = 0;
                    strokeFrom = 8f;
                }};
                applyEffect = Fx.none;
            }});
            immunities.add(StatusEffects.overclock);
            parts.addAll(
                    new ShapePart() {{
                        circle = true;
                        layer = 114;
                        y = 22;
                        radiusTo = radius = 8;
                        color = Color.white;
                    }},
                    new ShapePart() {{
                        circle = true;
                        layer = Layer.effect;
                        y = 22;
                        radiusTo = radius = 10;
                        color = ExoPal.cronusRedlight;
                    }},
                    new ShapePart() {{
                        circle = true;
                        layer = Layer.effect;
                        y = 22;
                        radiusTo = radius = 14;
                        color = ExoPal.cronusRed;
                    }},
                    new HoverPart() {{
                        color = ExoPal.cronusRed;
                        circles = 4;
                        stroke = 3;
                        phase = 100;
                        radius = 25f;
                        mirror = false;
                        layer = Layer.effect;
                        y = 22f;
                    }},
                    //main
                    new HaloPart() {{
                        tri = true;
                        y = 22;
                        radius = 6f;
                        layer = Layer.effect;
                        haloRadius = haloRadiusTo = 12;
                        haloRotateSpeed = -2.5f;
                        shapeRotation = 38;
                        strokeTo = 2;
                        shapes = 4;
                        triLength = triLengthTo = 17;
                        color = ExoPal.cronusRed;
                    }},
                    new HaloPart() {{
                        tri = true;
                        y = 22;
                        radius = 6f;
                        layer = Layer.effect;
                        haloRadius = haloRadiusTo = 12;
                        haloRotateSpeed = -2.5f;
                        shapeRotation = 218;
                        strokeTo = 2;
                        shapes = 4;
                        triLength = triLengthTo = 4;
                        color = ExoPal.cronusRed;
                    }},
                    new HaloPart() {{
                        tri = true;
                        y = 22;
                        radius = 6f;
                        layer = Layer.effect;
                        haloRadius = haloRadiusTo = 12;
                        haloRotateSpeed = -2.5f;
                        haloRotation = 45;
                        shapeRotation = 38;
                        strokeTo = stroke = 2;
                        shapes = 4;
                        triLength = triLengthTo = 19;
                        color = ExoPal.cronusRed;
                    }},
                    new HaloPart() {{
                        tri = true;
                        y = 22;
                        radius = 6f;
                        layer = Layer.effect;
                        haloRadius = haloRadiusTo = 12;
                        haloRotateSpeed = -2.5f;
                        haloRotation = 45;
                        shapeRotation = 218;
                        strokeTo = stroke = 2;
                        shapes = 4;
                        triLength = triLengthTo = 6;
                        color = ExoPal.cronusRed;
                    }}
            );
            weapons.add(new Weapon("disk") {{
                reload = 80f;
                mirror = rotate = true;
                alternate = true;
                shootCone = 45;
                cooldownTime = 80;
                layerOffset = 2;
                rotateSpeed = 9;
                x = 0;
                y = 22f;
                shoot = new ShootSpread() {{
                    shots = 6;
                    spread = 7;
                }};
                shootSound = Sounds.shootLancer;
                recoil = shake = shootY = 0f;
                bullet = new BasicBulletType(9, 20) {{
                    parts.addAll(
                            new ShapePart() {{
                                circle = true;
                                layer = 114;
                                radiusTo = radius = 3.5f;
                                color = Color.white;
                            }},
                            new ShapePart() {{
                                circle = true;
                                layer = Layer.effect;
                                radiusTo = radius = 6;
                                color = ExoPal.cronusRed;
                            }},
                            new HaloPart() {{
                                tri = true;
                                radius = 4f;
                                layer = Layer.effect;
                                haloRadius = haloRadiusTo = 5;
                                haloRotateSpeed = -4.4f;
                                shapeRotation = 38;
                                strokeTo = stroke = 2;
                                shapes = 8;
                                triLength = triLengthTo = 4;
                                color = ExoPal.cronusRed;
                            }},
                            new HaloPart() {{
                                tri = true;
                                radius = 4f;
                                layer = Layer.effect;
                                haloRadius = haloRadiusTo = 5;
                                haloRotateSpeed = -4.4f;
                                shapeRotation = 218;
                                strokeTo = stroke = 2;
                                shapes = 8;
                                triLength = triLengthTo = 14;
                                color = ExoPal.cronusRed;
                            }}
                    );
                    trailColor = hitColor = lightningColor = ExoPal.cronusRed;
                    pierce = pierceBuilding = true;
                    pierceCap = 8;
                    width = height = 0;
                    lifetime = 90;
                    homingRange = 40;
                    homingDelay = 10;
                    homingPower = 0.8f;
                    despawnHit = true;
                    trailWidth = 3;
                    trailLength = 10;
                    hitEffect = Fx.circleColorSpark;
                    shootEffect = Fx.none;
                    smokeEffect = Fx.none;
                }};
            }});
            weapons.add(new Weapon("exogenesis-cronus") {{
                reload = 70f;
                alwaysShooting = false;
                mirror = rotate = false;
                linearWarmup = true;
                alternate = true;
                shootCone = 45;
                cooldownTime = 80;
                layerOffset = 2;
                rotateSpeed = 0;
                recoils = 3;
                x = 0;
                y = 0f;
                shootSound = Sounds.none;
                recoil = shake = shootY = 0f;
                shoot = new ShootBarrel() {{
                    barrels = new float[]{
                            0f, 0f, 0f,
                            0f, 0f, 0f,
                            0f, 0f, 0f,
                    };
                }};
                parts.addAll(
                        new RegionPart("-barrel-3") {{
                            mirror = true;
                            x = 46;
                            y = 25;
                            layerOffset = -0.002f;
                            progress = PartProgress.time.delay(0.15f);
                            moveRot = 30f;
                        }},
                        new RegionPart("-barrel-2") {{
                            mirror = true;
                            x = 50;
                            y = 0;
                            layerOffset = -0.002f;
                            rotation = -20;
                            progress = PartProgress.time.delay(0.1f);
                            moveRot = 30f;
                        }},
                        new RegionPart("-barrel-1") {{
                            mirror = true;
                            x = 43;
                            y = -30;
                            layerOffset = -0.002f;
                            rotation = -30;
                            progress = PartProgress.time;
                            moveRot = 50f;
                        }}
                );
                bullet = new BasicBulletType(9, 20) {{
                    instantDisappear = true;
                    width = height = 0;
                    lifetime = 1;
                    hitEffect = despawnEffect = Fx.none;
                    shootEffect = Fx.none;
                    smokeEffect = Fx.none;
                }};
            }});
            weapons.add(new Weapon("exogenesis-cronus-rocket-launcher") {{
                reload = 50f;
                mirror = true;
                rotate = false;
                rotateSpeed = 1.5f;
                x = 40;
                y = 31f;
                shootSound = Sounds.shootMissile;
                baseRotation = -45;
                shoot = new ShootMulti(new ShootAlternate() {{
                    spread = 5;
                    shots = 3;
                    barrels = 3;
                }}, new ShootPattern() {{
                    shots = 5;
                    shotDelay = 1.5f;
                }});
                velocityRnd = 0.2f;
                shootCone = 165;
                layerOffset = -0.001f;
                recoil = 0;
                shake = 0.5f;
                bullet = new BasicBulletType(9f, 65) {{
                    width = 6f;
                    height = 29f;
                    sprite = "missile-large";
                    frontColor = Color.white;
                    backColor = hitColor = trailColor = ExoPal.cronusRed;
                    lifetime = 40f;
                    hitEffect = Fx.blastExplosion;
                    shrinkY = shrinkX = 0;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSparkBig);
                    buildingDamageMultiplier = 0.8f;
                    despawnHit = true;
                    weaveMag = weaveScale = 2;
                    keepVelocity = false;
                    homingRange = 100;
                    homingDelay = 3;
                    homingPower = 0.08f;
                    trailLength = 10;
                    trailWidth = 2f;
                }};
            }});
            weapons.add(new Weapon("exogenesis-cronus-repulser") {{
                reload = 40f;
                mirror = rotate = alternate = true;
                rotateSpeed = 2f;
                x = 36;
                y = 13;
                shootSound = Sounds.shootLancer;
                shootStatus = StatusEffects.slow;
                shootStatusDuration = 40;
                shoot = new ShootSpread() {{
                    spread = 4;
                    shots = 3;
                }};
                shootCone = 45;
                recoil = 2;
                shake = 1.5f;
                bullet = new LaserBulletType() {{
                    damage = 140f;
                    sideWidth = 1f;
                    sideAngle = 35;
                    sideLength = 17;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSparkBig);
                    width = 40f;
                    length = 200f;
                    hitColor = ExoPal.cronusRed;
                    colors = new Color[]{ExoPal.cronusRed.cpy().a(0.4f), ExoPal.cronusRed, Color.white};
                }};
            }});
            weapons.add(new Weapon("exogenesis-cronus-ion-blaster") {{
                reload = 80f;
                mirror = rotate = alternate = top = true;
                rotateSpeed = 2.2f;
                x = 50;
                y = -15.5f;
                shootSound = Sounds.shootSmite;
                shootStatus = StatusEffects.slow;
                shootStatusDuration = 40;
                cooldownTime = 120;
                heatColor = Color.red;
                parts.addAll(
                        new RegionPart("-blade") {{
                            mirror = true;
                            moveX = 3;
                            heatColor = Color.red;
                            moves.add(new PartMove(PartProgress.recoil, 4f, 0f, 0f));
                            progress = PartProgress.warmup;
                        }}
                );
                shoot = new ShootSpread() {{
                    spread = 5;
                    shots = 7;
                }};
                shootCone = 45;
                layerOffset = 0.001f;
                recoil = 3.5f;
                shake = 0.5f;
                bullet = new BasicBulletType(8.5f, 207) {{
                    lifetime = 60f;
                    backColor = lightColor = lightningColor = trailColor = hitColor = ExoPal.cronusRed;
                    impact = true;
                    knockback = 3f;
                    sprite = "circle-bullet";
                    trailSinScl = 2;
                    trailSinMag = 1.2f;
                    trailWidth = 5.5f;
                    trailLength = 10;
                    hitSize = 12f;
                    drag = 0.017f;
                    width = 105f;
                    height = 7;
                    shrinkX = 0.45f;
                    shrinkY = -2.48f;
                    pierceDamageFactor = 0.3f;
                    shrinkInterp = Interp.reverse;
                    pierce = pierceBuilding = laserAbsorb = true;
                    pierceCap = 6;
                    splashDamage = 50;
                    splashDamageRadius = 20;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.shootBigSmoke);
                    intervalBullet = new LightningBulletType() {{
                        damage = 3;
                        lightningColor = ExoPal.cronusRed;
                        lightningLength = 4;
                        lightningLengthRand = 6;
                        buildingDamageMultiplier = 0.25f;
                    }};
                    bulletInterval = 1f;
                    hitEffect = Fx.circleColorSpark;
                    despawnEffect = new Effect(35f, 70f, e -> {
                        Draw.color(e.color, Color.white, e.fout() * 0.7f);
                        for (int i : Mathf.signs) {

                            Drawf.tri(e.x, e.y, height * 1.5f * e.fout(), width * 0.885f * e.fout(), e.rotation + i * 90);
                            Drawf.tri(e.x, e.y, height * 0.8f * e.fout(), width * 0.252f * e.fout(), e.rotation + 90 + i * 90);
                        }
                    });
                }};
            }});
        }};

        //region Erekir ground support
        calm = new ErekirUnitType("calm") {{
            constructor = MechUnit::create;
            speed = 0.8f;
            hitSize = 8f;
            health = 721f;
            buildSpeed = 0.8f;
            healColor = ExoPal.letoColor;
            armor = 5f;
            researchCostMultiplier = 0f;

            abilities.add(new RepairFieldAbility(10f, 60f * 4, 60f));
            weapons.add(new Weapon(name + "-weapon") {{
                top = false;
                shootY = 2f;
                reload = 24f;
                x = 4.5f;
                mirror = true;
                alternate = false;
                ejectEffect = Fx.none;
                shootCone = 60f;
                velocityRnd = 0.35f;
                inaccuracy = 0.5f;
                shoot.shots = 3;
                recoil = 2f;
                shootSound = Sounds.shootScepter;

                bullet = new BasicBulletType(3.5f, 13) {{
                    lifetime = 40f;
                    height = 5;
                    width = 3;
                    trailLength = 7;
                    trailWidth = 1;
                    weaveScale = 5f;
                    weaveMag = 2f;
                    homingPower = 0.007f;
                    homingRange = 50f;
                    collidesTeam = true;
                    healAmount = 15;
                    sprite = "circle-bullet";
                    trailColor = hitColor = healColor = backColor = ExoPal.letoColor;
                    hitEffect = despawnEffect = new MultiEffect(Fx.colorSpark, ExoFx.squareHitsmall);
                    smokeEffect = Fx.colorSpark;
                    shootEffect = Fx.shootSmallColor;
                }};
            }});
        }};
        serene = new ErekirUnitType("serene") {{
            constructor = MechUnit::create;
            speed = 0.75f;
            hitSize = 11f;
            health = 2000f;
            armor = 9f;
            fogRadius = 25;
            healColor = ExoPal.letoColor;
            researchCostMultiplier = 0f;
            abilities.add(new RepairFieldAbility(25f, 60f * 4, 60f));
            weapons.add(new Weapon(name + "-weapon") {{
                top = false;
                alternate = mirror = true;
                x = 5f;
                y = 0.5f;
                shootY = 2.5f;
                reload = 13f;
                ejectEffect = Fx.none;
                recoil = 2.5f;
                shootSound = Sounds.shootElude;
                velocityRnd = 0.3f;

                shoot = new ShootSpread(3, 6f);
                bullet = new BasicBulletType(5f, 12) {{
                    homingPower = 0.007f;
                    homingDelay = 0.8f;
                    buildingDamageMultiplier = 1.1f;
                    pierce = true;
                    pierceCap = 4;
                    width = 8f;
                    height = 16f;
                    lifetime = 30f;
                    collidesTeam = true;
                    healAmount = 15;
                    shootEffect = Fx.sparkShoot;
                    smokeEffect = Fx.colorSpark;
                    hitColor = backColor = healColor = trailColor = ExoPal.letoColor;
                    trailWidth = 1.5f;
                    trailLength = 5;
                    hitEffect = despawnEffect = Fx.hitBulletColor;
                }};
            }});
        }};
        tranquil = new ErekirUnitType("tranquil") {{
            constructor = MechUnit::create;
            health = 4140f;
            armor = 13f;
            fogRadius = 25;
            mechLandShake = 2f;
            riseSpeed = 0.05f;
            mechFrontSway = 0.55f;
            researchCostMultiplier = 0f;
            healColor = ExoPal.letoColor;
            speed = 0.64f;
            hitSize = 13f;
            drawShields = false;

            abilities.add(new ForceFieldAbility(80f, 3.7f, 3000f, 60f, 4, 45));

            weapons.add(new Weapon(name + "-weapon") {{
                top = false;
                alternate = mirror = true;
                shake = 2f;
                shootY = 6f;
                x = 7.5f;
                y = 0;
                reload = 35f;
                recoil = 3f;
                shootSound = Sounds.shootArc;
                shootCone = 30;
                inaccuracy = 5f;
                shoot.shots = 3;
                bullet = new ChainLightningBulletType() {{
                    lightningColor = hitColor = ExoPal.letoColor;
                    shootEffect = new MultiEffect(ExoFx.squareShoot, ExoFx.squareHitsmall);
                    smokeEffect = Fx.colorSpark;
                    range = 85;
                    arc = 0.05f;
                    targetRange = 10;
                    damage = 40;
                    distanceDamageFalloff = 2;
                    chainLightning = 1;
                    segmentLength = 6;
                }};
            }});
        }};
        sanctuary = new ErekirUnitType("sanctuary") {{
            constructor = MechUnit::create;
            hitSize = 24f;
            rotateSpeed = 1.8f;
            mechFrontSway = 1f;
            mechStepParticles = true;
            stepShake = 0.15f;
            drownTimeMultiplier = 4f;
            researchCostMultiplier = 0f;
            outlineRadius = 5;
            speed = 0.59f;
            clipSize = 250f;
            health = 9200f;
            healColor = ExoPal.letoColor;
            armor = 15f;
            mechLandShake = 4f;
            immunities = ObjectSet.with(StatusEffects.overclock);
            abilities.add(new EnergyFieldAbility(40f, 65f, 100f) {{
                statusDuration = 60f * 6f;
                healColor = color = ExoPal.letoColor;
                maxTargets = 25;
            }});
            abilities.add(new StatusFieldAbility(StatusEffects.overclock, 100f, 100, 100f) {{
                parentizeEffects = true;
                activeEffect = Fx.none;
                applyEffect = Fx.none;
            }});

            weapons.add(new Weapon(name + "-weapon") {{
                mirror = alternate = true;
                top = true;
                layerOffset = -0.001f;
                shake = 2f;
                shootY = 14.0f;
                x = 20.5f;
                y = 0f;
                reload = 65f;
                recoil = 3f;
                shootSound = Sounds.shootLancer;
                shoot = new ShootSpread(3, 9f);
                bullet = new BasicBulletType(9f, 150) {{
                    width = height = 18f;
                    sprite = "circle-bullet";
                    shrinkX = shrinkY = 0;
                    drag = 0.06f;
                    lifetime = 55f;
                    trailWidth = 6f;
                    trailLength = 5;
                    splashDamageRadius = 50;
                    splashDamage = 25;
                    collidesTeam = true;
                    healAmount = 55;
                    pierce = true;
                    pierceCap = 2;
                    hitEffect = despawnEffect = new MultiEffect(Fx.circleColorSpark, ExoFx.squareHitsmall);
                    shootEffect = Fx.shootBig;
                    lightning = 3;
                    lightningLength = 6;
                    lightningColor = trailColor = hitColor = backColor = healColor = ExoPal.letoColor;
                    lightningDamage = 20;
                }};
            }});
        }};
        ataraxia = new ErekirUnitType("ataraxia") {{
            constructor = MechUnit::create;
            speed = 0.52f;
            hitSize = 26f;
            rotateSpeed = 1.65f;
            health = 24000;
            armor = 17f;
            mechStepParticles = true;
            stepShake = 0.75f;
            researchCostMultiplier = 0f;
            healColor = ExoPal.letoColor;
            outlineRadius = 5;
            drownTimeMultiplier = 6f;
            mechFrontSway = 1.9f;
            mechSideSway = 0.6f;
            weapons.add(
                    new Weapon(name + "-weapon") {{
                        top = false;
                        alternate = mirror = true;
                        y = 1.75f;
                        x = 27f;
                        shootY = 13f;
                        reload = 50f;
                        recoil = 5f;
                        shake = 2f;
                        shootSound = Sounds.shootMalign;
                        bullet = new FancyLaserBulletType() {{
                            damage = 425f;
                            sideAngle = 40f;
                            sideWidth = 0.8f;
                            sideLength = 130f;
                            collidesTeam = true;
                            pierceCap = 3;
                            healAmount = 230;
                            boltNum = 3;
                            liWidth = 2.8f;
                            width = 44f;
                            length = 240f;
                            colors = new Color[]{ExoPal.letoColor.cpy().a(0.3f), ExoPal.letoColor, Color.white};
                            hitEffect = ExoFx.coloredHitLarge;
                            hitColor = healColor = ExoPal.letoColor;
                            shootEffect = new MultiEffect(ExoFx.colorBomb, ExoFx.squareHitBig);
                        }};
                    }},
                    new Weapon("exogenesis-ES-heal-gun") {{
                        shootSound = Sounds.shootLaser;
                        reload = 34f;
                        x = 16.25f;
                        y = 7.25f;
                        rotate = true;
                        bullet = new BasicBulletType(5f, 32) {{
                            homingPower = 0.007f;
                            homingDelay = 0.8f;
                            buildingDamageMultiplier = 1.1f;
                            pierce = true;
                            pierceCap = 1;
                            width = 10f;
                            height = 19f;
                            lifetime = 40f;
                            collidesTeam = true;
                            healAmount = 15;
                            shootEffect = Fx.sparkShoot;
                            smokeEffect = Fx.colorSpark;
                            hitColor = backColor = healColor = trailColor = ExoPal.letoColor;
                            trailWidth = 1.7f;
                            trailLength = 5;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                        }};
                    }},
                    new Weapon("exogenesis-ES-heal-gun") {{
                        shootSound = Sounds.shootLaser;
                        reload = 34f;
                        x = 16.25f;
                        y = -8.75f;
                        rotate = true;
                        bullet = new BasicBulletType(5f, 32) {{
                            homingPower = 0.007f;
                            homingDelay = 0.8f;
                            buildingDamageMultiplier = 1.1f;
                            pierce = true;
                            pierceCap = 1;
                            width = 10f;
                            height = 19f;
                            lifetime = 40f;
                            collidesTeam = true;
                            healAmount = 15;
                            shootEffect = Fx.sparkShoot;
                            smokeEffect = Fx.colorSpark;
                            hitColor = backColor = healColor = trailColor = ExoPal.letoColor;
                            trailWidth = 1.7f;
                            trailLength = 5;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                        }};
                    }}
            );
        }};
        leto = new ErekirUnitType("leto") {{
            constructor = MechUnit::create;
            databaseTag = "titan-units";
            speed = 0.5f;

            fogRadius = 50;
            rotateSpeed = 0.8f;
            health = 66500f;
            outlineRadius = 6;
            armor = 45f;
            mechStepParticles = true;
            stepShake = 4f;
            canDrown = false;
            hitSize = 57f;
            mechFrontSway = 2f;
            mechSideSway = 0.7f;
            mechStride = (4f + (hitSize - 8f) / 2.1f) / 1.25f;
            abilities.add(new ShieldRegenFieldAbility(40f, 120f, 60f * 2, 260f) {{
                parentizeEffects = true;
                activeEffect = new WaveEffect() {{
                    colorFrom = ExoPal.letoColorLight;
                    colorTo = ExoPal.letoColor;
                    interp = Interp.circle;
                    sizeFrom = 0;
                    sizeTo = 260f;
                    lifetime = 95f;
                    strokeTo = 0;
                    strokeFrom = 6f;
                }};
                applyEffect = Fx.none;
            }});
            abilities.add(new RepairFieldAbility(450f, 60f * 3, 260f) {{
                activeEffect = Fx.none;
            }});
            abilities.add(new StatusFieldAbility(ExoStatusEffects.LetoBuff, 110f, 90f, 200f) {{
                parentizeEffects = true;
                activeEffect = new WaveEffect() {{
                    colorFrom = ExoPal.letoColorLight;
                    colorTo = ExoPal.letoColor;
                    interp = Interp.circle;
                    sizeFrom = 0;
                    sizeTo = 260f;
                    lifetime = 95f;
                    strokeTo = 0;
                    strokeFrom = 6f;
                }};
                applyEffect = Fx.none;
            }});
            immunities.add(ExoStatusEffects.LetoBuff);
            weapons.add(new Weapon(name + "-weapon") {{
                top = false;
                layerOffset = -0.001f;
                x = 57.75f;
                y = 0f;
                rotate = true;
                rotateSpeed = 1;
                rotationLimit = 40;
                parentizeEffects = true;
                shootY = 52.5f;
                shootX = -3f;
                cooldownTime = 2;
                alternate = false;
                recoil = 3f;
                shake = 2f;
                reload = 170;
                continuous = true;
                ejectEffect = Fx.casing4;
                shootSound = Sounds.shootMeltdown;
                parts.addAll(
                        new EffectSpawnPart() {{
                            useProgress = true;
                            parentizeEffects = true;
                            y = 52.5f;
                            x = -3f;
                            effect = ExoFx.randLifeSparkCone;
                            progress = PartProgress.heat;
                            effectColor = ExoPal.letoColor;
                            randomEffectRot = 60;
                            effectChance = 0.6f;
                        }},
                        new RegionPart("-bit1") {{
                            mirror = false;
                            under = true;
                            heatColor = Color.red;
                            moves.add(new PartMove(PartProgress.recoil.curve(Interp.bounceIn), 3.5f, 0f, 0f));
                        }},
                        new RegionPart("-bit2") {{
                            mirror = false;
                            under = true;
                            heatColor = Color.red;
                            moves.add(new PartMove(PartProgress.recoil.curve(Interp.bounceIn), -3.5f, 0f, 0f));
                        }}
                );
                bullet = new AcceleratingLaserBulletType(200f) {{
                    maxLength = 530f;
                    maxRange = 530f;
                    oscOffset = 0.3f;
                    shootEffect = ExoFx.ullarTipHit;
                    status = ExoStatusEffects.energyZapped;
                    statusDuration = 400;
                    lifetime = 200;
                    width = 33f;
                    collisionWidth = 10f;
                    colors = new Color[]{ExoPal.letoColor.cpy().a(0.2f), ExoPal.letoColor, Color.white};
                    pierceCap = 3;
                    hitEffect = ExoFx.ullarTipHit;
                    hitColor = ExoPal.letoColor;
                }};
            }});
            weapons.add(new Weapon("exogenesis-leto-aa-railgun") {{
                reload = 10f;
                mirror = true;
                controllable = false;
                autoTarget = true;
                targetInterval = 20f;
                targetSwitchInterval = 35f;
                alternate = false;
                rotate = true;
                targetGround = false;
                rotateSpeed = 2.5f;
                baseRotation = -45;
                x = 34.25f;
                y = 18;
                layerOffset = 1;
                shootY = 15.5f;
                shoot = new ShootAlternate() {{
                    shots = 2;
                    spread = 8.6f;
                }};
                shootSound = Sounds.shootScepterSecondary;
                recoil = 1;
                shake = 1f;
                parts.add(
                        new RegionPart("-tip") {{
                            mirror = false;
                            under = true;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }}
                );
                bullet = new RailBulletType() {{
                    length = 300f;
                    damage = 138f;
                    buildingDamageMultiplier = 0.5f;
                    hitColor = ExoPal.letoColor;
                    collidesGround = collidesTiles = false;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark, ExoFx.squareShoot);
                    smokeEffect = new Effect(30, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(ExoPal.letoColor, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(2f * e.fout());
                    });
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
            weapons.add(new Weapon("exogenesis-leto-aa-railgun") {{
                reload = 10f;
                mirror = true;
                alternate = false;
                controllable = false;
                autoTarget = true;
                targetInterval = 20f;
                targetSwitchInterval = 35f;
                rotate = true;
                targetGround = false;
                rotateSpeed = 2.5f;
                baseRotation = -135;
                x = 34.25f;
                y = -18;
                layerOffset = 1;
                shootY = 15.5f;
                shoot = new ShootAlternate() {{
                    shots = 2;
                    spread = 8.6f;
                }};
                shootSound = Sounds.shootScepterSecondary;
                recoil = 1;
                shake = 1f;
                parts.add(
                        new RegionPart("-tip") {{
                            mirror = false;
                            under = true;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }}
                );
                bullet = new RailBulletType() {{
                    length = 300f;
                    damage = 138f;
                    collidesGround = collidesTiles = false;
                    buildingDamageMultiplier = 0.5f;
                    hitColor = ExoPal.letoColor;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark, ExoFx.squareShoot);
                    smokeEffect = new Effect(30, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(ExoPal.letoColor, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(2f * e.fout());
                    });
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
        }};

        // erekir hover tanks
        squall = new ErekirUnitType("squall") {{
            constructor = ElevationMoveUnit::create;
            hitSize = 12f;
            speed = 1.6f;
            rotateSpeed = 3.5f;
            health = 850;
            armor = 6f;
            itemCapacity = 0;
            canDrown = false;
            squareShape = true;
            omniMovement = false;
            rotateMoveFirst = true;
            faceTarget = false;
            hovering = true;
            singleTarget = true;
            useEngineElevation = false;
            flying = false;
            shadowElevation = 0.1f;
            groundLayer = Layer.groundUnit;
            parts.addAll(
                    new HoverPart() {{
                        x = 3f;
                        y = 6.25f;
                        mirror = true;
                        sides = 360;
                        radius = 3f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                        ;
                    }},
                    new HoverPart() {{
                        x = 3f;
                        y = -6.25f;
                        mirror = true;
                        sides = 360;
                        radius = 3f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                        ;
                    }}
            );
            weapons.add(new Weapon("exogenesis-squall-weapon") {{
                layerOffset = 0.0001f;
                reload = 10f;
                shootY = 1.5f;
                recoil = 1f;
                inaccuracy = 3;
                rotate = true;
                rotateSpeed = 2.2f;
                shootSound = ExoSounds.laserPew;
                soundPitchMax = 1.3f;
                mirror = false;
                x = 0f;
                y = 0f;
                cooldownTime = 30f;
                bullet = new EmpBulletType() {{
                    sprite = "exogenesis-arrow-bullet";
                    smokeEffect = Fx.shootBigSmoke;
                    shootEffect = Fx.shootBigColor;
                    hitPowerEffect = chainEffect = Fx.none;
                    unitDamageScl = 1.5f;
                    radius = 0;
                    pierce = true;
                    pierceCap = 2;
                    speed = 9;
                    damage = 18;
                    width = 6f;
                    height = 18f;
                    lifetime = 16f;
                    hitSize = 4f;
                    hitColor = backColor = trailColor = ExoPal.erekirYellow;
                    frontColor = Color.white;
                    trailWidth = 1.6f;
                    trailLength = 4;
                    despawnEffect = hitEffect = Fx.hitBulletColor;
                }};
            }});
        }};
        gust = new ErekirUnitType("gust") {{
            constructor = ElevationMoveUnit::create;
            hitSize = 18f;
            speed = 1.4f;
            rotateSpeed = 2.6f;
            health = 2100;
            armor = 8f;
            itemCapacity = 0;
            canDrown = false;
            rotateMoveFirst = true;
            hovering = true;
            singleTarget = true;
            faceTarget = false;
            useEngineElevation = false;
            flying = false;
            shadowElevation = 0.1f;
            groundLayer = Layer.groundUnit;
            researchCostMultiplier = 0f;
            parts.addAll(
                    new HoverPart() {{
                        x = 5.0f;
                        y = 8.75f;
                        mirror = true;
                        sides = 360;
                        radius = 4f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                    }},
                    new HoverPart() {{
                        x = 5.0f;
                        y = -8.75f;
                        mirror = true;
                        sides = 360;
                        radius = 6f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                    }}
            );
            weapons.add(new Weapon("exogenesis-gust-weapon") {{
                shootSound = Sounds.shootElude;
                soundPitchMin = 0.9f;
                soundPitchMax = 1.35f;
                layerOffset = 0.0001f;
                reload = 38f;
                shootY = 1f;
                recoil = 1f;
                rotate = true;
                rotateSpeed = 1.4f;
                mirror = false;
                shootCone = 30f;
                inaccuracy = 8;
                x = 0f;
                y = 0f;
                cooldownTime = 30f;
                shoot.shotDelay = 2;

                shoot.shots = 3;

                bullet = new EmpBulletType() {{
                    width = height = 8f;
                    sprite = "circle-bullet";
                    shrinkX = shrinkY = 0;
                    hitPowerEffect = chainEffect = Fx.none;
                    unitDamageScl = 1.5f;
                    radius = 0;
                    speed = 9;
                    damage = 20;
                    drag = 0.06f;
                    lifetime = 55f;
                    trailWidth = 4f;
                    trailLength = 5;
                    splashDamageRadius = 40;
                    splashDamage = 10;
                    pierce = true;
                    pierceCap = 2;
                    hitEffect = Fx.blastExplosion;
                    shootEffect = Fx.colorSparkBig;
                    lightning = 2;
                    lightningLength = 6;
                    lightningColor = trailColor = hitColor = backColor = healColor = ExoPal.erekirYellow;
                    lightningDamage = 20;
                    fragBullets = 6;

                    fragBullet = new LightningBulletType() {{
                        damage = 5f;
                        lightningLength = 1;
                        lightningLengthRand = 4;
                        lightningColor = ExoPal.erekirYellow;
                    }};
                }};
            }});
        }};
        storm = new ErekirUnitType("storm") {{
            constructor = ElevationMoveUnit::create;
            hitSize = 26f;
            speed = 1.15f;
            outlineRadius = 4;
            rotateSpeed = 1.5f;
            health = 5000;
            armor = 11f;
            itemCapacity = 0;
            canDrown = false;
            rotateMoveFirst = true;
            hovering = true;
            singleTarget = true;
            faceTarget = false;
            useEngineElevation = false;
            engineSize = 0;
            flying = false;
            shadowElevation = 0.1f;
            groundLayer = Layer.groundUnit;
            researchCostMultiplier = 0f;
            parts.addAll(
                    new HoverPart() {{
                        x = 8.0f;
                        y = 11.75f;
                        mirror = true;
                        sides = 360;
                        radius = 4f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                    }},
                    new HoverPart() {{
                        x = 8.0f;
                        y = -11.75f;
                        mirror = true;
                        sides = 360;
                        radius = 6f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                    }}
            );
            weapons.add(new Weapon("exogenesis-storm-weapon") {{
                shootSound = ExoSounds.energyBolt;
                soundPitchMin = 0.8f;
                soundPitchMax = 1.3f;
                reload = 80f;
                shootY = 16f;
                recoil = 3f;
                layerOffset = 0.0001f;
                rotate = true;
                rotateSpeed = 2.3f;
                mirror = false;
                shootCone = 2f;
                x = 0f;
                y = -1f;
                cooldownTime = 30f;
                parts.add(
                        new RegionPart("-side-sink") {{
                            mirror = true;
                            under = true;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            y = 4;
                            x = -4;
                            moveX = 8f;
                            moveY = -8f;
                        }},
                        new RegionPart("-back-sink") {{
                            mirror = false;
                            under = true;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            y = 2;
                            moveY = -5f;
                        }}
                );
                bullet = new BasicBulletType(7f, 120) {{
                    sprite = "exogenesis-arrow-bullet";
                    width = 7f;
                    height = 18f;
                    shrinkX = 0;
                    shrinkY = 0;
                    lifetime = 28f;
                    hitSize = 6f;
                    intervalBullets = 2;
                    intervalRandomSpread = 30;
                    bulletInterval = 10f;
                    intervalBullet = new FancyLaserBulletType() {{
                        damage = 55f;
                        sideAngle = 45f;
                        sideWidth = 1f;
                        sideLength = 30f;
                        width = 20f;
                        length = 40f;
                        hitColor = lightningColor = ExoPal.erekirYellow;
                        shootEffect = Fx.colorSpark;
                        colors = new Color[]{ExoPal.erekirYellow.cpy().a(0.4f), ExoPal.erekirYellow, Color.white};
                    }};
                    pierceCap = 2;
                    pierce = true;
                    hitColor = backColor = trailColor = ExoPal.erekirYellow;
                    frontColor = Color.white;
                    trailWidth = 2.8f;
                    trailLength = 8;
                    hitEffect = despawnEffect = Fx.blastExplosion;
                    shootEffect = Fx.shootTitan;
                    smokeEffect = Fx.shootSmokeTitan;

                    trailEffect = Fx.hitSquaresColor;
                    trailRotation = true;
                    trailInterval = 3f;
                }};
            }});
        }};
        thunderstorm = new ErekirUnitType("thunderstorm") {{
            constructor = ElevationMoveUnit::create;
            hitSize = 28f;
            speed = 0.85f;
            rotateSpeed = 1f;
            outlineRadius = 4;
            health = 11000;
            armor = 20f;
            itemCapacity = 0;
            canDrown = false;
            rotateMoveFirst = true;
            hovering = true;
            singleTarget = true;
            faceTarget = false;
            useEngineElevation = false;
            flying = false;
            shadowElevation = 0.2f;
            groundLayer = Layer.groundUnit;
            parts.addAll(
                    new HoverPart() {{
                        x = 10.25f;
                        y = 11.75f;
                        mirror = true;
                        sides = 360;
                        radius = 7f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                    }},
                    new HoverPart() {{
                        x = 8.0f;
                        y = -11.75f;
                        mirror = true;
                        sides = 360;
                        radius = 9f;
                        phase = 30f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                    }}
            );
            weapons.add(new Weapon("exogenesis-thunderstorm-weapon") {{
                shootSound = Sounds.acceleratorLightning2;
                soundPitchMax = 1.3f;
                reload = 18f;
                layerOffset = 0.1f;
                shootY = 0f;
                shake = 2f;
                recoil = 0f;
                rotate = true;
                rotateSpeed = 1f;
                mirror = false;
                x = 0f;
                y = 0;
                shadow = 48f;
                heatColor = Color.valueOf("f9350f");

                recoils = 3;
                parts.add(
                        new RegionPart("-barrel-1") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 2;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            moveY = -3f;
                        }},
                        new RegionPart("-barrel-2") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 1;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            moveY = -3f;
                        }},
                        new RegionPart("-barrel-3") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 0;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            moveY = -3f;
                        }}
                );
                shoot = new ShootBarrel() {{
                    barrels = new float[]{
                            6.0f, 17.5f, 0f,
                            0f, 19.0f, 0f,
                            -6.0f, 17.5f, 0f,
                    };
                }};

                bullet = new ChainLightningBulletType() {{
                    lightningColor = hitColor = ExoPal.erekirYellow;
                    range = 120;
                    width = 8;
                    shootEffect = new MultiEffect(Fx.colorSparkBig, Fx.shootBigColor);
                    hitEffect = Fx.hitBulletColor;
                    arc = 0.06f;
                    targetRange = 20;
                    damage = 73;
                    distanceDamageFalloff = 4;
                    chainLightning = 2;
                    segmentLength = 4;
                }};
            }});
        }};
        hurricane = new ErekirUnitType("hurricane") {{
            constructor = ElevationMoveUnit::create;
            hitSize = 46f;
            speed = 0.7f;
            health = 22000;
            outlineRadius = 5;
            armor = 26f;
            rotateSpeed = 0.8f;
            canDrown = false;
            rotateMoveFirst = true;
            hovering = true;
            faceTarget = false;
            singleTarget = true;
            flying = false;
            shadowElevation = 0.2f;
            groundLayer = Layer.groundUnit;
            useEngineElevation = false;
            parts.addAll(
                    new HoverPart() {{
                        x = 19.25f;
                        y = 19.75f;
                        mirror = true;
                        sides = 360;
                        stroke = 5F;
                        radius = 10f;
                        phase = 80f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                    }},
                    new HoverPart() {{
                        x = 21.0f;
                        y = 0f;
                        mirror = true;
                        sides = 360;
                        stroke = 5F;
                        radius = 14f;
                        phase = 80f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                    }},
                    new HoverPart() {{
                        x = 20.5f;
                        y = -15.5f;
                        mirror = true;
                        sides = 360;
                        stroke = 6F;
                        radius = 14f;
                        phase = 80f;
                        layerOffset = -0.001f;
                        color = ExoPal.erekirYellow;
                    }}
            );
            weapons.add(new Weapon("exogenesis-hurricane-weapon") {{
                shootSound = ExoSounds.energyCannon;
                soundPitchMax = 1.4f;
                layerOffset = 0.1f;
                reload = 180f;
                shootY = 0f;
                shake = 5f;
                recoil = 5f;
                rotate = true;
                rotateSpeed = 0.6f;

                ejectEffect = Fx.casing4;
                mirror = false;
                x = 0f;
                y = 0f;
                shadow = 70f;
                shootWarmupSpeed = 0.06f;
                cooldownTime = 110f;
                minWarmup = 0.9f;

                parts.addAll(
                        new RegionPart("-front") {{
                            progress = PartProgress.warmup;
                            mirror = true;
                            under = true;
                            moves.add(new PartMove(PartProgress.recoil, 5f, -2f, 0f));
                            moveX = 0.5f;
                            moveY = -1.75f;
                        }}
                );


                bullet = new ArrowBulletType(12f, 1655){{
                    lifetime = 49f;
                    hitSize = 35f;
                    addDamageMultiplier(
                            ExoDamageTypes.pierce, 0.2f,
                            energy, 0.8f
                    );
                    shootEffect = new MultiEffect(ExoShootFx.HaborymShootColor, ExoShootFx.instShootColor);
                    intervalBullet = new EmpBulletType() {{
                        sprite = "exogenesis-arrow-bullet";
                        hitPowerEffect = chainEffect = Fx.none;
                        unitDamageScl = 1.5f;
                        radius = 0;
                        pierce = true;
                        pierceCap = 2;
                        speed = 6;
                        damage = 48;
                        width = 8f;
                        height = 39f;
                        lifetime = 26f;
                        hitSize = 10f;
                        lightning = 2;
                        lightningLength = 3;
                        lightningLengthRand = 6;
                        lightningColor = backColor = trailColor = hitColor = ExoPal.erekirYellow;
                        lightningDamage = 10;
                        frontColor = Color.white;
                        trailWidth = 1.8f;
                        trailLength = 4;
                        despawnEffect = hitEffect = Fx.hitBulletColor;
                    }};
                    lightning = 8;
                    lightningLength = 8;
                    lightningLengthRand = 20;
                    lightningColor = backColor = trailColor = hitColor = ExoPal.erekirYellow;
                    lightningDamage = 50;
                    bulletInterval = 8f;
                    intervalRandomSpread = 20f;
                    intervalBullets = 2;
                    intervalAngle = 180f;
                    intervalSpread = 300f;
                    pierceArmor = true;
                    pierceBuilding = false;
                    pierce = true;
                    width = 8;
                    height = 22;
                    drag = 0.005f;
                    trailWidth = 6f;
                    trailLength = 6;
                    hitEffect = despawnEffect = Fx.hitBulletColor;
                }};
            }});
        }};
        hyperion = new ErekirUnitType("hyperion") {{
            constructor = ElevationMoveUnit::create;
            databaseTag = "titan-units";
            speed = 0.78f;
            hitSize = 90f;
            health = 32000f;
            canDrown = false;
            faceTarget = false;
            fogRadius = 50;
            armor = 45;
            outlineRadius = 6;
            rotateMoveFirst = true;
            hovering = true;
            singleTarget = true;
            useEngineElevation = false;
            flying = false;
            shadowElevation = 0.1f;
            groundLayer = Layer.groundUnit;
            rotateSpeed = 0.8f;
            //small
            parts.add(new HoverPart() {{
                x = 48f;
                y = 25;
                mirror = true;
                sides = 360;
                radius = 9f;
                phase = 30f;
                layerOffset = -0.001f;
                color = ExoPal.erekirYellow;
            }});
            parts.add(new HoverPart() {{
                x = 48f;
                y = -25;
                mirror = true;
                sides = 360;
                radius = 9f;
                phase = 30f;
                layerOffset = -0.001f;
                color = ExoPal.erekirYellow;
                ;
            }});
            //large
            parts.add(new HoverPart() {{
                x = 26f;
                y = 49;
                mirror = true;
                sides = 360;
                radius = 19f;
                circles = 4;
                phase = 90f;
                layerOffset = -0.001f;
                color = ExoPal.erekirYellow;
                ;
            }});
            parts.add(new HoverPart() {{
                x = 26f;
                y = -49;
                mirror = true;
                sides = 360;
                radius = 19f;
                circles = 4;
                phase = 90f;
                layerOffset = -0.001f;
                color = ExoPal.erekirYellow;
            }});
            weapons.add(new Weapon("exogenesis-hyperion-weapon") {{
                shootSound = Sounds.shootReign;
                top = rotate = true;
                mirror = false;
                x = 0;
                y = -10;
                reload = 16;
                recoil = 0f;
                recoils = 3;
                layerOffset = 2;
                cooldownTime = 250f;
                rotateSpeed = 1;
                parts.add(
                        new RegionPart("-barrel-1") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 2;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }},
                        new RegionPart("-barrel-2") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 1;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }},
                        new RegionPart("-barrel-3") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 0;
                            cooldownTime = 50;
                            heatProgress = PartProgress.recoil;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }}
                );
                shoot = new ShootBarrel() {{
                    barrels = new float[]{
                            15.5f, 43.0f, 0f,
                            0f, 47.75f, 0f,
                            -15.5f, 43.0f, 0f,
                    };
                }};
                bullet = new EmpBulletType() {{
                    sprite = "exogenesis-arrow-bullet";
                    width = 15f;
                    height = 36f;
                    speed = 13;
                    damage = 550;
                    lifetime = 32f;
                    shootEffect = Fx.shootBig;
                    smokeEffect = new ParticleEffect() {{
                        particles = 8;
                        line = true;
                        length = 60f;
                        lifetime = 40f;
                        baseLength = 8;
                        cone = offset = 30;
                        interp = Interp.circleOut;
                        colorFrom = colorTo = ExoPal.erekirYellow;
                        strokeFrom = 4;
                        lenFrom = lenTo = 6f;
                    }};
                    shootEffect = new MultiEffect(Fx.blastExplosion, Fx.flakExplosionBig, Fx.massiveExplosion);
                    hitEffect = new MultiEffect(Fx.blastExplosion, Fx.colorSparkBig, Fx.shootBigColor);
                    despawnHit = true;
                    shrinkY = shrinkX = 0;
                    pierceCap = 1;
                    pierceArmor = true;
                    pierceBuilding = false;
                    hitPowerEffect = chainEffect = Fx.none;
                    unitDamageScl = 1.5f;
                    buildingDamageMultiplier = 0.3f;
                    radius = 0;
                    bulletInterval = 1;
                    intervalBullets = 2;
                    intervalRandomSpread = 30;
                    intervalBullet = new LightningBulletType() {{
                        damage = 30;
                        ammoMultiplier = 1f;
                        collidesTiles = false;
                        lightningColor = ExoPal.erekirYellow;
                        lightningLength = 3;
                        lightningLengthRand = 5;
                        buildingDamageMultiplier = 0.2f;
                    }};
                    trailChance = 1;
                    trailRotation = true;
                    trailInterval = 5f;
                    trailLength = 12;
                    trailWidth = 4f;
                    trailEffect = Fx.shootHealYellow;
                    lightning = 2;
                    lightningLength = 3;
                    lightningLengthRand = 6;
                    lightningColor = backColor = trailColor = hitColor = ExoPal.erekirYellow;
                    lightningDamage = 50;
                }};
            }});
            weapons.add(new Weapon("exogenesis-hyperion-flak-turret") {{
                x = 41.0f;
                y = 3.25f;
                rotateSpeed = 2.5f;
                reload = 6f;
                shootSound = Sounds.shootReign;
                ejectEffect = Fx.casing2;
                rotationLimit = 60;
                cooldownTime = 80;
                shootCone = 40;
                layerOffset = 1;
                shadow = 7f;
                rotate = true;
                mirror = true;
                alternate = false;
                recoils = 2;
                recoil = 0f;
                parts.add(
                        new RegionPart("-barrel-l") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -5f;
                        }},
                        new RegionPart("-barrel-r") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 0;
                            progress = PartProgress.recoil;
                            moveY = -5f;
                        }}
                );
                shoot = new ShootBarrel() {{
                    barrels = new float[]{
                            3.5f, 15f, 0f,
                            -3.5f, 15f, 0f,
                    };
                }};
                bullet = new BasicBulletType(6.5f, 60) {{
                    width = height = 13f;
                    splashDamage = 57;
                    splashDamageRadius = 40;
                    lifetime = 35f;
                    hitColor = trailColor = backColor = ExoPal.erekirYellow;
                    status = StatusEffects.blasted;
                    statusDuration = 100;
                    smokeEffect = Fx.shootBigSmoke;
                    shootEffect = Fx.shootBig2;
                    hitEffect = Fx.flakExplosion;
                    buildingDamageMultiplier = 0.5f;
                    trailLength = 10;
                    trailWidth = 2.5f;
                    fragBullets = 6;
                    fragLifeMin = 0.3f;
                    fragBullet = new BasicBulletType(8.5f, 6) {{
                        width = 5;
                        height = 9f;
                        splashDamage = 30;
                        splashDamageRadius = 25;
                        lifetime = 5f;
                        hitColor = trailColor = backColor = ExoPal.erekirYellow;
                        status = StatusEffects.blasted;
                        statusDuration = 100;
                        smokeEffect = Fx.shootBigSmoke;
                        shootEffect = Fx.shootBig2;
                        hitEffect = Fx.flakExplosion;
                        buildingDamageMultiplier = 0.5f;
                    }};
                }};
            }});
        }};
        //region Erekir air support
        ivy = new ErekirUnitType("ivy") {{
            defaultCommand = UnitCommand.repairCommand;
            constructor = UnitEntity::create;
            flying = true;
            lowAltitude = false;
            drag = 0.06f;
            accel = 0.12f;
            speed = 1.5f;
            health = 600;
            engineSize = 1.8f;
            engineOffset = 5.7f;
            engineColor = healColor = ExoPal.erekirPink;
            range = 50f;
            isEnemy = false;

            abilities.add(new RegenAbility() {{
                amount = 5f;
            }});

            weapons.add(new Weapon("cone-weapon") {{
                top = false;
                continuous = true;
                y = 0f;
                x = 0f;
                reload = 60f;
                ejectEffect = Fx.none;
                recoil = 0f;
                shootSound = Sounds.loopMineBeam;
                bullet = new HealingConeBulletType(3f) {{
                    shootEffect = ExoFx.hitMeltColor;
                    hitSound = Sounds.none;
                    lifetime = 120 * 2.5f;
                    status = ExoStatusEffects.toxin1;
                    statusDuration = 200;
                    allyStatus = StatusEffects.overclock;
                    allyStatusDuration = 80;
                    cone = 55f;
                    length = 100f;
                    scanAccuracy = 10;
                    healPercent = 5.5f;
                    collidesTeam = true;
                    hitColor = color = ExoPal.erekirPink;
                }};
            }});
        }};
        yew = new ErekirUnitType("yew") {{
            defaultCommand = UnitCommand.repairCommand;
            constructor = UnitEntity::create;
            fogRadius = 25;
            flying = true;
            drag = 0.05f;
            speed = 2.6f;
            rotateSpeed = 15f;
            accel = 0.1f;
            range = 130f;
            health = 1130;
            buildSpeed = 0.5f;
            engineOffset = 6.5f;
            engineSize = 3;
            hitSize = 9f;
            engineColor = healColor = ExoPal.erekirPink;
            lowAltitude = true;


            abilities.add(new RepairFieldAbility(5f, 60f * 8, 50f));
            abilities.add(new EnergyFieldAbility(5f, 65f, 20f) {{
                effectRadius = 3;
                y = 3.5f;
                hitBuildings = false;
                healColor = color = ExoPal.erekirPink;
                maxTargets = 10;
            }});

            weapons.add(
                    new Weapon("yew-weapon") {{
                        top = false;
                        y = 3.5f;
                        x = 0f;
                        reload = 23f;
                        ejectEffect = Fx.none;
                        recoil = 0f;
                        showStatSprite = false;
                        shootSound = Sounds.shootCleroi;
                        velocityRnd = 0.5f;
                        inaccuracy = 15f;
                        alternate = mirror = false;
                        bullet = new MissileBulletType(4f, 12) {{
                            homingPower = 0.008f;
                            weaveMag = 4;
                            weaveScale = 4;
                            lifetime = 50f;
                            height = 8;
                            keepVelocity = false;
                            hitEffect = despawnEffect = Fx.hitBulletColor;
                            frontColor = Color.white;
                            hitSound = Sounds.none;
                            trailLength = 6;
                            trailWidth = 2.5f;
                            healAmount = 50f;
                            collidesTeam = true;
                            trailColor = hitColor = healColor = backColor = ExoPal.erekirPink;
                        }};
                    }},
                    new Weapon("yew-weapon") {{
                        reload = 48f;
                        mirror = false;
                        x = 0;
                        y = 3.5f;
                        shootSound = Sounds.shootElude;
                        showStatSprite = false;
                        shootY = 0;
                        recoil = 0;
                        bullet = new BasicBulletType(5, 28) {{
                            width = 8f;
                            height = 11f;
                            sprite = "circle-bullet";
                            frontColor = Color.white;
                            backColor = hitColor = healColor = trailColor = ExoPal.erekirPink;
                            lifetime = 28f;
                            shrinkY = shrinkX = 0;
                            collidesTeam = true;
                            healAmount = 50;
                            homingPower = 0.0678f;
                            homingRange = 40;
                            trailLength = 10;
                            trailWidth = 2f;
                            trailChance = 0.9f;
                            trailEffect = new ParticleEffect() {{
                                particles = 1;
                                length = baseLength = 2.5f;
                                lifetime = 20f;
                                colorFrom = colorTo = trailColor;
                                sizeFrom = 4f;
                                sizeTo = 0f;
                            }};
                        }};
                    }});
        }};
        lantana = new ErekirUnitType("lantana") {{
            defaultCommand = UnitCommand.repairCommand;
            constructor = UnitEntity::create;
            fogRadius = 25;
            mineTier = 3;
            mineSpeed = 4f;
            health = 460;
            armor = 3f;
            speed = 2.5f;
            accel = 0.06f;
            drag = 0.017f;
            lowAltitude = true;
            flying = true;
            engineOffset = 10.5f;
            hitSize = 16.05f;
            engineSize = 3f;
            engineColor = healColor = ExoPal.erekirPink;
            buildSpeed = 2.6f;
            isEnemy = false;


            weapons.add(
                    new Weapon("lantana-weapon") {{
                        reload = 48f;
                        mirror = false;
                        x = y = 0f;
                        shootSound = Sounds.shootElude;
                        showStatSprite = false;
                        shootY = 0;
                        recoil = 0;
                        bullet = new BasicBulletType(3, 68) {{
                            width = 11f;
                            height = 18f;
                            sprite = "circle-bullet";
                            frontColor = Color.white;
                            backColor = hitColor = healColor = trailColor = ExoPal.erekirPink;
                            lifetime = 93f;
                            shrinkY = shrinkX = 0;
                            collidesTeam = true;
                            keepVelocity = false;
                            healAmount = 120;
                            homingPower = 0.0678f;
                            homingRange = 40;
                            int count = 3;
                            for (int j = 0; j < count; j++) {
                                int s = j;
                                for (int i : Mathf.signs) {
                                    float fin = 0.05f + (j + 1) / (float) count;
                                    float spd = speed;
                                    float life = lifetime / Mathf.lerp(fin, 0.8f, 0.5f);
                                    spawnBullets.add(new MissileBulletType(spd * fin, 60) {{
                                        drag = 0.002f;
                                        height = 11f;
                                        lifetime = life + 5f;
                                        weaveRandom = false;
                                        weaveScale = (4f + s / 2f) / 1.2f;
                                        weaveMag = i * (4f - fin * 2f);
                                        keepVelocity = false;
                                        hitEffect = despawnEffect = Fx.hitBulletColor;
                                        hitSize = 5f;
                                        healAmount = 50f;
                                        collidesTeam = true;
                                        trailColor = hitColor = healColor = backColor = ExoPal.erekirPink;
                                        frontColor = Color.white;
                                        trailWidth = 2.5f;
                                        trailLength = 7;
                                    }});
                                }
                            }
                            trailLength = 10;
                            trailWidth = 2f;
                            trailChance = 0.9f;
                            trailEffect = new ParticleEffect() {{
                                particles = 1;
                                length = baseLength = 2.5f;
                                lifetime = 20f;
                                colorFrom = colorTo = trailColor;
                                sizeFrom = 4f;
                                sizeTo = 0f;
                            }};
                            fragOnHit = false;
                            fragRandomSpread = 0f;
                            fragSpread = 10f;
                            fragBullets = 5;
                            fragBullet = new ShrapnelBulletType() {{
                                length = 20;
                                damage = 26f;
                                serrations = 0;
                                backColor = hitColor = toColor = ExoPal.erekirPink;
                                width = 8f;
                            }};
                        }};
                    }}
            );
        }};
        kalmia = new ErekirUnitType("kalmia") {{
            constructor = UnitEntity::create;
            armor = 8f;
            health = 6000;
            speed = 1.4f;
            fogRadius = 25;
            rotateSpeed = 2f;
            accel = 0.05f;
            drag = 0.017f;
            lowAltitude = false;
            flying = true;
            circleTarget = true;
            engineOffset = 13f;
            engineSize = 7f;
            faceTarget = false;
            hitSize = 36f;
            engineColor = healColor = ExoPal.erekirPink;
            payloadCapacity = (3 * 3) * tilePayload;
            outlineRadius = 4;
            buildSpeed = 2.5f;
            buildBeamOffset = 23;
            range = 140f;
            targetAir = false;

            abilities.add(new EnergyFieldAbility(40f, 65f, 140f) {{
                effectRadius = 0;
                hitBuildings = false;
                healColor = color = ExoPal.erekirPink;
                maxTargets = 10;
            }});
            abilities.add(new SuppressionFieldAbility() {{
                orbRadius = 5.3f;
                particleColor = color = ExoPal.erekirPink;
                reload = 40;
                range = 150;
                layer = 109;
                x = y = 0f;
            }});

            weapons.add(
                    new Weapon() {{
                        x = y = 0f;
                        mirror = false;
                        reload = 125f;
                        minShootVelocity = 0.01f;

                        soundPitchMin = 1f;
                        shootSound = Sounds.explosionPlasmaSmall;
                        shoot = new ShootPattern() {{
                            shots = 5;
                            shotDelay = 3.5f;
                        }};
                        velocityRnd = 0.2f;
                        bullet = new BasicBulletType() {{
                            sprite = "large-bomb";
                            width = height = 120 / 4f;
                            maxRange = 30f;
                            ignoreRotation = true;
                            backColor = ExoPal.letoColor;
                            frontColor = Color.white;
                            mixColorTo = Color.white;
                            hitSound = Sounds.explosionObviate;
                            shootCone = 180f;
                            ejectEffect = Fx.none;
                            hitShake = 4f;
                            collidesAir = false;
                            lifetime = 70f;
                            despawnEffect = ExoFx.colorBomb;
                            hitEffect = Fx.massiveExplosion;
                            keepVelocity = false;
                            spin = 2f;
                            shrinkX = shrinkY = 0.7f;
                            speed = 0f;
                            collides = false;
                            healAmount = 265f;
                            splashDamage = 100f;
                            splashDamageRadius = 80f;
                        }};
                    }});
        }};
        hemlock = new ErekirUnitType("hemlock") {{
            aiController = DefenderAI::new;
            constructor = UnitEntity::create;
            outlineRadius = 5;
            armor = 16f;
            health = 24000;
            speed = 0.8f;
            rotateSpeed = 1f;
            accel = 0.04f;
            drag = 0.018f;
            flying = true;
            engineOffset = 46f;
            engineSize = 7.8f;
            faceTarget = false;
            hitSize = 66f;
            engineColor = healColor = ExoPal.erekirPink;
            payloadCapacity = (5.5f * 5.5f) * tilePayload;
            buildSpeed = 4f;
            drawShields = false;
            lowAltitude = true;
            buildBeamOffset = 43;

            abilities.add(new ForceFieldAbility(140f, 4f, 7000f, 60f * 8, 8, 0f), new RepairFieldAbility(130f, 60f * 2, 140f));
        }};
        rhea = new ErekirUnitType("rhea") {{
            constructor = UnitEntity::create;
            databaseTag = "titan-units";
            defaultCommand = UnitCommand.repairCommand;
            buildSpeed = 2.6f;
            rotateSpeed = 0.9f;
            buildBeamOffset = 30;
            shadowElevation = 2f;
            health = 76500f;
            lightRadius = 80;
            fogRadius = 50;
            outlineRadius = 6;
            armor = 16f;
            speed = 1.4f;
            accel = 0.04f;
            drag = 0.04f;
            flying = true;
            fallSpeed = 0.006f;
            crashDamageMultiplier = 20;
            hitSize = 100f;
            engineColor = Color.valueOf("fc81de");
            engineOffset = 58;
            engineSize = 9.5f;
            faceTarget = false;
            singleTarget = true;
            lowAltitude = true;
            abilities.add(new RegenAbility() {{
                //fully regen in 70 seconds
                percentAmount = 1f / (70f * 60f) * 100f;
            }});
            abilities.add(new StatusFieldAbility(ExoStatusEffects.RheaBuff, 110f, 100f, 260f) {{
                parentizeEffects = true;
                effectY = 14.25f;
                activeEffect = new WaveEffect() {{
                    colorFrom = Color.valueOf("ffcbdd");
                    colorTo = ExoPal.erekirPink;
                    interp = Interp.circle;
                    sizeFrom = 0;
                    sizeTo = 160f;
                    lifetime = 95f;
                    strokeTo = 0;
                    strokeFrom = 8f;
                }};

                applyEffect = Fx.none;
            }});
            immunities.add(ExoStatusEffects.RheaBuff);
            parts.addAll(
                    new RegionPart("-glow") {{
                        mirror = false;
                        under = true;
                        layer = -1;
                        color = colorTo = Color.valueOf("8400ff");
                        blending = Blending.additive;
                        outline = false;
                        progress = PartProgress.warmup;
                    }},
                    new HoverPart() {{
                        color = ExoPal.erekirPink;
                        circles = 3;
                        stroke = 6;
                        sides = 360;
                        phase = 100;
                        radius = 48f;
                        mirror = false;
                        layer = Layer.effect;
                        y = 14.25f;
                    }}
            );
            setEnginesMirror(
                    new UnitEngine(28, -56, 5, 270),
                    new UnitEngine(-28, -56, 5, 270)
            );
            weapons.add(new Weapon("exogenesis-rhea-energy-ball") {{
                x = 0f;
                y = 14.25f;
                shootCone = 25;
                mirror = false;
                reload = 700;
                shootSound = ExoSounds.bigLaserShoot;
                shootY = 0f;
                rotateSpeed = 5;
                rotate = true;
                minWarmup = 0.8f;
                smoothReloadSpeed = 0.15f;
                recoil = 0f;
                parts.addAll(
                        new ShapePart() {{
                            circle = true;
                            layer = 114;
                            radiusTo = 0;
                            radius = 9;
                            color = Color.white;
                            progress = PartProgress.reload;
                        }},
                        new ShapePart() {{
                            circle = true;
                            layer = 110;
                            radiusTo = 0;
                            radius = 13;
                            color = Color.valueOf("ffcbdd");
                            progress = PartProgress.reload;
                        }},
                        new ShapePart() {{
                            circle = true;
                            layer = 110;
                            radiusTo = 0;
                            radius = 16;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.reload;
                        }},
                        new RegionPart("-pew") {{
                            mirror = false;
                            under = true;
                            growY = 12;
                            growX = 50;
                            y = 12;
                            x = 16;
                            layer = 110;
                            color = ExoPal.erekirPink;
                            colorTo = Color.valueOf("d370d300");
                            blending = Blending.additive;
                            outline = false;
                            progress = PartProgress.warmup;
                        }},
                        //main
                        new HaloPart() {{
                            tri = true;
                            y = 12;
                            radius = 7.6f;
                            layer = Layer.effect;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = 10;
                            triLengthTo = 43;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }},
                        new HaloPart() {{
                            tri = true;
                            shapeRotation = 180;
                            y = 12;
                            radius = 7.6f;
                            layer = Layer.effect;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = triLengthTo = 4;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }},
                        //sides
                        new HaloPart() {{
                            tri = true;
                            y = 12;
                            radius = 5.6f;
                            layer = Layer.effect;
                            haloRotation = 33;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = 6;
                            triLengthTo = 23;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }},
                        new HaloPart() {{
                            tri = true;
                            y = 12;
                            radius = 5.6f;
                            layer = Layer.effect;
                            haloRotation = 33;
                            shapeRotation = 180;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = triLengthTo = 4;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }},
                        //sides
                        new HaloPart() {{
                            tri = true;
                            y = 12;
                            radius = 5.6f;
                            layer = Layer.effect;
                            haloRotation = -33;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = 6;
                            triLengthTo = 23;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }},
                        new HaloPart() {{
                            tri = true;
                            y = 12;
                            radius = 5.6f;
                            layer = Layer.effect;
                            haloRotation = 33;
                            shapeRotation = 180;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = 4;
                            triLengthTo = 4;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }},
                        //sides2
                        new HaloPart() {{
                            tri = true;
                            y = 12;
                            radius = 4.3f;
                            layer = Layer.effect;
                            haloRotation = -60;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = 0;
                            triLengthTo = 10;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }},
                        new HaloPart() {{
                            tri = true;
                            y = 12;
                            radius = 4.3f;
                            layer = Layer.effect;
                            haloRotation = -60;
                            shapeRotation = 180;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = 0;
                            triLengthTo = 10;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }},
                        //sides2
                        new HaloPart() {{
                            tri = true;
                            y = 12;
                            radius = 4.3f;
                            layer = Layer.effect;
                            haloRotation = 60;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = 0;
                            triLengthTo = 10;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }},
                        new HaloPart() {{
                            tri = true;
                            y = 12;
                            radius = 4.3f;
                            layer = Layer.effect;
                            haloRotation = 60;
                            shapeRotation = 180;
                            haloRadius = haloRadiusTo = 12;
                            strokeTo = 2;
                            shapes = 1;
                            triLength = 0;
                            triLengthTo = 10;
                            color = ExoPal.erekirPink;
                            progress = PartProgress.warmup;
                        }}
                );
                bullet = new BasicBulletType(4f, 70) {{
                    parts.addAll(
                            new ShapePart() {{
                                circle = true;
                                layer = 114;
                                radiusTo = 0;
                                radius = 9;
                                color = Color.white;
                                progress = PartProgress.reload;
                            }},
                            new ShapePart() {{
                                circle = true;
                                layer = Layer.effect;
                                radiusTo = 0;
                                radius = 13;
                                color = Color.valueOf("ffcbdd");
                                progress = PartProgress.reload;
                            }},
                            new ShapePart() {{
                                circle = true;
                                layer = Layer.effect;
                                radiusTo = 0;
                                radius = 16;
                                color = ExoPal.erekirPink;
                                progress = PartProgress.reload;
                            }},
                            new HoverPart() {{
                                color = ExoPal.erekirPink;
                                circles = 3;
                                phase = 100;
                                radius = 48f;
                                mirror = false;
                                layer = Layer.effect;
                            }}
                    );
                    lightRadius = 40;
                    hitColor = trailColor = ExoPal.erekirPink;
                    trailLength = 26;
                    trailWidth = 9;
                    scaleLife = true;
                    collidesGround = collidesTiles = collidesAir = false;
                    width = height = 0;
                    despawnEffect = new MultiEffect(ExoFx.explodeyscathe, ExoFx.colorBomb,
                            new ParticleEffect() {{
                                lightOpacity = 0.5f;
                                line = true;
                                particles = 35;
                                length = 275;
                                offset = 40;
                                strokeFrom = 5;
                                strokeTo = 0;
                                lifetime = 160;
                                lenFrom = 20;
                                lenTo = 10;
                                lightColor = colorFrom = Color.valueOf("ffcbdd");
                                colorTo = ExoPal.erekirPink;
                            }});
                    hitSound = Sounds.explosionNavanax;
                    splashDamage = 1276;
                    splashDamageRadius = 100;
                    scaledSplashDamage = true;
                    trailSinScl = 2;
                    trailSinMag = 1.2f;
                    trailChance = 0.3f;
                    trailParam = 3.5f;
                    lifetime = 160f;
                    shootEffect = ExoFx.explodeyscathe;
                    bulletInterval = 3;
                    intervalRandomSpread = 60;
                    intervalBullet = new BasicBulletType(7, 40) {{
                        parts.addAll(
                                new ShapePart() {{
                                    circle = true;
                                    layer = 114;
                                    radiusTo = radius = 1;
                                    color = Color.white;
                                }},
                                new ShapePart() {{
                                    circle = true;
                                    layer = Layer.effect;
                                    radiusTo = radius = 2;
                                    color = Color.valueOf("ffcbdd");
                                }},
                                new ShapePart() {{
                                    circle = true;
                                    layer = Layer.effect;
                                    radiusTo = radius = 3;
                                    color = ExoPal.erekirPink;
                                }}
                        );
                        hitSound = Sounds.explosion;
                        hitColor = trailColor = ExoPal.erekirPink;
                        pierceBuilding = pierce = true;
                        pierceCap = 2;
                        homingPower = 0.002f;
                        homingRange = 100;
                        lifetime = 60;
                        width = height = 1;
                        drag = 0.029f;
                        weaveMag = 40;
                        weaveScale = -5;
                        trailSinScl = 2;
                        trailSinMag = 0.8f;
                        trailLength = 9;
                        trailWidth = 2;
                        despawnHit = true;
                        hitEffect = ExoFx.colorBombSmall;
                    }};
                    fragRandomSpread = 0f;
                    fragBullets = 1;
                    fragBullet = new BasicBulletType(0f, 5) {{
                        parts.addAll(
                                new ShapePart() {{
                                    circle = true;
                                    layer = 114;
                                    radiusTo = 0;
                                    radius = 10;
                                    color = Color.white;
                                }},
                                new ShapePart() {{
                                    circle = true;
                                    layer = Layer.effect;
                                    radiusTo = 0;
                                    radius = 17;
                                    color = Color.valueOf("ffcbdd");
                                }},
                                new ShapePart() {{
                                    circle = true;
                                    layer = Layer.effect;
                                    radiusTo = 0;
                                    radius = 20;
                                    color = ExoPal.erekirPink;
                                }},
                                new HoverPart() {{
                                    color = ExoPal.erekirPink;
                                    circles = 2;
                                    phase = 100;
                                    radius = 68f;
                                    mirror = false;
                                    layer = Layer.effect;
                                }},
                                new HoverPart() {{
                                    color = ExoPal.erekirPink;
                                    circles = 2;
                                    phase = 100;
                                    radius = 88f;
                                    mirror = false;
                                    layer = Layer.effect;
                                }}
                        );
                        hitSound = Sounds.explosionObviate;
                        width = height = 0f;
                        lifetime = 240f;
                        hitSize = 4f;
                        splashDamage = 576;
                        splashDamageRadius = 60;
                        scaledSplashDamage = true;
                        backColor = hitColor = trailColor = ExoPal.erekirPink;
                        collidesGround = collidesTiles = collidesAir = false;
                        trailWidth = 2f;
                        trailLength = 6;
                        hitEffect = despawnEffect = new MultiEffect(
                                new ParticleEffect() {{
                                    lightOpacity = 0.5f;
                                    line = true;
                                    particles = 35;
                                    length = 275;
                                    offset = 40;
                                    strokeFrom = 5;
                                    strokeTo = 0;
                                    lifetime = 60;
                                    lenFrom = 20;
                                    lenTo = 10;
                                    lightColor = colorFrom = Color.valueOf("ffcbdd");
                                    colorTo = ExoPal.erekirPink;
                                }},
                                new WaveEffect() {{
                                    colorFrom = Color.valueOf("ffcbdd");
                                    colorTo = ExoPal.erekirPink;
                                    sizeFrom = 70;
                                    sizeTo = 0f;
                                    lifetime = 55f;
                                    strokeTo = 19;
                                    strokeFrom = 0f;
                                }},
                                new WaveEffect() {{
                                    colorFrom = Color.valueOf("ffcbdd");
                                    colorTo = ExoPal.erekirPink;
                                    sizeFrom = 50;
                                    sizeTo = 0f;
                                    lifetime = 55f;
                                    strokeTo = 7;
                                    strokeFrom = 0f;
                                }}
                        );
                        bulletInterval = 1;
                        intervalRandomSpread = 360;
                        intervalBullet = new BasicBulletType(5, 16) {{
                            parts.addAll(
                                    new ShapePart() {{
                                        circle = true;
                                        layer = 114;
                                        radiusTo = radius = 2;
                                        color = Color.white;
                                    }},
                                    new ShapePart() {{
                                        circle = true;
                                        layer = Layer.effect;
                                        radiusTo = radius = 3;
                                        color = Color.valueOf("ffcbdd");
                                    }},
                                    new ShapePart() {{
                                        circle = true;
                                        layer = Layer.effect;
                                        radiusTo = radius = 4;
                                        color = ExoPal.erekirPink;
                                    }}
                            );
                            hitSound = Sounds.shootElude;
                            hitColor = trailColor = ExoPal.erekirPink;
                            weaveMag = 30;
                            weaveScale = 14;
                            weaveRandom = false;
                            pierceBuilding = pierce = true;
                            hitEffect = new MultiEffect(
                                    new ParticleEffect() {{
                                        lightOpacity = 0.5f;
                                        line = true;
                                        particles = 10;
                                        length = 45;
                                        offset = 40;
                                        strokeFrom = 2;
                                        strokeTo = 0;
                                        lifetime = 30;
                                        lenFrom = 7;
                                        lenTo = 3;
                                        lightColor = colorFrom = Color.valueOf("ffcbdd");
                                        colorTo = ExoPal.erekirPink;
                                    }},
                                    new WaveEffect() {{
                                        colorFrom = Color.valueOf("ffcbdd");
                                        colorTo = ExoPal.erekirPink;
                                        interp = Interp.circleOut;
                                        sizeFrom = 0;
                                        sizeTo = 20f;
                                        lifetime = 35f;
                                        strokeTo = 0;
                                        strokeFrom = 2f;
                                    }}
                            );
                            pierceCap = 5;
                            lifetime = 65;
                            width = height = 1;
                            drag = -0.017f;
                            trailLength = 9;
                            trailWidth = 2;
                            despawnHit = true;
                            spawnBullets.add(new BasicBulletType(7, 9) {{
                                parts.addAll(
                                        new ShapePart() {{
                                            circle = true;
                                            layer = 114;
                                            radiusTo = radius = 1;
                                            color = Color.white;
                                        }},
                                        new ShapePart() {{
                                            circle = true;
                                            layer = Layer.effect;
                                            radiusTo = radius = 2;
                                            color = Color.valueOf("ffcbdd");
                                        }},
                                        new ShapePart() {{
                                            circle = true;
                                            layer = Layer.effect;
                                            radiusTo = radius = 3;
                                            color = ExoPal.erekirPink;
                                        }}
                                );
                                fragRandomSpread = 0f;
                                fragSpread = 120;
                                fragBullets = 3;
                                fragBullet = new ShrapnelBulletType() {{
                                    damage = 15f;
                                    width = 10f;
                                    serrations = 0;
                                    length = 3f;
                                    lifetime = 25;
                                    toColor = fromColor = ExoPal.erekirPink;
                                }};
                                hitSound = Sounds.shootElude;
                                drag = -0.0015f;
                                width = height = 0f;
                                lifetime = 42f;
                                pierceCap = 5;
                                pierce = true;
                                pierceBuilding = true;
                                hitColor = trailColor = ExoPal.erekirPink;
                                trailWidth = 2f;
                                trailLength = 9;
                                weaveScale = 5;
                                weaveMag = 30;
                                despawnHit = true;
                                hitEffect = ExoFx.colorBombSmall;
                            }});
                            fragRandomSpread = 0f;
                            fragBullets = 1;
                            fragBullet = new LaserBulletType() {{
                                damage = 20f;
                                sideWidth = 0f;
                                width = 25f;
                                length = 80f;
                                hitColor = ExoPal.erekirPink;
                                colors = new Color[]{ExoPal.erekirPink.cpy().a(0.4f), ExoPal.erekirPink, Color.white};
                            }};
                        }};
                    }};
                }};
            }});
            weapons.add(new RepairBeamWeapon("exogenesis-rhea-mount") {{
                mirror = rotate = true;
                alternate = controllable = false;
                rotateSpeed = 5;
                y = 0;
                x = 61.75f;
                laserColor = healColor = ExoPal.erekirPink;
                targetBuildings = true;
                targetUnits = false;
                beamWidth = 1f;
                repairSpeed = 0.9f;
                fractionRepairSpeed = 0.03f;
                shootY = 10;
                shootCone = 15;
                pulseRadius = 10;
                pulseStroke = 3;
                bullet = new BulletType() {{
                    shootEffect = new WaveEffect() {{
                        colorFrom = Color.valueOf("ffcbdd");
                        colorTo = ExoPal.erekirPink;
                        sizeFrom = 0;
                        sizeTo = 7f;
                        lifetime = 25f;
                        strokeTo = 4;
                        strokeFrom = 0f;
                    }};
                    maxRange = 260f;
                }};
            }});
            weapons.add(new RepairBeamWeapon("exogenesis-rhea-mount") {{
                mirror = rotate = true;
                alternate = controllable = false;
                rotateSpeed = 5;
                y = 14;
                x = 41.75f;
                laserColor = healColor = ExoPal.erekirPink;
                targetBuildings = true;
                targetUnits = false;
                beamWidth = 1f;
                repairSpeed = 0.9f;
                fractionRepairSpeed = 0.03f;
                shootY = 10;
                shootCone = 15;
                pulseRadius = 10;
                pulseStroke = 3;
                bullet = new BulletType() {{
                    shootEffect = new WaveEffect() {{
                        colorFrom = Color.valueOf("ffcbdd");
                        colorTo = ExoPal.erekirPink;
                        sizeFrom = 0;
                        sizeTo = 7f;
                        lifetime = 25f;
                        strokeTo = 4;
                        strokeFrom = 0f;
                    }};
                    maxRange = 260f;
                }};
            }});
            weapons.add(new RepairBeamWeapon("exogenesis-rhea-mount") {{
                mirror = rotate = true;
                alternate = controllable = false;
                rotateSpeed = 5;
                y = 35;
                x = 27f;
                laserColor = healColor = ExoPal.erekirPink;
                targetBuildings = true;
                targetUnits = false;
                beamWidth = 1f;
                repairSpeed = 0.9f;
                fractionRepairSpeed = 0.03f;
                shootY = 10;
                shootCone = 15;
                pulseRadius = 10;
                pulseStroke = 3;
                bullet = new BulletType() {{
                    shootEffect = new WaveEffect() {{
                        colorFrom = Color.valueOf("ffcbdd");
                        colorTo = ExoPal.erekirPink;
                        sizeFrom = 0;
                        sizeTo = 7f;
                        lifetime = 25f;
                        strokeTo = 4;
                        strokeFrom = 0f;
                    }};
                    maxRange = 260f;
                }};
            }});
        }};
        //end
        muon = new UnitType("muon"){{
            hitSize = 24f;
            constructor = LegsUnit::create;
            stepSound = Sounds.walkerStep;
            stepSoundVolume = 1f;
            stepSoundPitch = 0.9f;
            rotateSpeed = 1.8f;
            buildSpeed = 3f;

            mechStepParticles = true;
            stepShake = 0.15f;
            drownTimeMultiplier = 1.3f;
            legCount = 4;
            legLength = 10f;
            legBaseOffset = 8f;
            legMoveSpace = 1.5f;
            legForwardScl = 0.58f;
            hovering = true;
            shadowElevation = 0.2f;

            groundLayer = Layer.legUnit;
            speed = 0.42f;
            health = 7200f;
            armor = 25f;
            immunities.add(StatusEffects.burning);

            singleTarget = true;

            weapons.add(new Weapon("exogenesis-muon-weapon"){{
                mirror = false;
                top = false;
                shake = 4f;
                shootY = 26f;
                x = y = 0f;
                layerOffset = -0.001f;
                shoot.firstShotDelay = ExoChargeFx.muonCharge.lifetime;
                parentizeEffects = true;
                parts.addAll(
                        new RegionPart("-jaw1"){{
                            progress = PartProgress.charge;
                            under = true;
                            moves.add(
                                    new PartMove(PartProgress.recoil, 0f, 0f, -5f),
                                    new PartMove(PartProgress.warmup.delay(0.3f), 4f, 0f, 0f),
                                    new PartMove(PartProgress.warmup, 0f, 0f, -5f)
                            );
                            mirror = true;
                            moveRot = -35f;
                            y = 10.75f;
                            x = 4.25f;
                        }},
                        new RegionPart("-jaw2"){{
                            progress = PartProgress.charge;
                            under = true;
                            mirror = true;
                            moves.add(
                                    new PartMove(PartProgress.recoil.delay(0.2f), 0f, 0f, -5f),
                                    new PartMove(PartProgress.warmup.delay(0.4f), 2f, -3f, 0f),
                                    new PartMove(PartProgress.warmup.delay(0.2f), 0f, 0f, -6f)
                            );
                            y = 7f;
                            x = 11.5f;
                            moveRot = -46f;
                            moveY = -3;
                        }},
                        new RegionPart("-jaw3"){{
                            mirror = true;
                            under = true;
                            progress = PartProgress.charge;
                            moves.add(
                                    new PartMove(PartProgress.recoil.delay(0.2f), 0f, 0f, -5f),
                                    new PartMove(PartProgress.warmup.delay(0.5f), 0f, 0f, -7f)
                            );
                            moveRot = -56f;
                            y = 0.5f;
                            x = 14.5f;
                        }},
                        new RegionPart("-jaw3"){{
                            mirror = true;
                            under = true;
                            progress = PartProgress.charge;
                            moves.add(
                                    new PartMove(PartProgress.recoil.delay(0.4f), 0f, 0f, -5f),
                                    new PartMove(PartProgress.warmup.delay(0.5f), 0f, -2f, -7f)
                            );
                            moveRot = -75f;
                            y = 0.5f;
                            x = 14.5f;
                        }}
                );
                reload = 600;
                recoil = 0f;
                shootSound = Sounds.shootNavanax;
                cooldownTime = 200f;

                bullet = new StarBulletType(6.9f, 160){{
                    radius = 18;
                    drag = 0.02f;
                    rotationSpeed = 200;
                    //swirlEffects = 2;
                    //swirlEffect = ExoFx.muonStarSwirl;
                    chargeEffect = new MultiEffect(ExoChargeFx.muonCharge);
                    realColor = Pal.heal;
                    realColor1 = ExoPal.healDark;
                    trailColor = hitColor = lightColor = lightningColor = Pal.heal;
                    pierce = pierceBuilding = false;
                    scaleLife = false;
                    hitSound = Sounds.acceleratorLaunch;
                    splashDamageRadius = 50f;
                    splashDamage = 30;
                    despawnHit = true;
                    intervalBullets = 3;
                    bulletInterval = 3;
                    intervalBullet = new BasicBulletType(10f, 5){{
                        width = height = 13;
                        shrinkY = shrinkX = 0;
                        sprite = "exogenesis-plasma";
                        hitSize = 10f;
                        lifetime = 3f;
                        lightning = 1;
                        lightningLength = 6;
                        lightningColor = Pal.heal;
                        lightningDamage = 4;
                        laserAbsorb = true;
                        fragOnHit = false;
                        pierceCap = 1;
                        pierceBuilding = true;
                        hitColor = backColor = trailColor = Pal.heal;
                        frontColor = Color.white;
                        trailWidth = 2.1f;
                        trailLength = 5;
                        hitEffect = despawnEffect = new WaveEffect(){{
                            colorFrom = colorTo = Pal.heal;
                            sizeTo = 4f;
                            strokeFrom = 4f;
                            lifetime = 10f;
                        }};
                        homingPower = 0.2f;
                        fragLifeMin = 0.85f;
                        fragRandomSpread = 60f;
                        fragBullets = 1;
                        //frag 1
                        fragBullet = new BasicBulletType(10f, 5){{
                            width = height = 9;
                            shrinkY = shrinkX = 0;
                            sprite = "exogenesis-plasma";
                            hitSize = 10f;
                            lifetime = 3.5f;
                            lightning = 1;
                            lightningLength = 5;
                            lightningColor = Pal.heal;
                            lightningDamage = 4;
                            laserAbsorb = true;
                            fragOnHit = false;
                            pierceCap = 2;
                            pierceBuilding = true;
                            hitColor = backColor = trailColor = Pal.heal;
                            frontColor = Color.white;
                            trailWidth = 2.1f;
                            trailLength = 5;
                            hitEffect = despawnEffect = new WaveEffect(){{
                                colorFrom = colorTo = Pal.heal;
                                sizeTo = 4f;
                                strokeFrom = 4f;
                                lifetime = 10f;
                            }};
                            fragLifeMin = 0.85f;
                            fragRandomSpread = 60f;
                            fragBullets = 1;
                            //frag 2
                            fragBullet = new BasicBulletType(10f, 5){{
                                width = height = 7;
                                shrinkY = shrinkX = 0;
                                sprite = "exogenesis-plasma";
                                hitSize = 10f;
                                lifetime = 3.1f;
                                lightning = 1;
                                lightningLength = 5;
                                lightningColor = Pal.heal;
                                lightningDamage = 4;
                                pierceCap = 3;
                                laserAbsorb = true;
                                hitColor = backColor = trailColor = Pal.heal;
                                frontColor = Color.white;
                                trailWidth = 2.1f;
                                trailLength = 5;
                                hitEffect = despawnEffect = new WaveEffect(){{
                                    colorFrom = colorTo = Pal.heal;
                                    sizeTo = 4f;
                                    strokeFrom = 4f;
                                    lifetime = 10f;
                                }};
                            }};
                        }};
                    }};
                    fragBullets = 8;
                    fragOnAbsorb = true;
                    fragVelocityMin = 0.35f;
                    fragVelocityMax = 1f;
                    fragLifeMin = 0.65f;
                    fragOnHit = false;
                    fragBullet = new ExoArtilleryBulletType(){{
                        hitEffect = new MultiEffect(ExoHitFx.titanExplosionFragExo, ExoHitFx.titanLightSmallExo, new WaveEffect(){{
                            lifetime = 8f;
                            strokeFrom = 1f;
                            sizeTo = 15f;
                        }});
                        sprite = "exogenesis-plasma";
                        addDamageMultiplier(
                                energy, 1
                        );
                        speed = 2.5f;
                        despawnEffect = Fx.hitBulletColor;
                        width = height = 17f;
                        lifetime = 50f;
                        splashDamageRadius = 62f;
                        splashDamage = 20f;
                        scaledSplashDamage = true;
                        backColor = hitColor = Pal.heal;
                        shrinkY = shrinkX = 0.3f;
                    }};
                    collides = true;
                    lifetime = 300;
                    despawnEffect = hitEffect = new MultiEffect(Fx.titanSmoke, Fx.colorSpark);
                }};

                shootStatus = StatusEffects.unmoving;
                shootStatusDuration = ExoChargeFx.muonCharge.lifetime;
            }});

        }};
        neutron = new UnitType("neutron"){{
            constructor = MechUnit::create;
            speed = 0.4f;
            hitSize = 30f;
            rotateSpeed = 1.65f;
            outlineRadius = 4;
            health = 20000;
            armor = 11f;
            outlineColor = Color.valueOf("50505f");
            mechStepParticles = true;
            stepShake = 0.75f;
            stepSound = Sounds.mechStepHeavy;
            stepSoundPitch = 0.9f;
            stepSoundVolume = 0.45f;
            drownTimeMultiplier = 6f;
            mechFrontSway = 1.9f;
            mechSideSway = 0.6f;

            abilities.add(new TurretShield() {{
                radius = hitSize + 12f;
                angle = 180;
                regen = 3f;
                cooldown = 60f * 10f;
                max = 10000f;
                width = 34f;
                drawWidth = 17.0f;
                whenShooting = true;
            }});
            weapons.add(
                    new Weapon("Energy-blasts"){{
                        y = 12.5f;
                        x = 13.5f;
                        shootY = 0f;
                        reload = 60;
                        shootCone = 40;
                        shake = 1f;
                        rotateSpeed = 2f;
                        shootSound = Sounds.shootToxopidShotgun;
                        shootSoundVolume = 0.6f;
                        rotate = false;

                        shoot = new ShootSpread(3, 17f);

                        bullet = new ShrapnelBulletType(){{
                            length = 60f;
                            damage = 40f;
                            status = StatusEffects.electrified;
                            statusDuration = 80;
                            width = 25f;
                            serrationLenScl = 3f;
                            serrationSpaceOffset = 60f;
                            serrationFadeOffset = 0f;
                            serrations = 3;
                            serrationWidth = 3f;
                            fromColor = Color.white;
                            toColor = Pal.heal;
                            shootEffect = smokeEffect = Fx.sparkShoot;
                        }};
                    }},
                    new Weapon("exogenesis-neutron-laser"){{
                        top = false;
                        layerOffset = -0.001f;
                        y = 0f;
                        x = 25f;
                        shootY = 11.5f;
                        reload = 53f;
                        recoil = 5f;
                        shake = 2f;
                        ejectEffect = Fx.casing4;
                        shootSound = Sounds.shootNavanax;

                        bullet = new BasicBulletType(10.5f, 95){{
                            width = height = 20;
                            sprite = "exogenesis-plasma";
                            hitSound = Sounds.shockBullet;
                            frontColor = Color.white;
                            backColor = hitColor = trailColor = Pal.heal;
                            smokeEffect = new MultiEffect(ExoFx.randLifeSparkExo, Fx.circleColorSpark, ExoShootFx.neutronShoot);
                            trailEffect = new Effect(13f, e -> {
                                color(Pal.heal);
                                for(int s : Mathf.signs){
                                    Drawf.tri(e.x, e.y, 2.5f, 56f * e.fslope(), e.rotation + 90f*s);
                                    Drawf.tri(e.x, e.y, 1.8f, 24f * e.fslope(), e.rotation + 50f*s);
                                    Drawf.tri(e.x, e.y, 1.8f, 24f * e.fslope(), e.rotation + -50f*s);
                                }
                                Draw.z(Layer.effect);
                                Draw.color(Pal.heal, e.fout());
                                Tmp.v1.trns(e.rotation, e.fin() * 20f);
                                Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 3.8f * e.fin() + 0.1f, 10, 18, e.rotation);
                                Lines.stroke(6f * e.fout());
                            });
                            hitEffect = new MultiEffect(ExoHitFx.smallerExplosionFragExo, ExoHitFx.smallerLightSmallExo);
                            pierceCap = 1;
                            pierceBuilding = true;
                            laserAbsorb = true;
                            trailRotation = true;
                            lifetime = 27f;
                            splashDamage = 25;
                            splashDamageRadius = 20;
                            shrinkY = shrinkX = 0;
                            lightning = 7;
                            lightningLength = 6;
                            lightningColor = Pal.heal;
                            lightningDamage = 11;
                            shootEffect = ExoFx.coloredHitLarge;

                            intervalBullet = new BasicBulletType(10f, 7){{
                                width = height = 7;
                                shrinkY = shrinkX = 0;
                                sprite = "exogenesis-plasma";
                                hitSize = 5f;
                                lifetime = 4f;
                                lightning = 1;
                                lightningLength = 1;
                                lightningColor = Pal.heal;
                                lightningDamage = 2;
                                laserAbsorb = true;
                                fragOnHit = false;
                                pierceCap = 5;
                                pierceBuilding = true;
                                hitColor = backColor = trailColor = Pal.heal;
                                frontColor = Color.white;
                                trailWidth = 2.1f;
                                trailLength = 5;
                                hitEffect = despawnEffect = new WaveEffect(){{
                                    colorFrom = colorTo = Pal.heal;
                                    sizeTo = 4f;
                                    strokeFrom = 4f;
                                    lifetime = 10f;
                                }};
                                homingPower = 0.2f;
                                fragLifeMin = 0.85f;
                                fragRandomSpread = 60f;
                                fragBullets = 1;
                                //frag 1
                                fragBullet = new BasicBulletType(10f, 5){{
                                    width = height = 7;
                                    shrinkY = shrinkX = 0;
                                    sprite = "exogenesis-plasma";
                                    hitSize = 5f;
                                    lifetime = 4.5f;
                                    lightning = 1;
                                    lightningLength = 2;
                                    lightningColor = Pal.heal;
                                    lightningDamage = 2;
                                    laserAbsorb = true;
                                    fragOnHit = false;
                                    pierceCap = 4;
                                    pierceBuilding = true;
                                    hitColor = backColor = trailColor = Pal.heal;
                                    frontColor = Color.white;
                                    trailWidth = 2.1f;
                                    trailLength = 5;
                                    hitEffect = despawnEffect = new WaveEffect(){{
                                        colorFrom = colorTo = Pal.heal;
                                        sizeTo = 4f;
                                        strokeFrom = 4f;
                                        lifetime = 10f;
                                    }};
                                    fragLifeMin = 0.85f;
                                    fragRandomSpread = 60f;
                                    fragBullets = 1;
                                    //frag 2
                                    fragBullet = new BasicBulletType(10f, 5){{
                                        width = height = 7;
                                        shrinkY = shrinkX = 0;
                                        sprite = "exogenesis-plasma";
                                        hitSize = 5f;
                                        lifetime = 4.7f;
                                        lightningCone = 30;
                                        lightning = 1;
                                        lightningLength = 3;
                                        lightningColor = Pal.heal;
                                        lightningDamage = 2;
                                        laserAbsorb = true;
                                        fragOnHit = false;
                                        pierceCap = 3;
                                        pierceBuilding = true;
                                        hitColor = backColor = trailColor = Pal.heal;
                                        frontColor = Color.white;
                                        trailWidth = 2.1f;
                                        trailLength = 5;
                                        hitEffect = despawnEffect = new WaveEffect(){{
                                            colorFrom = colorTo = Pal.heal;
                                            sizeTo = 4f;
                                            strokeFrom = 4f;
                                            lifetime = 10f;
                                        }};
                                        fragLifeMin = 0.85f;
                                        fragRandomSpread = 60f;
                                        fragBullets = 1;
                                        //frag 3
                                        fragBullet = new BasicBulletType(10f, 5){{
                                            width = height = 7;
                                            shrinkY = shrinkX = 0;
                                            sprite = "exogenesis-plasma";
                                            hitSize = 5f;
                                            lifetime = 5f;
                                            lightningCone = 30;
                                            lightning = 1;
                                            lightningLength = 4;
                                            lightningColor = Pal.heal;
                                            lightningDamage = 2;
                                            laserAbsorb = true;
                                            fragOnHit = false;
                                            pierceCap = 2;
                                            pierceBuilding = true;
                                            hitColor = backColor = trailColor = Pal.heal;
                                            frontColor = Color.white;
                                            trailWidth = 2.1f;
                                            trailLength = 5;
                                            hitEffect = despawnEffect = new WaveEffect(){{
                                                colorFrom = colorTo = Pal.heal;
                                                sizeTo = 4f;
                                                strokeFrom = 4f;
                                                lifetime = 10f;
                                            }};
                                            fragLifeMin = 0.85f;
                                            fragRandomSpread = 60f;
                                            fragBullets = 1;
                                            //frag 4
                                            fragBullet = new BasicBulletType(10f, 5){{
                                                width = height = 7;
                                                shrinkY = shrinkX = 0;
                                                sprite = "exogenesis-plasma";
                                                hitSize = 5f;
                                                lifetime = 5.4f;
                                                lightningCone = 30;
                                                lightning = 1;
                                                lightningLength = 5;
                                                lightningColor = Pal.heal;
                                                lightningDamage = 2;
                                                laserAbsorb = true;
                                                fragOnHit = false;
                                                pierceCap = 1;
                                                pierceBuilding = true;
                                                hitColor = backColor = trailColor = Pal.heal;
                                                frontColor = Color.white;
                                                trailWidth = 2.1f;
                                                trailLength = 5;
                                                hitEffect = despawnEffect = new WaveEffect(){{
                                                    colorFrom = colorTo = Pal.heal;
                                                    sizeTo = 4f;
                                                    strokeFrom = 4f;
                                                    lifetime = 10f;
                                                }};
                                            }};
                                        }};
                                    }};
                                }};
                            }};

                            bulletInterval = 8f;
                            intervalRandomSpread = 20f;
                            intervalBullets = 2;
                            intervalAngle = 180f;
                            intervalSpread = 300f;
                        }};
                    }}
            );
        }};
        ursa = new UnitType("ursa") {{
            constructor = LegsUnit::create;
            speed = 0.27f;
            hitSize = 37f;
            health = 37000f;
            outlineRadius = 5;
            outlineColor = Color.valueOf("50505f");
            faceTarget = true;
            armor = 10;
            shadowElevation = 0.23f;
            targetAir = false;
            allowLegStep = true;
            hovering = true;
            stepSound = Sounds.walkerStep;
            stepSoundVolume = 1.3f;
            stepSoundPitch = 0.9f;

            legPhysicsLayer = false;
            legGroupSize = 2;
            legCount = 8;
            legContinuousMove = true;
            rippleScale = 1.2f;
            stepShake = 1.5f;
            rotateSpeed = 1.3f;
            legLength = 23f;
            legBaseOffset = 21f;
            legMoveSpace = 0.7f;

            groundLayer = Layer.legUnit;
            abilities.add(new TurretShield() {{
                radius = hitSize + 32f;
                angle = 180;
                regen = 3f;
                cooldown = 60f * 10f;
                max = 10000f;
                width = 34f;
                drawWidth = 17.0f;
                whenShooting = true;
            }});
            weapons.add(new Weapon("exogenesis-ursa-weapon") {{
                shootSound = ExoSounds.jupiterShoot;
                soundPitchMin = 1f;
                shootSoundVolume = 0.8f;
                top = false;
                mirror = true;
                alternate = true;
                layerOffset = -0.001f;
                shootY = 24.75f;
                shootX = 1;
                x = 33;
                y = 0;
                reload = 80f;
                recoil = 5f;
                inaccuracy = 3f;
                shoot.shots = 3;
                shoot.shotDelay = 5f;
                bullet = new BasicBulletType(7f, 140) {{
                    width = 10f;
                    height = 28f;
                    shrinkY = shrinkX = 0;
                    sprite = "circle-bullet";
                    trailLength = 8;
                    trailWidth = 2.5f;
                    lifetime = 47f;
                    weaveMag = 0.5f;
                    weaveScale = 10;
                    shootEffect = Fx.shootBig;
                    smokeEffect = ExoFx.randLifeSparkExo;
                    hitEffect = ExoFx.empyreanStarHitSmall;
                    despawnEffect = ExoFx.blastExplosionColor;

                    suppressionRange = 40f;
                    suppressionDuration = 60f * 8f;
                    suppressionEffectChance = 50;
                    collidesTeam = true;
                    healPercent = 20;
                    bulletInterval = 5f;
                    intervalBullet = new ChainLightningBulletType() {{
                        lightningColor = hitColor = Pal.heal;
                        range = 50;
                        targetRange = 85;
                        damage = 30;
                        width = 5;
                        distanceDamageFalloff = 4;
                        chainLightning = 2;
                        segmentLength = 6;
                    }};
                    lightning = 3;
                    lightningLength = 6;
                    lightningColor = hitColor = trailColor = backColor = Pal.heal;
                    lightningDamage = 40;
                }};
            }});
            weapons.add(new Weapon("exogenesis-big-heal-gun") {{
                x = 12.0f;
                y = 17.0f;
                rotateSpeed = 3f;
                reload = 50f;
                shootSound = Sounds.shootElude;
                rotate = true;
                recoil = 3f;
                shootY = 4.0f;
                bullet = new FancyLaserBulletType() {{
                    damage = 135f;
                    sideAngle = 45f;
                    sideWidth = 1f;
                    sideLength = 50f;
                    healPercent = 10f;
                    collidesTeam = true;
                    width = 20f;
                    length = 120f;
                    hitColor = lightningColor = Pal.heal;
                    shootEffect = Fx.colorSpark;
                    colors = new Color[]{Pal.heal.cpy().a(0.4f), Pal.heal, Color.white};
                }};
            }});
            weapons.add(new Weapon("exogenesis-big-heal-gun") {{
                x = 23.5f;
                y = 9.25f;
                rotateSpeed = 3f;
                reload = 50f;
                shootSound = Sounds.shootElude;
                rotate = true;
                recoil = 3f;
                shootY = 4.0f;
                bullet = new FancyLaserBulletType() {{
                    damage = 135f;
                    sideAngle = 45f;
                    sideWidth = 1f;
                    sideLength = 50f;
                    healPercent = 10f;
                    collidesTeam = true;
                    width = 20f;
                    length = 120f;
                    hitColor = lightningColor = Pal.heal;
                    shootEffect = Fx.colorSpark;
                    colors = new Color[]{Pal.heal.cpy().a(0.4f), Pal.heal, Color.white};
                }};
            }});
        }};
//        ullr = new UnitType("ullr") {{
//            constructor = LegsUnit::create;
//            databaseTag = "titan-units";
//            speed = 0.20f;
//            hitSize = 56f;
//            health = 65000f;
//            outlineRadius = 6;
//            faceTarget = singleTarget = true;
//            armor = 15;
//            shadowElevation = 0.3f;
//            allowLegStep = hovering = true;
//            stepSound = Sounds.walkerStep;
//            stepSoundVolume = 1.5f;
//            stepSoundPitch = 0.9f;
//
//            rotateSpeed = 1.6f;
//            legSpeed = 0.6f;
//            legLength = 33;
//            legCount = 4;
//            legMoveSpace = 0.8f;
//            lockLegBase = true;
//            legContinuousMove = false;
//            legMaxLength = 36;
//            rippleScale = 6.8f;
//            legGroupSize = 1;
//            legPairOffset = 1;
//            legBaseOffset = 20;
//            legSplashDamage = 156;
//            legSplashRange = 60;
//            groundLayer = 76;
//            abilities.add(new TurretShield() {{
//                cooldown = 60f * 6f;
//                radius = 80;
//                angle = 180;
//                regen = 1;
//                rotateSpeed = 2f;
//                y = 32.75f;
//                max = 15000;
//            }});
//
//            weapons.add(new Weapon("ullr") {{
//                reload = 1000f;
//                mirror = false;
//                x = 0;
//                y = 2f;
//                shootY = 0;
//                shootStatus = StatusEffects.unmoving;
//                shootStatusDuration = 760;
//                shoot.firstShotDelay = 380;
//                shootSound = ExoSounds.funnylaserloop;
//                recoilTime = 285;
//                cooldownTime = 105;
//                continuous = true;
//                recoil = 0;
//                shake = 1f;
//                parts.addAll(
//                        // weapon parts
//                        new EffectSpawnPart() {{
//                            useProgress = true;
//                            y = 0f;
//                            effect = ExoFx.supernovaSpark;
//                            progress = PartProgress.reload;
//                            effectColor = Pal.heal;
//                            randomEffectRot = 360;
//                            effectChance = 0.5f;
//                        }},
//                        new EffectSpawnPart() {{
//                            useProgress = true;
//                            y = 0f;
//                            effect = ExoFx.ullrChargeEffect;
//                            progress = PartProgress.charge;
//                            effectColor = Pal.heal;
//                            randomEffectRot = 360;
//                            effectChance = 0.2f;
//                        }},
//                        new EffectSpawnPart() {{
//                            useProgress = true;
//                            y = 0f;
//                            effect = ExoFx.ullrChargeEffect;
//                            progress = PartProgress.charge.delay(0.95f);
//                            effectColor = Pal.heal;
//                            randomEffectRot = 360;
//                            effectChance = 0.45f;
//                        }},
//                        new EffectSpawnPart() {{
//                            useProgress = true;
//                            y = 0f;
//                            effect = ExoFx.ullrChargeEffect;
//                            progress = PartProgress.charge.delay(0.9f);
//                            effectColor = Pal.heal;
//                            randomEffectRot = 360;
//                            effectChance = 0.75f;
//                        }},
//                        new EffectSpawnPart() {{
//                            useProgress = true;
//                            y = 0f;
//                            effect = ExoFx.ullarTipHit;
//                            progress = PartProgress.recoil;
//                            effectColor = Pal.heal;
//                            randomEffectRot = 0;
//                            effectChance = 0.5f;
//                        }},
//                        new EffectSpawnPart() {{
//                            useProgress = true;
//                            y = 0f;
//                            effect = ExoFx.hitSparkHuge;
//                            progress = PartProgress.recoil;
//                            effectColor = Pal.heal;
//                            randomEffectRot = 0;
//                            effectChance = 0.1f;
//                        }},
//                        new FlarePart() {{
//                            progress = PartProgress.recoil;
//                            color1 = Pal.heal;
//                            color2 = Color.white;
//                            spinSpeed = 0.6f;
//                            radius = 0f;
//                            stroke = 5;
//                            radiusTo = 280f;
//                            layer = 109;
//                            y = 0;
//                        }},
//                        new FlarePart() {{
//                            progress = PartProgress.heat;
//                            color1 = Pal.heal;
//                            color2 = Color.white;
//                            sides = 2;
//                            rotation = 90;
//                            followRotation = true;
//                            radius = 0f;
//                            stroke = 12;
//                            radiusTo = 380f;
//                            layer = 109;
//                            y = 0;
//                        }},
//                        new ShapePart() {{
//                            progress = PartProgress.recoil;
//                            color = Color.white;
//                            circle = true;
//                            radius = 6f;
//                            radiusTo = 0f;
//                            layer = 114;
//                            y = 0f;
//                        }},
//                        new ShapePart() {{
//                            progress = PartProgress.recoil;
//                            color = Pal.heal;
//                            circle = true;
//                            radius = 10;
//                            radiusTo = 0;
//                            layer = Layer.effect;
//                            y = 0f;
//                        }}
//                );
//                bullet = new AcceleratingLaserBulletType(260f) {{
//                    lifetime = 280f;
//                    maxLength = 830f;
//                    maxRange = 830f;
//                    oscOffset = 0.3f;
//                    shootEffect = ExoFx.blastcolor;
//                    chargeEffect = new MultiEffect(ExoFx.ullrChargeBegin, ExoFx.ullrChargeEffect);
//                    width = 30f;
//                    collisionWidth = 10f;
//                    colors = new Color[]{Pal.heal.cpy().a(0.4f), Pal.heal, Color.white};
//                    pierceCap = 3;
//                    hitEffect = ExoFx.ullarTipHit;
//                    hitColor = Pal.heal;
//                }};
//            }});
//            weapons.add(new Weapon("exogenesis-energy-mount") {{
//                reload = 82f;
//                mirror = true;
//                rotate = true;
//                rotateSpeed = 1.5f;
//                x = 27;
//                y = 0;
//                shootY = 9;
//                shoot = new ShootPattern() {{
//                    shotDelay = 7f;
//                    shots = 4;
//                }};
//                shootSound = Sounds.shootElude;
//                shake = 1f;
//                bullet = new ChainLightningBulletType() {{
//                    lightningColor = Pal.heal;
//                    range = 150;
//                    targetRange = 20;
//                    damage = 90;
//                    width = 6;
//                    distanceDamageFalloff = 4;
//                    chainLightning = 5;
//                    segmentLength = 6;
//                }};
//            }});
//        }};
        artemis = new UnitType("artemis") {{
            constructor = LegsUnit::create;
            databaseTag = "titan-units";
            speed = 0.20f;
            hitSize = 56f;
            health = 65000f;
            outlineRadius = 6;
            outlineColor = Color.valueOf("50505f");
            faceTarget = singleTarget = true;
            armor = 15;
            shadowElevation = 0.3f;
            allowLegStep = hovering = true;
            stepSound = Sounds.walkerStep;
            stepSoundVolume = 1.5f;
            stepSoundPitch = 0.9f;

            rotateSpeed = 0.7f;
            legSpeed = 0.6f;
            legLength = 33;
            legCount = 10;
            legMoveSpace = 0.6f;
            lockLegBase = false;
            legContinuousMove = true;
            legMaxLength = 36;
            rippleScale = 6.8f;
            legGroupSize = 4;
            legPairOffset = 0;
            legBaseOffset = 43;
            legSplashDamage = 156;
            legSplashRange = 60;
            groundLayer = 76;

            weapons.add(new Weapon(name + "-weapon") {{
                reload = 1600f;
                mirror = false;
                x = 0;
                y = 2f;
                shootY = 0;
                shootStatus = StatusEffects.unmoving;
                shootStatusDuration = 910.0f;
                shoot.firstShotDelay = 380;
                shootSound = ExoSounds.artemisShoot;
                shootSoundVolume = 1.2f;
                chargeSound = ExoSounds.energyRecharge;
                recoilTime = 285;
                cooldownTime = 75;
                continuous = true;
                recoil = 0;
                shake = 8f;
                parts.addAll(
                        // weapon parts
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 0f;
                            effect = ExoFx.supernovaSpark;
                            progress = PartProgress.reload;
                            effectColor = Pal.heal;
                            randomEffectRot = 360;
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 0f;
                            effect = ExoFx.ullrChargeEffect;
                            progress = PartProgress.charge;
                            effectColor = Pal.heal;
                            randomEffectRot = 360;
                            effectChance = 0.2f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 0f;
                            effect = ExoFx.ullrChargeEffect;
                            progress = PartProgress.charge.delay(0.95f);
                            effectColor = Pal.heal;
                            randomEffectRot = 360;
                            effectChance = 0.45f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 0f;
                            effect = ExoFx.ullrChargeEffect;
                            progress = PartProgress.charge.delay(0.9f);
                            effectColor = Pal.heal;
                            randomEffectRot = 360;
                            effectChance = 0.75f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 0f;
                            effect = ExoFx.artemisFrontSpark;
                            progress = PartProgress.recoil;
                            randomEffectRot = 0;
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 0f;
                            effect = ExoFx.hitSparkHuge;
                            progress = PartProgress.recoil;
                            effectColor = Pal.heal;
                            randomEffectRot = 0;
                            effectChance = 0.1f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 35f;
                            width = 43;
                            height = 83;
                            effect = ExoFx.railgunSpark;
                            progress = PartProgress.recoil;
                            effectColor = Pal.heal;
                            randomEffectRot = 0;
                            effectChance = 0.5f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 0f;
                            width = 13;
                            height = 13;
                            effect = ExoFx.greenPulse;
                            progress = PartProgress.recoil;
                            effectColor = Pal.heal;
                            randomEffectRot = 0;
                            effectChance = 0.1f;
                        }},
                        //back blow
                        new EffectSpawnPart() {{
                            useProgress =  true;
                            y = 0f;
                            mirror = false;
                            progress = PartProgress.recoil;
                            effect = ExoFx.artemisBlowbackSpark;
                            rotation = 180;
                            randomEffectRot = 0f;
                            effectChance = 0.3f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = true;
                            progress = PartProgress.heat;
                            y = -29.5f;
                            x = 60;
                            rotation = -135;
                            randomEffectRot = 1;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 4;
                                length = 170;
                                lifetime = 60;
                                sizeFrom = 6.9f;
                                sizeTo = 2.1f;
                                cone = 4;
                                useRotation = true;
                                interp = Interp.pow4Out;
                                colorFrom = Pal.heal.cpy().a(0.8f);
                                colorTo = Color.valueOf("767676").cpy().a(0);
                                layer = 100.3F;
                            }};
                            effectChance = 0.7f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = true;
                            progress = PartProgress.heat;
                            y = 37.25f;
                            x = 57;
                            rotation = 315;
                            randomEffectRot = 1;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 4;
                                length = 170;
                                lifetime = 60;
                                sizeFrom = 6.9f;
                                sizeTo = 2.1f;
                                cone = 4;
                                offset = -120;
                                useRotation = true;
                                interp = Interp.pow4Out;
                                colorFrom = Pal.heal.cpy().a(0.8f);
                                colorTo = Color.valueOf("767676").cpy().a(0);
                                layer = 100.3F;
                            }};
                            effectChance = 0.7f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = false;
                            progress = PartProgress.heat;
                            y = x = 0;
                            rotation = -180;
                            randomEffectRot = 1;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 4;
                                length = 230;
                                lifetime = 80;
                                sizeFrom = 8.9f;
                                sizeTo = 4.1f;
                                cone = 8;
                                offset = -120;
                                useRotation = true;
                                interp = Interp.pow4Out;
                                colorFrom = Pal.heal.cpy().a(0.6f);
                                colorTo = Color.valueOf("767676").cpy().a(0);
                                layer = 100.3F;
                            }};
                            effectChance = 0.8f;
                        }},

                        //Ground smoke
                        new EffectSpawnPart() {{
                            useProgress = true;
                            y = 0f;
                            effect = new ParticleEffect(){{
                                particles = 15;
                                length = 260;
                                lifetime = 80;
                                sizeFrom = 12.9f;
                                sizeTo = 5;
                                sizeChangeStart = 15f;
                                layer = Layer.groundUnit -0.001f;
                                cone = 360;
                                interp = Interp.pow4Out;
                                colorFrom = Color.valueOf("767676");
                                colorTo = Color.valueOf("575757").cpy().a(0.3f);
                            }};
                            progress = PartProgress.heat;
                            effectChance = 0.8f;
                        }},
                        new FlarePart() {{
                            progress = PartProgress.recoil;
                            color1 = Pal.heal;
                            color2 = Color.white;
                            spinSpeed = 0.6f;
                            radius = 0f;
                            stroke = 5;
                            radiusTo = 280f;
                            layer = 109;
                            y = 0;
                        }},
                        new FlarePart() {{
                            progress = PartProgress.heat;
                            color1 = Pal.heal;
                            color2 = Color.white;
                            sides = 2;
                            rotation = 90;
                            followRotation = true;
                            radius = 0f;
                            stroke = 12;
                            radiusTo = 380f;
                            layer = 109;
                            y = 0;
                        }},

                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            color = Color.white;
                            circle = true;
                            radius = 4f;
                            radiusTo = 7f;
                            layer = 114;
                            y = 0f;
                        }},
                        new ShapePart() {{
                            progress = PartProgress.recoil;
                            color = Pal.heal;
                            circle = true;
                            radius = 8;
                            radiusTo = 15;
                            layer = Layer.effect;
                            y = 0f;
                        }},
                        new RegionPart("-bottom"){{
                            progress = PartProgress.charge;
                            layerOffset = -0.001f;
                            under = true;
                            mirror = false;
                            moveY = 2f;
                        }},
                        new RegionPart("-jaw-outer"){{
                            progress = PartProgress.charge.delay(0.15f);
                            moves.add(
                                    new PartMove(PartProgress.recoil, 4f, 0f, -20f),
                                    new PartMove(PartProgress.charge.delay(0.3f), 2f, 0f, 0f),
                                    new PartMove(PartProgress.charge.delay(0.4f), 0f, -2f, 0f)
                            );
                            mirror = true;
                            under = true;
                            rotation = -10;
                            moveRot = -20f;
                            moveX = 4;
                            y = 16.5f;
                            x = 53.75f;
                        }},
                        new RegionPart("-jaw-inner"){{
                            progress = PartProgress.charge;
                            moves.add(
                                    new PartMove(PartProgress.recoil, 0f, 0f, -20f),
                                    new PartMove(PartProgress.charge.delay(0.3f), 2f, 0f, 0f)
                            );
                            mirror = true;
                            under = true;
                            rotation = -10;
                            moveRot = -20f;

                            x = 33.25f;
                        }}
                );
                bullet = new AcceleratingLaserBulletType(200f) {{
                    lifetime = 450f;
                    maxLength = 830f;
                    maxRange = 830f;
                    addDamageMultiplier(
                            energy, 0.65f,
                            radiation, 0.35f
                    );
                    laserSpeed = 40;
                    knockback = 4;
                    oscOffset = 0.3f;
//                    shootEffect = new MultiEffect(
//                            new ParticleEffect(){{
//                                particles = 1;
//                                region = "exogenesis-shockwave";
//                                length = 70;
//                                lifetime = 70;
//                                sizeFrom = 60f;
//                                sizeTo = 170f;
//                                cone = 1;
//                                interp = Interp.circleOut;
//                                colorFrom = Color.white;
//                                colorTo = Pal.heal;
//                            }},
//                            new ParticleEffect(){{
//                                particles = 1;
//                                region = "exogenesis-shockwave";
//                                length = 130;
//                                lifetime = 90;
//                                sizeFrom = 50f;
//                                sizeTo = 135f;
//                                cone = 1;
//                                interp = Interp.circleOut;
//                                colorFrom = Color.white;
//                                colorTo = Pal.heal;
//                            }},
//                            new ParticleEffect(){{
//                                particles = 1;
//                                region = "exogenesis-shockwave";
//                                length = 170;
//                                lifetime = 110;
//                                sizeFrom = 40f;
//                                sizeTo = 125f;
//                                cone = 1;
//                                interp = Interp.circleOut;
//                                colorFrom = Color.white;
//                                colorTo = Pal.heal;
//                            }}
//                    );

                    chargeEffect = new MultiEffect(ExoFx.ullrChargeBegin, ExoFx.ullrChargeEffect);
                    width = 40f;
                    collisionWidth = 10f;
                    colors = new Color[]{ExoPal.healDark.cpy().a(0.4f), Pal.heal, Color.white};
                    pierceCap = 3;
                    hitEffect = ExoFx.randLifeSparkExoLong;
                    hitColor = Pal.heal;
                }};
            }});
//            weapons.add(new Weapon("exogenesis-energy-mount") {{
//                reload = 82f;
//                mirror = true;
//                rotate = true;
//                rotateSpeed = 1.5f;
//                x = 38;
//                y = 0;
//                shootY = 9;
//                shoot = new ShootPattern() {{
//                    shotDelay = 7f;
//                    shots = 4;
//                }};
//                shootSound = Sounds.shootElude;
//                shake = 1f;
//                bullet = new ChainLightningBulletType() {{
//                    lightningColor = Pal.heal;
//                    range = 150;
//                    targetRange = 20;
//                    damage = 90;
//                    width = 6;
//                    distanceDamageFalloff = 4;
//                    chainLightning = 5;
//                    segmentLength = 6;
//                }};
//            }});
        }};

        anvil = new UnitType("anvil"){{
            constructor = MechUnit::create;
            speed = 0.4f;
            hitSize = 22f;
            softShadowScl = 0.82f;
            rotateSpeed = 2.1f;
            health = 8800;
            armor = 16f;
            mechFrontSway = 1f;

            mechStepParticles = true;
            stepShake = 0.15f;
            singleTarget = true;
            drownTimeMultiplier = 1.5f;
            stepSound = Sounds.mechStep;
            stepSoundPitch = 0.9f;
            stepSoundVolume = 0.35f;

            weapons.add(
                    new Weapon(name + "-weapon"){{
                        top = false;
                        alternate = true;
                        x = 18.0f;
                        shootY = 11.5f;
                        reload = 75;
                        recoil = 5f;
                        shake = 2f;
                        ejectEffect = Fx.casing4;
                        shootSound = Sounds.shootSpectre;
                        shootSoundVolume = 0.95f;

                        bullet = new ExoBasicBulletType(8f, 280){{
                            width = 19f;
                            height = 27f;
                            addDamageMultiplier(
                                    kinetic, 1f
                            );
                            sprite = "exogenesis-armored-bullet";
                            trailColor = hitColor = backColor;
                            trailEffect = Fx.disperseTrail;
                            trailRotation = true;
                            trailChance = 0.5f;
                            lifetime = 27f;
                            shrinkX = 0.4f;
                            shrinkY = 0f;
                            pierceArmor = true;
                            shootEffect = new MultiEffect(
                                    Fx.shootBig2,
                                    Fx.circleColorSpark
                            );
                            hitEffect = new MultiEffect(
                                    Fx.flakExplosion,
                                    Fx.hitScepterSecondary
                            );
                            trailParam = 0.5f;
                            trailLength = 8;
                            trailWidth = 2.6f;
                        }};
                    }},
                    new Weapon("exogenesis-small-launcher"){{
                        reload = 75f;
                        x = 12.75f;
                        y = -1.75f;
                        mirror = false;
                        rotate = true;
                        rotateSpeed = 2;
                        inaccuracy = 3;
                        velocityRnd = 0.2f;
                        rotationLimit = 90;
                        ejectEffect = Fx.none;
                        shoot = new ShootAlternate(){{
                            shots = 10;
                            shotDelay = 1.5f;
                            spread = 4f;
                            barrels = 3;
                        }};

                        bullet = new ExoMissileBulletType(){{
                            homingPower = 0.02f;
                            addDamageMultiplier(
                                    explosive, 1f
                            );
                            speed = 8.2f;
                            damage = 18;
                            width = 3f;
                            height = 8f;
                            shrinkX = shrinkY = 0f;
                            drag = -0.003f;
                            homingRange = 50f;
                            keepVelocity = false;
                            splashDamageRadius = 15f;
                            splashDamage = 5f;
                            lifetime = 27f;
                            trailWidth = 1.3f;
                            trailLength = 3;
                            trailColor = Pal.bulletYellowBack;
                            backColor = Pal.bulletYellowBack;
                            frontColor = Pal.bulletYellow;
                            hitEffect = Fx.blastExplosion;
                            despawnEffect = Fx.blastExplosion;
                            weaveScale = 4f;
                            weaveMag = 2f;
                        }};
                        shootSound = Sounds.shootScepterSecondary;
                        rotateSpeed = 3f;
                    }}
            );
        }};
        smith = new UnitType("smith"){{
            constructor = MechUnit::create;
            speed = 0.43f;
            hitSize = 32f;
            softShadowScl = 0.7f;
            rotateSpeed = 1.65f;
            health = 30000;
            armor = 25f;
            targetAir = false;
            mechStepParticles = true;
            stepShake = 0.75f;
            drownTimeMultiplier = 1.6f;
            mechFrontSway = 1.9f;
            mechSideSway = 0.6f;
            stepSound = Sounds.mechStepHeavy;
            stepSoundPitch = 0.9f;
            stepSoundVolume = 0.45f;
            immunities.add(StatusEffects.burning);
            immunities.add(StatusEffects.melting);

            weapons.add(
                    new Weapon(name + "-weapon"){{
                        top = false;
                        x = 24.5f;
                        layerOffset = -0.001f;
                        shootY = 9.5f;
                        reload = 3f;
                        rotate = true;
                        recoil = 0;
                        rotateSpeed = 1.5f;
                        rotationLimit = 35;
                        ejectEffect = Fx.none;
                        shootSound = Sounds.shootFlame;
                        shootSoundVolume = 0.65f;
                        inaccuracy = 3f;

                        cooldownTime = 180f;

                        bullet = new FlameBulletType(){{
                            lifetime = 11.5f;
                            speed = 9.6f;
                            damage = 20.6f;
                            addDamageMultiplier(
                                    thermal, 1f
                            );
                            flameRange = 120;
                            flameLife = 35;
                            pierceCap = 4;
                            pierceBuilding = true;
                            collidesAir = true;
                            reflectable = false;
                            incendChance = 0.2f;
                            incendAmount = 1;
                            particleAmount = 8;
                            particleSizeScl = 6f;
                            particleSpread = 7f;
                            hitSize = 9f;
                            layer = Layer.bullet - 0.001f;
                            status = StatusEffects.melting;
                            smokeColors = new Color[]{Pal.darkFlame, Color.darkGray, Color.gray};
                            colors = new Color[]{Color.white, Color.valueOf("fff4ac"), Pal.lightFlame, Pal.darkFlame, Color.gray};
                        }};
                    }}
            );
        }};

        empire = new UnitType("empire") {{
            constructor = MechUnit::create;
            speed = 0.35f;
            hitSize = 49f;
            rotateSpeed = 1.5f;
            health = 68000f;
            outlineRadius = 5;
            outlineColor = Color.valueOf("50505f");
            armor = 35f;
            mechStepParticles = singleTarget = true;
            stepShake = 1f;
            canDrown = false;
            mechFrontSway = 2f;
            mechSideSway = 0.7f;
            mechStride = (4f + (hitSize - 8f) / 2.1f) / 1.25f;
            immunities.add(StatusEffects.blasted);
            abilities.add(
                    new AccumulateAccelerate() {{
                        maxMultiplier = 7f;
                    }}
            );

            weapons.add(new Weapon(name + "-weapon") {{
                top = false;
                layerOffset = -0.001f;
                x = 35.25f;
                y = 0f;
                rotate = true;
                rotationLimit = 50;
                rotateSpeed = 1.4f;

                shootY = 30.25f;
                cooldownTime = 100;
                reload = 20f;
                recoil = 1f;
                shake = 2f;
                shoot = new ShootMulti(new ShootAlternate() {{
                    spread = 1.1f;
                    barrels = 5;
                }}, new ShootPattern() {{
                    shots = 2;
                    shotDelay = 3;
                }});
                inaccuracy = 9;
                velocityRnd = 0.2f;
                ejectEffect = Fx.casing4;
                shootSound = Sounds.shootSalvo;
                bullet = new ExoBasicBulletType(25f, 80f) {{
                    lifetime = 17f;
                    addDamageMultiplier(
                            kinetic, 1f
                    );
                    hitEffect = despawnEffect = Fx.blastExplosion;
                    shootEffect = Fx.shootBig;
                    trailWidth = 1.6f;
                    trailLength = 8;
                    width = 5.5f;
                    height = 25f;
                    shrinkY = 0.01f;
                    shrinkX = 0f;
                    pierceArmor = true;
                    pierceCap = 1;
                }};
            }});
        }};
//        heimdall = new UnitType("heimdall") {{
//            constructor = MechUnit::create;
//            databaseTag = "titan-units";
//            speed = 0.25f;
//            hitSize = 49f;
//            rotateSpeed = 1.25f;
//            health = 180000f;
//            outlineRadius = 6;
//            armor = 80f;
//            mechStepParticles = true;
//            singleTarget = true;
//            stepShake = 3f;
//            canDrown = targetAir = false;
//            mechStride = (4f + (hitSize - 8f) / 2.1f) / 1.3f;
//            immunities.addAll(StatusEffects.blasted, StatusEffects.melting);
//            abilities.add(new MoveLightningAbility(10, -1, 1f, 12, 0.33f, 4, Pal.meltdownHit, "exogenesis-bash-heat") {{
//                display = false;
//                bullet = new BasicBulletType(22, 0) {{
//                    lifetime = 2;
//                    hitEffect = despawnEffect = shootEffect = smokeEffect = Fx.none;
//                    width = height = 0f;
//                    despawnShake = 4;
//                    knockback = 10;
//                    impact = true;
//                    hitShake = 7;
//                    scaledSplashDamage = true;
//                    splashDamage = 250;
//                    splashDamageRadius = 70;
//                }};
//                color = Pal.turretHeat;
//                shootSound = Sounds.none;
//            }});
//            weapons.add(new Weapon(name + "-weapon") {{
//                x = 36.5f;
//                y = 2.75f;
//                shootY = 26;
//                top = true;
//                layerOffset = -0.001f;
//                alternate = true;
//                rotate = true;
//                recoil = 6;
//                rotationLimit = 50;
//                rotateSpeed = 1f;
//                reload = 30f;
//                shootCone = 60f;
//                velocityRnd = 0.35f;
//                inaccuracy = 23;
//                ejectEffect = ExoFx.casing5;
//                shootSound = Sounds.shootFuse;
//                shoot.shots = 18;
//                bullet = new BasicBulletType(10f, 250f) {{
//                    lifetime = 18f;
//                    hitEffect = despawnEffect = Fx.blastExplosion;
//                    shootEffect = Fx.shootBig;
//                    status = StatusEffects.blasted;
//                    statusDuration = 130;
//                    trailWidth = 4f;
//                    trailLength = 8;
//                    knockback = 6;
//                    impact = true;
//                    width = 16f;
//                    height = 26f;
//                    shrinkY = 0f;
//                    shrinkX = 0f;
//                    pierceArmor = true;
//                    pierceBuilding = false;
//                    pierceCap = 1;
//                }};
//            }});
//            weapons.add(new Weapon("enginemain") {{
//                parentizeEffects = continuous = ignoreRotation = true;
//                alternate = display = rotate = false;
//                baseRotation = 180;
//                alwaysShootWhenMoving = false;
//                shootStatus = StatusEffects.unmoving;
//                shootStatusDuration = 140;
//                shootCone = 360;
//                parts.addAll(
//                        new RegionPart("-engine") {{
//                            mirror = false;
//                            layer = 109;
//                            color = Color.valueOf("000000");
//                            colorTo = Pal.meltdownHit;
//                            blending = Blending.additive;
//                            outline = false;
//                            progress = PartProgress.recoil;
//                        }}
//                );
//                x = 0;
//                y = -10;
//                shootY = 0;
//                reload = 400;
//                shootSound = Sounds.none;
//                bullet = new ContinuousFlameBulletType() {{
//                    maxRange = 150;
//                    lifetime = 130;
//                    damage = 4;
//                    width = 8.3f;
//                    layer = 110;
//                    drawFlare = collides = collidesTiles = collidesGround = collidesAir = false;
//                    recoil = -0.5f;
//                    length = 60;
//                    divisions = 20;
//                    intervalBullets = 2;
//                    intervalRandomSpread = 1;
//                    bulletInterval = 2.7f;
//                    intervalBullet = new BulletType() {{
//                        despawnHit = true;
//                        despawnEffect = Fx.none;
//                        instantDisappear = true;
//                        hitEffect = new ParticleEffect() {{
//                            particles = 1;
//                            line = true;
//                            layer = 108;
//                            length = 105f;
//                            lifetime = 25f;
//                            baseLength = 8;
//                            cone = 65;
//                            interp = Interp.circleOut;
//                            colorFrom = colorTo = Color.valueOf("ff9c5a");
//                            strokeFrom = 2.5f;
//                            lenFrom = 9;
//                            lenTo = 0f;
//                        }};
//                    }};
//                    colors = new Color[]{Color.valueOf("ec745855"), Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
//                }};
//            }});
//            weapons.add(new Weapon("engine-1") {{
//                parentizeEffects = continuous = alwaysContinuous = ignoreRotation = true;
//                alternate = display = rotate = false;
//                minShootVelocity = 0.22f;
//                alwaysShootWhenMoving = true;
//                mirror = true;
//                baseRotation = 147.7f;
//                x = -12.5f;
//                y = -8;
//                shootCone = 360;
//                shootY = 0;
//                shootSound = Sounds.none;
//                bullet = new ContinuousFlameBulletType() {{
//                    recoil = -0.1f;
//                    maxRange = 150;
//                    lifetime = 90;
//                    damage = 4;
//                    width = 6.3f;
//                    layer = Layer.effect;
//                    drawFlare = collides = collidesTiles = collidesGround = collidesAir = false;
//                    length = 30;
//                    divisions = 20;
//                    intervalBullets = 2;
//                    intervalRandomSpread = 1;
//                    bulletInterval = 2.7f;
//                    intervalBullet = new BulletType() {{
//                        despawnHit = true;
//                        despawnEffect = Fx.none;
//                        instantDisappear = true;
//                        hitEffect = new ParticleEffect() {{
//                            particles = 1;
//                            line = true;
//                            layer = 108;
//                            length = 45f;
//                            lifetime = 25f;
//                            baseLength = 8;
//                            cone = 25;
//                            interp = Interp.circleOut;
//                            colorFrom = colorTo = Color.valueOf("ff9c5a");
//                            strokeFrom = 2;
//                            lenFrom = 6;
//                            lenTo = 0f;
//                        }};
//                    }};
//                    colors = new Color[]{Color.valueOf("ec745855"), Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
//                }};
//            }});
//            weapons.add(new Weapon("engine-2") {{
//                parentizeEffects = continuous = alwaysContinuous = ignoreRotation = true;
//                alternate = display = rotate = false;
//                minShootVelocity = 0.22f;
//                alwaysShootWhenMoving = true;
//                mirror = true;
//                baseRotation = 162.7f;
//                shootStatus = StatusEffects.unmoving;
//                shootStatusDuration = 200;
//                shootCone = 360;
//                x = -19.5f;
//                y = -6.25f;
//                shootY = 0;
//                shootSound = Sounds.none;
//                bullet = new ContinuousFlameBulletType() {{
//                    maxRange = 150;
//                    lifetime = 90;
//                    recoil = -0.1f;
//                    damage = 4;
//                    width = 3.3f;
//                    layer = Layer.effect;
//                    drawFlare = collides = collidesTiles = collidesGround = collidesAir = false;
//                    length = 13;
//                    divisions = 20;
//                    intervalBullets = 2;
//                    intervalRandomSpread = 1;
//                    bulletInterval = 2.7f;
//                    intervalBullet = new BulletType() {{
//                        despawnHit = true;
//                        despawnEffect = Fx.none;
//                        instantDisappear = true;
//                        hitEffect = new ParticleEffect() {{
//                            particles = 1;
//                            line = true;
//                            layer = 108;
//                            length = 45f;
//                            lifetime = 25f;
//                            baseLength = 8;
//                            cone = 25;
//                            interp = Interp.circleOut;
//                            colorFrom = colorTo = Color.valueOf("ff9c5a");
//                            strokeFrom = 2;
//                            lenFrom = 6;
//                            lenTo = 0f;
//                        }};
//                    }};
//                    colors = new Color[]{Color.valueOf("ec745855"), Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
//                }};
//            }});
//        }};
        apophis = new UnitType("apophis") {{
            constructor = MechUnit::create;
            databaseTag = "titan-units";
            speed = 0.35f;
            rotateSpeed = 1.25f;
            health = 130000f;
            outlineRadius = 5;
            armor = 80f;
            mechStepParticles = true;
            singleTarget = true;
            stepShake = 5f;
            canDrown = targetAir = false;
            outlineColor = Color.valueOf("50505f");
            hitSize = 51f;
            mechFrontSway = 2f;
            mechSideSway = 0.7f;
            mechStride = (4f + (hitSize - 8f) / 2.1f) / 1.25f;
            immunities.add(StatusEffects.burning);
            immunities.add(StatusEffects.melting);
            immunities.add(StatusEffects.blasted);
            weapons.add(new Weapon(name + "-nuclear-weapon") {{
                x = 60.0f;
                y = 0f;
                shootY = 46;
                top = false;
                layerOffset = -0.001f;
                alternate = true;
                rotate = true;
                recoil = 0;
                rotationLimit = 60;
                rotateSpeed = 1f;
                shoot.firstShotDelay = 50;
                minWarmup = 0.8f;
                reload = 400f;
                recoilTime = 200;
                shootCone = 60f;
                ejectEffect = ExoFx.casingLarge;
                chargeSound = Sounds.chargeVela;
                shootSoundVolume = 0.7f;
                shootSound = ExoSounds.energyCannon;
                parts.addAll(
                        //steam
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = true;
                            progress = PartProgress.heat;
                            y = -13.0f;
                            x = 4;
                            rotation = -120;
                            randomEffectRot = 1;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 4;
                                length = 70;
                                lifetime = 130;
                                sizeFrom = 2.9f;
                                sizeTo = 5;
                                cone = 4;
                                offset = -120;
                                useRotation = true;
                                interp = Interp.fastSlow;
                                colorFrom = Color.valueOf("afb5bb").cpy().a(0.6f);
                                colorTo = Color.valueOf("767676").cpy().a(0);
                                layer = 100.3F;
                            }};
                            effectChance = 0.3f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = true;
                            progress = PartProgress.heat;
                            y = -13.0f;
                            x = 4;
                            randomEffectRot = 1;
                            rotation = -120;
                            effectRot = 1;
                            width = 4;
                            height = 4;
                            effect = Fx.steamCoolSmoke;
                            effectChance = 0.3f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = true;
                            progress = PartProgress.heat;
                            y = -7.5f;
                            x = 6;
                            rotation = -120;
                            randomEffectRot = 1;
                            effectRot = 1;
                            effect = new ParticleEffect(){{
                                particles = 4;
                                length = 70;
                                lifetime = 130;
                                sizeFrom = 2.9f;
                                sizeTo = 5;
                                cone = 4;
                                offset = -120;
                                useRotation = true;
                                interp = Interp.fastSlow;
                                colorFrom = Color.valueOf("767676").cpy().a(0.6f);
                                colorTo = Color.valueOf("767676").cpy().a(0);
                                layer = 100.3F;
                            }};
                            effectChance = 0.3f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = true;
                            progress = PartProgress.heat;
                            y = -7.5f;
                            x = 6;
                            randomEffectRot = 0;
                            rotation = -120;
                            effectRot = 0;
                            effect = Fx.steamCoolSmoke;
                            effectChance = 0.3f;
                        }},
                        //steam end.
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = false;
                            progress = PartProgress.heat;
                            y = 17f;
                            width = 6;
                            height = 30;
                            effectColor = Color.valueOf("ffa665");
                            effect = ExoFx.railgunSpark;
                            randomEffectRot = 0;
                            effectChance = 0.4f;
                        }},
                        new EffectSpawnPart() {{
                            useProgress = true;
                            mirror = false;
                            progress = PartProgress.charge;
                            y = 17f;
                            width = 6;
                            height = 30;
                            effectColor = Color.valueOf("ffa665");
                            effect = ExoFx.singleSparkLong;
                            randomEffectRot = 0;
                            effectChance = 0.1f;
                        }},
                        new RegionPart("-none") {{
                            mirror = false;
                            progress = PartProgress.charge.curve(Interp.fastSlow);
//                            moves.add(new PartMove(PartProgress.recoil, 0f, -35f,  0f));
                            y = 12;
                            moveY = 35;
                            children.addAll(
                                    new FlarePart(){{
                                        progress = PartProgress.charge.curve(Interp.fastSlow);
                                        color1 = Color.valueOf("ffa665");
//                                        spinSpeed = 7;
                                        radius = 0;
                                        radiusTo = 32;
                                        stroke = 4.7f;
                                    }}
//                                    new FlarePart(){{
//                                        progress = PartProgress.charge.curve(Interp.fastSlow);
//                                        color1 = Color.valueOf("ffa665");
////                                        spinSpeed = -7;
//                                        rotation = 45;
//                                        radius = 0;
//                                        radiusTo = 16;
//                                        stroke = 2.5f;
//                                    }}
                            );
                            under = true;
                        }},
                        new RegionPart("-core") {{
                            mirror = false;
                            under = true;
                        }},
                        new RegionPart("-barrel") {{
                            mirror = true;
                            under = true;
                            moves.add(new PartMove(PartProgress.warmup.curve(Interp.bounceOut), 2f, 0f,  0f));
                            x = 5;
                            y = -1;
                            moveRot = -19;
                            progress = PartProgress.recoil;
                        }}

                );
                bullet = new ExoBasicBulletType() {{
                    sprite = "large-bomb";
                    width = height = 35f;
                    maxRange = 30f;
                    addDamageMultiplier(
                            explosive, 0.65f,
                            thermal, 0.35f
                    );
                    parts.addAll(
                            new FlarePart(){{
                                progress = PartProgress.life.curve(Interp.slowFast);
                                color1 = Color.valueOf("ffa665");
                                spinSpeed = 7;
                                radius = radiusTo = 38;
                                stroke = 1.5f;
                            }},
                            new FlarePart(){{
                                progress = PartProgress.life.curve(Interp.slowFast);
                                color1 = Color.valueOf("ffa665");
                                spinSpeed = -7;
                                radius = 28;
                                radiusTo = 28;
                                stroke = 4.7f;
                            }}
                    );
                    backColor = hitColor = Color.valueOf("ffa665");
                    frontColor = Color.white;
                    mixColorTo = Color.white;
                    status = ExoStatusEffects.superBlasted;
                    shootEffect = ExoFx.colorBomb;

                    incendAmount = 50;
                    incendSpread = 60;
                    statusDuration = 300f;
                    hitSound = Sounds.explosionTitan;
                    hitShake = 14f;
                    collidesAir = false;
                    armorMultiplier = 0.5f;
                    lifetime = 50f;
                    speed = 12;
                    hitEffect = new MultiEffect(ExoFx.odinNukeStar, ExoFx.odinNukeExplosion, ExoFx.apophisNukeShockWave, Fx.massiveExplosion);
                    keepVelocity = false;
                    collidesGround = collidesTiles = true;
                    spin = 4f;
                    shrinkX = shrinkY = 0.4f;
                    scaledSplashDamage = scaleLife = true;
                    splashDamage = 1020f;
                    splashDamageRadius = 80f;
                    fragLifeMin = 0.1f;
                    fragBullets = 18;
                    fragBullet = new ArtilleryBulletType() {{
                        drag = 0.02f;
                        speed = 3.4f;
                        damage = 32;
                        hitEffect = Fx.massiveExplosion;
                        despawnEffect = Fx.scatheSlash;
                        knockback = 0.8f;
                        lifetime = 53f;
                        width = height = 18f;
                        collidesTiles = false;
                        splashDamageRadius = 40f;
                        splashDamage = 30f;
                        backColor = trailColor = hitColor = Color.valueOf("ffa665");
                        frontColor = Color.white;
                        smokeEffect = Fx.shootBigSmoke2;
                        despawnShake = 7f;
                        lightRadius = 30f;
                        lightColor = ExoPal.cronusRed;
                        lightOpacity = 0.5f;
                        trailLength = 20;
                        trailWidth = 3.5f;
                        trailEffect = Fx.none;
                    }};
                }};
            }},
            new Weapon("exogenesis-heavy-artillery"){{
                reload = 5f;
                x = 27.5f;
                y = 16.5f;
                rotate = true;
                top = false;
                layerOffset = -0.001f;
                shootY = 9;
                rotationLimit = 80;
                targetAir = false;
                velocityRnd = 0.25f;
                inaccuracy = 5;
                shoot.shots = 2;
                shoot.shotDelay = 1f;
                ejectEffect = Fx.casing1;
                bullet = new ExoBasicBulletType(12f, 30){{
                    width = 4.5f;
                    height = 35f;
                    addDamageMultiplier(
                            kinetic, 0.85f,
                            energy, 0.15f
                    );
                    collidesAir = false;
                    lifetime = 26;
                    shrinkX = 0.6f;
                    shrinkY = 0f;
                    shrinkInterp = Interp.slope;
                    backColor = Pal.surgeAmmoBack;
                    frontColor = Pal.surgeAmmoFront;
                    lightning = 2;
                    lightningLength = 6;
                    lightningColor = hitColor = Pal.surge;
                    lightningDamage = 10;
                    despawnSound = Sounds.shockBullet;
                    bulletInterval = 4f;

                    intervalBullet = new LightningBulletType(){{
                        damage = 5f;
                        lightningLength = 3;
                        lightningLengthRand = 4;
                        lightningColor = Pal.surge;
                        hitEffect = Fx.hitLancerLow;
                    }};
                    trailChance = 0.16666667f;
                    trailColor = Pal.bulletYellowBack;
                    trailRotation = true;
                    trailEffect = Fx.disperseTrail;
                    shootEffect = new MultiEffect(Fx.shootScepterSecondary, Fx.shootBigColor);
                    hitEffect = Fx.hitScepterSecondary;
                }};
                shootSound = Sounds.shootScepterSecondary;
                rotateSpeed = 3f;
            }});
        }};

        paroxysm = new UnitType("paroxysm"){{
            groundLayer = Layer.legUnit;
            constructor = LegsUnit::create;
            aiController = SuicideAI::new;

            lockLegBase = true;
            legContinuousMove = true;

            legCount = 8;
            legLength = 30f;
            legForwardScl = 2.1f;
            legMoveSpace = 1.05f;
            rippleScale = 1.2f;
            stepShake = 0.5f;
            legGroupSize = 2;
            legExtension = -6f;
            legBaseOffset = 19f;
            legStraightLength = 0.9f;
            legMaxLength = 1.2f;
            speed = 0.7f;
            hitSize = 38f;
            health = 3450;
            range = 60f;
            parts.addAll(
                    new RegionPart("-glow") {{
                        color = Pal.turretHeat;
                        colorTo = Pal.turretHeat;
                        progress = PartProgress.charge.add(-0.2f).add(p -> Mathf.sin(9f, 0.6f) * p.charge);
                        blending = Blending.additive;
                        outline = mirror = false;
                    }},
                    new EffectSpawnPart() {{
                        useProgress =  true;
                        progress = PartProgress.charge.curve(Interp.circleIn);
                        width = height = 23;
                        effectColor = Pal.sap;
                        y = 0f;
                        effect = Fx.smokeCloud;
                        randomEffectRot = 360f;
                        effectChance = 0.55f;
                    }},
                    new EffectSpawnPart() {{
                        useProgress =  true;
                        progress = PartProgress.charge.curve(Interp.circleIn);
                        width = height = 23;
                        y = 0f;
                        effectColor = Pal.sap;
                        effect = ExoFx.singleSpark;
                        randomEffectRot = 360f;
                        effectChance = 0.55f;
                    }},
                    new EffectSpawnPart() {{
                        useProgress =  true;
                        width = height = 23;
                        y = 0f;
                        progress = PartProgress.charge.curve(Interp.circleIn);
                        effectColor = Pal.heal;
                        effect = ExoFx.randLifeSparkExo;
                        randomEffectRot = 360f;
                        effectChance = 0.03f;
                    }}
            );

            weapons.add(new Weapon(){{
                shootOnDeath = true;
                targetUnderBlocks = false;
                reload = 24f;
                shootCone = 180f;
                shoot.firstShotDelay = 80;

                ejectEffect = Fx.none;
                shootSound = Sounds.explosionReactor;
                x = shootY = 0f;
                mirror = false;
                bullet = new BulletType(){{
                    collidesTiles = false;
                    collides = false;
                    hitColor = Pal.sapBulletBack;
                    shootEffect = new MultiEffect(Fx.reactorExplosion, ExoFx.odinNukeShockWave, Fx.massiveExplosion);
                    hitSound = Sounds.explosionReactor;

                    rangeOverride = 35f;
                    hitEffect = Fx.pulverize;
                    speed = 0f;
                    splashDamageRadius = 84f;
                    instantDisappear = true;
                    splashDamage = 1380f;
                    killShooter = true;
                    hittable = false;
                    collidesAir = true;
                }};
            }});
        }};
        avicularia = new UnitType("avicularia") {{
            groundLayer = Layer.legUnit;
            constructor = LegsUnit::create;
            drag = 0.1f;
            speed = 0.42f;
            hitSize = 35.5f;
            health = 52000;
            outlineRadius = 5;
            rotateSpeed = 1.3f;
            legContinuousMove = true;
            legCount = 8;
            legMoveSpace = 0.76f;
            legPairOffset = 0.7f;
            legGroupSize = 2;
            legLength = 112f;
            legExtension = -8.25f;
            legBaseOffset = 8f;
            stepShake = 2.4f;
            legLengthScl = 1f;
            rippleScale = 2f;
            legSpeed = 0.2f;

            legSplashDamage = 80f;
            legSplashRange = 40f;
            hovering = true;
            armor = 13f;
            allowLegStep = true;
            shadowElevation = 0.95f;
            weapons.add(new Weapon("exogenesis-sap-energy-gun") {{
                reload = 52f;
                mirror = true;
                rotate = true;
                rotateSpeed = 2;
                layerOffset = -0.01f;
                rotationLimit = 60;
                x = 23;
                y = 16;
                shoot = new ShootSpread() {{
                    spread = 15f;
                    shots = 3;
                }};
                shootSound = Sounds.shootPulsar;
                recoil = 3;
                shake = 1f;
                bullet = new LaserBulletType() {{
                    damage = 115f;
                    sideWidth = 0f;
                    sideLength = 0f;
                    lightningSpacing = 17f;
                    lightningDelay = 0.12f;
                    lightningDamage = 10f;
                    lightningLength = 4;
                    lightningLengthRand = 2;
                    lightningAngleRand = 15f;
                    width = 42f;
                    length = 140f;
                    hitColor = lightningColor = Pal.sapBullet;
                    shootEffect = ExoFx.colorBombSmall;
                    colors = new Color[]{Pal.sapBulletBack.cpy().a(0.4f), Pal.sapBullet, Color.white};
                }};
            }});
            weapons.add(new Weapon("exogenesis-avicularia-weapon") {{
                reload = 90f;
                mirror = true;
                x = 18;
                y = -15;
                rotationLimit = 60;
                shootSound = Sounds.shootSalvo;
                loopSoundVolume = 0.7f;
                inaccuracy = 7;
                velocityRnd = 0.85f;
                shootY = 21;
                shoot = new ShootPattern() {{
                    shots = 6;
                    shotDelay = 5f;
                }};
                recoil = 2;
                rotateSpeed = 2;
                rotate = true;
                shake = 1f;
                bullet = new PointBulletType() {{
                    smokeEffect = ExoFx.randLifeSparkCone;
                    shootEffect = Fx.shootBigColor;
                    damage = 50;
                    lifesteal = 0.15f;
                    pierceArmor = true;
                    hitSize = 4f;
                    maxRange = speed = 230;
                    lightningColor = hitColor = trailColor = Pal.sapBullet;
                    trailEffect = ExoFx.railTrailToxo;
                    trailWidth = 1f;
                    trailLength = 4;
                    despawnEffect = hitEffect =  new MultiEffect(ExoFx.empyreanStarHitMedium, ExoFx.hitMeltColor, Fx.hitBulletColor);
                }};
                /*new ContinuousFlameBulletType() {{
                    hitColor = Pal.sapBullet;
                    drawFlare = false;
                    damage = 35f;
                    lifetime = 430;
                    length = 165f;
                    hitEffect = ExoFx.hitMeltColor;
                    drawSize = 420f;
                    width = 8.6f;
                    shake = 1f;
                    largeHit = true;
                    colors = new Color[]{Pal.sapBulletBack.cpy().a(0.4f), Pal.sapBullet, Color.white};
                    despawnEffect = Fx.smokeCloud;
                    intervalBullet = new ExoLightningBulletType() {{
                        damage = 30;
                        //damageType = DamageTypes.energy;
                        collidesAir = false;
                        ammoMultiplier = 1f;
                        lightningColor = Pal.sapBullet;
                        lightningLength = 20;
                        lightningLengthRand = 28;
                    }};
                    intervalRandomSpread = 20;
                    intervalBullets = 1;
                    bulletInterval = 6f;
                    smokeEffect = Fx.none;
                    shootEffect = Fx.none;
                }};
                */
            }});
        }};
        vidar = new UnitType("vidar") {{
            constructor = LegsUnit::create;
            databaseTag = "titan-units";
            speed = 0.4f;
            drag = 0.12f;
            hitSize = 49f;
            hovering = true;
            allowLegStep = true;
            health = 78750;
            outlineRadius = 6;
            armor = 18f;
            rotateSpeed = 1.3f;
            legCount = 10;
            legGroupSize = 2;
            legMoveSpace = 0.7f;
            legPairOffset = 0.2f;
            legLength = 176f;
            legExtension = -24f;
            legBaseOffset = 9f;
            shadowElevation = 1f;
            groundLayer = Layer.legUnit + 0.02f;
            rippleScale = 3.4f;
            legSplashDamage = 130f;
            legSplashRange = 60f;
            targetAir = false;

            weapons.add(new Weapon(name + "-purple-mount") {{
                            x = 15f;
                            y = 8.75f;
                            shootY = 9.25f;
                            reload = 57f;
                            recoil = 3f;
                            rotate = true;
                            shootCone = 20f;
                            shootSound = Sounds.shootToxopidShotgun;
                            shoot = new ShootSpread(4, 14f);
                            parts.addAll(
                                    new RegionPart("-glow") {{
                                        color = Color.purple;
                                        colorTo = Color.purple;
                                        blending = Blending.additive;
                                        outline = mirror = false;
                                    }});
                            bullet = new TentacleBulletType(15) {{
                                length = 250f;
                                width = 15f;
                                segments = 14;
                                lifetime = 35;
                                fromColor = Color.white;
                                toColor = Pal.sapBullet;
                                shootEffect = Fx.blastExplosion;
                                smokeEffect = Fx.sparkShoot;
                            }};
                        }},
                    new Weapon(name + "-plasma-gunner") {{
                        x = 36.25f;
                        y = 1.25f;
                        shootY = 6.25f - 1f;
                        reload = 7f;
                        recoil = 1f;
                        rotate = true;
                        shootCone = 20f;
                        inaccuracy = 25f;
                        shoot.shots = 2;
                        shootSound = Sounds.shootMissilePlasma;

                        bullet = new MissileBulletType() {{
                            width = 10f;
                            height = 12f;
                            shrinkY = 0f;
                            speed = 3.7f;
                            damage = 15;
                            drag = -0.01f;
                            splashDamageRadius = 30f;
                            splashDamage = 55f;
                            ammoMultiplier = 5f;
                            hitEffect = Fx.blastExplosion;
                            despawnEffect = Fx.blastExplosion;
                            backColor = trailColor = Pal.sapBulletBack;
                            frontColor = lightningColor = lightColor = Pal.sapBullet;
                            trailLength = 13;
                            homingRange = 80f;
                            weaveScale = 8f;
                            weaveMag = 2f;
                            lightning = 2;
                            lightningLength = 2;
                            lightningLengthRand = 1;
                            lightningCone = 15f;

                            status = StatusEffects.blasted;
                            statusDuration = 60f;
                        }};
                    }},
                    new Weapon(name + "-laser") {{
                        x = 26.25f;
                        y = -2.25f;
                        shootY = 20.5f - 4f;
                        shootSound = Sounds.shootRipple;
                        parts.addAll(
                                new RegionPart("-cell") {{
                                    mirror = false;
                                    under = true;
                                    recoilIndex = 2;
                                    cooldownTime = 150;
                                    heatProgress = PartProgress.recoil;
                                    progress = PartProgress.recoil;
                                    moveY = -2.4f;
                                    moveX = 2.5f;
                                }}
                        );
                        rotate = true;
                        alternate = true;
                        drawCell = false;
                        rotateSpeed = 0.9f;
                        cooldownTime = 120f;
                        reload = 90f;
                        shake = 6f;
                        recoil = 8f;
                        bullet = new ArtilleryBulletType() {{
                            width = height = 30f;
                            splashDamage = 200;
                            damage = 100;
                            splashDamageRadius = 70;
                            sprite = "shell";
                            frontColor = Color.white;
                            backColor = hitColor = trailColor = Pal.sapBulletBack;
                            speed = 3;
                            collidesTiles = collides = true;
                            scaleLife = true;
                            lifetime = 120f;
                            hitEffect = despawnEffect = Fx.sapExplosion;
                            shootEffect = Fx.sapExplosion;
                            trailChance = 0.6f;
                            trailSize = 5;
                            trailLength = 10;
                            trailWidth = 5f;
                            hitShake = 10f;
                            lightRadius = 40f;
                            lightColor = Pal.sap;
                            lightOpacity = 0.6f;

                            status = StatusEffects.sapped;
                            statusDuration = 60f * 10;
                            fragLifeMin = 0.3f;
                            fragBullets = 14;
                            fragBullet = new ExoArtilleryBulletType() {{
                                hitEffect = Fx.sapExplosion;
                                knockback = 0.8f;
                                lifetime = 120f;
                                //damageType = DamageTypes.explosive;
                                damage = 30;
                                speed = 2.3f;
                                width = height = 25f;
                                collidesTiles = false;
                                splashDamageRadius = 70f;
                                splashDamage = 70f;
                                backColor = Pal.sapBulletBack;
                                frontColor = lightningColor = Pal.sapBullet;
                                lightning = 2;
                                lightningLength = 5;
                                smokeEffect = Fx.shootBigSmoke2;
                                hitShake = 5f;
                                lightRadius = 30f;
                                lightColor = Pal.sap;
                                lightOpacity = 0.5f;

                                status = StatusEffects.sapped;
                                statusDuration = 60f * 10;
                            }};
                        }};
                    }});
        }};
        anansi = new UnitType("anansi") {{
            constructor = LegsUnit::create;
            databaseTag = "titan-units";
            speed = 0.4f;
            drag = 0.12f;
            hitSize = 49f;
            hovering = true;
            allowLegStep = true;
            health = 78750;
            outlineRadius = 5;
            armor = 18f;
            rotateSpeed = 1.3f;
            legCount = 12;
            legGroupSize = 4;
            legMoveSpace = 0.5f;
            legPairOffset = 0.5f;
            legLength = 176f;
            legExtension = -12f;
            legBaseOffset = 9f;
            shadowElevation = 1f;
            groundLayer = Layer.legUnit + 0.02f;
            rippleScale = 3.4f;
            legSplashDamage = 130f;
            legSplashRange = 60f;

            abilities.add(
                    new SuppressionFieldAbility(){{
                reload = 60 * 15f;
                range = 320f;
                orbRadius = 7;
                particleSize = 4;
                y = -6.25f;
                x = 44;
                particles = 10;
            }},
            new SuppressionFieldAbility(){{
                reload = 60 * 15f;
                range = 320f;
                orbRadius = 7;
                particleSize = 4;
                x = -44;
                y = -6.25f;
                particles = 10;
            }}
            );

            weapons.addAll(
                    new Weapon("starshoot") {{
                            x = 69.0f;
                            y = 23.0f;
                            reload = 77f;
                            rotate = true;
                            rotateSpeed = 3;
                            shootCone = 60f;
                            shootSound = Sounds.shootSap;
                            shoot = new ShootPattern() {{
                                shots = 3;
                                shotDelay = 6.5f;
                            }};
                            bullet = new TentacleBulletType(15) {{
                                length = 350f;
                                width = 15f;
                                angleDrag = 0.13f;
                                angularVelocityInherit = 0.1f;
                                angleVelocity = 5f;
                                lifesteal = 0.1f;
                                segments = 23;
                                lifetime = 45;
                                fromColor = Pal.sapBullet;
                                toColor = Pal.suppress;
                                shootEffect = Fx.shootBigColor;
                                smokeEffect = ExoFx.hitEmpColorSpark;
                            }};
                        }},
                    new Weapon(name + "-plasma-weapon") {{
                        x = 38.5f;
                        y = 33.5f;
                        rotateSpeed = 1.5f;
                        reload = 35.1f;
                        shootSound = Sounds.shootScepterSecondary;
                        heatColor = Pal.suppress;
                        alternate = true;
                        rotate = true;
                        recoil = 3f;
                        shootY = 8.25f;
                        bullet = new ExoBasicBulletType(){{
                            width = height = 15f;
                            addDamageMultiplier(
                                    energy, 0.5f,
                                    radiation, 0.5f
                            );
                            sprite = "large-orb";
                            shrinkX = shrinkY = 0;
                            speed = 6.8f;
                            damage = 75;
                            scaleLife = true;
                            drag = 0.06f;
                            lifetime = 27f;
                            trailWidth = 3f;
                            trailLength = 15;
                            splashDamageRadius = 20;
                            splashDamage = 25;
                            hitEffect = despawnEffect = new MultiEffect(Fx.circleColorSpark, ExoFx.squareHitsmall);
                            shootEffect = Fx.shootBig;
                            fragRandomSpread = 0f;
                            fragSpread = 15f;
                            fragBullets = 2;
                            fragVelocityMin = 1f;
                            fragBullet = new ExoBasicBulletType(){{
                                width = height = 12f;
                                addDamageMultiplier(
                                        energy, 0.5f,
                                        radiation, 0.5f
                                );
                                sprite = "large-orb";
                                shrinkX = shrinkY = 0;
                                speed = 9.8f;
                                damage = 44;
                                lifetime = 35f;
                                trailWidth = 2f;
                                trailLength = 8;
                                hitEffect = despawnEffect = new MultiEffect(ExoFx.hitBulletColorExo, ExoFx.squareHitsmall);
                                shootEffect = Fx.shootBig;
                                pierce = true;
                                pierceCap = 1;
                                homingPower = 0.02f;
                                homingRange = 60;
                                homingDelay = 3;
                                lightning = 3;
                                lightningLength = 6;
                                frontColor = Pal.sapBullet;
                                lightningColor = trailColor = hitColor = backColor = Pal.suppress;
                                lightningDamage = 8;
                            }};
                            lightning = 3;
                            lightningLength = 6;
                            frontColor = Pal.sapBullet;
                            lightningColor = trailColor = hitColor = backColor = Pal.suppress;
                            lightningDamage = 8;
                        }};
                    }},
                    new Weapon(name + "-plasma-weapon") {{
                        x = 60.0f;
                        y = 19.5f;
                        rotateSpeed = 1.5f;
                        reload = 35.1f;
                        shootSound = Sounds.shootScepterSecondary;
                        heatColor = Pal.suppress;
                        alternate = true;
                        rotate = true;
                        recoil = 3f;
                        shootY = 8.25f;
                        bullet = new ExoBasicBulletType(){{
                            width = height = 15f;
                            addDamageMultiplier(
                                    energy, 0.5f,
                                    radiation, 0.5f
                            );
                            sprite = "large-orb";
                            shrinkX = shrinkY = 0;
                            speed = 6.8f;
                            damage = 75;
                            scaleLife = true;
                            drag = 0.06f;
                            lifetime = 55f;
                            trailWidth = 3f;
                            trailLength = 15;
                            splashDamageRadius = 20;
                            splashDamage = 25;
                            hitEffect = despawnEffect = new MultiEffect(Fx.circleColorSpark, ExoFx.squareHitsmall);
                            shootEffect = Fx.shootBig;
                            fragRandomSpread = 0f;
                            fragSpread = 15f;
                            fragBullets = 2;
                            fragVelocityMin = 1f;
                            fragBullet = new ExoBasicBulletType(){{
                                width = height = 12f;
                                addDamageMultiplier(
                                        energy, 0.5f,
                                        radiation, 0.5f
                                );
                                sprite = "large-orb";
                                shrinkX = shrinkY = 0;
                                speed = 9.8f;
                                damage = 44;
                                lifetime = 27f;
                                hitEffect = despawnEffect = new MultiEffect(ExoFx.hitBulletColorExo, ExoFx.squareHitsmall);
                                shootEffect = Fx.shootBig;
                                pierce = true;
                                pierceCap = 1;
                                trailWidth = 2f;
                                trailLength = 8;
                                homingPower = 0.02f;
                                homingRange = 60;
                                homingDelay = 3;
                                lightning = 3;
                                lightningLength = 6;
                                frontColor = Pal.sapBullet;
                                lightningColor = trailColor = hitColor = backColor = Pal.suppress;
                                lightningDamage = 8;
                            }};
                            lightning = 3;
                            lightningLength = 6;
                            frontColor = Pal.sapBullet;
                            lightningColor = trailColor = hitColor = backColor = Pal.suppress;
                            lightningDamage = 8;
                        }};
                    }},
                    new Weapon(name + "-plasma-weapon") {{
                        x = 73.75f;
                        y = -4.5f;
                        rotateSpeed = 1.5f;
                        reload = 35.1f;
                        shootSound = Sounds.shootScepterSecondary;
                        heatColor = Pal.suppress;
                        alternate = true;
                        rotate = true;
                        recoil = 3f;
                        shootY = 8.25f;
                        bullet = new ExoBasicBulletType(){{
                            width = height = 15f;
                            addDamageMultiplier(
                                    energy, 0.5f,
                                    radiation, 0.5f
                            );
                            sprite = "large-orb";
                            shrinkX = shrinkY = 0;
                            speed = 6.8f;
                            damage = 75;
                            scaleLife = true;
                            drag = 0.06f;
                            lifetime = 55f;
                            trailWidth = 3f;
                            trailLength = 15;
                            splashDamageRadius = 20;
                            splashDamage = 25;
                            hitEffect = despawnEffect = new MultiEffect(Fx.circleColorSpark, ExoFx.squareHitsmall);
                            shootEffect = Fx.shootBig;
                            fragRandomSpread = 0f;
                            fragSpread = 15f;
                            fragBullets = 2;
                            fragVelocityMin = 1f;
                            fragBullet = new ExoBasicBulletType(){{
                                width = height = 12f;
                                addDamageMultiplier(
                                        energy, 0.5f,
                                        radiation, 0.5f
                                );
                                sprite = "large-orb";
                                shrinkX = shrinkY = 0;
                                speed = 9.8f;
                                damage = 44;
                                lifetime = 27f;
                                hitEffect = despawnEffect = new MultiEffect(ExoFx.hitBulletColorExo, ExoFx.squareHitsmall);
                                shootEffect = Fx.shootBig;
                                pierce = true;
                                pierceCap = 1;
                                trailWidth = 2f;
                                trailLength = 8;
                                homingPower = 0.02f;
                                homingRange = 60;
                                homingDelay = 3;
                                lightning = 3;
                                lightningLength = 6;
                                frontColor = Pal.sapBullet;
                                lightningColor = trailColor = hitColor = backColor = Pal.suppress;
                                lightningDamage = 8;
                            }};
                            lightning = 3;
                            lightningLength = 6;
                            frontColor = Pal.sapBullet;
                            lightningColor = trailColor = hitColor = backColor = Pal.suppress;
                            lightningDamage = 8;
                        }};
                    }}
//                    new Weapon("Anansi-weapons") {{
//                        x = 44.75f;
//                        y = 6.25f;
//                        shootY = 0f;
//                        reload = 100f;
//                        recoil = 0f;
//                        rotate = true;
//                        shootCone = 20f;
//                        shootSound = Sounds.shootCollaris;
//
//                        bullet = new ExoBasicBulletType() {{
//                            width = 28f;
//                            height = 28f;
//                            sprite = "exogenesis-energy-swirl";
//                            suppressionRange = 60;
//                            suppressionDuration = 70;
//                            spin = 7;
//                            pierce = true;
//                            pierceBuilding = false;
//                            shrinkY = 0f;
//                            speed = 6.7f;
//                            lifetime = 45;
//                            damage = 105;
//                            drag = -0.01f;
//                            hitEffect = Fx.blastExplosion;
//                            despawnEffect = Fx.blastExplosion;
//                            backColor = trailColor = Pal.suppress;
//                            frontColor = lightningColor = lightColor = Color.valueOf("b687ff");
//                            homingRange = 80f;
//                            weaveScale = 8f;
//                            weaveMag = 2f;
//                            lightning = 2;
//                            lightningLength = 2;
//                            lightningLengthRand = 1;
//                            lightningCone = 15f;
//
//                            status = StatusEffects.sapped;
//                            statusDuration = 60f;
//                        }};
//                    }}
        );
        }};

        twilight = new UnitType("twilight") {{
            constructor = UnitEntity::create;
            shadowElevation = 1.3f;
            health = 54000f;
            outlineRadius = 5;
            outlineColor = Color.valueOf("50505f");
            armor = 17f;
            speed = 0.65f;
            accel = 0.04f;
            drag = 0.04f;
            flying = true;
            hitSize = 80f;
            rotateSpeed = 1;
            engineOffset = 38.25f;
            engineSize = 5.75f;
            faceTarget = true;
            lowAltitude = true;
            weapons.add(new Weapon("exogenesis-twilight-mount") {{
                            reload = 10f;
                            mirror = true;
                            alternate = false;
                            rotate = true;
                            rotationLimit = 90;
                            layerOffset = 1;
                            rotateSpeed = 2.5f;
                            x = 24;
                            y = 1;
                            shootY = 13;
                            inaccuracy = 2;
                            shoot = new ShootMulti(new ShootAlternate() {{
                                spread = 4f;
                            }}, new ShootPattern() {{
                                shots = 2;
                                shotDelay = 2f;
                            }});
                            shootSound = Sounds.shootReign;
                            recoil = 4;
                            shake = 1f;
                            bullet = new BasicBulletType(9f, 90) {{
                                width = 11f;
                                height = 20f;
                                lifetime = 42f;
                                shootEffect = Fx.shootBig;
                                hitEffect = Fx.blastExplosion;
                                despawnHit = true;
                                trailLength = 6;
                                trailWidth = 2f;
                                lightning = 2;
                                lightningLength = 6;
                                lightningColor = Pal.surge;
                                lightningDamage = 20;
                            }};
                        }},
                    new Weapon("exogenesis-small-assualt-weapon") {{
                        x = 9.75f;
                        y = 24.5f;
                        rotateSpeed = 3f;
                        reload = 80f;
                        shootSound = Sounds.shootLancer;
                        rotate = true;
                        recoil = 3f;
                        shootY = 7.25f;
                        bullet = new LaserBulletType() {{
                            damage = 115f;
                            sideAngle = -90f;
                            sideWidth = 1.5f;
                            sideLength = 30f;
                            width = 16f;
                            length = 140f;
                            hitColor = lightningColor = Color.valueOf("ff9c5a");
                            shootEffect = ExoFx.colorBombSmall;
                            colors = new Color[]{Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
                        }};
                    }},
                    new Weapon("exogenesis-small-assualt-weapon") {{
                        x = 16.75f;
                        y = 8.25f;
                        rotateSpeed = 3f;
                        reload = 80f;
                        shootSound = Sounds.shootLancer;
                        rotate = true;
                        recoil = 3f;
                        shootY = 7.25f;
                        bullet = new LaserBulletType() {{
                            damage = 115f;
                            sideAngle = -90f;
                            sideWidth = 1.5f;
                            sideLength = 30f;
                            width = 16f;
                            length = 140f;
                            hitColor = lightningColor = Color.valueOf("ff9c5a");
                            shootEffect = ExoFx.colorBombSmall;
                            colors = new Color[]{Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
                        }};
                    }},
                    new Weapon("exogenesis-small-assualt-weapon") {{
                        x = 12.0f;
                        y = -16.25f;
                        rotateSpeed = 3f;
                        reload = 80f;
                        shootSound = Sounds.shootLancer;
                        rotate = true;
                        recoil = 3f;
                        shootY = 7.25f;
                        bullet = new LaserBulletType() {{
                            damage = 115f;
                            sideAngle = -90f;
                            sideWidth = 1.5f;
                            sideLength = 30f;
                            width = 16f;
                            length = 140f;
                            hitColor = lightningColor = Color.valueOf("ff9c5a");
                            shootEffect = ExoFx.colorBombSmall;
                            colors = new Color[]{Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
                        }};
                    }});
        }};
        odin = new UnitType("odin") {{
            constructor = UnitEntity::create;
            databaseTag = "titan-units";
            shadowElevation = 3.8f;
            health = 74000f;
            outlineRadius = 6;
            outlineColor = Color.valueOf("50505f");
            armor = 26f;
            speed = 3.35f;
            accel = 0.011f;
            drag = 0.01f;

            autoDropBombs = true;
            targetAir = false;
            flying = true;
            rotateSpeed = 1.3f;
            hitSize = 100f;

            engineSize = 0f;
            targetFlags = new BlockFlag[]{BlockFlag.reactor, BlockFlag.generator, null};
            circleTarget = true;
            faceTarget = false;
            lowAltitude = false;

            immunities.add(StatusEffects.burning);
            immunities.add(ExoStatusEffects.superBlasted);
            immunities.add(StatusEffects.melting);

            weapons.add(new Weapon("odin-Nuke") {{
                x = y = 0f;
                mirror = false;
                reload = 125f;
                minShootVelocity = 0.75f;
                soundPitchMin = 1f;
                shootSound = Sounds.shootQuad;
                bullet = new BasicBulletType(0, 1) {{
                    sprite = "large-bomb";
                    width = height = 65f;
                    maxRange = 30f;
                    ignoreRotation = true;

                    backColor = hitColor = Color.valueOf("ffa665");
                    frontColor = Color.white;
                    mixColorTo = Color.white;
                    status = ExoStatusEffects.superBlasted;
                    statusDuration = 300f;
                    hitSound = Sounds.explosionArtillery;
                    shootCone = 180f;
                    ejectEffect = Fx.none;
                    hitShake = 24f;
                    collidesAir = false;
                    lifetime = 130f;

                    hitEffect = new MultiEffect(ExoFx.odinNukeStar, ExoFx.odinNukeExplosion, ExoFx.odinNukeShockWave, Fx.massiveExplosion);
                    keepVelocity = false;
                    spin = 2f;
                    shrinkX = shrinkY = 0.7f;
                    speed = 0f;
                    collides = false;
                    scaledSplashDamage = true;
                    splashDamage = 2420f;
                    splashDamageRadius = 120f;
                    fragLifeMin = 0.1f;
                    fragBullets = 18;
                    fragBullet = new ArtilleryBulletType() {{
                        drag = 0.02f;
                        speed = 3.4f;
                        damage = 32;
                        hitEffect = Fx.massiveExplosion;
                        despawnEffect = Fx.scatheSlash;
                        knockback = 0.8f;
                        lifetime = 53f;
                        width = height = 18f;
                        collidesTiles = false;
                        splashDamageRadius = 40f;
                        splashDamage = 80f;
                        backColor = trailColor = hitColor = Color.valueOf("ffa665");
                        frontColor = Color.white;
                        smokeEffect = Fx.shootBigSmoke2;
                        despawnShake = 7f;
                        lightRadius = 30f;
                        lightColor = ExoPal.cronusRed;
                        lightOpacity = 0.5f;
                        trailLength = 20;
                        trailWidth = 3.5f;
                        trailEffect = Fx.none;
                    }};
                }};
            }});
            weapons.add(new Weapon("odin-carpet-bombs") {{
                minShootVelocity = 0.75f;
                y = -13f;
                shootY = 0f;
                reload = 132f;
                shootCone = 180f;
                ejectEffect = Fx.none;
                inaccuracy = 15f;
                xRand = 50;
                shoot = new ShootPattern() {{
                    shots = 60;
                    shotDelay = 2;
                }};
                ignoreRotation = true;
                shootSound = Sounds.shootRetusa;
                bullet = new BombBulletType(77f, 45f) {{
                    width = 15f;
                    height = 18f;
                    sprite = "shell";
                    hitEffect = Fx.massiveExplosion;
                    shootEffect = Fx.none;
                    smokeEffect = Fx.none;
                    incendChance = 0.5f;
                    incendAmount = 10;
                    incendSpread = 6;
                    trailLength = 5;
                    trailWidth = 2f;

                    status = StatusEffects.blasted;
                    statusDuration = 60f;
                }};
            }});
            //engines
            weapons.add(new Weapon("engine-main") {{
                alwaysContinuous = parentizeEffects = continuous = alwaysShooting = true;
                display = rotate = mirror = false;
                baseRotation = 180;
                x = 0;
                y = -36;
                shootY = 0;
                shootSound = Sounds.none;
                parts.addAll(
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.recoil;
                            effect = new ParticleEffect() {{
                                particles = 1;
                                line = true;
                                layer = 108;
                                length = 45f;
                                lifetime = 31f;
                                baseLength = 8;
                                cone = 50;
                                interp = Interp.circleOut;
                                colorFrom = colorTo = Pal.meltdownHit;
                                strokeFrom = 2;
                                lenFrom = 10;
                                lenTo = 0f;
                            }};
                            randomEffectRot = 5f;
                            effectChance = 0.8f;
                        }});
                bullet = new ContinuousFlameBulletType() {{
                    damage = width = 9f;
                    layer = Layer.effect;
                    drawFlare = collides = collidesGround = collidesAir = false;
                    length = 16;
                    divisions = 20;
                    intervalBullets = 2;
                    intervalRandomSpread = 1;
                    bulletInterval = 2.7f;
                    colors = new Color[]{Color.valueOf("ec745855"), Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
                }};
            }});
            weapons.add(new Weapon("engines-secondary") {{
                alwaysContinuous = parentizeEffects = continuous = alwaysShooting = true;
                display = rotate = false;
                mirror = true;
                alternate = false;
                baseRotation = 180;
                x = 25;
                y = -29;
                shootY = 0;
                shootSound = Sounds.none;
                parts.addAll(
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.recoil;
                            effect = new ParticleEffect() {{
                                particles = 1;
                                line = true;
                                layer = 108;
                                length = 45f;
                                lifetime = 31f;
                                baseLength = 8;
                                cone = 10;
                                interp = Interp.circleOut;
                                colorFrom = colorTo = Pal.meltdownHit;
                                strokeFrom = 2;
                                lenFrom = 5;
                                lenTo = 0f;
                            }};
                            randomEffectRot = 5f;
                            effectChance = 0.8f;
                        }});
                bullet = new ContinuousFlameBulletType() {{
                    damage = width = 4f;
                    layer = Layer.effect;
                    drawFlare = collides = collidesAir = collidesGround = false;
                    length = 10;
                    divisions = 20;
                    colors = new Color[]{Color.valueOf("ec745855"), Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
                }};
            }});
            weapons.add(new Weapon("engines-tertiary") {{
                alwaysContinuous = parentizeEffects = continuous = alwaysShooting = true;
                display = rotate = false;
                mirror = true;
                alternate = false;
                baseRotation = -135;
                x = 38;
                y = -18;
                shootY = 0;
                shootSound = Sounds.none;
                parts.addAll(
                        new EffectSpawnPart() {{
                            useProgress = true;
                            progress = PartProgress.recoil;
                            effect = new ParticleEffect() {{
                                particles = 1;
                                line = true;
                                layer = 108;
                                length = 45f;
                                lifetime = 31f;
                                baseLength = 8;
                                cone = 10;
                                interp = Interp.circleOut;
                                colorFrom = colorTo = Pal.meltdownHit;
                                strokeFrom = 2;
                                lenFrom = 5;
                                lenTo = 0f;
                            }};
                            effectRot = -90f;
                            effectChance = 0.8f;
                        }});
                bullet = new ContinuousFlameBulletType() {{
                    damage = width = 4f;
                    layer = Layer.effect;
                    drawFlare = collides = collidesAir = collidesGround = false;
                    length = 8;
                    divisions = 20;
                    colors = new Color[]{Color.valueOf("ec745855"), Color.valueOf("ec7458aa"), Color.valueOf("ff9c5a"), Color.white};
                }};
            }});
        }};

        pantagruel = new UnitType("pantagruel"){{
            constructor = UnitEntity::create;
            outlineRadius = 5;
            outlineColor = Color.valueOf("50505f");
            shadowElevation = 3;
            armor = 19f;
            health = 56000;
            speed = 0.93f;
            rotateSpeed = 0.9f;
            accel = 0.04f;
            drag = 0.018f;
            flying = true;
            engineOffset = 41.25f;
            engineSize = 7.8f;
            engineColor = Pal.heal;
            faceTarget = false;
            hitSize = 66f;
            buildSpeed = 4.5f;
            drawShields = false;
            lowAltitude = true;
            buildBeamOffset = 4;
            parts.addAll(
                    new RegionPart("-madible-energy-tanks"){{
                        moves.add(new PartMove(PartProgress.recoil.curve(Interp.bounceIn), -5, 5, 0));
                        moves.add(new PartMove(PartProgress.recoil.curve(Interp.bounceIn), 0, -6, 0));
                        mirror = true;
                        progress = PartProgress.charge.curve(Interp.circleIn);
                        moveX = -6;
                        x = -18;
                        y = -24;
                        layerOffset = -0.0001f;
                        heatProgress = PartProgress.recoil.curve(Interp.bounceIn).shorten(0.8f);
                        heatProgress = PartProgress.charge.curve(Interp.circleIn);
                    }},
                    new RegionPart("-madible"){{
                        moves.add(new PartMove(PartProgress.recoil.curve(Interp.bounceIn), -6, 0, 0));
                        progress = PartProgress.charge.curve(Interp.circleIn);
                        moveX = -6;
                        x = -18;
                        y = -24;
                        mirror = true;
                        under = true;
                        layerOffset = -0.0001f;
                    }},
                    new RegionPart("-lines"){{
                        progress = PartProgress.charge.add(-0.2f).add(p -> Mathf.sin(9f, 0.2f) * p.charge);
                        color = Color.valueOf("000000");
                        colorTo = Pal.heal;
                        mirror = true;
                        layerOffset = Layer.effect;
                    }},
                    new RegionPart("-arrows"){{
                        progress = PartProgress.charge.add(-0.2f).add(p -> Mathf.sin(9f, 0.2f) * p.charge);
                        color = Color.valueOf("000000");
                        colorTo = Pal.heal;
                        mirror = false;
                        layerOffset = Layer.effect;
                    }},

                    new EffectSpawnPart() {{
                        useProgress =  false;
                        y = 38f;
                        effectColor = Pal.heal;
                        effect = ExoFx.randLifeSparkExo1;
                        randomEffectRot = 360f;
                        effectChance = 0.085f;
                    }},
                    new EffectSpawnPart() {{
                        useProgress =  false;
                        y = 38f;
                        progress = PartProgress.charge.curve(Interp.circleIn);
                        effectColor = Pal.heal;
                        effect = ExoFx.randLifeSparkExo;
                        randomEffectRot = 360f;
                        effectChance = 0.03f;
                    }}
            );
            abilities.add(new EnergyFieldAbility(40f, 65f, 0f){{
                statusDuration = 60f * 6f;
                y = 38;
                effectRadius = 3f;
                sectorRad = 0f;
                maxTargets = 0;
                healPercent = 1.5f;
                sameTypeHealMult = 0.15f;
            }});
            weapons.add(new Weapon("launch") {{
                reload = 220f;
                mirror = false;
                x = 0;
                y = 38;
                shoot.firstShotDelay = 100;
                shootStatusDuration = 110;
                chargeSound = Sounds.chargeVela;
                shootStatus = StatusEffects.unmoving;
                shootSound = Sounds.shootMalign;
                showStatSprite = false;
                recoil = 0;
                shake = 1f;
                bullet = new ExoBasicBulletType(30.5f, 185){{
                    width = height = 50;
                    recoil = 0.5f;
                    sprite = "exogenesis-plasma";
                    scaleLife = false;
                    chargeEffect = ExoFx.pentaCharge;
                    //damageType = kinetic;
                    hitSound = Sounds.explosionArtillery;
                    frontColor = Color.white;
                    backColor = hitColor = trailColor = Pal.heal;
                    trailEffect = new Effect(13f, e -> {
                        color(Pal.heal);
                        for(int s : Mathf.signs){
                            Drawf.tri(e.x, e.y, 2.5f, 56f * e.fslope(), e.rotation + 90f*s);
                            Drawf.tri(e.x, e.y, 1.8f, 24f * e.fslope(), e.rotation + 50f*s);
                            Drawf.tri(e.x, e.y, 1.8f, 24f * e.fslope(), e.rotation + -50f*s);
                        }
                            Draw.z(Layer.effect);
                            Draw.color(Pal.heal, e.fout());
                            Tmp.v1.trns(e.rotation, e.fin() * 20f);
                            Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 3.8f * e.fin() + 0.1f, 10, 18, e.rotation);
                            Lines.stroke(6f * e.fout());
                    });
                    hitSize = 20;
                    pierce = true;
                    pierceBuilding = true;
                    trailRotation = true;
                    trailInterval = 3f;
                    lifetime = 165f;
                    splashDamage = 100;
                    splashDamageRadius = 20;
                    shrinkY = shrinkX = 0;
                    lightning = 7;
                    lightningLength = 9;
                    lightningColor = Pal.heal;
                    lightningDamage = 11;
                    shootEffect = Fx.lightningShoot;
                }};
            }});
            weapons.add(new PointDefenseWeapon("point-defense"){{
                mirror = false;
                x = 0f;
                y = 38f;
                reload = 6f;
                targetInterval = 6f;
                targetSwitchInterval = 8f;

                bullet = new BulletType(){{
                    shootEffect = Fx.sparkShoot;
                    hitEffect = Fx.shootHeal;
                    maxRange = 250f;
                    damage = 50f;
                }};
            }});
        }};
        helios = new UnitType("helios"){{
            constructor = UnitEntity::create;
            databaseTag = "titan-units";
            outlineRadius = 5;
            outlineColor = Color.valueOf("50505f");
            shadowElevation = 10;
            armor = 0f;
            targetable = false;
            physics = false;
            targetAir = false;
            health = 106000;
            speed = 0.63f;
            rotateSpeed = 0.9f;
            accel = 0.04f;
            drag = 0.04f;
            wobble = false;
            deathShake = 10f;
            crashDamageMultiplier = 30;
            targetUnderBlocks = false;
            rotateMoveFirst = false;
            omniMovement = true;
            flying = true;
            engineSize = 0f;
            engineColor = Pal.heal;
            faceTarget = false;
            hitSize = 66f;
            buildSpeed = 4.5f;
            drawShields = false;
            lowAltitude = false;
            buildBeamOffset = 0;
            parts.addAll(
                    new RegionPart("-body3"){{
                        mirror = false;
                        moveRot = 360;
                        under = true;
                        heatColor = Color.valueOf("98ffa990");
                        progress = PartProgress.time.loop(430f);
                        outlineLayerOffset = 0.02f;
                        layer = Layer.flyingUnit -0.04f;
                    }},
                    new RegionPart("-body2"){{
                        mirror = false;
                        moveRot = -360;
                        under = true;
                        heatColor = Color.valueOf("98ffa990");
                        progress = PartProgress.time.loop(380f);
                        outlineLayerOffset = 0.02f;
                        layer = Layer.flyingUnit -0.03f;
                    }},
                    new RegionPart("-body2"){{
                        mirror = false;
                        moveRot = 360;
                        under = true;
                        heatColor = Color.valueOf("98ffa990");
                        progress = PartProgress.time.loop(380f);
                        outlineLayerOffset = 0.02f;
                        layer = Layer.flyingUnit -0.03f;
                    }},
                    new RegionPart("-entena"){{
                        mirror = false;
                        moveRot = 360;
                        under = true;
                        color = heatColor = Pal.heal;
                        colorTo = Color.valueOf("000000");
                        heatProgress = PartProgress.time.add(-0.2f).add(p -> Mathf.sin(5f, 0.8f)).loop(200);
                        outlineLayerOffset = 0.01f;
                        layer = Layer.flyingUnit -0.02f;
                        progress = PartProgress.time.loop(420f);
                    }},
                    new RegionPart("-rotator"){{
                        mirror = false;
                        moveRot = -360;
                        under = true;
                        heatColor = Color.valueOf("98ffa990");
                        outlineLayerOffset = 0.01f;
                        layer = Layer.flyingUnit -0.02f;
                        progress = PartProgress.time.loop(350f);
                    }}

            );
            weapons.add(new Weapon("exogenesis-helios-orbital-weapon") {{
                top = false;
                x = 0f;
                y = 0f;
                rotate = true;
                mirror = false;
                rotateSpeed = 0.8f;
                shootY = 0f;
                shootStatus = ExoStatusEffects.searing;
                shootStatusDuration = 2;
                shake = 2f;
                reload = 170;
                continuous = true;
                alwaysContinuous = true;
                aimChangeSpeed = 0.8f;
                shootSound = Sounds.beamLustre;
                parts.addAll(
                        new RegionPart("-bit1"){{
                            mirror = true;
                            moveRot = -360;
                            rotation = 90;
                            under = false;
                            progress = PartProgress.time.loop(100f);
                            layer = Layer.flyingUnit -1;

                        }},
                        new RegionPart("-bit1"){{
                            mirror = true;
                            moveRot = 360;
                            under = false;
                            progress = PartProgress.time.loop(100f);
                            layer = Layer.flyingUnit -1;

                        }}
                );
                bullet = new ExoPointLaserBulletType(){{
                    hitColor = trailColor = Pal.heal;
                    color = Pal.heal;
                    laserSize = 3;
                    lifetime = 95;
                    maxRange = 200f;
                    splashDamageRadius = 80;
                    splashDamage = 10;
                    beamEffectInterval = 3;
                    beamEffect = new MultiEffect(
                            new ParticleEffect(){{
                                particles = 2;
                                length = 76;
                                lifetime = 90;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                layer = 99;
                                sizeFrom = 9;
                                sizeTo = 1;
                                colorFrom = Pal.gray;
                                colorTo = Pal.gray.cpy().a(0.4f);
                            }},
                            new ParticleEffect(){{
                                particles = 3;
                                length = 90;
                                lifetime = 70;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                sizeFrom = 6;
                                sizeTo = 1;
                                layer = 99;
                                colorFrom = Pal.lightishGray;
                                colorTo = Pal.gray.cpy().a(0.4f);
                            }},
                            new ParticleEffect(){{
                                particles = 3;
                                length = 84;
                                lifetime = 67;
                                interp = Interp.circleOut;
                                sizeInterp = Interp.pow5In;
                                layer = 99;
                                sizeFrom = 7;
                                sizeTo = 1;
                                colorFrom = Pal.lightishGray;
                                colorTo = Pal.gray.cpy().a(0.4f);
                            }},
                            ExoFx.randLifeSparkCone,
                            //other
                            new ParticleEffect(){{
                                particles = 5;
                                length = 90;
                                lifetime = 62;
                                interp = Interp.circleOut;
                                sizeFrom = 4;
                                sizeTo = 0.5f;
                                lightColor = Pal.heal;
                                colorFrom = Color.white;
                                colorTo = Pal.heal;
                            }}
                    );
                    incendChance = 0.5f;
                    incendAmount = 10;
                    incendSpread = 6;
                    shake = 1.7f;
                    oscMag = 0.1f;
                    trailWidth = 5;
                    trailLength = 8;
                    hitSize = 15;
                    intervalBullets = 1;
                    bulletInterval = 1;
                    intervalBullet = new LightningBulletType(){{
                        lightningColor = hitColor = Pal.heal;
                        fragBullets = 1;

                        fragBullet = new LightningBulletType(){{
                            lightningColor = hitColor = Pal.heal;
                            damage = 10f;
                            lightningLength = 7;
                            lightningLengthRand = 25;
                        }};
                        damage = 14f;
                        lightningLength = 7;
                        lightningLengthRand = 17;
                    }};

                    buildingDamageMultiplier = 2.5f;
                    damage = 55;
                    hitEffect = ExoFx.randLifeSparkExo1;
                    smokeEffect = Fx.colorSparkBig;
                }};
            }});
            /*
            weapons.add(new Weapon("exogenesis-helios-orbital-weapon") {{
                top = false;
                y = 0f;
                x = 0f;
                rotateSpeed = 90;
                shootCone = 360;
                ignoreRotation = true;
                useAttackRange = false;
                rotate = true;
                mirror = false;
                shootY = 0;
                reload = 400f;
                ejectEffect = Fx.none;
                recoil = 0f;
                shootSound = Sounds.plasmaboom;
                shoot.firstShotDelay = 160;
                shootStatusDuration = 170;
                chargeSound = Sounds.lasercharge;
                shootStatus = StatusEffects.unmoving;
                parts.addAll(
                        new RegionPart("-bit1"){{
                            mirror = true;
                            moveRot = -360;
                            rotation = -90;
                            under = false;
                            children.add(
                                    new RegionPart("-glow") {{
                                        mirror = true;
                                        color = colorTo = Pal.heal;
                                        blending = Blending.additive;
                                        outline = false;
                                        PartProgress.warmup.add(-0.2f).add(p -> Mathf.sin(9f, 0.2f) * p.warmup);
                                    }});
                            moves.add(new PartMove(PartProgress.recoil.curve(Interp.bounceIn), 4, 0, 0));
                            progress = PartProgress.charge.curve(Interp.circleOut);
                            layer = Layer.flyingUnit -1;

                        }},
                        new RegionPart("-bit1"){{
                            mirror = true;
                            moveRot = -360;
                            under = false;
                            children.add(
                                    new RegionPart("-glow") {{
                                        mirror = true;
                                        color = colorTo = Pal.heal;
                                        blending = Blending.additive;
                                        outline = false;
                                        PartProgress.warmup.add(-0.2f).add(p -> Mathf.sin(9f, 0.2f) * p.warmup);
                                    }});
                            moves.add(new PartMove(PartProgress.recoil.curve(Interp.bounceIn), 0, 4, 0));
                            progress = PartProgress.charge;
                            layer = Layer.flyingUnit -1;

                        }}
                );
                bullet = new PointBulletType() {{
                    smokeEffect = ExoFx.empyreanStarHitLarge;
                    shootEffect = Fx.shootBigColor;
                    chargeEffect = ExoChargeFx.OrbitalCharge;
                    damage = 100;
                    hitSize = 4f;
                    range = 400;
                    speed = 400;
                    collidesAir = false;
                    splashDamageRadius = 150;
                    splashDamage = 60;
                    buildingDamageMultiplier = 5;
                    hitShake = 20;
                    hitSound = ExoSounds.coolplasmaboom;
                    scaledSplashDamage = true;
                    trailEffect = ExoFx.railTrail;
                    hitColor = trailColor = Pal.heal;
                    trailWidth = 1f;
                    trailLength = 4;
                    despawnEffect = hitEffect =  new MultiEffect(ExoFx.odinNukeStar, ExoFx.heliosNukeExplosion, ExoFx.odinNukeShockWave, Fx.massiveExplosion);
                }};
            }});
             */
        }};

        orca = new UnitType("orca") {{
            constructor = UnitWaterMove::create;
            trailLength = 70;
            waveTrailX = 23f;
            waveTrailY = -39f;
            trailScl = 3.5f;
            health = 68200;
            outlineRadius = 5;
            moveSoundVolume = 1.1f;
            moveSound = Sounds.shipMoveBig;
            moveSoundPitchMin = moveSoundPitchMax = 0.9f;
            armor = 30f;
            speed = 0.62f;
            accel = 0.16f;
            drag = 0.16f;
            hitSize = 60f;
            rotateSpeed = 1f;
            faceTarget = false;
            weapons.add(new Weapon("exogenesis-orca-weapon") {{
                reload = 20f;
                mirror = false;
                rotate = true;
                rotateSpeed = 2.5f;
                shadow = 30f;
                x = 0;
                y = 21;
                layerOffset = 1;
                inaccuracy = 1;
                recoils = 5;
                shootY = 6.25f;
                shoot = new ShootMulti(
                        new ShootBarrel() {{
                            shots = 1;
                            barrels = new float[]{
                                    9f, 6.25f, 0f,
                                    4.5f, 6.25f, 0f,
                                    0f, 6.25f, 0f,
                                    -4.5f, 6.25f, 0f,
                                    -9f, 6.25f, 0f,
                            };
                        }},
                        new ShootPattern(){{
                            shots = 1;
                            shotDelay = 1;
                        }}
                );
                shootSound = Sounds.shootMissilePlasma;
                recoil = 1;
                shake = 1f;
                parts.addAll(
                        new RegionPart("-barrel-1") {{
                            mirror = false;
                            outlineLayerOffset = 0.01f;
                            recoilIndex = 4;
                            progress = PartProgress.recoil.curve(Interp.pow2In);
                            moveY = -6;
                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }},
                        new RegionPart("-barrel-2") {{
                            mirror = false;
                            moveY = -6;
                            outlineLayerOffset = 0.01f;
                            recoilIndex = 3;
                            progress = PartProgress.recoil.curve(Interp.pow2In);

                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }},
                        new RegionPart("-barrel-3") {{
                            mirror = false;
                            outlineLayerOffset = 0.01f;
                            moveY = -6;
                            recoilIndex = 2;
                            progress = PartProgress.recoil.curve(Interp.pow2In);

                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }},
                        new RegionPart("-barrel-4") {{
                            mirror = false;
                            outlineLayerOffset = 0.01f;
                            moveY = -6;
                            recoilIndex = 1;
                            progress = PartProgress.recoil.curve(Interp.pow2In);

                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }},
                        new RegionPart("-barrel-5") {{
                            mirror = false;
                            outlineLayerOffset = 0.01f;
                            moveY = -6;
                            recoilIndex = 0;
                            progress = PartProgress.recoil.curve(Interp.pow2In);

                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }}
                );
                bullet = new BulletType(){{
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSparkBig);
                    smokeEffect = Fx.shootSmokeTitan;
                    hitColor = Pal.bulletYellowBack;
                    shake = 1f;
                    speed = 0f;
                    keepVelocity = false;
                    collidesAir = true;

                    spawnUnit = new MissileUnitType("orca-weapon-missile1"){{
                        targetAir = true;
                        speed = 5.6f;
                        lifetime = 50f;
                        rotateSpeed = 2;
                        maxRange = 5f;
                        outlineColor = Pal.darkOutline;
                        health = 70;
                        homingDelay = 3f;
                        lowAltitude = false;

                        engineSize = 1f;
                        engineColor = trailColor = Pal.bulletYellowBack;
                        engineLayer = Layer.effect;
                        deathExplosionEffect = Fx.none;
                        loopSoundVolume = 0.1f;

                        weapons.add(new Weapon(){{
                            shootCone = 360f;
                            mirror = false;
                            reload = 1f;
                            shootOnDeath = true;
                            deathSound = Sounds.explosionMissile;
                            bullet = new ExplosionBulletType(55f, 45f){{
                                collidesAir = false;
                                hitSound = Sounds.explosionPlasmaSmall;
                                shootEffect = new ExplosionEffect(){{
                                    lifetime = 50f;
                                    waveStroke = 5f;
                                    waveLife = 8f;
                                    waveColor = Color.white;
                                    sparkColor = smokeColor = Pal.bulletYellowBack;
                                    waveRad = 40f;
                                    smokeSize = 4f;
                                    smokes = 7;
                                    smokeSizeBase = 0f;
                                    sparks = 10;
                                    sparkRad = 40f;
                                    sparkLen = 6f;
                                    sparkStroke = 2f;
                                }};
                            }};
                        }});
                    }};
                }};
            }});
            weapons.add(new Weapon("exogenesis-orca-weapon") {{
                reload = 20f;
                mirror = false;
                rotate = true;
                rotateSpeed = 2.5f;
                shadow = 30f;
                x = 0;
                y = -20.5f;
                layerOffset = 1;
                inaccuracy = 1;
                recoils = 5;
                shootY = 6.25f;
                shoot = new ShootMulti(
                        new ShootBarrel() {{
                            shots = 1;
                            barrels = new float[]{
                                    9f, 6.25f, 0f,
                                    4.5f, 6.25f, 0f,
                                    0f, 6.25f, 0f,
                                    -4.5f, 6.25f, 0f,
                                    -9f, 6.25f, 0f,
                            };
                        }},
                        new ShootPattern(){{
                            shots = 1;
                            shotDelay = 1;
                        }}

                );
                shootSound = Sounds.shootMissilePlasma;
                recoil = 1;
                shake = 1f;
                parts.addAll(
                        new RegionPart("-barrel-1") {{
                            mirror = false;
                            outlineLayerOffset = 0.01f;
                            recoilIndex = 4;
                            progress = PartProgress.recoil.curve(Interp.pow2In);
                            moveY = -6;
                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }},
                        new RegionPart("-barrel-2") {{
                            mirror = false;
                            moveY = -6;
                            outlineLayerOffset = 0.01f;
                            recoilIndex = 3;
                            progress = PartProgress.recoil.curve(Interp.pow2In);

                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }},
                        new RegionPart("-barrel-3") {{
                            mirror = false;
                            outlineLayerOffset = 0.01f;
                            moveY = -6;
                            recoilIndex = 2;
                            progress = PartProgress.recoil.curve(Interp.pow2In);

                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }},
                        new RegionPart("-barrel-4") {{
                            mirror = false;
                            outlineLayerOffset = 0.01f;
                            moveY = -6;
                            recoilIndex = 1;
                            progress = PartProgress.recoil.curve(Interp.pow2In);

                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }},
                        new RegionPart("-barrel-5") {{
                            mirror = false;
                            outlineLayerOffset = 0.01f;
                            moveY = -6;
                            recoilIndex = 0;
                            progress = PartProgress.recoil.curve(Interp.pow2In);

                            colorTo = new Color(1f, 1f, 1f, 0f);
                            color = Color.white;
                            mixColorTo = Pal.accent;
                            mixColor = new Color(1f, 1f, 1f, 0f);
                            under = true;

                            layerOffset = -0.01f;

                            moves.add(new PartMove(PartProgress.warmup.inv(), 0f, -2f, 0f));
                        }}
                );
                bullet = new BulletType(){{
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSparkBig);
                    smokeEffect = Fx.shootSmokeTitan;
                    hitColor = Pal.bulletYellowBack;
                    shake = 1f;
                    speed = 0f;
                    keepVelocity = false;
                    collidesAir = true;

                    spawnUnit = new MissileUnitType("orca-weapon-missile"){{
                        targetAir = true;

                        speed = 5.6f;
                        lifetime = 50f;
                        rotateSpeed = 2;
                        maxRange = 5f;
                        outlineColor = Pal.darkOutline;
                        health = 70;
                        homingDelay = 3f;
                        lowAltitude = false;

                        engineSize = 1f;
                        engineColor = trailColor = Pal.bulletYellowBack;
                        engineLayer = Layer.effect;
                        deathExplosionEffect = Fx.none;
                        loopSoundVolume = 0.1f;

                        weapons.add(new Weapon(){{
                            shootCone = 360f;
                            mirror = false;
                            reload = 1f;
                            shootOnDeath = true;
                            deathSound = Sounds.explosionMissile;
                            bullet = new ExplosionBulletType(55f, 45f){{
                                collidesAir = false;
                                hitSound = Sounds.explosionPlasmaSmall;
                                shootEffect = new ExplosionEffect(){{
                                    lifetime = 50f;
                                    waveStroke = 5f;
                                    waveLife = 8f;
                                    waveColor = Color.white;
                                    sparkColor = smokeColor = Pal.bulletYellowBack;
                                    waveRad = 40f;
                                    smokeSize = 4f;
                                    smokes = 7;
                                    smokeSizeBase = 0f;
                                    sparks = 10;
                                    sparkRad = 40f;
                                    sparkLen = 6f;
                                    sparkStroke = 2f;
                                }};
                            }};
                        }});
                    }};
                }};
            }});
            weapons.add(new Weapon("exogenesis-small-launcher"){{
                x = 22.5f;
                y = 8.75f;
                rotate = true;
                rotateSpeed = 4f;
                mirror = true;

                shootY = 4.5f;
                recoil = 2f;
                reload = 105f;
                ejectEffect = Fx.none;
                shake = 1f;
                shootSound = Sounds.shootSalvo;

                shoot = new ShootAlternate(){{
                    shots = 6;
                    shotDelay = 1.5f;
                    spread = 4f;
                    barrels = 3;
                }};

                bullet = new ExoMissileBulletType(){{
                    homingPower = 0;
                    speed = 8.2f;
                    damage = 12;
                    addDamageMultiplier (
                            explosive, 0.8f,
                            kinetic, 0.2f
                    );
                    width = 8f;
                    height = 18f;
                    shrinkX = shrinkY = 0f;
                    drag = -0.003f;
                    keepVelocity = false;
                    splashDamageRadius = 35f;
                    splashDamage = 29f;
                    lifetime = 42f;
                    trailColor = Pal.bulletYellowBack;
                    backColor = Pal.bulletYellowBack;
                    frontColor = Pal.bulletYellow;
                    hitEffect = Fx.blastExplosion;
                    despawnEffect = Fx.blastExplosion;
                }};
            }});
            weapons.add(new Weapon("exogenesis-small-launcher"){{
                x = 22.5f;
                y = -35f;
                rotate = true;
                rotateSpeed = 4f;
                mirror = true;

                shootY = 4.5f;
                recoil = 2f;
                reload = 105f;
                ejectEffect = Fx.none;
                shake = 1f;
                shootSound = Sounds.shootSalvo;

                shoot = new ShootAlternate(){{
                    shots = 6;
                    shotDelay = 1.5f;
                    spread = 4f;
                    barrels = 3;
                }};

                bullet = new ExoMissileBulletType(){{
                    homingPower = 0;
                    speed = 8.2f;
                    damage = 12;
                    addDamageMultiplier (
                            explosive, 0.8f,
                            kinetic, 0.2f
                    );
                    width = 8f;
                    height = 18f;
                    shrinkX = shrinkY = 0f;
                    drag = -0.003f;
                    keepVelocity = false;
                    splashDamageRadius = 35f;
                    splashDamage = 29f;
                    lifetime = 42f;
                    trailColor = Pal.bulletYellowBack;
                    backColor = Pal.bulletYellowBack;
                    frontColor = Pal.bulletYellow;
                    hitEffect = Fx.blastExplosion;
                    despawnEffect = Fx.blastExplosion;
                }};
            }});
        }};
        njord = new UnitType("tyr") {{
            constructor = UnitWaterMove::create;
            databaseTag = "titan-units";
            trailLength = 90;
            waveTrailX = 39f;
            waveTrailY = -40f;
            trailScl = 7.5f;
            health = 158200;
            outlineRadius = 5;
            moveSoundVolume = 1.1f;
            moveSound = Sounds.shipMoveBig;
            moveSoundPitchMin = moveSoundPitchMax = 0.9f;
            outlineColor = Color.valueOf("50505f");
            armor = 70f;
            speed = 0.60f;
            accel = 0.18f;
            drag = 0.18f;
            hitSize = 80f;
            range = 200;
            maxRange = 800;
            rotateSpeed = 0.5f;
            faceTarget = false;
            weapons.add(new Weapon("exogenesis-tyr-AA-mount") {{
                reload = 100f;
                mirror = alternate = false;
                controllable = false;
                autoTarget = true;
                rotate = true;
                recoilTime = 80;
                rotateSpeed = 1.5f;
                cooldownTime = 120;
                targetGround = false;
                targetAir = true;
                ejectEffect = Fx.casing3Double;
                shootY = -3;
                x = 0f;
                y = 46.25f;
                layerOffset = 1;
                shoot = new ShootMulti(
                        new ShootPattern(){{
                            shots = 3;
                            shotDelay = 12;
                        }},
                        new ShootBarrel() {{
                            shots = 2;
                            barrels = new float[]{
                                    5.5f, 15.5f, 0f,
                                    -5.5f, 15.5f, 0f,
                            };
                        }}
                );
                shootSound = Sounds.shootReign;
                recoil = 0;
                shake = 1f;
                parts.add(
                        new RegionPart("-barrels") {{
                            mirror = false;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }}
                );
                bullet = new RailBulletType() {{
                    length = 400f;
                    pierceArmor = true;
                    collidesGround = false;
                    collidesTiles = true;
                    buildingDamageMultiplier = 0.1f;
                    damage = 100f;
                    lightning = 6;
                    lightningLength = 6;
                    lightningColor = Pal.surge;
                    lightningDamage = 10;
                    despawnSound = Sounds.shockBullet;
                    hitColor = Pal.surgeAmmoBack;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark);
                    smokeEffect = new Effect(30, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(Pal.surge, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(2f * e.fout());
                    });
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
            weapons.add(new Weapon("exogenesis-tyr-AA-mount") {{
                reload = 100f;
                mirror = alternate = true;
                controllable = false;
                autoTarget = true;
                rotate = true;
                recoilTime = 80;
                rotateSpeed = 1.5f;
                cooldownTime = 120;
                targetGround = false;
                targetAir = true;
                ejectEffect = Fx.casing3Double;
                shootY = -3;
                x = 19.75f;
                y = 12.25f;
                layerOffset = 1;
                shoot = new ShootMulti(
                        new ShootPattern(){{
                            shots = 3;
                            shotDelay = 12;
                        }},
                        new ShootBarrel() {{
                            shots = 2;
                            barrels = new float[]{
                                    5.5f, 15.5f, 0f,
                                    -5.5f, 15.5f, 0f,
                            };
                        }}
                );
                shootSound = Sounds.shootReign;
                recoil = 0;
                shake = 1f;
                parts.add(
                        new RegionPart("-barrels") {{
                            mirror = false;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }}
                );
                bullet = new RailBulletType() {{
                    length = 400f;
                    pierceArmor = true;
                    damage = 100f;
                    collidesGround = false;
                    collidesTiles = true;
                    buildingDamageMultiplier = 0.1f;
                    lightning = 6;
                    lightningLength = 6;
                    lightningColor = Pal.surge;
                    lightningDamage = 10;
                    despawnSound = Sounds.shockBullet;
                    hitColor = Pal.surgeAmmoBack;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark);
                    smokeEffect = new Effect(30, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(Pal.surge, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(2f * e.fout());
                    });
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
            weapons.add(new Weapon("exogenesis-tyr-AA-mount") {{
                reload = 100f;
                mirror = alternate = true;
                controllable = false;
                autoTarget = true;
                rotate = true;
                recoilTime = 80;
                rotateSpeed = 1.5f;
                cooldownTime = 120;
                targetGround = false;
                targetAir = true;
                ejectEffect = Fx.casing3Double;
                shootY = -3;
                x = 25.75f;
                y = -33f;
                layerOffset = 1;
                shoot = new ShootMulti(
                        new ShootPattern(){{
                            shots = 3;
                            shotDelay = 12;
                        }},
                        new ShootBarrel() {{
                           shots = 2;
                            barrels = new float[]{
                                    5.5f, 15.5f, 0f,
                                    -5.5f, 15.5f, 0f,
                            };
                        }}
                );
                shootSound = Sounds.shootReign;
                recoil = 0;
                shake = 1f;
                parts.add(
                        new RegionPart("-barrels") {{
                            mirror = false;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }}
                );
                bullet = new RailBulletType() {{
                    length = 400f;
                    pierceArmor = true;
                    collidesGround = false;
                    collidesTiles = true;
                    buildingDamageMultiplier = 0.1f;
                    damage = 100f;
                    lightning = 6;
                    lightningLength = 6;
                    lightningColor = Pal.surge;
                    lightningDamage = 10;
                    despawnSound = Sounds.shockBullet;
                    hitColor = Pal.surgeAmmoBack;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark);
                    smokeEffect = new Effect(30, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(Pal.surge, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(2f * e.fout());
                    });
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});

            weapons.add(new Weapon("exogenesis-tyr-cannon") {{
                reload = 460f;
                mirror = false;
                x = 0f;
                y = -4.25f;
                rotateSpeed = 0.5f;
                layerOffset = 2f;
                recoilTime = 390;
                useAttackRange = true;
                ejectEffect = ExoFx.casingLarge;
                shootSound = Sounds.shootOmura;
                shootSoundVolume = 1;
                shootY = 51.5f;
                recoil = 2;
                rotate = continuous = true;
                cooldownTime = 200;
                shake = 8f;
                parts.addAll(
                        new RegionPart("-barrel") {{
                            mirror = false;
                            under = true;
                            progress = PartProgress.recoil;
                            moveY = -8f;
                        }}
                );
                bullet = new RailBulletType(){{
                    length = 820;
                    damage = 1000f;
                    pierceArmor = true;
                    pierce = true;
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
                    smokeEffect = new MultiEffect(Fx.colorSpark, new Effect(30,e->{
                        Draw.z(Layer.effect);
                        Draw.color(e.color,e.fout());
                        Tmp.v1.trns(e.rotation, e.fin()*20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y , 1.1f*e.fin()+0.1f, 16,27, e.rotation);
                        Lines.stroke(4f*e.fout());
                    })
                    );
                    hitColor = Pal.bulletYellowBack;
                    hitEffect = Fx.massiveExplosion;
                    endEffect = new Effect(22f,1040, e -> {
                        clipSize = 1040;
                        color(Pal.bulletYellowBack);
                        Drawf.tri(e.x, e.y, e.fout() * 10f, 25f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 4.8f, 19f, e.rotation);
                    });
                    lineEffect = new Effect(20f, 1040, e -> {
                        if(!(e.data instanceof Vec2 v)) return;

                        color(Pal.bulletYellowBack);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for(int i = 0; i < 7; i++){
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(22f, b -> {
                            stroke(b.fout() * 10f);
                            color(Pal.bulletYellowBack);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(22f, b -> {
                            stroke(b.fout() * 6.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
        }};

        notodoris = new UnitType("notodoris") {{
            constructor = UnitWaterMove::create;
            trailLength = 70;
            waveTrailX = 23f;
            waveTrailY = -39f;
            trailScl = 3.5f;
            health = 54000f;
            outlineRadius = 5;
            omniMovement = true;
            armor = 17f;
            speed = 0.56f;
            accel = 0.2f;
            drag = 0.4f;
            hitSize = 80f;
            rotateSpeed = 1f;
            faceTarget = false;
            weapons.add(new Weapon("exogenesis-notodoris-mount") {{
                reload = 6f;
                mirror = true;
                alternate = false;
                rotate = true;
                rotateSpeed = 2.5f;
                x = 27;
                y = -7;
                layerOffset = 1;
                inaccuracy = 1;
                recoils = 2;
                shootY = 16;
                shoot = new ShootAlternate() {{
                    spread = 8f;
                }};
                shootSound = Sounds.shootElude;
                recoil = 1;
                shake = 1f;
                parts.add(
                        new RegionPart("-barrel-1") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }},
                        new RegionPart("-barrel-2") {{
                            mirror = false;
                            under = true;
                            recoilIndex = 0;
                            progress = PartProgress.recoil;
                            moveY = -4f;
                        }}
                );
                bullet = new EmpBulletType() {{
                    width = 17f;
                    height = 28f;
                    speed = 9;
                    damage = 170;
                    lifetime = 32f;
                    shootEffect = Fx.shootBig;
                    shrinkY = shrinkX = 0;
                    trailEffect = new Effect(13f, e -> {
                        color(Pal.heal);
                        for (int s : Mathf.signs) {
                            Drawf.tri(e.x, e.y, 2.5f, 14f * e.fslope(), e.rotation + 90f * s);
                        }
                    });
                    healAmount = 100;
                    radius = 30;
                    unitDamageScl = 0.3f;
                    trailRotation = true;
                    trailInterval = 2f;
                    trailLength = 6;
                    trailWidth = 2.6f;
                    lightning = 2;
                    lightningLength = 6;
                    lightningColor = backColor = trailColor = hitColor = Pal.heal;
                    lightningDamage = 20;
                }};
            }});
            weapons.add(new Weapon("torpedo") {{
                reload = 10f;
                mirror = true;
                alternate = false;
                x = 30;
                y = -12;
                baseRotation = -90;
                shootCone = 180;
                shoot = new ShootAlternate() {{
                    barrels = 7;
                    shots = 3;
                    spread = 2;
                }};
                shootSound = Sounds.shootRetusa;
                showStatSprite = false;
                shake = 1f;
                bullet = new BasicBulletType(2f, 75) {{
                    width = height = 16f;
                    sprite = "mine-bullet";
                    maxRange = 50f;
                    ignoreRotation = true;
                    hitSound = Sounds.explosionObviate;
                    hitSoundVolume = 0.7f;
                    layer = Layer.scorch;
                    underwater = true;
                    inaccuracy = 2f;
                    splashDamageRadius = splashDamage = 25;
                    spin = 2;
                    weaveMag = 2f;
                    weaveScale = 4f;
                    drag = -0.017f;
                    homingPower = 0.05f;
                    collideFloor = true;
                    ejectEffect = Fx.none;
                    hitSize = 22f;
                    collidesAir = false;
                    frontColor = Color.white;
                    backColor = hitColor = trailColor = Pal.heal;
                    lifetime = 86f;
                    shrinkY = shrinkX = 0;
                    hitEffect = despawnEffect = new MultiEffect(Fx.blastExplosion, Fx.greenCloud);
                    shootEffect = ExoFx.colorSparkShoot;
                    trailLength = 10;
                    trailWidth = 2f;
                }};
            }});
        }};
        thor = new UnitType("thor") {{
            constructor = UnitWaterMove::create;
            databaseTag = "titan-units";
            trailLength = 90;
            waveTrailX = 39f;
            waveTrailY = -56f;
            trailScl = 9.5f;
            health = 84000f;
            outlineRadius = 6;
            omniMovement = true;
            outlineColor = Color.valueOf("50505f");
            armor = 25f;
            speed = 0.53f;
            accel = 0.2f;
            drag = 0.4f;
            hitSize = 80f;
            rotateSpeed = 0.5f;
            faceTarget = false;
            weapons.add(new Weapon("exogenesis-thor-hammer-mount") {{
                reload = 36f;
                mirror = alternate = false;
                rotate = true;
                rotateSpeed = 1.5f;
                x = -23.25f;
                y = 0;
                layerOffset = 1;
                shoot = new ShootBarrel() {{
                    shots = 2;
                    barrels = new float[]{
                            5.5f, 15.5f, 0f,
                            -5.5f, 15.5f, 0f,
                    };
                }};
                shootSound = Sounds.shootScepterSecondary;
                recoil = 0;
                shake = 1f;
                parts.add(
                        new RegionPart("-barrels") {{
                            mirror = false;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -3f;
                        }}
                );
                bullet = new RailBulletType() {{
                    length = 300f;
                    damage = 138f;
                    hitColor = Pal.heal;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark);
                    smokeEffect = new Effect(30, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(Pal.heal, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(2f * e.fout());
                    });
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
            weapons.add(new Weapon("exogenesis-thor-hammer-mount") {{
                reload = 36.1f;
                mirror = alternate = false;
                rotate = true;
                rotateSpeed = 1.5f;
                x = -23.25f;
                y = 34.75f;
                layerOffset = 1;
                shoot = new ShootBarrel() {{
                    shots = 2;
                    barrels = new float[]{
                            5.5f, 15.5f, 0f,
                            -5.5f, 15.5f, 0f,
                    };
                }};
                shootSound = Sounds.shootScepterSecondary;
                recoil = 0;
                shake = 1f;
                parts.add(
                        new RegionPart("-barrels") {{
                            mirror = false;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -3f;
                        }}
                );
                bullet = new RailBulletType() {{
                    length = 300f;
                    damage = 138f;
                    hitColor = Pal.heal;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark);
                    smokeEffect = new Effect(30, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(Pal.heal, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(2f * e.fout());
                    });
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
            weapons.add(new Weapon("exogenesis-thor-hammer-mount") {{
                reload = 36.2f;
                mirror = alternate = false;
                rotate = true;
                rotateSpeed = 1.5f;
                x = -23.25f;
                y = 51.5f;
                layerOffset = 1;
                shoot = new ShootBarrel() {{
                    shots = 2;
                    barrels = new float[]{
                            5.5f, 15.5f, 0f,
                            -5.5f, 15.5f, 0f,
                    };
                }};
                shootSound = Sounds.shootScepterSecondary;
                recoil = 0;
                shake = 1f;
                parts.add(
                        new RegionPart("-barrels") {{
                            mirror = false;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -3f;
                        }}
                );
                bullet = new RailBulletType() {{
                    length = 300f;
                    damage = 138f;
                    hitColor = Pal.heal;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark);
                    smokeEffect = new Effect(30, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(Pal.heal, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(2f * e.fout());
                    });
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
            weapons.add(new Weapon("exogenesis-thor-hammer-mount") {{
                reload = 36.3f;
                mirror = alternate = false;
                rotate = true;
                rotateSpeed = 1.5f;
                x = -23.25f;
                y = 71.5f;
                layerOffset = 1;
                shoot = new ShootBarrel() {{
                    shots = 2;
                    barrels = new float[]{
                            5.5f, 15.5f, 0f,
                            -5.5f, 15.5f, 0f,
                    };
                }};
                shootSound = Sounds.shootScepterSecondary;
                recoil = 0;
                shake = 1f;
                parts.add(
                        new RegionPart("-barrels") {{
                            mirror = false;
                            recoilIndex = 1;
                            progress = PartProgress.recoil;
                            moveY = -3f;
                        }}
                );
                bullet = new RailBulletType() {{
                    length = 300f;
                    damage = 138f;
                    hitColor = Pal.heal;
                    shootEffect = new MultiEffect(Fx.shootBigColor, Fx.colorSpark);
                    smokeEffect = new Effect(30, e -> {
                        Draw.z(Layer.effect);
                        Draw.color(Pal.heal, e.fout());
                        Tmp.v1.trns(e.rotation, e.fin() * 20f);
                        Lines.ellipse(Tmp.v1.x + e.x, Tmp.v1.y + e.y, 0.5f * e.fin() + 0.1f, 8, 16, e.rotation);
                        Tmp.v2.trns(e.rotation, e.fin() * 10f);
                        Lines.ellipse(Tmp.v2.x + e.x, Tmp.v2.y + e.y, 0.3f * e.fin() + 0.1f, 8f * 0.75f, 12, e.rotation);
                        Lines.stroke(2f * e.fout());
                    });
                    hitEffect = Fx.hitBulletColor;
                    pierceDamageFactor = 0.8f;
                    endEffect = new Effect(14f, e -> {
                        color(e.color);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                        color(Color.white);
                        Drawf.tri(e.x, e.y, e.fout() * 3f, 5f, e.rotation);
                    });
                    lineEffect = new Effect(20f, e -> {
                        if (!(e.data instanceof Vec2 v)) return;

                        color(e.color);
                        stroke(e.fout() * 1.1f + 0.6f);

                        Fx.rand.setSeed(e.id);
                        for (int i = 0; i < 7; i++) {
                            Fx.v.trns(e.rotation, Fx.rand.random(8f, v.dst(e.x, e.y) - 8f));
                            Lines.lineAngleCenter(e.x + Fx.v.x, e.y + Fx.v.y, e.rotation + e.finpow(), e.foutpowdown() * 20f * Fx.rand.random(0.5f, 1f) + 0.3f);
                        }

                        e.scaled(14f, b -> {
                            stroke(b.fout() * 3f);
                            color(e.color);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                        e.scaled(14f, b -> {
                            stroke(b.fout() * 1.5f);
                            color(Color.white);
                            Lines.line(e.x, e.y, v.x, v.y);
                        });
                    });
                }};
            }});
            weapons.add(new Weapon("exogenesis-thor-weapon") {{
                reload = 360f;
                mirror = false;
                x = -21.5f;
                y = -46;
                rotateSpeed = 0.5f;
                shootSound = ExoSounds.funnylaserloop;
                shootY = 10;
                recoil = 4;
                rotate = continuous = true;
                cooldownTime = 200;
                shake = 4f;
                parts.addAll(
                        new FlarePart() {{
                            progress = PartProgress.life;
                            color1 = Pal.heal;
                            color2 = Color.white;
                            spinSpeed = 0.6f;
                            radius = 0f;
                            stroke = 4;
                            radiusTo = 100f;
                            layer = 109;
                            y = 5;
                        }}
                );
                bullet = new AcceleratingLaserBulletType(90f) {{
                    lifetime = 280f;
                    maxLength = 430f;
                    maxRange = 430f;
                    oscOffset = 0.3f;
                    shootEffect = ExoFx.colorBomb;
                    width = 16f;
                    collisionWidth = 7f;
                    colors = new Color[]{Pal.heal.cpy().a(0.4f), Pal.heal, Color.white};
                    pierceCap = 3;
                    hitEffect = ExoFx.ullarTipHit;
                    hitColor = Pal.heal;
                }};
            }});
        }};
    }
}
