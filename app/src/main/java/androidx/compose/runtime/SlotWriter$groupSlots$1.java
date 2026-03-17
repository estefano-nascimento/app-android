package androidx.compose.runtime;

import io.ktor.http.LinkHeader;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/runtime/SlotWriter$groupSlots$1;", "", "", "", "hasNext", "()Z", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", "IsEnabledMessage", "I", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SlotWriter$groupSlots$1 implements Iterator<Object>, KMappedMarker {
    final /* synthetic */ SlotWriter ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int ColorUtils;
    final /* synthetic */ int IsEnabledMessageCompanion;

    SlotWriter$groupSlots$1(int i, int i2, SlotWriter slotWriter) {
        this.IsEnabledMessageCompanion = i2;
        this.ColorUtilsCompanion = slotWriter;
        this.ColorUtils = i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            return null;
        }
        Object[] objArr = this.ColorUtilsCompanion.CoroutineDebuggingKt;
        SlotWriter slotWriter = this.ColorUtilsCompanion;
        int i = this.ColorUtils;
        this.ColorUtils = i + 1;
        return objArr[SlotWriter.ColorUtils(slotWriter, i)];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ColorUtils < this.IsEnabledMessageCompanion;
    }
}
