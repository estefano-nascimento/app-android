package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u000212B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJG\u0010\u0012\u001a\u00060\u0011R\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0014\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0017JC\u0010\t\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\t\u0010\u0018J\u000f\u0010\t\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\t\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\t\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u001dR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u001c\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u001e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00078\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010%\u001a\u00020#8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u001f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b\u0012\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u0010*\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020-8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b,\u0010.R\u001a\u00100\u001a\u00020\u00078\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b!\u0010/"}, d2 = {"Landroidx/compose/ui/node/NodeChain;", "", "Landroidx/compose/ui/node/LayoutNode;", "p0", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/Modifier$Element;", "Landroidx/compose/ui/Modifier$Node;", "p1", "ColorUtilsCompanion", "(Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Node;)Landroidx/compose/ui/Modifier$Node;", "", "Landroidx/compose/runtime/collection/MutableVector;", "p2", "p3", "", "p4", "Landroidx/compose/ui/node/NodeChain$Differ;", "FlutterError", "(Landroidx/compose/ui/Modifier$Node;ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/runtime/collection/MutableVector;Z)Landroidx/compose/ui/node/NodeChain$Differ;", "ColorUtils", "(Landroidx/compose/ui/Modifier$Node;)Landroidx/compose/ui/Modifier$Node;", "", "()V", "(ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/runtime/collection/MutableVector;Landroidx/compose/ui/Modifier$Node;Z)V", "ToggleMessageCompanion", "", "toString", "()Ljava/lang/String;", "(Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Node;)V", "Landroidx/compose/runtime/collection/MutableVector;", "Messages_gKt", "Landroidx/compose/ui/node/NodeChain$Differ;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/InnerNodeCoordinator;", "Landroidx/compose/ui/node/InnerNodeCoordinator;", "IsEnabledMessage", "()Landroidx/compose/ui/node/InnerNodeCoordinator;", "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/NodeChain$Logger;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/node/NodeChain$Logger;", "WakelockPlusApi", "Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/node/NodeCoordinator;", "()Landroidx/compose/ui/Modifier$Node;", "ToggleMessage", "Differ", "Logger"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NodeChain {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final InnerNodeCoordinator IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    MutableVector<Modifier.Element> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    MutableVector<Modifier.Element> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final LayoutNode Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Modifier.Node ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Differ FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final Modifier.Node ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public NodeCoordinator WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    Logger WakelockPlusApi;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/NodeChain$Logger;", ""}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Logger {
    }

    public NodeChain(LayoutNode layoutNode) {
        this.Messages_gKt = layoutNode;
        InnerNodeCoordinator innerNodeCoordinator = new InnerNodeCoordinator(layoutNode);
        this.IsEnabledMessage = innerNodeCoordinator;
        this.WakelockPlusApiCompanion = innerNodeCoordinator;
        TailModifierNode tailModifierNodeICustomTabsCallbackDefault = innerNodeCoordinator.ICustomTabsCallbackDefault();
        this.ToggleMessage = tailModifierNodeICustomTabsCallbackDefault;
        this.ColorUtils = tailModifierNodeICustomTabsCallbackDefault;
    }

    public static final /* synthetic */ Modifier.Node ColorUtils(NodeChain nodeChain, Modifier.Element element, Modifier.Node node) {
        return ColorUtilsCompanion(element, node);
    }

    public final void ToggleMessageCompanion() {
        LayoutModifierNodeCoordinator layoutModifierNodeCoordinator;
        OwnedLayer ownedLayer;
        InnerNodeCoordinator innerNodeCoordinator = this.IsEnabledMessage;
        for (Modifier.Node wakelockPlusApiCodec = this.ToggleMessage.getWakelockPlusApiCodec(); wakelockPlusApiCodec != null; wakelockPlusApiCodec = wakelockPlusApiCodec.getWakelockPlusApiCodec()) {
            LayoutModifierNode layoutModifierNodeFlutterError = DelegatableNodeKt.FlutterError(wakelockPlusApiCodec);
            if (layoutModifierNodeFlutterError != null) {
                if (wakelockPlusApiCodec.getIsEnabledMessage() != null) {
                    NodeCoordinator isEnabledMessage = wakelockPlusApiCodec.getIsEnabledMessage();
                    Intrinsics.checkNotNull(isEnabledMessage, "");
                    layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) isEnabledMessage;
                    LayoutModifierNode layoutModifierNode = layoutModifierNodeCoordinator.ColorUtils;
                    layoutModifierNodeCoordinator.ColorUtils = layoutModifierNodeFlutterError;
                    if (layoutModifierNode != wakelockPlusApiCodec && (ownedLayer = layoutModifierNodeCoordinator.Messages_gKt) != null) {
                        ownedLayer.invalidate();
                    }
                } else {
                    layoutModifierNodeCoordinator = new LayoutModifierNodeCoordinator(this.Messages_gKt, layoutModifierNodeFlutterError);
                    wakelockPlusApiCodec.IsEnabledMessageCompanion(layoutModifierNodeCoordinator);
                }
                LayoutModifierNodeCoordinator layoutModifierNodeCoordinator2 = layoutModifierNodeCoordinator;
                innerNodeCoordinator.WakelockPlusApiCodec = layoutModifierNodeCoordinator2;
                layoutModifierNodeCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda1 = innerNodeCoordinator;
                innerNodeCoordinator = layoutModifierNodeCoordinator2;
            } else {
                wakelockPlusApiCodec.IsEnabledMessageCompanion(innerNodeCoordinator);
            }
        }
        LayoutNode layoutNode = this.Messages_gKt.ToggleMessageCompanion;
        while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
            layoutNode = layoutNode.ToggleMessageCompanion;
        }
        innerNodeCoordinator.WakelockPlusApiCodec = layoutNode != null ? layoutNode.ICustomTabsCallback_Parcel.getIsEnabledMessage() : null;
        this.WakelockPlusApiCompanion = innerNodeCoordinator;
    }

    final void ColorUtilsCompanion() {
        int toggleMessageCompanion = 0;
        for (Modifier.Node wakelockPlusApiCodec = this.ToggleMessage.getWakelockPlusApiCodec(); wakelockPlusApiCodec != null && wakelockPlusApiCodec != NodeChainKt.ColorUtils; wakelockPlusApiCodec = wakelockPlusApiCodec.getWakelockPlusApiCodec()) {
            toggleMessageCompanion |= wakelockPlusApiCodec.getToggleMessageCompanion();
            wakelockPlusApiCodec.IsEnabledMessageCompanion(toggleMessageCompanion);
        }
    }

    private final Differ FlutterError(Modifier.Node p0, int p1, MutableVector<Modifier.Element> p2, MutableVector<Modifier.Element> p3, boolean p4) {
        Differ differ = this.FlutterError;
        if (differ == null) {
            Differ differ2 = new Differ(p0, p1, p2, p3, p4);
            this.FlutterError = differ2;
            return differ2;
        }
        differ.FlutterError = p0;
        differ.IsEnabledMessage = p1;
        differ.ColorUtils = p2;
        differ.ColorUtilsCompanion = p3;
        differ.IsEnabledMessageCompanion = p4;
        return differ;
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0016\u0010\u000e\u001a\u00020\u00028\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00048\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0016\u0010\u0013\u001a\u00020\n8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Landroidx/compose/ui/node/NodeChain$Differ;", "Landroidx/compose/ui/node/DiffCallback;", "Landroidx/compose/ui/Modifier$Node;", "p0", "", "p1", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/Modifier$Element;", "p2", "p3", "", "p4", "<init>", "(Landroidx/compose/ui/node/NodeChain;Landroidx/compose/ui/Modifier$Node;ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/runtime/collection/MutableVector;Z)V", "FlutterError", "(II)Z", "", "ColorUtilsCompanion", "(I)V", "IsEnabledMessageCompanion", "(II)V", "Landroidx/compose/runtime/collection/MutableVector;", "ColorUtils", "Landroidx/compose/ui/Modifier$Node;", "I", "IsEnabledMessage", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class Differ implements DiffCallback {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        Modifier.Node FlutterError;
        MutableVector<Modifier.Element> ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        boolean IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        MutableVector<Modifier.Element> ColorUtils;

        public Differ(Modifier.Node node, int i, MutableVector<Modifier.Element> mutableVector, MutableVector<Modifier.Element> mutableVector2, boolean z) {
            this.FlutterError = node;
            this.IsEnabledMessage = i;
            this.ColorUtils = mutableVector;
            this.ColorUtilsCompanion = mutableVector2;
            this.IsEnabledMessageCompanion = z;
        }

        @Override // androidx.compose.ui.node.DiffCallback
        public final void IsEnabledMessageCompanion(int i) {
            Modifier.Node isEnabledMessageCompanion = this.FlutterError.getIsEnabledMessageCompanion();
            Intrinsics.checkNotNull(isEnabledMessageCompanion);
            if (NodeChain.this.WakelockPlusApi != null) {
                Modifier.Element element = this.ColorUtils.IsEnabledMessage[this.IsEnabledMessage + i];
            }
            if ((NodeKind.IsEnabledMessageCompanion(2) & isEnabledMessageCompanion.getToggleMessageCompanion()) != 0) {
                NodeCoordinator isEnabledMessage = isEnabledMessageCompanion.getIsEnabledMessage();
                Intrinsics.checkNotNull(isEnabledMessage);
                NodeCoordinator nodeCoordinator = isEnabledMessage.WakelockPlusApiCodec;
                NodeCoordinator nodeCoordinator2 = isEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Intrinsics.checkNotNull(nodeCoordinator2);
                if (nodeCoordinator != null) {
                    nodeCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda1 = nodeCoordinator2;
                }
                nodeCoordinator2.WakelockPlusApiCodec = nodeCoordinator;
                NodeChain.IsEnabledMessageCompanion(NodeChain.this, this.FlutterError, nodeCoordinator2);
            }
            this.FlutterError = NodeChain.IsEnabledMessageCompanion(NodeChain.this, isEnabledMessageCompanion);
        }

        @Override // androidx.compose.ui.node.DiffCallback
        public final void IsEnabledMessageCompanion(int p0, int p1) {
            Modifier.Node isEnabledMessageCompanion = this.FlutterError.getIsEnabledMessageCompanion();
            Intrinsics.checkNotNull(isEnabledMessageCompanion);
            this.FlutterError = isEnabledMessageCompanion;
            Modifier.Element element = this.ColorUtils.IsEnabledMessage[this.IsEnabledMessage + p0];
            Modifier.Element element2 = this.ColorUtilsCompanion.IsEnabledMessage[this.IsEnabledMessage + p1];
            if (!Intrinsics.areEqual(element, element2)) {
                NodeChain.ColorUtilsCompanion(element, element2, this.FlutterError);
                Logger unused = NodeChain.this.WakelockPlusApi;
            } else {
                Logger unused2 = NodeChain.this.WakelockPlusApi;
            }
        }

        @Override // androidx.compose.ui.node.DiffCallback
        public final boolean FlutterError(int p0, int p1) {
            return NodeChainKt.FlutterError(this.ColorUtils.IsEnabledMessage[this.IsEnabledMessage + p0], this.ColorUtilsCompanion.IsEnabledMessage[this.IsEnabledMessage + p1]) != 0;
        }

        @Override // androidx.compose.ui.node.DiffCallback
        public final void ColorUtilsCompanion(int p0) {
            int i = this.IsEnabledMessage + p0;
            this.FlutterError = NodeChain.ColorUtils(NodeChain.this, this.ColorUtilsCompanion.IsEnabledMessage[i], this.FlutterError);
            if (NodeChain.this.WakelockPlusApi != null) {
                Modifier.Element element = this.ColorUtilsCompanion.IsEnabledMessage[i];
            }
            if (this.IsEnabledMessageCompanion) {
                Modifier.Node isEnabledMessageCompanion = this.FlutterError.getIsEnabledMessageCompanion();
                Intrinsics.checkNotNull(isEnabledMessageCompanion);
                NodeCoordinator isEnabledMessage = isEnabledMessageCompanion.getIsEnabledMessage();
                Intrinsics.checkNotNull(isEnabledMessage);
                LayoutModifierNode layoutModifierNodeFlutterError = DelegatableNodeKt.FlutterError(this.FlutterError);
                if (layoutModifierNodeFlutterError != null) {
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = new LayoutModifierNodeCoordinator(NodeChain.this.getMessages_gKt(), layoutModifierNodeFlutterError);
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator2 = layoutModifierNodeCoordinator;
                    this.FlutterError.IsEnabledMessageCompanion(layoutModifierNodeCoordinator2);
                    NodeChain.IsEnabledMessageCompanion(NodeChain.this, this.FlutterError, layoutModifierNodeCoordinator2);
                    layoutModifierNodeCoordinator.WakelockPlusApiCodec = isEnabledMessage.WakelockPlusApiCodec;
                    layoutModifierNodeCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda1 = isEnabledMessage;
                    isEnabledMessage.WakelockPlusApiCodec = layoutModifierNodeCoordinator2;
                } else {
                    this.FlutterError.IsEnabledMessageCompanion(isEnabledMessage);
                }
                this.FlutterError.IEngagementSignalsCallback();
                this.FlutterError.ICustomTabsServiceStub();
                NodeKindKt.ColorUtils(this.FlutterError);
                return;
            }
            this.FlutterError.FlutterError(true);
        }
    }

    final void ColorUtilsCompanion(int p0, MutableVector<Modifier.Element> p1, MutableVector<Modifier.Element> p2, Modifier.Node p3, boolean p4) {
        MyersDiffKt.FlutterError(p1.ColorUtils - p0, p2.ColorUtils - p0, FlutterError(p3, p0, p1, p2, p4));
        ColorUtilsCompanion();
    }

    static Modifier.Node ColorUtils(Modifier.Node p0) {
        Modifier.Node isEnabledMessageCompanion = p0.getIsEnabledMessageCompanion();
        Modifier.Node wakelockPlusApiCodec = p0.getWakelockPlusApiCodec();
        if (isEnabledMessageCompanion != null) {
            isEnabledMessageCompanion.IsEnabledMessageCompanion(wakelockPlusApiCodec);
            p0.ColorUtils((Modifier.Node) null);
        }
        if (wakelockPlusApiCodec != null) {
            wakelockPlusApiCodec.ColorUtils(isEnabledMessageCompanion);
            p0.IsEnabledMessageCompanion((Modifier.Node) null);
        }
        Intrinsics.checkNotNull(wakelockPlusApiCodec);
        return wakelockPlusApiCodec;
    }

    static Modifier.Node ColorUtilsCompanion(Modifier.Element p0, Modifier.Node p1) {
        BackwardsCompatNode backwardsCompatNode;
        if (p0 instanceof ModifierNodeElement) {
            backwardsCompatNode = ((ModifierNodeElement) p0).IsEnabledMessage();
            backwardsCompatNode.FlutterError(NodeKindKt.FlutterError(backwardsCompatNode));
        } else {
            backwardsCompatNode = new BackwardsCompatNode(p0);
        }
        if (!(!backwardsCompatNode.getToggleMessage())) {
            throw new IllegalStateException("A ModifierNodeElement cannot return an already attached node from create() ".toString());
        }
        backwardsCompatNode.FlutterError(true);
        Modifier.Node isEnabledMessageCompanion = p1.getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion != null) {
            isEnabledMessageCompanion.IsEnabledMessageCompanion(backwardsCompatNode);
            backwardsCompatNode.ColorUtils(isEnabledMessageCompanion);
        }
        p1.ColorUtils(backwardsCompatNode);
        backwardsCompatNode.IsEnabledMessageCompanion(p1);
        return backwardsCompatNode;
    }

    public static void ColorUtilsCompanion(Modifier.Element p0, Modifier.Element p1, Modifier.Node p2) {
        if ((p0 instanceof ModifierNodeElement) && (p1 instanceof ModifierNodeElement)) {
            NodeChainKt.FlutterError((ModifierNodeElement) p1, p2);
            if (p2.getToggleMessage()) {
                NodeKindKt.ColorUtilsCompanion(p2);
                return;
            } else {
                p2.ColorUtilsCompanion(true);
                return;
            }
        }
        if (p2 instanceof BackwardsCompatNode) {
            ((BackwardsCompatNode) p2).FlutterError(p1);
            if (p2.getToggleMessage()) {
                NodeKindKt.ColorUtilsCompanion(p2);
                return;
            } else {
                p2.ColorUtilsCompanion(true);
                return;
            }
        }
        throw new IllegalStateException("Unknown Modifier.Node type".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Modifier.Node isEnabledMessageCompanion = this.ColorUtils;
        if (isEnabledMessageCompanion == this.ToggleMessage) {
            sb.append("]");
        } else {
            while (true) {
                if (isEnabledMessageCompanion == null || isEnabledMessageCompanion == getToggleMessage()) {
                    break;
                }
                sb.append(String.valueOf(isEnabledMessageCompanion));
                if (isEnabledMessageCompanion.getIsEnabledMessageCompanion() == this.ToggleMessage) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
                isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public static final /* synthetic */ Modifier.Node IsEnabledMessageCompanion(NodeChain nodeChain, Modifier.Node node) {
        if (node.getToggleMessage()) {
            NodeKindKt.IsEnabledMessageCompanion(node);
            node.ICustomTabsService_Parcel();
            node.ICustomTabsServiceStubProxy();
        }
        return ColorUtils(node);
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(NodeChain nodeChain, Modifier.Node node, NodeCoordinator nodeCoordinator) {
        for (Modifier.Node wakelockPlusApiCodec = node.getWakelockPlusApiCodec(); wakelockPlusApiCodec != null; wakelockPlusApiCodec = wakelockPlusApiCodec.getWakelockPlusApiCodec()) {
            if (wakelockPlusApiCodec == NodeChainKt.ColorUtils) {
                LayoutNode layoutNode = nodeChain.Messages_gKt.ToggleMessageCompanion;
                while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                    layoutNode = layoutNode.ToggleMessageCompanion;
                }
                nodeCoordinator.WakelockPlusApiCodec = layoutNode != null ? layoutNode.ICustomTabsCallback_Parcel.getIsEnabledMessage() : null;
                nodeChain.WakelockPlusApiCompanion = nodeCoordinator;
                return;
            }
            if ((NodeKind.IsEnabledMessageCompanion(2) & wakelockPlusApiCodec.getToggleMessageCompanion()) != 0) {
                return;
            }
            wakelockPlusApiCodec.IsEnabledMessageCompanion(nodeCoordinator);
        }
    }

    public final void ColorUtils() {
        for (Modifier.Node isEnabledMessageCompanion = this.ColorUtils; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
            isEnabledMessageCompanion.ICustomTabsServiceStub();
            if (isEnabledMessageCompanion.getFlutterError()) {
                NodeKindKt.ColorUtils(isEnabledMessageCompanion);
            }
            if (isEnabledMessageCompanion.getWakelockPlusApiCompanioncodec2()) {
                NodeKindKt.ColorUtilsCompanion(isEnabledMessageCompanion);
            }
            isEnabledMessageCompanion.FlutterError(false);
            isEnabledMessageCompanion.ColorUtilsCompanion(false);
        }
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final Modifier.Node getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final LayoutNode getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final InnerNodeCoordinator getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
