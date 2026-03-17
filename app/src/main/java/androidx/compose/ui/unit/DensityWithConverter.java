package androidx.compose.ui.unit;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnitType;
import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u0013*\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0019\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0017\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001b\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/unit/DensityWithConverter;", "Landroidx/compose/ui/unit/Density;", "", "p0", "p1", "Landroidx/compose/ui/unit/fontscaling/FontScaleConverter;", "p2", "<init>", "(FFLandroidx/compose/ui/unit/fontscaling/FontScaleConverter;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/TextUnit;", "Landroidx/compose/ui/unit/Dp;", "b_", "(J)F", "FlutterError", "(F)J", "IsEnabledMessageCompanion", "Landroidx/compose/ui/unit/fontscaling/FontScaleConverter;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class DensityWithConverter implements Density {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;
    private final float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FontScaleConverter ColorUtilsCompanion;

    public DensityWithConverter(float f, float f2, FontScaleConverter fontScaleConverter) {
        this.IsEnabledMessageCompanion = f;
        this.FlutterError = f2;
        this.ColorUtilsCompanion = fontScaleConverter;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final long FlutterError(float f) {
        return TextUnitKt.ColorUtilsCompanion(this.ColorUtilsCompanion.ColorUtils(f));
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final float b_(long j) {
        long jColorUtilsCompanion = TextUnit.ColorUtilsCompanion(j);
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (!TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.IsEnabledMessage())) {
            throw new IllegalStateException("Only Sp can convert to Px".toString());
        }
        return Dp.FlutterError(this.ColorUtilsCompanion.IsEnabledMessage(TextUnit.IsEnabledMessage(j)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityWithConverter(IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long IsEnabledMessage(float f) {
        return Density.CC.ColorUtilsCompanion(this, f);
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

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int ColorUtils(float f) {
        return Density.CC.IsEnabledMessage(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int a_(long j) {
        return Density.CC.FlutterError(this, j);
    }

    public final int hashCode() {
        return (((Float.floatToIntBits(this.IsEnabledMessageCompanion) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final float getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof DensityWithConverter)) {
            return false;
        }
        DensityWithConverter densityWithConverter = (DensityWithConverter) p0;
        return Float.compare(this.IsEnabledMessageCompanion, densityWithConverter.IsEnabledMessageCompanion) == 0 && Float.compare(this.FlutterError, densityWithConverter.FlutterError) == 0 && Intrinsics.areEqual(this.ColorUtilsCompanion, densityWithConverter.ColorUtilsCompanion);
    }
}
