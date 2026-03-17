package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Landroidx/paging/PageEvent;", "p0", "Lkotlin/coroutines/Continuation;", "", "p1", "FlutterError", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "record", ColorUtilsCompanion = "CachedPageEventFlow.kt", FlutterError = "androidx.paging.FlattenedPageController", IsEnabledMessage = {0, 0, 0, 1, 1, 1, 1}, IsEnabledMessageCompanion = {297, 174}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$3", "L$5"}, ToggleMessageCompanion = {"this", "event", "$this$withLock$iv", "event", "$this$withLock$iv", "destination$iv$iv", "element$iv$iv"})
final class FlattenedPageController$record$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ FlattenedPageController Messages_gKt;
    int ToggleMessage;
    /* synthetic */ Object WakelockPlusApi;
    Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApi = obj;
        this.ToggleMessage |= Integer.MIN_VALUE;
        return this.Messages_gKt.FlutterError(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlattenedPageController$record$1(FlattenedPageController flattenedPageController, Continuation continuation) {
        super(continuation);
        this.Messages_gKt = flattenedPageController;
    }
}
