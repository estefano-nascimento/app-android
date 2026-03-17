package br.com.xpinc.finance.digitalaccount.biometry.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getBankActivationTerm", ColorUtilsCompanion = "BiometryRegistrationRequestHandler.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {30}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationRequestHandler$getBankActivationTerm$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    final /* synthetic */ BiometryRegistrationRequestHandler ColorUtils;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        BiometryRegistrationRequestHandler biometryRegistrationRequestHandler = this.ColorUtils;
        if (i3 != 0) {
            biometryRegistrationRequestHandler.IsEnabledMessage(this);
            throw null;
        }
        Object objIsEnabledMessage = biometryRegistrationRequestHandler.IsEnabledMessage(this);
        int i4 = ColorUtilsCompanion + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationRequestHandler$getBankActivationTerm$1(BiometryRegistrationRequestHandler biometryRegistrationRequestHandler, Continuation<? super BiometryRegistrationRequestHandler$getBankActivationTerm$1> continuation) {
        super(continuation);
        this.ColorUtils = biometryRegistrationRequestHandler;
    }
}
