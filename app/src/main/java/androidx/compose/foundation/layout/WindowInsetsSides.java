package androidx.compose.foundation.layout;

import com.qualtrics.digital.EmbeddedFeedbackUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\t\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0088\u0001\u0011\u0092\u0001\u00020\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsSides;", "", "p0", "", "ColorUtilsCompanion", "(II)Z", "", "IsEnabledMessage", "(I)I", "FlutterError", "(II)I", "", "(I)Ljava/lang/String;", "WakelockPlusApiCompanioncodec2", "I", "IsEnabledMessageCompanion", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class WindowInsetsSides {

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FlutterError = 8;
    private static final int IsEnabledMessageCompanion = 4;
    private static final int ColorUtilsCompanion = 2;
    private static final int IsEnabledMessage = 1;
    private static final int WakelockPlusApi = 9;
    private static final int ToggleMessageCompanion = 6;
    private static final int ArtificialStackFrames = 16;
    private static final int ColorUtils = 32;
    private static final int ToggleMessage = 10;
    private static final int Messages_gKt = 5;
    private static final int WakelockPlusApiCompanion = 15;
    private static final int WakelockPlusApiCompanionExternalSyntheticLambda0 = 48;

    public static final boolean ColorUtilsCompanion(int i, int i2) {
        return (i & i2) != 0;
    }

    public static final int FlutterError(int i, int i2) {
        return i | i2;
    }

    public static int IsEnabledMessage(int i) {
        return i;
    }

    public static final boolean IsEnabledMessageCompanion(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public static String FlutterError(int i) {
        StringBuilder sb = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb2 = new StringBuilder();
        int i2 = WakelockPlusApi;
        if ((i & i2) == i2) {
            if (sb2.length() > 0) {
                sb2.append('+');
            }
            sb2.append("Start");
        }
        int i3 = ToggleMessage;
        if ((i & i3) == i3) {
            if (sb2.length() > 0) {
                sb2.append('+');
            }
            sb2.append("Left");
        }
        int i4 = ArtificialStackFrames;
        if ((i & i4) == i4) {
            if (sb2.length() > 0) {
                sb2.append('+');
            }
            sb2.append("Top");
        }
        int i5 = ToggleMessageCompanion;
        if ((i & i5) == i5) {
            if (sb2.length() > 0) {
                sb2.append('+');
            }
            sb2.append(EmbeddedFeedbackUtils.END_QUESTIONS_TAG);
        }
        int i6 = Messages_gKt;
        if ((i & i6) == i6) {
            if (sb2.length() > 0) {
                sb2.append('+');
            }
            sb2.append("Right");
        }
        int i7 = ColorUtils;
        if ((i & i7) == i7) {
            if (sb2.length() > 0) {
                sb2.append('+');
            }
            sb2.append("Bottom");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        sb.append(string);
        sb.append(')');
        return sb.toString();
    }

    public final String toString() {
        return FlutterError(this.IsEnabledMessageCompanion);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\u00020\u00048\u0001X\u0081\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\u000b\u001a\u00020\u00048\u0001X\u0081\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001d\u0010\u0005\u001a\u00020\u00048\u0001X\u0081\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\b\u0010\u0007R\u001d\u0010\t\u001a\u00020\u00048\u0001X\u0081\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007R\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\u0007R\u001d\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000e\u0010\u0007R\u001d\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0010\u0010\u0007R\u001d\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\f\u0010\u0007R\u001d\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0013\u0010\u0007\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsSides$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "FlutterError", "I", "()I", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt", "ArtificialStackFrames", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int FlutterError() {
            return WindowInsetsSides.FlutterError;
        }

        public static int IsEnabledMessage() {
            return WindowInsetsSides.IsEnabledMessageCompanion;
        }

        public static int IsEnabledMessageCompanion() {
            return WindowInsetsSides.ColorUtilsCompanion;
        }

        public static int ColorUtils() {
            return WindowInsetsSides.IsEnabledMessage;
        }

        public static int ToggleMessageCompanion() {
            return WindowInsetsSides.WakelockPlusApi;
        }

        public static int ToggleMessage() {
            return WindowInsetsSides.ToggleMessageCompanion;
        }

        public static int ArtificialStackFrames() {
            return WindowInsetsSides.ArtificialStackFrames;
        }

        public static int ColorUtilsCompanion() {
            return WindowInsetsSides.ColorUtils;
        }

        public static int Messages_gKt() {
            return WindowInsetsSides.ToggleMessage;
        }

        public static int WakelockPlusApiCompanion() {
            return WindowInsetsSides.Messages_gKt;
        }

        public static int WakelockPlusApi() {
            return WindowInsetsSides.WakelockPlusApiCompanion;
        }

        public static int WakelockPlusApiCompanionExternalSyntheticLambda0() {
            return WindowInsetsSides.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WindowInsetsSides) && this.IsEnabledMessageCompanion == ((WindowInsetsSides) obj).IsEnabledMessageCompanion;
    }
}
