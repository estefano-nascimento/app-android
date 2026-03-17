package br.com.xpinc.mobile.commons.remoteconfig;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfigLifecycleObserver$listenRealtimeUpdates$1;", "Lcom/google/firebase/remoteconfig/ConfigUpdateListener;", "Lcom/google/firebase/remoteconfig/ConfigUpdate;", "p0", "", "onUpdate", "(Lcom/google/firebase/remoteconfig/ConfigUpdate;)V", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigException;", "onError", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigException;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfigLifecycleObserver$listenRealtimeUpdates$1 implements ConfigUpdateListener {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    final /* synthetic */ RemoteConfigLifecycleObserver FlutterError;

    RemoteConfigLifecycleObserver$listenRealtimeUpdates$1(RemoteConfigLifecycleObserver remoteConfigLifecycleObserver) {
        this.FlutterError = remoteConfigLifecycleObserver;
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public final void onUpdate(ConfigUpdate p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RemoteConfigLifecycleObserver.ColorUtilsCompanion(this.FlutterError).activate().addOnCompleteListener(new OnCompleteListener() { // from class: br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver$listenRealtimeUpdates$1$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RemoteConfigLifecycleObserver$listenRealtimeUpdates$1.ColorUtilsCompanion(task);
                int i5 = IsEnabledMessage + 105;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(Task task) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(task, "");
        } else {
            Intrinsics.checkNotNullParameter(task, "");
            int i3 = 10 / 0;
        }
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public final void onError(FirebaseRemoteConfigException p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ColorUtils + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Task task) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(task);
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
    }
}
