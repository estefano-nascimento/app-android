package com.squareup.picasso;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
class Stats {
    long ArtificialStackFrames;
    long ColorUtils;
    final Cache ColorUtilsCompanion;
    long FlutterError;
    long IsEnabledMessage;
    long IsEnabledMessageCompanion;
    long Messages_gKt;
    final Handler ToggleMessage;
    int ToggleMessageCompanion;
    final HandlerThread WakelockPlusApi;
    long WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    int WakelockPlusApiCompanionExternalSyntheticLambda0;
    long WakelockPlusApiCompanionExternalSyntheticLambda1;

    Stats(Cache cache) {
        this.ColorUtilsCompanion = cache;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.WakelockPlusApi = handlerThread;
        handlerThread.start();
        Utils.IsEnabledMessage(handlerThread.getLooper());
        this.ToggleMessage = new StatsHandler(handlerThread.getLooper(), this);
    }

    static long IsEnabledMessageCompanion(int i, long j) {
        return j / ((long) i);
    }

    static class StatsHandler extends Handler {
        private final Stats ColorUtilsCompanion;

        StatsHandler(Looper looper, Stats stats) {
            super(looper);
            this.ColorUtilsCompanion = stats;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion++;
                return;
            }
            if (i == 1) {
                this.ColorUtilsCompanion.Messages_gKt++;
                return;
            }
            if (i == 2) {
                Stats stats = this.ColorUtilsCompanion;
                long j = message.arg1;
                int i2 = stats.WakelockPlusApiCompanion + 1;
                stats.WakelockPlusApiCompanion = i2;
                long j2 = stats.WakelockPlusApiCompanionExternalSyntheticLambda1 + j;
                stats.WakelockPlusApiCompanionExternalSyntheticLambda1 = j2;
                stats.ColorUtils = Stats.IsEnabledMessageCompanion(i2, j2);
                return;
            }
            if (i == 3) {
                Stats stats2 = this.ColorUtilsCompanion;
                long j3 = message.arg1;
                stats2.WakelockPlusApiCompanionExternalSyntheticLambda0++;
                long j4 = stats2.ArtificialStackFrames + j3;
                stats2.ArtificialStackFrames = j4;
                stats2.IsEnabledMessage = Stats.IsEnabledMessageCompanion(stats2.WakelockPlusApiCompanion, j4);
                return;
            }
            if (i == 4) {
                Stats stats3 = this.ColorUtilsCompanion;
                Long l = (Long) message.obj;
                stats3.ToggleMessageCompanion++;
                long jLongValue = stats3.WakelockPlusApiCodec + l.longValue();
                stats3.WakelockPlusApiCodec = jLongValue;
                stats3.FlutterError = Stats.IsEnabledMessageCompanion(stats3.ToggleMessageCompanion, jLongValue);
                return;
            }
            Picasso.IsEnabledMessage.post(new Runnable() { // from class: com.squareup.picasso.Stats.StatsHandler.1
                final /* synthetic */ Message ColorUtilsCompanion;

                AnonymousClass1(Message message2) {
                    message = message2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    StringBuilder sb = new StringBuilder("Unhandled stats message.");
                    sb.append(message.what);
                    throw new AssertionError(sb.toString());
                }
            });
        }

        /* JADX INFO: renamed from: com.squareup.picasso.Stats$StatsHandler$1 */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ Message ColorUtilsCompanion;

            AnonymousClass1(Message message2) {
                message = message2;
            }

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb = new StringBuilder("Unhandled stats message.");
                sb.append(message.what);
                throw new AssertionError(sb.toString());
            }
        }
    }
}
