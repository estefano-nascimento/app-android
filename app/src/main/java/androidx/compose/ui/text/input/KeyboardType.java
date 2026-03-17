package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0088\u0001\f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/input/KeyboardType;", "", "", "FlutterError", "(I)I", "", "IsEnabledMessage", "(I)Ljava/lang/String;", "ToggleMessage", "I", "ColorUtilsCompanion", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class KeyboardType {

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ToggleMessageCompanion = 1;
    private static final int ColorUtils = 2;
    private static final int FlutterError = 3;
    private static final int WakelockPlusApi = 4;
    private static final int WakelockPlusApiCompanion = 5;
    private static final int IsEnabledMessageCompanion = 6;
    private static final int Messages_gKt = 7;
    private static final int IsEnabledMessage = 8;
    private static final int ColorUtilsCompanion = 9;

    public static int FlutterError(int i) {
        return i;
    }

    public static final boolean FlutterError(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final String toString() {
        return IsEnabledMessage(this.ColorUtilsCompanion);
    }

    public static String IsEnabledMessage(int i) {
        if (i == ToggleMessageCompanion) {
            return "Text";
        }
        if (i == ColorUtils) {
            return "Ascii";
        }
        if (i == FlutterError) {
            return "Number";
        }
        if (i == WakelockPlusApi) {
            return "Phone";
        }
        if (i == WakelockPlusApiCompanion) {
            return "Uri";
        }
        if (i == IsEnabledMessageCompanion) {
            return "Email";
        }
        if (i == Messages_gKt) {
            return "Password";
        }
        if (i == IsEnabledMessage) {
            return "NumberPassword";
        }
        return i == ColorUtilsCompanion ? "Decimal" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u0010\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/input/KeyboardType$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/input/KeyboardType;", "ColorUtils", "I", "ColorUtilsCompanion", "()I", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "Messages_gKt", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ToggleMessageCompanion() {
            return KeyboardType.ToggleMessageCompanion;
        }

        public static int ColorUtilsCompanion() {
            return KeyboardType.ColorUtils;
        }

        public static int ColorUtils() {
            return KeyboardType.FlutterError;
        }

        public static int WakelockPlusApiCompanion() {
            return KeyboardType.WakelockPlusApi;
        }

        public static int ToggleMessage() {
            return KeyboardType.WakelockPlusApiCompanion;
        }

        public static int IsEnabledMessageCompanion() {
            return KeyboardType.IsEnabledMessageCompanion;
        }

        public static int Messages_gKt() {
            return KeyboardType.Messages_gKt;
        }

        public static int FlutterError() {
            return KeyboardType.IsEnabledMessage;
        }

        public static int IsEnabledMessage() {
            return KeyboardType.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof KeyboardType) && this.ColorUtilsCompanion == ((KeyboardType) obj).ColorUtilsCompanion;
    }
}
