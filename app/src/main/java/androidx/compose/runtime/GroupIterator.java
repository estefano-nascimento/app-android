package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionGroup;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000e"}, d2 = {"Landroidx/compose/runtime/GroupIterator;", "", "Landroidx/compose/runtime/tooling/CompositionGroup;", "Landroidx/compose/runtime/SlotTable;", "p0", "", "p1", "p2", "<init>", "(Landroidx/compose/runtime/SlotTable;II)V", "", "hasNext", "()Z", "ColorUtils", "I", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/SlotTable;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class GroupIterator implements Iterator<CompositionGroup>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SlotTable FlutterError;

    public GroupIterator(SlotTable slotTable, int i, int i2) {
        this.FlutterError = slotTable;
        this.ColorUtilsCompanion = i2;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = slotTable.ToggleMessage;
        if (slotTable.WakelockPlusApi) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ CompositionGroup next() {
        if (this.FlutterError.ToggleMessage == this.ColorUtils) {
            int i = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = SlotTableKt.WakelockPlusApi(this.FlutterError.IsEnabledMessage, i) + i;
            return new SlotTableGroup(this.FlutterError, i, this.ColorUtils);
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.IsEnabledMessageCompanion < this.ColorUtilsCompanion;
    }
}
