package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Util;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes6.dex */
public final class ColorInfo {
    static final String ColorUtils;
    static final String ColorUtilsCompanion;
    static final String FlutterError;
    static final String IsEnabledMessage;
    static final String IsEnabledMessageCompanion;
    static final String ToggleMessage;
    public static final ColorInfo WakelockPlusApi;
    public static final ColorInfo WakelockPlusApiCompanion;
    public final byte[] ArtificialStackFrames;
    public final int Messages_gKt;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApiCodec;
    public final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final int WakelockPlusApiCompanioncodec2;

    @Pure
    public static int IsEnabledMessage(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 4) {
            return 10;
        }
        if (i == 13) {
            return 2;
        }
        if (i == 16) {
            return 6;
        }
        if (i != 18) {
            return (i == 6 || i == 7) ? 3 : -1;
        }
        return 7;
    }

    @Pure
    public static int IsEnabledMessageCompanion(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    /* synthetic */ ColorInfo(int i, int i2, int i3, byte[] bArr, int i4, int i5, byte b) {
        this(i, i2, i3, bArr, i4, i5);
    }

    public static final class Builder {
        public int ColorUtils;
        public int ColorUtilsCompanion;
        public int FlutterError;
        public int IsEnabledMessage;
        public byte[] IsEnabledMessageCompanion;
        public int Messages_gKt;

        public /* synthetic */ Builder(ColorInfo colorInfo, byte b) {
            this(colorInfo);
        }

        public Builder() {
            this.ColorUtilsCompanion = -1;
            this.FlutterError = -1;
            this.IsEnabledMessage = -1;
            this.Messages_gKt = -1;
            this.ColorUtils = -1;
        }

        private Builder(ColorInfo colorInfo) {
            this.ColorUtilsCompanion = colorInfo.WakelockPlusApiCompanioncodec2;
            this.FlutterError = colorInfo.ToggleMessageCompanion;
            this.IsEnabledMessage = colorInfo.WakelockPlusApiCodec;
            this.IsEnabledMessageCompanion = colorInfo.ArtificialStackFrames;
            this.Messages_gKt = colorInfo.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.ColorUtils = colorInfo.Messages_gKt;
        }

        public final ColorInfo IsEnabledMessageCompanion() {
            return new ColorInfo(this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.Messages_gKt, this.ColorUtils, (byte) 0);
        }

        public final Builder ColorUtils(int i) {
            this.Messages_gKt = i;
            return this;
        }

        public final Builder FlutterError(int i) {
            this.IsEnabledMessage = i;
            return this;
        }

        public final Builder ColorUtilsCompanion(int i) {
            this.ColorUtilsCompanion = i;
            return this;
        }

        public final Builder IsEnabledMessage(int i) {
            this.FlutterError = i;
            return this;
        }

        public final Builder IsEnabledMessageCompanion(int i) {
            this.ColorUtils = i;
            return this;
        }
    }

    static {
        Builder builder = new Builder();
        builder.ColorUtilsCompanion = 1;
        builder.FlutterError = 2;
        builder.IsEnabledMessage = 3;
        WakelockPlusApi = builder.IsEnabledMessageCompanion();
        Builder builder2 = new Builder();
        builder2.ColorUtilsCompanion = 1;
        builder2.FlutterError = 1;
        builder2.IsEnabledMessage = 2;
        WakelockPlusApiCompanion = builder2.IsEnabledMessageCompanion();
        FlutterError = Util.WakelockPlusApi(0);
        IsEnabledMessage = Util.WakelockPlusApi(1);
        ColorUtilsCompanion = Util.WakelockPlusApi(2);
        IsEnabledMessageCompanion = Util.WakelockPlusApi(3);
        ToggleMessage = Util.WakelockPlusApi(4);
        ColorUtils = Util.WakelockPlusApi(5);
    }

    @EnsuresNonNullIf
    public static boolean ColorUtils(ColorInfo colorInfo) {
        int i;
        int i2;
        int i3;
        int i4;
        if (colorInfo == null) {
            return true;
        }
        int i5 = colorInfo.WakelockPlusApiCompanioncodec2;
        return (i5 == -1 || i5 == 1 || i5 == 2) && ((i = colorInfo.ToggleMessageCompanion) == -1 || i == 2) && (((i2 = colorInfo.WakelockPlusApiCodec) == -1 || i2 == 3) && colorInfo.ArtificialStackFrames == null && (((i3 = colorInfo.Messages_gKt) == -1 || i3 == 8) && ((i4 = colorInfo.WakelockPlusApiCompanionExternalSyntheticLambda0) == -1 || i4 == 8)));
    }

    private ColorInfo(int i, int i2, int i3, byte[] bArr, int i4, int i5) {
        this.WakelockPlusApiCompanioncodec2 = i;
        this.ToggleMessageCompanion = i2;
        this.WakelockPlusApiCodec = i3;
        this.ArtificialStackFrames = bArr;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        this.Messages_gKt = i5;
    }

    public final String IsEnabledMessageCompanion() {
        String string;
        String strIsEnabledMessage = IsEnabledMessage() ? Util.IsEnabledMessage("%s/%s/%s", ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2), ColorUtils(this.ToggleMessageCompanion), FlutterError(this.WakelockPlusApiCodec)) : "NA/NA/NA";
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == -1 || this.Messages_gKt == -1) {
            string = "NA/NA";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            sb.append("/");
            sb.append(this.Messages_gKt);
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strIsEnabledMessage);
        sb2.append("/");
        sb2.append(string);
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.WakelockPlusApiCompanioncodec2 == colorInfo.WakelockPlusApiCompanioncodec2 && this.ToggleMessageCompanion == colorInfo.ToggleMessageCompanion && this.WakelockPlusApiCodec == colorInfo.WakelockPlusApiCodec && Arrays.equals(this.ArtificialStackFrames, colorInfo.ArtificialStackFrames) && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == colorInfo.WakelockPlusApiCompanionExternalSyntheticLambda0 && this.Messages_gKt == colorInfo.Messages_gKt;
    }

    public final int hashCode() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0) {
            int i = this.WakelockPlusApiCompanioncodec2;
            int i2 = this.ToggleMessageCompanion;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ((((((((((i + 527) * 31) + i2) * 31) + this.WakelockPlusApiCodec) * 31) + Arrays.hashCode(this.ArtificialStackFrames)) * 31) + this.WakelockPlusApiCompanionExternalSyntheticLambda0) * 31) + this.Messages_gKt;
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2));
        sb.append(", ");
        sb.append(ColorUtils(this.ToggleMessageCompanion));
        sb.append(", ");
        sb.append(FlutterError(this.WakelockPlusApiCodec));
        sb.append(", ");
        sb.append(this.ArtificialStackFrames != null);
        sb.append(", ");
        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        String string2 = "NA";
        if (i == -1) {
            string = "NA";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            sb2.append("bit Luma");
            string = sb2.toString();
        }
        sb.append(string);
        sb.append(", ");
        int i2 = this.Messages_gKt;
        if (i2 != -1) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i2);
            sb3.append("bit Chroma");
            string2 = sb3.toString();
        }
        sb.append(string2);
        sb.append(")");
        return sb.toString();
    }

    private static String ColorUtilsCompanion(int i) {
        if (i == -1) {
            return "Unset color space";
        }
        if (i == 6) {
            return "BT2020";
        }
        if (i == 1) {
            return "BT709";
        }
        if (i == 2) {
            return "BT601";
        }
        StringBuilder sb = new StringBuilder("Undefined color space ");
        sb.append(i);
        return sb.toString();
    }

    private static String FlutterError(int i) {
        if (i == -1) {
            return "Unset color transfer";
        }
        if (i == 10) {
            return "Gamma 2.2";
        }
        if (i == 1) {
            return "Linear";
        }
        if (i == 2) {
            return "sRGB";
        }
        if (i == 3) {
            return "SDR SMPTE 170M";
        }
        if (i == 6) {
            return "ST2084 PQ";
        }
        if (i == 7) {
            return "HLG";
        }
        StringBuilder sb = new StringBuilder("Undefined color transfer ");
        sb.append(i);
        return sb.toString();
    }

    private static String ColorUtils(int i) {
        if (i == -1) {
            return "Unset color range";
        }
        if (i == 1) {
            return "Full range";
        }
        if (i == 2) {
            return "Limited range";
        }
        StringBuilder sb = new StringBuilder("Undefined color range ");
        sb.append(i);
        return sb.toString();
    }

    public static ColorInfo FlutterError(Bundle bundle) {
        return new ColorInfo(bundle.getInt(FlutterError, -1), bundle.getInt(IsEnabledMessage, -1), bundle.getInt(ColorUtilsCompanion, -1), bundle.getByteArray(IsEnabledMessageCompanion), bundle.getInt(ToggleMessage, -1), bundle.getInt(ColorUtils, -1));
    }

    public final boolean ColorUtils() {
        return !(this.WakelockPlusApiCompanionExternalSyntheticLambda0 == -1 || this.Messages_gKt == -1) || IsEnabledMessage();
    }

    public final boolean IsEnabledMessage() {
        return (this.WakelockPlusApiCompanioncodec2 == -1 || this.ToggleMessageCompanion == -1 || this.WakelockPlusApiCodec == -1) ? false : true;
    }
}
