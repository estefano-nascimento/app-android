package androidx.compose.ui.modifier;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.node.Owner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u001e\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u001e\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalManager;", "", "Landroidx/compose/ui/node/Owner;", "p0", "<init>", "(Landroidx/compose/ui/node/Owner;)V", "", "FlutterError", "()V", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/modifier/ModifierLocal;", "p1", "", "Landroidx/compose/ui/node/BackwardsCompatNode;", "p2", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/modifier/ModifierLocal;Ljava/util/Set;)V", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "ColorUtils", "", "ColorUtilsCompanion", "Z", "IsEnabledMessage", "ToggleMessage", "Landroidx/compose/ui/node/Owner;", "Landroidx/compose/ui/node/LayoutNode;", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ModifierLocalManager {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Owner IsEnabledMessageCompanion;
    public final MutableVector<BackwardsCompatNode> FlutterError = new MutableVector<>(new BackwardsCompatNode[16]);
    public final MutableVector<ModifierLocal<?>> ColorUtils = new MutableVector<>(new ModifierLocal[16]);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final MutableVector<LayoutNode> ColorUtilsCompanion = new MutableVector<>(new LayoutNode[16]);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final MutableVector<ModifierLocal<?>> WakelockPlusApiCompanion = new MutableVector<>(new ModifierLocal[16]);

    public ModifierLocalManager(Owner owner) {
        this.IsEnabledMessageCompanion = owner;
    }

    public final void FlutterError() {
        if (this.IsEnabledMessage) {
            return;
        }
        this.IsEnabledMessage = true;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(new Function0<Unit>() { // from class: androidx.compose.ui.modifier.ModifierLocalManager$invalidate$1
            public final void FlutterError() {
                ModifierLocalManager modifierLocalManager = this.IsEnabledMessageCompanion;
                int i = 0;
                modifierLocalManager.IsEnabledMessage = false;
                HashSet hashSet = new HashSet();
                MutableVector<LayoutNode> mutableVector = modifierLocalManager.ColorUtilsCompanion;
                int i2 = mutableVector.ColorUtils;
                if (i2 > 0) {
                    LayoutNode[] layoutNodeArr = mutableVector.IsEnabledMessage;
                    int i3 = 0;
                    do {
                        LayoutNode layoutNode = layoutNodeArr[i3];
                        ModifierLocal<?> modifierLocal = modifierLocalManager.WakelockPlusApiCompanion.IsEnabledMessage[i3];
                        if (layoutNode.getICustomTabsCallback_Parcel().ColorUtils.getToggleMessage()) {
                            ModifierLocalManager.IsEnabledMessageCompanion(layoutNode.getICustomTabsCallback_Parcel().ColorUtils, modifierLocal, hashSet);
                        }
                        i3++;
                    } while (i3 < i2);
                }
                modifierLocalManager.ColorUtilsCompanion.FlutterError();
                modifierLocalManager.WakelockPlusApiCompanion.FlutterError();
                MutableVector<BackwardsCompatNode> mutableVector2 = modifierLocalManager.FlutterError;
                int i4 = mutableVector2.ColorUtils;
                if (i4 > 0) {
                    BackwardsCompatNode[] backwardsCompatNodeArr = mutableVector2.IsEnabledMessage;
                    do {
                        BackwardsCompatNode backwardsCompatNode = backwardsCompatNodeArr[i];
                        ModifierLocal<?> modifierLocal2 = modifierLocalManager.ColorUtils.IsEnabledMessage[i];
                        if (backwardsCompatNode.getToggleMessage()) {
                            ModifierLocalManager.IsEnabledMessageCompanion(backwardsCompatNode, modifierLocal2, hashSet);
                        }
                        i++;
                    } while (i < i4);
                }
                modifierLocalManager.FlutterError.FlutterError();
                modifierLocalManager.ColorUtils.FlutterError();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((BackwardsCompatNode) it.next()).IEngagementSignalsCallbackStub();
                }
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v9 */
    static void IsEnabledMessageCompanion(Modifier.Node p0, ModifierLocal<?> p1, Set<BackwardsCompatNode> p2) {
        Modifier.Node node = p0;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(32);
        if (!node.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitSubtreeIf called on an unattached node".toString());
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node isEnabledMessageCompanion = node.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector, node.getWakelockPlusApiCompanion());
        } else {
            mutableVector.FlutterError(isEnabledMessageCompanion);
        }
        while (mutableVector.ColorUtils != 0) {
            Modifier.Node node2 = (Modifier.Node) mutableVector.IsEnabledMessage(mutableVector.ColorUtils - 1);
            if ((node2.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                for (Modifier.Node isEnabledMessageCompanion2 = node2; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        Modifier.Node nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                        MutableVector mutableVector2 = null;
                        while (nodeColorUtilsCompanion != 0) {
                            if (nodeColorUtilsCompanion instanceof ModifierLocalModifierNode) {
                                ModifierLocalModifierNode modifierLocalModifierNode = (ModifierLocalModifierNode) nodeColorUtilsCompanion;
                                if (modifierLocalModifierNode instanceof BackwardsCompatNode) {
                                    BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) modifierLocalModifierNode;
                                    if ((backwardsCompatNode.getColorUtils() instanceof ModifierLocalConsumer) && backwardsCompatNode.WakelockPlusApiCompanionExternalSyntheticLambda1().contains(p1)) {
                                        p2.add(modifierLocalModifierNode);
                                    }
                                }
                                if (!(!modifierLocalModifierNode.getIsEnabledMessageCompanion().IsEnabledMessage(p1))) {
                                    break;
                                }
                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                Modifier.Node isEnabledMessageCompanion3 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                                int i = 0;
                                nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                while (isEnabledMessageCompanion3 != null) {
                                    if ((isEnabledMessageCompanion3.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i++;
                                        if (i == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion3;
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
                                                mutableVector2.FlutterError(isEnabledMessageCompanion3);
                                            }
                                        }
                                    }
                                    isEnabledMessageCompanion3 = isEnabledMessageCompanion3.getIsEnabledMessageCompanion();
                                    nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                }
                                if (i != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector2);
                        }
                    }
                }
            }
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector, node2);
        }
    }
}
