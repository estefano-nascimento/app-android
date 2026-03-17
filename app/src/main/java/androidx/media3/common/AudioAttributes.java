package androidx.media3.common;

import android.media.AudioAttributes;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioAttributes {
    public static final AudioAttributes IsEnabledMessageCompanion;
    private static final String ToggleMessageCompanion;
    private static final String WakelockPlusApi;
    private static final String WakelockPlusApiCompanion;
    private static final String WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final String WakelockPlusApiCompanioncodec2;
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public AudioAttributesV21 FlutterError;
    public final int IsEnabledMessage;
    public final int Messages_gKt;
    public final int ToggleMessage;

    public static final class Builder {
        public int IsEnabledMessage = 0;
        public int ColorUtils = 0;
        public int IsEnabledMessageCompanion = 1;
        public int FlutterError = 1;
        public int ColorUtilsCompanion = 0;
    }

    public /* synthetic */ AudioAttributes(int i, int i2, int i3, int i4, int i5, byte b) {
        this(i, i2, i3, i4, i5);
    }

    public static final class AudioAttributesV21 {
        public final android.media.AudioAttributes IsEnabledMessage;

        public /* synthetic */ AudioAttributesV21(AudioAttributes audioAttributes, AnonymousClass1 anonymousClass1) {
            this(audioAttributes);
        }

        public AudioAttributesV21(AudioAttributes audioAttributes) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(audioAttributes.ColorUtils).setFlags(audioAttributes.ColorUtilsCompanion).setUsage(audioAttributes.ToggleMessage);
            if (Util.ToggleMessage >= 29) {
                Api29.FlutterError(usage, audioAttributes.IsEnabledMessage);
            }
            if (Util.ToggleMessage >= 32) {
                Api32.IsEnabledMessageCompanion(usage, audioAttributes.Messages_gKt);
            }
            this.IsEnabledMessage = usage.build();
        }
    }

    static {
        Builder builder = new Builder();
        IsEnabledMessageCompanion = new AudioAttributes(builder.IsEnabledMessage, builder.ColorUtils, builder.IsEnabledMessageCompanion, builder.FlutterError, builder.ColorUtilsCompanion, (byte) 0);
        ToggleMessageCompanion = Util.WakelockPlusApi(0);
        WakelockPlusApiCompanion = Util.WakelockPlusApi(1);
        WakelockPlusApiCompanionExternalSyntheticLambda0 = Util.WakelockPlusApi(2);
        WakelockPlusApi = Util.WakelockPlusApi(3);
        WakelockPlusApiCompanioncodec2 = Util.WakelockPlusApi(4);
    }

    private AudioAttributes(int i, int i2, int i3, int i4, int i5) {
        this.ColorUtils = i;
        this.ColorUtilsCompanion = i2;
        this.ToggleMessage = i3;
        this.IsEnabledMessage = i4;
        this.Messages_gKt = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AudioAttributes audioAttributes = (AudioAttributes) obj;
        return this.ColorUtils == audioAttributes.ColorUtils && this.ColorUtilsCompanion == audioAttributes.ColorUtilsCompanion && this.ToggleMessage == audioAttributes.ToggleMessage && this.IsEnabledMessage == audioAttributes.IsEnabledMessage && this.Messages_gKt == audioAttributes.Messages_gKt;
    }

    static final class Api29 {
        private Api29() {
        }

        public static void FlutterError(AudioAttributes.Builder builder, int i) {
            builder.setAllowedCapturePolicy(i);
        }
    }

    static final class Api32 {
        private Api32() {
        }

        public static void IsEnabledMessageCompanion(AudioAttributes.Builder builder, int i) {
            builder.setSpatializationBehavior(i);
        }
    }

    public final int hashCode() {
        return ((((((((this.ColorUtils + 527) * 31) + this.ColorUtilsCompanion) * 31) + this.ToggleMessage) * 31) + this.IsEnabledMessage) * 31) + this.Messages_gKt;
    }
}
