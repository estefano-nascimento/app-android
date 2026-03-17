package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000  \u00012\u00020\u0001:\u0002 \u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\"\u0010{\u001a\u00020|2\b\b\u0001\u0010}\u001a\u00020\u00032\b\b\u0002\u0010~\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010\u007fJ,\u0010\u0080\u0001\u001a\u00020|2\u0007\u0010\u0081\u0001\u001a\u00020H2\u0007\u0010\u0082\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u0083\u0001\u001a\u00020\u0015H\u0000¢\u0006\u0003\b\u0084\u0001J\u0012\u0010\u0085\u0001\u001a\u00020|2\u0007\u0010\u0086\u0001\u001a\u00020CH\u0002J\u0012\u0010\u0087\u0001\u001a\u00020\b2\u0007\u0010\u0088\u0001\u001a\u00020\bH\u0016J\u001c\u0010\u0089\u0001\u001a\u00020|2\u0007\u0010\u0088\u0001\u001a\u00020\b2\b\b\u0002\u0010B\u001a\u00020CH\u0002J\u0018\u0010\u008a\u0001\u001a\u00020\b2\u0007\u0010\u008b\u0001\u001a\u00020\bH\u0000¢\u0006\u0003\b\u008c\u0001JI\u0010\u008d\u0001\u001a\u00020|2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012-\u0010\u0090\u0001\u001a(\b\u0001\u0012\u0005\u0012\u00030\u0092\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020|0\u0093\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u00010\u0091\u0001¢\u0006\u0003\b\u0095\u0001H\u0096@¢\u0006\u0003\u0010\u0096\u0001J#\u0010\u0097\u0001\u001a\u00020|2\b\b\u0001\u0010}\u001a\u00020\u00032\b\b\u0002\u0010~\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010\u007fJ\u001f\u0010\u0098\u0001\u001a\u00020|2\u0006\u0010}\u001a\u00020\u00032\u0006\u0010~\u001a\u00020\u0003H\u0000¢\u0006\u0003\b\u0099\u0001J\u0012\u0010\u009a\u0001\u001a\u00020|2\u0007\u0010\u0088\u0001\u001a\u00020\bH\u0002J\"\u0010\u009b\u0001\u001a\u00020\u00032\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u0003H\u0000¢\u0006\u0003\b\u009f\u0001R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001aR\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u0010\u0004\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b1\u00100R\u001e\u00102\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0018R\u000e\u00104\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00105\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u00109\u001a\u00020:X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0018R\u0014\u0010>\u001a\u00020?X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010B\u001a\u00020C8F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020H0GX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010I\u001a\u00020J8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bM\u0010N*\u0004\bK\u0010LR\u001e\u0010O\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bP\u00100R\u0014\u0010Q\u001a\u00020RX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u001c\u0010U\u001a\u00020VX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\bW\u0010XR\"\u0010Y\u001a\u0004\u0018\u00010H2\b\u0010\u0014\u001a\u0004\u0018\u00010H@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0014\u0010\\\u001a\u00020]X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010_R\u001a\u0010`\u001a\u00020\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u0018\"\u0004\bb\u0010\u001aR\"\u0010c\u001a\u00020dX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010i\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010k\u001a\u0004\u0018\u00010j2\b\u0010\u0014\u001a\u0004\u0018\u00010j@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0014\u0010n\u001a\u00020oX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bp\u0010qR\u0014\u0010r\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u000e\u0010u\u001a\u00020vX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010w\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bx\u0010tR\u000e\u0010y\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¡\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "firstVisibleItemIndex", "", "firstVisibleItemScrollOffset", "(II)V", "_scrollDeltaBetweenPasses", "Landroidx/compose/animation/core/AnimationState;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "animateScrollScope", "Landroidx/compose/foundation/lazy/LazyListAnimateScrollScope;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "getAwaitLayoutModifier$foundation_release", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "getBeyondBoundsInfo$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "<set-?>", "", "canScrollBackward", "getCanScrollBackward", "()Z", "setCanScrollBackward", "(Z)V", "canScrollBackward$delegate", "Landroidx/compose/runtime/MutableState;", "canScrollForward", "getCanScrollForward", "setCanScrollForward", "canScrollForward$delegate", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope$foundation_release", "()Lkotlinx/coroutines/CoroutineScope;", "setCoroutineScope$foundation_release", "(Lkotlinx/coroutines/CoroutineScope;)V", "currentPrefetchHandle", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "density", "Landroidx/compose/ui/unit/Density;", "getDensity$foundation_release", "()Landroidx/compose/ui/unit/Density;", "setDensity$foundation_release", "(Landroidx/compose/ui/unit/Density;)V", "getFirstVisibleItemIndex", "()I", "getFirstVisibleItemScrollOffset", "hasLookaheadPassOccurred", "getHasLookaheadPassOccurred$foundation_release", "indexToPrefetch", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "internalInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getInternalInteractionSource$foundation_release", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "isScrollInProgress", "itemAnimator", "Landroidx/compose/foundation/lazy/LazyListItemAnimator;", "getItemAnimator$foundation_release", "()Landroidx/compose/foundation/lazy/LazyListItemAnimator;", "layoutInfo", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "getLayoutInfo", "()Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "layoutInfoState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "nearestRange", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/LazyListState;)Ljava/lang/Object;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "numMeasurePasses", "getNumMeasurePasses$foundation_release", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "getPinnedItems$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "()Landroidx/compose/runtime/MutableState;", "postLookaheadLayoutInfo", "getPostLookaheadLayoutInfo$foundation_release", "()Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchingEnabled", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "premeasureConstraints", "Landroidx/compose/ui/unit/Constraints;", "getPremeasureConstraints-msEJaDk$foundation_release", "()J", "setPremeasureConstraints-BRTryo0$foundation_release", "(J)V", "J", "Landroidx/compose/ui/layout/Remeasurement;", "remeasurement", "getRemeasurement$foundation_release", "()Landroidx/compose/ui/layout/Remeasurement;", "remeasurementModifier", "Landroidx/compose/ui/layout/RemeasurementModifier;", "getRemeasurementModifier$foundation_release", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "scrollDeltaBetweenPasses", "getScrollDeltaBetweenPasses$foundation_release", "()F", "scrollPosition", "Landroidx/compose/foundation/lazy/LazyListScrollPosition;", "scrollToBeConsumed", "getScrollToBeConsumed$foundation_release", "scrollableState", "wasScrollingForward", "animateScrollToItem", "", FirebaseAnalytics.Param.INDEX, "scrollOffset", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyMeasureResult", "result", "isLookingAhead", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "cancelPrefetchIfVisibleItemsChanged", "info", "dispatchRawDelta", "delta", "notifyPrefetch", "onScroll", "distance", "onScroll$foundation_release", "scroll", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollToItem", "snapToItemIndexInternal", "snapToItemIndexInternal$foundation_release", "updateScrollDeltaForPostLookahead", "updateScrollPositionIfTheFirstItemWasMoved", "itemProvider", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "firstItemIndex", "updateScrollPositionIfTheFirstItemWasMoved$foundation_release", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyListState implements ScrollableState {
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private static final Saver<LazyListState, ?> WakelockPlusApiCompanionExternalSyntheticLambda0 = ListSaverKt.FlutterError(new Function2<SaverScope, LazyListState, List<? extends Integer>>() { // from class: androidx.compose.foundation.lazy.LazyListState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(SaverScope saverScope, LazyListState lazyListState) {
            return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(lazyListState.WakelockPlusApiCodec.ColorUtilsCompanion()), Integer.valueOf(lazyListState.WakelockPlusApiCodec.IsEnabledMessage())});
        }
    }, new Function1<List<? extends Integer>, LazyListState>() { // from class: androidx.compose.foundation.lazy.LazyListState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final LazyListState invoke(List<Integer> list) {
            return new LazyListState(list.get(0).intValue(), list.get(1).intValue());
        }
    });
    Remeasurement ArtificialStackFrames;
    public Density ColorUtils;
    CoroutineScope ColorUtilsCompanion;
    private final MutableState CoroutineDebuggingKt;
    AnimationState<Float, AnimationVector1D> FlutterError;
    private final AwaitFirstLayoutModifier ICustomTabsCallback;
    private final LazyLayoutBeyondBoundsInfo ICustomTabsCallbackDefault;
    private final LazyLayoutPinnedItemList ICustomTabsCallbackStub;
    private int ICustomTabsCallbackStubProxy;
    private final MutableInteractionSource ICustomTabsCallback_Parcel;
    private final LazyListItemAnimator ICustomTabsService;
    private final MutableState<Unit> ICustomTabsServiceDefault;
    private final ScrollableState ICustomTabsServiceStub;
    private final RemeasurementModifier ICustomTabsServiceStubProxy;
    private final LazyLayoutPrefetchState IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    boolean IsEnabledMessage;
    public final MutableState<LazyListMeasureResult> Messages_gKt;
    public boolean ToggleMessage;
    public int ToggleMessageCompanion;
    LazyListMeasureResult WakelockPlusApi;
    public final LazyListScrollPosition WakelockPlusApiCodec;
    long WakelockPlusApiCompanion;
    float WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final LazyListAnimateScrollScope WakelockPlusApiCompanioncodec2;
    private LazyLayoutPrefetchState.PrefetchHandle _BOUNDARY;
    private final MutableState _CREATION;

    public LazyListState(int i, int i2) {
        LazyListScrollPosition lazyListScrollPosition = new LazyListScrollPosition(i, i2);
        this.WakelockPlusApiCodec = lazyListScrollPosition;
        this.WakelockPlusApiCompanioncodec2 = new LazyListAnimateScrollScope(this);
        this.Messages_gKt = SnapshotStateKt.IsEnabledMessageCompanion(LazyListStateKt.FlutterError, (SnapshotMutationPolicy<LazyListMeasureResult>) SnapshotStateKt.IsEnabledMessageCompanion());
        this.ICustomTabsCallback_Parcel = InteractionSourceKt.FlutterError();
        this.ColorUtils = DensityKt.ColorUtilsCompanion(1.0f, 1.0f);
        this.ICustomTabsServiceStub = ScrollableStateKt.FlutterError(new Function1<Float, Float>() { // from class: androidx.compose.foundation.lazy.LazyListState$scrollableState$1
            public final Float IsEnabledMessageCompanion(float f) {
                return Float.valueOf(-this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(-f));
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Float invoke(Float f) {
                return IsEnabledMessageCompanion(f.floatValue());
            }

            {
                super(1);
            }
        });
        this.ToggleMessage = true;
        this.ICustomTabsCallbackStubProxy = -1;
        this.ICustomTabsServiceStubProxy = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1
            @Override // androidx.compose.ui.layout.RemeasurementModifier
            public final void FlutterError(Remeasurement p0) {
                this.FlutterError.ArtificialStackFrames = p0;
            }

            @Override // androidx.compose.ui.Modifier
            public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
                return Modifier.CC.FlutterError(this, modifier);
            }

            @Override // androidx.compose.ui.Modifier
            public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
                return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
            }

            @Override // androidx.compose.ui.Modifier
            public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
                return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
            }
        };
        this.ICustomTabsCallback = new AwaitFirstLayoutModifier();
        this.ICustomTabsService = new LazyListItemAnimator();
        this.ICustomTabsCallbackDefault = new LazyLayoutBeyondBoundsInfo();
        this.WakelockPlusApiCompanion = ConstraintsKt.IsEnabledMessage(0, 0, 15);
        this.ICustomTabsCallbackStub = new LazyLayoutPinnedItemList();
        lazyListScrollPosition.getColorUtilsCompanion();
        Boolean bool = Boolean.FALSE;
        this.CoroutineDebuggingKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this._CREATION = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.ICustomTabsServiceDefault = SnapshotStateKt.IsEnabledMessageCompanion(Unit.INSTANCE, (SnapshotMutationPolicy<Unit>) SnapshotStateKt.IsEnabledMessageCompanion());
        this.IEngagementSignalsCallback = new LazyLayoutPrefetchState();
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        TwoWayConverter<Float, AnimationVector1D> twoWayConverterToggleMessageCompanion = VectorConvertersKt.ToggleMessageCompanion();
        Float fValueOf = Float.valueOf(0.0f);
        this.FlutterError = AnimationStateKt.IsEnabledMessage(twoWayConverterToggleMessageCompanion, fValueOf, fValueOf);
    }

    public /* synthetic */ LazyListState(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(androidx.compose.foundation.MutatePriority r6, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.LazyListState$scroll$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = (androidx.compose.foundation.lazy.LazyListState$scroll$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.IsEnabledMessageCompanion
            int r8 = r8 + r2
            r0.IsEnabledMessageCompanion = r8
            goto L19
        L14:
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = new androidx.compose.foundation.lazy.LazyListState$scroll$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r6 = r0.ColorUtils
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r6 = r0.IsEnabledMessage
            androidx.compose.foundation.MutatePriority r6 = (androidx.compose.foundation.MutatePriority) r6
            java.lang.Object r2 = r0.FlutterError
            androidx.compose.foundation.lazy.LazyListState r2 = (androidx.compose.foundation.lazy.LazyListState) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r8 = r5.ICustomTabsCallback
            r0.FlutterError = r5
            r0.IsEnabledMessage = r6
            r0.ColorUtils = r7
            r0.IsEnabledMessageCompanion = r4
            java.lang.Object r8 = r8.FlutterError(r0)
            if (r8 != r1) goto L5a
            return r1
        L5a:
            r2 = r5
        L5b:
            androidx.compose.foundation.gestures.ScrollableState r8 = r2.ICustomTabsServiceStub
            r2 = 0
            r0.FlutterError = r2
            r0.IsEnabledMessage = r2
            r0.ColorUtils = r2
            r0.IsEnabledMessageCompanion = r3
            java.lang.Object r6 = r8.ColorUtilsCompanion(r6, r7, r0)
            if (r6 != r1) goto L6d
            return r1
        L6d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListState.ColorUtilsCompanion(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float IsEnabledMessage(float f) {
        return this.ICustomTabsServiceStub.IsEnabledMessage(f);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean ToggleMessage() {
        return this.ICustomTabsServiceStub.ToggleMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean ColorUtils() {
        return ((Boolean) this.CoroutineDebuggingKt.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean FlutterError() {
        return ((Boolean) this._CREATION.getIsEnabledMessage()).booleanValue();
    }

    public final float IsEnabledMessageCompanion(float f) {
        if ((f < 0.0f && !ColorUtils()) || (f > 0.0f && !FlutterError())) {
            return 0.0f;
        }
        if (Math.abs(this.WakelockPlusApiCompanionExternalSyntheticLambda1) > 0.5f) {
            StringBuilder sb = new StringBuilder("entered drag with non-zero pending scroll: ");
            sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            throw new IllegalStateException(sb.toString().toString());
        }
        float f2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1 + f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f2;
        if (Math.abs(f2) > 0.5f) {
            LazyListMeasureResult isEnabledMessage = this.Messages_gKt.getIsEnabledMessage();
            float f3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iRoundToInt = MathKt.roundToInt(f3);
            LazyListMeasureResult lazyListMeasureResult = this.WakelockPlusApi;
            boolean zColorUtils = isEnabledMessage.ColorUtils(iRoundToInt, !this.IsEnabledMessage);
            if (zColorUtils && lazyListMeasureResult != null) {
                zColorUtils = lazyListMeasureResult.ColorUtils(iRoundToInt, true);
            }
            if (zColorUtils) {
                ColorUtils(isEnabledMessage, this.IsEnabledMessage, true);
                ObservableScopeInvalidator.ColorUtilsCompanion(this.ICustomTabsServiceDefault);
                IsEnabledMessage(f3 - this.WakelockPlusApiCompanionExternalSyntheticLambda1, isEnabledMessage);
            } else {
                Remeasurement remeasurement = this.ArtificialStackFrames;
                if (remeasurement != null) {
                    remeasurement.ToggleMessage();
                }
                IsEnabledMessage(f3 - this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.Messages_gKt.getIsEnabledMessage());
            }
        }
        if (Math.abs(this.WakelockPlusApiCompanionExternalSyntheticLambda1) <= 0.5f) {
            return f;
        }
        float f4 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
        return f - f4;
    }

    private final void IsEnabledMessage(float f, LazyListLayoutInfo lazyListLayoutInfo) {
        int wakelockPlusApi;
        LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
        if (this.ToggleMessage && (!lazyListLayoutInfo.ToggleMessage().isEmpty())) {
            boolean z = f < 0.0f;
            if (z) {
                wakelockPlusApi = ((LazyListItemInfo) CollectionsKt.last((List) lazyListLayoutInfo.ToggleMessage())).getWakelockPlusApi() + 1;
            } else {
                wakelockPlusApi = ((LazyListItemInfo) CollectionsKt.first((List) lazyListLayoutInfo.ToggleMessage())).getWakelockPlusApi() - 1;
            }
            if (wakelockPlusApi == this.ICustomTabsCallbackStubProxy || wakelockPlusApi < 0 || wakelockPlusApi >= lazyListLayoutInfo.getWakelockPlusApiCodec()) {
                return;
            }
            if (this.IEngagementSignalsCallbackDefault != z && (prefetchHandle = this._BOUNDARY) != null) {
                prefetchHandle.ColorUtilsCompanion();
            }
            this.IEngagementSignalsCallbackDefault = z;
            this.ICustomTabsCallbackStubProxy = wakelockPlusApi;
            this._BOUNDARY = this.IEngagementSignalsCallback.ColorUtils(wakelockPlusApi, this.WakelockPlusApiCompanion);
        }
    }

    private final void IsEnabledMessageCompanion(LazyListLayoutInfo lazyListLayoutInfo) {
        int wakelockPlusApi;
        if (this.ICustomTabsCallbackStubProxy == -1 || !(!lazyListLayoutInfo.ToggleMessage().isEmpty())) {
            return;
        }
        if (this.IEngagementSignalsCallbackDefault) {
            wakelockPlusApi = ((LazyListItemInfo) CollectionsKt.last((List) lazyListLayoutInfo.ToggleMessage())).getWakelockPlusApi() + 1;
        } else {
            wakelockPlusApi = ((LazyListItemInfo) CollectionsKt.first((List) lazyListLayoutInfo.ToggleMessage())).getWakelockPlusApi() - 1;
        }
        if (this.ICustomTabsCallbackStubProxy != wakelockPlusApi) {
            this.ICustomTabsCallbackStubProxy = -1;
            LazyLayoutPrefetchState.PrefetchHandle prefetchHandle = this._BOUNDARY;
            if (prefetchHandle != null) {
                prefetchHandle.ColorUtilsCompanion();
            }
            this._BOUNDARY = null;
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(LazyListState lazyListState, int i, Continuation continuation) {
        Object objColorUtilsCompanion = LazyAnimateScrollKt.ColorUtilsCompanion(lazyListState.WakelockPlusApiCompanioncodec2, i, 0, lazyListState.ColorUtils, continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    private final void FlutterError(float f) {
        if (f <= this.ColorUtils.IsEnabledMessageCompanion(LazyListStateKt.IsEnabledMessage)) {
            return;
        }
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
        try {
            Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
            try {
                float fFloatValue = this.FlutterError.getIsEnabledMessage().floatValue();
                if (this.FlutterError.IsEnabledMessage) {
                    this.FlutterError = AnimationStateKt.ColorUtilsCompanion(this.FlutterError, fFloatValue - f, 0.0f, 0L, 0L, false, 30);
                    CoroutineScope coroutineScope = this.ColorUtilsCompanion;
                    if (coroutineScope != null) {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$1(this, null), 3, null);
                    }
                } else {
                    FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
                    this.FlutterError = new AnimationState<>(VectorConvertersKt.ToggleMessageCompanion(), Float.valueOf(-f), null, 0L, 0L, false, 60, null);
                    CoroutineScope coroutineScope2 = this.ColorUtilsCompanion;
                    if (coroutineScope2 != null) {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope2, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$2(this, null), 3, null);
                    }
                }
            } finally {
                Snapshot.ColorUtilsCompanion(snapshot_CREATION);
            }
        } finally {
            snapshotFlutterError.ColorUtilsCompanion();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/LazyListState;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/runtime/saveable/Saver;", "IsEnabledMessage", "()Landroidx/compose/runtime/saveable/Saver;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<LazyListState, ?> IsEnabledMessage() {
            return LazyListState.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private void IsEnabledMessageCompanion(boolean z) {
        this.CoroutineDebuggingKt.IsEnabledMessage(Boolean.valueOf(z));
    }

    private void ColorUtils(boolean z) {
        this._CREATION.IsEnabledMessage(Boolean.valueOf(z));
    }

    public static /* synthetic */ Object ColorUtilsCompanion(LazyListState lazyListState, int i, Continuation continuation) {
        Object objColorUtilsCompanion = lazyListState.ColorUtilsCompanion(MutatePriority.Default, new LazyListState$scrollToItem$2(lazyListState, i, 0, null), (Continuation<? super Unit>) continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtils(LazyListMeasureResult lazyListMeasureResult, boolean z, boolean z2) {
        if (!z && this.IsEnabledMessage) {
            this.WakelockPlusApi = lazyListMeasureResult;
            return;
        }
        if (z) {
            this.IsEnabledMessage = true;
        }
        if (z2) {
            this.WakelockPlusApiCodec.IsEnabledMessage(lazyListMeasureResult.WakelockPlusApiCompanion);
        } else {
            this.WakelockPlusApiCodec.IsEnabledMessage(lazyListMeasureResult);
            IsEnabledMessageCompanion(lazyListMeasureResult);
        }
        LazyListMeasuredItem lazyListMeasuredItem = lazyListMeasureResult.ToggleMessageCompanion;
        ColorUtils(((lazyListMeasuredItem == null || lazyListMeasuredItem.getWakelockPlusApi() == 0) && lazyListMeasureResult.WakelockPlusApiCompanion == 0) ? false : true);
        IsEnabledMessageCompanion(lazyListMeasureResult.FlutterError);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 -= lazyListMeasureResult.IsEnabledMessageCompanion;
        this.Messages_gKt.IsEnabledMessage(lazyListMeasureResult);
        if (z) {
            FlutterError(lazyListMeasureResult.getWakelockPlusApiCompanionExternalSyntheticLambda1());
        }
        this.ToggleMessageCompanion++;
    }

    public final void FlutterError(int i, int i2) {
        LazyListScrollPosition lazyListScrollPosition = this.WakelockPlusApiCodec;
        lazyListScrollPosition.FlutterError(i, i2);
        lazyListScrollPosition.ColorUtils = null;
        LazyListItemAnimator lazyListItemAnimator = this.ICustomTabsService;
        lazyListItemAnimator.IsEnabledMessageCompanion.clear();
        lazyListItemAnimator.IsEnabledMessage = LazyLayoutKeyIndexMap.INSTANCE;
        lazyListItemAnimator.ColorUtilsCompanion = -1;
        Remeasurement remeasurement = this.ArtificialStackFrames;
        if (remeasurement != null) {
            remeasurement.ToggleMessage();
        }
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final RemeasurementModifier getICustomTabsServiceStubProxy() {
        return this.ICustomTabsServiceStubProxy;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final LazyLayoutPrefetchState getIEngagementSignalsCallback() {
        return this.IEngagementSignalsCallback;
    }

    public final MutableState<Unit> WakelockPlusApiCompanion() {
        return this.ICustomTabsServiceDefault;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final LazyLayoutPinnedItemList getICustomTabsCallbackStub() {
        return this.ICustomTabsCallbackStub;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final LazyListItemAnimator getICustomTabsService() {
        return this.ICustomTabsService;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final MutableInteractionSource getICustomTabsCallback_Parcel() {
        return this.ICustomTabsCallback_Parcel;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final LazyLayoutBeyondBoundsInfo getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final AwaitFirstLayoutModifier getICustomTabsCallback() {
        return this.ICustomTabsCallback;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LazyListState() {
        int i = 0;
        this(i, i, 3, null);
    }
}
