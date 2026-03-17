package androidx.compose.ui.modifier;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J)\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\b0\t2\u0006\u0010\u000f\u001a\u0002H\bH\u0016¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "Landroidx/compose/ui/node/DelegatableNode;", "providedValues", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "getProvidedValues", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "current", "T", "Landroidx/compose/ui/modifier/ModifierLocal;", "getCurrent", "(Landroidx/compose/ui/modifier/ModifierLocal;)Ljava/lang/Object;", "provide", "", Constants.KEY, "value", "(Landroidx/compose/ui/modifier/ModifierLocal;Ljava/lang/Object;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ModifierLocalModifierNode extends ModifierLocalReadScope, DelegatableNode {
    @Override // androidx.compose.ui.modifier.ModifierLocalReadScope
    <T> T ColorUtilsCompanion(ModifierLocal<T> modifierLocal);

    /* JADX INFO: renamed from: IsEnabledMessage */
    ModifierLocalMap getIsEnabledMessageCompanion();

    /* JADX INFO: renamed from: androidx.compose.ui.modifier.ModifierLocalModifierNode$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static ModifierLocalMap ColorUtils() {
            return EmptyMap.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v12 */
        public static Object IsEnabledMessage(ModifierLocalModifierNode modifierLocalModifierNode, ModifierLocal modifierLocal) {
            NodeChain iCustomTabsCallback_Parcel;
            if (!modifierLocalModifierNode.getWakelockPlusApiCompanion().getToggleMessage()) {
                throw new IllegalArgumentException("ModifierLocal accessed from an unattached node".toString());
            }
            ModifierLocalModifierNode modifierLocalModifierNode2 = modifierLocalModifierNode;
            int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(32);
            if (!modifierLocalModifierNode2.getWakelockPlusApiCompanion().getToggleMessage()) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            Modifier.Node wakelockPlusApiCodec = modifierLocalModifierNode2.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
            LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(modifierLocalModifierNode2);
            while (layoutNodeIsEnabledMessage != null) {
                if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                    while (wakelockPlusApiCodec != null) {
                        if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCodec;
                            MutableVector mutableVector = null;
                            while (nodeColorUtilsCompanion != 0) {
                                if (nodeColorUtilsCompanion instanceof ModifierLocalModifierNode) {
                                    ModifierLocalModifierNode modifierLocalModifierNode3 = (ModifierLocalModifierNode) nodeColorUtilsCompanion;
                                    if (modifierLocalModifierNode3.getIsEnabledMessageCompanion().IsEnabledMessage(modifierLocal)) {
                                        return modifierLocalModifierNode3.getIsEnabledMessageCompanion().IsEnabledMessageCompanion(modifierLocal);
                                    }
                                } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                    Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                                    int i = 0;
                                    nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                    while (isEnabledMessageCompanion != null) {
                                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                            i++;
                                            if (i == 1) {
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
                                    if (i != 1) {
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
            return modifierLocal.ColorUtilsCompanion().invoke();
        }
    }
}
