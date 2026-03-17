package androidx.compose.foundation.pager;

import androidx.compose.foundation.ClipScrollableContainerKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPositionInLayout;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.dynatrace.android.compose.pager.PageChangedCallback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.microsoft.appcenter.analytics.ingestion.models.PageLog;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.reflect.KProperty0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÖ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162#\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 21\u0010!\u001a-\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010\"¢\u0006\u0002\b%¢\u0006\u0002\b&H\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a\u0081\u0001\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010\u0004\u001a\u00020\u000521\u0010!\u001a-\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010\"¢\u0006\u0002\b%¢\u0006\u0002\b&2#\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00182\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100*H\u0003¢\u0006\u0002\u0010-\u001a\u0014\u0010.\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/"}, d2 = {"Pager", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/pager/PagerState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "flingBehavior", "Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;", "userScrollEnabled", "beyondBoundsPageCount", "", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", Constants.KEY, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.INDEX, "", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "pageContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", PageLog.TYPE, "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "Pager-fs30GE4", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/gestures/snapping/SnapFlingBehavior;ZIFLandroidx/compose/foundation/pager/PageSize;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "rememberPagerItemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "pageCount", "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "dragDirectionDetector", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutPagerKt {
    public static final void IsEnabledMessageCompanion(final Modifier modifier, final PagerState pagerState, final PaddingValues paddingValues, final boolean z, final Orientation orientation, final SnapFlingBehavior snapFlingBehavior, final boolean z2, int i, float f, final PageSize pageSize, final NestedScrollConnection nestedScrollConnection, final Function1<? super Integer, ? extends Object> function1, final Alignment.Horizontal horizontal, final Alignment.Vertical vertical, final Function4<? super PagerScope, ? super Integer, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i2, final int i3, final int i4) {
        pagerState.IsEnabledMessageCompanion = new PageChangedCallback(modifier, orientation, true);
        Composer composerFlutterError = composer.FlutterError(-301644943);
        int i5 = (i4 & 128) != 0 ? 0 : i;
        float fFlutterError = (i4 & 256) != 0 ? Dp.FlutterError(0.0f) : f;
        if (i5 < 0) {
            StringBuilder sb = new StringBuilder("beyondBoundsPageCount should be greater than or equal to 0, you selected ");
            sb.append(i5);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        ScrollableDefaults scrollableDefaults = ScrollableDefaults.INSTANCE;
        OverscrollEffect overscrollEffectColorUtils = ScrollableDefaults.ColorUtils(composerFlutterError);
        composerFlutterError.IsEnabledMessage(1320096574);
        boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(pagerState);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = (Function0) new Function0<Integer>() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$pagerItemProvider$1$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Integer invoke() {
                    return Integer.valueOf(pagerState.ToggleMessageCompanion());
                }

                {
                    super(0);
                }
            };
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        final Function0 function0 = (Function0) objICustomTabsCallback_Parcel;
        composerFlutterError.Messages_gKt();
        int i6 = ((i2 >> 3) & 14) | ((i3 >> 9) & 112) | ((i3 << 3) & 896);
        composerFlutterError.IsEnabledMessage(-1372505274);
        final State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(function4, composerFlutterError, (i6 >> 3) & 14);
        final State stateIsEnabledMessageCompanion2 = SnapshotStateKt.IsEnabledMessageCompanion(function1, composerFlutterError, (i6 >> 6) & 14);
        Object[] objArr = {pagerState, stateIsEnabledMessageCompanion, stateIsEnabledMessageCompanion2, function0};
        composerFlutterError.IsEnabledMessage(-568225417);
        int i7 = 0;
        boolean zIsEnabledMessageCompanion2 = false;
        for (int i8 = 4; i7 < i8; i8 = 4) {
            zIsEnabledMessageCompanion2 |= composerFlutterError.IsEnabledMessageCompanion(objArr[i7]);
            i7++;
        }
        PropertyReference0Impl propertyReference0ImplICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion2 || propertyReference0ImplICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            final State stateIsEnabledMessageCompanion3 = SnapshotStateKt.IsEnabledMessageCompanion(SnapshotStateKt.ColorUtils(), new Function0<PagerLayoutIntervalContent>() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$intervalContentState$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final PagerLayoutIntervalContent invoke() {
                    return new PagerLayoutIntervalContent(stateIsEnabledMessageCompanion.getIsEnabledMessage(), stateIsEnabledMessageCompanion2.getIsEnabledMessage(), function0.invoke().intValue());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }
            });
            final State stateIsEnabledMessageCompanion4 = SnapshotStateKt.IsEnabledMessageCompanion(SnapshotStateKt.ColorUtils(), new Function0<PagerLazyLayoutItemProvider>() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$itemProviderState$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final PagerLazyLayoutItemProvider invoke() {
                    PagerLayoutIntervalContent isEnabledMessage = stateIsEnabledMessageCompanion3.getIsEnabledMessage();
                    return new PagerLazyLayoutItemProvider(pagerState, isEnabledMessage, new NearestRangeKeyIndexMap(pagerState.Messages_gKt.getIsEnabledMessageCompanion().getIsEnabledMessage(), isEnabledMessage));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            propertyReference0ImplICustomTabsCallback_Parcel = new PropertyReference0Impl(stateIsEnabledMessageCompanion4) { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public final Object get() {
                    return ((State) this.receiver).getIsEnabledMessage();
                }
            };
            composerFlutterError.FlutterError(propertyReference0ImplICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        composerFlutterError.Messages_gKt();
        KProperty0 kProperty0 = (KProperty0) propertyReference0ImplICustomTabsCallback_Parcel;
        SnapPositionInLayout snapPositionInLayoutColorUtils = PagerStateKt.ColorUtils();
        composerFlutterError.IsEnabledMessage(1320097128);
        boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(pagerState);
        Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion3 || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function0) new Function0<Integer>() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$measurePolicy$1$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final Integer invoke() {
                    return Integer.valueOf(pagerState.ToggleMessageCompanion());
                }

                {
                    super(0);
                }
            };
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composerFlutterError.Messages_gKt();
        final int i9 = i5;
        Function2<LazyLayoutMeasureScope, Constraints, MeasureResult> function2FlutterError = PagerMeasurePolicyKt.FlutterError(kProperty0, pagerState, paddingValues, z, orientation, i5, fFlutterError, pageSize, horizontal, vertical, snapPositionInLayoutColorUtils, (Function0) objICustomTabsCallback_Parcel2, composerFlutterError);
        composerFlutterError.IsEnabledMessage(511388516);
        boolean zIsEnabledMessageCompanion4 = composerFlutterError.IsEnabledMessageCompanion(snapFlingBehavior);
        boolean zIsEnabledMessageCompanion5 = composerFlutterError.IsEnabledMessageCompanion(pagerState);
        Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion4 | zIsEnabledMessageCompanion5) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel3 = new PagerWrapperFlingBehavior(snapFlingBehavior, pagerState);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
        }
        composerFlutterError.Messages_gKt();
        PagerWrapperFlingBehavior pagerWrapperFlingBehavior = (PagerWrapperFlingBehavior) objICustomTabsCallback_Parcel3;
        LazyLayoutSemanticState lazyLayoutSemanticStateIsEnabledMessageCompanion = PagerSemanticsKt.IsEnabledMessageCompanion(pagerState, z, orientation == Orientation.Vertical, composerFlutterError);
        composerFlutterError.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion6 = composerFlutterError.IsEnabledMessageCompanion(pagerState);
        Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion6 || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel4 = new PagerBringIntoViewSpec(pagerState);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
        }
        composerFlutterError.Messages_gKt();
        PagerBringIntoViewSpec pagerBringIntoViewSpec = (PagerBringIntoViewSpec) objICustomTabsCallback_Parcel4;
        Modifier modifierColorUtilsCompanion = ClipScrollableContainerKt.ColorUtilsCompanion(LazyLayoutSemanticsKt.FlutterError(modifier.FlutterError(pagerState.getICustomTabsService_Parcel()).FlutterError(pagerState.getArtificialStackFrames()), kProperty0, lazyLayoutSemanticStateIsEnabledMessageCompanion, orientation, z2, z, composerFlutterError), orientation);
        LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateIsEnabledMessage = PagerBeyondBoundsModifierKt.IsEnabledMessage(pagerState, i9, composerFlutterError);
        LazyLayoutBeyondBoundsInfo wakelockPlusApiCompanioncodec2 = pagerState.getWakelockPlusApiCompanioncodec2();
        LayoutDirection layoutDirection = (LayoutDirection) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi());
        int i10 = MutableVector.IsEnabledMessageCompanion;
        Modifier modifierColorUtilsCompanion2 = OverscrollKt.ColorUtilsCompanion(LazyLayoutBeyondBoundsModifierLocalKt.ColorUtils(modifierColorUtilsCompanion, lazyLayoutBeyondBoundsStateIsEnabledMessage, wakelockPlusApiCompanioncodec2, z, layoutDirection, orientation, z2, composerFlutterError), overscrollEffectColorUtils);
        ScrollableDefaults scrollableDefaults2 = ScrollableDefaults.INSTANCE;
        LazyLayoutKt.IsEnabledMessage(kProperty0, ScrollableKt.IsEnabledMessage(modifierColorUtilsCompanion2, pagerState, orientation, overscrollEffectColorUtils, z2, ScrollableDefaults.IsEnabledMessageCompanion((LayoutDirection) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi()), orientation, z), pagerWrapperFlingBehavior, pagerState.getCoroutineDebuggingKt(), pagerBringIntoViewSpec).FlutterError(SuspendingPointerInputFilterKt.ColorUtils(Modifier.INSTANCE, pagerState, new LazyLayoutPagerKt$dragDirectionDetector$1(pagerState, null))).FlutterError(new NestedScrollElement(nestedScrollConnection, null)), pagerState.getICustomTabsServiceDefault(), function2FlutterError, composerFlutterError, 0, 0);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            final float f2 = fFlutterError;
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    LazyLayoutPagerKt.IsEnabledMessageCompanion(modifier, pagerState, paddingValues, z, orientation, snapFlingBehavior, z2, i9, f2, pageSize, nestedScrollConnection, function1, horizontal, vertical, function4, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1), RecomposeScopeImplKt.IsEnabledMessageCompanion(i3), i4);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }
}
