package br.com.topaz.z;

import com.google.mlkit.vision.face.Face;

/* JADX INFO: loaded from: classes6.dex */
public class a extends b {
    @Override // br.com.topaz.z.b
    public int a() {
        return 1;
    }

    public String toString() {
        return "BLINK";
    }

    @Override // br.com.topaz.z.b
    public boolean e(Face face) {
        return face.getRightEyeOpenProbability().floatValue() != -1.0f && face.getLeftEyeOpenProbability().floatValue() != -1.0f && face.getRightEyeOpenProbability().floatValue() < 0.35f && face.getLeftEyeOpenProbability().floatValue() < 0.35f;
    }

    public static String e() {
        return "BLINK";
    }
}
