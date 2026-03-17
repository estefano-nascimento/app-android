package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.antifraud.MFAResultStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onMFAFailed", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {191, 192, 194, 199, 200}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$onMFAFailed"})
final class BiometryRegistrationIncentiveViewModel$onMFAFailed$1 extends ContinuationImpl {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = this.FlutterError;
        if (i3 != 0) {
            BiometryRegistrationIncentiveViewModel.FlutterError(biometryRegistrationIncentiveViewModel, (FlowCollector) null, (MFAResultStatus.FAILED) null, this);
            throw null;
        }
        Object objFlutterError = BiometryRegistrationIncentiveViewModel.FlutterError(biometryRegistrationIncentiveViewModel, (FlowCollector) null, (MFAResultStatus.FAILED) null, this);
        int i4 = ColorUtils + 107;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return objFlutterError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$onMFAFailed$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$onMFAFailed$1> continuation) {
        super(continuation);
        this.FlutterError = biometryRegistrationIncentiveViewModel;
    }
}
