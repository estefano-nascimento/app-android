package com.google.android.gms.tapandpay;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tapandpay.TapAndPay;

/* JADX INFO: loaded from: classes9.dex */
final class zzc implements ListenerHolder.Notifier<TapAndPay.DataChangedListener> {
    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void onNotifyListenerFailed() {
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final /* synthetic */ void notifyListener(TapAndPay.DataChangedListener dataChangedListener) {
        dataChangedListener.onDataChanged();
    }

    zzc() {
    }
}
