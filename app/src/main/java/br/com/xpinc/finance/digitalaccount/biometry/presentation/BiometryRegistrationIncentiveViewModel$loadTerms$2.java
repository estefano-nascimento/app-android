package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0015\u0010\u0006\u001a\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "", "Lkotlin/ParameterName;", "name", "cause", "it", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {264}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveViewModel$loadTerms$2 extends SuspendLambda implements Function3<FlowCollector<? super BiometryRegistrationIncentiveResult>, Throwable, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel FlutterError;
    int IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        Messages_gKt = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            obj2.hashCode();
            throw null;
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.IsEnabledMessage;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.IsEnabledMessageCompanion;
            Throwable th = (Throwable) this.ColorUtils;
            this.IsEnabledMessageCompanion = null;
            this.IsEnabledMessage = 1;
            if (FlowKt.ColorUtils(flowCollector, BiometryRegistrationIncentiveViewModel.ColorUtils(this.FlutterError, th), this) == coroutine_suspended) {
                int i4 = ColorUtilsCompanion + 19;
                Messages_gKt = i4 % 128;
                if (i4 % 2 != 0) {
                    return coroutine_suspended;
                }
                throw null;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = Messages_gKt + 67;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                ResultKt.throwOnFailure(obj);
                throw null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    private Object ColorUtils(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$loadTerms$2 biometryRegistrationIncentiveViewModel$loadTerms$2 = new BiometryRegistrationIncentiveViewModel$loadTerms$2(this.FlutterError, continuation);
        biometryRegistrationIncentiveViewModel$loadTerms$2.IsEnabledMessageCompanion = flowCollector;
        biometryRegistrationIncentiveViewModel$loadTerms$2.ColorUtils = th;
        Object objInvokeSuspend = biometryRegistrationIncentiveViewModel$loadTerms$2.invokeSuspend(Unit.INSTANCE);
        int i2 = Messages_gKt + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(flowCollector, th, continuation);
        int i4 = Messages_gKt + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtils;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$loadTerms$2(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$loadTerms$2> continuation) {
        super(3, continuation);
        this.FlutterError = biometryRegistrationIncentiveViewModel;
    }
}
