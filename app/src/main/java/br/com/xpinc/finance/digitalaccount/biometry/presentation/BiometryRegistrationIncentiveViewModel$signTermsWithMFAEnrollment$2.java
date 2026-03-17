package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.antifraud.MFAEnrollmentResult;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2", IsEnabledMessage = {0, 0, 1}, IsEnabledMessageCompanion = {245, 246, 246}, ToggleMessage = {"L$0", "L$1", "L$0"}, ToggleMessageCompanion = {"isTermsSigned", "antiFraudResult", "antiFraudResult"})
final class BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Boolean, ? extends MFAEnrollmentResult>>, Object> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    Object ColorUtils;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel ColorUtilsCompanion;
    final /* synthetic */ String FlutterError;
    private /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private Object ColorUtilsCompanion(CoroutineScope coroutineScope, Continuation<? super Pair<Boolean, MFAEnrollmentResult>> continuation) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Boolean, ? extends MFAEnrollmentResult>> continuation) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(coroutineScope, continuation);
        int i4 = ToggleMessageCompanion + 83;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2 biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2 = new BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2(this.ColorUtilsCompanion, this.FlutterError, continuation);
        biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2.IsEnabledMessage = obj;
        BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2 biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$22 = biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, String str, Continuation<? super BiometryRegistrationIncentiveViewModel$signTermsWithMFAEnrollment$2> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = biometryRegistrationIncentiveViewModel;
        this.FlutterError = str;
    }
}
