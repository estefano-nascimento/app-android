package com.facetec.sdk;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class be implements FaceTecFaceScanResultCallback {
    private final WeakReference<bl> d;

    be(bl blVar) {
        this.d = new WeakReference<>(blVar);
    }

    private bl c(boolean z) {
        bl blVar = this.d.get();
        if (z) {
            this.d.clear();
        }
        return blVar;
    }

    @Override // com.facetec.sdk.FaceTecFaceScanResultCallback
    public final void uploadMessageOverride(String str) {
        bl blVarC = c(false);
        if (ay.b((Activity) blVarC)) {
            blVarC.c(str);
        }
    }

    @Override // com.facetec.sdk.FaceTecFaceScanResultCallback
    public final void uploadProgress(float f) {
        bl blVarC = c(false);
        if (ay.b((Activity) blVarC)) {
            blVarC.b(f);
        }
    }

    @Override // com.facetec.sdk.FaceTecFaceScanResultCallback
    public final void succeed() {
        succeed(FaceTecIDScanNextStep.SELECTION_SCREEN);
    }

    @Override // com.facetec.sdk.FaceTecFaceScanResultCallback
    public final void succeed(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        FaceTecSDK.b++;
        bl blVarC = c(true);
        if (ay.b((Activity) blVarC)) {
            blVarC.d(faceTecIDScanNextStep);
        }
    }

    @Override // com.facetec.sdk.FaceTecFaceScanResultCallback
    public final void retry() {
        FaceTecSDK.h++;
        bl blVarC = c(true);
        if (ay.b((Activity) blVarC)) {
            blVarC.u();
        }
    }

    @Override // com.facetec.sdk.FaceTecFaceScanResultCallback
    public final void cancel() {
        FaceTecSDK.j++;
        bl blVarC = c(true);
        if (ay.b((Activity) blVarC)) {
            blVarC.F = true;
            t.c(blVarC, c.DEVELOPER_USED_FACESCAN_CALLBACK, "cancel", (Throwable) null);
            blVarC.e(blVarC.B.getStatus());
        }
    }

    @Override // com.facetec.sdk.FaceTecFaceScanResultCallback
    public final boolean proceedToNextStep(String str) {
        return proceedToNextStep(str, FaceTecIDScanNextStep.SELECTION_SCREEN);
    }

    @Override // com.facetec.sdk.FaceTecFaceScanResultCallback
    public final boolean proceedToNextStep(String str, FaceTecIDScanNextStep faceTecIDScanNextStep) {
        bl blVarC = c(true);
        if (ay.b((Activity) blVarC)) {
            return blVarC.d(str, faceTecIDScanNextStep);
        }
        return false;
    }
}
