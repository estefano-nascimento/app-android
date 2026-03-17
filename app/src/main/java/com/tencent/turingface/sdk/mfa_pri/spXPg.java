package com.tencent.turingface.sdk.mfa_pri;

import android.content.Context;
import com.tencent.turingcam.HnGHR;
import com.tencent.turingcam.arWPM;
import com.tencent.turingface.sdk.mfa_pri.ShGzN;
import com.tencent.turingface.sdk.mfa_pri.SkEpO;

/* JADX INFO: loaded from: classes10.dex */
public class spXPg implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ShGzN.spXPg b;

    public spXPg(ShGzN.spXPg spxpg, int i) {
        this.b = spxpg;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        synchronized (arWPM.class) {
            context = arWPM.a;
        }
        if (!com.tencent.turingcam.ShGzN.c(context)) {
            return;
        }
        int i = 0;
        while (true) {
            String[] strArr = this.b.a;
            if (i >= strArr.length) {
                return;
            }
            try {
                SkEpO.spXPg spxpg = new SkEpO.spXPg(strArr[i]);
                int i2 = this.a;
                if (i2 > 0) {
                    spxpg.d = i2;
                }
                if (i2 > 0) {
                    spxpg.e = i2;
                }
                SkEpO skEpO = new SkEpO(spxpg);
                HnGHR.a(skEpO, skEpO.a, skEpO.c);
                this.b.b = i;
                return;
            } catch (Throwable unused) {
                i++;
            }
        }
    }
}
