package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveCommand;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {269}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1 extends SuspendLambda implements Function2<FlowCollector<? super BiometryRegistrationIncentiveResult>, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel ColorUtilsCompanion;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessage;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.IsEnabledMessage = 1;
            if (this.ColorUtilsCompanion.FlutterError().emit(new BiometryRegistrationIncentiveCommand.NavigateByDeeplink(BiometryRegistrationIncentiveViewModel.ToggleMessageCompanion(this.ColorUtilsCompanion).WakelockPlusApi().ColorUtils()), this) == coroutine_suspended) {
                int i3 = ColorUtils + 3;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return coroutine_suspended;
                }
                throw null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i4 = ColorUtils + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private Object ColorUtilsCompanion(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(flowCollector, continuation);
        int i4 = FlutterError + 101;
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
        BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1 biometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1 = new BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1(this.ColorUtilsCompanion, continuation);
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return biometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = biometryRegistrationIncentiveViewModel;
    }
}
