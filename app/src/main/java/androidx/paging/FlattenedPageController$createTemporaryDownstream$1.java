package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lkotlin/coroutines/Continuation;", "Landroidx/paging/TemporaryDownstream;", "p0", "ColorUtilsCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "createTemporaryDownstream", ColorUtilsCompanion = "CachedPageEventFlow.kt", FlutterError = "androidx.paging.FlattenedPageController", IsEnabledMessage = {0, 0, 1, 1, 1}, IsEnabledMessageCompanion = {310, 188}, ToggleMessage = {"L$0", "L$1", "L$0", "L$2", "I$0"}, ToggleMessageCompanion = {"this", "$this$withLock$iv", "$this$withLock$iv", "snap", "index$iv"})
final class FlattenedPageController$createTemporaryDownstream$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    int ToggleMessage;
    /* synthetic */ Object ToggleMessageCompanion;
    final /* synthetic */ FlattenedPageController WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessageCompanion = obj;
        this.ToggleMessage |= Integer.MIN_VALUE;
        return this.WakelockPlusApi.ColorUtilsCompanion(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlattenedPageController$createTemporaryDownstream$1(FlattenedPageController flattenedPageController, Continuation continuation) {
        super(continuation);
        this.WakelockPlusApi = flattenedPageController;
    }
}
