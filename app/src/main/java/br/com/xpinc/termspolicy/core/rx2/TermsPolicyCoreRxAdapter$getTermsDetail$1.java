package br.com.xpinc.termspolicy.core.rx2;

import br.com.xpinc.termspolicy.core.data.model.TermsDetail;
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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TermsPolicyCoreRxAdapter.kt", FlutterError = "br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$getTermsDetail$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {36}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TermsPolicyCoreRxAdapter$getTermsDetail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TermsDetail>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    final /* synthetic */ TermsPolicyCoreRxAdapter ColorUtils;
    final /* synthetic */ int IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            this.IsEnabledMessageCompanion = 1;
            obj = TermsPolicyCoreRxAdapter.IsEnabledMessageCompanion(this.ColorUtils).IsEnabledMessage(this.IsEnabledMessage, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = FlutterError + 69;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    private Object FlutterError(CoroutineScope coroutineScope, Continuation<? super TermsDetail> continuation) {
        Object objInvokeSuspend;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyCoreRxAdapter$getTermsDetail$1 termsPolicyCoreRxAdapter$getTermsDetail$1 = (TermsPolicyCoreRxAdapter$getTermsDetail$1) create(coroutineScope, continuation);
        if (i3 == 0) {
            objInvokeSuspend = termsPolicyCoreRxAdapter$getTermsDetail$1.invokeSuspend(Unit.INSTANCE);
            int i4 = 54 / 0;
        } else {
            objInvokeSuspend = termsPolicyCoreRxAdapter$getTermsDetail$1.invokeSuspend(Unit.INSTANCE);
        }
        int i5 = FlutterError + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super TermsDetail> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(coroutineScope, continuation);
        int i4 = FlutterError + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
        return objFlutterError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        TermsPolicyCoreRxAdapter$getTermsDetail$1 termsPolicyCoreRxAdapter$getTermsDetail$1 = new TermsPolicyCoreRxAdapter$getTermsDetail$1(this.ColorUtils, this.IsEnabledMessage, continuation);
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return termsPolicyCoreRxAdapter$getTermsDetail$1;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TermsPolicyCoreRxAdapter$getTermsDetail$1(TermsPolicyCoreRxAdapter termsPolicyCoreRxAdapter, int i, Continuation<? super TermsPolicyCoreRxAdapter$getTermsDetail$1> continuation) {
        super(2, continuation);
        this.ColorUtils = termsPolicyCoreRxAdapter;
        this.IsEnabledMessage = i;
    }
}
