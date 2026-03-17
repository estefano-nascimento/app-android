package com.google.android.gms.wallet;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public class AutoResolveHelper {
    public static final int RESULT_ERROR = 1;
    private static final long zzp = TimeUnit.MINUTES.toMillis(10);
    static long zzq = SystemClock.elapsedRealtime();

    static final class zza<TResult extends AutoResolvableResult> implements OnCompleteListener<TResult>, Runnable {
        private static final Handler zzr = new com.google.android.gms.internal.wallet.zze(Looper.getMainLooper());
        static final SparseArray<zza<?>> zzs = new SparseArray<>(2);
        private static final AtomicInteger zzt = new AtomicInteger();
        int zzu;
        private zzb zzv;
        private Task<TResult> zzw;

        zza() {
        }

        public static <TResult extends AutoResolvableResult> zza<TResult> zza(Task<TResult> task) {
            zza<TResult> zzaVar = new zza<>();
            int iIncrementAndGet = zzt.incrementAndGet();
            zzaVar.zzu = iIncrementAndGet;
            zzs.put(iIncrementAndGet, zzaVar);
            zzr.postDelayed(zzaVar, AutoResolveHelper.zzp);
            task.addOnCompleteListener(zzaVar);
            return zzaVar;
        }

        public final void zza(zzb zzbVar) {
            this.zzv = zzbVar;
            zzb();
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task<TResult> task) {
            this.zzw = task;
            zzb();
        }

        @Override // java.lang.Runnable
        public final void run() {
            zzs.delete(this.zzu);
        }

        private final void zzb() {
            if (this.zzw == null || this.zzv == null) {
                return;
            }
            zzs.delete(this.zzu);
            zzr.removeCallbacks(this);
            this.zzv.zzb(this.zzw);
        }

        public final void zzb(zzb zzbVar) {
            if (this.zzv == zzbVar) {
                this.zzv = null;
            }
        }
    }

    public static final class zzb extends Fragment {
        private static String zzaa = "delivered";
        private static String zzx = "resolveCallId";
        private static String zzy = "requestCode";
        private static String zzz = "initializationElapsedRealtime";
        private int zzab;
        private zza<?> zzac;
        private boolean zzad;

        /* JADX INFO: Access modifiers changed from: private */
        public static Fragment zza(int i, int i2) {
            Bundle bundle = new Bundle();
            bundle.putInt(zzx, i);
            bundle.putInt(zzy, i2);
            bundle.putLong(zzz, AutoResolveHelper.zzq);
            zzb zzbVar = new zzb();
            zzbVar.setArguments(bundle);
            return zzbVar;
        }

        @Override // android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            this.zzab = getArguments().getInt(zzy);
            if (AutoResolveHelper.zzq != getArguments().getLong(zzz)) {
                this.zzac = null;
            } else {
                this.zzac = zza.zzs.get(getArguments().getInt(zzx));
            }
            this.zzad = bundle != null && bundle.getBoolean(zzaa);
        }

        @Override // android.app.Fragment
        public final void onResume() {
            super.onResume();
            zza<?> zzaVar = this.zzac;
            if (zzaVar != null) {
                zzaVar.zza(this);
            } else {
                zzb(null);
            }
        }

        @Override // android.app.Fragment
        public final void onSaveInstanceState(Bundle bundle) {
            super.onSaveInstanceState(bundle);
            bundle.putBoolean(zzaa, this.zzad);
            zzc();
        }

        @Override // android.app.Fragment
        public final void onPause() {
            super.onPause();
            zzc();
        }

        private final void zzc() {
            zza<?> zzaVar = this.zzac;
            if (zzaVar != null) {
                zzaVar.zzb(this);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(Task<? extends AutoResolvableResult> task) {
            if (this.zzad) {
                return;
            }
            this.zzad = true;
            Activity activity = getActivity();
            activity.getFragmentManager().beginTransaction().remove(this).commit();
            if (task != null) {
                AutoResolveHelper.zza(activity, this.zzab, task);
            } else {
                AutoResolveHelper.zza(activity, this.zzab, 0, new Intent());
            }
        }
    }

    private AutoResolveHelper() {
    }

    public static <TResult extends AutoResolvableResult> void resolveTask(Task<TResult> task, Activity activity, int i) {
        zza zzaVarZza = zza.zza(task);
        FragmentTransaction fragmentTransactionBeginTransaction = activity.getFragmentManager().beginTransaction();
        Fragment fragmentZza = zzb.zza(zzaVarZza.zzu, i);
        int i2 = zzaVarZza.zzu;
        StringBuilder sb = new StringBuilder(58);
        sb.append("com.google.android.gms.wallet.AutoResolveHelper");
        sb.append(i2);
        fragmentTransactionBeginTransaction.add(fragmentZza, sb.toString()).commit();
    }

    public static Status getStatusFromIntent(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (Status) intent.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status");
    }

    public static void putStatusIntoIntent(Intent intent, Status status) {
        if (status == null) {
            intent.removeExtra("com.google.android.gms.common.api.AutoResolveHelper.status");
        } else {
            intent.putExtra("com.google.android.gms.common.api.AutoResolveHelper.status", status);
        }
    }

    public static <TResult> void zza(Status status, TResult tresult, TaskCompletionSource<TResult> taskCompletionSource) {
        if (status.isSuccess()) {
            taskCompletionSource.setResult(tresult);
        } else {
            taskCompletionSource.setException(ApiExceptionUtil.fromStatus(status));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(Activity activity, int i, Task<? extends AutoResolvableResult> task) {
        int i2;
        if (activity.isFinishing()) {
            Log.isLoggable("AutoResolveHelper", 3);
            return;
        }
        if (task.getException() instanceof ResolvableApiException) {
            try {
                ((ResolvableApiException) task.getException()).startResolutionForResult(activity, i);
                return;
            } catch (IntentSender.SendIntentException unused) {
                return;
            }
        }
        Intent intent = new Intent();
        if (task.isSuccessful()) {
            task.getResult().putIntoIntent(intent);
            i2 = -1;
        } else {
            if (task.getException() instanceof ApiException) {
                ApiException apiException = (ApiException) task.getException();
                putStatusIntoIntent(intent, new Status(apiException.getStatusCode(), apiException.getMessage(), (PendingIntent) null));
            } else {
                if (Log.isLoggable("AutoResolveHelper", 6)) {
                    task.getException();
                }
                putStatusIntoIntent(intent, new Status(8, "Unexpected non API exception when trying to deliver the task result to an activity!"));
            }
            i2 = 1;
        }
        zza(activity, i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(Activity activity, int i, int i2, Intent intent) {
        PendingIntent pendingIntentCreatePendingResult = activity.createPendingResult(i, intent, 1073741824);
        if (pendingIntentCreatePendingResult == null) {
            Log.isLoggable("AutoResolveHelper", 5);
        } else {
            try {
                pendingIntentCreatePendingResult.send(i2);
            } catch (PendingIntent.CanceledException unused) {
            }
        }
    }
}
