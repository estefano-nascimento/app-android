package androidx.camera.view;

import android.view.OrientationEventListener;
import androidx.camera.view.RotationProvider;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class RotationProvider {
    final Map<Listener, ListenerWrapper> ColorUtils;
    final Object FlutterError;
    boolean IsEnabledMessage;
    final OrientationEventListener IsEnabledMessageCompanion;

    public interface Listener {
        void ColorUtilsCompanion(int i);
    }

    static int FlutterError(int i) {
        if (i >= 315 || i < 45) {
            return 0;
        }
        if (i >= 225) {
            return 1;
        }
        return i >= 135 ? 2 : 3;
    }

    /* JADX INFO: renamed from: androidx.camera.view.RotationProvider$1, reason: invalid class name */
    class AnonymousClass1 extends OrientationEventListener {
        final /* synthetic */ RotationProvider FlutterError;
        private int IsEnabledMessage;

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            final int iFlutterError;
            ArrayList<ListenerWrapper> arrayList;
            if (i == -1 || this.IsEnabledMessage == (iFlutterError = RotationProvider.FlutterError(i))) {
                return;
            }
            this.IsEnabledMessage = iFlutterError;
            synchronized (this.FlutterError.FlutterError) {
                arrayList = new ArrayList(this.FlutterError.ColorUtils.values());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            for (final ListenerWrapper listenerWrapper : arrayList) {
                listenerWrapper.IsEnabledMessageCompanion.execute(new Runnable() { // from class: androidx.camera.view.RotationProvider$ListenerWrapper$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        RotationProvider.ListenerWrapper listenerWrapper2 = listenerWrapper;
                        int i2 = iFlutterError;
                        if (listenerWrapper2.FlutterError.get()) {
                            listenerWrapper2.ColorUtils.ColorUtilsCompanion(i2);
                        }
                    }
                });
            }
        }
    }

    public final boolean IsEnabledMessageCompanion(Executor executor, Listener listener) {
        synchronized (this.FlutterError) {
            if (!this.IsEnabledMessageCompanion.canDetectOrientation() && !this.IsEnabledMessage) {
                return false;
            }
            this.ColorUtils.put(listener, new ListenerWrapper(listener, executor));
            this.IsEnabledMessageCompanion.enable();
            return true;
        }
    }

    static class ListenerWrapper {
        final Listener ColorUtils;
        final AtomicBoolean FlutterError = new AtomicBoolean(true);
        final Executor IsEnabledMessageCompanion;

        ListenerWrapper(Listener listener, Executor executor) {
            this.ColorUtils = listener;
            this.IsEnabledMessageCompanion = executor;
        }
    }
}
