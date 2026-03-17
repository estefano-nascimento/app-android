package com.google.android.gms.wallet;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes9.dex */
final class zzak extends TaskApiCall<com.google.android.gms.internal.wallet.zzaf, PaymentData> {
    private final /* synthetic */ PaymentDataRequest zzei;

    zzak(PaymentsClient paymentsClient, PaymentDataRequest paymentDataRequest) {
        this.zzei = paymentDataRequest;
    }

    @Override // com.google.android.gms.common.api.internal.TaskApiCall
    public final /* synthetic */ void doExecute(Api.AnyClient anyClient, TaskCompletionSource<PaymentData> taskCompletionSource) throws RemoteException {
        ((com.google.android.gms.internal.wallet.zzaf) anyClient).zza(this.zzei, taskCompletionSource);
    }
}
