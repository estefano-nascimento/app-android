package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\n8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/input/pointer/InternalPointerEvent;", "", "Landroidx/collection/LongSparseArray;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "p0", "Landroidx/compose/ui/input/pointer/PointerInputEvent;", "p1", "<init>", "(Landroidx/collection/LongSparseArray;Landroidx/compose/ui/input/pointer/PointerInputEvent;)V", "Landroidx/compose/ui/input/pointer/PointerId;", "", "IsEnabledMessage", "(J)Z", "ColorUtils", "Landroidx/collection/LongSparseArray;", "FlutterError", "()Landroidx/collection/LongSparseArray;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/input/pointer/PointerInputEvent;", "Z", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InternalPointerEvent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LongSparseArray<PointerInputChange> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final PointerInputEvent ColorUtils;

    public InternalPointerEvent(LongSparseArray<PointerInputChange> longSparseArray, PointerInputEvent pointerInputEvent) {
        this.FlutterError = longSparseArray;
        this.ColorUtils = pointerInputEvent;
    }

    public final boolean IsEnabledMessage(long p0) {
        PointerInputEventData pointerInputEventData;
        List<PointerInputEventData> listFlutterError = this.ColorUtils.FlutterError();
        int size = listFlutterError.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                pointerInputEventData = null;
                break;
            }
            pointerInputEventData = listFlutterError.get(i);
            if (PointerId.ColorUtils(pointerInputEventData.getIsEnabledMessage(), p0)) {
                break;
            }
            i++;
        }
        PointerInputEventData pointerInputEventData2 = pointerInputEventData;
        if (pointerInputEventData2 != null) {
            return pointerInputEventData2.getColorUtils();
        }
        return false;
    }

    public final LongSparseArray<PointerInputChange> FlutterError() {
        return this.FlutterError;
    }
}
