package br.com.topaz.z;

import com.google.mlkit.vision.face.Face;

/* JADX INFO: loaded from: classes6.dex */
public class d extends b {
    c j;
    private boolean k;
    private final long l;
    private long m;

    @Override // br.com.topaz.z.b
    public int a() {
        return 0;
    }

    public String toString() {
        return "NEUTRAL";
    }

    @Override // br.com.topaz.z.b
    public boolean e(Face face) {
        if (face.getRightEyeOpenProbability() == null || face.getLeftEyeOpenProbability() == null || face.getSmilingProbability() == null || ((face.getRightEyeOpenProbability().floatValue() < 0.35f && face.getLeftEyeOpenProbability().floatValue() < 0.35f) || face.getSmilingProbability().floatValue() >= 0.2f)) {
            return false;
        }
        float headEulerAngleY = face.getHeadEulerAngleY();
        if (headEulerAngleY < 16.3f && headEulerAngleY > -16.3f) {
            float headEulerAngleX = face.getHeadEulerAngleX();
            if (headEulerAngleX >= 16.3f || headEulerAngleX <= -16.3f || !e()) {
                return false;
            }
            try {
                if (!this.k) {
                    this.k = true;
                    this.j.a().a(b());
                }
            } catch (Exception unused) {
            }
            return true;
        }
        return false;
    }

    private boolean e() {
        if (this.l <= 0) {
            return true;
        }
        if (this.m != 0) {
            return System.currentTimeMillis() >= this.l + this.m;
        }
        this.m = System.currentTimeMillis();
        return false;
    }

    public d(c cVar, long j) {
        this.j = cVar;
        this.l = j;
    }
}
