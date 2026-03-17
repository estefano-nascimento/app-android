package androidx.media3.exoplayer.rtsp;

import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.rtsp.RtspMessageChannel;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
interface RtpDataChannel extends DataSource {

    public interface Factory {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.rtsp.RtpDataChannel$Factory$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static Factory ColorUtilsCompanion() {
                return null;
            }
        }

        Factory IsEnabledMessage();

        RtpDataChannel IsEnabledMessageCompanion(int i) throws IOException;
    }

    RtspMessageChannel.InterleavedBinaryDataListener FlutterError();

    int IsEnabledMessage();

    String Messages_gKt();

    boolean WakelockPlusApiCompanion();
}
