package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0088\u0001\u000b\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/PlaceholderVerticalAlign;", "", "", "ColorUtilsCompanion", "(I)I", "", "FlutterError", "(I)Ljava/lang/String;", "WakelockPlusApi", "I", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class PlaceholderVerticalAlign {

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FlutterError = 1;
    private static final int ToggleMessage = 2;
    private static final int IsEnabledMessage = 3;
    private static final int ColorUtilsCompanion = 4;
    private static final int ToggleMessageCompanion = 5;
    private static final int ColorUtils = 6;
    private static final int IsEnabledMessageCompanion = 7;

    public static int ColorUtilsCompanion(int i) {
        return i;
    }

    public static final boolean FlutterError(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    public final String toString() {
        return FlutterError(this.FlutterError);
    }

    public static String FlutterError(int i) {
        if (i == FlutterError) {
            return "AboveBaseline";
        }
        if (i == ToggleMessage) {
            return "Top";
        }
        if (i == IsEnabledMessage) {
            return "Bottom";
        }
        if (i == ColorUtilsCompanion) {
            return "Center";
        }
        if (i == ToggleMessageCompanion) {
            return "TextTop";
        }
        if (i == ColorUtils) {
            return "TextBottom";
        }
        return i == IsEnabledMessageCompanion ? "TextCenter" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/PlaceholderVerticalAlign$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/PlaceholderVerticalAlign;", "FlutterError", "I", "ColorUtilsCompanion", "()I", "ColorUtils", "IsEnabledMessage", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "WakelockPlusApi", "ToggleMessage", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ColorUtilsCompanion() {
            return PlaceholderVerticalAlign.FlutterError;
        }

        public static int ToggleMessageCompanion() {
            return PlaceholderVerticalAlign.ToggleMessage;
        }

        public static int IsEnabledMessage() {
            return PlaceholderVerticalAlign.IsEnabledMessage;
        }

        public static int FlutterError() {
            return PlaceholderVerticalAlign.ColorUtilsCompanion;
        }

        public static int WakelockPlusApi() {
            return PlaceholderVerticalAlign.ToggleMessageCompanion;
        }

        public static int ColorUtils() {
            return PlaceholderVerticalAlign.ColorUtils;
        }

        public static int IsEnabledMessageCompanion() {
            return PlaceholderVerticalAlign.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PlaceholderVerticalAlign) && this.FlutterError == ((PlaceholderVerticalAlign) obj).FlutterError;
    }
}
