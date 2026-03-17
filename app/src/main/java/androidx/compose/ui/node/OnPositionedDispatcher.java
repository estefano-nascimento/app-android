package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tR \u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e"}, d2 = {"Landroidx/compose/ui/node/OnPositionedDispatcher;", "", "<init>", "()V", "", "ColorUtils", "Landroidx/compose/ui/node/LayoutNode;", "p0", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/node/LayoutNode;)V", "", "[Landroidx/compose/ui/node/LayoutNode;", "FlutterError", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OnPositionedDispatcher {
    public static final int IsEnabledMessage = 8;
    public final MutableVector<LayoutNode> ColorUtils = new MutableVector<>(new LayoutNode[16]);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private LayoutNode[] FlutterError;

    public final void ColorUtils() {
        MutableVector<LayoutNode> mutableVector = this.ColorUtils;
        ArraysKt.sortWith(mutableVector.IsEnabledMessage, Companion.DepthComparator.INSTANCE, 0, mutableVector.ColorUtils);
        int i = this.ColorUtils.ColorUtils;
        LayoutNode[] layoutNodeArr = this.FlutterError;
        if (layoutNodeArr == null || layoutNodeArr.length < i) {
            layoutNodeArr = new LayoutNode[Math.max(16, this.ColorUtils.ColorUtils)];
        }
        this.FlutterError = null;
        for (int i2 = 0; i2 < i; i2++) {
            layoutNodeArr[i2] = this.ColorUtils.IsEnabledMessage[i2];
        }
        this.ColorUtils.FlutterError();
        for (int i3 = i - 1; i3 >= 0; i3--) {
            LayoutNode layoutNode = layoutNodeArr[i3];
            Intrinsics.checkNotNull(layoutNode);
            if (layoutNode.ICustomTabsServiceDefault) {
                IsEnabledMessageCompanion(layoutNode);
            }
        }
        this.FlutterError = layoutNodeArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6 */
    private final void IsEnabledMessageCompanion(LayoutNode p0) {
        int i = 0;
        if (p0.ICustomTabsCallback.Messages_gKt == LayoutNode.LayoutState.Idle && !p0.ICustomTabsCallback.WakelockPlusApi && !p0.ICustomTabsCallback.ArtificialStackFrames && !p0.WakelockPlusApiCodec && p0.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage) {
            NodeChain nodeChain = p0.ICustomTabsCallback_Parcel;
            int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(256);
            if ((nodeChain.ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                for (Modifier.Node isEnabledMessageCompanion = nodeChain.ColorUtils; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                    if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        Modifier.Node nodeColorUtilsCompanion = isEnabledMessageCompanion;
                        MutableVector mutableVector = null;
                        while (nodeColorUtilsCompanion != 0) {
                            if (nodeColorUtilsCompanion instanceof GlobalPositionAwareModifierNode) {
                                GlobalPositionAwareModifierNode globalPositionAwareModifierNode = (GlobalPositionAwareModifierNode) nodeColorUtilsCompanion;
                                globalPositionAwareModifierNode.IsEnabledMessage(DelegatableNodeKt.ColorUtils(globalPositionAwareModifierNode, NodeKind.IsEnabledMessageCompanion(256)));
                            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                                int i2 = 0;
                                nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                while (isEnabledMessageCompanion2 != null) {
                                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nodeColorUtilsCompanion = isEnabledMessageCompanion2;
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
                                                mutableVector.FlutterError(isEnabledMessageCompanion2);
                                            }
                                        }
                                    }
                                    isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion();
                                    nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                }
                                if (i2 != 1) {
                                }
                            }
                            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                        }
                    }
                    if ((isEnabledMessageCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                        break;
                    }
                }
            }
        }
        p0.ICustomTabsServiceDefault = false;
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = p0.ICustomTabsCallback();
        int i3 = mutableVectorICustomTabsCallback.ColorUtils;
        if (i3 > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            do {
                IsEnabledMessageCompanion(layoutNodeArr[i]);
                i++;
            } while (i < i3);
        }
    }
}
