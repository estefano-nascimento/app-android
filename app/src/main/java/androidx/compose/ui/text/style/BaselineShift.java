package androidx.compose.ui.text.style;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\n\u0088\u0001\r\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/text/style/BaselineShift;", "", "", "p0", "FlutterError", "(F)F", "", "ColorUtilsCompanion", "(F)I", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "Companion", "multiplier"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class BaselineShift {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final float ColorUtilsCompanion = 0.5f;
    private static final float IsEnabledMessage = -0.5f;
    private static final float FlutterError = 0.0f;

    public static float FlutterError(float f) {
        return f;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/BaselineShift$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/BaselineShift;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "IsEnabledMessageCompanion", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static float IsEnabledMessage() {
            return BaselineShift.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ BaselineShift(float f) {
        this.IsEnabledMessageCompanion = f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof BaselineShift) && Float.compare(this.IsEnabledMessageCompanion, ((BaselineShift) obj).IsEnabledMessageCompanion) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        float f = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("BaselineShift(multiplier=");
        sb.append(f);
        sb.append(')');
        return sb.toString();
    }

    public static int ColorUtilsCompanion(float f) {
        return Float.floatToIntBits(f);
    }

    public static final boolean FlutterError(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static final /* synthetic */ BaselineShift IsEnabledMessageCompanion(float f) {
        return new BaselineShift(f);
    }
}
