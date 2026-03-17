package br.com.xpi.nativerealtimeconnection.native_realtime_connection;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SignalRConnection.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$connectHub$1", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {366, 144}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"})
final class SignalRConnection$connectHub$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ SignalRConnection IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        SignalRConnection signalRConnection;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.IsEnabledMessage.FlutterError;
                signalRConnection = this.IsEnabledMessage;
                this.ColorUtils = mutex;
                this.FlutterError = signalRConnection;
                this.ColorUtilsCompanion = 1;
                if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        mutex2 = (Mutex) this.ColorUtils;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Unit unit = Unit.INSTANCE;
                            mutex2.ColorUtils(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            Mutex mutex3 = mutex2;
                            th = th;
                            mutex = mutex3;
                            mutex.ColorUtils(null);
                            throw th;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                signalRConnection = (SignalRConnection) this.FlutterError;
                Mutex mutex4 = (Mutex) this.ColorUtils;
                ResultKt.throwOnFailure(obj);
                mutex = mutex4;
            }
            this.ColorUtils = mutex;
            this.FlutterError = null;
            this.ColorUtilsCompanion = 2;
            if (SignalRConnection.IsEnabledMessageCompanion(signalRConnection, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex2 = mutex;
            Unit unit2 = Unit.INSTANCE;
            mutex2.ColorUtils(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            mutex.ColorUtils(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SignalRConnection$connectHub$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SignalRConnection$connectHub$1(this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SignalRConnection$connectHub$1(SignalRConnection signalRConnection, Continuation<? super SignalRConnection$connectHub$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = signalRConnection;
    }
}
