package androidx.compose.ui.unit;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0000H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\r\u0088\u0001\u000f\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/unit/Dp;", "", "", "p0", "FlutterError", "(F)F", "", "(FF)I", "IsEnabledMessage", "(F)I", "", "ColorUtilsCompanion", "(F)Ljava/lang/String;", CoreConstants.Wrapper.Type.FLUTTER, "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Dp implements Comparable<Dp> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final float FlutterError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final float IsEnabledMessageCompanion = 0.0f;
    private static final float FlutterError = Float.POSITIVE_INFINITY;
    private static final float ColorUtils = Float.NaN;

    public static float FlutterError(float f) {
        return f;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Dp dp) {
        return Float.compare(this.FlutterError, dp.FlutterError);
    }

    private /* synthetic */ Dp(float f) {
        this.FlutterError = f;
    }

    public static int FlutterError(float f, float f2) {
        return Float.compare(f, f2);
    }

    public final String toString() {
        return ColorUtilsCompanion(this.FlutterError);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/Dp$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static float FlutterError() {
            return Dp.IsEnabledMessageCompanion;
        }

        public static float ColorUtils() {
            return Dp.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static String ColorUtilsCompanion(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f);
        sb.append(".dp");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Dp) && Float.compare(this.FlutterError, ((Dp) obj).FlutterError) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.FlutterError);
    }

    public static int IsEnabledMessage(float f) {
        return Float.floatToIntBits(f);
    }

    public static final boolean ColorUtils(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static final /* synthetic */ Dp IsEnabledMessageCompanion(float f) {
        return new Dp(f);
    }
}
