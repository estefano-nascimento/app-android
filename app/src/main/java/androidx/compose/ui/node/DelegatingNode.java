package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0010¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\tH\u0010¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0010¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0010¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000fH\u0010¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00018\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00158\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/Modifier$Node;", "<init>", "()V", "Landroidx/compose/ui/node/DelegatableNode;", "T", "p0", "ColorUtils", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/DelegatableNode;", "", "IEngagementSignalsCallback", "ICustomTabsServiceStubProxy", "IEngagementSignalsCallbackDefault", "ICustomTabsServiceStub", "ICustomTabsService_Parcel", "Landroidx/compose/ui/node/NodeCoordinator;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "ArtificialStackFrames", "Landroidx/compose/ui/Modifier$Node;", "IsEnabledMessage", "", "ColorUtilsCompanion", "I", "IEngagementSignalsCallback_Parcel", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class DelegatingNode extends Modifier.Node {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    public Modifier.Node IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils = NodeKindKt.IsEnabledMessage(this);

    @Override // androidx.compose.ui.Modifier.Node
    public void IsEnabledMessageCompanion(NodeCoordinator p0) {
        super.IsEnabledMessageCompanion(p0);
        for (Modifier.Node isEnabledMessageCompanion = this.IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
            isEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
        }
    }

    protected final <T extends DelegatableNode> T ColorUtils(T p0) {
        Modifier.Node isEnabledMessageCompanion;
        Modifier.Node wakelockPlusApiCompanion = p0.getWakelockPlusApiCompanion();
        if (wakelockPlusApiCompanion != p0) {
            Modifier.Node node = p0 instanceof Modifier.Node ? (Modifier.Node) p0 : null;
            Modifier.Node wakelockPlusApiCodec = node != null ? node.getWakelockPlusApiCodec() : null;
            if (wakelockPlusApiCompanion == getWakelockPlusApiCompanion() && Intrinsics.areEqual(wakelockPlusApiCodec, this)) {
                return p0;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node".toString());
        }
        if (!(!wakelockPlusApiCompanion.getToggleMessage())) {
            throw new IllegalStateException("Cannot delegate to an already attached node".toString());
        }
        wakelockPlusApiCompanion.ColorUtilsCompanion(getWakelockPlusApiCompanion());
        int toggleMessageCompanion = getToggleMessageCompanion();
        int iFlutterError = NodeKindKt.FlutterError(wakelockPlusApiCompanion);
        wakelockPlusApiCompanion.FlutterError(iFlutterError);
        int toggleMessageCompanion2 = getToggleMessageCompanion();
        if ((NodeKind.IsEnabledMessageCompanion(2) & iFlutterError) == 0 || (toggleMessageCompanion2 & NodeKind.IsEnabledMessageCompanion(2)) == 0 || (this instanceof LayoutModifierNode)) {
            wakelockPlusApiCompanion.ColorUtils(this.IsEnabledMessage);
            this.IsEnabledMessage = wakelockPlusApiCompanion;
            DelegatingNode wakelockPlusApiCodec2 = this;
            wakelockPlusApiCompanion.IsEnabledMessageCompanion(wakelockPlusApiCodec2);
            int toggleMessageCompanion3 = getToggleMessageCompanion() | iFlutterError;
            int toggleMessageCompanion4 = getToggleMessageCompanion();
            FlutterError(toggleMessageCompanion3);
            if (toggleMessageCompanion4 != toggleMessageCompanion3) {
                if (DelegatableNodeKt.IsEnabledMessageCompanion(this)) {
                    IsEnabledMessageCompanion(toggleMessageCompanion3);
                }
                if (getToggleMessage()) {
                    Modifier.Node wakelockPlusApiCompanion2 = getWakelockPlusApiCompanion();
                    while (wakelockPlusApiCodec2 != null) {
                        toggleMessageCompanion3 |= wakelockPlusApiCodec2.getToggleMessageCompanion();
                        wakelockPlusApiCodec2.FlutterError(toggleMessageCompanion3);
                        if (wakelockPlusApiCodec2 == wakelockPlusApiCompanion2) {
                            break;
                        }
                        wakelockPlusApiCodec2 = wakelockPlusApiCodec2.getWakelockPlusApiCodec();
                    }
                    int colorUtils = toggleMessageCompanion3 | ((wakelockPlusApiCodec2 == null || (isEnabledMessageCompanion = wakelockPlusApiCodec2.getIsEnabledMessageCompanion()) == null) ? 0 : isEnabledMessageCompanion.getColorUtils());
                    while (wakelockPlusApiCodec2 != null) {
                        colorUtils |= wakelockPlusApiCodec2.getToggleMessageCompanion();
                        wakelockPlusApiCodec2.IsEnabledMessageCompanion(colorUtils);
                        wakelockPlusApiCodec2 = wakelockPlusApiCodec2.getWakelockPlusApiCodec();
                    }
                }
            }
            if (getToggleMessage()) {
                if ((iFlutterError & NodeKind.IsEnabledMessageCompanion(2)) != 0 && (toggleMessageCompanion & NodeKind.IsEnabledMessageCompanion(2)) == 0) {
                    NodeChain iCustomTabsCallback_Parcel = DelegatableNodeKt.IsEnabledMessage(this).getICustomTabsCallback_Parcel();
                    getWakelockPlusApiCompanion().IsEnabledMessageCompanion((NodeCoordinator) null);
                    iCustomTabsCallback_Parcel.ToggleMessageCompanion();
                } else {
                    IsEnabledMessageCompanion(getIsEnabledMessage());
                }
                wakelockPlusApiCompanion.IEngagementSignalsCallback();
                wakelockPlusApiCompanion.ICustomTabsServiceStub();
                NodeKindKt.ColorUtils(wakelockPlusApiCompanion);
            }
            return p0;
        }
        StringBuilder sb = new StringBuilder("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: ");
        sb.append(this);
        sb.append("\nDelegate Node: ");
        sb.append(wakelockPlusApiCompanion);
        throw new IllegalStateException(sb.toString().toString());
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void IEngagementSignalsCallback() {
        super.IEngagementSignalsCallback();
        for (Modifier.Node isEnabledMessageCompanion = this.IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
            isEnabledMessageCompanion.IsEnabledMessageCompanion(getIsEnabledMessage());
            if (!isEnabledMessageCompanion.getToggleMessage()) {
                isEnabledMessageCompanion.IEngagementSignalsCallback();
            }
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void ICustomTabsService_Parcel() {
        super.ICustomTabsService_Parcel();
        for (Modifier.Node isEnabledMessageCompanion = this.IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
            isEnabledMessageCompanion.ICustomTabsService_Parcel();
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void IEngagementSignalsCallbackDefault() {
        super.IEngagementSignalsCallbackDefault();
        for (Modifier.Node isEnabledMessageCompanion = this.IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
            isEnabledMessageCompanion.IEngagementSignalsCallbackDefault();
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void ICustomTabsServiceStubProxy() {
        for (Modifier.Node isEnabledMessageCompanion = this.IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
            isEnabledMessageCompanion.ICustomTabsServiceStubProxy();
        }
        super.ICustomTabsServiceStubProxy();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void ICustomTabsServiceStub() {
        for (Modifier.Node isEnabledMessageCompanion = this.IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
            isEnabledMessageCompanion.ICustomTabsServiceStub();
        }
        super.ICustomTabsServiceStub();
    }

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }
}
