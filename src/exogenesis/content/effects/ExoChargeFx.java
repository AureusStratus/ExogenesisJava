package exogenesis.content.effects;

import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.graphics.g2d.Lines;
import arc.math.Angles;
import arc.math.Interp;
import arc.math.Mathf;
import exogenesis.graphics.ExoPal;
import mindustry.entities.Effect;
import mindustry.graphics.Drawf;
import mindustry.graphics.Pal;

import static arc.graphics.g2d.Draw.color;
import static arc.graphics.g2d.Lines.lineAngle;
import static arc.graphics.g2d.Lines.stroke;
import static arc.input.KeyCode.b;
import static arc.math.Angles.randLenVectors;
import static mindustry.logic.LMarkerControl.radius;

public class ExoChargeFx {
    public static final Effect
            superCriticalCharge = new Effect(38f, e -> {
        color(ExoPal.cronusRed);

        randLenVectors(e.id, 14, 1f + 20f * e.fout(), e.rotation, 190f, (x, y) -> {
            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 5f + 1f);
        });
    }),
    superCriticalChargeBegin = new Effect(60f, e -> {
        float margin = 1f - Mathf.curve(e.fin(), 0.9f);
        float fin = Math.min(margin, e.fin());
        color(ExoPal.cronusRed);
        Fill.circle(e.x, e.y, fin * 6f);

        color(Color.white);
        Fill.circle(e.x, e.y, fin * 5f);
    }),
    nuclearFuryChargeOxide = new Effect(103f, 100f, e -> {
        color(Color.valueOf("a0b380"));
        Draw.rect("circle-shadow", e.x, e.y, e.fin() * 35, e.fin() * 35, 0);
        Fill.circle(e.x, e.y, e.fin() * 5);
        color(Color.valueOf("e4ffd6"));
        color(Color.white);
        Fill.circle(e.x, e.y, e.fin() * 3.6f);
    }).followParent(true).rotWithParent(true),
    nuclearFuryChargeThorium = new Effect(103f, 100f, e -> {
        color(ExoPal.cronusRed);
        Draw.rect("circle-shadow", e.x, e.y, e.fin() * 35, e.fin() * 35, 0);
        color(ExoPal.cronusRedlight);
        Fill.circle(e.x, e.y, e.fin() * 5);
        color(Color.white);
        Fill.circle(e.x, e.y, e.fin() * 3.6f);
    }).followParent(true).rotWithParent(true),
    nuclearFuryChargeSurge = new Effect(103f, 100f, e -> {
        color(Pal.surgeAmmoBack);
        Draw.rect("circle-shadow", e.x, e.y, e.fin() * 35, e.fin() * 35, 0);
        color(Pal.surge);
        Fill.circle(e.x, e.y, e.fin() * 5);
        color(Color.white);
        Fill.circle(e.x, e.y, e.fin() * 3.6f);
    }).followParent(true).rotWithParent(true),


    nuclearChargeShort = new Effect(38f, e -> {
        color(ExoPal.cronusRed);
        randLenVectors(e.id, 14, 1f + 20f * e.fout(), e.rotation, 140f, (x, y) -> {
            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 15f + 1f);
        });
    }),
    muonCharge = new Effect(420, e -> {
        color(Color.valueOf(String.valueOf(Pal.heal)));
        Fill.circle(e.x, e.y, e.fin() * 11f);
        color(Color.white);
        Fill.circle(e.x, e.y, e.fin() * 9f);
    }),
    heliumFlashCharge = new Effect(78f, 100f, e -> {
        color(ExoPal.cronusRedDark);
        Draw.rect("circle-shadow", e.x, e.y, e.fin() * 35, e.fin() * 35, 0);
        color(ExoPal.cronusRed);
        Fill.circle(e.x, e.y, e.fin() * 10);
        color(Color.white);
        Fill.circle(e.x, e.y, e.fin() * 6);
    }).followParent(true).rotWithParent(true),

    heliumFlashChargeLines = new Effect(8f, e -> {
        e.rotation = e.fin() * 200;
        Angles.randLenVectors(e.id, 5, 10f, 35f, (x, y) -> {
            float angle = Mathf.angle(x, y);
            color(ExoPal.cronusRed.cpy().a(0.8f), ExoPal.cronusRedDark.cpy().a(0.4f), e.fin());
            Lines.stroke(1.5f);
            Lines.lineAngleCenter(e.x + (x * e.fout()), e.y + (y * e.fout()), angle, e.fslope() * 7f);
        });
    }).followParent(true).rotWithParent(true),
    heliumFlashChargeLinesFast = new Effect(5f, e -> {
        Angles.randLenVectors(e.id, 5, 10f, 30f, (x, y) -> {
            float angle = Mathf.angle(x, y);
            color(ExoPal.cronusRed.cpy().a(0.8f), ExoPal.cronusRedDark.cpy().a(0.4f), e.fin());
            Lines.stroke(1.5f);
            Lines.lineAngleCenter(e.x + (x * e.fout()), e.y + (y * e.fout()), angle, e.fslope() * 4f);
        });
    }).followParent(true).rotWithParent(true),


    starChargePink = new Effect(100f, 160f, e -> {
        color(ExoPal.empyreanPinkLight);
        Fill.circle(e.x, e.y, e.fin() * 10);
        color(Color.white);
        Fill.circle(e.x, e.y, e.fin() * 6);
    }).followParent(true).rotWithParent(true),

    OrbitalCharge = new Effect(160f, 100f, e -> {
        color(Pal.heal);
        stroke(e.fin() * 3f);
        Lines.circle(e.x, e.y, 18f + e.fout() * 100f);

        Fill.circle(e.x, e.y, e.fin() * 20);

        randLenVectors(e.id, 20, 40f * e.fout(), (x, y) -> {
            Fill.circle(e.x + x, e.y + y, e.fin() * 5f);
            Drawf.light(e.x + x, e.y + y, e.fin() * 15f, Pal.heal, 0.7f);
        });

        color();

        Fill.circle(e.x, e.y, e.fin() * 10);
        Drawf.light(e.x, e.y, e.fin() * 20f, Pal.heal, 0.7f);
    }).followParent(true).rotWithParent(true),

    energyLaserChargeBegin = new Effect(60f, e -> {
        float margin = 1f - Mathf.curve(e.fin(), 0.9f);
        float fin = Math.min(margin, e.fin());

        color(Pal.lancerLaser);
        Fill.circle(e.x, e.y, fin * 6f);

        color();
        Fill.circle(e.x, e.y, fin * 3f);
    }),

    energyLaserCharge = new Effect(38f, e -> {
        color(Pal.lancerLaser);

        randLenVectors(e.id, 14, 1f + 20f * e.fout(), e.rotation, 170f, (x, y) -> {
            lineAngle(e.x + x, e.y + y, Mathf.angle(x, y), e.fslope() * 3f + 1f);
        });
    }),
    demiurgeCharge = new Effect(106f, e -> {
        color(ExoPal.empyreanIndigo);

        stroke(e.fin() * 2f);
        Lines.circle(e.x, e.y, 8f + e.fout() * 100f);

        Fill.circle(e.x, e.y, e.fin() * 10f);
        color(Color.white);
        Fill.circle(e.x, e.y, e.fin() * 6f);

        Drawf.tri(e.x, e.y, 12f * e.fout(), 55f + (20f * e.fin()), e.rotation);

        for (int i = 0; i < 2; i++) {
            Drawf.tri(e.x, e.y, 16f * e.fout(), 40f, e.rotation + (0f + (e.fin(Interp.circleOut) * 54f)) * Mathf.signs[i]);
        }
        for (int i = 0; i < 2; i++) {
            Drawf.tri(e.x, e.y, 12f * e.fout(), 35f, e.rotation + (0f + (e.fin(Interp.circleOut) * 36.0f)) * Mathf.signs[i]);
        }
        for (int i = 0; i < 2; i++) {
            Drawf.tri(e.x, e.y, 9f * e.fout(), 20f, e.rotation + (0f + (e.fin(Interp.circleOut) * 18f)) * Mathf.signs[i]);
        }
    });
}
