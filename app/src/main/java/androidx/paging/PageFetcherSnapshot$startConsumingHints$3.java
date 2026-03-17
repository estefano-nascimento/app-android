package androidx.paging;

import androidx.paging.PageFetcherSnapshotState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PageFetcherSnapshot.kt", FlutterError = "androidx.paging.PageFetcherSnapshot$startConsumingHints$3", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {595, 223}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this_$iv", "$this$withLock$iv$iv"})
final class PageFetcherSnapshot$startConsumingHints$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ PageFetcherSnapshot IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PageFetcherSnapshot pageFetcherSnapshot;
        PageFetcherSnapshotState.Holder holder;
        Mutex mutex;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                pageFetcherSnapshot = this.IsEnabledMessage;
                holder = pageFetcherSnapshot.WakelockPlusApiCompanioncodec2;
                Mutex mutex2 = holder.IsEnabledMessageCompanion;
                this.IsEnabledMessageCompanion = holder;
                this.FlutterError = mutex2;
                this.ColorUtils = pageFetcherSnapshot;
                this.ColorUtilsCompanion = 1;
                if (mutex2.ColorUtils(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pageFetcherSnapshot = (PageFetcherSnapshot) this.ColorUtils;
                mutex = (Mutex) this.FlutterError;
                holder = (PageFetcherSnapshotState.Holder) this.IsEnabledMessageCompanion;
                ResultKt.throwOnFailure(obj);
            }
            PageFetcherSnapshotState pageFetcherSnapshotState = holder.IsEnabledMessage;
            Flow<Integer> flowMessages_gKt = FlowKt.Messages_gKt(FlowKt.IsEnabledMessage((ReceiveChannel) pageFetcherSnapshotState.IsEnabledMessageCompanion), (Function2) new PageFetcherSnapshotState$consumeAppendGenerationIdAsFlow$1(pageFetcherSnapshotState, null));
            mutex.ColorUtils(null);
            LoadType loadType = LoadType.APPEND;
            this.IsEnabledMessageCompanion = null;
            this.FlutterError = null;
            this.ColorUtils = null;
            this.ColorUtilsCompanion = 2;
            if (pageFetcherSnapshot.IsEnabledMessage(flowMessages_gKt, loadType, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.ColorUtils(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PageFetcherSnapshot$startConsumingHints$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new PageFetcherSnapshot$startConsumingHints$3(this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PageFetcherSnapshot$startConsumingHints$3(PageFetcherSnapshot pageFetcherSnapshot, Continuation continuation) {
        super(2, continuation);
        this.IsEnabledMessage = pageFetcherSnapshot;
    }
}
