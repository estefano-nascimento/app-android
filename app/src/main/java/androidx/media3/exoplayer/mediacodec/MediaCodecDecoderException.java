package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes6.dex */
public class MediaCodecDecoderException extends DecoderException {
    public final String ColorUtilsCompanion;
    public final MediaCodecInfo FlutterError;
    public final int IsEnabledMessage;

    public MediaCodecDecoderException(Throwable th, MediaCodecInfo mediaCodecInfo) {
        int iFlutterError;
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        String diagnosticInfo = null;
        sb.append(mediaCodecInfo == null ? null : mediaCodecInfo.WakelockPlusApi);
        super(sb.toString(), th);
        this.FlutterError = mediaCodecInfo;
        if (Util.ToggleMessage >= 21 && (th instanceof MediaCodec.CodecException)) {
            diagnosticInfo = ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        this.ColorUtilsCompanion = diagnosticInfo;
        if (Util.ToggleMessage < 23) {
            iFlutterError = Util.FlutterError(diagnosticInfo);
        } else {
            iFlutterError = th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getErrorCode() : 0;
        }
        this.IsEnabledMessage = iFlutterError;
    }
}
