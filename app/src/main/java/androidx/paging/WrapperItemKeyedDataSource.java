package androidx.paging;

import androidx.arch.core.util.Function;
import androidx.paging.DataSource;
import androidx.paging.ItemKeyedDataSource;
import java.util.IdentityHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0012J+\u0010\u0015\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J+\u0010\u0017\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001aJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u001b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001cR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00000\u001d8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR,\u0010 \u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Landroidx/paging/WrapperItemKeyedDataSource;", "", "K", "A", "B", "Landroidx/paging/ItemKeyedDataSource;", "p0", "Landroidx/arch/core/util/Function;", "", "p1", "<init>", "(Landroidx/paging/ItemKeyedDataSource;Landroidx/arch/core/util/Function;)V", "Landroidx/paging/DataSource$InvalidatedCallback;", "", "IsEnabledMessage", "(Landroidx/paging/DataSource$InvalidatedCallback;)V", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Ljava/lang/Object;", "()V", "Landroidx/paging/ItemKeyedDataSource$LoadParams;", "Landroidx/paging/ItemKeyedDataSource$LoadCallback;", "FlutterError", "(Landroidx/paging/ItemKeyedDataSource$LoadParams;Landroidx/paging/ItemKeyedDataSource$LoadCallback;)V", "ColorUtils", "Landroidx/paging/ItemKeyedDataSource$LoadInitialParams;", "Landroidx/paging/ItemKeyedDataSource$LoadInitialCallback;", "(Landroidx/paging/ItemKeyedDataSource$LoadInitialParams;Landroidx/paging/ItemKeyedDataSource$LoadInitialCallback;)V", "", "()Z", "Ljava/util/IdentityHashMap;", "Ljava/util/IdentityHashMap;", "Landroidx/arch/core/util/Function;", "ColorUtilsCompanion", "Landroidx/paging/ItemKeyedDataSource;"}, k = 1, mv = {1, 4, 2})
public final class WrapperItemKeyedDataSource<K, A, B> extends ItemKeyedDataSource<K, B> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ItemKeyedDataSource<K, A> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function<List<A>, List<B>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IdentityHashMap<B, K> IsEnabledMessageCompanion;

    public WrapperItemKeyedDataSource(ItemKeyedDataSource<K, A> itemKeyedDataSource, Function<List<A>, List<B>> function) {
        Intrinsics.checkNotNullParameter(itemKeyedDataSource, "");
        Intrinsics.checkNotNullParameter(function, "");
        this.FlutterError = itemKeyedDataSource;
        this.ColorUtilsCompanion = function;
        this.IsEnabledMessageCompanion = new IdentityHashMap<>();
    }

    @Override // androidx.paging.DataSource
    public final void IsEnabledMessage(DataSource.InvalidatedCallback p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.IsEnabledMessage(p0);
    }

    @Override // androidx.paging.DataSource
    public final void IsEnabledMessageCompanion(DataSource.InvalidatedCallback p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.paging.DataSource
    public final void IsEnabledMessageCompanion() {
        this.FlutterError.IsEnabledMessageCompanion();
    }

    @Override // androidx.paging.DataSource
    public final boolean ColorUtils() {
        return this.FlutterError.ColorUtils();
    }

    @Override // androidx.paging.ItemKeyedDataSource
    public final void ColorUtils(ItemKeyedDataSource.LoadInitialParams<K> p0, final ItemKeyedDataSource.LoadInitialCallback<B> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError.ColorUtils(p0, new ItemKeyedDataSource.LoadInitialCallback<A>() { // from class: androidx.paging.WrapperItemKeyedDataSource$loadInitial$1
        });
    }

    @Override // androidx.paging.ItemKeyedDataSource
    public final void FlutterError(ItemKeyedDataSource.LoadParams<K> p0, final ItemKeyedDataSource.LoadCallback<B> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError.FlutterError(p0, new ItemKeyedDataSource.LoadCallback<A>() { // from class: androidx.paging.WrapperItemKeyedDataSource$loadAfter$1
        });
    }

    @Override // androidx.paging.ItemKeyedDataSource
    public final void ColorUtils(ItemKeyedDataSource.LoadParams<K> p0, final ItemKeyedDataSource.LoadCallback<B> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError.ColorUtils(p0, new ItemKeyedDataSource.LoadCallback<A>() { // from class: androidx.paging.WrapperItemKeyedDataSource$loadBefore$1
        });
    }

    @Override // androidx.paging.ItemKeyedDataSource
    public final K IsEnabledMessageCompanion(B p0) {
        K k;
        Intrinsics.checkNotNullParameter(p0, "");
        synchronized (this.IsEnabledMessageCompanion) {
            k = this.IsEnabledMessageCompanion.get(p0);
            Intrinsics.checkNotNull(k);
        }
        return k;
    }
}
