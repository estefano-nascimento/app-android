package androidx.media3.exoplayer.rtsp;

import androidx.media3.exoplayer.rtsp.RtpPacketReorderingQueue;
import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
final class RtpPacketReorderingQueue {
    private boolean ColorUtilsCompanion;
    private int FlutterError;
    private final TreeSet<RtpPacketContainer> IsEnabledMessage = new TreeSet<>(new Comparator() { // from class: androidx.media3.exoplayer.rtsp.RtpPacketReorderingQueue$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return RtpPacketReorderingQueue.ColorUtilsCompanion(((RtpPacketReorderingQueue.RtpPacketContainer) obj).IsEnabledMessage.WakelockPlusApiCompanion, ((RtpPacketReorderingQueue.RtpPacketContainer) obj2).IsEnabledMessage.WakelockPlusApiCompanion);
        }
    });
    private int IsEnabledMessageCompanion;

    public RtpPacketReorderingQueue() {
        ColorUtils();
    }

    public final void ColorUtils() {
        synchronized (this) {
            this.IsEnabledMessage.clear();
            this.ColorUtilsCompanion = false;
            this.FlutterError = -1;
            this.IsEnabledMessageCompanion = -1;
        }
    }

    public final boolean FlutterError(RtpPacket rtpPacket, long j) {
        synchronized (this) {
            if (this.IsEnabledMessage.size() >= 5000) {
                throw new IllegalStateException("Queue size limit of 5000 reached.");
            }
            int i = rtpPacket.WakelockPlusApiCompanion;
            if (!this.ColorUtilsCompanion) {
                ColorUtils();
                this.FlutterError = RtpPacket.FlutterError(i);
                this.ColorUtilsCompanion = true;
                RtpPacketContainer rtpPacketContainer = new RtpPacketContainer(rtpPacket, j);
                synchronized (this) {
                    this.IsEnabledMessageCompanion = rtpPacketContainer.IsEnabledMessage.WakelockPlusApiCompanion;
                    this.IsEnabledMessage.add(rtpPacketContainer);
                }
                return true;
            }
            if (Math.abs(ColorUtilsCompanion(i, RtpPacket.IsEnabledMessage(this.IsEnabledMessageCompanion))) < 1000) {
                if (ColorUtilsCompanion(i, this.FlutterError) <= 0) {
                    return false;
                }
                RtpPacketContainer rtpPacketContainer2 = new RtpPacketContainer(rtpPacket, j);
                synchronized (this) {
                    this.IsEnabledMessageCompanion = rtpPacketContainer2.IsEnabledMessage.WakelockPlusApiCompanion;
                    this.IsEnabledMessage.add(rtpPacketContainer2);
                }
                return true;
            }
            this.FlutterError = RtpPacket.FlutterError(i);
            this.IsEnabledMessage.clear();
            RtpPacketContainer rtpPacketContainer3 = new RtpPacketContainer(rtpPacket, j);
            synchronized (this) {
                this.IsEnabledMessageCompanion = rtpPacketContainer3.IsEnabledMessage.WakelockPlusApiCompanion;
                this.IsEnabledMessage.add(rtpPacketContainer3);
            }
            return true;
        }
    }

    public final RtpPacket IsEnabledMessageCompanion(long j) {
        synchronized (this) {
            if (this.IsEnabledMessage.isEmpty()) {
                return null;
            }
            RtpPacketContainer rtpPacketContainerFirst = this.IsEnabledMessage.first();
            int i = rtpPacketContainerFirst.IsEnabledMessage.WakelockPlusApiCompanion;
            if (i != RtpPacket.IsEnabledMessage(this.FlutterError) && j < rtpPacketContainerFirst.IsEnabledMessageCompanion) {
                return null;
            }
            this.IsEnabledMessage.pollFirst();
            this.FlutterError = i;
            return rtpPacketContainerFirst.IsEnabledMessage;
        }
    }

    static final class RtpPacketContainer {
        public final RtpPacket IsEnabledMessage;
        public final long IsEnabledMessageCompanion;

        public RtpPacketContainer(RtpPacket rtpPacket, long j) {
            this.IsEnabledMessage = rtpPacket;
            this.IsEnabledMessageCompanion = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int ColorUtilsCompanion(int i, int i2) {
        int iMin;
        int i3 = i - i2;
        return (Math.abs(i3) <= 1000 || (iMin = (Math.min(i, i2) - Math.max(i, i2)) + 65535) >= 1000) ? i3 : i < i2 ? iMin : -iMin;
    }
}
