package androidx.compose.ui.text.input;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0088\u0001\u000b\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/input/ImeAction;", "", "", "ColorUtilsCompanion", "(I)I", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "IsEnabledMessage", "I", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class ImeAction {
    public final int IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int IsEnabledMessageCompanion = 1;
    private static final int ToggleMessageCompanion = 0;
    private static final int FlutterError = 2;
    private static final int Messages_gKt = 3;
    private static final int WakelockPlusApi = 4;
    private static final int WakelockPlusApiCompanion = 5;
    private static final int ColorUtilsCompanion = 6;
    private static final int ColorUtils = 7;

    public static int ColorUtilsCompanion(int i) {
        return i;
    }

    public static final boolean FlutterError(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    private /* synthetic */ ImeAction(int i) {
        this.IsEnabledMessage = i;
    }

    public final String toString() {
        return IsEnabledMessageCompanion(this.IsEnabledMessage);
    }

    public static String IsEnabledMessageCompanion(int i) {
        if (i == ToggleMessageCompanion) {
            return CoreConstants.Wrapper.Name.NONE;
        }
        if (i == IsEnabledMessageCompanion) {
            return "Default";
        }
        if (i == FlutterError) {
            return "Go";
        }
        if (i == Messages_gKt) {
            return "Search";
        }
        if (i == WakelockPlusApi) {
            return "Send";
        }
        if (i == WakelockPlusApiCompanion) {
            return "Previous";
        }
        if (i == ColorUtilsCompanion) {
            return "Next";
        }
        return i == ColorUtils ? "Done" : "Invalid";
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u0010\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/input/ImeAction$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/input/ImeAction;", "IsEnabledMessageCompanion", "I", "FlutterError", "()I", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "Messages_gKt", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int FlutterError() {
            return ImeAction.IsEnabledMessageCompanion;
        }

        public static int ColorUtils() {
            return ImeAction.ToggleMessageCompanion;
        }

        public static int IsEnabledMessageCompanion() {
            return ImeAction.FlutterError;
        }

        public static int Messages_gKt() {
            return ImeAction.Messages_gKt;
        }

        public static int ToggleMessage() {
            return ImeAction.WakelockPlusApi;
        }

        public static int WakelockPlusApiCompanion() {
            return ImeAction.WakelockPlusApiCompanion;
        }

        public static int IsEnabledMessage() {
            return ImeAction.ColorUtilsCompanion;
        }

        public static int ColorUtilsCompanion() {
            return ImeAction.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ImeAction) && this.IsEnabledMessage == ((ImeAction) obj).IsEnabledMessage;
    }

    public static final /* synthetic */ ImeAction FlutterError(int i) {
        return new ImeAction(i);
    }
}
