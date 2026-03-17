package com.google.android.gms.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes9.dex */
final class zzaj extends TaskApiCall<com.google.android.gms.internal.wallet.zzaf, Boolean> {
    private final /* synthetic */ IsReadyToPayRequest zzeh;

    zzaj(PaymentsClient paymentsClient, IsReadyToPayRequest isReadyToPayRequest) {
        this.zzeh = isReadyToPayRequest;
    }

    @Override // com.google.android.gms.common.api.internal.TaskApiCall
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient, TaskCompletionSource<Boolean> taskCompletionSource) throws RemoteException {
        ((com.google.android.gms.internal.wallet.zzaf) anyClient).zza(this.zzeh, taskCompletionSource);
    }
}
