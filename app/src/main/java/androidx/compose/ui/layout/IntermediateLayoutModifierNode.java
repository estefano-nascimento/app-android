package androidx.compose.ui.layout;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.FontScaling;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002&'B6\u0012-\u0010\n\u001a)\u0012\u0004\u0012\u00020\u0004\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0012\u001a\u00020\b*\u00020\u00102\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\b\u0018\u00010\u0018R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u00060\u001cR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0012\u001a\u00020\u001f8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0014\u0010\u0019\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010$R=\u0010\"\u001a)\u0012\u0004\u0012\u00020\u0004\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\b\t8\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u001b\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/layout/IntermediateLayoutModifierNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/IntermediateMeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Lkotlin/ParameterName;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "p0", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "", "n_", "()V", "Landroidx/compose/ui/layout/MeasureScope;", "p1", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/LookaheadScope;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/layout/LookaheadScope;", "ColorUtils", "Landroidx/compose/ui/layout/IntermediateLayoutModifierNode$IntermediateMeasurablePlaceable;", "ColorUtilsCompanion", "Landroidx/compose/ui/layout/IntermediateLayoutModifierNode$IntermediateMeasurablePlaceable;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/layout/IntermediateLayoutModifierNode$IntermediateMeasureScopeImpl;", "FlutterError", "Landroidx/compose/ui/layout/IntermediateLayoutModifierNode$IntermediateMeasureScopeImpl;", "", "Z", "Landroidx/compose/ui/layout/LookaheadScopeImpl;", "WakelockPlusApi", "Landroidx/compose/ui/layout/LookaheadScopeImpl;", "Landroidx/compose/ui/unit/Constraints;", "Lkotlin/jvm/functions/Function3;", "IntermediateMeasurablePlaceable", "IntermediateMeasureScopeImpl"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IntermediateLayoutModifierNode extends Modifier.Node implements LayoutModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public IntermediateMeasurablePlaceable IsEnabledMessageCompanion;
    public final IntermediateMeasureScopeImpl FlutterError = new IntermediateMeasureScopeImpl();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Constraints WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Function3<? super IntermediateMeasureScope, ? super Measurable, ? super Constraints, ? extends MeasureResult> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final LookaheadScopeImpl ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private LookaheadScope ColorUtils;

    public IntermediateLayoutModifierNode(Function3<? super IntermediateMeasureScope, ? super Measurable, ? super Constraints, ? extends MeasureResult> function3) {
        this.WakelockPlusApi = function3;
        LookaheadScopeImpl lookaheadScopeImpl = new LookaheadScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$localLookaheadScope$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final LayoutCoordinates invoke() {
                NodeCoordinator isEnabledMessage = this.FlutterError.getIsEnabledMessage();
                Intrinsics.checkNotNull(isEnabledMessage);
                return isEnabledMessage;
            }

            {
                super(0);
            }
        });
        this.ColorUtilsCompanion = lookaheadScopeImpl;
        this.ColorUtils = lookaheadScopeImpl;
        this.IsEnabledMessage = true;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        LookaheadScopeImpl lookaheadScopeImpl;
        LookaheadScopeImpl lookaheadScopeImpl2;
        NodeChain iCustomTabsCallback_Parcel;
        LookaheadDelegate flutterError;
        NodeCoordinator isEnabledMessage = getIsEnabledMessage();
        if (((isEnabledMessage == null || (flutterError = isEnabledMessage.getFlutterError()) == null) ? null : flutterError.getWakelockPlusApiCompanionExternalSyntheticLambda1()) == null) {
            throw new IllegalStateException("could not fetch lookahead coordinates".toString());
        }
        IntermediateLayoutModifierNode intermediateLayoutModifierNode = this;
        final LayoutNode layoutNode = DelegatableNodeKt.IsEnabledMessage(intermediateLayoutModifierNode)._CREATION;
        if (layoutNode != null && layoutNode.ICustomTabsCallbackDefault) {
            lookaheadScopeImpl2 = new LookaheadScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$onAttach$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final LayoutCoordinates invoke() {
                    LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
                    while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                        layoutNode2 = layoutNode2.ToggleMessageCompanion;
                    }
                    Intrinsics.checkNotNull(layoutNode2);
                    return layoutNode2.ICustomTabsCallback_Parcel.getIsEnabledMessage();
                }

                {
                    super(0);
                }
            });
        } else {
            int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(512);
            if (!intermediateLayoutModifierNode.getWakelockPlusApiCompanion().getToggleMessage()) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            Modifier.Node wakelockPlusApiCodec = intermediateLayoutModifierNode.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
            LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(intermediateLayoutModifierNode);
            IntermediateLayoutModifierNode intermediateLayoutModifierNode2 = null;
            while (layoutNodeIsEnabledMessage != null) {
                if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                    while (wakelockPlusApiCodec != null) {
                        if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            MutableVector mutableVector = null;
                            Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCodec;
                            while (nodeColorUtilsCompanion != null) {
                                if (nodeColorUtilsCompanion instanceof IntermediateLayoutModifierNode) {
                                    intermediateLayoutModifierNode2 = (IntermediateLayoutModifierNode) nodeColorUtilsCompanion;
                                } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                    int i = 0;
                                    for (Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodeColorUtilsCompanion = isEnabledMessageCompanion;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeColorUtilsCompanion != null) {
                                                    if (mutableVector != null) {
                                                        mutableVector.FlutterError(nodeColorUtilsCompanion);
                                                    }
                                                    nodeColorUtilsCompanion = null;
                                                }
                                                if (mutableVector != null) {
                                                    mutableVector.FlutterError(isEnabledMessageCompanion);
                                                }
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                            }
                        }
                        wakelockPlusApiCodec = wakelockPlusApiCodec.getWakelockPlusApiCodec();
                    }
                }
                layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
                while (layoutNodeIsEnabledMessage != null && layoutNodeIsEnabledMessage.CoroutineDebuggingKt) {
                    layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
                }
                wakelockPlusApiCodec = (layoutNodeIsEnabledMessage == null || (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel.getToggleMessage();
            }
            if (intermediateLayoutModifierNode2 == null || (lookaheadScopeImpl = intermediateLayoutModifierNode2.ColorUtilsCompanion) == null) {
                lookaheadScopeImpl = this.ColorUtilsCompanion;
            }
            lookaheadScopeImpl2 = lookaheadScopeImpl;
        }
        this.ColorUtils = lookaheadScopeImpl2;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(j);
        return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$measure$1$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtilsCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, 0, 0, 0.0f);
            }

            {
                super(1);
            }
        });
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001a\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u000bJ=\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0019\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013¢\u0006\u0002\b\u0016H\u0014ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u001a8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001bR\u0016\u0010\f\u001a\u00020\u00018\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\n\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/layout/IntermediateLayoutModifierNode$IntermediateMeasurablePlaceable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/Placeable;", "p0", "<init>", "(Landroidx/compose/ui/layout/IntermediateLayoutModifierNode;Landroidx/compose/ui/layout/Measurable;)V", "Landroidx/compose/ui/layout/AlignmentLine;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "ColorUtilsCompanion", "(I)I", "ColorUtils", "Landroidx/compose/ui/unit/Constraints;", "(J)Landroidx/compose/ui/layout/Placeable;", "IsEnabledMessage", "Landroidx/compose/ui/unit/IntOffset;", "", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "p2", "FlutterError", "(JFLkotlin/jvm/functions/Function1;)V", "", "()Ljava/lang/Object;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/Placeable;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class IntermediateMeasurablePlaceable extends Placeable implements Measurable {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public Placeable IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public Measurable ColorUtils;

        public IntermediateMeasurablePlaceable(Measurable measurable) {
            this.ColorUtils = measurable;
        }

        @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: FlutterError */
        public final Object getICustomTabsServiceDefault() {
            return this.ColorUtils.getICustomTabsServiceDefault();
        }

        @Override // androidx.compose.ui.layout.Measured
        public final int IsEnabledMessageCompanion(AlignmentLine p0) {
            Placeable placeable = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(placeable);
            return placeable.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessageCompanion(int p0) {
            return this.ColorUtils.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtils(int p0) {
            return this.ColorUtils.ColorUtils(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessage(int p0) {
            return this.ColorUtils.IsEnabledMessage(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtilsCompanion(int p0) {
            return this.ColorUtils.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable ColorUtilsCompanion(long p0) {
            Placeable placeableColorUtilsCompanion;
            long jFlutterError;
            if (!IntermediateLayoutModifierNode.this.IsEnabledMessage) {
                Measurable measurable = this.ColorUtils;
                Constraints constraints = IntermediateLayoutModifierNode.this.WakelockPlusApiCompanion;
                Intrinsics.checkNotNull(constraints);
                placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(constraints.IsEnabledMessage);
                IntermediateLayoutModifierNode intermediateLayoutModifierNode = IntermediateLayoutModifierNode.this;
                Constraints constraints2 = intermediateLayoutModifierNode.WakelockPlusApiCompanion;
                Intrinsics.checkNotNull(constraints2);
                Messages_gKt(constraints2.IsEnabledMessage);
                if (intermediateLayoutModifierNode.IsEnabledMessage) {
                    jFlutterError = IntSizeKt.FlutterError(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage);
                } else {
                    jFlutterError = intermediateLayoutModifierNode.FlutterError.ToggleMessageCompanion;
                }
                WakelockPlusApiCompanion(jFlutterError);
            } else {
                placeableColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(p0);
                Messages_gKt(p0);
                WakelockPlusApiCompanion(IntSizeKt.FlutterError(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage));
            }
            this.IsEnabledMessageCompanion = placeableColorUtilsCompanion;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.compose.ui.layout.Placeable
        public final void FlutterError(long p0, float p1, Function1<? super GraphicsLayerScope, Unit> p2) {
            Unit unit;
            if (!IntermediateLayoutModifierNode.this.IsEnabledMessage) {
                IntOffset.Companion companion = IntOffset.INSTANCE;
                p0 = IntOffset.Companion.FlutterError();
            }
            NodeCoordinator isEnabledMessage = IntermediateLayoutModifierNode.this.getWakelockPlusApiCompanion().getIsEnabledMessage();
            Intrinsics.checkNotNull(isEnabledMessage);
            isEnabledMessage.getMessages_gKt();
            if (p2 != null) {
                Placeable placeable = this.IsEnabledMessageCompanion;
                if (placeable != null) {
                    Placeable.PlacementScope.FlutterError(placeable, p0, p1, p2);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
            }
            Placeable placeable2 = this.IsEnabledMessageCompanion;
            if (placeable2 != null) {
                Placeable.PlacementScope.IsEnabledMessage(placeable2, p0, p1);
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JL\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u00178WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0011\u001a\u00020\u001c8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001b\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010 R\u0019\u0010#\u001a\u00020!8\u0017@\u0017X\u0097\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001b\u0010\"\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/layout/IntermediateLayoutModifierNode$IntermediateMeasureScopeImpl;", "Landroidx/compose/ui/layout/IntermediateMeasureScope;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroidx/compose/ui/layout/IntermediateLayoutModifierNode;)V", "", "p0", "p1", "", "Landroidx/compose/ui/layout/AlignmentLine;", "p2", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "p3", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "IsEnabledMessageCompanion", "", "ColorUtils", "()F", "FlutterError", "ColorUtilsCompanion", "", "q_", "()Z", "Landroidx/compose/ui/unit/LayoutDirection;", "()Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/IntSize;", "J", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class IntermediateMeasureScopeImpl implements IntermediateMeasureScope, CoroutineScope {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public long ToggleMessageCompanion;

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        public final boolean q_() {
            return false;
        }

        public IntermediateMeasureScopeImpl() {
            IntSize.Companion companion = IntSize.INSTANCE;
            this.ToggleMessageCompanion = IntSize.Companion.IsEnabledMessage();
        }

        @Override // androidx.compose.ui.layout.MeasureScope
        public final MeasureResult IsEnabledMessage(final int p0, final int p1, final Map<AlignmentLine, Integer> p2, final Function1<? super Placeable.PlacementScope, Unit> p3) {
            final IntermediateLayoutModifierNode intermediateLayoutModifierNode = IntermediateLayoutModifierNode.this;
            return new MeasureResult(p0, p1, p2, p3, intermediateLayoutModifierNode) { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$IntermediateMeasureScopeImpl$layout$1

                /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
                private final int IsEnabledMessage;
                final /* synthetic */ IntermediateLayoutModifierNode ColorUtilsCompanion;

                /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
                private final Map<AlignmentLine, Integer> ColorUtilsCompanion;

                /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
                private final int FlutterError;
                final /* synthetic */ Function1<Placeable.PlacementScope, Unit> IsEnabledMessageCompanion;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.IsEnabledMessageCompanion = p3;
                    this.ColorUtilsCompanion = intermediateLayoutModifierNode;
                    this.FlutterError = p0;
                    this.IsEnabledMessage = p1;
                    this.ColorUtilsCompanion = p2;
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
                    Function1<Placeable.PlacementScope, Unit> function1 = this.IsEnabledMessageCompanion;
                    NodeCoordinator isEnabledMessage = this.ColorUtilsCompanion.getIsEnabledMessage();
                    Intrinsics.checkNotNull(isEnabledMessage);
                    function1.invoke(isEnabledMessage.getMessages_gKt());
                }

                @Override // androidx.compose.ui.layout.MeasureResult
                /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
                public final int getFlutterError() {
                    return this.FlutterError;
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
            };
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
        /* JADX INFO: renamed from: IsEnabledMessageCompanion */
        public final LayoutDirection getColorUtilsCompanion() {
            NodeCoordinator isEnabledMessage = IntermediateLayoutModifierNode.this.getIsEnabledMessage();
            Intrinsics.checkNotNull(isEnabledMessage);
            return isEnabledMessage.getColorUtilsCompanion();
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: ColorUtils */
        public final float getColorUtilsCompanion() {
            NodeCoordinator isEnabledMessage = IntermediateLayoutModifierNode.this.getIsEnabledMessage();
            Intrinsics.checkNotNull(isEnabledMessage);
            return isEnabledMessage.getColorUtilsCompanion();
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final float getIsEnabledMessage() {
            NodeCoordinator isEnabledMessage = IntermediateLayoutModifierNode.this.getIsEnabledMessage();
            Intrinsics.checkNotNull(isEnabledMessage);
            return isEnabledMessage.getIsEnabledMessage();
        }

        @Override // kotlinx.coroutines.CoroutineScope
        public final CoroutineContext getCoroutineContext() {
            return IntermediateLayoutModifierNode.this.CoroutineDebuggingKt().getCoroutineContext();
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
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtils(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessage(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }
}
