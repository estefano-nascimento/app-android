package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;

/* JADX INFO: loaded from: classes6.dex */
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {
    public final boolean ColorUtils;
    public final int IsEnabledMessageCompanion;

    public MediaCodecVideoDecoderException(Throwable th, MediaCodecInfo mediaCodecInfo, Surface surface) {
        super(th, mediaCodecInfo);
        this.IsEnabledMessageCompanion = System.identityHashCode(surface);
        this.ColorUtils = surface == null || surface.isValid();
    }
}
