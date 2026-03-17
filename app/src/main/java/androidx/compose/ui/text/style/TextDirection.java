package androidx.compose.ui.text.style;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b\u0088\u0001\u000b\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/style/TextDirection;", "", "", "ColorUtilsCompanion", "(I)I", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "I", "FlutterError", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class TextDirection {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final int FlutterError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FlutterError = 1;
    private static final int ToggleMessageCompanion = 2;
    private static final int ColorUtils = 3;
    private static final int IsEnabledMessage = 4;
    private static final int IsEnabledMessageCompanion = 5;
    private static final int Messages_gKt = Integer.MIN_VALUE;

    public static int ColorUtilsCompanion(int i) {
        return i;
    }

    public static final boolean IsEnabledMessageCompanion(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    private /* synthetic */ TextDirection(int i) {
        this.FlutterError = i;
    }

    public final String toString() {
        return IsEnabledMessageCompanion(this.FlutterError);
    }

    public static String IsEnabledMessageCompanion(int i) {
        if (i == FlutterError) {
            return "Ltr";
        }
        if (i == ToggleMessageCompanion) {
            return "Rtl";
        }
        if (i == ColorUtils) {
            return "Content";
        }
        if (i == IsEnabledMessage) {
            return "ContentOrLtr";
        }
        if (i == IsEnabledMessageCompanion) {
            return "ContentOrRtl";
        }
        return i == Messages_gKt ? "Unspecified" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/TextDirection$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/TextDirection;", "ColorUtils", "I", "FlutterError", "()I", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int IsEnabledMessageCompanion() {
            return TextDirection.FlutterError;
        }

        public static int IsEnabledMessage() {
            return TextDirection.ToggleMessageCompanion;
        }

        public static int FlutterError() {
            return TextDirection.ColorUtils;
        }

        public static int ColorUtilsCompanion() {
            return TextDirection.IsEnabledMessage;
        }

        public static int ColorUtils() {
            return TextDirection.IsEnabledMessageCompanion;
        }

        public static int ToggleMessageCompanion() {
            return TextDirection.Messages_gKt;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextDirection) && this.FlutterError == ((TextDirection) obj).FlutterError;
    }

    public static final /* synthetic */ TextDirection ColorUtils(int i) {
        return new TextDirection(i);
    }
}
