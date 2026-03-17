package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 02\u00020\u0001:\u000201B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u001a\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u001cJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0018J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020!2\u0019\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\n\u0018\u00010\"¢\u0006\u0002\b$H\u0014ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010%R\u001e\u0010\u001e\u001a\u0004\u0018\u00010&8\u0017@UX\u0096\f¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0019\u001a\u00020+8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator;", "Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/LayoutNode;", "p0", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/layout/AlignmentLine;", "", "IsEnabledMessage", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()V", "Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;", "Landroidx/compose/ui/geometry/Offset;", "p1", "Landroidx/compose/ui/node/HitTestResult;", "p2", "", "p3", "p4", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/node/NodeCoordinator$HitTestSource;JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "ColorUtilsCompanion", "(I)I", "ColorUtils", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/Placeable;", "(J)Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/graphics/Canvas;", "FlutterError", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroidx/compose/ui/unit/IntOffset;", "", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/LookaheadDelegate;", "ICustomTabsCallback", "Landroidx/compose/ui/node/LookaheadDelegate;", "WakelockPlusApiCodec", "()Landroidx/compose/ui/node/LookaheadDelegate;", "Landroidx/compose/ui/node/TailModifierNode;", "CoroutineDebuggingKt", "Landroidx/compose/ui/node/TailModifierNode;", "_CREATION", "()Landroidx/compose/ui/node/TailModifierNode;", "Companion", "LookaheadDelegateImpl"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InnerNodeCoordinator extends NodeCoordinator {
    private static final Paint FlutterError;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final TailModifierNode ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private LookaheadDelegate FlutterError;

    public InnerNodeCoordinator(LayoutNode layoutNode) {
        super(layoutNode);
        this.ColorUtils = new TailModifierNode();
        ICustomTabsCallbackDefault().IsEnabledMessageCompanion(this);
        this.FlutterError = layoutNode._CREATION != null ? new LookaheadDelegateImpl() : null;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001a\u0010\t\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0007\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0007\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl;", "Landroidx/compose/ui/node/LookaheadDelegate;", "<init>", "(Landroidx/compose/ui/node/InnerNodeCoordinator;)V", "Landroidx/compose/ui/layout/AlignmentLine;", "p0", "", "IsEnabledMessage", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "ColorUtilsCompanion", "(I)I", "ColorUtils", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/Placeable;", "(J)Landroidx/compose/ui/layout/Placeable;", "IsEnabledMessageCompanion", "", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class LookaheadDelegateImpl extends LookaheadDelegate {
        public LookaheadDelegateImpl() {
            super(InnerNodeCoordinator.this);
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable ColorUtilsCompanion(long p0) {
            LookaheadDelegateImpl lookaheadDelegateImpl = this;
            lookaheadDelegateImpl.Messages_gKt(p0);
            MutableVector<LayoutNode> mutableVectorICustomTabsCallback = getIEngagementSignalsCallback().ICustomTabsCallback();
            int i = mutableVectorICustomTabsCallback.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
                int i2 = 0;
                do {
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeArr[i2].ICustomTabsCallback.WakelockPlusApiCodec;
                    Intrinsics.checkNotNull(lookaheadPassDelegate);
                    lookaheadPassDelegate.ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
                    i2++;
                } while (i2 < i);
            }
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = getIEngagementSignalsCallback().ICustomTabsCallback.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(lookaheadPassDelegate2);
            LookaheadDelegate.IsEnabledMessage(lookaheadDelegateImpl, getIEngagementSignalsCallback().ICustomTabsService.IsEnabledMessage(this, lookaheadPassDelegate2.WakelockPlusApiCompanionExternalSyntheticLambda1(), p0));
            return lookaheadDelegateImpl;
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public final int IsEnabledMessage(AlignmentLine p0) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.ColorUtils.getIEngagementSignalsCallback().getICustomTabsCallback().WakelockPlusApiCodec;
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            Integer num = lookaheadPassDelegate.IsEnabledMessageCompanion().get(p0);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            ToggleMessageCompanion().put(p0, Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate
        protected final void IsEnabledMessage() {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = getIEngagementSignalsCallback().ICustomTabsCallback.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            lookaheadPassDelegate.ICustomTabsCallback();
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessageCompanion(int p0) {
            IntrinsicsPolicy iPostMessageServiceStub = getIEngagementSignalsCallback().getIPostMessageServiceStub();
            MeasurePolicy measurePolicyFlutterError = iPostMessageServiceStub.FlutterError();
            if (measurePolicyFlutterError == null) {
                throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.".toString());
            }
            NodeCoordinator nodeCoordinator = iPostMessageServiceStub.ColorUtils.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = iPostMessageServiceStub.ColorUtils.ICustomTabsCallback.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            return measurePolicyFlutterError.IsEnabledMessageCompanion(nodeCoordinator, lookaheadPassDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessage(int p0) {
            IntrinsicsPolicy iPostMessageServiceStub = getIEngagementSignalsCallback().getIPostMessageServiceStub();
            MeasurePolicy measurePolicyFlutterError = iPostMessageServiceStub.FlutterError();
            if (measurePolicyFlutterError == null) {
                throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.".toString());
            }
            NodeCoordinator nodeCoordinator = iPostMessageServiceStub.ColorUtils.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = iPostMessageServiceStub.ColorUtils.ICustomTabsCallback.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            return measurePolicyFlutterError.FlutterError(nodeCoordinator, lookaheadPassDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtils(int p0) {
            IntrinsicsPolicy iPostMessageServiceStub = getIEngagementSignalsCallback().getIPostMessageServiceStub();
            MeasurePolicy measurePolicyFlutterError = iPostMessageServiceStub.FlutterError();
            if (measurePolicyFlutterError == null) {
                throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.".toString());
            }
            NodeCoordinator nodeCoordinator = iPostMessageServiceStub.ColorUtils.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = iPostMessageServiceStub.ColorUtils.ICustomTabsCallback.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            return measurePolicyFlutterError.ColorUtils(nodeCoordinator, lookaheadPassDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtilsCompanion(int p0) {
            IntrinsicsPolicy iPostMessageServiceStub = getIEngagementSignalsCallback().getIPostMessageServiceStub();
            MeasurePolicy measurePolicyFlutterError = iPostMessageServiceStub.FlutterError();
            if (measurePolicyFlutterError == null) {
                throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.".toString());
            }
            NodeCoordinator nodeCoordinator = iPostMessageServiceStub.ColorUtils.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = iPostMessageServiceStub.ColorUtils.ICustomTabsCallback.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            return measurePolicyFlutterError.ColorUtilsCompanion(nodeCoordinator, lookaheadPassDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
        }
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final Placeable ColorUtilsCompanion(long p0) {
        Messages_gKt(p0);
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = getIEngagementSignalsCallback().ICustomTabsCallback();
        int i = mutableVectorICustomTabsCallback.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                layoutNodeArr[i2].ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames = LayoutNode.UsageByParent.NotUsed;
                i2++;
            } while (i2 < i);
        }
        IsEnabledMessageCompanion(getIEngagementSignalsCallback().ICustomTabsService.IsEnabledMessage(this, getIEngagementSignalsCallback().ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanionExternalSyntheticLambda1(), p0));
        IEngagementSignalsCallback_Parcel();
        return this;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int IsEnabledMessageCompanion(int p0) {
        IntrinsicsPolicy iPostMessageServiceStub = getIEngagementSignalsCallback().getIPostMessageServiceStub();
        MeasurePolicy measurePolicyFlutterError = iPostMessageServiceStub.FlutterError();
        if (measurePolicyFlutterError != null) {
            return measurePolicyFlutterError.IsEnabledMessageCompanion(iPostMessageServiceStub.ColorUtils.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion, iPostMessageServiceStub.ColorUtils.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
        }
        throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.".toString());
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int IsEnabledMessage(int p0) {
        IntrinsicsPolicy iPostMessageServiceStub = getIEngagementSignalsCallback().getIPostMessageServiceStub();
        MeasurePolicy measurePolicyFlutterError = iPostMessageServiceStub.FlutterError();
        if (measurePolicyFlutterError != null) {
            return measurePolicyFlutterError.FlutterError(iPostMessageServiceStub.ColorUtils.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion, iPostMessageServiceStub.ColorUtils.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
        }
        throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.".toString());
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int ColorUtils(int p0) {
        IntrinsicsPolicy iPostMessageServiceStub = getIEngagementSignalsCallback().getIPostMessageServiceStub();
        MeasurePolicy measurePolicyFlutterError = iPostMessageServiceStub.FlutterError();
        if (measurePolicyFlutterError != null) {
            return measurePolicyFlutterError.ColorUtils(iPostMessageServiceStub.ColorUtils.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion, iPostMessageServiceStub.ColorUtils.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
        }
        throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.".toString());
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int ColorUtilsCompanion(int p0) {
        IntrinsicsPolicy iPostMessageServiceStub = getIEngagementSignalsCallback().getIPostMessageServiceStub();
        MeasurePolicy measurePolicyFlutterError = iPostMessageServiceStub.FlutterError();
        if (measurePolicyFlutterError != null) {
            return measurePolicyFlutterError.ColorUtilsCompanion(iPostMessageServiceStub.ColorUtils.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion, iPostMessageServiceStub.ColorUtils.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().WakelockPlusApiCompanionExternalSyntheticLambda1(), p0);
        }
        throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.".toString());
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    public final void FlutterError(long p0, float p1, Function1<? super GraphicsLayerScope, Unit> p2) {
        super.FlutterError(p0, p1, p2);
        if (this.ColorUtilsCompanion) {
            return;
        }
        IPostMessageServiceDefault();
        getIEngagementSignalsCallback().ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallback();
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void FlutterError(Canvas p0) {
        Owner ownerIsEnabledMessage = LayoutNodeKt.IsEnabledMessage(getIEngagementSignalsCallback());
        MutableVector<LayoutNode> mutableVectorICustomTabsCallbackDefault = getIEngagementSignalsCallback().ICustomTabsCallbackDefault();
        int i = mutableVectorICustomTabsCallbackDefault.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallbackDefault.IsEnabledMessage;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage) {
                    layoutNode.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.IsEnabledMessageCompanion(p0);
                }
                i2++;
            } while (i2 < i);
        }
        if (ownerIsEnabledMessage.getShowLayoutBounds()) {
            IsEnabledMessage(p0, FlutterError);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0092  */
    @Override // androidx.compose.ui.node.NodeCoordinator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(androidx.compose.ui.node.NodeCoordinator.HitTestSource r18, long r19, androidx.compose.ui.node.HitTestResult r21, boolean r22, boolean r23) {
        /*
            r17 = this;
            r0 = r17
            r8 = r19
            r10 = r21
            androidx.compose.ui.node.LayoutNode r1 = r17.getIEngagementSignalsCallback()
            r11 = r18
            boolean r1 = r11.IsEnabledMessage(r1)
            r2 = 0
            if (r1 == 0) goto L35
            boolean r1 = r0.ToggleMessageCompanion(r8)
            if (r1 == 0) goto L1c
            r2 = r23
            goto L32
        L1c:
            if (r22 == 0) goto L35
            long r3 = r17.ICustomTabsServiceStub()
            float r1 = r0.ColorUtils(r8, r3)
            boolean r3 = java.lang.Float.isInfinite(r1)
            if (r3 != 0) goto L35
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L35
        L32:
            r13 = r2
            r2 = 1
            goto L37
        L35:
            r13 = r23
        L37:
            if (r2 == 0) goto L9a
            int r14 = androidx.compose.ui.node.HitTestResult.ColorUtils(r21)
            androidx.compose.ui.node.LayoutNode r1 = r17.getIEngagementSignalsCallback()
            androidx.compose.runtime.collection.MutableVector r1 = r1.ICustomTabsCallbackDefault()
            int r2 = r1.ColorUtils
            if (r2 <= 0) goto L97
            T[] r15 = r1.IsEnabledMessage
            int r2 = r2 + (-1)
            r16 = r2
        L4f:
            r1 = r15[r16]
            r7 = r1
            androidx.compose.ui.node.LayoutNode r7 = (androidx.compose.ui.node.LayoutNode) r7
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r7.ICustomTabsCallback
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r1 = r1.getWakelockPlusApiCompanionExternalSyntheticLambda1()
            boolean r1 = r1.ToggleMessage
            if (r1 == 0) goto L92
            r1 = r18
            r2 = r7
            r3 = r19
            r5 = r21
            r6 = r22
            r12 = r7
            r7 = r13
            r1.IsEnabledMessage(r2, r3, r5, r6, r7)
            long r1 = r21.FlutterError()
            float r3 = androidx.compose.ui.node.DistanceAndInLayer.FlutterError(r1)
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L92
            boolean r1 = androidx.compose.ui.node.DistanceAndInLayer.ColorUtils(r1)
            if (r1 == 0) goto L92
            androidx.compose.ui.node.NodeChain r1 = r12.ICustomTabsCallback_Parcel
            androidx.compose.ui.node.NodeCoordinator r1 = r1.WakelockPlusApiCompanion
            boolean r1 = r1.IEngagementSignalsCallbackStubProxy()
            if (r1 == 0) goto L97
            int r1 = r21.getIsEnabledMessageCompanion()
            r2 = 1
            int r1 = r1 - r2
            r10.FlutterError = r1
            goto L93
        L92:
            r2 = 1
        L93:
            int r16 = r16 + (-1)
            if (r16 >= 0) goto L4f
        L97:
            androidx.compose.ui.node.HitTestResult.IsEnabledMessage(r10, r14)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.InnerNodeCoordinator.IsEnabledMessageCompanion(androidx.compose.ui.node.NodeCoordinator$HitTestSource, long, androidx.compose.ui.node.HitTestResult, boolean, boolean):void");
    }

    static {
        Paint paintColorUtilsCompanion = AndroidPaint_androidKt.ColorUtilsCompanion();
        Color.Companion companion = Color.INSTANCE;
        paintColorUtilsCompanion.IsEnabledMessage(Color.Companion.ColorUtilsCompanion());
        paintColorUtilsCompanion.IsEnabledMessageCompanion(1.0f);
        PaintingStyle.Companion companion2 = PaintingStyle.INSTANCE;
        paintColorUtilsCompanion.ColorUtils(PaintingStyle.Companion.ColorUtilsCompanion());
        FlutterError = paintColorUtilsCompanion;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final int IsEnabledMessage(AlignmentLine p0) {
        LookaheadDelegate lookaheadDelegate = this.FlutterError;
        if (lookaheadDelegate != null) {
            return lookaheadDelegate.IsEnabledMessage(p0);
        }
        Integer num = getIEngagementSignalsCallback().getICustomTabsCallback().WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion().get(p0);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (this.FlutterError == null) {
            this.FlutterError = new LookaheadDelegateImpl();
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    /* JADX INFO: renamed from: _CREATION, reason: from getter and merged with bridge method [inline-methods] */
    public final TailModifierNode getColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final LookaheadDelegate getFlutterError() {
        return this.FlutterError;
    }
}
