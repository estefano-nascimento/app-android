package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class usfPi extends FP21m implements Cloneable {
    public static VoByK d = new VoByK();
    public static final /* synthetic */ boolean e = true;
    public int a = 0;
    public VoByK b = null;
    public long c = 0;

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        pzzwf.a(this.a, 0);
        VoByK voByK = this.b;
        if (voByK != null) {
            pzzwf.a((FP21m) voByK, 1);
        }
        pzzwf.a(this.c, 2);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (e) {
                return null;
            }
            throw new AssertionError();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        usfPi usfpi = (usfPi) obj;
        return BfUKf.a(this.a, usfpi.a) && this.b.equals(usfpi.b) && BfUKf.a(this.c, usfpi.c);
    }

    public final int hashCode() {
        try {
            throw new Exception("");
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, true);
        this.b = (VoByK) tfwt8.a((FP21m) d, 1, false);
        this.c = tfwt8.a(this.c, 2, true);
    }
}
