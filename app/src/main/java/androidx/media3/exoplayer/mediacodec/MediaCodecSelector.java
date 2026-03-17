package androidx.media3.exoplayer.mediacodec;

import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface MediaCodecSelector {
    public static final MediaCodecSelector IsEnabledMessage = new MediaCodecSelector() { // from class: androidx.media3.exoplayer.mediacodec.MediaCodecSelector$$ExternalSyntheticLambda0
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecSelector
        public final List IsEnabledMessageCompanion(String str, boolean z, boolean z2) {
            return MediaCodecUtil.FlutterError(str, z, z2);
        }
    };

    List<MediaCodecInfo> IsEnabledMessageCompanion(String str, boolean z, boolean z2) throws MediaCodecUtil.DecoderQueryException;
}
