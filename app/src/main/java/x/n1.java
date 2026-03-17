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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Device.kt", FlutterError = "br.com.xpinc.xmd.data.repository.extractor.Device$getCdnDataOrNull$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {86}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class n1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super x>, Object> {
    public final /* synthetic */ m1 ColorUtils;
    public int FlutterError;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super x> continuation) {
        return ((n1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            t2 t2Var = this.ColorUtils.ColorUtilsCompanion;
            this.FlutterError = 1;
            obj = t2Var.ColorUtilsCompanion(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n1(this.ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(m1 m1Var, Continuation<? super n1> continuation) {
        super(2, continuation);
        this.ColorUtils = m1Var;
    }
}
