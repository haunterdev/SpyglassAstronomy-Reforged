package com.xy.spyglass_astronomy_reforged.gametest;

import com.xy.spyglass_astronomy_reforged.IntTetrisBagRandom;
import com.xy.spyglass_astronomy_reforged.KeplerLookup;
import com.xy.spyglass_astronomy_reforged.Orbit;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * GameTests for the side-independent sky math: the Kepler anomaly table, orbit positions and the
 * shuffle bag that spreads star and planet picks. Rendering, input and commands are client only and
 * are covered by the in-game checklist in docs/TESTING.md.
 */
@GameTestHolder("spyglass_astronomy_reforged")
@PrefixGameTestTemplate(false)
public final class SkyMathGameTests {
    private static final float EPS = 1.0e-3f;
    private static final float[] ECCENTRICITIES = {0.0f, 0.1f, 0.35f, 0.5f, 0.8f, 0.95f};

    private SkyMathGameTests() {
    }

    private static void check(GameTestHelper helper, boolean ok, String message) {
        if (!ok) helper.fail(message);
    }

    private static boolean near(float a, float b, float eps) {
        return Math.abs(a - b) <= eps;
    }

    @GameTest(template = "empty")
    public static void keplerEndpoints(GameTestHelper helper) {
        for (float e : ECCENTRICITIES) {
            check(helper, near(KeplerLookup.getAt(e, 0f), 0f, EPS), "true anomaly at M=0 is not 0 for e=" + e);
            check(helper, near(KeplerLookup.getAt(e, 1f), Mth.PI, EPS), "true anomaly at half an orbit is not pi for e=" + e);
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void keplerCircularIsLinear(GameTestHelper helper) {
        for (int i = 0; i <= 20; i++) {
            float m = i / 10f;
            float angle = KeplerLookup.getAt(0f, m);
            check(helper, near(angle, m * Mth.PI, 2.0e-3f), "circular orbit anomaly at M=" + m + " is " + angle);
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void keplerMirroredAndRising(GameTestHelper helper) {
        for (float e : ECCENTRICITIES) {
            float last = -1f;
            for (int i = 0; i <= 40; i++) {
                float m = i / 20f;
                float angle = KeplerLookup.getAt(e, m);
                check(helper, angle >= last - EPS, "anomaly falls at M=" + m + " for e=" + e);
                last = angle;
                if (m > 0f && m < 1f) {
                    float mirror = KeplerLookup.getAt(e, 2f - m);
                    check(helper, near(mirror, Mth.TWO_PI - angle, EPS), "second half is not the mirror of the first at M=" + m + " for e=" + e);
                }
            }
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void circularOrbitKeepsRadius(GameTestHelper helper) {
        Orbit orbit = new Orbit(1.0, 0.0, 30f, 60f, 15f, 0f);
        check(helper, near(orbit.semiMajorAxis, 1f, EPS), "period 1 gives semi-major axis " + orbit.semiMajorAxis);
        for (int i = 0; i < 16; i++) {
            float t = i / 16f;
            Vector3f local = orbit.getLocalPositionAtLocalTime(t, false);
            check(helper, near(local.length(), 1f, EPS), "circular orbit radius at t=" + t + " is " + local.length());
            check(helper, near(local.z(), 0f, EPS), "local orbit leaves its plane at t=" + t);
            Vector3f rotated = orbit.getLocalPositionAtLocalTime(t, false);
            orbit.rotateLocalPosition(rotated);
            check(helper, near(rotated.length(), 1f, EPS), "rotating the orbit changes its radius at t=" + t);
        }
        Vector3f quarter = orbit.getLocalPositionAtLocalTime(0.25f, false);
        check(helper, near(quarter.x(), 0f, 5.0e-3f) && near(quarter.y(), 1f, 5.0e-3f), "quarter orbit is at " + quarter);
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void ellipticOrbitApsides(GameTestHelper helper) {
        double period = 8.0;
        double e = 0.5;
        Orbit orbit = new Orbit(period, e, 0f, 0f, 0f, 0f);
        float a = (float) Math.cbrt(period * period);
        check(helper, near(orbit.semiMajorAxis, a, EPS), "semi-major axis is " + orbit.semiMajorAxis + ", expected " + a);
        float perihelion = orbit.getLocalPositionAtLocalTime(0f, false).length();
        float aphelion = orbit.getLocalPositionAtLocalTime(0.5f, false).length();
        check(helper, near(perihelion, a * (1f - (float) e), 5.0e-3f), "perihelion is " + perihelion);
        check(helper, near(aphelion, a * (1f + (float) e), 5.0e-3f), "aphelion is " + aphelion);
        float slowEnd = orbit.getLocalAngleAtLocalTime(0.25f);
        check(helper, slowEnd > Mth.HALF_PI, "an eccentric orbit should be past a right angle a quarter period after perihelion, got " + slowEnd);
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void orbitRepeatsEachPeriod(GameTestHelper helper) {
        Orbit orbit = new Orbit(5.0, 0.3, 10f, 120f, 7f, 0.4f);
        for (long day = 0; day < 12; day++) {
            Vector3f now = orbit.getRotatedPositionAtGlobalTime(day, 0.3f, true);
            Vector3f later = orbit.getRotatedPositionAtGlobalTime(day + 5, 0.3f, false);
            check(helper, now.distance(later) < 5.0e-3f, "orbit position differs one period later on day " + day);
            Vector3f last = orbit.getLastRotatedPosition();
            check(helper, now.distance(last) < 5.0e-3f, "last rotated position does not match the updated one on day " + day);
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void tetrisBagDealsEachValueOnce(GameTestHelper helper) {
        IntTetrisBagRandom bag = new IntTetrisBagRandom(RandomSource.create(1234L), 9);
        for (int round = 0; round < 3; round++) {
            Set<Integer> seen = new HashSet<>();
            for (int i = 0; i < 10; i++) {
                int value = bag.get();
                check(helper, value >= 0 && value <= 9, "bag dealt " + value + " outside 0..9");
                check(helper, seen.add(value), "bag dealt " + value + " twice in round " + round);
            }
            check(helper, seen.size() == 10, "round " + round + " dealt " + seen.size() + " distinct values");
        }
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void tetrisBagFollowsItsSeed(GameTestHelper helper) {
        List<Integer> first = deal(42L, 64);
        List<Integer> again = deal(42L, 64);
        List<Integer> other = deal(43L, 64);
        check(helper, first.equals(again), "the same seed dealt a different order");
        check(helper, !first.equals(other), "a different seed dealt the same order");
        helper.succeed();
    }

    private static List<Integer> deal(long seed, int count) {
        IntTetrisBagRandom bag = new IntTetrisBagRandom(RandomSource.create(seed), 31);
        List<Integer> out = new ArrayList<>();
        for (int i = 0; i < count; i++) out.add(bag.get());
        return out;
    }
}
