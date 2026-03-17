package androidx.compose.ui.text.input;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b\u0088\u0001\u000b\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/input/KeyboardCapitalization;", "", "", "FlutterError", "(I)I", "", "IsEnabledMessage", "(I)Ljava/lang/String;", "I", "ColorUtilsCompanion", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class KeyboardCapitalization {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ColorUtilsCompanion = 0;
    private static final int ColorUtils = 1;
    private static final int FlutterError = 2;
    private static final int IsEnabledMessageCompanion = 3;

    public static final boolean ColorUtilsCompanion(int i, int i2) {
        return i == i2;
    }

    public static int FlutterError(int i) {
        return i;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final String toString() {
        return IsEnabledMessage(this.ColorUtilsCompanion);
    }

    public static String IsEnabledMessage(int i) {
        if (i == ColorUtilsCompanion) {
            return CoreConstants.Wrapper.Name.NONE;
        }
        if (i == ColorUtils) {
            return "Characters";
        }
        if (i == FlutterError) {
            return "Words";
        }
        return i == IsEnabledMessageCompanion ? "Sentences" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/input/KeyboardCapitalization$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/input/KeyboardCapitalization;", "ColorUtils", "I", "FlutterError", "()I", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int IsEnabledMessageCompanion() {
            return KeyboardCapitalization.ColorUtilsCompanion;
        }

        public static int FlutterError() {
            return KeyboardCapitalization.ColorUtils;
        }

        public static int ColorUtils() {
            return KeyboardCapitalization.FlutterError;
        }

        public static int ColorUtilsCompanion() {
            return KeyboardCapitalization.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof KeyboardCapitalization) && this.ColorUtilsCompanion == ((KeyboardCapitalization) obj).ColorUtilsCompanion;
    }
}
