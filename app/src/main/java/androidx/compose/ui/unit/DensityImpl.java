package androidx.compose.ui.unit;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.FontScaling;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014"}, d2 = {"Landroidx/compose/ui/unit/DensityImpl;", "Landroidx/compose/ui/unit/Density;", "", "p0", "p1", "<init>", "(FF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DensityImpl implements Density {

    /* JADX INFO: renamed from: IsEnabledMessage */
    private final float ColorUtils;
    private final float IsEnabledMessageCompanion;

    public DensityImpl(float f, float f2) {
        this.ColorUtils = f;
        this.IsEnabledMessageCompanion = f2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long IsEnabledMessage(float f) {
        return Density.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ long FlutterError(float f) {
        return FontScaling.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long d_(long j) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float IsEnabledMessageCompanion(float f) {
        return Density.CC.IsEnabledMessageCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtils(long j) {
        return Density.CC.IsEnabledMessage((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long c_(long j) {
        return Density.CC.ColorUtils((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float a_(int i) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtilsCompanion(float f) {
        return Density.CC.ColorUtils(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ float b_(long j) {
        return FontScaling.CC.IsEnabledMessageCompanion(this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int ColorUtils(float f) {
        return Density.CC.IsEnabledMessage(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int a_(long j) {
        return Density.CC.FlutterError(this, j);
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.ColorUtils) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof DensityImpl)) {
            return false;
        }
        DensityImpl densityImpl = (DensityImpl) p0;
        return Float.compare(this.ColorUtils, densityImpl.ColorUtils) == 0 && Float.compare(this.IsEnabledMessageCompanion, densityImpl.IsEnabledMessageCompanion) == 0;
    }
}
