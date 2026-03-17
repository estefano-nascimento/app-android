package androidx.paging.rxjava2;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005H\u0086@"}, d2 = {"", "Key", "Value", "Landroidx/paging/PagingSource$LoadParams;", "params", "Lkotlin/coroutines/Continuation;", "Landroidx/paging/PagingSource$LoadResult;", "continuation", "load"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "load", ColorUtilsCompanion = "RxPagingSource.kt", FlutterError = "androidx.paging.rxjava2.RxPagingSource", IsEnabledMessage = {}, IsEnabledMessageCompanion = {37}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class RxPagingSource$load$1 extends ContinuationImpl {
    final /* synthetic */ RxPagingSource ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.IsEnabledMessage(null, this);
    }
}
