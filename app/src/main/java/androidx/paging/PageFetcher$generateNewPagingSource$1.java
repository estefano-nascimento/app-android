package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00030\u0005H\u0082@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "Key", "Value", "Landroidx/paging/PagingSource;", "p0", "Lkotlin/coroutines/Continuation;", "p1", "ColorUtils", "(Landroidx/paging/PagingSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "generateNewPagingSource", ColorUtilsCompanion = "PageFetcher.kt", FlutterError = "androidx.paging.PageFetcher", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {Primes.SMALL_FACTOR_LIMIT}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "previousPagingSource"})
final class PageFetcher$generateNewPagingSource$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ PageFetcher IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.ColorUtils((PagingSource) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PageFetcher$generateNewPagingSource$1(PageFetcher pageFetcher, Continuation continuation) {
        super(continuation);
        this.IsEnabledMessage = pageFetcher;
    }
}
