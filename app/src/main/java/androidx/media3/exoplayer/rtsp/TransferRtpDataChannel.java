package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.BaseDataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.rtsp.RtspMessageChannel;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
final class TransferRtpDataChannel extends BaseDataSource implements RtpDataChannel, RtspMessageChannel.InterleavedBinaryDataListener {
    private final LinkedBlockingQueue<byte[]> ColorUtilsCompanion;
    private final long FlutterError;
    private byte[] IsEnabledMessage;
    private int IsEnabledMessageCompanion;

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() {
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel
    public final RtspMessageChannel.InterleavedBinaryDataListener FlutterError() {
        return this;
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return null;
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel
    public final boolean WakelockPlusApiCompanion() {
        return false;
    }

    public TransferRtpDataChannel(long j) {
        super(true);
        this.FlutterError = j;
        this.ColorUtilsCompanion = new LinkedBlockingQueue<>();
        this.IsEnabledMessage = new byte[0];
        this.IsEnabledMessageCompanion = -1;
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel
    public final String Messages_gKt() {
        Assertions.FlutterError(this.IsEnabledMessageCompanion != -1);
        return Util.IsEnabledMessage("RTP/AVP/TCP;unicast;interleaved=%d-%d", Integer.valueOf(this.IsEnabledMessageCompanion), Integer.valueOf(this.IsEnabledMessageCompanion + 1));
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) {
        this.IsEnabledMessageCompanion = dataSpec.WakelockPlusApi.getPort();
        return -1L;
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int iMin = Math.min(i2, this.IsEnabledMessage.length);
        System.arraycopy(this.IsEnabledMessage, 0, bArr, i, iMin);
        byte[] bArr2 = this.IsEnabledMessage;
        this.IsEnabledMessage = Arrays.copyOfRange(bArr2, iMin, bArr2.length);
        if (iMin == i2) {
            return iMin;
        }
        try {
            byte[] bArrPoll = this.ColorUtilsCompanion.poll(this.FlutterError, TimeUnit.MILLISECONDS);
            if (bArrPoll == null) {
                return -1;
            }
            int iMin2 = Math.min(i2 - iMin, bArrPoll.length);
            System.arraycopy(bArrPoll, 0, bArr, i + iMin, iMin2);
            if (iMin2 < bArrPoll.length) {
                this.IsEnabledMessage = Arrays.copyOfRange(bArrPoll, iMin2, bArrPoll.length);
            }
            return iMin + iMin2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }

    @Override // androidx.media3.exoplayer.rtsp.RtspMessageChannel.InterleavedBinaryDataListener
    public final void IsEnabledMessageCompanion(byte[] bArr) {
        this.ColorUtilsCompanion.add(bArr);
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel
    public final int IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
