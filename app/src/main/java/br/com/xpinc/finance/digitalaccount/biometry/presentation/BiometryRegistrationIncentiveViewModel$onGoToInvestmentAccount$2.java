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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {275}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2 extends SuspendLambda implements Function3<FlowCollector<? super BiometryRegistrationIncentiveResult>, Throwable, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;
    int ColorUtils;
    private /* synthetic */ Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtils;
        Object obj2 = null;
        if (i2 != 0) {
            int i3 = ColorUtilsCompanion + 23;
            int i4 = i3 % 128;
            WakelockPlusApi = i4;
            int i5 = i3 % 2;
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = i4 + 33;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                ResultKt.throwOnFailure(obj);
                obj2.hashCode();
                throw null;
            }
            ResultKt.throwOnFailure(obj);
            int i7 = ColorUtilsCompanion + 55;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
        } else {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.FlutterError;
            Throwable th = (Throwable) this.IsEnabledMessage;
            this.FlutterError = null;
            this.ColorUtils = 1;
            if (FlowKt.ColorUtils(flowCollector, BiometryRegistrationIncentiveViewModel.ColorUtils(this.IsEnabledMessageCompanion, th), this) == coroutine_suspended) {
                int i9 = WakelockPlusApi + 39;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 7 / 0;
                }
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    private Object IsEnabledMessageCompanion(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2 biometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2 = new BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2(this.IsEnabledMessageCompanion, continuation);
        biometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2.FlutterError = flowCollector;
        biometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2.IsEnabledMessage = th;
        Object objInvokeSuspend = biometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2.invokeSuspend(Unit.INSTANCE);
        int i2 = ColorUtilsCompanion + 83;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return objInvokeSuspend;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ColorUtilsCompanion = i2 % 128;
        FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector2 = flowCollector;
        Throwable th2 = th;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(flowCollector2, th2, continuation);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(flowCollector2, th2, continuation);
        int i3 = ColorUtilsCompanion + 75;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 77 / 0;
        }
        return objIsEnabledMessageCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2> continuation) {
        super(3, continuation);
        this.IsEnabledMessageCompanion = biometryRegistrationIncentiveViewModel;
    }
}
