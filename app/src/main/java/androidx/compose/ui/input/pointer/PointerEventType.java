package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u0088\u0001\u0007\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerEventType;", "", "", "ToggleMessage", "I", "ColorUtils", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class PointerEventType {

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int WakelockPlusApiCompanion = 0;
    private static final int IsEnabledMessageCompanion = 1;
    private static final int ColorUtils = 2;
    private static final int IsEnabledMessage = 3;
    private static final int FlutterError = 4;
    private static final int ColorUtilsCompanion = 5;
    private static final int ToggleMessageCompanion = 6;

    public static final boolean ColorUtils(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerEventType$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/input/pointer/PointerEventType;", "FlutterError", "I", "ColorUtilsCompanion", "()I", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int Messages_gKt() {
            return PointerEventType.WakelockPlusApiCompanion;
        }

        public static int ColorUtils() {
            return PointerEventType.IsEnabledMessageCompanion;
        }

        public final int IsEnabledMessageCompanion() {
            return PointerEventType.ColorUtils;
        }

        public static int FlutterError() {
            return PointerEventType.IsEnabledMessage;
        }

        public static int ColorUtilsCompanion() {
            return PointerEventType.FlutterError;
        }

        public static int IsEnabledMessage() {
            return PointerEventType.ColorUtilsCompanion;
        }

        public static int ToggleMessage() {
            return PointerEventType.ToggleMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = this.ColorUtils;
        if (i == IsEnabledMessageCompanion) {
            return "Press";
        }
        if (i == ColorUtils) {
            return "Release";
        }
        if (i == IsEnabledMessage) {
            return "Move";
        }
        if (i == FlutterError) {
            return "Enter";
        }
        if (i == ColorUtilsCompanion) {
            return "Exit";
        }
        return i == ToggleMessageCompanion ? "Scroll" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PointerEventType) && this.ColorUtils == ((PointerEventType) obj).ColorUtils;
    }
}
