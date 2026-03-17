package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPositionInLayout;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.FontScaling;
import androidx.compose.ui.unit.IntSize;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000W\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001\u0016\u001a\u0017\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0082\b\u001a/\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u000e2\b\b\u0002\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0!H\u0007¢\u0006\u0002\u0010)\u001a\u0012\u0010*\u001a\u00020\u001f*\u00020$H\u0080@¢\u0006\u0002\u0010+\u001a\u0012\u0010,\u001a\u00020\u001f*\u00020$H\u0080@¢\u0006\u0002\u0010+\u001a\u0014\u0010-\u001a\u00020\u000e*\u00020\b2\u0006\u0010(\u001a\u00020\u000eH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0010\u001a\u00020\u0011X\u0080\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\u0014\"\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017\"\u001e\u0010\u0018\u001a\u00020\u000e*\u00020\u00198BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006."}, d2 = {"DEBUG", "", "DefaultPositionThreshold", "Landroidx/compose/ui/unit/Dp;", "getDefaultPositionThreshold", "()F", CoreConstants.Wrapper.Type.FLUTTER, "EmptyLayoutInfo", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "getEmptyLayoutInfo$annotations", "()V", "getEmptyLayoutInfo", "()Landroidx/compose/foundation/pager/PagerMeasureResult;", "MaxPagesForAnimateScroll", "", "PagesToPrefetch", "SnapAlignmentStartToStart", "Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "getSnapAlignmentStartToStart$annotations", "getSnapAlignmentStartToStart", "()Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "UnitDensity", "androidx/compose/foundation/pager/PagerStateKt$UnitDensity$1", "Landroidx/compose/foundation/pager/PagerStateKt$UnitDensity$1;", "singleAxisViewPort", "Landroidx/compose/foundation/pager/PagerLayoutInfo;", "getSingleAxisViewPort$annotations", "(Landroidx/compose/foundation/pager/PagerLayoutInfo;)V", "getSingleAxisViewPort", "(Landroidx/compose/foundation/pager/PagerLayoutInfo;)I", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "rememberPagerState", "Landroidx/compose/foundation/pager/PagerState;", "initialPage", "initialPageOffsetFraction", "", "pageCount", "(IFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/pager/PagerState;", "animateToNextPage", "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateToPreviousPage", "calculateNewMaxScrollOffset", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerStateKt {
    private static final float FlutterError = Dp.FlutterError(56.0f);
    private static final PagerMeasureResult ColorUtils = new PagerMeasureResult(CollectionsKt.emptyList(), 0, 0, 0, Orientation.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, new MeasureResult() { // from class: androidx.compose.foundation.pager.PagerStateKt$EmptyLayoutInfo$1

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Map<AlignmentLine, Integer> ColorUtilsCompanion = MapsKt.emptyMap();

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        @Override // androidx.compose.ui.layout.MeasureResult
        public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
        public final int getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final Map<AlignmentLine, Integer> Messages_gKt() {
            return this.ColorUtilsCompanion;
        }
    }, false);
    private static final PagerStateKt$UnitDensity$1 IsEnabledMessageCompanion = new Density() { // from class: androidx.compose.foundation.pager.PagerStateKt$UnitDensity$1

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtilsCompanion = 1.0f;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float IsEnabledMessage = 1.0f;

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

        @Override // androidx.compose.ui.unit.FontScaling
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    };
    private static final SnapPositionInLayout ColorUtilsCompanion = new SnapPositionInLayout() { // from class: androidx.compose.foundation.pager.PagerStateKt$$ExternalSyntheticLambda0
        @Override // androidx.compose.foundation.gestures.snapping.SnapPositionInLayout
        public final int ColorUtils(int i, int i2, int i3, int i4, int i5) {
            return PagerStateKt.IsEnabledMessage();
        }
    };

    public static /* synthetic */ int IsEnabledMessage() {
        return 0;
    }

    public static final Object FlutterError(PagerState pagerState, Continuation<? super Unit> continuation) {
        if (pagerState.Messages_gKt.IsEnabledMessageCompanion() + 1 < pagerState.ToggleMessageCompanion()) {
            Object objIsEnabledMessage = PagerState.IsEnabledMessage(pagerState, pagerState.Messages_gKt.IsEnabledMessageCompanion() + 1, continuation);
            return objIsEnabledMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessage : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public static final Object ColorUtilsCompanion(PagerState pagerState, Continuation<? super Unit> continuation) {
        if (pagerState.Messages_gKt.IsEnabledMessageCompanion() - 1 >= 0) {
            Object objIsEnabledMessage = PagerState.IsEnabledMessage(pagerState, pagerState.Messages_gKt.IsEnabledMessageCompanion() - 1, continuation);
            return objIsEnabledMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessage : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ int IsEnabledMessage(PagerMeasureResult pagerMeasureResult, int i) {
        int iToggleMessageCompanion = (((-pagerMeasureResult.getCoroutineDebuggingKt()) + (i * (pagerMeasureResult.getWakelockPlusApiCompanionExternalSyntheticLambda1() + pagerMeasureResult.getWakelockPlusApiCompanioncodec2()))) + pagerMeasureResult.getFlutterError()) - pagerMeasureResult.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        PagerMeasureResult pagerMeasureResult2 = pagerMeasureResult;
        return RangesKt.coerceAtLeast(iToggleMessageCompanion - (pagerMeasureResult2.getWakelockPlusApiCompanionExternalSyntheticLambda0() == Orientation.Vertical ? IntSize.IsEnabledMessageCompanion(pagerMeasureResult2.WakelockPlusApiCompanion()) : IntSize.ColorUtilsCompanion(pagerMeasureResult2.WakelockPlusApiCompanion())), 0);
    }

    public static final SnapPositionInLayout ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static final PagerMeasureResult IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static final float FlutterError() {
        return FlutterError;
    }
}
