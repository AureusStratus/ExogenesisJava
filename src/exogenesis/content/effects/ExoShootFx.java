package exogenesis.content.effects;

import arc.graphics.Color;
import arc.graphics.g2d.Fill;
import arc.graphics.g2d.Lines;
import arc.math.Interp;
import arc.math.Mathf;
import exogenesis.graphics.ExoPal;
import mindustry.entities.Effect;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;

import static arc.graphics.g2d.Draw.color;
import static arc.graphics.g2d.Lines.lineAngle;
import static arc.graphics.g2d.Lines.stroke;
import static arc.math.Angles.randLenVectors;
import static arc.math.Interp.circleOut;
import static arc.math.Mathf.rand;
import static mindustry.content.Fx.v;

public class ExoShootFx {
    public static final Effect
    HaborymShoot = new Effect(38f, e -> {
        color(ExoPal.cronusRedlight);

        for (int i = 0; i < 2; i++) {
            Drawf.tri(e.x, e.y, 16f * e.fout(), 85f, e.rotation + (65f + (e.fin(Interp.circleOut) * 60f)) * Mathf.signs[i]);
        }
        for (int i = 0; i < 2; i++) {
            Drawf.tri(e.x, e.y, 12f * e.fout(), 65f, e.rotation + (50f + (e.fin(Interp.circleOut) * 40f)) * Mathf.signs[i]);
        }
        for (int i = 0; i < 2; i++) {
            Drawf.tri(e.x, e.y, 9f * e.fout(), 40f, e.rotation + (45f + (e.fin(Interp.circleOut) * 20f)) * Mathf.signs[i]);
        }
    }),

