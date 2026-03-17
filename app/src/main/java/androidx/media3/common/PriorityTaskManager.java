package androidx.media3.common;

import androidx.media3.common.util.Util;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes6.dex */
public final class PriorityTaskManager {
    private final Object IsEnabledMessage = new Object();
    private final PriorityQueue<Integer> ColorUtilsCompanion = new PriorityQueue<>(10, Collections.reverseOrder());
    private int IsEnabledMessageCompanion = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i, int i2) {
            StringBuilder sb = new StringBuilder("Priority too low [priority=");
            sb.append(i);
            sb.append(", highest=");
            sb.append(i2);
            sb.append("]");
            super(sb.toString());
        }
    }

    public final void FlutterError(int i) {
        synchronized (this.IsEnabledMessage) {
            this.ColorUtilsCompanion.add(Integer.valueOf(i));
            this.IsEnabledMessageCompanion = Math.max(this.IsEnabledMessageCompanion, i);
        }
    }

    public final void IsEnabledMessage() throws InterruptedException {
        synchronized (this.IsEnabledMessage) {
            while (this.IsEnabledMessageCompanion != -4000) {
                this.IsEnabledMessage.wait();
            }
        }
    }

    public final void ColorUtils(int i) throws PriorityTooLowException {
        synchronized (this.IsEnabledMessage) {
            if (this.IsEnabledMessageCompanion != i) {
                throw new PriorityTooLowException(i, this.IsEnabledMessageCompanion);
            }
        }
    }

    public final void IsEnabledMessageCompanion(int i) {
        synchronized (this.IsEnabledMessage) {
            this.ColorUtilsCompanion.remove(Integer.valueOf(i));
            this.IsEnabledMessageCompanion = this.ColorUtilsCompanion.isEmpty() ? Integer.MIN_VALUE : ((Integer) Util.ColorUtilsCompanion(this.ColorUtilsCompanion.peek())).intValue();
            this.IsEnabledMessage.notifyAll();
        }
    }
}
