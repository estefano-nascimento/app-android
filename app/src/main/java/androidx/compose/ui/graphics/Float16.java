package androidx.compose.ui.graphics;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\t\b\u0081@\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0088\u0001\u000f\u0092\u0001\u00020\u0006"}, d2 = {"Landroidx/compose/ui/graphics/Float16;", "", "", "p0", "IsEnabledMessage", "(F)S", "", "IsEnabledMessageCompanion", "(S)S", "ColorUtils", "(S)F", "WakelockPlusApiCompanioncodec2", "S", "ColorUtilsCompanion", "Companion", "halfValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Float16 implements Comparable<Float16> {
    private static final float FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final short ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final short IsEnabledMessage = 5120;
    private static final short IsEnabledMessageCompanion = -1025;
    private static final short ColorUtils = 31743;
    private static final short ColorUtilsCompanion = SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL;
    private static final short ToggleMessageCompanion = 1;
    private static final short Messages_gKt = 32256;
    private static final short ToggleMessage = -1024;
    private static final short WakelockPlusApiCompanion = ShortCompanionObject.MIN_VALUE;
    private static final short WakelockPlusApiCompanionExternalSyntheticLambda0 = 31744;
    private static final short ArtificialStackFrames = 0;
    private static final short WakelockPlusApiCodec = Companion.ColorUtils(1.0f);
    private static final short WakelockPlusApi = Companion.ColorUtils(-1.0f);

    public static short IsEnabledMessageCompanion(short s) {
        return s;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Float16 float16) {
        short s = float16.ColorUtilsCompanion;
        short s2 = this.ColorUtilsCompanion;
        if ((s2 & ShortCompanionObject.MAX_VALUE) > 31744) {
            return ((s & ShortCompanionObject.MAX_VALUE) > 31744 ? 1 : 0) ^ 1;
        }
        if ((s & ShortCompanionObject.MAX_VALUE) > 31744) {
            return -1;
        }
        return Intrinsics.compare(Companion.IsEnabledMessageCompanion(s2), Companion.IsEnabledMessageCompanion(s));
    }

    public static short IsEnabledMessage(float f) {
        return Companion.ColorUtils(f);
    }

    public static final float ColorUtils(short s) {
        int i;
        int i2;
        int i3;
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= ErrorCode.YT_SDK_VERIFY_ERROR;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - FlutterError;
                return i4 != 0 ? -fIntBitsToFloat : fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0017\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u00048\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00048\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0015\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0017\u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/Float16$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Float16;", "IsEnabledMessage", "S", "ColorUtilsCompanion", "", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "ColorUtils", "ToggleMessageCompanion", "WakelockPlusApi", "Messages_gKt", "ToggleMessage", "WakelockPlusApiCompanion", "WakelockPlusApiCodec", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ int IsEnabledMessageCompanion(short s) {
            return (s & ShortCompanionObject.MIN_VALUE) != 0 ? 32768 - (s & UShort.MAX_VALUE) : s & UShort.MAX_VALUE;
        }

        private Companion() {
        }

        public static final /* synthetic */ short ColorUtils(float f) {
            int i;
            int iFloatToRawIntBits = Float.floatToRawIntBits(f);
            int i2 = iFloatToRawIntBits >>> 31;
            int i3 = (iFloatToRawIntBits >>> 23) & 255;
            int i4 = 8388607 & iFloatToRawIntBits;
            int i5 = 31;
            int i6 = 0;
            if (i3 != 255) {
                int i7 = i3 + PaymentManager.ERROR_TRANSACTION_CLOSED;
                if (i7 >= 31) {
                    i5 = 49;
                } else if (i7 > 0) {
                    i6 = i4 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i = (((i7 << 10) | i6) + 1) | (i2 << 15);
                        return (short) i;
                    }
                    i5 = i7;
                } else if (i7 >= -10) {
                    int i8 = (8388608 | i4) >> (1 - i7);
                    if ((i8 & 4096) != 0) {
                        i8 += 8192;
                    }
                    i5 = 0;
                    i6 = i8 >> 13;
                } else {
                    i5 = 0;
                }
            } else if (i4 != 0) {
                i6 = 512;
            }
            i = (i2 << 15) | (i5 << 10) | i6;
            return (short) i;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        FlutterError = Float.intBitsToFloat(1056964608);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Float16) && this.ColorUtilsCompanion == ((Float16) obj).ColorUtilsCompanion;
    }

    public final String toString() {
        return String.valueOf(ColorUtils(this.ColorUtilsCompanion));
    }
}
