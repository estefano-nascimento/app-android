package androidx.compose.ui.text.font;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0006\u001a\u00020\b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0088\u0001\u000f\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/font/FontSynthesis;", "", "", "FlutterError", "(I)I", "", "IsEnabledMessage", "(I)Ljava/lang/String;", "", "IsEnabledMessageCompanion", "(I)Z", "ColorUtilsCompanion", "I", "ColorUtils", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class FontSynthesis {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final int ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int IsEnabledMessageCompanion = 0;
    private static final int FlutterError = 1;
    private static final int IsEnabledMessage = 2;
    private static final int ColorUtils = 3;

    public static int FlutterError(int i) {
        return i;
    }

    public static final boolean FlutterError(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    private /* synthetic */ FontSynthesis(int i) {
        this.ColorUtils = i;
    }

    public final String toString() {
        return IsEnabledMessage(this.ColorUtils);
    }

    public static String IsEnabledMessage(int i) {
        if (i == IsEnabledMessageCompanion) {
            return CoreConstants.Wrapper.Name.NONE;
        }
        if (i == FlutterError) {
            return "All";
        }
        if (i == IsEnabledMessage) {
            return "Weight";
        }
        return i == ColorUtils ? "Style" : "Invalid";
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007R\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/font/FontSynthesis$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/FontSynthesis;", "FlutterError", "I", "()I", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ColorUtilsCompanion() {
            return FontSynthesis.IsEnabledMessageCompanion;
        }

        public static int FlutterError() {
            return FontSynthesis.FlutterError;
        }

        public static int IsEnabledMessageCompanion() {
            return FontSynthesis.IsEnabledMessage;
        }

        public static int ColorUtils() {
            return FontSynthesis.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final boolean ColorUtilsCompanion(int i) {
        return i == FlutterError || i == IsEnabledMessage;
    }

    public static final boolean IsEnabledMessageCompanion(int i) {
        return i == FlutterError || i == ColorUtils;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FontSynthesis) && this.ColorUtils == ((FontSynthesis) obj).ColorUtils;
    }

    public static final /* synthetic */ FontSynthesis ColorUtils(int i) {
        return new FontSynthesis(i);
    }
}
