package androidx.browser.trusted;

import android.os.IBinder;
import android.os.IInterface;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;

/* JADX INFO: loaded from: classes6.dex */
public class TrustedWebActivityCallbackRemote {
    private final ITrustedWebActivityCallback IsEnabledMessage;

    private TrustedWebActivityCallbackRemote(ITrustedWebActivityCallback iTrustedWebActivityCallback) {
        this.IsEnabledMessage = iTrustedWebActivityCallback;
    }

    static TrustedWebActivityCallbackRemote IsEnabledMessageCompanion(IBinder iBinder) {
        ITrustedWebActivityCallback proxy;
        if (iBinder == null || iBinder == null) {
            proxy = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ITrustedWebActivityCallback.Stub.IsEnabledMessageCompanion);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ITrustedWebActivityCallback)) {
                proxy = (ITrustedWebActivityCallback) iInterfaceQueryLocalInterface;
            } else {
                proxy = new ITrustedWebActivityCallback.Stub.Proxy(iBinder);
            }
        }
        if (proxy == null) {
            return null;
        }
        return new TrustedWebActivityCallbackRemote(proxy);
    }
}
