package androidx.webkit;

import androidx.webkit.internal.ServiceWorkerControllerImpl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ServiceWorkerControllerCompat {
    public abstract void FlutterError(ServiceWorkerClientCompat serviceWorkerClientCompat);

    public abstract ServiceWorkerWebSettingsCompat IsEnabledMessageCompanion();

    public static ServiceWorkerControllerCompat ColorUtilsCompanion() {
        return LAZY_HOLDER.IsEnabledMessageCompanion;
    }

    static class LAZY_HOLDER {
        static final ServiceWorkerControllerCompat IsEnabledMessageCompanion = new ServiceWorkerControllerImpl();

        private LAZY_HOLDER() {
        }
    }
}
