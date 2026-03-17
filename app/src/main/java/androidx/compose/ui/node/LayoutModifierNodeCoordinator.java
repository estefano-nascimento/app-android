package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.IntermediateLayoutModifierNode;
import androidx.compose.ui.layout.IntermediateLayoutModifierNode.IntermediateMeasurablePlaceable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.NodeMeasuringIntrinsics;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001a\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0014J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u001a2\u0019\u0010\u001e\u001a\u0015\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\f\u0018\u00010\u001b¢\u0006\u0002\b\u001dH\u0014ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u001fR\u0016\u0010\u0011\u001a\u00020\u00048\u0007@AX\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u001b\u0010\n\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010\"R\u001e\u0010\u0017\u001a\u0004\u0018\u00010#8\u0017@UX\u0096\f¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\u0015\u001a\u00020(8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/LayoutNode;", "p0", "Landroidx/compose/ui/node/LayoutModifierNode;", "p1", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/node/LayoutModifierNode;)V", "Landroidx/compose/ui/layout/AlignmentLine;", "", "IsEnabledMessage", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()V", "ColorUtilsCompanion", "(I)I", "ColorUtils", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/Placeable;", "(J)Landroidx/compose/ui/layout/Placeable;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/Canvas;", "FlutterError", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroidx/compose/ui/unit/IntOffset;", "", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "p2", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/LayoutModifierNode;", "ICustomTabsCallback", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/node/LookaheadDelegate;", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/node/LookaheadDelegate;", "WakelockPlusApiCodec", "()Landroidx/compose/ui/node/LookaheadDelegate;", "Landroidx/compose/ui/Modifier$Node;", "()Landroidx/compose/ui/Modifier$Node;", "Companion", "LookaheadDelegateForLayoutModifierNode"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutModifierNodeCoordinator extends NodeCoordinator {
    private static final Paint CoroutineDebuggingKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    LayoutModifierNode ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private Constraints IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private LookaheadDelegate FlutterError;

    public LayoutModifierNodeCoordinator(LayoutNode layoutNode, LayoutModifierNode layoutModifierNode) {
        super(layoutNode);
        this.ColorUtils = layoutModifierNode;
        this.FlutterError = layoutNode._CREATION != null ? new LookaheadDelegateForLayoutModifierNode() : null;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    /* JADX INFO: renamed from: ICustomTabsCallbackDefault */
    public final Modifier.Node getColorUtils() {
        return this.ColorUtils.getWakelockPlusApiCompanion();
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001a\u0010\t\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode;", "Landroidx/compose/ui/node/LookaheadDelegate;", "<init>", "(Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;)V", "Landroidx/compose/ui/layout/AlignmentLine;", "p0", "", "IsEnabledMessage", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "ColorUtilsCompanion", "(I)I", "ColorUtils", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/Placeable;", "(J)Landroidx/compose/ui/layout/Placeable;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class LookaheadDelegateForLayoutModifierNode extends LookaheadDelegate {
        public LookaheadDelegateForLayoutModifierNode() {
            super(LayoutModifierNodeCoordinator.this);
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable ColorUtilsCompanion(long p0) {
            LookaheadDelegateForLayoutModifierNode lookaheadDelegateForLayoutModifierNode = this;
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = LayoutModifierNodeCoordinator.this;
            lookaheadDelegateForLayoutModifierNode.Messages_gKt(p0);
            layoutModifierNodeCoordinator.IsEnabledMessage = Constraints.IsEnabledMessageCompanion(p0);
            NodeCoordinator nodeCoordinator = layoutModifierNodeCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            LookaheadDelegate.IsEnabledMessage(lookaheadDelegateForLayoutModifierNode, layoutModifierNodeCoordinator.ColorUtils.IsEnabledMessage(this, flutterError, p0));
            return lookaheadDelegateForLayoutModifierNode;
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public final int IsEnabledMessage(AlignmentLine p0) {
            int iColorUtils = LayoutModifierNodeCoordinatorKt.ColorUtils(this, p0);
            ToggleMessageCompanion().put(p0, Integer.valueOf(iColorUtils));
            return iColorUtils;
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtilsCompanion(int p0) {
            LayoutModifierNode layoutModifierNode = LayoutModifierNodeCoordinator.this.ColorUtils;
            NodeCoordinator nodeCoordinator = LayoutModifierNodeCoordinator.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return layoutModifierNode.FlutterError(this, flutterError, p0);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtils(int p0) {
            LayoutModifierNode layoutModifierNode = LayoutModifierNodeCoordinator.this.ColorUtils;
            NodeCoordinator nodeCoordinator = LayoutModifierNodeCoordinator.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return layoutModifierNode.ColorUtils(this, flutterError, p0);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessage(int p0) {
            LayoutModifierNode layoutModifierNode = LayoutModifierNodeCoordinator.this.ColorUtils;
            NodeCoordinator nodeCoordinator = LayoutModifierNodeCoordinator.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return layoutModifierNode.IsEnabledMessageCompanion(this, flutterError, p0);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessageCompanion(int p0) {
            LayoutModifierNode layoutModifierNode = LayoutModifierNodeCoordinator.this.ColorUtils;
            NodeCoordinator nodeCoordinator = LayoutModifierNodeCoordinator.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
            return layoutModifierNode.ColorUtilsCompanion(this, flutterError, p0);
        }
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final Placeable ColorUtilsCompanion(long p0) {
        MeasureResult measureResultIsEnabledMessage;
        Messages_gKt(p0);
        LayoutModifierNode layoutModifierNode = this.ColorUtils;
        if (layoutModifierNode instanceof IntermediateLayoutModifierNode) {
            IntermediateLayoutModifierNode intermediateLayoutModifierNode = (IntermediateLayoutModifierNode) layoutModifierNode;
            NodeCoordinator nodeCoordinator = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            NodeCoordinator nodeCoordinator2 = nodeCoordinator;
            LookaheadDelegate lookaheadDelegate = this.FlutterError;
            Intrinsics.checkNotNull(lookaheadDelegate);
            MeasureResult measureResult = lookaheadDelegate.IsEnabledMessageCompanion;
            if (measureResult == null) {
                throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
            }
            long jFlutterError = IntSizeKt.FlutterError(measureResult.getIsEnabledMessageCompanion(), measureResult.getIsEnabledMessage());
            Constraints constraints = this.IsEnabledMessage;
            Intrinsics.checkNotNull(constraints);
            long j = constraints.IsEnabledMessage;
            intermediateLayoutModifierNode.FlutterError.ToggleMessageCompanion = jFlutterError;
            intermediateLayoutModifierNode.WakelockPlusApiCompanion = Constraints.IsEnabledMessageCompanion(j);
            IntermediateLayoutModifierNode.IntermediateMeasurablePlaceable intermediateMeasurablePlaceable = intermediateLayoutModifierNode.IsEnabledMessageCompanion;
            if (intermediateMeasurablePlaceable == null) {
                intermediateMeasurablePlaceable = intermediateLayoutModifierNode.new IntermediateMeasurablePlaceable(nodeCoordinator2);
            }
            intermediateLayoutModifierNode.IsEnabledMessageCompanion = intermediateMeasurablePlaceable;
            intermediateMeasurablePlaceable.ColorUtils = nodeCoordinator2;
            measureResultIsEnabledMessage = intermediateLayoutModifierNode.WakelockPlusApi.invoke(intermediateLayoutModifierNode.FlutterError, intermediateMeasurablePlaceable, Constraints.IsEnabledMessageCompanion(p0));
        } else {
            NodeCoordinator nodeCoordinator3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator3);
            measureResultIsEnabledMessage = layoutModifierNode.IsEnabledMessage(this, nodeCoordinator3, p0);
        }
        IsEnabledMessageCompanion(measureResultIsEnabledMessage);
        LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = this;
        IEngagementSignalsCallback_Parcel();
        return layoutModifierNodeCoordinator;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int IsEnabledMessageCompanion(int p0) {
        LayoutModifierNode layoutModifierNode = this.ColorUtils;
        final IntermediateLayoutModifierNode intermediateLayoutModifierNode = layoutModifierNode instanceof IntermediateLayoutModifierNode ? (IntermediateLayoutModifierNode) layoutModifierNode : null;
        if (intermediateLayoutModifierNode != null) {
            NodeCoordinator nodeCoordinator = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            NodeMeasuringIntrinsics nodeMeasuringIntrinsics = NodeMeasuringIntrinsics.INSTANCE;
            return NodeMeasuringIntrinsics.FlutterError(new NodeMeasuringIntrinsics.MeasureBlock() { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$minIntermediateIntrinsicWidth$1
                @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.MeasureBlock
                public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
                    return intermediateLayoutModifierNode.WakelockPlusApi.invoke(intermediateLayoutModifierNode.FlutterError, measurable, Constraints.IsEnabledMessageCompanion(j));
                }
            }, this, nodeCoordinator, p0);
        }
        NodeCoordinator nodeCoordinator2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator2);
        return layoutModifierNode.ColorUtilsCompanion(this, nodeCoordinator2, p0);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int ColorUtils(int p0) {
        LayoutModifierNode layoutModifierNode = this.ColorUtils;
        final IntermediateLayoutModifierNode intermediateLayoutModifierNode = layoutModifierNode instanceof IntermediateLayoutModifierNode ? (IntermediateLayoutModifierNode) layoutModifierNode : null;
        if (intermediateLayoutModifierNode != null) {
            NodeCoordinator nodeCoordinator = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            NodeMeasuringIntrinsics nodeMeasuringIntrinsics = NodeMeasuringIntrinsics.INSTANCE;
            return NodeMeasuringIntrinsics.ColorUtils(new NodeMeasuringIntrinsics.MeasureBlock() { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$maxIntermediateIntrinsicWidth$1
                @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.MeasureBlock
                public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
                    return intermediateLayoutModifierNode.WakelockPlusApi.invoke(intermediateLayoutModifierNode.FlutterError, measurable, Constraints.IsEnabledMessageCompanion(j));
                }
            }, this, nodeCoordinator, p0);
        }
        NodeCoordinator nodeCoordinator2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator2);
        return layoutModifierNode.ColorUtils(this, nodeCoordinator2, p0);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int IsEnabledMessage(int p0) {
        LayoutModifierNode layoutModifierNode = this.ColorUtils;
        final IntermediateLayoutModifierNode intermediateLayoutModifierNode = layoutModifierNode instanceof IntermediateLayoutModifierNode ? (IntermediateLayoutModifierNode) layoutModifierNode : null;
        if (intermediateLayoutModifierNode != null) {
            NodeCoordinator nodeCoordinator = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            NodeMeasuringIntrinsics nodeMeasuringIntrinsics = NodeMeasuringIntrinsics.INSTANCE;
            return NodeMeasuringIntrinsics.ColorUtilsCompanion(new NodeMeasuringIntrinsics.MeasureBlock() { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$minIntermediateIntrinsicHeight$1
                @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.MeasureBlock
                public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
                    return intermediateLayoutModifierNode.WakelockPlusApi.invoke(intermediateLayoutModifierNode.FlutterError, measurable, Constraints.IsEnabledMessageCompanion(j));
                }
            }, this, nodeCoordinator, p0);
        }
        NodeCoordinator nodeCoordinator2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator2);
        return layoutModifierNode.IsEnabledMessageCompanion(this, nodeCoordinator2, p0);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int ColorUtilsCompanion(int p0) {
        LayoutModifierNode layoutModifierNode = this.ColorUtils;
        final IntermediateLayoutModifierNode intermediateLayoutModifierNode = layoutModifierNode instanceof IntermediateLayoutModifierNode ? (IntermediateLayoutModifierNode) layoutModifierNode : null;
        if (intermediateLayoutModifierNode != null) {
            NodeCoordinator nodeCoordinator = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(nodeCoordinator);
            NodeMeasuringIntrinsics nodeMeasuringIntrinsics = NodeMeasuringIntrinsics.INSTANCE;
            return NodeMeasuringIntrinsics.IsEnabledMessage(new NodeMeasuringIntrinsics.MeasureBlock() { // from class: androidx.compose.ui.layout.IntermediateLayoutModifierNode$maxIntermediateIntrinsicHeight$1
                @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.MeasureBlock
                public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
                    return intermediateLayoutModifierNode.WakelockPlusApi.invoke(intermediateLayoutModifierNode.FlutterError, measurable, Constraints.IsEnabledMessageCompanion(j));
                }
            }, this, nodeCoordinator, p0);
        }
        NodeCoordinator nodeCoordinator2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator2);
        return layoutModifierNode.FlutterError(this, nodeCoordinator2, p0);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    public final void FlutterError(long p0, float p1, Function1<? super GraphicsLayerScope, Unit> p2) {
        super.FlutterError(p0, p1, p2);
        if (this.ColorUtilsCompanion) {
            return;
        }
        IPostMessageServiceDefault();
        CoroutineDebuggingKt().WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    static {
        Paint paintColorUtilsCompanion = AndroidPaint_androidKt.ColorUtilsCompanion();
        Color.Companion companion = Color.INSTANCE;
        paintColorUtilsCompanion.IsEnabledMessage(Color.Companion.ColorUtils());
        paintColorUtilsCompanion.IsEnabledMessageCompanion(1.0f);
        PaintingStyle.Companion companion2 = PaintingStyle.INSTANCE;
        paintColorUtilsCompanion.ColorUtils(PaintingStyle.Companion.ColorUtilsCompanion());
        CoroutineDebuggingKt = paintColorUtilsCompanion;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final int IsEnabledMessage(AlignmentLine p0) {
        LookaheadDelegate lookaheadDelegate = this.FlutterError;
        if (lookaheadDelegate == null) {
            return LayoutModifierNodeCoordinatorKt.ColorUtils(this, p0);
        }
        Integer num = lookaheadDelegate.IsEnabledMessage.get(p0);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (this.FlutterError == null) {
            this.FlutterError = new LookaheadDelegateForLayoutModifierNode();
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void FlutterError(Canvas p0) {
        NodeCoordinator nodeCoordinator = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator);
        nodeCoordinator.IsEnabledMessageCompanion(p0);
        if (LayoutNodeKt.IsEnabledMessage(getIEngagementSignalsCallback()).getShowLayoutBounds()) {
            IsEnabledMessage(p0, CoroutineDebuggingKt);
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final LookaheadDelegate getFlutterError() {
        return this.FlutterError;
    }
}
