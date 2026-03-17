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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$register$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {181}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveViewModel$register$2 extends SuspendLambda implements Function3<FlowCollector<? super BiometryRegistrationIncentiveResult>, Throwable, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel ColorUtils;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessage;
        if (i2 != 0) {
            int i3 = ColorUtilsCompanion + 53;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.IsEnabledMessageCompanion;
            Throwable th = (Throwable) this.FlutterError;
            this.IsEnabledMessageCompanion = null;
            this.IsEnabledMessage = 1;
            if (FlowKt.ColorUtils(flowCollector, BiometryRegistrationIncentiveViewModel.ColorUtils(this.ColorUtils, th), this) == coroutine_suspended) {
                int i5 = Messages_gKt;
                int i6 = i5 + 67;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                int i8 = i5 + 23;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    private Object IsEnabledMessage(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$register$2 biometryRegistrationIncentiveViewModel$register$2 = new BiometryRegistrationIncentiveViewModel$register$2(this.ColorUtils, continuation);
        biometryRegistrationIncentiveViewModel$register$2.IsEnabledMessageCompanion = flowCollector;
        biometryRegistrationIncentiveViewModel$register$2.FlutterError = th;
        Object objInvokeSuspend = biometryRegistrationIncentiveViewModel$register$2.invokeSuspend(Unit.INSTANCE);
        int i2 = ColorUtilsCompanion + 67;
        Messages_gKt = i2 % 128;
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
        int i2 = Messages_gKt + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = IsEnabledMessage(flowCollector, th, continuation);
        int i4 = ColorUtilsCompanion + 75;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
        return objIsEnabledMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$register$2(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$register$2> continuation) {
        super(3, continuation);
        this.ColorUtils = biometryRegistrationIncentiveViewModel;
    }
}
