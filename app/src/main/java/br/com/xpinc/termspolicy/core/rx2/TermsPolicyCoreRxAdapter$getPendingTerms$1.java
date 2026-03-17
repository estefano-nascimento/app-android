package br.com.xpinc.termspolicy.core.rx2;

import br.com.xpinc.termspolicy.core.data.model.Terms;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lbr/com/xpinc/termspolicy/core/data/model/Terms;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TermsPolicyCoreRxAdapter.kt", FlutterError = "br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$getPendingTerms$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {31}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TermsPolicyCoreRxAdapter$getPendingTerms$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Terms>>, Object> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    int ColorUtilsCompanion;
    final /* synthetic */ TermsPolicyCoreRxAdapter IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.ColorUtilsCompanion;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion = 1;
            obj = TermsPolicyCoreRxAdapter.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion).ColorUtils(this);
            if (obj == coroutine_suspended) {
                int i4 = FlutterError + 41;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    private Object ColorUtilsCompanion(CoroutineScope coroutineScope, Continuation<? super List<Terms>> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        TermsPolicyCoreRxAdapter$getPendingTerms$1 termsPolicyCoreRxAdapter$getPendingTerms$1 = (TermsPolicyCoreRxAdapter$getPendingTerms$1) create(coroutineScope, continuation);
        if (i3 != 0) {
            termsPolicyCoreRxAdapter$getPendingTerms$1.invokeSuspend(Unit.INSTANCE);
            throw null;
        }
        Object objInvokeSuspend = termsPolicyCoreRxAdapter$getPendingTerms$1.invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtils + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return objInvokeSuspend;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Terms>> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(coroutineScope, continuation);
        int i4 = FlutterError + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        TermsPolicyCoreRxAdapter$getPendingTerms$1 termsPolicyCoreRxAdapter$getPendingTerms$1 = new TermsPolicyCoreRxAdapter$getPendingTerms$1(this.IsEnabledMessageCompanion, continuation);
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return termsPolicyCoreRxAdapter$getPendingTerms$1;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TermsPolicyCoreRxAdapter$getPendingTerms$1(TermsPolicyCoreRxAdapter termsPolicyCoreRxAdapter, Continuation<? super TermsPolicyCoreRxAdapter$getPendingTerms$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = termsPolicyCoreRxAdapter;
    }
}
