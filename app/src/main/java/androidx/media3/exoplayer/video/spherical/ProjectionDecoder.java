package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.exoplayer.video.spherical.Projection;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
final class ProjectionDecoder {
    private ProjectionDecoder() {
    }

    public static Projection IsEnabledMessage(byte[] bArr, int i) {
        ArrayList<Projection.Mesh> arrayListColorUtils;
        int iFlutterError;
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        try {
            parsableByteArray.IsEnabledMessageCompanion(4);
            iFlutterError = parsableByteArray.FlutterError();
            Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
            parsableByteArray.ColorUtils = 0;
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        if (iFlutterError != 1886547818) {
            arrayListColorUtils = ColorUtils(parsableByteArray);
        } else {
            parsableByteArray.IsEnabledMessageCompanion(8);
            int i2 = parsableByteArray.ColorUtils;
            int i3 = parsableByteArray.ColorUtilsCompanion;
            while (i2 < i3) {
                int iFlutterError2 = parsableByteArray.FlutterError() + i2;
                if (iFlutterError2 <= i2 || iFlutterError2 > i3) {
                    break;
                }
                int iFlutterError3 = parsableByteArray.FlutterError();
                if (iFlutterError3 != 2037673328 && iFlutterError3 != 1836279920) {
                    Assertions.ColorUtilsCompanion(iFlutterError2 >= 0 && iFlutterError2 <= parsableByteArray.ColorUtilsCompanion);
                    parsableByteArray.ColorUtils = iFlutterError2;
                    i2 = iFlutterError2;
                } else {
                    Assertions.ColorUtilsCompanion(iFlutterError2 >= 0 && iFlutterError2 <= parsableByteArray.IsEnabledMessage.length);
                    parsableByteArray.ColorUtilsCompanion = iFlutterError2;
                    arrayListColorUtils = ColorUtils(parsableByteArray);
                }
            }
            arrayListColorUtils = null;
        }
        if (arrayListColorUtils == null) {
            return null;
        }
        int size = arrayListColorUtils.size();
        if (size == 1) {
            return new Projection(arrayListColorUtils.get(0), i);
        }
        if (size != 2) {
            return null;
        }
        return new Projection(arrayListColorUtils.get(0), arrayListColorUtils.get(1), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList<androidx.media3.exoplayer.video.spherical.Projection$Mesh>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.ArrayList<androidx.media3.exoplayer.video.spherical.Projection.Mesh> ColorUtils(androidx.media3.common.util.ParsableByteArray r27) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.spherical.ProjectionDecoder.ColorUtils(androidx.media3.common.util.ParsableByteArray):java.util.ArrayList");
    }
}
