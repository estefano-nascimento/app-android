package br.com.xpinc.finance.digitalaccount.biometry.data;

import br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler;
import br.com.xpinc.finance.digitalaccount.biometry.service.model.ActivationRequestWithAntiFraud;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tH\u0096@¢\u0006\u0004\b\r\u0010\bJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/data/BiometryRegistrationIncentiveRepository;", "Lbr/com/xpinc/finance/digitalaccount/biometry/data/IBiometryRegistrationIncentiveRepository;", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/IBiometryRegistrationRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/biometry/service/IBiometryRegistrationRequestHandler;)V", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "p1", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/IBiometryRegistrationRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometryRegistrationIncentiveRepository implements IBiometryRegistrationIncentiveRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final IBiometryRegistrationRequestHandler ColorUtilsCompanion;

    @Inject
    public BiometryRegistrationIncentiveRepository(IBiometryRegistrationRequestHandler iBiometryRegistrationRequestHandler) {
        Intrinsics.checkNotNullParameter(iBiometryRegistrationRequestHandler, "");
        this.ColorUtilsCompanion = iBiometryRegistrationRequestHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0030  */
    @Override // br.com.xpinc.finance.digitalaccount.biometry.data.IBiometryRegistrationIncentiveRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountNavigation> r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage = r2
            int r1 = r1 % r0
            boolean r1 = r6 instanceof br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountNavigation$1
            if (r1 == 0) goto L30
            int r2 = r2 + 91
            int r1 = r2 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils = r1
            int r2 = r2 % r0
            r1 = r6
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountNavigation$1 r1 = (br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountNavigation$1) r1
            int r2 = r1.ColorUtilsCompanion
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L30
            int r6 = r1.ColorUtilsCompanion
            int r6 = r6 + r3
            r1.ColorUtilsCompanion = r6
            int r6 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils
            int r6 = r6 + 75
            int r2 = r6 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage = r2
            int r6 = r6 % r0
            goto L35
        L30:
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountNavigation$1 r1 = new br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountNavigation$1
            r1.<init>(r5, r6)
        L35:
            java.lang.Object r6 = r1.ColorUtils
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.ColorUtilsCompanion
            r4 = 1
            if (r3 == 0) goto L57
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r3 != r4) goto L4f
            kotlin.ResultKt.throwOnFailure(r6)
            goto L65
        L4f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L57:
            kotlin.ResultKt.throwOnFailure(r6)
            br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler r6 = r5.ColorUtilsCompanion
            r1.ColorUtilsCompanion = r4
            java.lang.Object r6 = r6.ColorUtilsCompanion(r1)
            if (r6 != r2) goto L65
            return r2
        L65:
            br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse r6 = (br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse) r6
            br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountNavigation r6 = r6.getDigitalAccountNavigation()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    @Override // br.com.xpinc.finance.digitalaccount.biometry.data.IBiometryRegistrationIncentiveRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(java.lang.String r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage = r2
            int r1 = r1 % r0
            boolean r1 = r8 instanceof br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$signTerm$1
            if (r1 == 0) goto L20
            r1 = r8
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$signTerm$1 r1 = (br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$signTerm$1) r1
            int r2 = r1.IsEnabledMessage
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L20
            int r8 = r1.IsEnabledMessage
            int r8 = r8 + r3
            r1.IsEnabledMessage = r8
            goto L25
        L20:
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$signTerm$1 r1 = new br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$signTerm$1
            r1.<init>(r6, r8)
        L25:
            java.lang.Object r8 = r1.IsEnabledMessageCompanion
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.IsEnabledMessage
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L3f
            if (r3 != r5) goto L37
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L62
            goto L61
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r7 == 0) goto L62
            int r8 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage
            int r8 = r8 + 65
            int r3 = r8 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils = r3
            int r8 = r8 % r0
            br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler r8 = r6.ColorUtilsCompanion     // Catch: java.lang.Exception -> L62
            r1.IsEnabledMessage = r5     // Catch: java.lang.Exception -> L62
            java.lang.Object r7 = r8.IsEnabledMessageCompanion(r7, r1)     // Catch: java.lang.Exception -> L62
            if (r7 != r2) goto L61
            int r7 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils
            int r7 = r7 + 15
            int r8 = r7 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage = r8
            int r7 = r7 % r0
            return r2
        L61:
            r4 = r5
        L62:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtilsCompanion(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    @Override // br.com.xpinc.finance.digitalaccount.biometry.data.IBiometryRegistrationIncentiveRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r6 instanceof br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountActivationTerms$1
            if (r1 == 0) goto L32
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage = r2
            int r1 = r1 % r0
            r1 = r6
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountActivationTerms$1 r1 = (br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountActivationTerms$1) r1
            int r2 = r1.ColorUtils
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L32
            int r6 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage
            int r6 = r6 + 5
            int r2 = r6 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils = r2
            int r6 = r6 % r0
            int r6 = r1.ColorUtils
            int r6 = r6 + r3
            r1.ColorUtils = r6
            int r6 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils
            int r6 = r6 + 15
        L2c:
            int r2 = r6 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage = r2
            int r6 = r6 % r0
            goto L3c
        L32:
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountActivationTerms$1 r1 = new br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository$getDigitalAccountActivationTerms$1
            r1.<init>(r5, r6)
            int r6 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils
            int r6 = r6 + 7
            goto L2c
        L3c:
            java.lang.Object r6 = r1.ColorUtilsCompanion
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.ColorUtils
            r4 = 1
            if (r3 == 0) goto L5e
            if (r3 != r4) goto L56
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.IsEnabledMessage
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.ColorUtils = r2
            int r1 = r1 % r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6c
        L56:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L5e:
            kotlin.ResultKt.throwOnFailure(r6)
            br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler r6 = r5.ColorUtilsCompanion
            r1.ColorUtils = r4
            java.lang.Object r6 = r6.IsEnabledMessage(r1)
            if (r6 != r2) goto L6c
            return r2
        L6c:
            br.com.xpinc.finance.service.core.model.XPDigitalAccountBody r6 = (br.com.xpinc.finance.service.core.model.XPDigitalAccountBody) r6
            java.lang.Object r6 = r6.getResult()
            br.com.xpinc.finance.digitalaccount.biometry.service.model.BankActivationTermResponse r6 = (br.com.xpinc.finance.digitalaccount.biometry.service.model.BankActivationTermResponse) r6
            java.lang.String r6 = r6.getContent()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository.FlutterError(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.data.IBiometryRegistrationIncentiveRepository
    public final Object IsEnabledMessage(String str, String str2, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        Object objColorUtils = this.ColorUtilsCompanion.ColorUtils(new ActivationRequestWithAntiFraud(str, str2), continuation);
        if (objColorUtils != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            Unit unit = Unit.INSTANCE;
            int i2 = ColorUtils + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return unit;
        }
        int i4 = IsEnabledMessage + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
