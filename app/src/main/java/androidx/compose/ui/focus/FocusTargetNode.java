package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u001eB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0007R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\t\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00108W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0011\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0011\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0016\u0010\u0019\u001a\u00020\u001c8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u001d"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusTargetModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "<init>", "()V", "Landroidx/compose/ui/focus/FocusProperties;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/focus/FocusProperties;", "", "ToggleMessageCompanion", "j_", "i_", "WakelockPlusApi", "Landroidx/compose/ui/focus/FocusStateImpl;", "ColorUtilsCompanion", "Landroidx/compose/ui/focus/FocusStateImpl;", "ColorUtils", "p0", "WakelockPlusApiCompanion", "()Landroidx/compose/ui/focus/FocusStateImpl;", "(Landroidx/compose/ui/focus/FocusStateImpl;)V", "", "IsEnabledMessage", "Z", "FlutterError", "", "I", "FocusTargetElement"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FocusTargetNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, FocusTargetModifierNode, ObserverModifierNode, ModifierLocalModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    FocusStateImpl ColorUtils = FocusStateImpl.Inactive;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    public final FocusStateImpl WakelockPlusApiCompanion() {
        FocusStateImpl focusStateImpl;
        FocusTransactionManager focusTransactionManagerColorUtilsCompanion = FocusTargetNodeKt.ColorUtilsCompanion(this);
        return (focusTransactionManagerColorUtilsCompanion == null || (focusStateImpl = focusTransactionManagerColorUtilsCompanion.ColorUtilsCompanion.get(this)) == null) ? this.ColorUtils : focusStateImpl;
    }

    public final void ColorUtilsCompanion(FocusStateImpl focusStateImpl) {
        Map<FocusTargetNode, FocusStateImpl> map = FocusTargetNodeKt.IsEnabledMessage(this).ColorUtilsCompanion;
        if (focusStateImpl == null) {
            throw new IllegalStateException("requires a non-null focus state".toString());
        }
        map.put(this, focusStateImpl);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void j_() {
        FocusStateImpl focusStateImplWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        ToggleMessageCompanion();
        if (focusStateImplWakelockPlusApiCompanion != WakelockPlusApiCompanion()) {
            FocusEventModifierNodeKt.IsEnabledMessage(this);
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void i_() {
        int i = WhenMappings.$EnumSwitchMapping$0[WakelockPlusApiCompanion().ordinal()];
        if (i == 1 || i == 2) {
            DelegatableNodeKt.FlutterError((DelegatableNode) this).get_CREATION().ColorUtilsCompanion(true);
            return;
        }
        if (i != 3) {
            if (i == 4) {
                WakelockPlusApi();
                return;
            }
            return;
        }
        WakelockPlusApi();
        FocusTransactionManager focusTransactionManagerIsEnabledMessage = FocusTargetNodeKt.IsEnabledMessage(this);
        try {
            if (focusTransactionManagerIsEnabledMessage.ColorUtils) {
                FocusTransactionManager.IsEnabledMessageCompanion(focusTransactionManagerIsEnabledMessage);
            }
            focusTransactionManagerIsEnabledMessage.ColorUtils = true;
            FocusStateImpl focusStateImpl = FocusStateImpl.Inactive;
            Map<FocusTargetNode, FocusStateImpl> map = FocusTargetNodeKt.IsEnabledMessage(this).ColorUtilsCompanion;
            if (focusStateImpl != null) {
                map.put(this, focusStateImpl);
                Unit unit = Unit.INSTANCE;
                return;
            }
            throw new IllegalStateException("requires a non-null focus state".toString());
        } finally {
            FocusTransactionManager.FlutterError(focusTransactionManagerIsEnabledMessage);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v14 */
    public final FocusProperties IsEnabledMessageCompanion() {
        NodeChain iCustomTabsCallback_Parcel;
        FocusPropertiesImpl focusPropertiesImpl = new FocusPropertiesImpl();
        FocusTargetNode focusTargetNode = this;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(2048);
        int iIsEnabledMessageCompanion2 = NodeKind.IsEnabledMessageCompanion(1024);
        Modifier.Node wakelockPlusApiCompanion = focusTargetNode.getWakelockPlusApiCompanion();
        int i = iIsEnabledMessageCompanion | iIsEnabledMessageCompanion2;
        if (!focusTargetNode.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node wakelockPlusApiCompanion2 = focusTargetNode.getWakelockPlusApiCompanion();
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode);
        loop0: while (layoutNodeIsEnabledMessage != null) {
            if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & i) != 0) {
                while (wakelockPlusApiCompanion2 != null) {
                    if ((wakelockPlusApiCompanion2.getToggleMessageCompanion() & i) != 0) {
                        if (wakelockPlusApiCompanion2 != wakelockPlusApiCompanion && (wakelockPlusApiCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                            break loop0;
                        }
                        if ((wakelockPlusApiCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCompanion2;
                            MutableVector mutableVector = null;
                            while (nodeColorUtilsCompanion != 0) {
                                if (nodeColorUtilsCompanion instanceof FocusPropertiesModifierNode) {
                                    ((FocusPropertiesModifierNode) nodeColorUtilsCompanion).IsEnabledMessage(focusPropertiesImpl);
                                } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                    Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                                    int i2 = 0;
                                    nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                    while (isEnabledMessageCompanion != null) {
                                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                nodeColorUtilsCompanion = isEnabledMessageCompanion;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeColorUtilsCompanion != 0) {
                                                    if (mutableVector != null) {
                                                        mutableVector.FlutterError(nodeColorUtilsCompanion);
                                                    }
                                                    nodeColorUtilsCompanion = 0;
                                                }
                                                if (mutableVector != null) {
                                                    mutableVector.FlutterError(isEnabledMessageCompanion);
                                                }
                                            }
                                        }
                                        isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                        nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                            }
                        }
                    }
                    wakelockPlusApiCompanion2 = wakelockPlusApiCompanion2.getWakelockPlusApiCodec();
                }
            }
            layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
            while (layoutNodeIsEnabledMessage != null && layoutNodeIsEnabledMessage.CoroutineDebuggingKt) {
                layoutNodeIsEnabledMessage = layoutNodeIsEnabledMessage.ToggleMessageCompanion;
            }
            wakelockPlusApiCompanion2 = (layoutNodeIsEnabledMessage == null || (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) == null) ? null : iCustomTabsCallback_Parcel.getToggleMessage();
        }
        return focusPropertiesImpl;
    }

    public final void ToggleMessageCompanion() {
        FocusProperties focusProperties;
        int i = WhenMappings.$EnumSwitchMapping$0[WakelockPlusApiCompanion().ordinal()];
        if (i == 1 || i == 2) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ObserverModifierNodeKt.ColorUtils(this, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusTargetNode$invalidateFocus$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessage();
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [T, androidx.compose.ui.focus.FocusProperties] */
                public final void IsEnabledMessage() {
                    objectRef.element = this.IsEnabledMessageCompanion();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            if (objectRef.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                focusProperties = null;
            } else {
                focusProperties = (FocusProperties) objectRef.element;
            }
            if (focusProperties.getIsEnabledMessageCompanion()) {
                return;
            }
            DelegatableNodeKt.FlutterError((DelegatableNode) this).get_CREATION().ColorUtilsCompanion(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r10v7 */
    public final void WakelockPlusApi() {
        NodeChain iCustomTabsCallback_Parcel;
        Modifier.Node wakelockPlusApiCompanion = getWakelockPlusApiCompanion();
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(4096);
        MutableVector mutableVector = null;
        while (true) {
            int i = 0;
            if (wakelockPlusApiCompanion == 0) {
                break;
            }
            if (wakelockPlusApiCompanion instanceof FocusEventModifierNode) {
                FocusEventModifierNodeKt.ColorUtilsCompanion((FocusEventModifierNode) wakelockPlusApiCompanion);
            } else if ((wakelockPlusApiCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (wakelockPlusApiCompanion instanceof DelegatingNode)) {
                Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) wakelockPlusApiCompanion).IsEnabledMessage;
                wakelockPlusApiCompanion = wakelockPlusApiCompanion;
                while (isEnabledMessageCompanion != null) {
                    if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        i++;
                        if (i == 1) {
                            wakelockPlusApiCompanion = isEnabledMessageCompanion;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(new Modifier.Node[16]);
                            }
                            if (wakelockPlusApiCompanion != 0) {
                                if (mutableVector != null) {
                                    mutableVector.FlutterError(wakelockPlusApiCompanion);
                                }
                                wakelockPlusApiCompanion = 0;
                            }
                            if (mutableVector != null) {
                                mutableVector.FlutterError(isEnabledMessageCompanion);
                            }
                        }
                    }
                    isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                    wakelockPlusApiCompanion = wakelockPlusApiCompanion;
                }
                if (i != 1) {
                }
            }
            wakelockPlusApiCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
        }
        FocusTargetNode focusTargetNode = this;
        int iIsEnabledMessageCompanion2 = NodeKind.IsEnabledMessageCompanion(4096) | NodeKind.IsEnabledMessageCompanion(1024);
        if (!focusTargetNode.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node wakelockPlusApiCodec = focusTargetNode.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(focusTargetNode);
        while (layoutNodeIsEnabledMessage != null) {
            if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion2) != 0) {
                while (wakelockPlusApiCodec != null) {
                    if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (NodeKind.IsEnabledMessageCompanion(1024) & wakelockPlusApiCodec.getToggleMessageCompanion()) == 0 && wakelockPlusApiCodec.getToggleMessage()) {
                        int iIsEnabledMessageCompanion3 = NodeKind.IsEnabledMessageCompanion(4096);
                        MutableVector mutableVector2 = null;
                        Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCodec;
                        while (nodeColorUtilsCompanion != 0) {
                            if (nodeColorUtilsCompanion instanceof FocusEventModifierNode) {
                                FocusEventModifierNodeKt.ColorUtilsCompanion((FocusEventModifierNode) nodeColorUtilsCompanion);
                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion3) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                                int i2 = 0;
                                nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                while (isEnabledMessageCompanion2 != null) {
                                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion3) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (nodeColorUtilsCompanion != 0) {
                                                if (mutableVector2 != null) {
                                                    mutableVector2.FlutterError(nodeColorUtilsCompanion);
                                                }
                                                nodeColorUtilsCompanion = 0;
                                            }
                                            if (mutableVector2 != null) {
                                                mutableVector2.FlutterError(isEnabledMessageCompanion2);
                                            }
                                        }
                                    }
                                    isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion();
                                    nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                }
                                if (i2 != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector2);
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
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode$FocusTargetElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/focus/FocusTargetNode;", "<init>", "()V", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class FocusTargetElement extends ModifierNodeElement<FocusTargetNode> {
        public static final FocusTargetElement INSTANCE = new FocusTargetElement();

        public final boolean equals(Object p0) {
            return p0 == this;
        }

        public final int hashCode() {
            return 1739042953;
        }

        private FocusTargetElement() {
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* synthetic */ Modifier.Node IsEnabledMessage() {
            return new FocusTargetNode();
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[FocusStateImpl.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusStateImpl.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FocusStateImpl.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final /* synthetic */ ModifierLocalMap getIsEnabledMessage() {
        return ModifierLocalModifierNode.CC.ColorUtils();
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public final /* synthetic */ Object ColorUtilsCompanion(ModifierLocal modifierLocal) {
        return ModifierLocalModifierNode.CC.IsEnabledMessage(this, modifierLocal);
    }
}
