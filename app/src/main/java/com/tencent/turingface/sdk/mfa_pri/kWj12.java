package com.tencent.turingface.sdk.mfa_pri;

import com.tencent.turingcam.FP21m;
import com.tencent.turingcam.RYhXO;

/* JADX INFO: loaded from: classes10.dex */
public class kWj12 {
    public final int a;
    public final int b;
    public final ShGzN c;
    public final FP21m d;
    public final byte[] e;
    public final FP21m f;
    public final RYhXO g;

    public interface ShGzN {
    }

    public static final class spXPg {
        public ShGzN a;
        public final int b;
        public final int c;
        public final int g;
        public FP21m d = null;
        public byte[] e = null;
        public FP21m f = null;
        public RYhXO h = null;

        public spXPg(int i, int i2, int i3) {
            this.b = i;
            this.c = i2;
            this.g = i3;
        }
    }

    public kWj12(spXPg spxpg) {
        this.a = spxpg.b;
        this.b = spxpg.c;
        this.c = spxpg.a;
        this.d = spxpg.d;
        this.e = spxpg.e;
        this.f = spxpg.f;
        this.g = spxpg.h;
    }
}
