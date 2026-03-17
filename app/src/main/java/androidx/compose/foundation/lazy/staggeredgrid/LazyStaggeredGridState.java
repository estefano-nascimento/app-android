package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ¬\u00012\u00020\u0001:\u0002¬\u0001B\u001b\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u0017\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ%\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00032\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0003H\u0086@¢\u0006\u0003\u0010\u0089\u0001J$\u0010\u008a\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u008b\u0001\u001a\u00020C2\t\b\u0002\u0010\u008c\u0001\u001a\u00020\u0015H\u0000¢\u0006\u0003\b\u008d\u0001J\u0013\u0010\u008e\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u008f\u0001\u001a\u00020>H\u0002J\u001a\u0010\u0090\u0001\u001a\u00030\u0086\u00012\u000e\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020\u00030\u0092\u0001H\u0002J\u0012\u0010\u0093\u0001\u001a\u00020t2\u0007\u0010\u0094\u0001\u001a\u00020tH\u0016J\u001a\u0010\u0095\u0001\u001a\u00020\u00072\u0007\u0010\u0096\u0001\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u0003H\u0002J\u001e\u0010\u0097\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0094\u0001\u001a\u00020t2\t\b\u0002\u0010\u008f\u0001\u001a\u00020>H\u0002J\u0012\u0010\u0098\u0001\u001a\u00020t2\u0007\u0010\u0099\u0001\u001a\u00020tH\u0002JK\u0010\u009a\u0001\u001a\u00030\u0086\u00012\b\u0010\u009b\u0001\u001a\u00030\u009c\u00012.\u0010\u009d\u0001\u001a)\b\u0001\u0012\u0005\u0012\u00030\u009f\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0086\u00010 \u0001\u0012\u0007\u0012\u0005\u0018\u00010¡\u00010\u009e\u0001¢\u0006\u0003\b¢\u0001H\u0096@¢\u0006\u0003\u0010£\u0001J%\u0010¤\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00032\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0003H\u0086@¢\u0006\u0003\u0010\u0089\u0001J\"\u0010¥\u0001\u001a\u00020\u00072\b\u0010¦\u0001\u001a\u00030§\u00012\u0007\u0010¨\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b©\u0001J'\u0010ª\u0001\u001a\u00030\u0086\u0001*\u00030\u009f\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0007\u0010\u0088\u0001\u001a\u00020\u0003H\u0000¢\u0006\u0003\b«\u0001R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001aR\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u00020%X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b.\u0010,R\u0011\u0010/\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0018R\u001a\u00104\u001a\u00020\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0018\"\u0004\b6\u0010\u001aR\u0014\u00107\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b8\u0010,R\u0014\u00109\u001a\u00020:X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010=\u001a\u00020>8F¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020C0BX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010D\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010,\"\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020IX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u001b\u0010L\u001a\u00020M8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bP\u0010Q*\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010,R\u0014\u0010T\u001a\u00020UX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0014\u0010X\u001a\u00020YX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u001c\u0010\\\u001a\u00020]X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b^\u0010_R\u000e\u0010`\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010a\u001a\u00020bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u001a\u0010e\u001a\u00020\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0018\"\u0004\bg\u0010\u001aR\"\u0010i\u001a\u0004\u0018\u00010h2\b\u0010\u0014\u001a\u0004\u0018\u00010h@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bj\u0010kR\u0014\u0010l\u001a\u00020mX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bn\u0010oR\u0014\u0010p\u001a\u00020qX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u001e\u0010u\u001a\u00020t2\u0006\u0010\u0014\u001a\u00020t@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bv\u0010wR\u000e\u0010x\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010y\u001a\u0004\u0018\u00010zX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R!\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u00ad\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "initialFirstVisibleItemIndex", "", "initialFirstVisibleItemOffset", "(II)V", "initialFirstVisibleItems", "", "initialFirstVisibleOffsets", "([I[I)V", "animateScrollScope", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridAnimateScrollScope;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "getAwaitLayoutModifier$foundation_release", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "getBeyondBoundsInfo$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "<set-?>", "", "canScrollBackward", "getCanScrollBackward", "()Z", "setCanScrollBackward", "(Z)V", "canScrollBackward$delegate", "Landroidx/compose/runtime/MutableState;", "canScrollForward", "getCanScrollForward", "setCanScrollForward", "canScrollForward$delegate", "currentItemPrefetchHandles", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "density", "Landroidx/compose/ui/unit/Density;", "getDensity$foundation_release", "()Landroidx/compose/ui/unit/Density;", "setDensity$foundation_release", "(Landroidx/compose/ui/unit/Density;)V", "firstVisibleItemIndex", "getFirstVisibleItemIndex", "()I", "firstVisibleItemScrollOffset", "getFirstVisibleItemScrollOffset", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "isScrollInProgress", "isVertical", "isVertical$foundation_release", "setVertical$foundation_release", "laneCount", "getLaneCount$foundation_release", "laneInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "getLaneInfo$foundation_release", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "layoutInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "getLayoutInfo", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "layoutInfoState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "measurePassCount", "getMeasurePassCount$foundation_release", "setMeasurePassCount$foundation_release", "(I)V", "mutableInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getMutableInteractionSource$foundation_release", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "nearestRange", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)Ljava/lang/Object;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "numOfItemsToTeleport", "getNumOfItemsToTeleport", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "getPinnedItems$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "placementAnimator", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemPlacementAnimator;", "getPlacementAnimator$foundation_release", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemPlacementAnimator;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "()Landroidx/compose/runtime/MutableState;", "prefetchBaseIndex", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchingEnabled", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "Landroidx/compose/ui/layout/Remeasurement;", "remeasurement", "getRemeasurement$foundation_release", "()Landroidx/compose/ui/layout/Remeasurement;", "remeasurementModifier", "Landroidx/compose/ui/layout/RemeasurementModifier;", "getRemeasurementModifier$foundation_release", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "scrollPosition", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "getScrollPosition$foundation_release", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "", "scrollToBeConsumed", "getScrollToBeConsumed$foundation_release", "()F", "scrollableState", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "getSlots$foundation_release", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "setSlots$foundation_release", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;)V", "spanProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "getSpanProvider$foundation_release", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "setSpanProvider$foundation_release", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;)V", "animateScrollToItem", "", FirebaseAnalytics.Param.INDEX, "scrollOffset", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyMeasureResult", "result", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "cancelPrefetchIfVisibleItemsChanged", "info", "clearLeftoverPrefetchHandles", "prefetchHandlesUsed", "", "dispatchRawDelta", "delta", "fillNearestIndices", "itemIndex", "notifyPrefetch", "onScroll", "distance", "scroll", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollToItem", "updateScrollPositionIfTheFirstItemWasMoved", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "firstItemIndex", "updateScrollPositionIfTheFirstItemWasMoved$foundation_release", "snapToItemInternal", "snapToItemInternal$foundation_release", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridState implements ScrollableState {
    private final AwaitFirstLayoutModifier ArtificialStackFrames;
    boolean ColorUtils;
    private final MutableState CoroutineDebuggingKt;
    final MutableState<LazyStaggeredGridMeasureResult> FlutterError;
    private final LazyLayoutBeyondBoundsInfo ICustomTabsCallback;
    private final Map<Integer, LazyLayoutPrefetchState.PrefetchHandle> ICustomTabsCallbackDefault;
    private final MutableState<Unit> ICustomTabsCallbackStub;
    private final LazyStaggeredGridItemPlacementAnimator ICustomTabsCallbackStubProxy;
    private final MutableInteractionSource ICustomTabsCallback_Parcel;
    private final LazyLayoutPinnedItemList ICustomTabsService;
    private int ICustomTabsServiceDefault;
    private final ScrollableState ICustomTabsServiceStub;
    private final LazyLayoutPrefetchState ICustomTabsService_Parcel;
    private final RemeasurementModifier IEngagementSignalsCallbackDefault;
    public Density IsEnabledMessage;
    public boolean Messages_gKt;
    public int ToggleMessage;
    float ToggleMessageCompanion;
    final LazyStaggeredGridScrollPosition WakelockPlusApi;
    private final LazyStaggeredGridAnimateScrollScope WakelockPlusApiCodec;
    Remeasurement WakelockPlusApiCompanion;
    LazyStaggeredGridSlots WakelockPlusApiCompanionExternalSyntheticLambda1;
    LazyStaggeredGridSpanProvider WakelockPlusApiCompanioncodec2;
    private final MutableState _BOUNDARY;
    private final LazyStaggeredGridLaneInfo _CREATION;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    public static final int ColorUtilsCompanion = 8;
    private static final Saver<LazyStaggeredGridState, Object> WakelockPlusApiCompanionExternalSyntheticLambda0 = ListSaverKt.FlutterError(new Function2<SaverScope, LazyStaggeredGridState, List<? extends int[]>>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final List<int[]> invoke(SaverScope saverScope, LazyStaggeredGridState lazyStaggeredGridState) {
            return CollectionsKt.listOf((Object[]) new int[][]{lazyStaggeredGridState.getWakelockPlusApi().IsEnabledMessage(), lazyStaggeredGridState.getWakelockPlusApi().FlutterError()});
        }
    }, new Function1<List<? extends int[]>, LazyStaggeredGridState>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final LazyStaggeredGridState invoke(List<int[]> list) {
            return new LazyStaggeredGridState(list.get(0), list.get(1), null);
        }
    });

    private LazyStaggeredGridState(int[] iArr, int[] iArr2) {
        LazyStaggeredGridScrollPosition lazyStaggeredGridScrollPosition = new LazyStaggeredGridScrollPosition(iArr, iArr2, new LazyStaggeredGridState$scrollPosition$1(this));
        this.WakelockPlusApi = lazyStaggeredGridScrollPosition;
        this.FlutterError = SnapshotStateKt.IsEnabledMessageCompanion(LazyStaggeredGridMeasureResultKt.IsEnabledMessage(), (SnapshotMutationPolicy<LazyStaggeredGridMeasureResult>) SnapshotStateKt.IsEnabledMessageCompanion());
        this._CREATION = new LazyStaggeredGridLaneInfo();
        Boolean bool = Boolean.FALSE;
        this.CoroutineDebuggingKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this._BOUNDARY = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.WakelockPlusApiCodec = new LazyStaggeredGridAnimateScrollScope(this);
        this.IEngagementSignalsCallbackDefault = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$remeasurementModifier$1
            @Override // androidx.compose.ui.layout.RemeasurementModifier
            public final void FlutterError(Remeasurement p0) {
                this.IsEnabledMessage.WakelockPlusApiCompanion = p0;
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
        this.ArtificialStackFrames = new AwaitFirstLayoutModifier();
        this.ICustomTabsCallback = new LazyLayoutBeyondBoundsInfo();
        this.Messages_gKt = true;
        this.ICustomTabsService_Parcel = new LazyLayoutPrefetchState();
        this.ICustomTabsServiceStub = ScrollableStateKt.FlutterError(new Function1<Float, Float>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollableState$1
            public final Float ColorUtils(float f) {
                return Float.valueOf(-LazyStaggeredGridState.FlutterError(this.IsEnabledMessage, -f));
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Float invoke(Float f) {
                return ColorUtils(f.floatValue());
            }

            {
                super(1);
            }
        });
        this.ICustomTabsServiceDefault = -1;
        this.ICustomTabsCallbackDefault = new LinkedHashMap();
        this.IsEnabledMessage = DensityKt.ColorUtilsCompanion(1.0f, 1.0f);
        this.ICustomTabsCallback_Parcel = InteractionSourceKt.FlutterError();
        this.ICustomTabsService = new LazyLayoutPinnedItemList();
        this.ICustomTabsCallbackStubProxy = new LazyStaggeredGridItemPlacementAnimator();
        lazyStaggeredGridScrollPosition.getMessages_gKt();
        this.ICustomTabsCallbackStub = SnapshotStateKt.IsEnabledMessageCompanion(Unit.INSTANCE, (SnapshotMutationPolicy<Unit>) SnapshotStateKt.IsEnabledMessageCompanion());
    }

    public LazyStaggeredGridState(int i, int i2) {
        this(new int[]{i}, new int[]{i2});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean ColorUtils() {
        return ((Boolean) this.CoroutineDebuggingKt.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean FlutterError() {
        return ((Boolean) this._BOUNDARY.getIsEnabledMessage()).booleanValue();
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
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.IsEnabledMessageCompanion
            int r8 = r8 + r2
            r0.IsEnabledMessageCompanion = r8
            goto L19
        L14:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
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
            java.lang.Object r6 = r0.FlutterError
            androidx.compose.foundation.MutatePriority r6 = (androidx.compose.foundation.MutatePriority) r6
            java.lang.Object r2 = r0.IsEnabledMessage
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r8 = r5.ArtificialStackFrames
            r0.IsEnabledMessage = r5
            r0.FlutterError = r6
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
            r0.IsEnabledMessage = r2
            r0.FlutterError = r2
            r0.ColorUtils = r2
            r0.IsEnabledMessageCompanion = r3
            java.lang.Object r6 = r8.ColorUtilsCompanion(r6, r7, r0)
            if (r6 != r1) goto L6d
            return r1
        L6d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.ColorUtilsCompanion(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean ToggleMessage() {
        return this.ICustomTabsServiceStub.ToggleMessage();
    }

    public final void IsEnabledMessageCompanion(ScrollScope scrollScope, int i, int i2) {
        LazyStaggeredGridItemInfo lazyStaggeredGridItemInfoColorUtilsCompanion = LazyStaggeredGridMeasureResultKt.ColorUtilsCompanion(this.FlutterError.getIsEnabledMessage(), i);
        if (lazyStaggeredGridItemInfoColorUtilsCompanion != null) {
            boolean z = this.ColorUtils;
            long _creation = lazyStaggeredGridItemInfoColorUtilsCompanion.get_CREATION();
            scrollScope.IsEnabledMessageCompanion((z ? IntOffset.ToggleMessageCompanion(_creation) : IntOffset.ColorUtilsCompanion(_creation)) + i2);
        } else {
            this.WakelockPlusApi.ColorUtilsCompanion(i, i2);
            Remeasurement remeasurement = this.WakelockPlusApiCompanion;
            if (remeasurement != null) {
                remeasurement.ToggleMessage();
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float IsEnabledMessage(float f) {
        return this.ICustomTabsServiceStub.IsEnabledMessage(f);
    }

    private final void IsEnabledMessage(float f, LazyStaggeredGridLayoutInfo lazyStaggeredGridLayoutInfo) {
        int wakelockPlusApiCompanion;
        int length;
        int i;
        long jIsEnabledMessage;
        int[] flutterError;
        int[] flutterError2;
        if (this.Messages_gKt && (!lazyStaggeredGridLayoutInfo.ColorUtilsCompanion().isEmpty())) {
            boolean z = f < 0.0f;
            if (z) {
                wakelockPlusApiCompanion = ((LazyStaggeredGridItemInfo) CollectionsKt.last((List) lazyStaggeredGridLayoutInfo.ColorUtilsCompanion())).getWakelockPlusApiCompanion();
            } else {
                wakelockPlusApiCompanion = ((LazyStaggeredGridItemInfo) CollectionsKt.first((List) lazyStaggeredGridLayoutInfo.ColorUtilsCompanion())).getWakelockPlusApiCompanion();
            }
            if (wakelockPlusApiCompanion == this.ICustomTabsServiceDefault) {
                return;
            }
            this.ICustomTabsServiceDefault = wakelockPlusApiCompanion;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LazyStaggeredGridSlots lazyStaggeredGridSlots = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int length2 = (lazyStaggeredGridSlots == null || (flutterError2 = lazyStaggeredGridSlots.getFlutterError()) == null) ? 0 : flutterError2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (!z) {
                    LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo = this._CREATION;
                    while (true) {
                        wakelockPlusApiCompanion--;
                        if (wakelockPlusApiCompanion < 0) {
                            wakelockPlusApiCompanion = -1;
                            break;
                        }
                        int iColorUtilsCompanion = lazyStaggeredGridLaneInfo.ColorUtilsCompanion(wakelockPlusApiCompanion);
                        if (iColorUtilsCompanion == i2 || iColorUtilsCompanion == -1 || iColorUtilsCompanion == -2) {
                            break;
                        }
                    }
                } else {
                    wakelockPlusApiCompanion = this._CREATION.IsEnabledMessage(wakelockPlusApiCompanion, i2);
                }
                if (wakelockPlusApiCompanion < 0 || wakelockPlusApiCompanion >= lazyStaggeredGridLayoutInfo.getWakelockPlusApiCompanionExternalSyntheticLambda1() || linkedHashSet.contains(Integer.valueOf(wakelockPlusApiCompanion))) {
                    break;
                }
                linkedHashSet.add(Integer.valueOf(wakelockPlusApiCompanion));
                if (!this.ICustomTabsCallbackDefault.containsKey(Integer.valueOf(wakelockPlusApiCompanion))) {
                    LazyStaggeredGridSpanProvider lazyStaggeredGridSpanProvider = this.WakelockPlusApiCompanioncodec2;
                    boolean z2 = lazyStaggeredGridSpanProvider != null && lazyStaggeredGridSpanProvider.FlutterError(wakelockPlusApiCompanion);
                    int i3 = z2 ? 0 : i2;
                    if (z2) {
                        LazyStaggeredGridSlots lazyStaggeredGridSlots2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        length = (lazyStaggeredGridSlots2 == null || (flutterError = lazyStaggeredGridSlots2.getFlutterError()) == null) ? 0 : flutterError.length;
                    } else {
                        length = 1;
                    }
                    LazyStaggeredGridSlots lazyStaggeredGridSlots3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    if (lazyStaggeredGridSlots3 == null) {
                        i = 0;
                    } else if (length == 1) {
                        i = lazyStaggeredGridSlots3.getFlutterError()[i3];
                    } else {
                        int i4 = lazyStaggeredGridSlots3.getIsEnabledMessage()[i3];
                        int i5 = (i3 + length) - 1;
                        i = (lazyStaggeredGridSlots3.getIsEnabledMessage()[i5] + lazyStaggeredGridSlots3.getFlutterError()[i5]) - i4;
                    }
                    if (this.ColorUtils) {
                        jIsEnabledMessage = Constraints.FlutterError.IsEnabledMessageCompanion(i);
                    } else {
                        jIsEnabledMessage = Constraints.FlutterError.IsEnabledMessage(i);
                    }
                    this.ICustomTabsCallbackDefault.put(Integer.valueOf(wakelockPlusApiCompanion), this.ICustomTabsService_Parcel.ColorUtils(wakelockPlusApiCompanion, jIsEnabledMessage));
                }
            }
            FlutterError(linkedHashSet);
        }
    }

    private final void FlutterError(Set<Integer> set) {
        Iterator<Map.Entry<Integer, LazyLayoutPrefetchState.PrefetchHandle>> it = this.ICustomTabsCallbackDefault.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, LazyLayoutPrefetchState.PrefetchHandle> next = it.next();
            if (!set.contains(next.getKey())) {
                next.getValue().ColorUtilsCompanion();
                it.remove();
            }
        }
    }

    private final void FlutterError(LazyStaggeredGridLayoutInfo lazyStaggeredGridLayoutInfo) {
        List<LazyStaggeredGridItemInfo> listColorUtilsCompanion = lazyStaggeredGridLayoutInfo.ColorUtilsCompanion();
        if (this.ICustomTabsServiceDefault == -1 || !(!listColorUtilsCompanion.isEmpty())) {
            return;
        }
        int wakelockPlusApiCompanion = ((LazyStaggeredGridItemInfo) CollectionsKt.first((List) listColorUtilsCompanion)).getWakelockPlusApiCompanion();
        int wakelockPlusApiCompanion2 = ((LazyStaggeredGridItemInfo) CollectionsKt.last((List) listColorUtilsCompanion)).getWakelockPlusApiCompanion();
        int i = this.ICustomTabsServiceDefault;
        if (wakelockPlusApiCompanion > i || i > wakelockPlusApiCompanion2) {
            this.ICustomTabsServiceDefault = -1;
            Iterator<T> it = this.ICustomTabsCallbackDefault.values().iterator();
            while (it.hasNext()) {
                ((LazyLayoutPrefetchState.PrefetchHandle) it.next()).ColorUtilsCompanion();
            }
            this.ICustomTabsCallbackDefault.clear();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/runtime/saveable/Saver;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/saveable/Saver;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<LazyStaggeredGridState, Object> IsEnabledMessageCompanion() {
            return LazyStaggeredGridState.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private void IsEnabledMessage(boolean z) {
        this.CoroutineDebuggingKt.IsEnabledMessage(Boolean.valueOf(z));
    }

    private void IsEnabledMessageCompanion(boolean z) {
        this._BOUNDARY.IsEnabledMessage(Boolean.valueOf(z));
    }

    public static final /* synthetic */ int[] ColorUtilsCompanion(LazyStaggeredGridState lazyStaggeredGridState, int i, int i2) {
        int iMin;
        int[] iArr = new int[i2];
        LazyStaggeredGridSpanProvider lazyStaggeredGridSpanProvider = lazyStaggeredGridState.WakelockPlusApiCompanioncodec2;
        if (lazyStaggeredGridSpanProvider != null && lazyStaggeredGridSpanProvider.FlutterError(i)) {
            ArraysKt.fill$default(iArr, i, 0, 0, 6, (Object) null);
        } else {
            lazyStaggeredGridState._CREATION.IsEnabledMessage(i + i2);
            int iColorUtilsCompanion = lazyStaggeredGridState._CREATION.ColorUtilsCompanion(i);
            if (iColorUtilsCompanion == -2 || iColorUtilsCompanion == -1) {
                iMin = 0;
            } else {
                if (iColorUtilsCompanion < 0) {
                    StringBuilder sb = new StringBuilder("Expected positive lane number, got ");
                    sb.append(iColorUtilsCompanion);
                    sb.append(" instead.");
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                iMin = Math.min(iColorUtilsCompanion, i2);
            }
            int i3 = iMin;
            int i4 = i3 - 1;
            int i5 = i;
            while (true) {
                if (i4 < 0) {
                    break;
                }
                LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo = lazyStaggeredGridState._CREATION;
                i5--;
                while (true) {
                    if (i5 < 0) {
                        i5 = -1;
                        break;
                    }
                    int iColorUtilsCompanion2 = lazyStaggeredGridLaneInfo.ColorUtilsCompanion(i5);
                    if (iColorUtilsCompanion2 == i4 || iColorUtilsCompanion2 == -1 || iColorUtilsCompanion2 == -2) {
                        break;
                    }
                    i5--;
                }
                iArr[i4] = i5;
                if (i5 == -1) {
                    ArraysKt.fill$default(iArr, -1, 0, i4, 2, (Object) null);
                    break;
                }
                i4--;
            }
            iArr[i3] = i;
            for (int i6 = i3 + 1; i6 < i2; i6++) {
                i = lazyStaggeredGridState._CREATION.IsEnabledMessage(i, i6);
                iArr[i6] = i;
            }
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ float FlutterError(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r17, float r18) {
        /*
            Method dump skipped, instruction units count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.FlutterError(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState, float):float");
    }

    public static /* synthetic */ Object IsEnabledMessage(LazyStaggeredGridState lazyStaggeredGridState, int i, Continuation continuation) {
        Object objColorUtilsCompanion = lazyStaggeredGridState.ColorUtilsCompanion(MutatePriority.Default, new LazyStaggeredGridState$scrollToItem$2(lazyStaggeredGridState, i, 0, null), (Continuation<? super Unit>) continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtils(LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResult, boolean z) {
        this.ToggleMessageCompanion -= lazyStaggeredGridMeasureResult.IsEnabledMessageCompanion;
        this.FlutterError.IsEnabledMessage(lazyStaggeredGridMeasureResult);
        if (z) {
            LazyStaggeredGridScrollPosition lazyStaggeredGridScrollPosition = this.WakelockPlusApi;
            int[] wakelockPlusApi = lazyStaggeredGridMeasureResult.getWakelockPlusApi();
            lazyStaggeredGridScrollPosition.ColorUtils(wakelockPlusApi);
            lazyStaggeredGridScrollPosition.ColorUtils(LazyStaggeredGridScrollPosition.IsEnabledMessage(lazyStaggeredGridScrollPosition.IsEnabledMessage(), wakelockPlusApi));
        } else {
            this.WakelockPlusApi.ColorUtils(lazyStaggeredGridMeasureResult);
            FlutterError(lazyStaggeredGridMeasureResult);
        }
        IsEnabledMessageCompanion(lazyStaggeredGridMeasureResult.ToggleMessageCompanion[0] != 0 || lazyStaggeredGridMeasureResult.WakelockPlusApi[0] > 0);
        IsEnabledMessage(lazyStaggeredGridMeasureResult.ColorUtils);
        this.ToggleMessage++;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final LazyStaggeredGridScrollPosition getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final RemeasurementModifier getIEngagementSignalsCallbackDefault() {
        return this.IEngagementSignalsCallbackDefault;
    }

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final LazyLayoutPrefetchState getICustomTabsService_Parcel() {
        return this.ICustomTabsService_Parcel;
    }

    public final MutableState<Unit> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.ICustomTabsCallbackStub;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final LazyStaggeredGridItemPlacementAnimator getICustomTabsCallbackStubProxy() {
        return this.ICustomTabsCallbackStubProxy;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final LazyLayoutPinnedItemList getICustomTabsService() {
        return this.ICustomTabsService;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final MutableInteractionSource getICustomTabsCallback_Parcel() {
        return this.ICustomTabsCallback_Parcel;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final LazyStaggeredGridLaneInfo get_CREATION() {
        return this._CREATION;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final LazyLayoutBeyondBoundsInfo getICustomTabsCallback() {
        return this.ICustomTabsCallback;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final AwaitFirstLayoutModifier getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    public /* synthetic */ LazyStaggeredGridState(int[] iArr, int[] iArr2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, iArr2);
    }
}
