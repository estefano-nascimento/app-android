package br.com.topaz.z;

import com.google.mlkit.vision.face.Face;

/* JADX INFO: loaded from: classes6.dex */
public class e extends b {
    @Override // br.com.topaz.z.b
    public int a() {
        return 2;
    }

    public String toString() {
        return "SMILE";
    }

    @Override // br.com.topaz.z.b
    public boolean e(Face face) {
        if (face.getSmilingProbability().floatValue() >= 0.2f && face.getSmilingProbability().floatValue() != -1.0f) {
            return true;
        }
        if (face.getSmilingProbability().floatValue() >= 0.2f) {
            return false;
        }
        face.getSmilingProbability();
        return false;
    }

    public static String e() {
        return "SMILE";
    }
}
