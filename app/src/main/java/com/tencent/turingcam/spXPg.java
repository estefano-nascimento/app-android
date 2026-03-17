package com.tencent.turingcam;

import android.hardware.Camera;
import com.tencent.turingcam.DO0IX;

/* JADX INFO: loaded from: classes10.dex */
public abstract class spXPg {
    public final String a;

    /* JADX INFO: renamed from: com.tencent.turingcam.spXPg$spXPg, reason: collision with other inner class name */
    public static class C0266spXPg {
        public long a;
        public byte[] b;
    }

    public spXPg(String str) {
        this.a = str;
    }

    public abstract long a(DO0IX.spXPg spxpg);

    public abstract boolean a(C0266spXPg c0266spXPg, Camera camera, EQsUZ eQsUZ);

    public String a() {
        return this.a;
    }
}