     HaborymShootColor = new Effect(38f, e -> {
                color(e.color);

                for (int i = 0; i < 2; i++) {
                    Drawf.tri(e.x, e.y, 16f * e.fout(), 85f, e.rotation + (65f + (e.fin(Interp.circleOut) * 60f)) * Mathf.signs[i]);
                }
                for (int i = 0; i < 2; i++) {
                    Drawf.tri(e.x, e.y, 12f * e.fout(), 65f, e.rotation + (50f + (e.fin(Interp.circleOut) * 40f)) * Mathf.signs[i]);
                }
                for (int i = 0; i < 2; i++) {
                    Drawf.tri(e.x, e.y, 9f * e.fout(), 40f, e.rotation + (45f + (e.fin(Interp.circleOut) * 20f)) * Mathf.signs[i]);
                }
            }),
     nuclearFuryShoot = new Effect(18f, e -> {
         color(e.color);
         for (int i = 0; i < 2; i++) {
             Drawf.tri(e.x, e.y, 10f * e.fout(), 95f, e.rotation + (25f + (e.fin(Interp.circleOut) * 60f)) * Mathf.signs[i]);
         }
         for (int i = 0; i < 2; i++) {
             Drawf.tri(e.x, e.y, 6f * e.fout(), 75f, e.rotation + (10f + (e.fin(Interp.circleOut) * 40f)) * Mathf.signs[i]);
         }
     }),
     instShootColor = new Effect(24f, e -> {
         e.scaled(10f, b -> {
             color(Color.white, e.color, b.fin());
             stroke(b.fout() * 3f + 0.2f);
             Lines.circle(b.x, b.y, b.fin() * 50f);
         });
         color(e.color);
         for(int i : Mathf.signs){
             Drawf.tri(e.x, e.y, 13f * e.fout(), 85f, e.rotation + 90f * i);
             Drawf.tri(e.x, e.y, 13f * e.fout(), 50f, e.rotation + 20f * i);
         }
         Drawf.light(e.x, e.y, 180f, e.color, 0.9f * e.fout());
     }),
    arbitorShoot = new Effect(26f, e -> {
        color(ExoPal.empyreanblue);
        Drawf.tri(e.x, e.y, 9f * e.fout(), 105f - (20f * e.fin()), e.rotation);
        for (int i = 0; i < 2; i++) {
            Drawf.tri(e.x, e.y, 5f * e.fout(), 25f, e.rotation + (5f + (e.fin(Interp.circleOut) * 30f)) * Mathf.signs[i]);
        }

    }),
            weldSpark = new Effect(12f, e -> {
                color(Color.white, e.color, e.fin());
                stroke(e.fout() * 1.2f + 0.5f);

                randLenVectors(e.id, 7, 55f * e.finpow(), e.rotation, 100f, (x, y) -> {
                    lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fin() * 5f + 2f);
                });
            }),
            colorSparkShootSmall = new Effect(12f, e -> {
                color(Color.white, e.color, e.fin());
                stroke(e.fout() * 1.2f + 0.5f);

                randLenVectors(e.id, 3, 15f * e.finpow(), e.rotation, 30f, (x, y) -> {
                    lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fin() * 5f + 2f);
                });
            }),
            shootFlashSmall = new Effect(4, e -> {
                float w = 1.2f + 7 * e.fout();

                for(int i : Mathf.signs){
                    color(Pal.bulletYellow, Pal.bulletYellowBack, e.fout() * 1.5f);
                    Drawf.tri(e.x, e.y, w, 10f + e.fout() * 2f, e.rotation + i * 90f);
                }

                color(Pal.bulletYellow, Pal.bulletYellowBack, e.fout() * 0.5f);
                Drawf.tri(e.x, e.y, w, 15f * e.fout(), e.rotation);
                Drawf.tri(e.x, e.y, w, 3f * e.fout(), e.rotation + 180f);

            }).layer(Layer.effect + 1f),
            shootFlashComplexSmallBlue = new Effect(4, e -> {
                float w = 1.2f + 7 * e.fout();

                for(int i : Mathf.signs){
                    color(Pal.lancerLaser, ExoPal.geoComplexBlue, e.fout() * 1.5f);
                    Drawf.tri(e.x, e.y, w, 10f + e.fout() * 2f, e.rotation + i * 90f);
                }

                color(Pal.lancerLaser, ExoPal.geoComplexBlue, e.fout() * 0.5f);
                Drawf.tri(e.x, e.y, w, 15f * e.fout(), e.rotation);
                Drawf.tri(e.x, e.y, w, 3f * e.fout(), e.rotation + 180f);

            }).layer(Layer.effect + 1f),

            shootHydrogenFlame = new Effect(10f, 80f, e -> {
                color(Color.valueOf("91b3ff"), Pal.lightFlame, Pal.darkFlame.cpy().a(0.5f), e.fin());

                randLenVectors(e.id, 5, e.finpow() * 60f, 60, 150f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 5.65f + e.fout() * 1.5f);
                });
                randLenVectors(e.id, 12, e.finpow() * 60f, 60, 100f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 3.65f + e.fout() * 1.5f);
                });
                color(Pal.lightFlame, Pal.darkFlame, e.fin());

                randLenVectors(e.id, 7, e.finpow() * 61f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, e.fout() * 5 + 0.5f);
                });
            }).followParent(false),
            sparkLargeHydrogen = new Effect(10, e -> {
                color(Color.valueOf("91b3ff"), Pal.darkFlame, e.fin());
                stroke(0.7f + e.fout());
                randLenVectors(e.id, 2, 5f + e.fin() * 15f, e.rotation, 50f, (x, y) -> {
                           float ang = Mathf.angle(x, y);
                           lineAngle(e.x + x, e.y + y, ang, e.fout(Interp.circleOut) * 3 + 1f);
                });
                color(Color.valueOf("91b3ff"), Pal.darkFlame, e.fin());
                stroke(e.fout() * 1.1f + 0.5f);

                randLenVectors(e.id, 1, 13f * e.fin(), e.rotation, 99f, (x, y) -> {
                    lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 11f + 0.5f);
                });

            }),
            shootHeliumFlame = new Effect(8f, 80f, e -> {
                color(Color.valueOf("91b3ff"), Color.valueOf("ffda71"), Color.valueOf("ff5a37").cpy().a(0.5f), e.fin());

                randLenVectors(e.id, 4, e.finpow() * 45f, e.rotation, 150f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 5.65f + e.fout() * 1.5f);
                });
                randLenVectors(e.id, 7, e.finpow() * 50f, e.rotation, 100f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, 3.65f + e.fout() * 1.5f);
                });
                color(Color.valueOf("ffda71"), Color.valueOf("ff5a37"), e.fin());

                randLenVectors(e.id, 5, e.finpow() * 61f, (x, y) -> {
                    Fill.circle(e.x + x, e.y + y, e.fout() * 2 + 0.5f);
                });
            }).followParent(false),
            sparkLargeHelium = new Effect(8, e -> {
                color(Color.valueOf("91b3ff"), Color.valueOf("ffa84a"), e.fin());
                stroke(0.5f + e.fout());
                randLenVectors(e.id, 2, 8f + e.fin() * 15f, e.rotation, 50f, (x, y) -> {
                    float ang = Mathf.angle(x, y);
                    lineAngle(e.x + x, e.y + y, ang, e.fout() * 3 + 1f);
                });
                color(Color.valueOf("91b3ff"), Color.valueOf("ffa84a"), e.fin());
                stroke(e.fout() * 1.1f + 0.5f);

                randLenVectors(e.id, 1, 13f * e.fin(), e.rotation, 100f, (x, y) -> {
                    lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 11f + 0.5f);
                });

            }),
            fusionTorchSpark = new Effect(34f, e -> {
                color(Color.valueOf("91b3ff"), Color.valueOf("ff973a"), e.fin());
                stroke(e.fout() * 1.5f + 0.5f);

                rand.setSeed(e.id);
                for(int i = 0; i < 5; i++){
                    float ang = e.rotation + rand.range(2f), len = rand.random(200f * e.finpow());
                    e.scaled(e.lifetime * rand.random(0.5f, 1f), p -> {
                        v.trns(ang, len);
                        lineAngle(e.x + v.x, e.y + v.y, ang, p.fout(circleOut) * 13f + 0.5f);
                    });
                }
            }),
            legionTorch = new Effect(17f, e -> {
                color(Color.valueOf("91b3ff"), Color.valueOf("feb380"), e.fin());
                stroke(e.fout() * 1.5f + 0.5f);

                rand.setSeed(e.id);
                for(int i = 0; i < 5; i++){
                    float ang = e.rotation + rand.range(2f), len = rand.random(130f * e.finpow());
                    e.scaled(e.lifetime * rand.random(0.2f, 2f), p -> {
                        v.trns(ang, len);
                        lineAngle(e.x + v.x, e.y + v.y, ang, p.fout(circleOut) * 10f + 0.5f);
                    });
                }
            }),
            directorEngine = new Effect(17f, e -> {
                color(Color.white, Pal.techBlue, e.fin());
                stroke(e.fout() * 1.5f + 0.5f);

                rand.setSeed(e.id);
                for(int i = 0; i < 5; i++){
                    float ang = e.rotation + rand.range(2f), len = rand.random(130f * e.finpow());
                    e.scaled(e.lifetime * rand.random(0.2f, 2f), p -> {
                        v.trns(ang, len);
                        lineAngle(e.x + v.x, e.y + v.y, ang, p.fout(circleOut) * 10f + 0.5f);
                    });
                }
            }),
                    shootOzoneFlame = new Effect(7f, 80f, e -> {
                        color(Color.white, Color.valueOf("5cb1ff"), Color.valueOf("b876ff"), e.fin());

                        randLenVectors(e.id, 4, e.finpow() * 45f, 30, 150f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, 4.65f + e.fout() * 1.5f);
                        });
                        randLenVectors(e.id, 7, e.finpow() * 50f, 30, 100f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, 2.65f + e.fout() * 1.5f);
                        });
                        color(Color.white, Color.valueOf("5cb1ff"), e.fin());

                        randLenVectors(e.id, 5, e.finpow() * 61f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, e.fout() * 2 + 0.5f);
                        });
                    }).followParent(false),
                    sparkLargeOzone = new Effect(7, e -> {
                        color(Color.valueOf("a1f7ff"), Color.valueOf("9374ff"), e.fin());
                        stroke(0.5f + e.fout());
                        randLenVectors(e.id, 2, 8f + e.fin() * 15f, e.rotation, 50f, (x, y) -> {
                            float ang = Mathf.angle(x, y);
                            lineAngle(e.x + x, e.y + y, ang, e.fout() * 3 + 1f);
                        });
                        color(Color.valueOf("a1f7ff"), Color.valueOf("9374ff"), e.fin());
                        stroke(e.fout() * 1.1f + 0.5f);

                        randLenVectors(e.id, 1, 13f * e.fin(), e.rotation, 100f, (x, y) -> {
                            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 11f + 0.5f);
                        });

                    }),

                    shootCyanogenFlame = new Effect(6.5f, 80f, e -> {
                        color(Color.valueOf("5cffff"), Color.valueOf("ff5c87").a(0.4f), Color.valueOf("5353ff").a(0.2f), e.fin());

                        randLenVectors(e.id, 4, e.finpow() * 45f, e.rotation, 150f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, 4.65f + e.fout() * 1.5f);
                        });
                        randLenVectors(e.id, 7, e.finpow() * 50f, e.rotation, 100f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, 2.65f + e.fout() * 1.5f);
                        });
                        color(Color.valueOf("5cffff"), Color.valueOf("5353ff").a(0.3f), e.fin());

                        randLenVectors(e.id, 5, e.finpow() * 61f, (x, y) -> {
                            Fill.circle(e.x + x, e.y + y, e.fout() * 2 + 0.5f);
                        });
                    }).followParent(false),
                    sparkLargeCyanogen = new Effect(6.5f, e -> {
                        color(Color.valueOf("5cffff"), Color.valueOf("5cffff"), e.fin());
                        stroke(0.5f + e.fout());
                        randLenVectors(e.id, 2, 8f + e.fin() * 15f, e.rotation, 50f, (x, y) -> {
                            float ang = Mathf.angle(x, y);
                            lineAngle(e.x + x, e.y + y, ang, e.fout() * 3 + 1f);
                        });
                        color(Color.valueOf("5cffff"), Color.valueOf("5cffff"), e.fin());
                        stroke(e.fout() * 1.1f + 0.5f);

                        randLenVectors(e.id, 1, 13f * e.fin(), e.rotation, 100f, (x, y) -> {
                            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 11f + 0.5f);
                        });

                    }),

    neutronShoot = new Effect(26f, e -> {
        color(e.color);
        Drawf.tri(e.x, e.y, 9f * e.fout(), 80f - (20f * e.fin()), e.rotation);
        for (int i = 0; i < 2; i++) {
            Drawf.tri(e.x, e.y, 3f * e.fout(), 25f, e.rotation + (5f + (e.fin(Interp.circleOut) * 30f)) * Mathf.signs[i]);
        }

    });
}
