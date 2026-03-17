package androidx.media3.exoplayer.rtsp;

import androidx.media3.exoplayer.rtsp.RtpDataChannel;

/* JADX INFO: loaded from: classes6.dex */
final class TransferRtpDataChannelFactory implements RtpDataChannel.Factory {
    private final long IsEnabledMessage;

    public TransferRtpDataChannelFactory(long j) {
        this.IsEnabledMessage = j;
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel.Factory
    public final RtpDataChannel IsEnabledMessageCompanion(int i) {
        TransferRtpDataChannel transferRtpDataChannel = new TransferRtpDataChannel(this.IsEnabledMessage);
        transferRtpDataChannel.ColorUtilsCompanion(RtpUtils.IsEnabledMessageCompanion(i * 2));
        return transferRtpDataChannel;
    }

    @Override // androidx.media3.exoplayer.rtsp.RtpDataChannel.Factory
    public final /* synthetic */ RtpDataChannel.Factory IsEnabledMessage() {
        return RtpDataChannel.Factory.CC.ColorUtilsCompanion();
    }
}
