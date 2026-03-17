package androidx.webkit;

import androidx.webkit.internal.TracingControllerImpl;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TracingController {
    public abstract boolean ColorUtilsCompanion(OutputStream outputStream, Executor executor);

    public abstract boolean IsEnabledMessage();

    public abstract void IsEnabledMessageCompanion(TracingConfig tracingConfig);

    public static TracingController IsEnabledMessageCompanion() {
        return LAZY_HOLDER.FlutterError;
    }

    static class LAZY_HOLDER {
        static final TracingController FlutterError = new TracingControllerImpl();

        private LAZY_HOLDER() {
        }
    }
}
