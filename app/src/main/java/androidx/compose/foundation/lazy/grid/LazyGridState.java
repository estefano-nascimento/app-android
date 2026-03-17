package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ¢\u00012\u00020\u0001:\u0002¢\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J&\u0010\u007f\u001a\u00030\u0080\u00012\t\b\u0001\u0010\u0081\u0001\u001a\u00020\u00032\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u0003H\u0086@¢\u0006\u0003\u0010\u0083\u0001J$\u0010\u0084\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u0085\u0001\u001a\u00020;2\t\b\u0002\u0010\u0086\u0001\u001a\u00020\u0011H\u0000¢\u0006\u0003\b\u0087\u0001J\u0013\u0010\u0088\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u0089\u0001\u001a\u000206H\u0002J\u0012\u0010\u008a\u0001\u001a\u00020s2\u0007\u0010\u008b\u0001\u001a\u00020sH\u0016J\u001d\u0010\u008c\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u008b\u0001\u001a\u00020s2\b\b\u0002\u00105\u001a\u000206H\u0002J\u0018\u0010\u008d\u0001\u001a\u00020s2\u0007\u0010\u008e\u0001\u001a\u00020sH\u0000¢\u0006\u0003\b\u008f\u0001JK\u0010\u0090\u0001\u001a\u00030\u0080\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012.\u0010\u0093\u0001\u001a)\b\u0001\u0012\u0005\u0012\u00030\u0095\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0080\u00010\u0096\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010\u0094\u0001¢\u0006\u0003\b\u0098\u0001H\u0096@¢\u0006\u0003\u0010\u0099\u0001J'\u0010\u009a\u0001\u001a\u00030\u0080\u00012\t\b\u0001\u0010\u0081\u0001\u001a\u00020\u00032\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u0003H\u0086@¢\u0006\u0003\u0010\u0083\u0001J\"\u0010\u009b\u0001\u001a\u00030\u0080\u00012\u0007\u0010\u0081\u0001\u001a\u00020\u00032\u0007\u0010\u0082\u0001\u001a\u00020\u0003H\u0000¢\u0006\u0003\b\u009c\u0001J\"\u0010\u009d\u0001\u001a\u00020\u00032\b\u0010\u009e\u0001\u001a\u00030\u009f\u00012\u0007\u0010 \u0001\u001a\u00020\u0003H\u0000¢\u0006\u0003\b¡\u0001R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00118V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00118V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010'R\u0011\u0010)\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020.X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0014R\u001a\u00102\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0014\"\u0004\b4\u0010\u0016R\u0011\u00105\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020;0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010=\u001a\u00020>8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bA\u0010B*\u0004\b?\u0010@R\u001e\u0010C\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bD\u0010'R\u0014\u0010E\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010'R\u0014\u0010G\u001a\u00020HX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020LX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u001c\u0010O\u001a\u00020PX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\bQ\u0010RR\u0085\u0001\u0010Z\u001a/\u0012\u0013\u0012\u00110\u0003¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(V\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Y0X0W0S23\u0010\u0010\u001a/\u0012\u0013\u0012\u00110\u0003¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(V\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Y0X0W0S8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010\u0018\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020aX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u001a\u0010d\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0014\"\u0004\bf\u0010\u0016R\u001c\u0010g\u001a\u0004\u0018\u00010hX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0014\u0010m\u001a\u00020nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010pR\u000e\u0010q\u001a\u00020rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010t\u001a\u00020s2\u0006\u0010\u0010\u001a\u00020s@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bu\u0010vR\u000e\u0010w\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010x\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b|\u0010}\u001a\u0004\by\u0010'\"\u0004\bz\u0010{R\u000e\u0010~\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006£\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "firstVisibleItemIndex", "", "firstVisibleItemScrollOffset", "(II)V", "animateScrollScope", "Landroidx/compose/foundation/lazy/grid/LazyGridAnimateScrollScope;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "getAwaitLayoutModifier$foundation_release", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "getBeyondBoundsInfo$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "<set-?>", "", "canScrollBackward", "getCanScrollBackward", "()Z", "setCanScrollBackward", "(Z)V", "canScrollBackward$delegate", "Landroidx/compose/runtime/MutableState;", "canScrollForward", "getCanScrollForward", "setCanScrollForward", "canScrollForward$delegate", "currentLinePrefetchHandles", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "density", "Landroidx/compose/ui/unit/Density;", "getDensity$foundation_release", "()Landroidx/compose/ui/unit/Density;", "setDensity$foundation_release", "(Landroidx/compose/ui/unit/Density;)V", "getFirstVisibleItemIndex", "()I", "getFirstVisibleItemScrollOffset", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "internalInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getInternalInteractionSource$foundation_release", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "isScrollInProgress", "isVertical", "isVertical$foundation_release", "setVertical$foundation_release", "layoutInfo", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "getLayoutInfo", "()Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "layoutInfoState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "lineToPrefetch", "nearestRange", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)Ljava/lang/Object;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "numMeasurePasses", "getNumMeasurePasses$foundation_release", "numOfItemsToTeleport", "getNumOfItemsToTeleport", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "getPinnedItems$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "placementAnimator", "Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "getPlacementAnimator$foundation_release", "()Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "()Landroidx/compose/runtime/MutableState;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", Constants.LINE, "", "Lkotlin/Pair;", "Landroidx/compose/ui/unit/Constraints;", "prefetchInfoRetriever", "getPrefetchInfoRetriever$foundation_release", "()Lkotlin/jvm/functions/Function1;", "setPrefetchInfoRetriever$foundation_release", "(Lkotlin/jvm/functions/Function1;)V", "prefetchInfoRetriever$delegate", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchingEnabled", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "remeasurement", "Landroidx/compose/ui/layout/Remeasurement;", "getRemeasurement$foundation_release", "()Landroidx/compose/ui/layout/Remeasurement;", "setRemeasurement$foundation_release", "(Landroidx/compose/ui/layout/Remeasurement;)V", "remeasurementModifier", "Landroidx/compose/ui/layout/RemeasurementModifier;", "getRemeasurementModifier$foundation_release", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "scrollPosition", "Landroidx/compose/foundation/lazy/grid/LazyGridScrollPosition;", "", "scrollToBeConsumed", "getScrollToBeConsumed$foundation_release", "()F", "scrollableState", "slotsPerLine", "getSlotsPerLine$foundation_release", "setSlotsPerLine$foundation_release", "(I)V", "slotsPerLine$delegate", "Landroidx/compose/runtime/MutableIntState;", "wasScrollingForward", "animateScrollToItem", "", FirebaseAnalytics.Param.INDEX, "scrollOffset", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyMeasureResult", "result", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "cancelPrefetchIfVisibleItemsChanged", "info", "dispatchRawDelta", "delta", "notifyPrefetch", "onScroll", "distance", "onScroll$foundation_release", "scroll", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollToItem", "snapToItemIndexInternal", "snapToItemIndexInternal$foundation_release", "updateScrollPositionIfTheFirstItemWasMoved", "itemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "firstItemIndex", "updateScrollPositionIfTheFirstItemWasMoved$foundation_release", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridState implements ScrollableState {
    public static final Companion ColorUtils = new Companion(null);
    private static final Saver<LazyGridState, ?> WakelockPlusApiCompanionExternalSyntheticLambda1 = ListSaverKt.FlutterError(new Function2<SaverScope, LazyGridState, List<? extends Integer>>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(SaverScope saverScope, LazyGridState lazyGridState) {
            return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(lazyGridState.WakelockPlusApi.ColorUtils()), Integer.valueOf(lazyGridState.WakelockPlusApi.FlutterError())});
        }
    }, new Function1<List<? extends Integer>, LazyGridState>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final LazyGridState invoke(List<Integer> list) {
            return new LazyGridState(list.get(0).intValue(), list.get(1).intValue());
        }
    });
    private final LazyLayoutBeyondBoundsInfo ArtificialStackFrames;
    public Density ColorUtilsCompanion;
    private final MutableVector<LazyLayoutPrefetchState.PrefetchHandle> CoroutineDebuggingKt;
    boolean FlutterError;
    private int ICustomTabsCallback;
    private final MutableInteractionSource ICustomTabsCallbackDefault;
    private final RemeasurementModifier ICustomTabsCallbackStub;
    private final MutableState ICustomTabsCallbackStubProxy;
    private final LazyGridItemPlacementAnimator ICustomTabsCallback_Parcel;
    private final ScrollableState ICustomTabsService;
    private final LazyLayoutPrefetchState ICustomTabsServiceDefault;
    private boolean ICustomTabsServiceStub;
    private final MutableIntState IEngagementSignalsCallback;
    public final MutableState<LazyGridMeasureResult> IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    final MutableState<Unit> Messages_gKt;
    public boolean ToggleMessage;
    float ToggleMessageCompanion;
    public final LazyGridScrollPosition WakelockPlusApi;
    private final MutableState WakelockPlusApiCodec;
    Remeasurement WakelockPlusApiCompanion;
    private final AwaitFirstLayoutModifier WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final LazyGridAnimateScrollScope WakelockPlusApiCompanioncodec2;
    private final LazyLayoutPinnedItemList _BOUNDARY;
    private final MutableState _CREATION;

    public LazyGridState(int i, int i2) {
        LazyGridScrollPosition lazyGridScrollPosition = new LazyGridScrollPosition(i, i2);
        this.WakelockPlusApi = lazyGridScrollPosition;
        this.IsEnabledMessage = SnapshotStateKt.IsEnabledMessageCompanion(LazyGridStateKt.FlutterError, (SnapshotMutationPolicy<LazyGridMeasureResult>) SnapshotStateKt.IsEnabledMessageCompanion());
        this.ICustomTabsCallbackDefault = InteractionSourceKt.FlutterError();
        Boolean bool = Boolean.FALSE;
        this.IEngagementSignalsCallback = SnapshotIntStateKt.ColorUtils(0);
        this.ColorUtilsCompanion = DensityKt.ColorUtilsCompanion(1.0f, 1.0f);
        this.FlutterError = true;
        this.ICustomTabsService = ScrollableStateKt.FlutterError(new Function1<Float, Float>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$scrollableState$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Float invoke(Float f) {
                return FlutterError(f.floatValue());
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x00d9  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0184  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Float FlutterError(float r18) {
                /*
                    Method dump skipped, instruction units count: 463
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridState$scrollableState$1.FlutterError(float):java.lang.Float");
            }

            {
                super(1);
            }
        });
        this.ToggleMessage = true;
        this.ICustomTabsCallback = -1;
        this.CoroutineDebuggingKt = new MutableVector<>(new LazyLayoutPrefetchState.PrefetchHandle[16]);
        this.ICustomTabsCallbackStub = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$remeasurementModifier$1
            @Override // androidx.compose.ui.layout.RemeasurementModifier
            public final void FlutterError(Remeasurement p0) {
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanion = p0;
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
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new AwaitFirstLayoutModifier();
        this.ICustomTabsCallbackStubProxy = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(new Function1<Integer, List<? extends Pair<? extends Integer, ? extends Constraints>>>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$prefetchInfoRetriever$2
            public final List<Pair<Integer, Constraints>> IsEnabledMessage(int i3) {
                return CollectionsKt.emptyList();
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ List<? extends Pair<? extends Integer, ? extends Constraints>> invoke(Integer num) {
                return IsEnabledMessage(num.intValue());
            }
        }, null, 2, null);
        this.ICustomTabsCallback_Parcel = new LazyGridItemPlacementAnimator();
        this.ArtificialStackFrames = new LazyLayoutBeyondBoundsInfo();
        this.WakelockPlusApiCompanioncodec2 = new LazyGridAnimateScrollScope(this);
        this._BOUNDARY = new LazyLayoutPinnedItemList();
        lazyGridScrollPosition.getIsEnabledMessageCompanion();
        this.Messages_gKt = SnapshotStateKt.IsEnabledMessageCompanion(Unit.INSTANCE, (SnapshotMutationPolicy<Unit>) SnapshotStateKt.IsEnabledMessageCompanion());
        this._CREATION = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.WakelockPlusApiCodec = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.ICustomTabsServiceDefault = new LazyLayoutPrefetchState();
    }

    public /* synthetic */ LazyGridState(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public final int WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IEngagementSignalsCallback.IsEnabledMessageCompanion();
    }

    public final Function1<Integer, List<Pair<Integer, Constraints>>> ArtificialStackFrames() {
        return (Function1) this.ICustomTabsCallbackStubProxy.getIsEnabledMessage();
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
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.IsEnabledMessageCompanion
            int r8 = r8 + r2
            r0.IsEnabledMessageCompanion = r8
            goto L19
        L14:
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.IsEnabledMessage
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
            java.lang.Object r6 = r0.ColorUtilsCompanion
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r6 = r0.FlutterError
            androidx.compose.foundation.MutatePriority r6 = (androidx.compose.foundation.MutatePriority) r6
            java.lang.Object r2 = r0.ColorUtils
            androidx.compose.foundation.lazy.grid.LazyGridState r2 = (androidx.compose.foundation.lazy.grid.LazyGridState) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r8 = r5.WakelockPlusApiCompanionExternalSyntheticLambda0
            r0.ColorUtils = r5
            r0.FlutterError = r6
            r0.ColorUtilsCompanion = r7
            r0.IsEnabledMessageCompanion = r4
            java.lang.Object r8 = r8.FlutterError(r0)
            if (r8 != r1) goto L5a
            return r1
        L5a:
            r2 = r5
        L5b:
            androidx.compose.foundation.gestures.ScrollableState r8 = r2.ICustomTabsService
            r2 = 0
            r0.ColorUtils = r2
            r0.FlutterError = r2
            r0.ColorUtilsCompanion = r2
            r0.IsEnabledMessageCompanion = r3
            java.lang.Object r6 = r8.ColorUtilsCompanion(r6, r7, r0)
            if (r6 != r1) goto L6d
            return r1
        L6d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridState.ColorUtilsCompanion(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float IsEnabledMessage(float f) {
        return this.ICustomTabsService.IsEnabledMessage(f);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean ToggleMessage() {
        return this.ICustomTabsService.ToggleMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean ColorUtils() {
        return ((Boolean) this._CREATION.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean FlutterError() {
        return ((Boolean) this.WakelockPlusApiCodec.getIsEnabledMessage()).booleanValue();
    }

    final void ColorUtils(float f, LazyGridLayoutInfo lazyGridLayoutInfo) {
        int wakelockPlusApiCompanioncodec2;
        int iCustomTabsCallback;
        MutableVector<LazyLayoutPrefetchState.PrefetchHandle> mutableVector;
        int i;
        LazyLayoutPrefetchState lazyLayoutPrefetchState = this.ICustomTabsServiceDefault;
        if (this.ToggleMessage && (!lazyGridLayoutInfo.WakelockPlusApi().isEmpty())) {
            boolean z = f < 0.0f;
            if (z) {
                LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.last((List) lazyGridLayoutInfo.WakelockPlusApi());
                wakelockPlusApiCompanioncodec2 = (this.FlutterError ? lazyGridItemInfo.getWakelockPlusApiCompanioncodec2() : lazyGridItemInfo.getIsEnabledMessageCompanion()) + 1;
                iCustomTabsCallback = ((LazyGridItemInfo) CollectionsKt.last((List) lazyGridLayoutInfo.WakelockPlusApi())).getICustomTabsCallback() + 1;
            } else {
                LazyGridItemInfo lazyGridItemInfo2 = (LazyGridItemInfo) CollectionsKt.first((List) lazyGridLayoutInfo.WakelockPlusApi());
                wakelockPlusApiCompanioncodec2 = (this.FlutterError ? lazyGridItemInfo2.getWakelockPlusApiCompanioncodec2() : lazyGridItemInfo2.getIsEnabledMessageCompanion()) - 1;
                iCustomTabsCallback = ((LazyGridItemInfo) CollectionsKt.first((List) lazyGridLayoutInfo.WakelockPlusApi())).getICustomTabsCallback() - 1;
            }
            if (wakelockPlusApiCompanioncodec2 == this.ICustomTabsCallback || iCustomTabsCallback < 0 || iCustomTabsCallback >= lazyGridLayoutInfo.getArtificialStackFrames()) {
                return;
            }
            if (this.ICustomTabsServiceStub != z && (i = (mutableVector = this.CoroutineDebuggingKt).ColorUtils) > 0) {
                LazyLayoutPrefetchState.PrefetchHandle[] prefetchHandleArr = mutableVector.IsEnabledMessage;
                int i2 = 0;
                do {
                    prefetchHandleArr[i2].ColorUtilsCompanion();
                    i2++;
                } while (i2 < i);
            }
            this.ICustomTabsServiceStub = z;
            this.ICustomTabsCallback = wakelockPlusApiCompanioncodec2;
            this.CoroutineDebuggingKt.FlutterError();
            List<Pair<Integer, Constraints>> listInvoke = ArtificialStackFrames().invoke(Integer.valueOf(wakelockPlusApiCompanioncodec2));
            int size = listInvoke.size();
            for (int i3 = 0; i3 < size; i3++) {
                Pair<Integer, Constraints> pair = listInvoke.get(i3);
                this.CoroutineDebuggingKt.FlutterError(lazyLayoutPrefetchState.ColorUtils(pair.getFirst().intValue(), pair.getSecond().IsEnabledMessage));
            }
        }
    }

    private final void ColorUtilsCompanion(LazyGridLayoutInfo lazyGridLayoutInfo) {
        int wakelockPlusApiCompanioncodec2;
        if (this.ICustomTabsCallback == -1 || !(!lazyGridLayoutInfo.WakelockPlusApi().isEmpty())) {
            return;
        }
        if (this.ICustomTabsServiceStub) {
            LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.last((List) lazyGridLayoutInfo.WakelockPlusApi());
            wakelockPlusApiCompanioncodec2 = (this.FlutterError ? lazyGridItemInfo.getWakelockPlusApiCompanioncodec2() : lazyGridItemInfo.getIsEnabledMessageCompanion()) + 1;
        } else {
            LazyGridItemInfo lazyGridItemInfo2 = (LazyGridItemInfo) CollectionsKt.first((List) lazyGridLayoutInfo.WakelockPlusApi());
            wakelockPlusApiCompanioncodec2 = (this.FlutterError ? lazyGridItemInfo2.getWakelockPlusApiCompanioncodec2() : lazyGridItemInfo2.getIsEnabledMessageCompanion()) - 1;
        }
        if (this.ICustomTabsCallback != wakelockPlusApiCompanioncodec2) {
            this.ICustomTabsCallback = -1;
            MutableVector<LazyLayoutPrefetchState.PrefetchHandle> mutableVector = this.CoroutineDebuggingKt;
            int i = mutableVector.ColorUtils;
            if (i > 0) {
                LazyLayoutPrefetchState.PrefetchHandle[] prefetchHandleArr = mutableVector.IsEnabledMessage;
                int i2 = 0;
                do {
                    prefetchHandleArr[i2].ColorUtilsCompanion();
                    i2++;
                } while (i2 < i);
            }
            this.CoroutineDebuggingKt.FlutterError();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/runtime/saveable/Saver;", "ColorUtils", "()Landroidx/compose/runtime/saveable/Saver;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<LazyGridState, ?> ColorUtils() {
            return LazyGridState.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtils(int i) {
        this.IEngagementSignalsCallback.IsEnabledMessageCompanion(i);
    }

    public final void IsEnabledMessage(Function1<? super Integer, ? extends List<Pair<Integer, Constraints>>> function1) {
        this.ICustomTabsCallbackStubProxy.IsEnabledMessage(function1);
    }

    private void IsEnabledMessageCompanion(boolean z) {
        this._CREATION.IsEnabledMessage(Boolean.valueOf(z));
    }

    private void FlutterError(boolean z) {
        this.WakelockPlusApiCodec.IsEnabledMessage(Boolean.valueOf(z));
    }

    public static /* synthetic */ Object IsEnabledMessage(LazyGridState lazyGridState, int i, Continuation continuation) {
        Object objColorUtilsCompanion = lazyGridState.ColorUtilsCompanion(MutatePriority.Default, new LazyGridState$scrollToItem$2(lazyGridState, i, 0, null), continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(LazyGridMeasureResult lazyGridMeasureResult, boolean z) {
        this.ToggleMessageCompanion -= lazyGridMeasureResult.FlutterError;
        this.IsEnabledMessage.IsEnabledMessage(lazyGridMeasureResult);
        if (z) {
            this.WakelockPlusApi.IsEnabledMessage(lazyGridMeasureResult.ToggleMessageCompanion);
        } else {
            this.WakelockPlusApi.IsEnabledMessage(lazyGridMeasureResult);
            ColorUtilsCompanion(lazyGridMeasureResult);
        }
        LazyGridMeasuredLine lazyGridMeasuredLine = lazyGridMeasureResult.WakelockPlusApiCompanion;
        FlutterError(((lazyGridMeasuredLine == null || lazyGridMeasuredLine.getFlutterError() == 0) && lazyGridMeasureResult.ToggleMessageCompanion == 0) ? false : true);
        IsEnabledMessageCompanion(lazyGridMeasureResult.IsEnabledMessageCompanion);
        this.IsEnabledMessageCompanion++;
    }

    public final void FlutterError(int i, int i2) {
        LazyGridScrollPosition lazyGridScrollPosition = this.WakelockPlusApi;
        lazyGridScrollPosition.FlutterError(i, i2);
        lazyGridScrollPosition.IsEnabledMessage = null;
        LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator = this.ICustomTabsCallback_Parcel;
        lazyGridItemPlacementAnimator.IsEnabledMessage.ColorUtils();
        lazyGridItemPlacementAnimator.FlutterError = LazyLayoutKeyIndexMap.INSTANCE;
        lazyGridItemPlacementAnimator.IsEnabledMessageCompanion = -1;
        Remeasurement remeasurement = this.WakelockPlusApiCompanion;
        if (remeasurement != null) {
            remeasurement.ToggleMessage();
        }
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final RemeasurementModifier getICustomTabsCallbackStub() {
        return this.ICustomTabsCallbackStub;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final LazyLayoutPrefetchState getICustomTabsServiceDefault() {
        return this.ICustomTabsServiceDefault;
    }

    public final MutableState<Unit> ToggleMessageCompanion() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final LazyGridItemPlacementAnimator getICustomTabsCallback_Parcel() {
        return this.ICustomTabsCallback_Parcel;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final LazyLayoutPinnedItemList get_BOUNDARY() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final MutableInteractionSource getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final LazyLayoutBeyondBoundsInfo getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final AwaitFirstLayoutModifier getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LazyGridState() {
        int i = 0;
        this(i, i, 3, null);
    }
}
