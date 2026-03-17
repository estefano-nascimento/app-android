package androidx.paging;

import androidx.paging.PagingSource;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\t\u001a\u0004\u0018\u00018\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/InitialPagingSource;", "", "K", "V", "Landroidx/paging/PagingSource;", "<init>", "()V", "Landroidx/paging/PagingState;", "p0", "IsEnabledMessage", "(Landroidx/paging/PagingState;)Ljava/lang/Object;", "Landroidx/paging/PagingSource$LoadParams;", "Landroidx/paging/PagingSource$LoadResult;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {1, 4, 2})
public final class InitialPagingSource<K, V> extends PagingSource<K, V> {
    @Override // androidx.paging.PagingSource
    public final Object IsEnabledMessage(PagingSource.LoadParams<K> loadParams, Continuation<? super PagingSource.LoadResult<K, V>> continuation) {
        PagingSource.LoadResult.Page.Companion companion = PagingSource.LoadResult.Page.INSTANCE;
        PagingSource.LoadResult.Page pageFlutterError = PagingSource.LoadResult.Page.Companion.FlutterError();
        if (pageFlutterError != null) {
            return pageFlutterError;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key, Value>");
    }

    @Override // androidx.paging.PagingSource
    public final K IsEnabledMessage(PagingState<K, V> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return null;
    }
}
