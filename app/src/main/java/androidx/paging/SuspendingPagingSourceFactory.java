package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004J\u001f\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R&\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/SuspendingPagingSourceFactory;", "", "Key", "Value", "Lkotlin/Function0;", "Landroidx/paging/PagingSource;", "ColorUtilsCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/CoroutineDispatcher;", "IsEnabledMessage", "Lkotlinx/coroutines/CoroutineDispatcher;"}, k = 1, mv = {1, 4, 2})
public final class SuspendingPagingSourceFactory<Key, Value> implements Function0<PagingSource<Key, Value>> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function0<PagingSource<Key, Value>> IsEnabledMessageCompanion;
    private final CoroutineDispatcher IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return this.IsEnabledMessageCompanion.invoke();
    }

    public final Object ColorUtilsCompanion(Continuation<? super PagingSource<Key, Value>> continuation) {
        return BuildersKt.IsEnabledMessageCompanion(this.IsEnabledMessage, new SuspendingPagingSourceFactory$create$2(this, null), continuation);
    }
}
