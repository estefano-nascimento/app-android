package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AacUtil;

/* JADX INFO: loaded from: classes6.dex */
final class RtspMediaTrack {
    public final Uri FlutterError;
    public final RtpPayloadFormat IsEnabledMessage;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RtspMediaTrack(androidx.media3.exoplayer.rtsp.RtspHeaders r23, androidx.media3.exoplayer.rtsp.MediaDescription r24, android.net.Uri r25) {
        /*
            Method dump skipped, instruction units count: 1410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.rtsp.RtspMediaTrack.<init>(androidx.media3.exoplayer.rtsp.RtspHeaders, androidx.media3.exoplayer.rtsp.MediaDescription, android.net.Uri):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RtspMediaTrack rtspMediaTrack = (RtspMediaTrack) obj;
        return this.IsEnabledMessage.equals(rtspMediaTrack.IsEnabledMessage) && this.FlutterError.equals(rtspMediaTrack.FlutterError);
    }

    public final int hashCode() {
        return ((this.IsEnabledMessage.hashCode() + 217) * 31) + this.FlutterError.hashCode();
    }

    private static AacUtil.Config FlutterError(String str) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(Util.ColorUtilsCompanion(str));
        Assertions.FlutterError(parsableBitArray.IsEnabledMessage(1) == 0, "Only supports audio mux version 0.");
        Assertions.FlutterError(parsableBitArray.IsEnabledMessage(1) == 1, "Only supports allStreamsSameTimeFraming.");
        parsableBitArray.ColorUtils(6);
        Assertions.FlutterError(parsableBitArray.IsEnabledMessage(4) == 0, "Only supports one program.");
        Assertions.FlutterError(parsableBitArray.IsEnabledMessage(3) == 0, "Only supports one numLayer.");
        try {
            return AacUtil.ColorUtilsCompanion(parsableBitArray, false);
        } catch (ParserException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static byte[] IsEnabledMessageCompanion(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        byte[] bArr = new byte[bArrDecode.length + NalUnitUtil.ColorUtils.length];
        System.arraycopy(NalUnitUtil.ColorUtils, 0, bArr, 0, NalUnitUtil.ColorUtils.length);
        System.arraycopy(bArrDecode, 0, bArr, NalUnitUtil.ColorUtils.length, bArrDecode.length);
        return bArr;
    }
}
