package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onAntiFraudAnalysisReceived", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {224, 225, 228, 231}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "$this$onAntiFraudAnalysisReceived"})
final class BiometryRegistrationIncentiveViewModel$onAntiFraudAnalysisReceived$1 extends ContinuationImpl {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = this.ColorUtils;
        if (i3 != 0) {
            BiometryRegistrationIncentiveViewModel.IsEnabledMessage(biometryRegistrationIncentiveViewModel, this);
            throw null;
        }
        Object objIsEnabledMessage = BiometryRegistrationIncentiveViewModel.IsEnabledMessage(biometryRegistrationIncentiveViewModel, this);
        int i4 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return objIsEnabledMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$onAntiFraudAnalysisReceived$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$onAntiFraudAnalysisReceived$1> continuation) {
        super(continuation);
        this.ColorUtils = biometryRegistrationIncentiveViewModel;
    }
}
