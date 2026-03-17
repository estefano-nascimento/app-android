package androidx.paging;

import androidx.paging.LegacyPageFetcher;
import androidx.paging.PagingSource;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00020\u00010\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005:\u0001+B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJG\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u0018\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R$\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\r0$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R$\u0010\"\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u0018\u0010&R$\u0010\u001e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\u0016\u0010&R\u001e\u0010'\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0006@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0016\u0010(\u001a\u0004\u0018\u00010\u00018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010#R\u0014\u0010)\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010&R$\u0010*\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b(\u0010&"}, d2 = {"Landroidx/paging/PagedStorage;", "", "T", "Ljava/util/AbstractList;", "Landroidx/paging/LegacyPageFetcher$KeyProvider;", "Landroidx/paging/NullPaddedList;", "<init>", "()V", "", "p0", "get", "(I)Ljava/lang/Object;", "IsEnabledMessage", "Landroidx/paging/PagingSource$LoadResult$Page;", "p1", "p2", "p3", "Landroidx/paging/PagedStorage$Callback;", "p4", "", "p5", "", "ColorUtils", "(ILandroidx/paging/PagingSource$LoadResult$Page;IILandroidx/paging/PagedStorage$Callback;Z)V", "FlutterError", "(ILandroidx/paging/PagingSource$LoadResult$Page;IIZ)V", "(III)Z", "", "toString", "()Ljava/lang/String;", "Messages_gKt", "Z", "I", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "()Ljava/lang/Object;", "", "Ljava/util/List;", "()I", "WakelockPlusApiCompanion", "ToggleMessage", "WakelockPlusApi", "ToggleMessageCompanion", "Callback"}, k = 1, mv = {1, 4, 2})
public final class PagedStorage<T> extends AbstractList<T> implements LegacyPageFetcher.KeyProvider<Object>, NullPaddedList<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    int ToggleMessageCompanion;
    final List<PagingSource.LoadResult.Page<?, T>> IsEnabledMessage = new ArrayList();

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean ColorUtils = true;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\f"}, d2 = {"Landroidx/paging/PagedStorage$Callback;", "", "", "p0", "", "ColorUtils", "(I)V", "p1", "p2", "ColorUtilsCompanion", "(III)V", "IsEnabledMessageCompanion", "(II)V", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
    public interface Callback {
        void ColorUtils(int p0);

        void ColorUtilsCompanion(int p0, int p1);

        void ColorUtilsCompanion(int p0, int p1, int p2);

        void IsEnabledMessage(int p0, int p1);

        void IsEnabledMessageCompanion(int p0, int p1, int p2);
    }

    private final void FlutterError(int p0, PagingSource.LoadResult.Page<?, T> p1, int p2, int p3, boolean p4) {
        this.Messages_gKt = p0;
        this.IsEnabledMessage.clear();
        this.IsEnabledMessage.add(p1);
        this.ColorUtilsCompanion = p2;
        this.WakelockPlusApiCompanion = p3;
        this.ToggleMessageCompanion = p1.ColorUtilsCompanion().size();
        this.ColorUtils = p4;
        this.IsEnabledMessageCompanion = p1.ColorUtilsCompanion().size() / 2;
    }

    public final void ColorUtils(int p0, PagingSource.LoadResult.Page<?, T> p1, int p2, int p3, Callback p4, boolean p5) {
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p4, "");
        FlutterError(p0, p1, p2, p3, p5);
        p4.ColorUtils(size());
    }

    final boolean FlutterError(int p0, int p1, int p2) {
        return this.ToggleMessageCompanion > p0 && this.IsEnabledMessage.size() > 2 && this.ToggleMessageCompanion - this.IsEnabledMessage.get(p2).ColorUtilsCompanion().size() >= p1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder("leading ");
        sb.append(this.Messages_gKt);
        sb.append(", storage ");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", trailing ");
        sb.append(this.ColorUtilsCompanion);
        sb.append(' ');
        sb.append(CollectionsKt.joinToString$default(this.IsEnabledMessage, " ", null, null, 0, null, null, 62, null));
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int p0) {
        int i = p0 - this.Messages_gKt;
        if (p0 < 0 || p0 >= size()) {
            StringBuilder sb = new StringBuilder("Index: ");
            sb.append(p0);
            sb.append(", Size: ");
            sb.append(size());
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i < 0 || i >= this.ToggleMessageCompanion) {
            return null;
        }
        return IsEnabledMessage(i);
    }

    @Override // androidx.paging.NullPaddedList
    public final T IsEnabledMessage(int p0) {
        int size = this.IsEnabledMessage.size();
        int i = 0;
        while (i < size) {
            int size2 = this.IsEnabledMessage.get(i).ColorUtilsCompanion().size();
            if (size2 > p0) {
                break;
            }
            p0 -= size2;
            i++;
        }
        return this.IsEnabledMessage.get(i).ColorUtilsCompanion().get(p0);
    }

    @Override // androidx.paging.LegacyPageFetcher.KeyProvider
    public final Object ColorUtilsCompanion() {
        if (!this.ColorUtils || this.ColorUtilsCompanion > 0) {
            return ((PagingSource.LoadResult.Page) CollectionsKt.last((List) this.IsEnabledMessage)).IsEnabledMessage();
        }
        return null;
    }

    @Override // androidx.paging.LegacyPageFetcher.KeyProvider
    public final Object IsEnabledMessage() {
        if (!this.ColorUtils || this.Messages_gKt + this.WakelockPlusApiCompanion > 0) {
            return ((PagingSource.LoadResult.Page) CollectionsKt.first((List) this.IsEnabledMessage)).ToggleMessageCompanion();
        }
        return null;
    }

    @Override // androidx.paging.NullPaddedList
    public final int IsEnabledMessageCompanion() {
        return this.Messages_gKt + this.ToggleMessageCompanion + this.ColorUtilsCompanion;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i) {
        return (T) super.remove(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return this.Messages_gKt + this.ToggleMessageCompanion + this.ColorUtilsCompanion;
    }

    @Override // androidx.paging.NullPaddedList
    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.paging.NullPaddedList
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtils() {
        return this.Messages_gKt;
    }

    @Override // androidx.paging.NullPaddedList
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
