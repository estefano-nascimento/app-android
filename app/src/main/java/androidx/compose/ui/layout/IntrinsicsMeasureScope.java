package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JL\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\t2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b*\u00020\u0014H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b*\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u0014*\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u0014*\u00020\u001cH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u0018\u001a\u00020\u0014*\u00020\bH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u001fJ\u0017\u0010\"\u001a\u00020!*\u00020 H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001c*\u00020\u0014H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b$\u0010\u001eJ\u0017\u0010\u0015\u001a\u00020\u001c*\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u001bJ\u0017\u0010%\u001a\u00020 *\u00020!H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b%\u0010#J\u0017\u0010&\u001a\u00020\u0017*\u00020\u0014H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010\u0012\u001a\u00020\u0017*\u00020\u001cH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010'R\u0014\u0010&\u001a\u00020\u001c8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010(R\u0014\u0010\u0015\u001a\u00020\u001c8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010(R\u0014\u0010$\u001a\u00020)8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001a\u0010\u001d\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b$\u0010-\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/layout/IntrinsicsMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "<init>", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/unit/LayoutDirection;)V", "", "", "Landroidx/compose/ui/layout/AlignmentLine;", "p2", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "p3", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/unit/Dp;", "ColorUtils", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "a_", "(J)I", "b_", "(J)F", "", "ColorUtilsCompanion", "(F)F", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "c_", "(J)J", "IsEnabledMessageCompanion", "d_", "FlutterError", "(F)J", "()F", "", "q_", "()Z", "Landroidx/compose/ui/unit/LayoutDirection;", "()Landroidx/compose/ui/unit/LayoutDirection;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IntrinsicsMeasureScope implements MeasureScope, IntrinsicMeasureScope {
    private final /* synthetic */ IntrinsicMeasureScope FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LayoutDirection ColorUtilsCompanion;

    public IntrinsicsMeasureScope(IntrinsicMeasureScope intrinsicMeasureScope, LayoutDirection layoutDirection) {
        this.ColorUtilsCompanion = layoutDirection;
        this.FlutterError = intrinsicMeasureScope;
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final MeasureResult IsEnabledMessage(final int p0, final int p1, final Map<AlignmentLine, Integer> p2, Function1<? super Placeable.PlacementScope, Unit> p3) {
        return new MeasureResult() { // from class: androidx.compose.ui.layout.IntrinsicsMeasureScope$layout$1
            @Override // androidx.compose.ui.layout.MeasureResult
            public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
            public final int getFlutterError() {
                return p0;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
            public final int getColorUtils() {
                return p1;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            public final Map<AlignmentLine, Integer> Messages_gKt() {
                return p2;
            }
        };
    }

    @Override // androidx.compose.ui.unit.Density
    public final long IsEnabledMessage(float f) {
        return this.FlutterError.IsEnabledMessage(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final long FlutterError(float f) {
        return this.FlutterError.FlutterError(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long d_(long j) {
        return this.FlutterError.d_(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float IsEnabledMessageCompanion(float f) {
        return this.FlutterError.IsEnabledMessageCompanion(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float ColorUtils(long j) {
        return this.FlutterError.ColorUtils(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long c_(long j) {
        return this.FlutterError.c_(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float a_(int i) {
        return this.FlutterError.a_(i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float ColorUtilsCompanion(float f) {
        return this.FlutterError.ColorUtilsCompanion(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final float b_(long j) {
        return this.FlutterError.b_(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int ColorUtils(float f) {
        return this.FlutterError.ColorUtils(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int a_(long j) {
        return this.FlutterError.a_(j);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public final boolean q_() {
        return this.FlutterError.q_();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final LayoutDirection getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final float getIsEnabledMessage() {
        return this.FlutterError.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils */
    public final float getIsEnabledMessageCompanion() {
        return this.FlutterError.getIsEnabledMessageCompanion();
    }
}
