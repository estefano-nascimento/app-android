package androidx.paging;

import androidx.paging.PagingSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B;\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR,\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001c\u0010\u001f"}, d2 = {"Landroidx/paging/PagingState;", "", "Key", "Value", "", "Landroidx/paging/PagingSource$LoadResult$Page;", "p0", "", "p1", "Landroidx/paging/PagingConfig;", "p2", "p3", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Landroidx/paging/PagingConfig;I)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/paging/PagingConfig;", "FlutterError", "I", "Ljava/util/List;", "()Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
public final class PagingState<Key, Value> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Integer IsEnabledMessageCompanion;
    private final PagingConfig ColorUtilsCompanion;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final List<PagingSource.LoadResult.Page<Key, Value>> IsEnabledMessage;

    public PagingState(List<PagingSource.LoadResult.Page<Key, Value>> list, Integer num, PagingConfig pagingConfig, int i) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(pagingConfig, "");
        this.IsEnabledMessage = list;
        this.IsEnabledMessageCompanion = num;
        this.ColorUtilsCompanion = pagingConfig;
        this.FlutterError = i;
    }

    public final boolean equals(Object p0) {
        if (p0 instanceof PagingState) {
            PagingState pagingState = (PagingState) p0;
            if (Intrinsics.areEqual(this.IsEnabledMessage, pagingState.IsEnabledMessage) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, pagingState.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, pagingState.ColorUtilsCompanion) && this.FlutterError == pagingState.FlutterError) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        Integer num = this.IsEnabledMessageCompanion;
        return iHashCode + (num != null ? num.hashCode() : 0) + this.ColorUtilsCompanion.hashCode() + this.FlutterError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PagingState(pages=");
        sb.append(this.IsEnabledMessage);
        sb.append(", anchorPosition=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", config=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", leadingPlaceholderCount=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    public final List<PagingSource.LoadResult.Page<Key, Value>> FlutterError() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Integer getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
