package androidx.room;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import androidx.room.IMultiInstanceInvalidationService;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class MultiInstanceInvalidationService extends Service {
    int ColorUtilsCompanion = 0;
    final HashMap<Integer, String> IsEnabledMessage = new HashMap<>();
    final RemoteCallbackList<IMultiInstanceInvalidationCallback> FlutterError = new RemoteCallbackList<IMultiInstanceInvalidationCallback>() { // from class: androidx.room.MultiInstanceInvalidationService.1
        @Override // android.os.RemoteCallbackList
        public /* synthetic */ void onCallbackDied(IInterface iInterface, Object obj) {
            MultiInstanceInvalidationService.this.IsEnabledMessage.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    };
    private final IMultiInstanceInvalidationService.Stub ColorUtils = new IMultiInstanceInvalidationService.Stub() { // from class: androidx.room.MultiInstanceInvalidationService.2
        @Override // androidx.room.IMultiInstanceInvalidationService
        public final int IsEnabledMessage(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.FlutterError) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                int i = multiInstanceInvalidationService.ColorUtilsCompanion + 1;
                multiInstanceInvalidationService.ColorUtilsCompanion = i;
                if (MultiInstanceInvalidationService.this.FlutterError.register(iMultiInstanceInvalidationCallback, Integer.valueOf(i))) {
                    MultiInstanceInvalidationService.this.IsEnabledMessage.put(Integer.valueOf(i), str);
                    return i;
                }
                MultiInstanceInvalidationService multiInstanceInvalidationService2 = MultiInstanceInvalidationService.this;
                multiInstanceInvalidationService2.ColorUtilsCompanion--;
                return 0;
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        public final void ColorUtils(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i) {
            synchronized (MultiInstanceInvalidationService.this.FlutterError) {
                MultiInstanceInvalidationService.this.FlutterError.unregister(iMultiInstanceInvalidationCallback);
                MultiInstanceInvalidationService.this.IsEnabledMessage.remove(Integer.valueOf(i));
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        public final void FlutterError(int i, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.FlutterError) {
                String str = MultiInstanceInvalidationService.this.IsEnabledMessage.get(Integer.valueOf(i));
                if (str == null) {
                    return;
                }
                int iBeginBroadcast = MultiInstanceInvalidationService.this.FlutterError.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        int iIntValue = ((Integer) MultiInstanceInvalidationService.this.FlutterError.getBroadcastCookie(i2)).intValue();
                        String str2 = MultiInstanceInvalidationService.this.IsEnabledMessage.get(Integer.valueOf(iIntValue));
                        if (i != iIntValue && str.equals(str2)) {
                            try {
                                ((IMultiInstanceInvalidationCallback) MultiInstanceInvalidationService.this.FlutterError.getBroadcastItem(i2)).IsEnabledMessage(strArr);
                            } catch (RemoteException unused) {
                            }
                        }
                    } finally {
                        MultiInstanceInvalidationService.this.FlutterError.finishBroadcast();
                    }
                }
            }
        }
    };

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.ColorUtils;
    }
}
