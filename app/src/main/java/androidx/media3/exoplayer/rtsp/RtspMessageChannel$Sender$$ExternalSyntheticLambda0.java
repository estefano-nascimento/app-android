package androidx.media3.exoplayer.rtsp;

import androidx.media3.exoplayer.rtsp.RtspMessageChannel;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class RtspMessageChannel$Sender$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ RtspMessageChannel.Sender ColorUtils;
    public final /* synthetic */ byte[] ColorUtilsCompanion;
    public final /* synthetic */ List IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        RtspMessageChannel.Sender sender = this.ColorUtils;
        try {
            sender.ColorUtils.write(this.ColorUtilsCompanion);
        } catch (Exception unused) {
            if (RtspMessageChannel.this.FlutterError) {
                return;
            }
            RtspMessageChannel.this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    public /* synthetic */ RtspMessageChannel$Sender$$ExternalSyntheticLambda0(RtspMessageChannel.Sender sender, byte[] bArr, List list) {
        this.ColorUtils = sender;
        this.ColorUtilsCompanion = bArr;
        this.IsEnabledMessageCompanion = list;
    }
}
