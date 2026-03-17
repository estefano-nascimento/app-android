package androidx.compose.material3;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/CaretProperties;", "", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CaretProperties {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    private CaretProperties(float f, float f2) {
        this.FlutterError = f;
        this.IsEnabledMessageCompanion = f2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CaretProperties(FlutterError=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.FlutterError));
        sb.append(", IsEnabledMessageCompanion=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.IsEnabledMessageCompanion));
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (Dp.IsEnabledMessage(this.FlutterError) * 31) + Dp.IsEnabledMessage(this.IsEnabledMessageCompanion);
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getFlutterError() {
        return this.FlutterError;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof CaretProperties)) {
            return false;
        }
        CaretProperties caretProperties = (CaretProperties) p0;
        return Dp.ColorUtils(this.FlutterError, caretProperties.FlutterError) && Dp.ColorUtils(this.IsEnabledMessageCompanion, caretProperties.IsEnabledMessageCompanion);
    }

    public /* synthetic */ CaretProperties(float f, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2);
    }
}
