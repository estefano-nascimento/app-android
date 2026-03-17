package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0003R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0007¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019"}, d2 = {"Landroidx/compose/ui/input/pointer/NodeParent;", "", "<init>", "()V", "Landroidx/collection/LongSparseArray;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "p0", "Landroidx/compose/ui/layout/LayoutCoordinates;", "p1", "Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "p2", "", "p3", "ColorUtilsCompanion", "(Landroidx/collection/LongSparseArray;Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/input/pointer/InternalPointerEvent;Z)Z", "", "ColorUtils", "(Landroidx/compose/ui/input/pointer/InternalPointerEvent;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/input/pointer/InternalPointerEvent;)Z", "FlutterError", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/input/pointer/Node;", "Landroidx/compose/runtime/collection/MutableVector;", "()Landroidx/compose/runtime/collection/MutableVector;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class NodeParent {
    public static final int ColorUtils = MutableVector.IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final MutableVector<Node> IsEnabledMessage = new MutableVector<>(new Node[16]);

    public boolean ColorUtilsCompanion(LongSparseArray<PointerInputChange> p0, LayoutCoordinates p1, InternalPointerEvent p2, boolean p3) {
        MutableVector<Node> mutableVector = this.IsEnabledMessage;
        int i = mutableVector.ColorUtils;
        if (i <= 0) {
            return false;
        }
        Node[] nodeArr = mutableVector.IsEnabledMessage;
        int i2 = 0;
        boolean z = false;
        do {
            z = nodeArr[i2].ColorUtilsCompanion(p0, p1, p2, p3) || z;
            i2++;
        } while (i2 < i);
        return z;
    }

    public void ColorUtils(InternalPointerEvent p0) {
        for (int i = this.IsEnabledMessage.ColorUtils - 1; i >= 0; i--) {
            if (this.IsEnabledMessage.IsEnabledMessage[i].getMessages_gKt().ColorUtilsCompanion == 0) {
                this.IsEnabledMessage.IsEnabledMessage(i);
            }
        }
    }

    public void IsEnabledMessage() {
        MutableVector<Node> mutableVector = this.IsEnabledMessage;
        int i = mutableVector.ColorUtils;
        if (i > 0) {
            Node[] nodeArr = mutableVector.IsEnabledMessage;
            int i2 = 0;
            do {
                nodeArr[i2].IsEnabledMessage();
                i2++;
            } while (i2 < i);
        }
    }

    public boolean IsEnabledMessageCompanion(InternalPointerEvent p0) {
        MutableVector<Node> mutableVector = this.IsEnabledMessage;
        int i = mutableVector.ColorUtils;
        boolean z = false;
        if (i > 0) {
            Node[] nodeArr = mutableVector.IsEnabledMessage;
            int i2 = 0;
            boolean z2 = false;
            do {
                z2 = nodeArr[i2].IsEnabledMessageCompanion(p0) || z2;
                i2++;
            } while (i2 < i);
            z = z2;
        }
        ColorUtils(p0);
        return z;
    }

    public boolean IsEnabledMessage(LongSparseArray<PointerInputChange> p0, LayoutCoordinates p1, InternalPointerEvent p2, boolean p3) {
        MutableVector<Node> mutableVector = this.IsEnabledMessage;
        int i = mutableVector.ColorUtils;
        if (i <= 0) {
            return false;
        }
        Node[] nodeArr = mutableVector.IsEnabledMessage;
        int i2 = 0;
        boolean z = false;
        do {
            z = nodeArr[i2].IsEnabledMessage(p0, p1, p2, p3) || z;
            i2++;
        } while (i2 < i);
        return z;
    }

    public final void FlutterError() {
        int i = 0;
        while (i < this.IsEnabledMessage.ColorUtils) {
            Node node = this.IsEnabledMessage.IsEnabledMessage[i];
            if (!node.getIsEnabledMessageCompanion().getToggleMessage()) {
                this.IsEnabledMessage.IsEnabledMessage(i);
                node.IsEnabledMessage();
            } else {
                i++;
                node.FlutterError();
            }
        }
    }

    public final MutableVector<Node> ColorUtils() {
        return this.IsEnabledMessage;
    }
}
