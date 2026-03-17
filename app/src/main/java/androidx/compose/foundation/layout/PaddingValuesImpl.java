package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\rJ\u0012\u0010\u000e\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u000e\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\f\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0014\u0010\t\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00028\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesImpl;", "Landroidx/compose/foundation/layout/PaddingValues;", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "IsEnabledMessageCompanion", "()F", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "ColorUtils", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaddingValuesImpl implements PaddingValues {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtils;

    private PaddingValuesImpl(float f, float f2, float f3, float f4) {
        this.IsEnabledMessageCompanion = f;
        this.FlutterError = f2;
        this.ColorUtilsCompanion = f3;
        this.ColorUtils = f4;
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    public final float ColorUtilsCompanion(LayoutDirection p0) {
        return p0 == LayoutDirection.Ltr ? this.IsEnabledMessageCompanion : this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    public final float IsEnabledMessageCompanion(LayoutDirection p0) {
        return p0 == LayoutDirection.Ltr ? this.ColorUtilsCompanion : this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof PaddingValuesImpl)) {
            return false;
        }
        PaddingValuesImpl paddingValuesImpl = (PaddingValuesImpl) p0;
        return Dp.ColorUtils(this.IsEnabledMessageCompanion, paddingValuesImpl.IsEnabledMessageCompanion) && Dp.ColorUtils(this.FlutterError, paddingValuesImpl.FlutterError) && Dp.ColorUtils(this.ColorUtilsCompanion, paddingValuesImpl.ColorUtilsCompanion) && Dp.ColorUtils(this.ColorUtils, paddingValuesImpl.ColorUtils);
    }

    public final int hashCode() {
        return (((((Dp.IsEnabledMessage(this.IsEnabledMessageCompanion) * 31) + Dp.IsEnabledMessage(this.FlutterError)) * 31) + Dp.IsEnabledMessage(this.ColorUtilsCompanion)) * 31) + Dp.IsEnabledMessage(this.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaddingValues(start=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.IsEnabledMessageCompanion));
        sb.append(", top=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.FlutterError));
        sb.append(", end=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtilsCompanion));
        sb.append(", bottom=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtils));
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ PaddingValuesImpl(float f, float f2, float f3, float f4, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4);
    }
}
