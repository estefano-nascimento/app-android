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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0015\u0010\u0006\u001a\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "", "Lkotlin/ParameterName;", "name", "cause", "it", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {121}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveViewModel$load$2 extends SuspendLambda implements Function3<FlowCollector<? super BiometryRegistrationIncentiveResult>, Throwable, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    /* synthetic */ Object ColorUtils;
    private /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.IsEnabledMessage;
        Object obj2 = null;
        if (i4 != 0) {
            int i5 = ColorUtilsCompanion + 65;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.FlutterError;
            BiometryRegistrationIncentiveViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (Throwable) this.ColorUtils);
            this.FlutterError = null;
            this.IsEnabledMessage = 1;
            if (flowCollector.emit(BiometryRegistrationIncentiveResult.Error.INSTANCE, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i7 = ColorUtilsCompanion + 21;
        WakelockPlusApiCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return unit;
        }
        obj2.hashCode();
        throw null;
    }

    private Object FlutterError(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$load$2 biometryRegistrationIncentiveViewModel$load$2 = new BiometryRegistrationIncentiveViewModel$load$2(this.IsEnabledMessageCompanion, continuation);
        biometryRegistrationIncentiveViewModel$load$2.FlutterError = flowCollector;
        biometryRegistrationIncentiveViewModel$load$2.ColorUtils = th;
        Object objInvokeSuspend = biometryRegistrationIncentiveViewModel$load$2.invokeSuspend(Unit.INSTANCE);
        int i2 = WakelockPlusApiCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        WakelockPlusApiCompanion = i2 % 128;
        FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector2 = flowCollector;
        Throwable th2 = th;
        if (i2 % 2 != 0) {
            return FlutterError(flowCollector2, th2, continuation);
        }
        FlutterError(flowCollector2, th2, continuation);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$load$2(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$load$2> continuation) {
        super(3, continuation);
        this.IsEnabledMessageCompanion = biometryRegistrationIncentiveViewModel;
    }
}
