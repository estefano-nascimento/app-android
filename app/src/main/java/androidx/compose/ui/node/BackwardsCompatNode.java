package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.BuildDrawCacheParams;
import androidx.compose.ui.draw.DrawCacheModifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.focus.FocusEventModifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusOrder;
import androidx.compose.ui.focus.FocusOrderModifier;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusRequesterModifier;
import androidx.compose.ui.focus.FocusRequesterModifierNode;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputFilter;
import androidx.compose.ui.input.pointer.PointerInputModifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.modifier.BackwardsCompatLocalMap;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifier;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashSet;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000fB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0016\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0015H\u0000¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020!H\u0016¢\u0006\u0004\b\u0016\u0010\"J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020#H\u0016¢\u0006\u0004\b\u0016\u0010$J\u000f\u0010%\u001a\u00020\u0015H\u0016¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010%\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010$J*\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020&2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010+J\u001a\u0010%\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010,J\u000f\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010\u001bJ\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0015H\u0002¢\u0006\u0004\b1\u0010\u001dJ\u000f\u00102\u001a\u00020\u0015H\u0002¢\u0006\u0004\b2\u0010\u001dJ\r\u00103\u001a\u00020\u0015¢\u0006\u0004\b3\u0010\u001dJ\u001b\u00105\u001a\u00020\u00152\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u000304H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00108\u001a\u00020\u0015*\u000207H\u0016¢\u0006\u0004\b8\u00109J\u0013\u00108\u001a\u00020\u0015*\u00020:H\u0016¢\u0006\u0004\b8\u0010;J#\u0010?\u001a\u00020>*\u00020<2\u0006\u0010\u0011\u001a\u00020=2\u0006\u0010(\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J#\u00105\u001a\u00020>*\u00020<2\u0006\u0010\u0011\u001a\u00020=2\u0006\u0010(\u001a\u00020>H\u0016¢\u0006\u0004\b5\u0010@J&\u0010\u0016\u001a\u00020D*\u00020A2\u0006\u0010\u0011\u001a\u00020B2\u0006\u0010(\u001a\u00020CH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010EJ#\u00108\u001a\u00020>*\u00020<2\u0006\u0010\u0011\u001a\u00020=2\u0006\u0010(\u001a\u00020>H\u0016¢\u0006\u0004\b8\u0010@J#\u0010%\u001a\u00020>*\u00020<2\u0006\u0010\u0011\u001a\u00020=2\u0006\u0010(\u001a\u00020>H\u0016¢\u0006\u0004\b%\u0010@J\u001f\u00105\u001a\u0004\u0018\u00010G*\u00020F2\b\u0010\u0011\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\b5\u0010HR\u0018\u0010%\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010JR\u0014\u0010?\u001a\u00020F8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010KR*\u00105\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010L\u001a\u0004\bM\u0010N\"\u0004\b?\u0010\u0013R\u0016\u00108\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010OR\u0014\u0010\u0016\u001a\u00020\u00188WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010QR\u0014\u0010U\u001a\u00020R8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010\u001e\u001a\u00020V8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010WR4\u0010^\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030Y0Xj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030Y`Z8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0016\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010-\u001a\u00020_8WX\u0096\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b`\u0010aR$\u0010\\\u001a\u00028\u0000\"\u0004\b\u0000\u0010b*\b\u0012\u0004\u0012\u00028\u00000Y8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/node/BackwardsCompatNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/node/OwnerScope;", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/Modifier$Element;", "p0", "<init>", "(Landroidx/compose/ui/Modifier$Element;)V", "Landroidx/compose/ui/focus/FocusProperties;", "", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusProperties;)V", "", "(Z)V", "k_", "()Z", "n_", "()V", "ToggleMessageCompanion", "ToggleMessage", "IEngagementSignalsCallback_Parcel", "Landroidx/compose/ui/focus/FocusState;", "(Landroidx/compose/ui/focus/FocusState;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "ColorUtilsCompanion", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "p1", "Landroidx/compose/ui/unit/IntSize;", "p2", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "(J)V", "WakelockPlusApi", "", "toString", "()Ljava/lang/String;", "IEngagementSignalsCallbackStubProxy", "IPostMessageService", "IEngagementSignalsCallbackStub", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "ColorUtils", "(Landroidx/compose/ui/modifier/ModifierLocalProvider;)V", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "FlutterError", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/unit/Density;", "", "(Landroidx/compose/ui/unit/Density;Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/ui/modifier/BackwardsCompatLocalMap;", "Landroidx/compose/ui/modifier/BackwardsCompatLocalMap;", "()Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/Modifier$Element;", "WakelockPlusApiCodec", "()Landroidx/compose/ui/Modifier$Element;", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/unit/LayoutDirection;", "ArtificialStackFrames", "()Landroidx/compose/ui/unit/LayoutDirection;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "Ljava/util/HashSet;", "Landroidx/compose/ui/modifier/ModifierLocal;", "Lkotlin/collections/ColorUtils;", "Ljava/util/HashSet;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/util/HashSet;", "Messages_gKt", "Landroidx/compose/ui/geometry/Size;", "WakelockPlusApiCompanioncodec2", "()J", "T", "(Landroidx/compose/ui/modifier/ModifierLocal;)Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BackwardsCompatNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode, PointerInputModifierNode, ModifierLocalModifierNode, ModifierLocalReadScope, ParentDataModifierNode, LayoutAwareModifierNode, GlobalPositionAwareModifierNode, FocusEventModifierNode, FocusPropertiesModifierNode, FocusRequesterModifierNode, OwnerScope, BuildDrawCacheParams {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private BackwardsCompatLocalMap ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private LayoutCoordinates ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private HashSet<ModifierLocal<?>> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Modifier.Element ColorUtils;

    public BackwardsCompatNode(Modifier.Element element) {
        FlutterError(NodeKindKt.IsEnabledMessageCompanion(element));
        this.ColorUtils = element;
        this.IsEnabledMessageCompanion = true;
        this.Messages_gKt = new HashSet<>();
    }

    public final void FlutterError(Modifier.Element element) {
        if (getToggleMessage()) {
            IEngagementSignalsCallbackStubProxy();
        }
        this.ColorUtils = element;
        FlutterError(NodeKindKt.IsEnabledMessageCompanion(element));
        if (getToggleMessage()) {
            IsEnabledMessage(false);
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        IsEnabledMessage(true);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        IEngagementSignalsCallbackStubProxy();
    }

    private final void IEngagementSignalsCallbackStubProxy() {
        MutableVector<FocusRequesterModifierNode> mutableVectorFlutterError;
        int iIsEnabledMessage;
        if (!getToggleMessage()) {
            throw new IllegalStateException("unInitializeModifier called on unattached node".toString());
        }
        Modifier.Element element = this.ColorUtils;
        BackwardsCompatNode backwardsCompatNode = this;
        if ((NodeKind.IsEnabledMessageCompanion(32) & backwardsCompatNode.getToggleMessageCompanion()) != 0) {
            if (element instanceof ModifierLocalProvider) {
                BackwardsCompatNode backwardsCompatNode2 = this;
                ModifierLocalManager iPostMessageServiceStubProxy = DelegatableNodeKt.FlutterError((DelegatableNode) backwardsCompatNode2).getIPostMessageServiceStubProxy();
                ProvidableModifierLocal providableModifierLocalColorUtilsCompanion = ((ModifierLocalProvider) element).ColorUtilsCompanion();
                iPostMessageServiceStubProxy.ColorUtilsCompanion.FlutterError(DelegatableNodeKt.IsEnabledMessage(backwardsCompatNode2));
                iPostMessageServiceStubProxy.WakelockPlusApiCompanion.FlutterError(providableModifierLocalColorUtilsCompanion);
                iPostMessageServiceStubProxy.FlutterError();
            }
            if (element instanceof ModifierLocalConsumer) {
                ((ModifierLocalConsumer) element).ColorUtilsCompanion(BackwardsCompatNodeKt.FlutterError);
            }
        }
        if ((backwardsCompatNode.getToggleMessageCompanion() & NodeKind.IsEnabledMessageCompanion(8)) != 0) {
            DelegatableNodeKt.FlutterError((DelegatableNode) this).ICustomTabsServiceStub();
        }
        if (!(element instanceof FocusRequesterModifier) || (iIsEnabledMessage = (mutableVectorFlutterError = ((FocusRequesterModifier) element).IsEnabledMessageCompanion().FlutterError()).IsEnabledMessage(this)) < 0) {
            return;
        }
        mutableVectorFlutterError.IsEnabledMessage(iIsEnabledMessage);
    }

    private final void IsEnabledMessage(boolean p0) {
        if (!getToggleMessage()) {
            throw new IllegalStateException("initializeModifier called on unattached node".toString());
        }
        Modifier.Element element = this.ColorUtils;
        BackwardsCompatNode backwardsCompatNode = this;
        if ((NodeKind.IsEnabledMessageCompanion(32) & backwardsCompatNode.getToggleMessageCompanion()) != 0) {
            if (element instanceof ModifierLocalConsumer) {
                ColorUtilsCompanion(new Function0<Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$2
                    public final void FlutterError() {
                        this.ColorUtils.IEngagementSignalsCallbackStub();
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        FlutterError();
                        return Unit.INSTANCE;
                    }

                    {
                        super(0);
                    }
                });
            }
            if (element instanceof ModifierLocalProvider) {
                ColorUtils((ModifierLocalProvider<?>) element);
            }
        }
        if ((NodeKind.IsEnabledMessageCompanion(4) & backwardsCompatNode.getToggleMessageCompanion()) != 0) {
            if (element instanceof DrawCacheModifier) {
                this.IsEnabledMessageCompanion = true;
            }
            if (!p0) {
                LayoutModifierNodeKt.FlutterError(this);
            }
        }
        if ((NodeKind.IsEnabledMessageCompanion(2) & backwardsCompatNode.getToggleMessageCompanion()) != 0) {
            if (BackwardsCompatNodeKt.ColorUtils(this)) {
                NodeCoordinator isEnabledMessage = getIsEnabledMessage();
                Intrinsics.checkNotNull(isEnabledMessage);
                ((LayoutModifierNodeCoordinator) isEnabledMessage).ColorUtils = this;
                OwnedLayer ownedLayer = isEnabledMessage.Messages_gKt;
                if (ownedLayer != null) {
                    ownedLayer.invalidate();
                }
            }
            if (!p0) {
                LayoutModifierNodeKt.FlutterError(this);
                LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(this);
                if (layoutNodeIsEnabledMessage._CREATION != null) {
                    LayoutNode.FlutterError(layoutNodeIsEnabledMessage, false, false, 3);
                } else {
                    LayoutNode.IsEnabledMessage(layoutNodeIsEnabledMessage, false, false, 3);
                }
            }
        }
        if (element instanceof RemeasurementModifier) {
            ((RemeasurementModifier) element).FlutterError(DelegatableNodeKt.IsEnabledMessage(this));
        }
        if ((NodeKind.IsEnabledMessageCompanion(128) & backwardsCompatNode.getToggleMessageCompanion()) != 0) {
            if ((element instanceof OnRemeasuredModifier) && BackwardsCompatNodeKt.ColorUtils(this)) {
                LayoutNode layoutNodeIsEnabledMessage2 = DelegatableNodeKt.IsEnabledMessage(this);
                if (layoutNodeIsEnabledMessage2._CREATION != null) {
                    LayoutNode.FlutterError(layoutNodeIsEnabledMessage2, false, false, 3);
                } else {
                    LayoutNode.IsEnabledMessage(layoutNodeIsEnabledMessage2, false, false, 3);
                }
            }
            if (element instanceof OnPlacedModifier) {
                this.ToggleMessage = null;
                if (BackwardsCompatNodeKt.ColorUtils(this)) {
                    DelegatableNodeKt.FlutterError((DelegatableNode) this).ColorUtilsCompanion(new Owner.OnLayoutCompletedListener() { // from class: androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$3
                        @Override // androidx.compose.ui.node.Owner.OnLayoutCompletedListener
                        public final void ColorUtils() {
                            if (this.FlutterError.ToggleMessage == null) {
                                BackwardsCompatNode backwardsCompatNode2 = this.FlutterError;
                                backwardsCompatNode2.ColorUtilsCompanion(DelegatableNodeKt.ColorUtils(backwardsCompatNode2, NodeKind.IsEnabledMessageCompanion(128)));
                            }
                        }
                    });
                }
            }
        }
        if ((NodeKind.IsEnabledMessageCompanion(256) & backwardsCompatNode.getToggleMessageCompanion()) != 0 && (element instanceof OnGloballyPositionedModifier) && BackwardsCompatNodeKt.ColorUtils(this)) {
            LayoutNode layoutNodeIsEnabledMessage3 = DelegatableNodeKt.IsEnabledMessage(this);
            if (layoutNodeIsEnabledMessage3._CREATION != null) {
                LayoutNode.FlutterError(layoutNodeIsEnabledMessage3, false, false, 3);
            } else {
                LayoutNode.IsEnabledMessage(layoutNodeIsEnabledMessage3, false, false, 3);
            }
        }
        if (element instanceof FocusRequesterModifier) {
            ((FocusRequesterModifier) element).IsEnabledMessageCompanion().FlutterError().FlutterError(this);
        }
        if ((NodeKind.IsEnabledMessageCompanion(16) & backwardsCompatNode.getToggleMessageCompanion()) != 0 && (element instanceof PointerInputModifier)) {
            ((PointerInputModifier) element).getIsEnabledMessageCompanion().ColorUtils = getIsEnabledMessage();
        }
        if ((NodeKind.IsEnabledMessageCompanion(8) & backwardsCompatNode.getToggleMessageCompanion()) != 0) {
            DelegatableNodeKt.FlutterError((DelegatableNode) this).ICustomTabsServiceStub();
        }
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final Density ColorUtils() {
        return DelegatableNodeKt.IsEnabledMessage(this).WakelockPlusApi;
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final LayoutDirection ArtificialStackFrames() {
        return DelegatableNodeKt.IsEnabledMessage(this)._BOUNDARY;
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final long WakelockPlusApiCompanioncodec2() {
        return IntSizeKt.IsEnabledMessageCompanion(DelegatableNodeKt.ColorUtils(this, NodeKind.IsEnabledMessageCompanion(128)).ToggleMessageCompanion());
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion = true;
        DrawModifierNodeKt.ColorUtilsCompanion(this);
    }

    private final void IPostMessageService() {
        final Modifier.Element element = this.ColorUtils;
        if (element instanceof DrawCacheModifier) {
            OwnerSnapshotObserver write = DelegatableNodeKt.FlutterError((DelegatableNode) this).getWrite();
            Function1 function1 = BackwardsCompatNodeKt.IsEnabledMessage;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNode$updateDrawCache$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessage();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage() {
                    BackwardsCompatNode backwardsCompatNode = this;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            write.ColorUtilsCompanion.ColorUtilsCompanion(this, function1, function0);
        }
        this.IsEnabledMessageCompanion = false;
    }

    public final void IEngagementSignalsCallback_Parcel() {
        this.IsEnabledMessageCompanion = true;
        DrawModifierNodeKt.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final ModifierLocalMap getIsEnabledMessageCompanion() {
        BackwardsCompatLocalMap backwardsCompatLocalMap = this.ColorUtilsCompanion;
        return backwardsCompatLocalMap != null ? backwardsCompatLocalMap : ModifierLocalModifierNodeKt.ColorUtils();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public final <T> T ColorUtilsCompanion(ModifierLocal<T> modifierLocal) {
        NodeChain iCustomTabsCallback_Parcel;
        this.Messages_gKt.add(modifierLocal);
        BackwardsCompatNode backwardsCompatNode = this;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(32);
        if (!backwardsCompatNode.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node wakelockPlusApiCodec = backwardsCompatNode.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(backwardsCompatNode);
        while (layoutNodeIsEnabledMessage != null) {
            if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                while (wakelockPlusApiCodec != null) {
                    if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        ?? ColorUtilsCompanion = wakelockPlusApiCodec;
                        ?? mutableVector = 0;
                        while (ColorUtilsCompanion != 0) {
                            if (ColorUtilsCompanion instanceof ModifierLocalModifierNode) {
                                ModifierLocalModifierNode modifierLocalModifierNode = (ModifierLocalModifierNode) ColorUtilsCompanion;
                                if (modifierLocalModifierNode.getIsEnabledMessageCompanion().IsEnabledMessage(modifierLocal)) {
                                    return (T) modifierLocalModifierNode.getIsEnabledMessageCompanion().IsEnabledMessageCompanion(modifierLocal);
                                }
                            } else if ((ColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (ColorUtilsCompanion instanceof DelegatingNode)) {
                                Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) ColorUtilsCompanion).IsEnabledMessage;
                                int i = 0;
                                ColorUtilsCompanion = ColorUtilsCompanion;
                                mutableVector = mutableVector;
                                while (isEnabledMessageCompanion != null) {
                                    if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i++;
                                        mutableVector = mutableVector;
                                        if (i == 1) {
                                            ColorUtilsCompanion = isEnabledMessageCompanion;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (ColorUtilsCompanion != 0) {
                                                if (mutableVector != 0) {
                                                    mutableVector.FlutterError(ColorUtilsCompanion);
                                                }
                                                ColorUtilsCompanion = 0;
                                            }
                                            if (mutableVector != 0) {
                                                mutableVector.FlutterError(isEnabledMessageCompanion);
                                            }
                                        }
                                    }
                                    isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                    ColorUtilsCompanion = ColorUtilsCompanion;
                                    mutableVector = mutableVector;
                                }
                                if (i != 1) {
                                }
                            }
                            ColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion((MutableVector) mutableVector);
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
        return modifierLocal.ColorUtilsCompanion().invoke();
    }

    public final void IEngagementSignalsCallbackStub() {
        if (getToggleMessage()) {
            this.Messages_gKt.clear();
            OwnerSnapshotObserver write = DelegatableNodeKt.FlutterError((DelegatableNode) this).getWrite();
            Function1 function1 = BackwardsCompatNodeKt.ColorUtils;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNode$updateModifierLocalConsumer$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }

                public final void FlutterError() {
                    Modifier.Element colorUtils = this.FlutterError.getColorUtils();
                    Intrinsics.checkNotNull(colorUtils, "");
                    ((ModifierLocalConsumer) colorUtils).ColorUtilsCompanion(this.FlutterError);
                }

                {
                    super(0);
                }
            };
            write.ColorUtilsCompanion.ColorUtilsCompanion(this, function1, function0);
        }
    }

    private final void ColorUtils(ModifierLocalProvider<?> p0) {
        BackwardsCompatLocalMap backwardsCompatLocalMap = this.ColorUtilsCompanion;
        if (backwardsCompatLocalMap != null && backwardsCompatLocalMap.IsEnabledMessage(p0.ColorUtilsCompanion())) {
            backwardsCompatLocalMap.IsEnabledMessageCompanion(p0);
            ModifierLocalManager iPostMessageServiceStubProxy = DelegatableNodeKt.FlutterError((DelegatableNode) this).getIPostMessageServiceStubProxy();
            ProvidableModifierLocal<?> providableModifierLocalColorUtilsCompanion = p0.ColorUtilsCompanion();
            iPostMessageServiceStubProxy.FlutterError.FlutterError(this);
            iPostMessageServiceStubProxy.ColorUtils.FlutterError(providableModifierLocalColorUtilsCompanion);
            iPostMessageServiceStubProxy.FlutterError();
            return;
        }
        this.ColorUtilsCompanion = new BackwardsCompatLocalMap(p0);
        if (BackwardsCompatNodeKt.ColorUtils(this)) {
            ModifierLocalManager iPostMessageServiceStubProxy2 = DelegatableNodeKt.FlutterError((DelegatableNode) this).getIPostMessageServiceStubProxy();
            ProvidableModifierLocal<?> providableModifierLocalColorUtilsCompanion2 = p0.ColorUtilsCompanion();
            iPostMessageServiceStubProxy2.FlutterError.FlutterError(this);
            iPostMessageServiceStubProxy2.ColorUtils.FlutterError(providableModifierLocalColorUtilsCompanion2);
            iPostMessageServiceStubProxy2.FlutterError();
        }
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return getToggleMessage();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        return ((LayoutModifier) element).ColorUtilsCompanion(measureScope, measurable, j);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        return ((LayoutModifier) element).IsEnabledMessage(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        return ((LayoutModifier) element).ColorUtilsCompanion(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        return ((LayoutModifier) element).FlutterError(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        return ((LayoutModifier) element).ColorUtils(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        DrawModifier drawModifier = (DrawModifier) element;
        if (this.IsEnabledMessageCompanion && (element instanceof DrawCacheModifier)) {
            IPostMessageService();
        }
        drawModifier.IsEnabledMessage(contentDrawScope);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        SemanticsConfiguration semanticsConfigurationColorUtils = ((SemanticsModifier) element).ColorUtils();
        Intrinsics.checkNotNull(semanticsPropertyReceiver, "");
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) semanticsPropertyReceiver;
        if (semanticsConfigurationColorUtils.ColorUtils) {
            semanticsConfiguration.ColorUtils = true;
        }
        if (semanticsConfigurationColorUtils.ColorUtilsCompanion) {
            semanticsConfiguration.ColorUtilsCompanion = true;
        }
        for (Map.Entry<SemanticsPropertyKey<?>, Object> entry : semanticsConfigurationColorUtils.FlutterError.entrySet()) {
            SemanticsPropertyKey<?> key = entry.getKey();
            Object value = entry.getValue();
            if (!semanticsConfiguration.FlutterError.containsKey(key)) {
                semanticsConfiguration.FlutterError.put(key, value);
            } else if (value instanceof AccessibilityAction) {
                Object obj = semanticsConfiguration.FlutterError.get(key);
                Intrinsics.checkNotNull(obj, "");
                AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                Map<SemanticsPropertyKey<?>, Object> map = semanticsConfiguration.FlutterError;
                String isEnabledMessageCompanion = accessibilityAction.getIsEnabledMessageCompanion();
                if (isEnabledMessageCompanion == null) {
                    isEnabledMessageCompanion = ((AccessibilityAction) value).getIsEnabledMessageCompanion();
                }
                Function functionColorUtils = accessibilityAction.ColorUtils();
                if (functionColorUtils == null) {
                    functionColorUtils = ((AccessibilityAction) value).ColorUtils();
                }
                map.put(key, new AccessibilityAction(isEnabledMessageCompanion, functionColorUtils));
            }
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void IsEnabledMessage(PointerEvent p0, PointerEventPass p1, long p2) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        ((PointerInputModifier) element).getIsEnabledMessageCompanion().IsEnabledMessage(p0, p1);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void ToggleMessageCompanion() {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        ((PointerInputModifier) element).getIsEnabledMessageCompanion().FlutterError();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final boolean WakelockPlusApi() {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        return ((PointerInputModifier) element).getIsEnabledMessageCompanion().IsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final boolean k_() {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        ((PointerInputModifier) element).getIsEnabledMessageCompanion();
        return PointerInputFilter.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public final Object ColorUtils(Density density, Object obj) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        return ((ParentDataModifier) element).IsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void IsEnabledMessage(LayoutCoordinates p0) {
        Modifier.Element element = this.ColorUtils;
        Intrinsics.checkNotNull(element, "");
        ((OnGloballyPositionedModifier) element).IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void ColorUtilsCompanion(long p0) {
        Modifier.Element element = this.ColorUtils;
        if (element instanceof OnRemeasuredModifier) {
            ((OnRemeasuredModifier) element).ColorUtils(p0);
        }
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void ColorUtilsCompanion(LayoutCoordinates p0) {
        this.ToggleMessage = p0;
        Modifier.Element element = this.ColorUtils;
        if (element instanceof OnPlacedModifier) {
        }
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void IsEnabledMessage(FocusState p0) {
        Modifier.Element element = this.ColorUtils;
        if (!(element instanceof FocusEventModifier)) {
            throw new IllegalStateException("onFocusEvent called on wrong node".toString());
        }
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public final void IsEnabledMessage(FocusProperties p0) {
        Modifier.Element element = this.ColorUtils;
        if (!(element instanceof FocusOrderModifier)) {
            throw new IllegalStateException("applyFocusProperties called on wrong node".toString());
        }
        new FocusOrder(p0);
    }

    public final String toString() {
        return this.ColorUtils.toString();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ void WakelockPlusApiCompanion() {
        PointerInputModifierNode.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ void Messages_gKt() {
        PointerInputModifierNode.CC.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final /* synthetic */ boolean getFlutterError() {
        return SemanticsModifierNode.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: o_ */
    public final /* synthetic */ boolean getColorUtils() {
        return SemanticsModifierNode.CC.ColorUtilsCompanion();
    }

    public final HashSet<ModifierLocal<?>> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final Modifier.Element getColorUtils() {
        return this.ColorUtils;
    }
}
