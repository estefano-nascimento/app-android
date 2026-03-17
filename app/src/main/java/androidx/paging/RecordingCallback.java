package androidx.paging;

import androidx.paging.PagedList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r"}, d2 = {"Landroidx/paging/RecordingCallback;", "Landroidx/paging/PagedList$Callback;", "<init>", "()V", "", "p0", "p1", "", "IsEnabledMessageCompanion", "(II)V", "FlutterError", "IsEnabledMessage", "", "Ljava/util/List;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {1, 4, 2})
public final class RecordingCallback extends PagedList.Callback {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final List<Integer> ColorUtilsCompanion = new ArrayList();

    @Override // androidx.paging.PagedList.Callback
    public final void IsEnabledMessageCompanion(int p0, int p1) {
        this.ColorUtilsCompanion.add(0);
        this.ColorUtilsCompanion.add(Integer.valueOf(p0));
        this.ColorUtilsCompanion.add(Integer.valueOf(p1));
    }

    @Override // androidx.paging.PagedList.Callback
    public final void FlutterError(int p0, int p1) {
        this.ColorUtilsCompanion.add(1);
        this.ColorUtilsCompanion.add(Integer.valueOf(p0));
        this.ColorUtilsCompanion.add(Integer.valueOf(p1));
    }

    @Override // androidx.paging.PagedList.Callback
    public final void IsEnabledMessage(int p0, int p1) {
        this.ColorUtilsCompanion.add(2);
        this.ColorUtilsCompanion.add(Integer.valueOf(p0));
        this.ColorUtilsCompanion.add(Integer.valueOf(p1));
    }
}
