package androidx.compose.animation.core;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import androidx.compose.animation.core.MutatorMutex;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/CoroutineScope;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "InternalMutatorMutex.kt", FlutterError = "androidx.compose.animation.core.MutatorMutex$mutate$2", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {184, 132}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1"}, ToggleMessageCompanion = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"})
final class MutatorMutex$mutate$2<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
    Object ColorUtils;
    final /* synthetic */ MutatePriority ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    final /* synthetic */ Function1<Continuation<? super R>, Object> IsEnabledMessageCompanion;
    final /* synthetic */ MutatorMutex ToggleMessage;
    private /* synthetic */ Object WakelockPlusApi;
    int WakelockPlusApiCompanion;

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutatorMutex.Mutator mutator;
        Mutex mutex;
        Function1<Continuation<? super R>, Object> function1;
        MutatorMutex mutatorMutex;
        MutatorMutex.Mutator mutator2;
        Throwable th;
        MutatorMutex mutatorMutex2;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.WakelockPlusApiCompanion;
        try {
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.WakelockPlusApi;
                    MutatePriority mutatePriority = this.ColorUtilsCompanion;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.FlutterError);
                    Intrinsics.checkNotNull(element);
                    mutator = new MutatorMutex.Mutator(mutatePriority, (Job) element);
                    MutatorMutex.IsEnabledMessage(this.ToggleMessage, mutator);
                    mutex = this.ToggleMessage.ColorUtils;
                    Function1<Continuation<? super R>, Object> function12 = this.IsEnabledMessageCompanion;
                    MutatorMutex mutatorMutex3 = this.ToggleMessage;
                    this.WakelockPlusApi = mutator;
                    this.ColorUtils = mutex;
                    this.FlutterError = function12;
                    this.IsEnabledMessage = mutatorMutex3;
                    this.WakelockPlusApiCompanion = 1;
                    if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function1 = function12;
                    mutatorMutex = mutatorMutex3;
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutatorMutex2 = (MutatorMutex) this.FlutterError;
                        mutex2 = (Mutex) this.ColorUtils;
                        mutator2 = (MutatorMutex.Mutator) this.WakelockPlusApi;
                        try {
                            ResultKt.throwOnFailure(obj);
                            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex2.ColorUtilsCompanion, mutator2, null);
                            mutex2.ColorUtils(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex2.ColorUtilsCompanion, mutator2, null);
                            throw th;
                        }
                    }
                    mutatorMutex = (MutatorMutex) this.IsEnabledMessage;
                    function1 = (Function1) this.FlutterError;
                    Mutex mutex3 = (Mutex) this.ColorUtils;
                    MutatorMutex.Mutator mutator3 = (MutatorMutex.Mutator) this.WakelockPlusApi;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                    mutator = mutator3;
                }
                this.WakelockPlusApi = mutator;
                this.ColorUtils = mutex;
                this.FlutterError = mutatorMutex;
                this.IsEnabledMessage = null;
                this.WakelockPlusApiCompanion = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutatorMutex2 = mutatorMutex;
                mutex2 = mutex;
                obj = objInvoke;
                mutator2 = mutator;
                PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex2.ColorUtilsCompanion, mutator2, null);
                mutex2.ColorUtils(null);
                return obj;
            } catch (Throwable th3) {
                mutator2 = mutator;
                th = th3;
                mutatorMutex2 = mutatorMutex;
                PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex2.ColorUtilsCompanion, mutator2, null);
                throw th;
            }
        } catch (Throwable th4) {
            r1.ColorUtils(null);
            throw th4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj) {
        return ((MutatorMutex$mutate$2) create(coroutineScope, (Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MutatorMutex$mutate$2 mutatorMutex$mutate$2 = new MutatorMutex$mutate$2(this.ColorUtilsCompanion, this.ToggleMessage, this.IsEnabledMessageCompanion, continuation);
        mutatorMutex$mutate$2.WakelockPlusApi = obj;
        return mutatorMutex$mutate$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MutatorMutex$mutate$2(MutatePriority mutatePriority, MutatorMutex mutatorMutex, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super MutatorMutex$mutate$2> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = mutatePriority;
        this.ToggleMessage = mutatorMutex;
        this.IsEnabledMessageCompanion = function1;
    }
}
