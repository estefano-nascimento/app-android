package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087@\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\u0088\u0001\t\u0092\u0001\u00020\u0005"}, d2 = {"Landroidx/compose/ui/focus/FocusDirection;", "", "", "ColorUtils", "(I)Ljava/lang/String;", "", "FlutterError", "I", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class FocusDirection {
    public final int FlutterError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int WakelockPlusApiCompanion = 1;
    private static final int WakelockPlusApi = 2;
    private static final int IsEnabledMessageCompanion = 3;
    private static final int Messages_gKt = 4;
    private static final int ToggleMessageCompanion = 5;
    private static final int IsEnabledMessage = 6;
    private static final int ColorUtils = 7;
    private static final int ColorUtilsCompanion = 8;

    public static final boolean ColorUtilsCompanion(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    private /* synthetic */ FocusDirection(int i) {
        this.FlutterError = i;
    }

    public final String toString() {
        return ColorUtils(this.FlutterError);
    }

    public static String ColorUtils(int i) {
        if (i == WakelockPlusApiCompanion) {
            return "Next";
        }
        if (i == WakelockPlusApi) {
            return "Previous";
        }
        if (i == IsEnabledMessageCompanion) {
            return "Left";
        }
        if (i == Messages_gKt) {
            return "Right";
        }
        if (i == ToggleMessageCompanion) {
            return "Up";
        }
        if (i == IsEnabledMessage) {
            return "Down";
        }
        if (i == ColorUtils) {
            return "Enter";
        }
        return i == ColorUtilsCompanion ? "Exit" : "Invalid FocusDirection";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\n\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000e\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/focus/FocusDirection$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/focus/FocusDirection;", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "()I", "FlutterError", "ColorUtils", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "Messages_gKt", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ColorUtilsCompanion() {
            return FocusDirection.WakelockPlusApiCompanion;
        }

        public static int WakelockPlusApi() {
            return FocusDirection.WakelockPlusApi;
        }

        public static int FlutterError() {
            return FocusDirection.IsEnabledMessageCompanion;
        }

        public static int WakelockPlusApiCompanion() {
            return FocusDirection.Messages_gKt;
        }

        public static int Messages_gKt() {
            return FocusDirection.ToggleMessageCompanion;
        }

        public static int IsEnabledMessageCompanion() {
            return FocusDirection.IsEnabledMessage;
        }

        public static int IsEnabledMessage() {
            return FocusDirection.ColorUtils;
        }

        public static int ColorUtils() {
            return FocusDirection.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FocusDirection) && this.FlutterError == ((FocusDirection) obj).FlutterError;
    }

    public static final /* synthetic */ FocusDirection IsEnabledMessageCompanion(int i) {
        return new FocusDirection(i);
    }
}
