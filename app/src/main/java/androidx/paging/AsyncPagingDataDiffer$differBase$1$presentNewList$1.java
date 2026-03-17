package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"", "T", "Landroidx/paging/NullPaddedList;", "p0", "p1", "Landroidx/paging/CombinedLoadStates;", "p2", "", "p3", "Lkotlin/Function0;", "", "p4", "Lkotlin/coroutines/Continuation;", "p5", "ColorUtilsCompanion", "(Landroidx/paging/NullPaddedList;Landroidx/paging/NullPaddedList;Landroidx/paging/CombinedLoadStates;ILkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "presentNewList", ColorUtilsCompanion = "AsyncPagingDataDiffer.kt", FlutterError = "androidx.paging.AsyncPagingDataDiffer$differBase$1", IsEnabledMessage = {0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {99}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "I$0"}, ToggleMessageCompanion = {"this", "previousList", "newList", "onListPresentable", "lastAccessedIndex"})
final class AsyncPagingDataDiffer$differBase$1$presentNewList$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    /* synthetic */ Object Messages_gKt;
    int ToggleMessage;
    final /* synthetic */ AsyncPagingDataDiffer$differBase$1 ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.Messages_gKt = obj;
        this.ToggleMessage |= Integer.MIN_VALUE;
        return this.ToggleMessageCompanion.ColorUtilsCompanion(null, null, null, 0, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncPagingDataDiffer$differBase$1$presentNewList$1(AsyncPagingDataDiffer$differBase$1 asyncPagingDataDiffer$differBase$1, Continuation continuation) {
        super(continuation);
        this.ToggleMessageCompanion = asyncPagingDataDiffer$differBase$1;
    }
}
