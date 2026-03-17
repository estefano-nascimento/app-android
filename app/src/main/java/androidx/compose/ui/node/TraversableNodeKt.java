package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.TraversableNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a/\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a/\u0010\n\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\n\u0010\u0007\u001a/\u0010\u000e\u001a\u00020\u0005*\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/ui/node/TraversableNode;", "T", "Lkotlin/Function1;", "", "p0", "", "ColorUtils", "(Landroidx/compose/ui/node/TraversableNode;Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/node/DelegatableNode;", "", "p1", "FlutterError", "(Landroidx/compose/ui/node/DelegatableNode;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TraversableNodeKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v15 */
    public static final <T extends TraversableNode> void ColorUtils(T t, Function1<? super T, Boolean> function1) {
        NodeChain iCustomTabsCallback_Parcel;
        T t2 = t;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(262144);
        if (!t2.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        Modifier.Node wakelockPlusApiCodec = t2.getWakelockPlusApiCompanion().getWakelockPlusApiCodec();
        LayoutNode layoutNodeIsEnabledMessage = DelegatableNodeKt.IsEnabledMessage(t2);
        while (layoutNodeIsEnabledMessage != null) {
            if ((layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                while (wakelockPlusApiCodec != null) {
                    if ((wakelockPlusApiCodec.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        Modifier.Node nodeColorUtilsCompanion = wakelockPlusApiCodec;
                        MutableVector mutableVector = null;
                        while (nodeColorUtilsCompanion != 0) {
                            if (nodeColorUtilsCompanion instanceof TraversableNode) {
                                TraversableNode traversableNode = (TraversableNode) nodeColorUtilsCompanion;
                                if (Intrinsics.areEqual(t.getColorUtilsCompanion(), traversableNode.getColorUtilsCompanion()) && Actual_jvmKt.FlutterError(t, traversableNode) && !function1.invoke(traversableNode).booleanValue()) {
                                    return;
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
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0031, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T extends androidx.compose.ui.node.TraversableNode> void IsEnabledMessage(T r10, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r11) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.TraversableNodeKt.IsEnabledMessage(androidx.compose.ui.node.TraversableNode, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    public static final <T extends TraversableNode> void IsEnabledMessageCompanion(T t, Function1<? super T, ? extends TraversableNode.Companion.TraverseDescendantsAction> function1) {
        TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsActionInvoke;
        T t2 = t;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(262144);
        if (!t2.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitSubtreeIf called on an unattached node".toString());
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node isEnabledMessageCompanion = t2.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector, t2.getWakelockPlusApiCompanion());
        } else {
            mutableVector.FlutterError(isEnabledMessageCompanion);
        }
        while (mutableVector.ColorUtils != 0) {
            Modifier.Node node = (Modifier.Node) mutableVector.IsEnabledMessage(mutableVector.ColorUtils - 1);
            if ((node.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                for (Modifier.Node isEnabledMessageCompanion2 = node; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        Modifier.Node nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                        MutableVector mutableVector2 = null;
                        while (nodeColorUtilsCompanion != 0) {
                            if (nodeColorUtilsCompanion instanceof TraversableNode) {
                                TraversableNode traversableNode = (TraversableNode) nodeColorUtilsCompanion;
                                if (Intrinsics.areEqual(t.getColorUtilsCompanion(), traversableNode.getColorUtilsCompanion()) && Actual_jvmKt.FlutterError(t, traversableNode)) {
                                    traverseDescendantsActionInvoke = function1.invoke(traversableNode);
                                } else {
                                    traverseDescendantsActionInvoke = TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                                }
                                if (traverseDescendantsActionInvoke == TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal) {
                                    return;
                                }
                                if (traverseDescendantsActionInvoke == TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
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
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector, node);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    public static final void FlutterError(DelegatableNode delegatableNode, Object obj, Function1<? super TraversableNode, ? extends TraversableNode.Companion.TraverseDescendantsAction> function1) {
        TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsActionInvoke;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(262144);
        if (!delegatableNode.getWakelockPlusApiCompanion().getToggleMessage()) {
            throw new IllegalStateException("visitSubtreeIf called on an unattached node".toString());
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16]);
        Modifier.Node isEnabledMessageCompanion = delegatableNode.getWakelockPlusApiCompanion().getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null) {
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector, delegatableNode.getWakelockPlusApiCompanion());
        } else {
            mutableVector.FlutterError(isEnabledMessageCompanion);
        }
        while (mutableVector.ColorUtils != 0) {
            Modifier.Node node = (Modifier.Node) mutableVector.IsEnabledMessage(mutableVector.ColorUtils - 1);
            if ((node.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                for (Modifier.Node isEnabledMessageCompanion2 = node; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                    if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        Modifier.Node nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                        MutableVector mutableVector2 = null;
                        while (nodeColorUtilsCompanion != 0) {
                            if (nodeColorUtilsCompanion instanceof TraversableNode) {
                                TraversableNode traversableNode = (TraversableNode) nodeColorUtilsCompanion;
                                if (Intrinsics.areEqual(obj, traversableNode.getColorUtilsCompanion())) {
                                    traverseDescendantsActionInvoke = function1.invoke(traversableNode);
                                } else {
                                    traverseDescendantsActionInvoke = TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                                }
                                if (traverseDescendantsActionInvoke == TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal) {
                                    return;
                                }
                                if (traverseDescendantsActionInvoke == TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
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
            DelegatableNodeKt.ColorUtilsCompanion(mutableVector, node);
        }
    }
}
