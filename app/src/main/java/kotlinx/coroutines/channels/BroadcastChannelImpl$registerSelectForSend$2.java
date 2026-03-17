package kotlinx.coroutines.channels;

import java.util.concurrent.locks.ReentrantLock;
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
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;
import kotlinx.coroutines.selects.TrySelectDetailedResult;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"E", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BroadcastChannel.kt", FlutterError = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {291}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BroadcastChannelImpl$registerSelectForSend$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object ColorUtils;
    final /* synthetic */ BroadcastChannelImpl<E> ColorUtilsCompanion;
    final /* synthetic */ SelectInstance<?> IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BroadcastChannelImpl<E> broadcastChannelImpl = this.ColorUtilsCompanion;
                Object obj2 = this.ColorUtils;
                this.IsEnabledMessageCompanion = 1;
                if (broadcastChannelImpl.IsEnabledMessage((E) obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Throwable th) {
            if (!this.ColorUtilsCompanion.W_() || (!(th instanceof ClosedSendChannelException) && this.ColorUtilsCompanion.Messages_gKt() != th)) {
                throw th;
            }
            z = false;
        }
        ReentrantLock reentrantLock = ((BroadcastChannelImpl) this.ColorUtilsCompanion).IsEnabledMessage;
        BroadcastChannelImpl<E> broadcastChannelImpl2 = this.ColorUtilsCompanion;
        SelectInstance<?> selectInstance = this.IsEnabledMessage;
        ReentrantLock reentrantLock2 = reentrantLock;
        reentrantLock2.lock();
        try {
            if (DebugKt.IsEnabledMessage() && ((BroadcastChannelImpl) broadcastChannelImpl2).ColorUtils.get(selectInstance) != null) {
                throw new AssertionError();
            }
            ((BroadcastChannelImpl) broadcastChannelImpl2).ColorUtils.put(selectInstance, z ? Unit.INSTANCE : BufferedChannelKt._BOUNDARY());
            Intrinsics.checkNotNull(selectInstance, "");
            if (SelectKt.IsEnabledMessageCompanion(((SelectImplementation) selectInstance).FlutterError(broadcastChannelImpl2, Unit.INSTANCE)) != TrySelectDetailedResult.REREGISTER) {
                ((BroadcastChannelImpl) broadcastChannelImpl2).ColorUtils.remove(selectInstance);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock2.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            reentrantLock2.unlock();
            throw th2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BroadcastChannelImpl$registerSelectForSend$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BroadcastChannelImpl$registerSelectForSend$2(this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BroadcastChannelImpl$registerSelectForSend$2(BroadcastChannelImpl<E> broadcastChannelImpl, Object obj, SelectInstance<?> selectInstance, Continuation<? super BroadcastChannelImpl$registerSelectForSend$2> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = broadcastChannelImpl;
        this.ColorUtils = obj;
        this.IsEnabledMessage = selectInstance;
    }
}
