package com.google.android.gms.internal.tapandpay;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tapandpay.TapAndPay;
import com.google.android.gms.tapandpay.TapAndPayClient;
import com.google.android.gms.tapandpay.issuer.CreatePushTokenizeSessionRequest;
import com.google.android.gms.tapandpay.issuer.PushTokenizeRequest;
import com.google.android.gms.tapandpay.issuer.TokenInfo;
import com.google.android.gms.tapandpay.issuer.TokenStatus;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzad extends GoogleApi<Api.ApiOptions.NotRequiredOptions> implements TapAndPayClient {
    public static final /* synthetic */ int zza = 0;

    public zzad(Activity activity) {
        super(activity, (Api<Api.ApiOptions.NoOptions>) TapAndPay.zza, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final void createWallet(final Activity activity, final int i) {
        doRead(TaskApiCall.builder().run(new RemoteCall(activity, i) { // from class: com.google.android.gms.internal.tapandpay.zzk
            private final Activity zza;
            private final int zzb;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                Activity activity2 = this.zza;
                int i2 = this.zzb;
                int i3 = zzad.zza;
                ((zzd) ((zzag) obj).getService()).zzj(new zzaf(activity2, i2));
            }

            {
                this.zza = activity;
                this.zzb = i;
            }
        }).setMethodKey(2112).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<String> getActiveWalletId() {
        return doRead(TaskApiCall.builder().run(new RemoteCall(this) { // from class: com.google.android.gms.internal.tapandpay.zzn
            private final zzad zza;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzd) ((zzag) obj).getService()).zzd(new zzw(this.zza, (TaskCompletionSource) obj2));
            }

            {
                this.zza = this;
            }
        }).setMethodKey(2103).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<String> getEnvironment() {
        return doRead(TaskApiCall.builder().run(new RemoteCall(this) { // from class: com.google.android.gms.internal.tapandpay.zzu
            private final zzad zza;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzd) ((zzag) obj).getService()).zzl(new zzaa(this.zza, (TaskCompletionSource) obj2));
            }

            {
                this.zza = this;
            }
        }).setMethodKey(2110).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<String> getLinkingToken(final String str) {
        return doRead(TaskApiCall.builder().run(new RemoteCall(this, str) { // from class: com.google.android.gms.internal.tapandpay.zzh
            private final zzad zza;
            private final String zzb;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzad zzadVar = this.zza;
                ((zzd) ((zzag) obj).getService()).zzm(this.zzb, new zzab(zzadVar, (TaskCompletionSource) obj2));
            }

            {
                this.zza = this;
                this.zzb = str;
            }
        }).setFeatures(com.google.android.gms.tapandpay.zza.zzb).setMethodKey(2111).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<String> getStableHardwareId() {
        return doRead(TaskApiCall.builder().run(new RemoteCall(this) { // from class: com.google.android.gms.internal.tapandpay.zzt
            private final zzad zza;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzd) ((zzag) obj).getService()).zzk(new zzz(this.zza, (TaskCompletionSource) obj2));
            }

            {
                this.zza = this;
            }
        }).setMethodKey(2109).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<TokenStatus> getTokenStatus(final int i, final String str) {
        return doRead(TaskApiCall.builder().run(new RemoteCall(this, i, str) { // from class: com.google.android.gms.internal.tapandpay.zzm
            private final zzad zza;
            private final int zzb;
            private final String zzc;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzad zzadVar = this.zza;
                ((zzd) ((zzag) obj).getService()).zze(this.zzb, this.zzc, new zzv(zzadVar, (TaskCompletionSource) obj2));
            }

            {
                this.zza = this;
                this.zzb = i;
                this.zzc = str;
            }
        }).setMethodKey(2102).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<List<TokenInfo>> listTokens() {
        return doRead(TaskApiCall.builder().run(new RemoteCall(this) { // from class: com.google.android.gms.internal.tapandpay.zzl
            private final zzad zza;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzd) ((zzag) obj).getService()).zzp(new zzac(this.zza, (TaskCompletionSource) obj2));
            }

            {
                this.zza = this;
            }
        }).setFeatures(com.google.android.gms.tapandpay.zza.zzu).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final void pushTokenize(final Activity activity, final PushTokenizeRequest pushTokenizeRequest, final int i) {
        doRead(TaskApiCall.builder().run(new RemoteCall(pushTokenizeRequest, activity, i) { // from class: com.google.android.gms.internal.tapandpay.zzq
            private final PushTokenizeRequest zza;
            private final Activity zzb;
            private final int zzc;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                PushTokenizeRequest pushTokenizeRequest2 = this.zza;
                Activity activity2 = this.zzb;
                int i2 = this.zzc;
                int i3 = zzad.zza;
                ((zzd) ((zzag) obj).getService()).zzi(pushTokenizeRequest2, new zzaf(activity2, i2));
            }

            {
                this.zza = pushTokenizeRequest;
                this.zzb = activity;
                this.zzc = i;
            }
        }).setMethodKey(2106).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<Void> registerDataChangedListener(TapAndPay.DataChangedListener dataChangedListener) {
        final ListenerHolder<L> listenerHolderRegisterListener = registerListener(dataChangedListener, TapAndPayClient.DATA_CHANGED_LISTENER_KEY);
        return doRegisterEventListener(RegistrationMethods.builder().withHolder(listenerHolderRegisterListener).register(new RemoteCall(listenerHolderRegisterListener) { // from class: com.google.android.gms.internal.tapandpay.zzi
            private final ListenerHolder zza;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ListenerHolder listenerHolder = this.zza;
                int i = zzad.zza;
                ((zzd) ((zzag) obj).getService()).zzc(new com.google.android.gms.tapandpay.zzd(null, listenerHolder));
                ((TaskCompletionSource) obj2).setResult(null);
            }

            {
                this.zza = listenerHolderRegisterListener;
            }
        }).unregister(zzj.zza).setMethodKey(2155).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<Void> removeDataChangedListener(TapAndPay.DataChangedListener dataChangedListener) {
        return TaskUtil.toVoidTaskThatFailsOnFalse(doUnregisterEventListener(ListenerHolders.createListenerKey(dataChangedListener, TapAndPayClient.DATA_CHANGED_LISTENER_KEY), 2152));
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final void requestDeleteToken(final Activity activity, final String str, final int i, final int i2) {
        doRead(TaskApiCall.builder().run(new RemoteCall(i, str, activity, i2) { // from class: com.google.android.gms.internal.tapandpay.zzo
            private final int zza;
            private final String zzb;
            private final Activity zzc;
            private final int zzd;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                int i3 = this.zza;
                String str2 = this.zzb;
                Activity activity2 = this.zzc;
                int i4 = this.zzd;
                int i5 = zzad.zza;
                ((zzd) ((zzag) obj).getService()).zzh(i3, str2, new zzaf(activity2, i4));
            }

            {
                this.zza = i;
                this.zzb = str;
                this.zzc = activity;
                this.zzd = i2;
            }
        }).setMethodKey(2104).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final void requestSelectToken(final Activity activity, final String str, final int i, final int i2) {
        doRead(TaskApiCall.builder().run(new RemoteCall(i, str, activity, i2) { // from class: com.google.android.gms.internal.tapandpay.zzp
            private final int zza;
            private final String zzb;
            private final Activity zzc;
            private final int zzd;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                int i3 = this.zza;
                String str2 = this.zzb;
                Activity activity2 = this.zzc;
                int i4 = this.zzd;
                int i5 = zzad.zza;
                ((zzd) ((zzag) obj).getService()).zzg(i3, str2, new zzaf(activity2, i4));
            }

            {
                this.zza = i;
                this.zzb = str;
                this.zzc = activity;
                this.zzd = i2;
            }
        }).setMethodKey(2105).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final void tokenize(final Activity activity, final String str, final int i, final String str2, final int i2, final int i3) {
        doRead(TaskApiCall.builder().run(new RemoteCall(i, str, str2, i2, activity, i3) { // from class: com.google.android.gms.internal.tapandpay.zzg
            private final int zza;
            private final String zzb;
            private final String zzc;
            private final int zzd;
            private final Activity zze;
            private final int zzf;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                int i4 = this.zza;
                String str3 = this.zzb;
                String str4 = this.zzc;
                int i5 = this.zzd;
                Activity activity2 = this.zze;
                int i6 = this.zzf;
                int i7 = zzad.zza;
                ((zzd) ((zzag) obj).getService()).zzf(i4, str3, str4, i5, new zzaf(activity2, i6));
            }

            {
                this.zza = i;
                this.zzb = str;
                this.zzc = str2;
                this.zzd = i2;
                this.zze = activity;
                this.zzf = i3;
            }
        }).setMethodKey(2101).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<PendingIntent> zza(final CreatePushTokenizeSessionRequest createPushTokenizeSessionRequest) {
        return doRead(TaskApiCall.builder().run(new RemoteCall(this, createPushTokenizeSessionRequest) { // from class: com.google.android.gms.internal.tapandpay.zzr
            private final zzad zza;
            private final CreatePushTokenizeSessionRequest zzb;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzad zzadVar = this.zza;
                ((zzd) ((zzag) obj).getService()).zzn(this.zzb, new zzx(zzadVar, (TaskCompletionSource) obj2));
            }

            {
                this.zza = this;
                this.zzb = createPushTokenizeSessionRequest;
            }
        }).setFeatures(com.google.android.gms.tapandpay.zza.zzl).setMethodKey(2107).build());
    }

    @Override // com.google.android.gms.tapandpay.TapAndPayClient
    public final Task<PendingIntent> zzb(final String str) {
        return doRead(TaskApiCall.builder().run(new RemoteCall(this, str) { // from class: com.google.android.gms.internal.tapandpay.zzs
            private final zzad zza;
            private final String zzb;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzad zzadVar = this.zza;
                ((zzd) ((zzag) obj).getService()).zzo(this.zzb, new zzy(zzadVar, (TaskCompletionSource) obj2));
            }

            {
                this.zza = this;
                this.zzb = str;
            }
        }).setFeatures(com.google.android.gms.tapandpay.zza.zzl).setMethodKey(2108).build());
    }

    public zzad(Context context) {
        super(context, (Api<Api.ApiOptions.NoOptions>) TapAndPay.zza, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}
