package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.room.IMultiInstanceInvalidationCallback;
import androidx.room.IMultiInstanceInvalidationService;
import androidx.room.InvalidationTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
class MultiInstanceInvalidationClient {
    final Runnable ArtificialStackFrames;
    final Executor ColorUtils;
    final InvalidationTracker FlutterError;
    final Context IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final String Messages_gKt;
    final InvalidationTracker.Observer ToggleMessage;
    final Runnable ToggleMessageCompanion;
    final ServiceConnection WakelockPlusApi;
    IMultiInstanceInvalidationService WakelockPlusApiCompanion;
    private final Runnable WakelockPlusApiCompanionExternalSyntheticLambda0;
    final IMultiInstanceInvalidationCallback ColorUtilsCompanion = new IMultiInstanceInvalidationCallback.Stub() { // from class: androidx.room.MultiInstanceInvalidationClient.1
        @Override // androidx.room.IMultiInstanceInvalidationCallback
        public final void IsEnabledMessage(final String[] strArr) {
            MultiInstanceInvalidationClient.this.ColorUtils.execute(new Runnable() { // from class: androidx.room.MultiInstanceInvalidationClient.1.1
                @Override // java.lang.Runnable
                public void run() {
                    InvalidationTracker invalidationTracker = MultiInstanceInvalidationClient.this.FlutterError;
                    String[] strArr2 = strArr;
                    synchronized (invalidationTracker.FlutterError) {
                        for (Map.Entry<InvalidationTracker.Observer, InvalidationTracker.ObserverWrapper> entry : invalidationTracker.FlutterError) {
                            if (!entry.getKey().FlutterError()) {
                                InvalidationTracker.ObserverWrapper value = entry.getValue();
                                Set<String> set = null;
                                if (value.ColorUtils.length == 1) {
                                    int length = strArr2.length;
                                    int i = 0;
                                    while (true) {
                                        if (i >= length) {
                                            break;
                                        }
                                        if (strArr2[i].equalsIgnoreCase(value.ColorUtils[0])) {
                                            set = value.ColorUtilsCompanion;
                                            break;
                                        }
                                        i++;
                                    }
                                } else {
                                    HashSet hashSet = new HashSet();
                                    for (String str : strArr2) {
                                        String[] strArr3 = value.ColorUtils;
                                        int length2 = strArr3.length;
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 < length2) {
                                                String str2 = strArr3[i2];
                                                if (str2.equalsIgnoreCase(str)) {
                                                    hashSet.add(str2);
                                                    break;
                                                }
                                                i2++;
                                            }
                                        }
                                    }
                                    if (hashSet.size() > 0) {
                                        set = hashSet;
                                    }
                                }
                                if (set != null) {
                                    value.FlutterError.FlutterError(set);
                                }
                            }
                        }
                    }
                }
            });
        }
    };
    final AtomicBoolean WakelockPlusApiCodec = new AtomicBoolean(false);

    MultiInstanceInvalidationClient(Context context, String str, InvalidationTracker invalidationTracker, Executor executor) {
        ServiceConnection serviceConnection = new ServiceConnection() { // from class: androidx.room.MultiInstanceInvalidationClient.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                MultiInstanceInvalidationClient.this.WakelockPlusApiCompanion = IMultiInstanceInvalidationService.Stub.IsEnabledMessage(iBinder);
                MultiInstanceInvalidationClient.this.ColorUtils.execute(MultiInstanceInvalidationClient.this.ArtificialStackFrames);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                MultiInstanceInvalidationClient.this.ColorUtils.execute(MultiInstanceInvalidationClient.this.ToggleMessageCompanion);
                MultiInstanceInvalidationClient.this.WakelockPlusApiCompanion = null;
            }
        };
        this.WakelockPlusApi = serviceConnection;
        this.ArtificialStackFrames = new Runnable() { // from class: androidx.room.MultiInstanceInvalidationClient.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IMultiInstanceInvalidationService iMultiInstanceInvalidationService = MultiInstanceInvalidationClient.this.WakelockPlusApiCompanion;
                    if (iMultiInstanceInvalidationService != null) {
                        MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
                        multiInstanceInvalidationClient.IsEnabledMessageCompanion = iMultiInstanceInvalidationService.IsEnabledMessage(multiInstanceInvalidationClient.ColorUtilsCompanion, MultiInstanceInvalidationClient.this.Messages_gKt);
                        MultiInstanceInvalidationClient.this.FlutterError.FlutterError(MultiInstanceInvalidationClient.this.ToggleMessage);
                    }
                } catch (RemoteException unused) {
                }
            }
        };
        this.ToggleMessageCompanion = new Runnable() { // from class: androidx.room.MultiInstanceInvalidationClient.4
            @Override // java.lang.Runnable
            public void run() {
                MultiInstanceInvalidationClient.this.FlutterError.IsEnabledMessage(MultiInstanceInvalidationClient.this.ToggleMessage);
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Runnable() { // from class: androidx.room.MultiInstanceInvalidationClient.5
            @Override // java.lang.Runnable
            public void run() {
                MultiInstanceInvalidationClient.this.FlutterError.IsEnabledMessage(MultiInstanceInvalidationClient.this.ToggleMessage);
                try {
                    IMultiInstanceInvalidationService iMultiInstanceInvalidationService = MultiInstanceInvalidationClient.this.WakelockPlusApiCompanion;
                    if (iMultiInstanceInvalidationService != null) {
                        iMultiInstanceInvalidationService.ColorUtils(MultiInstanceInvalidationClient.this.ColorUtilsCompanion, MultiInstanceInvalidationClient.this.IsEnabledMessageCompanion);
                    }
                } catch (RemoteException unused) {
                }
                MultiInstanceInvalidationClient.this.IsEnabledMessage.unbindService(MultiInstanceInvalidationClient.this.WakelockPlusApi);
            }
        };
        Context applicationContext = context.getApplicationContext();
        this.IsEnabledMessage = applicationContext;
        this.Messages_gKt = str;
        this.FlutterError = invalidationTracker;
        this.ColorUtils = executor;
        this.ToggleMessage = new InvalidationTracker.Observer((String[]) invalidationTracker.ToggleMessageCompanion.keySet().toArray(new String[0])) { // from class: androidx.room.MultiInstanceInvalidationClient.6
            @Override // androidx.room.InvalidationTracker.Observer
            final boolean FlutterError() {
                return true;
            }

            @Override // androidx.room.InvalidationTracker.Observer
            public final void FlutterError(Set<String> set) {
                if (MultiInstanceInvalidationClient.this.WakelockPlusApiCodec.get()) {
                    return;
                }
                try {
                    IMultiInstanceInvalidationService iMultiInstanceInvalidationService = MultiInstanceInvalidationClient.this.WakelockPlusApiCompanion;
                    if (iMultiInstanceInvalidationService != null) {
                        iMultiInstanceInvalidationService.FlutterError(MultiInstanceInvalidationClient.this.IsEnabledMessageCompanion, (String[]) set.toArray(new String[0]));
                    }
                } catch (RemoteException unused) {
                }
            }
        };
        applicationContext.bindService(new Intent(applicationContext, (Class<?>) MultiInstanceInvalidationService.class), serviceConnection, 1);
    }
}
