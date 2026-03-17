package androidx.compose.ui.layout;

import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ReusableComposition;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.Wrapper_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.FontScaling;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0003BCDB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0011\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\t\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J*\u0010\u0011\u001a\u00020\u00192\b\u0010\u0003\u001a\u0004\u0018\u00010\u000e2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0002\b\u0018¢\u0006\u0004\b\u0011\u0010\u001aJ4\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u000e2\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0002\b\u0018H\u0002¢\u0006\u0004\b\u000f\u0010\u001cJ0\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000e2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0002\b\u0018¢\u0006\u0004\b\u000f\u0010\u001fJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\f\u0010 R\u0014\u0010\u0011\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\u0018\u0010\u000f\u001a\u0004\u0018\u00010#8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u0015\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R0\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020)0(j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020)`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u00060/R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0019038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R4\u00100\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00020(j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0002`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010+R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010&R\u0016\u00106\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010;R\u0018\u00104\u001a\u00060=R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010>R4\u00107\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00020(j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0002`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010+R\u0016\u0010A\u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b2\u0010@"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "Landroidx/compose/ui/node/LayoutNode;", "p0", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "p1", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;)V", "", "FlutterError", "(I)Landroidx/compose/ui/node/LayoutNode;", "", "IsEnabledMessageCompanion", "(I)V", "", "ColorUtils", "(I)Ljava/lang/Object;", "IsEnabledMessage", "()V", "", "(Z)V", "ColorUtilsCompanion", "s_", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "p2", "(Landroidx/compose/ui/node/LayoutNode;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "Landroidx/compose/ui/layout/Measurable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "(Ljava/lang/Object;)Landroidx/compose/ui/node/LayoutNode;", "", "Ljava/lang/String;", "Landroidx/compose/runtime/CompositionContext;", "Landroidx/compose/runtime/CompositionContext;", "WakelockPlusApiCompanion", "I", "ToggleMessageCompanion", "Ljava/util/HashMap;", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState;", "Lkotlin/collections/IsEnabledMessage;", "Ljava/util/HashMap;", "Landroidx/compose/runtime/collection/MutableVector;", "ToggleMessage", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl;", "WakelockPlusApi", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl;", "Messages_gKt", "", "ArtificialStackFrames", "Ljava/util/Map;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "Landroidx/compose/ui/node/LayoutNode;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope;", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope;", "_BOUNDARY", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "ICustomTabsCallbackDefault", "NodeState", "PostLookaheadMeasureScopeImpl", "Scope"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutNodeSubcompositionsState implements ComposeNodeLifecycleCallback {
    CompositionContext ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final LayoutNode WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    SubcomposeSlotReusePolicy ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final HashMap<LayoutNode, NodeState> IsEnabledMessageCompanion = new HashMap<>();

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final HashMap<Object, LayoutNode> WakelockPlusApiCodec = new HashMap<>();

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Scope ArtificialStackFrames = new Scope();

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final PostLookaheadMeasureScopeImpl Messages_gKt = new PostLookaheadMeasureScopeImpl();

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final HashMap<Object, LayoutNode> WakelockPlusApi = new HashMap<>();
    private final SubcomposeSlotReusePolicy.SlotIdsSet WakelockPlusApiCompanionExternalSyntheticLambda1 = new SubcomposeSlotReusePolicy.SlotIdsSet(null, 1, null);

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Map<Object, SubcomposeLayoutState.PrecomposedSlotHandle> ToggleMessageCompanion = new LinkedHashMap();
    private final MutableVector<Object> ToggleMessage = new MutableVector<>(new Object[16]);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final String IsEnabledMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public LayoutNodeSubcompositionsState(LayoutNode layoutNode, SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.WakelockPlusApiCompanioncodec2 = layoutNode;
        this.ICustomTabsCallbackDefault = subcomposeSlotReusePolicy;
    }

    public static final /* synthetic */ void ColorUtils(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, int i, int i2) {
        LayoutNode layoutNode = layoutNodeSubcompositionsState.WakelockPlusApiCompanioncodec2;
        layoutNode.ITrustedWebActivityCallbackDefault = true;
        layoutNodeSubcompositionsState.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(i, i2, 1);
        layoutNode.ITrustedWebActivityCallbackDefault = false;
    }

    public static final /* synthetic */ List IsEnabledMessageCompanion(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, Object obj, Function2 function2) {
        Owner owner;
        if (layoutNodeSubcompositionsState.ToggleMessage.ColorUtils < layoutNodeSubcompositionsState.ColorUtilsCompanion) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.".toString());
        }
        int i = layoutNodeSubcompositionsState.ToggleMessage.ColorUtils;
        int i2 = layoutNodeSubcompositionsState.ColorUtilsCompanion;
        if (i == i2) {
            layoutNodeSubcompositionsState.ToggleMessage.FlutterError(obj);
        } else {
            Object[] objArr = layoutNodeSubcompositionsState.ToggleMessage.IsEnabledMessage;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        layoutNodeSubcompositionsState.ColorUtilsCompanion++;
        if (!layoutNodeSubcompositionsState.WakelockPlusApi.containsKey(obj)) {
            layoutNodeSubcompositionsState.ToggleMessageCompanion.put(obj, layoutNodeSubcompositionsState.IsEnabledMessage(obj, (Function2<? super Composer, ? super Integer, Unit>) function2));
            if (layoutNodeSubcompositionsState.WakelockPlusApiCompanioncodec2.ICustomTabsCallback.Messages_gKt == LayoutNode.LayoutState.LayingOut) {
                LayoutNode layoutNode = layoutNodeSubcompositionsState.WakelockPlusApiCompanioncodec2;
                if (!layoutNode.CoroutineDebuggingKt && (owner = layoutNode.IEngagementSignalsCallback) != null) {
                    owner.ColorUtils(layoutNode, true, true);
                }
            } else {
                LayoutNode.FlutterError(layoutNodeSubcompositionsState.WakelockPlusApiCompanioncodec2, true, false, 2);
            }
        }
        LayoutNode layoutNode2 = layoutNodeSubcompositionsState.WakelockPlusApi.get(obj);
        if (layoutNode2 != null) {
            List<LayoutNodeLayoutDelegate.MeasurePassDelegate> listWakelockPlusApiCompanionExternalSyntheticLambda1 = layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanionExternalSyntheticLambda1();
            int size = listWakelockPlusApiCompanionExternalSyntheticLambda1.size();
            for (int i3 = 0; i3 < size; i3++) {
                LayoutNodeLayoutDelegate.this.FlutterError = true;
            }
            if (listWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                return listWakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void s_() {
        IsEnabledMessage(false);
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void ColorUtilsCompanion() {
        IsEnabledMessage(true);
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void FlutterError() {
        LayoutNode layoutNode = this.WakelockPlusApiCompanioncodec2;
        layoutNode.ITrustedWebActivityCallbackDefault = true;
        Iterator<T> it = this.IsEnabledMessageCompanion.values().iterator();
        while (it.hasNext()) {
            ReusableComposition reusableComposition = ((NodeState) it.next()).FlutterError;
            if (reusableComposition != null) {
                reusableComposition.FlutterError();
            }
        }
        this.WakelockPlusApiCompanioncodec2.ICustomTabsServiceStub();
        layoutNode.ITrustedWebActivityCallbackDefault = false;
        this.IsEnabledMessageCompanion.clear();
        this.WakelockPlusApiCodec.clear();
        this.WakelockPlusApiCompanion = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        this.WakelockPlusApi.clear();
        IsEnabledMessage();
    }

    public final List<Measurable> ColorUtils(Object p0, Function2<? super Composer, ? super Integer, Unit> p1) {
        IsEnabledMessage();
        LayoutNode.LayoutState layoutState = this.WakelockPlusApiCompanioncodec2.ICustomTabsCallback.Messages_gKt;
        if (layoutState != LayoutNode.LayoutState.Measuring && layoutState != LayoutNode.LayoutState.LayingOut && layoutState != LayoutNode.LayoutState.LookaheadMeasuring && layoutState != LayoutNode.LayoutState.LookaheadLayingOut) {
            throw new IllegalStateException("subcompose can only be used inside the measure or layout blocks".toString());
        }
        HashMap<Object, LayoutNode> map = this.WakelockPlusApiCodec;
        LayoutNode layoutNodeRemove = map.get(p0);
        if (layoutNodeRemove == null) {
            layoutNodeRemove = this.WakelockPlusApi.remove(p0);
            if (layoutNodeRemove != null) {
                int i = this.WakelockPlusApiCompanion;
                if (i <= 0) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                this.WakelockPlusApiCompanion = i - 1;
            } else {
                layoutNodeRemove = IsEnabledMessageCompanion(p0);
                if (layoutNodeRemove == null) {
                    layoutNodeRemove = FlutterError(this.FlutterError);
                }
            }
            map.put(p0, layoutNodeRemove);
        }
        LayoutNode layoutNode = layoutNodeRemove;
        MutableVector<LayoutNode> mutableVector = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
        MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
        if (mutableVectorList == null) {
            mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
            mutableVector.ColorUtilsCompanion = mutableVectorList;
        }
        if (CollectionsKt.getOrNull(mutableVectorList, this.FlutterError) != layoutNode) {
            MutableVector<LayoutNode> mutableVector2 = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
            MutableVector.MutableVectorList mutableVectorList2 = mutableVector2.ColorUtilsCompanion;
            if (mutableVectorList2 == null) {
                mutableVectorList2 = new MutableVector.MutableVectorList(mutableVector2);
                mutableVector2.ColorUtilsCompanion = mutableVectorList2;
            }
            int iIndexOf = mutableVectorList2.indexOf(layoutNode);
            int i2 = this.FlutterError;
            if (iIndexOf < i2) {
                StringBuilder sb = new StringBuilder("Key \"");
                sb.append(p0);
                sb.append("\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            if (i2 != iIndexOf) {
                LayoutNode layoutNode2 = this.WakelockPlusApiCompanioncodec2;
                layoutNode2.ITrustedWebActivityCallbackDefault = true;
                this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(iIndexOf, i2, 1);
                layoutNode2.ITrustedWebActivityCallbackDefault = false;
            }
        }
        this.FlutterError++;
        ColorUtils(layoutNode, p0, p1);
        if (layoutState != LayoutNode.LayoutState.Measuring && layoutState != LayoutNode.LayoutState.LayingOut) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            return lookaheadPassDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
        return layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    private final void ColorUtils(LayoutNode p0, Object p1, Function2<? super Composer, ? super Integer, Unit> p2) {
        HashMap<LayoutNode, NodeState> map = this.IsEnabledMessageCompanion;
        NodeState nodeState = map.get(p0);
        if (nodeState == null) {
            ComposableSingletons$SubcomposeLayoutKt composableSingletons$SubcomposeLayoutKt = ComposableSingletons$SubcomposeLayoutKt.ColorUtils;
            nodeState = new NodeState(p1, ComposableSingletons$SubcomposeLayoutKt.ColorUtilsCompanion(), null, 4, null);
            map.put(p0, nodeState);
        }
        final NodeState nodeState2 = nodeState;
        ReusableComposition reusableComposition = nodeState2.FlutterError;
        boolean zIsEnabledMessageCompanion = reusableComposition != null ? reusableComposition.IsEnabledMessageCompanion() : true;
        if (nodeState2.IsEnabledMessageCompanion != p2 || zIsEnabledMessageCompanion || nodeState2.IsEnabledMessage) {
            nodeState2.IsEnabledMessageCompanion = p2;
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
            try {
                Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
                try {
                    LayoutNode layoutNode = this.WakelockPlusApiCompanioncodec2;
                    layoutNode.ITrustedWebActivityCallbackDefault = true;
                    final Function2<? super Composer, ? super Integer, Unit> function2 = nodeState2.IsEnabledMessageCompanion;
                    ReusableComposition reusableCompositionIsEnabledMessageCompanion = nodeState2.FlutterError;
                    CompositionContext compositionContext = this.ColorUtils;
                    if (compositionContext == null) {
                        throw new IllegalStateException("parent composition reference not set".toString());
                    }
                    boolean z = nodeState2.ColorUtilsCompanion;
                    ComposableLambda composableLambdaFlutterError = ComposableLambdaKt.FlutterError(-1750409193, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$subcompose$3$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            IsEnabledMessage(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessage(Composer composer, int i) {
                            if ((i & 11) == 2 && composer.ICustomTabsServiceDefault()) {
                                composer.ICustomTabsCallbackStub();
                                return;
                            }
                            boolean zBooleanValue = nodeState2.ColorUtils.getIsEnabledMessage().booleanValue();
                            Function2<Composer, Integer, Unit> function22 = function2;
                            composer.ColorUtils(Boolean.valueOf(zBooleanValue));
                            boolean zFlutterError = composer.FlutterError(zBooleanValue);
                            if (zBooleanValue) {
                                function22.invoke(composer, 0);
                            } else {
                                composer.ColorUtils(zFlutterError);
                            }
                            composer.ArtificialStackFrames();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }
                    });
                    if (reusableCompositionIsEnabledMessageCompanion == null || reusableCompositionIsEnabledMessageCompanion.ColorUtilsCompanion()) {
                        reusableCompositionIsEnabledMessageCompanion = Wrapper_androidKt.IsEnabledMessageCompanion(p0, compositionContext);
                    }
                    if (!z) {
                        reusableCompositionIsEnabledMessageCompanion.IsEnabledMessage(composableLambdaFlutterError);
                    } else {
                        reusableCompositionIsEnabledMessageCompanion.FlutterError(composableLambdaFlutterError);
                    }
                    nodeState2.FlutterError = reusableCompositionIsEnabledMessageCompanion;
                    nodeState2.ColorUtilsCompanion = false;
                    layoutNode.ITrustedWebActivityCallbackDefault = false;
                    Unit unit = Unit.INSTANCE;
                    snapshotFlutterError.ColorUtilsCompanion();
                    nodeState2.IsEnabledMessage = false;
                } finally {
                    Snapshot.ColorUtilsCompanion(snapshot_CREATION);
                }
            } catch (Throwable th) {
                snapshotFlutterError.ColorUtilsCompanion();
                throw th;
            }
        }
    }

    private final Object ColorUtils(int p0) {
        MutableVector<LayoutNode> mutableVector = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
        MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
        if (mutableVectorList == null) {
            mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
            mutableVector.ColorUtilsCompanion = mutableVectorList;
        }
        NodeState nodeState = this.IsEnabledMessageCompanion.get((LayoutNode) mutableVectorList.get(p0));
        Intrinsics.checkNotNull(nodeState);
        return nodeState.ToggleMessage;
    }

    public final void IsEnabledMessageCompanion(int p0) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        MutableVector<LayoutNode> mutableVector = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
        MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
        if (mutableVectorList == null) {
            mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
            mutableVector.ColorUtilsCompanion = mutableVectorList;
        }
        int size = (mutableVectorList.size() - this.WakelockPlusApiCompanion) - 1;
        if (p0 <= size) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
            if (p0 <= size) {
                int i = p0;
                while (true) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion.add(ColorUtils(i));
                    if (i == size) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            this.ICustomTabsCallbackDefault.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
            try {
                Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
                boolean z = false;
                while (size >= p0) {
                    try {
                        MutableVector<LayoutNode> mutableVector2 = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                        MutableVector.MutableVectorList mutableVectorList2 = mutableVector2.ColorUtilsCompanion;
                        if (mutableVectorList2 == null) {
                            mutableVectorList2 = new MutableVector.MutableVectorList(mutableVector2);
                            mutableVector2.ColorUtilsCompanion = mutableVectorList2;
                        }
                        LayoutNode layoutNode = (LayoutNode) mutableVectorList2.get(size);
                        NodeState nodeState = this.IsEnabledMessageCompanion.get(layoutNode);
                        Intrinsics.checkNotNull(nodeState);
                        NodeState nodeState2 = nodeState;
                        Object obj = nodeState2.ToggleMessage;
                        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.contains(obj)) {
                            LayoutNode layoutNode2 = this.WakelockPlusApiCompanioncodec2;
                            layoutNode2.ITrustedWebActivityCallbackDefault = true;
                            this.IsEnabledMessageCompanion.remove(layoutNode);
                            ReusableComposition reusableComposition = nodeState2.FlutterError;
                            if (reusableComposition != null) {
                                reusableComposition.FlutterError();
                            }
                            this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(size, 1);
                            layoutNode2.ITrustedWebActivityCallbackDefault = false;
                        } else {
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0++;
                            if (nodeState2.ColorUtils.getIsEnabledMessage().booleanValue()) {
                                layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
                                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
                                if (lookaheadPassDelegate != null) {
                                    lookaheadPassDelegate.ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
                                }
                                nodeState2.ColorUtils.IsEnabledMessage(Boolean.FALSE);
                                z = true;
                            }
                        }
                        this.WakelockPlusApiCodec.remove(obj);
                        size--;
                    } finally {
                        Snapshot.ColorUtilsCompanion(snapshot_CREATION);
                    }
                }
                Unit unit = Unit.INSTANCE;
                if (z) {
                    Snapshot.Companion companion2 = Snapshot.INSTANCE;
                    Snapshot.Companion.ColorUtils();
                }
            } finally {
                snapshotFlutterError.ColorUtilsCompanion();
            }
        }
        IsEnabledMessage();
    }

    public final void IsEnabledMessage(boolean p0) {
        this.WakelockPlusApiCompanion = 0;
        this.WakelockPlusApi.clear();
        MutableVector<LayoutNode> mutableVector = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
        MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
        if (mutableVectorList == null) {
            mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
            mutableVector.ColorUtilsCompanion = mutableVectorList;
        }
        int size = mutableVectorList.size();
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != size) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = size;
            Snapshot.Companion companion = Snapshot.INSTANCE;
            Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
            try {
                Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
                for (int i = 0; i < size; i++) {
                    try {
                        MutableVector<LayoutNode> mutableVector2 = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                        MutableVector.MutableVectorList mutableVectorList2 = mutableVector2.ColorUtilsCompanion;
                        if (mutableVectorList2 == null) {
                            mutableVectorList2 = new MutableVector.MutableVectorList(mutableVector2);
                            mutableVector2.ColorUtilsCompanion = mutableVectorList2;
                        }
                        LayoutNode layoutNode = (LayoutNode) mutableVectorList2.get(i);
                        NodeState nodeState = this.IsEnabledMessageCompanion.get(layoutNode);
                        if (nodeState != null && nodeState.ColorUtils.getIsEnabledMessage().booleanValue()) {
                            layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
                            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
                            if (lookaheadPassDelegate != null) {
                                lookaheadPassDelegate.ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
                            }
                            if (p0) {
                                ReusableComposition reusableComposition = nodeState.FlutterError;
                                if (reusableComposition != null) {
                                    reusableComposition.Messages_gKt();
                                }
                                nodeState.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
                            } else {
                                nodeState.ColorUtils.IsEnabledMessage(Boolean.FALSE);
                            }
                            nodeState.ToggleMessage = SubcomposeLayoutKt.FlutterError;
                        }
                    } finally {
                        Snapshot.ColorUtilsCompanion(snapshot_CREATION);
                    }
                }
                Unit unit = Unit.INSTANCE;
                snapshotFlutterError.ColorUtilsCompanion();
                this.WakelockPlusApiCodec.clear();
            } catch (Throwable th) {
                snapshotFlutterError.ColorUtilsCompanion();
                throw th;
            }
        }
        IsEnabledMessage();
    }

    public final void IsEnabledMessage() {
        MutableVector<LayoutNode> mutableVector = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
        MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
        if (mutableVectorList == null) {
            mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
            mutableVector.ColorUtilsCompanion = mutableVectorList;
        }
        int size = mutableVectorList.size();
        if (this.IsEnabledMessageCompanion.size() != size) {
            StringBuilder sb = new StringBuilder("Inconsistency between the count of nodes tracked by the state (");
            sb.append(this.IsEnabledMessageCompanion.size());
            sb.append(") and the children count on the SubcomposeLayout (");
            sb.append(size);
            sb.append("). Are you trying to use the state of the disposed SubcomposeLayout?");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if ((size - this.WakelockPlusApiCompanionExternalSyntheticLambda0) - this.WakelockPlusApiCompanion < 0) {
            StringBuilder sb2 = new StringBuilder("Incorrect state. Total children ");
            sb2.append(size);
            sb2.append(". Reusable children ");
            sb2.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            sb2.append(". Precomposed children ");
            sb2.append(this.WakelockPlusApiCompanion);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        if (this.WakelockPlusApi.size() == this.WakelockPlusApiCompanion) {
            return;
        }
        StringBuilder sb3 = new StringBuilder("Incorrect state. Precomposed children ");
        sb3.append(this.WakelockPlusApiCompanion);
        sb3.append(". Map size ");
        sb3.append(this.WakelockPlusApi.size());
        throw new IllegalArgumentException(sb3.toString().toString());
    }

    private final LayoutNode IsEnabledMessageCompanion(Object p0) {
        int i;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 0) {
            return null;
        }
        MutableVector<LayoutNode> mutableVector = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
        MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
        if (mutableVectorList == null) {
            mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
            mutableVector.ColorUtilsCompanion = mutableVectorList;
        }
        int size = mutableVectorList.size() - this.WakelockPlusApiCompanion;
        int i2 = size - this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = size - 1;
        int i4 = i3;
        while (true) {
            if (i4 < i2) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(ColorUtils(i4), p0)) {
                i = i4;
                break;
            }
            i4--;
        }
        if (i == -1) {
            while (i3 >= i2) {
                MutableVector<LayoutNode> mutableVector2 = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                MutableVector.MutableVectorList mutableVectorList2 = mutableVector2.ColorUtilsCompanion;
                if (mutableVectorList2 == null) {
                    mutableVectorList2 = new MutableVector.MutableVectorList(mutableVector2);
                    mutableVector2.ColorUtilsCompanion = mutableVectorList2;
                }
                NodeState nodeState = this.IsEnabledMessageCompanion.get((LayoutNode) mutableVectorList2.get(i3));
                Intrinsics.checkNotNull(nodeState);
                NodeState nodeState2 = nodeState;
                if (nodeState2.ToggleMessage == SubcomposeLayoutKt.FlutterError || this.ICustomTabsCallbackDefault.FlutterError(p0, nodeState2.ToggleMessage)) {
                    nodeState2.ToggleMessage = p0;
                    i4 = i3;
                    i = i4;
                    break;
                }
                i3--;
            }
            i4 = i3;
        }
        if (i == -1) {
            return null;
        }
        if (i4 != i2) {
            LayoutNode layoutNode = this.WakelockPlusApiCompanioncodec2;
            layoutNode.ITrustedWebActivityCallbackDefault = true;
            this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(i4, i2, 1);
            layoutNode.ITrustedWebActivityCallbackDefault = false;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0--;
        MutableVector<LayoutNode> mutableVector3 = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
        MutableVector.MutableVectorList mutableVectorList3 = mutableVector3.ColorUtilsCompanion;
        if (mutableVectorList3 == null) {
            mutableVectorList3 = new MutableVector.MutableVectorList(mutableVector3);
            mutableVector3.ColorUtilsCompanion = mutableVectorList3;
        }
        LayoutNode layoutNode2 = (LayoutNode) mutableVectorList3.get(i2);
        NodeState nodeState3 = this.IsEnabledMessageCompanion.get(layoutNode2);
        Intrinsics.checkNotNull(nodeState3);
        NodeState nodeState4 = nodeState3;
        nodeState4.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
        nodeState4.ColorUtilsCompanion = true;
        nodeState4.IsEnabledMessage = true;
        return layoutNode2;
    }

    private final LayoutNode FlutterError(int p0) {
        LayoutNode layoutNode = new LayoutNode(true, 0, 2, null);
        LayoutNode layoutNode2 = this.WakelockPlusApiCompanioncodec2;
        layoutNode2.ITrustedWebActivityCallbackDefault = true;
        this.WakelockPlusApiCompanioncodec2.ColorUtils(p0, layoutNode);
        layoutNode2.ITrustedWebActivityCallbackDefault = false;
        return layoutNode;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B0\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R!\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00058\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\f8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\f8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00018\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState;", "", "p0", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "p1", "Landroidx/compose/runtime/ReusableComposition;", "p2", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/ReusableComposition;)V", "Landroidx/compose/runtime/MutableState;", "", "ColorUtils", "Landroidx/compose/runtime/MutableState;", "FlutterError", "Landroidx/compose/runtime/ReusableComposition;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "ToggleMessageCompanion", "Ljava/lang/Object;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class NodeState {
        MutableState<Boolean> ColorUtils;
        boolean ColorUtilsCompanion;
        ReusableComposition FlutterError;
        boolean IsEnabledMessage;
        Function2<? super Composer, ? super Integer, Unit> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        Object ToggleMessage;

        private NodeState(Object obj, Function2<? super Composer, ? super Integer, Unit> function2, ReusableComposition reusableComposition) {
            this.ToggleMessage = obj;
            this.IsEnabledMessageCompanion = function2;
            this.FlutterError = reusableComposition;
            this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.TRUE, null, 2, null);
        }

        public /* synthetic */ NodeState(Object obj, Function2 function2, ReusableComposition reusableComposition, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, function2, (i & 4) != 0 ? null : reusableComposition);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00072\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00122\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\u0002\b\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001d\u001a\u00020\u00198\u0017@\u0017X\u0096\f¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0010\u001a\u00020\u00198\u0017@\u0017X\u0097\f¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0014\u0010\u0017\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u001c\u0010\u001e\u001a\u00020\"8\u0017@\u0017X\u0097\f¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b\u001d\u0010$"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "<init>", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "", "p0", "p1", "", "Landroidx/compose/ui/layout/AlignmentLine;", "p2", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "p3", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", "", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "", "Landroidx/compose/ui/layout/Measurable;", "FlutterError", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "", "q_", "()Z", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/LayoutDirection;", "()Landroidx/compose/ui/unit/LayoutDirection;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class Scope implements SubcomposeMeasureScope {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        LayoutDirection ColorUtilsCompanion = LayoutDirection.Rtl;

        /* JADX INFO: renamed from: IsEnabledMessage */
        float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion */
        float IsEnabledMessage;

        public Scope() {
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean q_() {
            return LayoutNodeSubcompositionsState.this.WakelockPlusApiCompanioncodec2.ICustomTabsCallback.Messages_gKt == LayoutNode.LayoutState.LookaheadLayingOut || LayoutNodeSubcompositionsState.this.WakelockPlusApiCompanioncodec2.ICustomTabsCallback.Messages_gKt == LayoutNode.LayoutState.LookaheadMeasuring;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public final List<Measurable> FlutterError(Object p0, Function2<? super Composer, ? super Integer, Unit> p1) {
            return LayoutNodeSubcompositionsState.this.ColorUtils(p0, p1);
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult IsEnabledMessage(int p0, int p1, Map<AlignmentLine, Integer> p2, Function1<? super Placeable.PlacementScope, Unit> p3) {
            return new LayoutNodeSubcompositionsState$Scope$layout$1(p0, p1, p2, this, LayoutNodeSubcompositionsState.this, p3);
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

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final LayoutDirection getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003JH\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u00172\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0002\b\u001dH\u0096\u0001J0\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u001c0$¢\u0006\u0002\b%H\u0016¢\u0006\u0002\u0010&J\u0017\u0010'\u001a\u00020\u0014*\u00020(H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u0017\u0010'\u001a\u00020\u0014*\u00020+H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020(*\u00020+H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u001a\u0010.\u001a\u00020(*\u00020\u0005H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u001a\u0010.\u001a\u00020(*\u00020\u0014H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00103J\u0017\u00104\u001a\u000205*\u000206H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u0005*\u00020(H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b:\u00102J\u0017\u00109\u001a\u00020\u0005*\u00020+H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b;\u00100J\r\u0010<\u001a\u00020=*\u00020>H\u0097\u0001J\u0017\u0010?\u001a\u000206*\u000205H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b@\u00108J\u0017\u0010A\u001a\u00020+*\u00020(H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ\u001a\u0010A\u001a\u00020+*\u00020\u0005H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010CJ\u001a\u0010A\u001a\u00020+*\u00020\u0014H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006F"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$PostLookaheadMeasureScopeImpl;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/layout/MeasureScope;", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "density", "", "getDensity", "()F", "fontScale", "getFontScale", "isLookingAhead", "", "()Z", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", TtmlNode.TAG_LAYOUT, "Landroidx/compose/ui/layout/MeasureResult;", "width", "", "height", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "placementBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "subcompose", "", "Landroidx/compose/ui/layout/Measurable;", "slotId", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "roundToPx", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-GaN1DYA", "(J)F", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class PostLookaheadMeasureScopeImpl implements SubcomposeMeasureScope, MeasureScope {
        private final /* synthetic */ Scope IsEnabledMessageCompanion;

        public PostLookaheadMeasureScopeImpl() {
            this.IsEnabledMessageCompanion = LayoutNodeSubcompositionsState.this.ArtificialStackFrames;
        }

        @Override // androidx.compose.ui.layout.SubcomposeMeasureScope
        public final List<Measurable> FlutterError(Object obj, Function2<? super Composer, ? super Integer, Unit> function2) {
            LayoutNode layoutNode = (LayoutNode) LayoutNodeSubcompositionsState.this.WakelockPlusApiCodec.get(obj);
            List<LayoutNodeLayoutDelegate.MeasurePassDelegate> listWakelockPlusApiCompanionExternalSyntheticLambda1 = layoutNode != null ? layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanionExternalSyntheticLambda1() : null;
            return listWakelockPlusApiCompanionExternalSyntheticLambda1 != null ? listWakelockPlusApiCompanionExternalSyntheticLambda1 : LayoutNodeSubcompositionsState.IsEnabledMessageCompanion(LayoutNodeSubcompositionsState.this, obj, function2);
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult IsEnabledMessage(int i, int i2, Map<AlignmentLine, Integer> map, Function1<? super Placeable.PlacementScope, Unit> function1) {
            Scope scope = this.IsEnabledMessageCompanion;
            return new LayoutNodeSubcompositionsState$Scope$layout$1(i, i2, map, scope, LayoutNodeSubcompositionsState.this, function1);
        }

        @Override // androidx.compose.ui.unit.Density
        public final int a_(long j) {
            return Density.CC.FlutterError(this.IsEnabledMessageCompanion, j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final int ColorUtils(float f) {
            return Density.CC.IsEnabledMessage(this.IsEnabledMessageCompanion, f);
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public final float b_(long j) {
            return FontScaling.CC.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float ColorUtilsCompanion(float f) {
            return Density.CC.ColorUtils(this.IsEnabledMessageCompanion, f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float a_(int i) {
            return Density.CC.IsEnabledMessageCompanion((Density) this.IsEnabledMessageCompanion, i);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long c_(long j) {
            return Density.CC.ColorUtils((Density) this.IsEnabledMessageCompanion, j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float ColorUtils(long j) {
            return Density.CC.IsEnabledMessage((Density) this.IsEnabledMessageCompanion, j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float IsEnabledMessageCompanion(float f) {
            return Density.CC.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long d_(long j) {
            return Density.CC.IsEnabledMessageCompanion((Density) this.IsEnabledMessageCompanion, j);
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public final long FlutterError(float f) {
            return FontScaling.CC.ColorUtilsCompanion(this.IsEnabledMessageCompanion, f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long IsEnabledMessage(float f) {
            return Density.CC.ColorUtilsCompanion(this.IsEnabledMessageCompanion, f);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean q_() {
            return this.IsEnabledMessageCompanion.q_();
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        /* JADX INFO: renamed from: IsEnabledMessageCompanion */
        public final LayoutDirection getColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion.getColorUtilsCompanion();
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessageCompanion.getIsEnabledMessage();
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: ColorUtils */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion.getIsEnabledMessageCompanion();
        }
    }

    public final SubcomposeLayoutState.PrecomposedSlotHandle IsEnabledMessage(final Object p0, Function2<? super Composer, ? super Integer, Unit> p1) {
        if (this.WakelockPlusApiCompanioncodec2.IEngagementSignalsCallback == null) {
            return new SubcomposeLayoutState.PrecomposedSlotHandle() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$1
                @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
                public final void FlutterError() {
                }

                @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
                public final /* synthetic */ void ColorUtilsCompanion(int i, long j) {
                    SubcomposeLayoutState.PrecomposedSlotHandle.CC.ColorUtilsCompanion();
                }

                @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
                public final /* synthetic */ int IsEnabledMessageCompanion() {
                    return SubcomposeLayoutState.PrecomposedSlotHandle.CC.IsEnabledMessage();
                }
            };
        }
        IsEnabledMessage();
        if (!this.WakelockPlusApiCodec.containsKey(p0)) {
            this.ToggleMessageCompanion.remove(p0);
            HashMap<Object, LayoutNode> map = this.WakelockPlusApi;
            LayoutNode layoutNodeIsEnabledMessageCompanion = map.get(p0);
            if (layoutNodeIsEnabledMessageCompanion == null) {
                layoutNodeIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
                if (layoutNodeIsEnabledMessageCompanion != null) {
                    MutableVector<LayoutNode> mutableVector = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                    MutableVector.MutableVectorList mutableVectorList = mutableVector.ColorUtilsCompanion;
                    if (mutableVectorList == null) {
                        mutableVectorList = new MutableVector.MutableVectorList(mutableVector);
                        mutableVector.ColorUtilsCompanion = mutableVectorList;
                    }
                    int iIndexOf = mutableVectorList.indexOf(layoutNodeIsEnabledMessageCompanion);
                    MutableVector<LayoutNode> mutableVector2 = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                    MutableVector.MutableVectorList mutableVectorList2 = mutableVector2.ColorUtilsCompanion;
                    if (mutableVectorList2 == null) {
                        mutableVectorList2 = new MutableVector.MutableVectorList(mutableVector2);
                        mutableVector2.ColorUtilsCompanion = mutableVectorList2;
                    }
                    int size = mutableVectorList2.size();
                    LayoutNode layoutNode = this.WakelockPlusApiCompanioncodec2;
                    layoutNode.ITrustedWebActivityCallbackDefault = true;
                    this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(iIndexOf, size, 1);
                    layoutNode.ITrustedWebActivityCallbackDefault = false;
                    this.WakelockPlusApiCompanion++;
                } else {
                    MutableVector<LayoutNode> mutableVector3 = this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                    MutableVector.MutableVectorList mutableVectorList3 = mutableVector3.ColorUtilsCompanion;
                    if (mutableVectorList3 == null) {
                        mutableVectorList3 = new MutableVector.MutableVectorList(mutableVector3);
                        mutableVector3.ColorUtilsCompanion = mutableVectorList3;
                    }
                    layoutNodeIsEnabledMessageCompanion = FlutterError(mutableVectorList3.size());
                    this.WakelockPlusApiCompanion++;
                }
                map.put(p0, layoutNodeIsEnabledMessageCompanion);
            }
            ColorUtils(layoutNodeIsEnabledMessageCompanion, p0, p1);
        }
        return new SubcomposeLayoutState.PrecomposedSlotHandle() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$precompose$2
            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public final void FlutterError() {
                this.ColorUtilsCompanion.IsEnabledMessage();
                LayoutNode layoutNode2 = (LayoutNode) this.ColorUtilsCompanion.WakelockPlusApi.remove(p0);
                if (layoutNode2 != null) {
                    if (this.ColorUtilsCompanion.WakelockPlusApiCompanion <= 0) {
                        throw new IllegalStateException("No pre-composed items to dispose".toString());
                    }
                    MutableVector<LayoutNode> mutableVector4 = this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                    MutableVector.MutableVectorList mutableVectorList4 = mutableVector4.ColorUtilsCompanion;
                    if (mutableVectorList4 == null) {
                        mutableVectorList4 = new MutableVector.MutableVectorList(mutableVector4);
                        mutableVector4.ColorUtilsCompanion = mutableVectorList4;
                    }
                    int iIndexOf2 = mutableVectorList4.indexOf(layoutNode2);
                    MutableVector<LayoutNode> mutableVector5 = this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                    MutableVector.MutableVectorList mutableVectorList5 = mutableVector5.ColorUtilsCompanion;
                    if (mutableVectorList5 == null) {
                        mutableVectorList5 = new MutableVector.MutableVectorList(mutableVector5);
                        mutableVector5.ColorUtilsCompanion = mutableVectorList5;
                    }
                    if (iIndexOf2 >= mutableVectorList5.size() - this.ColorUtilsCompanion.WakelockPlusApiCompanion) {
                        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0++;
                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.ColorUtilsCompanion;
                        layoutNodeSubcompositionsState.WakelockPlusApiCompanion--;
                        MutableVector<LayoutNode> mutableVector6 = this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.FlutterError;
                        MutableVector.MutableVectorList mutableVectorList6 = mutableVector6.ColorUtilsCompanion;
                        if (mutableVectorList6 == null) {
                            mutableVectorList6 = new MutableVector.MutableVectorList(mutableVector6);
                            mutableVector6.ColorUtilsCompanion = mutableVectorList6;
                        }
                        int size2 = (mutableVectorList6.size() - this.ColorUtilsCompanion.WakelockPlusApiCompanion) - this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        LayoutNodeSubcompositionsState.ColorUtils(this.ColorUtilsCompanion, iIndexOf2, size2);
                        this.ColorUtilsCompanion.IsEnabledMessageCompanion(size2);
                        return;
                    }
                    throw new IllegalStateException("Item is not in pre-composed item range".toString());
                }
            }

            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public final int IsEnabledMessageCompanion() {
                LayoutNode layoutNode2 = (LayoutNode) this.ColorUtilsCompanion.WakelockPlusApi.get(p0);
                if (layoutNode2 != null) {
                    MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode2.ICustomTabsCallback();
                    MutableVector.MutableVectorList mutableVectorList4 = mutableVectorICustomTabsCallback.ColorUtilsCompanion;
                    if (mutableVectorList4 == null) {
                        mutableVectorList4 = new MutableVector.MutableVectorList(mutableVectorICustomTabsCallback);
                        mutableVectorICustomTabsCallback.ColorUtilsCompanion = mutableVectorList4;
                    }
                    if (mutableVectorList4 != null) {
                        return mutableVectorList4.size();
                    }
                }
                return 0;
            }

            @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
            public final void ColorUtilsCompanion(int p02, long p12) {
                LayoutNode layoutNode2 = (LayoutNode) this.ColorUtilsCompanion.WakelockPlusApi.get(p0);
                if (layoutNode2 == null || layoutNode2.IEngagementSignalsCallback == null) {
                    return;
                }
                MutableVector<LayoutNode> mutableVectorICustomTabsCallback = layoutNode2.ICustomTabsCallback();
                MutableVector.MutableVectorList mutableVectorList4 = mutableVectorICustomTabsCallback.ColorUtilsCompanion;
                if (mutableVectorList4 == null) {
                    mutableVectorList4 = new MutableVector.MutableVectorList(mutableVectorICustomTabsCallback);
                    mutableVectorICustomTabsCallback.ColorUtilsCompanion = mutableVectorList4;
                }
                int size2 = mutableVectorList4.size();
                if (p02 < 0 || p02 >= size2) {
                    StringBuilder sb = new StringBuilder("Index (");
                    sb.append(p02);
                    sb.append(") is out of bound of [0, ");
                    sb.append(size2);
                    sb.append(')');
                    throw new IndexOutOfBoundsException(sb.toString());
                }
                if (!layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage) {
                    LayoutNode layoutNode3 = this.ColorUtilsCompanion.WakelockPlusApiCompanioncodec2;
                    layoutNode3.ITrustedWebActivityCallbackDefault = true;
                    Owner ownerIsEnabledMessage = LayoutNodeKt.IsEnabledMessage(layoutNode2);
                    MutableVector<LayoutNode> mutableVectorICustomTabsCallback2 = layoutNode2.ICustomTabsCallback();
                    MutableVector.MutableVectorList mutableVectorList5 = mutableVectorICustomTabsCallback2.ColorUtilsCompanion;
                    if (mutableVectorList5 == null) {
                        mutableVectorList5 = new MutableVector.MutableVectorList(mutableVectorICustomTabsCallback2);
                        mutableVectorICustomTabsCallback2.ColorUtilsCompanion = mutableVectorList5;
                    }
                    ownerIsEnabledMessage.IsEnabledMessage((LayoutNode) mutableVectorList5.get(p02), p12);
                    layoutNode3.ITrustedWebActivityCallbackDefault = false;
                    return;
                }
                throw new IllegalArgumentException("Pre-measure called on node that is not placed".toString());
            }
        };
    }
}
