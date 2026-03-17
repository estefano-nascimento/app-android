package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "signTermsWithMFAEnrollment", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel", IsEnabledMessage = {0, 1, 1}, IsEnabledMessageCompanion = {237, 238}, ToggleMessage = {"L$0", "L$0", "L$1"}, ToggleMessageCompanion = {"this", "this", "termId"})
final class BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$1 extends ContinuationImpl {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        Object objColorUtilsCompanion = BiometryRegistrationIncentiveViewModel.ColorUtilsCompanion(this.IsEnabledMessage, this);
        int i4 = WakelockPlusApiCompanion + 27;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = biometryRegistrationIncentiveViewModel;
    }
}
