package com.facetec.sdk;

import android.app.Activity;
import android.os.Process;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class bs implements FaceTecIDScanResultCallback {
    public static int b;
    public static int c;
    private final WeakReference<bl> d;

    bs(bl blVar) {
        this.d = new WeakReference<>(blVar);
    }

    @Override // com.facetec.sdk.FaceTecIDScanResultCallback
    public final boolean proceedToNextStep(String str) {
        bl blVar = this.d.get();
        if (ay.b((Activity) blVar)) {
            return blVar.e(str);
        }
        return false;
    }

    @Override // com.facetec.sdk.FaceTecIDScanResultCallback
    public final void uploadMessageOverride(String str) {
        bl blVar = this.d.get();
        if (ay.b((Activity) blVar)) {
            blVar.c(str);
        }
    }

    @Override // com.facetec.sdk.FaceTecIDScanResultCallback
    public final void uploadProgress(float f) {
        bl blVar = this.d.get();
        if (ay.b((Activity) blVar)) {
            blVar.b(f);
        }
    }

    @Override // com.facetec.sdk.FaceTecIDScanResultCallback
    public final void cancel() {
        bl blVar = this.d.get();
        if (ay.b((Activity) blVar)) {
            this.d.clear();
            blVar.F = true;
            blVar.C();
        }
    }

    public static int d() {
        int i = c;
        c = i + 1;
        if (i % 7802364 != 0) {
            return b;
        }
        int iMyPid = Process.myPid();
        b = iMyPid;
        return iMyPid;
    }
}
