package androidx.media3.exoplayer.rtsp;

import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.exoplayer.rtsp.RtpDataChannel;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class UdpDataSourceRtpDataChannelFactory implements RtpDataChannel.Factory {
    private final long IsEnabledMessage;

    public UdpDataSourceRtpDataChannelFactory(long j) {
        this.IsEnabledMessage = j;
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel.Factory
    public final RtpDataChannel IsEnabledMessageCompanion(int i) throws IOException {
        UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel = new UdpDataSourceRtpDataChannel(this.IsEnabledMessage);
        UdpDataSourceRtpDataChannel udpDataSourceRtpDataChannel2 = new UdpDataSourceRtpDataChannel(this.IsEnabledMessage);
        try {
            udpDataSourceRtpDataChannel.ColorUtilsCompanion(RtpUtils.IsEnabledMessageCompanion(0));
            int iIsEnabledMessage = udpDataSourceRtpDataChannel.IsEnabledMessage();
            boolean z = iIsEnabledMessage % 2 == 0;
            udpDataSourceRtpDataChannel2.ColorUtilsCompanion(RtpUtils.IsEnabledMessageCompanion(z ? iIsEnabledMessage + 1 : iIsEnabledMessage - 1));
            if (z) {
                Assertions.ColorUtilsCompanion(true);
                udpDataSourceRtpDataChannel.FlutterError = udpDataSourceRtpDataChannel2;
                return udpDataSourceRtpDataChannel;
            }
            Assertions.ColorUtilsCompanion(true);
            udpDataSourceRtpDataChannel2.FlutterError = udpDataSourceRtpDataChannel;
            return udpDataSourceRtpDataChannel2;
        } catch (IOException e) {
            DataSourceUtil.ColorUtilsCompanion(udpDataSourceRtpDataChannel);
            DataSourceUtil.ColorUtilsCompanion(udpDataSourceRtpDataChannel2);
            throw e;
        }
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel.Factory
    public final RtpDataChannel.Factory IsEnabledMessage() {
        return new TransferRtpDataChannelFactory(this.IsEnabledMessage);
    }
}
