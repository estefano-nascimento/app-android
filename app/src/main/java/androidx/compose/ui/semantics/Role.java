package androidx.compose.ui.semantics;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b\u0088\u0001\u000b\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/semantics/Role;", "", "", "FlutterError", "(I)I", "", "IsEnabledMessage", "(I)Ljava/lang/String;", "I", "ColorUtilsCompanion", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Role {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ColorUtilsCompanion = 0;
    private static final int IsEnabledMessageCompanion = 1;
    private static final int WakelockPlusApi = 2;
    private static final int WakelockPlusApiCompanion = 3;
    private static final int ToggleMessage = 4;
    private static final int ColorUtils = 5;
    private static final int FlutterError = 6;

    public static int FlutterError(int i) {
        return i;
    }

    public static final boolean IsEnabledMessage(int i, int i2) {
        return i == i2;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/semantics/Role$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/Role;", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "()I", "IsEnabledMessage", "FlutterError", "ColorUtils", "WakelockPlusApiCompanion", "WakelockPlusApi", "Messages_gKt", "ToggleMessage", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int IsEnabledMessageCompanion() {
            return Role.ColorUtilsCompanion;
        }

        public static int IsEnabledMessage() {
            return Role.IsEnabledMessageCompanion;
        }

        public static int Messages_gKt() {
            return Role.WakelockPlusApi;
        }

        public static int FlutterError() {
            return Role.WakelockPlusApiCompanion;
        }

        public static int WakelockPlusApiCompanion() {
            return Role.ToggleMessage;
        }

        public static int ColorUtilsCompanion() {
            return Role.ColorUtils;
        }

        public static int ColorUtils() {
            return Role.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ Role(int i) {
        this.ColorUtilsCompanion = i;
    }

    public final String toString() {
        return IsEnabledMessage(this.ColorUtilsCompanion);
    }

    public static String IsEnabledMessage(int i) {
        if (i == ColorUtilsCompanion) {
            return "Button";
        }
        if (i == IsEnabledMessageCompanion) {
            return "Checkbox";
        }
        if (i == WakelockPlusApi) {
            return "Switch";
        }
        if (i == WakelockPlusApiCompanion) {
            return "RadioButton";
        }
        if (i == ToggleMessage) {
            return "Tab";
        }
        if (i == ColorUtils) {
            return "Image";
        }
        return i == FlutterError ? "DropdownList" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Role) && this.ColorUtilsCompanion == ((Role) obj).ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final /* synthetic */ int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public static final /* synthetic */ Role IsEnabledMessageCompanion(int i) {
        return new Role(i);
    }
}
