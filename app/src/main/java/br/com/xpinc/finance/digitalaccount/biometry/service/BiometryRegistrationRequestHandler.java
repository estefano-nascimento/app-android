package br.com.xpinc.finance.digitalaccount.biometry.service;

import br.com.xpinc.finance.digitalaccount.biometry.service.model.ActivationRequestWithAntiFraud;
import br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/service/BiometryRegistrationRequestHandler;", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/IBiometryRegistrationRequestHandler;", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/BiometryRegistrationService;", "p0", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/biometry/service/BiometryRegistrationService;)V", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/ActivationRequestWithAntiFraud;", "", "ColorUtils", "(Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/ActivationRequestWithAntiFraud;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/model/BankActivationTermResponse;", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/BiometryRegistrationService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometryRegistrationRequestHandler implements IBiometryRegistrationRequestHandler {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final BiometryRegistrationService ColorUtilsCompanion;

    @Inject
    public BiometryRegistrationRequestHandler(BiometryRegistrationService biometryRegistrationService) {
        Intrinsics.checkNotNullParameter(biometryRegistrationService, "");
        this.ColorUtilsCompanion = biometryRegistrationService;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler
    public final Object ColorUtils(ActivationRequestWithAntiFraud activationRequestWithAntiFraud, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(activationRequestWithAntiFraud, continuation);
        if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return objIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super br.com.xpinc.finance.service.core.model.XPDigitalAccountBody<br.com.xpinc.finance.digitalaccount.biometry.service.model.BankActivationTermResponse>> r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler.FlutterError
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            boolean r1 = r12 instanceof br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler$getBankActivationTerm$1
            r4 = 72
            int r4 = r4 / r2
            if (r1 == 0) goto L2d
            goto L1d
        L18:
            boolean r1 = r12 instanceof br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler$getBankActivationTerm$1
            if (r1 == r3) goto L1d
            goto L2d
        L1d:
            r1 = r12
            br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler$getBankActivationTerm$1 r1 = (br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler$getBankActivationTerm$1) r1
            int r4 = r1.IsEnabledMessage
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L2d
            int r12 = r1.IsEnabledMessage
            int r12 = r12 + r5
            r1.IsEnabledMessage = r12
            goto L32
        L2d:
            br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler$getBankActivationTerm$1 r1 = new br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler$getBankActivationTerm$1
            r1.<init>(r11, r12)
        L32:
            java.lang.Object r12 = r1.IsEnabledMessageCompanion
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r1.IsEnabledMessage
            if (r5 == 0) goto L64
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler.ColorUtils
            int r4 = r1 + 77
            int r6 = r4 % 128
            br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler.FlutterError = r6
            int r4 = r4 % r0
            if (r5 != r3) goto L5c
            int r1 = r1 + 111
            int r4 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler.FlutterError = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L54
            kotlin.ResultKt.throwOnFailure(r12)
            goto L72
        L54:
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = 0
            r12.hashCode()
            throw r12
        L5c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L64:
            kotlin.ResultKt.throwOnFailure(r12)
            br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationService r12 = r11.ColorUtilsCompanion
            r1.IsEnabledMessage = r3
            java.lang.Object r12 = r12.ColorUtils(r1)
            if (r12 != r4) goto L72
            return r4
        L72:
            br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse r12 = (br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse) r12
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r4[r2] = r12
            int r7 = com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage()
            int r8 = com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage()
            int r6 = com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage()
            int r9 = com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage()
            r10 = -965167081(0xffffffffc678b817, float:-15918.022)
            r5 = 965167081(0x398747e9, float:2.5802784E-4)
            java.lang.Object r12 = br.com.xpinc.finance.service.core.mapper.XPFinanceBodyExtKt.ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            br.com.xpinc.finance.service.core.model.XPDigitalAccountBody r12 = (br.com.xpinc.finance.service.core.model.XPDigitalAccountBody) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler
    public final Object IsEnabledMessageCompanion(String str, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(str, continuation);
        if (objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            int i4 = ColorUtils + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return objIsEnabledMessageCompanion;
        }
        Unit unit = Unit.INSTANCE;
        int i6 = ColorUtils + 73;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler
    public final Object ColorUtilsCompanion(Continuation<? super FinanceNavigationResponse> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(continuation);
            throw null;
        }
        Object objIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(continuation);
        int i3 = FlutterError + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return objIsEnabledMessageCompanion;
    }
}
