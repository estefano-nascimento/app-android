package androidx.media3.exoplayer.rtsp;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.google.common.math.IntMath;

/* JADX INFO: loaded from: classes6.dex */
public final class RtpPacket {
    private static final byte[] WakelockPlusApiCompanionExternalSyntheticLambda0 = new byte[0];
    public final byte[] ColorUtils;
    public final boolean ColorUtilsCompanion;
    public final boolean FlutterError;
    public final byte IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    public final byte Messages_gKt;
    public final int ToggleMessage;
    public final long ToggleMessageCompanion;
    public final byte[] WakelockPlusApi;
    public final int WakelockPlusApiCompanion;
    public final byte WakelockPlusApiCompanioncodec2;

    private /* synthetic */ RtpPacket(Builder builder, byte b) {
        this(builder);
    }

    public static final class Builder {
        boolean ColorUtils;
        byte ColorUtilsCompanion;
        boolean IsEnabledMessage;
        int ToggleMessage;
        long ToggleMessageCompanion;
        int WakelockPlusApiCompanion;
        byte[] FlutterError = RtpPacket.WakelockPlusApiCompanionExternalSyntheticLambda0;
        byte[] IsEnabledMessageCompanion = RtpPacket.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static int IsEnabledMessage(int i) {
        return IntMath.mod(i + 1, C.DEFAULT_BUFFER_SEGMENT_SIZE);
    }

    public static int FlutterError(int i) {
        return IntMath.mod(i - 1, C.DEFAULT_BUFFER_SEGMENT_SIZE);
    }

    private RtpPacket(Builder builder) {
        this.WakelockPlusApiCompanioncodec2 = (byte) 2;
        this.IsEnabledMessageCompanion = builder.IsEnabledMessage;
        this.FlutterError = false;
        this.ColorUtilsCompanion = builder.ColorUtils;
        this.Messages_gKt = builder.ColorUtilsCompanion;
        this.WakelockPlusApiCompanion = builder.ToggleMessage;
        this.ToggleMessageCompanion = builder.ToggleMessageCompanion;
        this.ToggleMessage = builder.WakelockPlusApiCompanion;
        byte[] bArr = builder.FlutterError;
        this.ColorUtils = bArr;
        this.IsEnabledMessage = (byte) (bArr.length / 4);
        this.WakelockPlusApi = builder.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RtpPacket rtpPacket = (RtpPacket) obj;
        return this.Messages_gKt == rtpPacket.Messages_gKt && this.WakelockPlusApiCompanion == rtpPacket.WakelockPlusApiCompanion && this.ColorUtilsCompanion == rtpPacket.ColorUtilsCompanion && this.ToggleMessageCompanion == rtpPacket.ToggleMessageCompanion && this.ToggleMessage == rtpPacket.ToggleMessage;
    }

    public final String toString() {
        return Util.IsEnabledMessage("RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", Byte.valueOf(this.Messages_gKt), Integer.valueOf(this.WakelockPlusApiCompanion), Long.valueOf(this.ToggleMessageCompanion), Integer.valueOf(this.ToggleMessage), Boolean.valueOf(this.ColorUtilsCompanion));
    }

    public static RtpPacket ColorUtils(ParsableByteArray parsableByteArray) {
        byte[] bArr;
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < 12) {
            return null;
        }
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        byte b = bArr2[i];
        int i2 = b & 255;
        byte b2 = (byte) (i2 >> 6);
        byte b3 = 0;
        boolean z = ((i2 >> 5) & 1) == 1;
        byte b4 = (byte) (b & Ascii.SI);
        if (b2 != 2) {
            return null;
        }
        byte[] bArr3 = parsableByteArray.IsEnabledMessage;
        int i3 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i3 + 1;
        byte b5 = bArr3[i3];
        boolean z2 = (((b5 & 255) >> 7) & 1) == 1;
        byte b6 = (byte) (b5 & 127);
        int i_CREATION = parsableByteArray._CREATION();
        long jICustomTabsCallbackDefault = parsableByteArray.ICustomTabsCallbackDefault();
        int iFlutterError = parsableByteArray.FlutterError();
        if (b4 > 0) {
            bArr = new byte[b4 * 4];
            for (int i4 = 0; i4 < b4; i4++) {
                parsableByteArray.IsEnabledMessageCompanion(bArr, i4 * 4, 4);
            }
        } else {
            bArr = WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        byte[] bArr4 = new byte[parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils];
        parsableByteArray.IsEnabledMessageCompanion(bArr4, 0, parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils);
        Builder builder = new Builder();
        builder.IsEnabledMessage = z;
        builder.ColorUtils = z2;
        builder.ColorUtilsCompanion = b6;
        Assertions.ColorUtilsCompanion(i_CREATION >= 0 && i_CREATION <= 65535);
        builder.ToggleMessage = 65535 & i_CREATION;
        builder.ToggleMessageCompanion = jICustomTabsCallbackDefault;
        builder.WakelockPlusApiCompanion = iFlutterError;
        Assertions.FlutterError(bArr);
        builder.FlutterError = bArr;
        Assertions.FlutterError(bArr4);
        builder.IsEnabledMessageCompanion = bArr4;
        return new RtpPacket(builder, b3);
    }

    public final int hashCode() {
        byte b = this.Messages_gKt;
        int i = this.WakelockPlusApiCompanion;
        boolean z = this.ColorUtilsCompanion;
        long j = this.ToggleMessageCompanion;
        return ((((((((b + Ascii.SI) * 31) + i) * 31) + (z ? 1 : 0)) * 31) + ((int) ((j >>> 32) ^ j))) * 31) + this.ToggleMessage;
    }
}
