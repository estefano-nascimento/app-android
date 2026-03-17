package x;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CdnDataUseCase.kt", FlutterError = "br.com.xpinc.xmd.domain.usecase.CdnFetchUseCaseImpl$invoke$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {28}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class b0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ x ColorUtils;
    public final /* synthetic */ d0 FlutterError;
    public int IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            t2 t2Var = this.FlutterError.FlutterError;
            x xVar = this.ColorUtils;
            this.IsEnabledMessageCompanion = 1;
            if (t2Var.IsEnabledMessage(xVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b0(this.FlutterError, this.ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var, x xVar, Continuation<? super b0> continuation) {
        super(2, continuation);
        this.FlutterError = d0Var;
        this.ColorUtils = xVar;
    }
}
