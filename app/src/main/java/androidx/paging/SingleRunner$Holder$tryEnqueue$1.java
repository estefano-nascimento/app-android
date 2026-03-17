package androidx.paging;

import androidx.paging.SingleRunner;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "p0", "Lkotlinx/coroutines/Job;", "p1", "Lkotlin/coroutines/Continuation;", "", "p2", "", "IsEnabledMessage", "(ILkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "tryEnqueue", ColorUtilsCompanion = "SingleRunner.kt", FlutterError = "androidx.paging.SingleRunner$Holder", IsEnabledMessage = {0, 0, 0, 1, 1, 1}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_AC3, 100}, ToggleMessage = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, ToggleMessageCompanion = {"this", "job", "priority", "this", "job", "priority"})
final class SingleRunner$Holder$tryEnqueue$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    /* synthetic */ Object ToggleMessage;
    final /* synthetic */ SingleRunner.Holder WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessage = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.WakelockPlusApi.IsEnabledMessage(0, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleRunner$Holder$tryEnqueue$1(SingleRunner.Holder holder, Continuation continuation) {
        super(continuation);
        this.WakelockPlusApi = holder;
    }
}
