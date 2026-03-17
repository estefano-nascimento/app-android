package androidx.browser.trusted;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class ConnectionHolder implements ServiceConnection {
    TrustedWebActivityServiceConnection ColorUtils;
    Exception ColorUtilsCompanion;
    int FlutterError;
    final Runnable IsEnabledMessage;
    List<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> IsEnabledMessageCompanion;
    private final WrapperFactory Messages_gKt;

    static class WrapperFactory {
        WrapperFactory() {
        }

        static TrustedWebActivityServiceConnection FlutterError(ComponentName componentName, IBinder iBinder) {
            ITrustedWebActivityService proxy;
            if (iBinder == null) {
                proxy = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ITrustedWebActivityService.Stub.IsEnabledMessageCompanion);
                if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ITrustedWebActivityService)) {
                    proxy = (ITrustedWebActivityService) iInterfaceQueryLocalInterface;
                } else {
                    proxy = new ITrustedWebActivityService.Stub.Proxy(iBinder);
                }
            }
            return new TrustedWebActivityServiceConnection(proxy, componentName);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.ColorUtils = WrapperFactory.FlutterError(componentName, iBinder);
        Iterator<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> it = this.IsEnabledMessageCompanion.iterator();
        while (it.hasNext()) {
            it.next().FlutterError(this.ColorUtils);
        }
        this.IsEnabledMessageCompanion.clear();
        this.FlutterError = 1;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.ColorUtils = null;
        this.IsEnabledMessage.run();
        this.FlutterError = 2;
    }
}
