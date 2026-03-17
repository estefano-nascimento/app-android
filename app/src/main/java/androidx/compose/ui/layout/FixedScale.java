package androidx.compose.ui.layout;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/layout/FixedScale;", "Landroidx/compose/ui/layout/ContentScale;", "", "p0", "<init>", "()V", "Landroidx/compose/ui/geometry/Size;", "p1", "Landroidx/compose/ui/layout/ScaleFactor;", "ColorUtils", "(JJ)J", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FixedScale implements ContentScale {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float FlutterError = 1.0f;

    @Override // androidx.compose.ui.layout.ContentScale
    public final long ColorUtils(long p0, long p1) {
        float f = this.FlutterError;
        return ScaleFactorKt.ColorUtilsCompanion(f, f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FixedScale(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.FlutterError);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof FixedScale) && Float.compare(this.FlutterError, ((FixedScale) p0).FlutterError) == 0;
    }
}
