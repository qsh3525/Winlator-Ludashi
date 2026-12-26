package com.winlator.cmod.inputcontrols;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class StickTuningTest {
    private static final float EPS = 1e-4f;

    @Test
    public void defaultTuningIsDetectedAsDefault() {
        StickTuning tuning = new StickTuning();
        assertTrue(tuning.isDefault());

        tuning.leftDeadzone = 0.2f;
        assertFalse(tuning.isDefault());
    }

    @Test
    public void radialDeadzoneRemovesDriftAndRescales() {
        StickTuning tuning = new StickTuning();
        float[] out = new float[2];

        tuning.applyLeft(0.1f, 0f, out);
        assertEquals(0f, out[0], EPS);
        assertEquals(0f, out[1], EPS);

        tuning.applyLeft(0.3f, 0.4f, out);
        assertEquals(0.2470588f, out[0], EPS);
        assertEquals(0.3294118f, out[1], EPS);
    }

    @Test
    public void squareDeadzoneAppliesPerAxisOnLeftStick() {
        StickTuning tuning = new StickTuning();
        tuning.leftSquareDeadzone = true;
        float[] out = new float[2];

        tuning.applyLeft(0.30f, 0.40f, out);
        assertEquals(0.1764706f, out[0], EPS);
        assertEquals(0.2941176f, out[1], EPS);
    }

    @Test
    public void rightStickAppliesSensitivityAndInvert() {
        StickTuning tuning = new StickTuning();
        tuning.rightSensitivity = 0.5f;
        tuning.invertRightY = true;
        float[] out = new float[2];

        tuning.applyRight(0.55f, 0f, out);
        assertEquals(0.2352941f, out[0], EPS);
        assertEquals(0f, out[1], EPS);

        tuning.applyRight(0f, 0.55f, out);
        assertEquals(0f, out[0], EPS);
        assertEquals(-0.2352941f, out[1], EPS);
    }

    @Test
    public void tuningValuesAreClamped() {
        StickTuning tuning = new StickTuning();
        tuning.leftDeadzone = 2f;
        tuning.leftSensitivity = 5f;
        float[] out = new float[2];

        tuning.applyLeft(0.5f, 0f, out);
        assertEquals(0f, out[0], EPS);

        tuning.applyLeft(1f, 0f, out);
        assertEquals(1f, out[0], EPS);

        tuning.leftDeadzone = 0f;
        tuning.leftSensitivity = -1f;
        tuning.applyLeft(1f, 0f, out);
        assertEquals(0f, out[0], EPS);
    }
}
