package androidx.paging;

import androidx.recyclerview.widget.ListUpdateCallback;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/paging/DistinctListsDiffDispatcher;", "", "<init>", "()V", "Landroidx/recyclerview/widget/ListUpdateCallback;", "p0", "", "p1", "p2", "p3", "p4", "p5", "", "IsEnabledMessageCompanion", "(Landroidx/recyclerview/widget/ListUpdateCallback;IIIILjava/lang/Object;)V"}, k = 1, mv = {1, 4, 2})
public final class DistinctListsDiffDispatcher {
    public static final DistinctListsDiffDispatcher INSTANCE = new DistinctListsDiffDispatcher();

    private DistinctListsDiffDispatcher() {
    }

    static void IsEnabledMessageCompanion(ListUpdateCallback p0, int p1, int p2, int p3, int p4, Object p5) {
        int i = p1 - p3;
        if (i > 0) {
            p0.IsEnabledMessage(p3, i, p5);
        }
        int i2 = p4 - p2;
        if (i2 > 0) {
            p0.IsEnabledMessage(p2, i2, p5);
        }
    }
}
