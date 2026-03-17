package androidx.compose.foundation;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import androidx.compose.foundation.MutatorMutex;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/CoroutineScope;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "MutatorMutex.kt", FlutterError = "androidx.compose.foundation.MutatorMutex$mutateWith$2", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {220, 173}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1"}, ToggleMessageCompanion = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"})
public final class MutatorMutex$mutateWith$2<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
    final /* synthetic */ MutatePriority ColorUtils;
    final /* synthetic */ Function2<T, Continuation<? super R>, Object> ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ T IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ MutatorMutex Messages_gKt;
    int ToggleMessage;
    private /* synthetic */ Object ToggleMessageCompanion;
    Object WakelockPlusApi;
    Object WakelockPlusApiCompanion;

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutatorMutex.Mutator mutator;
        Mutex mutex;
        Object obj2;
        Function2 function2;
        MutatorMutex mutatorMutex;
        MutatorMutex.Mutator mutator2;
        Throwable th;
        MutatorMutex mutatorMutex2;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.ToggleMessage;
        try {
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.ToggleMessageCompanion;
                    MutatePriority mutatePriority = this.ColorUtils;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.FlutterError);
                    Intrinsics.checkNotNull(element);
                    mutator = new MutatorMutex.Mutator(mutatePriority, (Job) element);
                    MutatorMutex.FlutterError(this.Messages_gKt, mutator);
                    mutex = this.Messages_gKt.IsEnabledMessage;
                    Function2 function22 = this.ColorUtilsCompanion;
                    Object obj3 = this.IsEnabledMessage;
                    MutatorMutex mutatorMutex3 = this.Messages_gKt;
                    this.ToggleMessageCompanion = mutator;
                    this.FlutterError = mutex;
                    this.IsEnabledMessageCompanion = function22;
                    this.WakelockPlusApi = obj3;
                    this.WakelockPlusApiCompanion = mutatorMutex3;
                    this.ToggleMessage = 1;
                    if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = obj3;
                    function2 = function22;
                    mutatorMutex = mutatorMutex3;
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutatorMutex2 = (MutatorMutex) this.IsEnabledMessageCompanion;
                        mutex2 = (Mutex) this.FlutterError;
                        mutator2 = (MutatorMutex.Mutator) this.ToggleMessageCompanion;
                        try {
                            ResultKt.throwOnFailure(obj);
                            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex2.ColorUtils, mutator2, null);
                            mutex2.ColorUtils(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex2.ColorUtils, mutator2, null);
                            throw th;
                        }
                    }
                    mutatorMutex = (MutatorMutex) this.WakelockPlusApiCompanion;
                    obj2 = this.WakelockPlusApi;
                    Function2 function23 = (Function2) this.IsEnabledMessageCompanion;
                    Mutex mutex3 = (Mutex) this.FlutterError;
                    MutatorMutex.Mutator mutator3 = (MutatorMutex.Mutator) this.ToggleMessageCompanion;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                    function2 = function23;
                    mutator = mutator3;
                }
                this.ToggleMessageCompanion = mutator;
                this.FlutterError = mutex;
                this.IsEnabledMessageCompanion = mutatorMutex;
                this.WakelockPlusApi = null;
                this.WakelockPlusApiCompanion = null;
                this.ToggleMessage = 2;
                Object objInvoke = function2.invoke(obj2, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutatorMutex2 = mutatorMutex;
                mutex2 = mutex;
                obj = objInvoke;
                mutator2 = mutator;
                PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex2.ColorUtils, mutator2, null);
                mutex2.ColorUtils(null);
                return obj;
            } catch (Throwable th3) {
                mutator2 = mutator;
                th = th3;
                mutatorMutex2 = mutatorMutex;
                PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(mutatorMutex2.ColorUtils, mutator2, null);
                throw th;
            }
        } catch (Throwable th4) {
            r1.ColorUtils(null);
            throw th4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj) {
        return ((MutatorMutex$mutateWith$2) create(coroutineScope, (Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MutatorMutex$mutateWith$2 mutatorMutex$mutateWith$2 = new MutatorMutex$mutateWith$2(this.ColorUtils, this.Messages_gKt, this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
        mutatorMutex$mutateWith$2.ToggleMessageCompanion = obj;
        return mutatorMutex$mutateWith$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MutatorMutex$mutateWith$2(MutatePriority mutatePriority, MutatorMutex mutatorMutex, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t, Continuation<? super MutatorMutex$mutateWith$2> continuation) {
        super(2, continuation);
        this.ColorUtils = mutatePriority;
        this.Messages_gKt = mutatorMutex;
        this.ColorUtilsCompanion = function2;
        this.IsEnabledMessage = t;
    }
}
