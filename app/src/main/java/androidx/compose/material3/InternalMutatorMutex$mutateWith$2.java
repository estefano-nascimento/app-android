package androidx.compose.material3;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.material3.InternalMutatorMutex;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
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
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/CoroutineScope;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "InternalMutatorMutex.kt", FlutterError = "androidx.compose.material3.InternalMutatorMutex$mutateWith$2", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {177, TsExtractor.TS_STREAM_TYPE_DTS}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1"}, ToggleMessageCompanion = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"})
final class InternalMutatorMutex$mutateWith$2<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
    final /* synthetic */ MutatePriority ColorUtils;
    final /* synthetic */ Function2<T, Continuation<? super R>, Object> ColorUtilsCompanion;
    final /* synthetic */ T FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    Object Messages_gKt;
    Object ToggleMessage;
    private /* synthetic */ Object ToggleMessageCompanion;
    int WakelockPlusApi;
    final /* synthetic */ InternalMutatorMutex WakelockPlusApiCompanion;

    /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InternalMutatorMutex.Mutator mutator;
        Mutex mutex;
        Object obj2;
        Function2 function2;
        InternalMutatorMutex internalMutatorMutex;
        InternalMutatorMutex.Mutator mutator2;
        Throwable th;
        InternalMutatorMutex internalMutatorMutex2;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.WakelockPlusApi;
        try {
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.ToggleMessageCompanion;
                    MutatePriority mutatePriority = this.ColorUtils;
                    CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(Job.FlutterError);
                    Intrinsics.checkNotNull(element);
                    mutator = new InternalMutatorMutex.Mutator(mutatePriority, (Job) element);
                    InternalMutatorMutex.ColorUtils(this.WakelockPlusApiCompanion, mutator);
                    mutex = this.WakelockPlusApiCompanion.FlutterError;
                    Function2 function22 = this.ColorUtilsCompanion;
                    Object obj3 = this.FlutterError;
                    InternalMutatorMutex internalMutatorMutex3 = this.WakelockPlusApiCompanion;
                    this.ToggleMessageCompanion = mutator;
                    this.IsEnabledMessageCompanion = mutex;
                    this.IsEnabledMessage = function22;
                    this.ToggleMessage = obj3;
                    this.Messages_gKt = internalMutatorMutex3;
                    this.WakelockPlusApi = 1;
                    if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = obj3;
                    function2 = function22;
                    internalMutatorMutex = internalMutatorMutex3;
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        internalMutatorMutex2 = (InternalMutatorMutex) this.IsEnabledMessage;
                        mutex2 = (Mutex) this.IsEnabledMessageCompanion;
                        mutator2 = (InternalMutatorMutex.Mutator) this.ToggleMessageCompanion;
                        try {
                            ResultKt.throwOnFailure(obj);
                            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(internalMutatorMutex2.IsEnabledMessage, mutator2, null);
                            mutex2.ColorUtils(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(internalMutatorMutex2.IsEnabledMessage, mutator2, null);
                            throw th;
                        }
                    }
                    internalMutatorMutex = (InternalMutatorMutex) this.Messages_gKt;
                    obj2 = this.ToggleMessage;
                    Function2 function23 = (Function2) this.IsEnabledMessage;
                    Mutex mutex3 = (Mutex) this.IsEnabledMessageCompanion;
                    InternalMutatorMutex.Mutator mutator3 = (InternalMutatorMutex.Mutator) this.ToggleMessageCompanion;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                    function2 = function23;
                    mutator = mutator3;
                }
                this.ToggleMessageCompanion = mutator;
                this.IsEnabledMessageCompanion = mutex;
                this.IsEnabledMessage = internalMutatorMutex;
                this.ToggleMessage = null;
                this.Messages_gKt = null;
                this.WakelockPlusApi = 2;
                Object objInvoke = function2.invoke(obj2, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                internalMutatorMutex2 = internalMutatorMutex;
                mutex2 = mutex;
                obj = objInvoke;
                mutator2 = mutator;
                PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(internalMutatorMutex2.IsEnabledMessage, mutator2, null);
                mutex2.ColorUtils(null);
                return obj;
            } catch (Throwable th3) {
                mutator2 = mutator;
                th = th3;
                internalMutatorMutex2 = internalMutatorMutex;
                PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(internalMutatorMutex2.IsEnabledMessage, mutator2, null);
                throw th;
            }
        } catch (Throwable th4) {
            r1.ColorUtils(null);
            throw th4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj) {
        return ((InternalMutatorMutex$mutateWith$2) create(coroutineScope, (Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InternalMutatorMutex$mutateWith$2 internalMutatorMutex$mutateWith$2 = new InternalMutatorMutex$mutateWith$2(this.ColorUtils, this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, this.FlutterError, continuation);
        internalMutatorMutex$mutateWith$2.ToggleMessageCompanion = obj;
        return internalMutatorMutex$mutateWith$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    private InternalMutatorMutex$mutateWith$2(MutatePriority mutatePriority, InternalMutatorMutex internalMutatorMutex, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t, Continuation<? super InternalMutatorMutex$mutateWith$2> continuation) {
        super(2, continuation);
        this.ColorUtils = mutatePriority;
        this.WakelockPlusApiCompanion = internalMutatorMutex;
        this.ColorUtilsCompanion = function2;
        this.FlutterError = t;
    }
}
