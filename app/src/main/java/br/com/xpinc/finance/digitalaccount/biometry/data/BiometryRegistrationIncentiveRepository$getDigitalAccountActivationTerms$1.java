package br.com.xpinc.finance.digitalaccount.biometry.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getDigitalAccountActivationTerms", ColorUtilsCompanion = "BiometryRegistrationIncentiveRepository.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository", IsEnabledMessage = {}, IsEnabledMessageCompanion = {43}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveRepository$getDigitalAccountActivationTerms$1 extends ContinuationImpl {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    int ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ BiometryRegistrationIncentiveRepository FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        Object objFlutterError = this.FlutterError.FlutterError(this);
        int i4 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveRepository$getDigitalAccountActivationTerms$1(BiometryRegistrationIncentiveRepository biometryRegistrationIncentiveRepository, Continuation<? super BiometryRegistrationIncentiveRepository$getDigitalAccountActivationTerms$1> continuation) {
        super(continuation);
        this.FlutterError = biometryRegistrationIncentiveRepository;
    }
}
