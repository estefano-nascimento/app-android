package androidx.paging;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.AbstractList;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002J\u001a\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/paging/ItemSnapshotList;", "T", "Lkotlin/collections/AbstractList;", "", "p0", "get", "(I)Ljava/lang/Object;", "", "IsEnabledMessage", "Ljava/util/List;", "FlutterError", "ColorUtils", "I", "ColorUtilsCompanion", "getSize", "()I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
public final class ItemSnapshotList<T> extends AbstractList<T> {
    private final int ColorUtils;
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<T> FlutterError;

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public final int getIsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion + this.FlutterError.size() + this.ColorUtils;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final T get(int p0) {
        int i = this.ColorUtilsCompanion;
        if (p0 < 0 || i <= p0) {
            int size = this.FlutterError.size();
            if (i <= p0 && size + i > p0) {
                return this.FlutterError.get(p0 - this.ColorUtilsCompanion);
            }
            int i2 = this.ColorUtilsCompanion;
            int size2 = this.FlutterError.size();
            int size3 = size();
            if (i2 + size2 > p0 || size3 <= p0) {
                StringBuilder sb = new StringBuilder("Illegal attempt to access index ");
                sb.append(p0);
                sb.append(" in ItemSnapshotList of size ");
                sb.append(size());
                throw new IndexOutOfBoundsException(sb.toString());
            }
        }
        return null;
    }
}
