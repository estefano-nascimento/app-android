package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class PsshAtomUtil {
    private PsshAtomUtil() {
    }

    public static byte[] IsEnabledMessageCompanion(UUID uuid, byte[] bArr) {
        return IsEnabledMessage(uuid, null, bArr);
    }

    public static byte[] IsEnabledMessage(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom.TYPE_pssh);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        } else {
            byteBufferAllocate.putInt(0);
        }
        return byteBufferAllocate.array();
    }

    public static boolean ColorUtils(byte[] bArr) {
        return ColorUtilsCompanion(bArr) != null;
    }

    public static UUID IsEnabledMessageCompanion(byte[] bArr) {
        PsshAtom psshAtomColorUtilsCompanion = ColorUtilsCompanion(bArr);
        if (psshAtomColorUtilsCompanion == null) {
            return null;
        }
        return psshAtomColorUtilsCompanion.IsEnabledMessage;
    }

    public static int FlutterError(byte[] bArr) {
        PsshAtom psshAtomColorUtilsCompanion = ColorUtilsCompanion(bArr);
        if (psshAtomColorUtilsCompanion == null) {
            return -1;
        }
        return psshAtomColorUtilsCompanion.IsEnabledMessageCompanion;
    }

    public static byte[] ColorUtils(byte[] bArr, UUID uuid) {
        PsshAtom psshAtomColorUtilsCompanion = ColorUtilsCompanion(bArr);
        if (psshAtomColorUtilsCompanion == null) {
            return null;
        }
        if (!uuid.equals(psshAtomColorUtilsCompanion.IsEnabledMessage)) {
            StringBuilder sb = new StringBuilder("UUID mismatch. Expected: ");
            sb.append(uuid);
            sb.append(", got: ");
            sb.append(psshAtomColorUtilsCompanion.IsEnabledMessage);
            sb.append(".");
            Log.ColorUtils("PsshAtomUtil", sb.toString());
            return null;
        }
        return psshAtomColorUtilsCompanion.ColorUtilsCompanion;
    }

    private static PsshAtom ColorUtilsCompanion(byte[] bArr) {
        UUID[] uuidArr;
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        if (parsableByteArray.ColorUtilsCompanion < 32) {
            return null;
        }
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        int i = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        int iFlutterError = parsableByteArray.FlutterError();
        if (iFlutterError != i) {
            StringBuilder sb = new StringBuilder("Advertised atom size (");
            sb.append(iFlutterError);
            sb.append(") does not match buffer size: ");
            sb.append(i);
            Log.ColorUtils("PsshAtomUtil", sb.toString());
            return null;
        }
        int iFlutterError2 = parsableByteArray.FlutterError();
        if (iFlutterError2 != 1886614376) {
            StringBuilder sb2 = new StringBuilder("Atom type is not pssh: ");
            sb2.append(iFlutterError2);
            Log.ColorUtils("PsshAtomUtil", sb2.toString());
            return null;
        }
        int iColorUtilsCompanion = Atom.ColorUtilsCompanion(parsableByteArray.FlutterError());
        if (iColorUtilsCompanion > 1) {
            StringBuilder sb3 = new StringBuilder("Unsupported pssh version: ");
            sb3.append(iColorUtilsCompanion);
            Log.ColorUtils("PsshAtomUtil", sb3.toString());
            return null;
        }
        UUID uuid = new UUID(parsableByteArray.WakelockPlusApi(), parsableByteArray.WakelockPlusApi());
        if (iColorUtilsCompanion == 1) {
            int i_BOUNDARY = parsableByteArray._BOUNDARY();
            uuidArr = new UUID[i_BOUNDARY];
            for (int i2 = 0; i2 < i_BOUNDARY; i2++) {
                uuidArr[i2] = new UUID(parsableByteArray.WakelockPlusApi(), parsableByteArray.WakelockPlusApi());
            }
        } else {
            uuidArr = null;
        }
        int i_BOUNDARY2 = parsableByteArray._BOUNDARY();
        int i3 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        if (i_BOUNDARY2 != i3) {
            StringBuilder sb4 = new StringBuilder("Atom data size (");
            sb4.append(i_BOUNDARY2);
            sb4.append(") does not match the bytes left: ");
            sb4.append(i3);
            Log.ColorUtils("PsshAtomUtil", sb4.toString());
            return null;
        }
        byte[] bArr2 = new byte[i_BOUNDARY2];
        parsableByteArray.IsEnabledMessageCompanion(bArr2, 0, i_BOUNDARY2);
        return new PsshAtom(uuid, iColorUtilsCompanion, bArr2, uuidArr);
    }

    public static final class PsshAtom {
        public final UUID[] ColorUtils;
        public final byte[] ColorUtilsCompanion;
        public final UUID IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        PsshAtom(UUID uuid, int i, byte[] bArr, UUID[] uuidArr) {
            this.IsEnabledMessage = uuid;
            this.IsEnabledMessageCompanion = i;
            this.ColorUtilsCompanion = bArr;
            this.ColorUtils = uuidArr;
        }
    }
}
