package br.com.xpinc.finance.digitalaccount.biometry.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "signTerm", ColorUtilsCompanion = "BiometryRegistrationIncentiveRepository.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository", IsEnabledMessage = {}, IsEnabledMessageCompanion = {34}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveRepository$signTerm$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    final /* synthetic */ BiometryRegistrationIncentiveRepository ColorUtils;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        BiometryRegistrationIncentiveRepository biometryRegistrationIncentiveRepository = this.ColorUtils;
        if (i3 == 0) {
            objColorUtilsCompanion = biometryRegistrationIncentiveRepository.ColorUtilsCompanion(null, this);
            int i4 = 60 / 0;
        } else {
            objColorUtilsCompanion = biometryRegistrationIncentiveRepository.ColorUtilsCompanion(null, this);
        }
        int i5 = FlutterError + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return objColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveRepository$signTerm$1(BiometryRegistrationIncentiveRepository biometryRegistrationIncentiveRepository, Continuation<? super BiometryRegistrationIncentiveRepository$signTerm$1> continuation) {
        super(continuation);
        this.ColorUtils = biometryRegistrationIncentiveRepository;
    }
}
