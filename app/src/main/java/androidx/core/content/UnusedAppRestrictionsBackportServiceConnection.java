package androidx.core.content;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: classes6.dex */
class UnusedAppRestrictionsBackportServiceConnection implements ServiceConnection {
    ResolvableFuture<Integer> ColorUtils;
    final Context FlutterError;
    IUnusedAppRestrictionsBackportService IsEnabledMessage;
    boolean IsEnabledMessageCompanion;

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IUnusedAppRestrictionsBackportService iUnusedAppRestrictionsBackportServiceColorUtils = IUnusedAppRestrictionsBackportService.Stub.ColorUtils(iBinder);
        this.IsEnabledMessage = iUnusedAppRestrictionsBackportServiceColorUtils;
        try {
            iUnusedAppRestrictionsBackportServiceColorUtils.ColorUtils(new IUnusedAppRestrictionsBackportCallback.Stub() { // from class: androidx.core.content.UnusedAppRestrictionsBackportServiceConnection.1
                @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback
                public final void ColorUtilsCompanion(boolean z, boolean z2) throws RemoteException {
                    if (!z) {
                        UnusedAppRestrictionsBackportServiceConnection.this.ColorUtils.set(0);
                    } else if (z2) {
                        UnusedAppRestrictionsBackportServiceConnection.this.ColorUtils.set(3);
                    } else {
                        UnusedAppRestrictionsBackportServiceConnection.this.ColorUtils.set(2);
                    }
                }
            });
        } catch (RemoteException unused) {
            this.ColorUtils.set(0);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.IsEnabledMessage = null;
    }
}
