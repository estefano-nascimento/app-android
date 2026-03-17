package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pools;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: classes6.dex */
public final class AsyncLayoutInflater {
    InflateThread ColorUtils;
    LayoutInflater ColorUtilsCompanion;
    Handler IsEnabledMessage;

    public interface OnInflateFinishedListener {
    }

    /* JADX INFO: renamed from: androidx.asynclayoutinflater.view.AsyncLayoutInflater$1, reason: invalid class name */
    class AnonymousClass1 implements Handler.Callback {
        final /* synthetic */ AsyncLayoutInflater IsEnabledMessageCompanion;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            InflateRequest inflateRequest = (InflateRequest) message.obj;
            if (inflateRequest.ColorUtilsCompanion == null) {
                inflateRequest.ColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion.inflate(inflateRequest.FlutterError, inflateRequest.ColorUtils, false);
            }
            OnInflateFinishedListener onInflateFinishedListener = inflateRequest.IsEnabledMessageCompanion;
            View view = inflateRequest.ColorUtilsCompanion;
            int i = inflateRequest.FlutterError;
            ViewGroup viewGroup = inflateRequest.ColorUtils;
            InflateThread inflateThread = this.IsEnabledMessageCompanion.ColorUtils;
            inflateRequest.IsEnabledMessageCompanion = null;
            inflateRequest.IsEnabledMessage = null;
            inflateRequest.ColorUtils = null;
            inflateRequest.FlutterError = 0;
            inflateRequest.ColorUtilsCompanion = null;
            inflateThread.IsEnabledMessage.release(inflateRequest);
            return true;
        }
    }

    static class InflateRequest {
        ViewGroup ColorUtils;
        View ColorUtilsCompanion;
        int FlutterError;
        AsyncLayoutInflater IsEnabledMessage;
        OnInflateFinishedListener IsEnabledMessageCompanion;

        InflateRequest() {
        }
    }

    static class BasicInflater extends LayoutInflater {
        private static final String[] FlutterError = {"android.widget.", "android.webkit.", "android.app."};

        private BasicInflater(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new BasicInflater(context);
        }

        @Override // android.view.LayoutInflater
        protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            View viewCreateView;
            for (String str2 : FlutterError) {
                try {
                    viewCreateView = createView(str, str2, attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    static class InflateThread extends Thread {
        private static final InflateThread ColorUtilsCompanion;
        private ArrayBlockingQueue<InflateRequest> IsEnabledMessageCompanion = new ArrayBlockingQueue<>(10);
        Pools.SynchronizedPool<InflateRequest> IsEnabledMessage = new Pools.SynchronizedPool<>(10);

        private InflateThread() {
        }

        static {
            InflateThread inflateThread = new InflateThread();
            ColorUtilsCompanion = inflateThread;
            inflateThread.start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    InflateRequest inflateRequestTake = this.IsEnabledMessageCompanion.take();
                    try {
                        inflateRequestTake.ColorUtilsCompanion = inflateRequestTake.IsEnabledMessage.ColorUtilsCompanion.inflate(inflateRequestTake.FlutterError, inflateRequestTake.ColorUtils, false);
                    } catch (RuntimeException unused) {
                    }
                    Message.obtain(inflateRequestTake.IsEnabledMessage.IsEnabledMessage, 0, inflateRequestTake).sendToTarget();
                } catch (InterruptedException unused2) {
                }
            }
        }
    }
}
