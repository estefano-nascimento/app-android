package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.rtsp.RtspMessageChannel;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.net.DatagramSocket;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class UdpDataSourceRtpDataChannel implements RtpDataChannel {
    private final UdpDataSource ColorUtilsCompanion;
    UdpDataSourceRtpDataChannel FlutterError;

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel
    public final RtspMessageChannel.InterleavedBinaryDataListener FlutterError() {
        return null;
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel
    public final boolean WakelockPlusApiCompanion() {
        return true;
    }

    public UdpDataSourceRtpDataChannel(long j) {
        this.ColorUtilsCompanion = new UdpDataSource(2000, Ints.checkedCast(j));
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel
    public final String Messages_gKt() {
        int iIsEnabledMessage = IsEnabledMessage();
        Assertions.FlutterError(iIsEnabledMessage != -1);
        return Util.IsEnabledMessage("RTP/AVP;unicast;client_port=%d-%d", Integer.valueOf(iIsEnabledMessage), Integer.valueOf(iIsEnabledMessage + 1));
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel
    public final int IsEnabledMessage() {
        DatagramSocket datagramSocket = this.ColorUtilsCompanion.FlutterError;
        int localPort = datagramSocket == null ? -1 : datagramSocket.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        this.ColorUtilsCompanion.ColorUtils(transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        return this.ColorUtilsCompanion.ColorUtilsCompanion(dataSpec);
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() {
        UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel = this;
        do {
            udpDataSourceRtpDataChannel.ColorUtilsCompanion.ColorUtilsCompanion();
            udpDataSourceRtpDataChannel = udpDataSourceRtpDataChannel.FlutterError;
        } while (udpDataSourceRtpDataChannel != null);
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.ColorUtilsCompanion.ColorUtilsCompanion(bArr, i, i2);
        } catch (UdpDataSource.UdpDataSourceException e) {
            if (e.IsEnabledMessageCompanion == 2002) {
                return -1;
            }
            throw e;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.datasource.DataSource
    public final /* synthetic */ Map ColorUtils() {
        return DataSource.CC.ColorUtils();
    }
}
