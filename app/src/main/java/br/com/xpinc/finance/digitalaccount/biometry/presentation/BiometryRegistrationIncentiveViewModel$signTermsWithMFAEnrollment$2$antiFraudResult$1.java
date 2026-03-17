package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import com.appsamurai.storyly.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$antiFraudResult$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {243}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$antiFraudResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MFAEnrollmentResult>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    int ColorUtils;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtils;
        if (i2 != 0) {
            int i3 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Object[] objArr = {this.FlutterError};
            int iColorUtils = j.ColorUtils();
            this.ColorUtils = 1;
            obj = RxAwaitKt.ColorUtilsCompanion(((FinanceAntifraudCommand) BiometryRegistrationIncentiveViewModel.ColorUtils(j.ColorUtils(), j.ColorUtils(), objArr, 1790704444, iColorUtils, j.ColorUtils(), -1790704442)).IsEnabledMessageCompanion(), this);
            if (obj == coroutine_suspended) {
                int i5 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 55 / 0;
                }
                return coroutine_suspended;
            }
        }
        return obj;
    }

    private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super MFAEnrollmentResult> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$antiFraudResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super MFAEnrollmentResult> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope, continuation);
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessageCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$antiFraudResult$1 biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$antiFraudResult$1 = new BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$antiFraudResult$1(this.FlutterError, continuation);
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$antiFraudResult$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$antiFraudResult$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2$antiFraudResult$1> continuation) {
        super(2, continuation);
        this.FlutterError = biometryRegistrationIncentiveViewModel;
    }
}
