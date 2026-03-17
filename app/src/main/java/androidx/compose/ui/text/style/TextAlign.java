package androidx.compose.ui.text.style;

import com.qualtrics.digital.EmbeddedFeedbackUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0088\u0001\u000b\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/style/TextAlign;", "", "", "ColorUtils", "(I)I", "", "IsEnabledMessage", "(I)Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class TextAlign {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final int IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FlutterError = 1;
    private static final int WakelockPlusApi = 2;
    private static final int ColorUtils = 3;
    private static final int ColorUtilsCompanion = 4;
    private static final int WakelockPlusApiCompanion = 5;
    private static final int IsEnabledMessage = 6;
    private static final int Messages_gKt = Integer.MIN_VALUE;

    public static int ColorUtils(int i) {
        return i;
    }

    public static final boolean FlutterError(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    private /* synthetic */ TextAlign(int i) {
        this.IsEnabledMessage = i;
    }

    public final String toString() {
        return IsEnabledMessage(this.IsEnabledMessage);
    }

    public static String IsEnabledMessage(int i) {
        if (i == FlutterError) {
            return "Left";
        }
        if (i == WakelockPlusApi) {
            return "Right";
        }
        if (i == ColorUtils) {
            return "Center";
        }
        if (i == ColorUtilsCompanion) {
            return "Justify";
        }
        if (i == WakelockPlusApiCompanion) {
            return "Start";
        }
        if (i == IsEnabledMessage) {
            return EmbeddedFeedbackUtils.END_QUESTIONS_TAG;
        }
        return i == Messages_gKt ? "Unspecified" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/TextAlign$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/TextAlign;", "ColorUtils", "I", "FlutterError", "()I", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int IsEnabledMessage() {
            return TextAlign.FlutterError;
        }

        public static int ColorUtilsCompanion() {
            return TextAlign.WakelockPlusApi;
        }

        public static int FlutterError() {
            return TextAlign.ColorUtils;
        }

        public static int IsEnabledMessageCompanion() {
            return TextAlign.ColorUtilsCompanion;
        }

        public static int WakelockPlusApiCompanion() {
            return TextAlign.WakelockPlusApiCompanion;
        }

        public static int ColorUtils() {
            return TextAlign.IsEnabledMessage;
        }

        public static int ToggleMessageCompanion() {
            return TextAlign.Messages_gKt;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextAlign) && this.IsEnabledMessage == ((TextAlign) obj).IsEnabledMessage;
    }

    public static final /* synthetic */ TextAlign IsEnabledMessageCompanion(int i) {
        return new TextAlign(i);
    }
}
