package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.util.PointerIdArray;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.node.PointerInputModifierNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u000e\u001a\u00020\f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0013\u001a\u00020\f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0016\u0010\u0013\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001fR\u0018\u0010\u001c\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\u00020#8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u000e\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010,R\u0016\u0010\u001d\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001b"}, d2 = {"Landroidx/compose/ui/input/pointer/Node;", "Landroidx/compose/ui/input/pointer/NodeParent;", "Landroidx/compose/ui/Modifier$Node;", "p0", "<init>", "(Landroidx/compose/ui/Modifier$Node;)V", "Landroidx/collection/LongSparseArray;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "p1", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "p2", "", "p3", "ColorUtilsCompanion", "(Landroidx/collection/LongSparseArray;Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/input/pointer/InternalPointerEvent;Z)Z", "", "ColorUtils", "(Landroidx/compose/ui/input/pointer/InternalPointerEvent;)V", "IsEnabledMessage", "()V", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/input/pointer/InternalPointerEvent;)Z", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Z", "FlutterError", "ToggleMessage", "Landroidx/compose/ui/Modifier$Node;", "()Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/input/pointer/PointerEvent;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "ToggleMessageCompanion", "Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "()Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "Messages_gKt", "Landroidx/collection/LongSparseArray;", "WakelockPlusApi", "Landroidx/compose/runtime/collection/MutableVector;", "", "Landroidx/compose/runtime/collection/MutableVector;", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Node extends NodeParent {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private LayoutCoordinates ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Modifier.Node IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private PointerEvent FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PointerIdArray Messages_gKt = new PointerIdArray();

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final LongSparseArray<PointerInputChange> WakelockPlusApi = new LongSparseArray<>(2);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean ColorUtils = true;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessage = true;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableVector<Long> WakelockPlusApiCompanion = new MutableVector<>(new Long[16]);

    public Node(Modifier.Node node) {
        this.IsEnabledMessageCompanion = node;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02a4 A[EDGE_INSN: B:122:0x02a4->B:123:0x02a5 BREAK  A[LOOP:7: B:117:0x027b->B:120:0x029f]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020b  */
    /* JADX WARN: Type inference failed for: r5v41 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion(androidx.collection.LongSparseArray<androidx.compose.ui.input.pointer.PointerInputChange> r31, androidx.compose.ui.layout.LayoutCoordinates r32, androidx.compose.ui.input.pointer.InternalPointerEvent r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.Node.ColorUtilsCompanion(androidx.collection.LongSparseArray, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.input.pointer.InternalPointerEvent, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final void IsEnabledMessage() {
        MutableVector<Node> mutableVectorColorUtils = ColorUtils();
        int i = mutableVectorColorUtils.ColorUtils;
        if (i > 0) {
            Node[] nodeArr = mutableVectorColorUtils.IsEnabledMessage;
            int i2 = 0;
            do {
                nodeArr[i2].IsEnabledMessage();
                i2++;
            } while (i2 < i);
        }
        Modifier.Node nodeColorUtilsCompanion = this.IsEnabledMessageCompanion;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(16);
        MutableVector mutableVector = null;
        while (nodeColorUtilsCompanion != 0) {
            if (nodeColorUtilsCompanion instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) nodeColorUtilsCompanion).ToggleMessageCompanion();
            } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                int i3 = 0;
                nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                while (isEnabledMessageCompanion != null) {
                    if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                        i3++;
                        if (i3 == 1) {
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
                if (i3 != 1) {
                }
            }
            nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
        }
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final void ColorUtils(InternalPointerEvent p0) {
        super.ColorUtils(p0);
        PointerEvent pointerEvent = this.FlutterError;
        if (pointerEvent == null) {
            return;
        }
        this.ToggleMessage = this.ColorUtils;
        List<PointerInputChange> listColorUtils = pointerEvent.ColorUtils();
        int size = listColorUtils.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = listColorUtils.get(i);
            if (!pointerInputChange.getToggleMessageCompanion() && (!p0.IsEnabledMessage(pointerInputChange.getColorUtils()) || !this.ColorUtils)) {
                PointerIdArray pointerIdArray = this.Messages_gKt;
                long colorUtils = pointerInputChange.getColorUtils();
                int i2 = pointerIdArray.ColorUtilsCompanion;
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        break;
                    }
                    if (colorUtils == PointerId.FlutterError(pointerIdArray.IsEnabledMessageCompanion[i3])) {
                        pointerIdArray.IsEnabledMessageCompanion(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        this.ColorUtils = false;
        int i4 = pointerEvent.ColorUtils;
        PointerEventType.Companion companion = PointerEventType.INSTANCE;
        this.IsEnabledMessage = PointerEventType.ColorUtils(i4, PointerEventType.Companion.IsEnabledMessage());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Node(pointerInputFilter=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", children=");
        sb.append(ColorUtils());
        sb.append(", pointerIds=");
        sb.append(this.Messages_gKt);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final boolean IsEnabledMessageCompanion(InternalPointerEvent p0) {
        MutableVector<Node> mutableVectorColorUtils;
        int i;
        boolean z = false;
        int i2 = 0;
        z = false;
        if (!(this.WakelockPlusApi.IsEnabledMessage() == 0) && this.IsEnabledMessageCompanion.getToggleMessage()) {
            PointerEvent pointerEvent = this.FlutterError;
            Intrinsics.checkNotNull(pointerEvent);
            LayoutCoordinates layoutCoordinates = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(layoutCoordinates);
            long jToggleMessageCompanion = layoutCoordinates.ToggleMessageCompanion();
            Modifier.Node nodeColorUtilsCompanion = this.IsEnabledMessageCompanion;
            int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(16);
            MutableVector mutableVector = null;
            while (nodeColorUtilsCompanion != 0) {
                if (nodeColorUtilsCompanion instanceof PointerInputModifierNode) {
                    ((PointerInputModifierNode) nodeColorUtilsCompanion).IsEnabledMessage(pointerEvent, PointerEventPass.Final, jToggleMessageCompanion);
                } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                    Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                    int i3 = 0;
                    nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                    while (isEnabledMessageCompanion != null) {
                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            i3++;
                            if (i3 == 1) {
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
                    if (i3 != 1) {
                    }
                }
                nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
            }
            if (this.IsEnabledMessageCompanion.getToggleMessage() && (i = (mutableVectorColorUtils = ColorUtils()).ColorUtils) > 0) {
                Node[] nodeArr = mutableVectorColorUtils.IsEnabledMessage;
                do {
                    nodeArr[i2].IsEnabledMessageCompanion(p0);
                    i2++;
                } while (i2 < i);
            }
            z = true;
        }
        ColorUtils(p0);
        this.WakelockPlusApi.FlutterError();
        this.ColorUtilsCompanion = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final boolean IsEnabledMessage(LongSparseArray<PointerInputChange> p0, LayoutCoordinates p1, InternalPointerEvent p2, boolean p3) {
        MutableVector<Node> mutableVectorColorUtils;
        int i;
        if (this.WakelockPlusApi.IsEnabledMessage() == 0 || !this.IsEnabledMessageCompanion.getToggleMessage()) {
            return false;
        }
        PointerEvent pointerEvent = this.FlutterError;
        Intrinsics.checkNotNull(pointerEvent);
        LayoutCoordinates layoutCoordinates = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(layoutCoordinates);
        long jToggleMessageCompanion = layoutCoordinates.ToggleMessageCompanion();
        Modifier.Node nodeColorUtilsCompanion = this.IsEnabledMessageCompanion;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(16);
        MutableVector mutableVector = null;
        while (nodeColorUtilsCompanion != 0) {
            if (nodeColorUtilsCompanion instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) nodeColorUtilsCompanion).IsEnabledMessage(pointerEvent, PointerEventPass.Initial, jToggleMessageCompanion);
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
        if (this.IsEnabledMessageCompanion.getToggleMessage() && (i = (mutableVectorColorUtils = ColorUtils()).ColorUtils) > 0) {
            Node[] nodeArr = mutableVectorColorUtils.IsEnabledMessage;
            int i3 = 0;
            do {
                Node node = nodeArr[i3];
                LongSparseArray<PointerInputChange> longSparseArray = this.WakelockPlusApi;
                LayoutCoordinates layoutCoordinates2 = this.ColorUtilsCompanion;
                Intrinsics.checkNotNull(layoutCoordinates2);
                node.IsEnabledMessage(longSparseArray, layoutCoordinates2, p2, p3);
                i3++;
            } while (i3 < i);
        }
        if (this.IsEnabledMessageCompanion.getToggleMessage()) {
            Modifier.Node nodeColorUtilsCompanion2 = this.IsEnabledMessageCompanion;
            int iIsEnabledMessageCompanion2 = NodeKind.IsEnabledMessageCompanion(16);
            MutableVector mutableVector2 = null;
            while (nodeColorUtilsCompanion2 != 0) {
                if (nodeColorUtilsCompanion2 instanceof PointerInputModifierNode) {
                    ((PointerInputModifierNode) nodeColorUtilsCompanion2).IsEnabledMessage(pointerEvent, PointerEventPass.Main, jToggleMessageCompanion);
                } else if ((nodeColorUtilsCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0 && (nodeColorUtilsCompanion2 instanceof DelegatingNode)) {
                    Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion2).IsEnabledMessage;
                    int i4 = 0;
                    nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                    while (isEnabledMessageCompanion2 != null) {
                        if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion2) != 0) {
                            i4++;
                            if (i4 == 1) {
                                nodeColorUtilsCompanion2 = isEnabledMessageCompanion2;
                            } else {
                                if (mutableVector2 == null) {
                                    mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                }
                                if (nodeColorUtilsCompanion2 != 0) {
                                    if (mutableVector2 != null) {
                                        mutableVector2.FlutterError(nodeColorUtilsCompanion2);
                                    }
                                    nodeColorUtilsCompanion2 = 0;
                                }
                                if (mutableVector2 != null) {
                                    mutableVector2.FlutterError(isEnabledMessageCompanion2);
                                }
                            }
                        }
                        isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion();
                        nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                    }
                    if (i4 != 1) {
                    }
                }
                nodeColorUtilsCompanion2 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector2);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final PointerIdArray getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final Modifier.Node getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
