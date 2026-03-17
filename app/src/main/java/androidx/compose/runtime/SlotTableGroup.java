package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionGroup;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e"}, d2 = {"Landroidx/compose/runtime/SlotTableGroup;", "Landroidx/compose/runtime/tooling/CompositionGroup;", "", "Landroidx/compose/runtime/SlotTable;", "p0", "", "p1", "p2", "<init>", "(Landroidx/compose/runtime/SlotTable;II)V", "", "iterator", "()Ljava/util/Iterator;", "ColorUtilsCompanion", "I", "ColorUtils", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/SlotTable;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SlotTableGroup implements CompositionGroup, Iterable<CompositionGroup>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SlotTable IsEnabledMessage;

    public SlotTableGroup(SlotTable slotTable, int i, int i2) {
        this.IsEnabledMessage = slotTable;
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = i2;
    }

    @Override // java.lang.Iterable
    public final Iterator<CompositionGroup> iterator() {
        int i;
        if (this.IsEnabledMessage.ToggleMessage == this.IsEnabledMessageCompanion) {
            SlotTable slotTable = this.IsEnabledMessage;
            int i2 = this.ColorUtils;
            HashMap<Anchor, GroupSourceInformation> map = slotTable.Messages_gKt;
            GroupSourceInformation groupSourceInformation = null;
            if (map != null) {
                if (!slotTable.WakelockPlusApi) {
                    Anchor anchorIsEnabledMessage = (i2 < 0 || i2 >= (i = slotTable.IsEnabledMessageCompanion)) ? null : SlotTableKt.IsEnabledMessage(slotTable.ColorUtilsCompanion, i2, i);
                    if (anchorIsEnabledMessage != null) {
                        groupSourceInformation = map.get(anchorIsEnabledMessage);
                    }
                } else {
                    ComposerKt.IsEnabledMessage("use active SlotWriter to crate an anchor for location instead".toString());
                    throw new KotlinNothingValueException();
                }
            }
            if (groupSourceInformation != null) {
                return new SourceInformationGroupIterator(this.IsEnabledMessage, groupSourceInformation);
            }
            SlotTable slotTable2 = this.IsEnabledMessage;
            int i3 = this.ColorUtils;
            return new GroupIterator(slotTable2, i3 + 1, i3 + SlotTableKt.WakelockPlusApi(slotTable2.IsEnabledMessage, this.ColorUtils));
        }
        throw new ConcurrentModificationException();
    }
}
