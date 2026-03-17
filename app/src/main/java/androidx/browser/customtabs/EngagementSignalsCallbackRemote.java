package androidx.browser.customtabs;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.support.customtabs.IEngagementSignalsCallback;

/* JADX INFO: loaded from: classes6.dex */
final class EngagementSignalsCallbackRemote implements EngagementSignalsCallback {
    private final IEngagementSignalsCallback IsEnabledMessageCompanion;

    private EngagementSignalsCallbackRemote(IEngagementSignalsCallback iEngagementSignalsCallback) {
        this.IsEnabledMessageCompanion = iEngagementSignalsCallback;
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onVerticalScrollEvent(boolean z, Bundle bundle) {
        try {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(z, bundle);
        } catch (RemoteException unused) {
        }
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onGreatestScrollPercentageIncreased(int i, Bundle bundle) {
        try {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(i, bundle);
        } catch (RemoteException unused) {
        }
    }

    @Override // androidx.browser.customtabs.EngagementSignalsCallback
    public final void onSessionEnded(boolean z, Bundle bundle) {
        try {
            this.IsEnabledMessageCompanion.ColorUtils(z, bundle);
        } catch (RemoteException unused) {
        }
    }

    static EngagementSignalsCallbackRemote IsEnabledMessage(IBinder iBinder) {
        IEngagementSignalsCallback proxy;
        if (iBinder == null) {
            proxy = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IEngagementSignalsCallback.Stub.IsEnabledMessageCompanion);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IEngagementSignalsCallback)) {
                proxy = (IEngagementSignalsCallback) iInterfaceQueryLocalInterface;
            } else {
                proxy = new IEngagementSignalsCallback.Stub.Proxy(iBinder);
            }
        }
        return new EngagementSignalsCallbackRemote(proxy);
    }
}
