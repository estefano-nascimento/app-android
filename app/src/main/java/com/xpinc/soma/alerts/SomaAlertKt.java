package com.xpinc.soma.alerts;

import com.google.android.material.snackbar.ContentViewCallback;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/google/android/material/snackbar/ContentViewCallback;", "IsEnabledMessageCompanion", "()Lcom/google/android/material/snackbar/ContentViewCallback;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaAlertKt {
    public static final ContentViewCallback IsEnabledMessageCompanion() {
        return new ContentViewCallback() { // from class: com.xpinc.soma.alerts.SomaAlertKt$emptyCallback$1
            @Override // com.google.android.material.snackbar.ContentViewCallback
            public final void animateContentIn(int p0, int p1) {
            }

            @Override // com.google.android.material.snackbar.ContentViewCallback
            public final void animateContentOut(int p0, int p1) {
            }
        };
    }
}
