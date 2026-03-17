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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TermsPolicyCoreRxAdapter.kt", FlutterError = "br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$getTerms$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {26}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TermsPolicyCoreRxAdapter$getTerms$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Terms>>, Object> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ TermsPolicyCoreRxAdapter ColorUtils;
    int ColorUtilsCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtilsCompanion;
        if (i2 != 0) {
            int i3 = FlutterError + 123;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0 ? i2 != 1 : i2 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i4 = FlutterError + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion = 1;
            obj = TermsPolicyCoreRxAdapter.IsEnabledMessageCompanion(this.ColorUtils).FlutterError(this);
            if (obj == coroutine_suspended) {
                int i6 = IsEnabledMessageCompanion + 9;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 23 / 0;
                }
                return coroutine_suspended;
            }
        }
        return obj;
    }

    private Object ColorUtilsCompanion(CoroutineScope coroutineScope, Continuation<? super List<Terms>> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyCoreRxAdapter$getTerms$1 termsPolicyCoreRxAdapter$getTerms$1 = (TermsPolicyCoreRxAdapter$getTerms$1) create(coroutineScope, continuation);
        if (i3 != 0) {
            return termsPolicyCoreRxAdapter$getTerms$1.invokeSuspend(Unit.INSTANCE);
        }
        termsPolicyCoreRxAdapter$getTerms$1.invokeSuspend(Unit.INSTANCE);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Terms>> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super List<? extends Terms>> continuation2 = continuation;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(coroutineScope2, continuation2);
        }
        ColorUtilsCompanion(coroutineScope2, continuation2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        TermsPolicyCoreRxAdapter$getTerms$1 termsPolicyCoreRxAdapter$getTerms$1 = new TermsPolicyCoreRxAdapter$getTerms$1(this.ColorUtils, continuation);
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return termsPolicyCoreRxAdapter$getTerms$1;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TermsPolicyCoreRxAdapter$getTerms$1(TermsPolicyCoreRxAdapter termsPolicyCoreRxAdapter, Continuation<? super TermsPolicyCoreRxAdapter$getTerms$1> continuation) {
        super(2, continuation);
        this.ColorUtils = termsPolicyCoreRxAdapter;
    }
}
