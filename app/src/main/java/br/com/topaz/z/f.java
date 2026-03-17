package br.com.topaz.z;

import com.google.mlkit.vision.face.Face;

/* JADX INFO: loaded from: classes6.dex */
public class f extends b {
    @Override // br.com.topaz.z.b
    public int a() {
        return 3;
    }

    public String toString() {
        return "TURN_LEFT";
    }

    @Override // br.com.topaz.z.b
    public boolean e(Face face) {
        return face.getHeadEulerAngleY() >= 16.3f;
    }

    public static String e() {
        return "TURN_LEFT";
    }

    public f() {
        this.i = false;
    }
}
