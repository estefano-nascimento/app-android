package androidx.media3.exoplayer.upstream;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.TransferListener;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public interface BandwidthMeter {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.BandwidthMeter$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static long IsEnabledMessageCompanion() {
            return C.TIME_UNSET;
        }
    }

    void ColorUtils(Handler handler, EventListener eventListener);

    TransferListener ColorUtilsCompanion();

    long FlutterError();

    void FlutterError(EventListener eventListener);

    long IsEnabledMessageCompanion();

    public interface EventListener {
        void IsEnabledMessageCompanion(int i, long j, long j2);

        public static final class EventDispatcher {
            private final CopyOnWriteArrayList<HandlerAndListener> IsEnabledMessage = new CopyOnWriteArrayList<>();

            public final void IsEnabledMessage(Handler handler, EventListener eventListener) {
                Assertions.FlutterError(handler);
                Assertions.FlutterError(eventListener);
                IsEnabledMessageCompanion(eventListener);
                this.IsEnabledMessage.add(new HandlerAndListener(handler, eventListener));
            }

            public final void IsEnabledMessageCompanion(EventListener eventListener) {
                for (HandlerAndListener handlerAndListener : this.IsEnabledMessage) {
                    if (handlerAndListener.IsEnabledMessageCompanion == eventListener) {
                        handlerAndListener.IsEnabledMessage = true;
                        this.IsEnabledMessage.remove(handlerAndListener);
                    }
                }
            }

            public final void IsEnabledMessage(final int i, final long j, final long j2) {
                for (final HandlerAndListener handlerAndListener : this.IsEnabledMessage) {
                    if (!handlerAndListener.IsEnabledMessage) {
                        handlerAndListener.FlutterError.post(new Runnable() { // from class: androidx.media3.exoplayer.upstream.BandwidthMeter$EventListener$EventDispatcher$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                handlerAndListener.IsEnabledMessageCompanion.IsEnabledMessageCompanion(i, j, j2);
                            }
                        });
                    }
                }
            }

            static final class HandlerAndListener {
                private final Handler FlutterError;
                boolean IsEnabledMessage;
                private final EventListener IsEnabledMessageCompanion;

                public HandlerAndListener(Handler handler, EventListener eventListener) {
                    this.FlutterError = handler;
                    this.IsEnabledMessageCompanion = eventListener;
                }
            }
        }
    }
}
