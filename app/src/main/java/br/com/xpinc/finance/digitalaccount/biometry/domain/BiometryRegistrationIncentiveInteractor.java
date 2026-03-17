package br.com.xpinc.finance.digitalaccount.biometry.domain;

import br.com.xpinc.finance.digitalaccount.biometry.data.IBiometryRegistrationIncentiveRepository;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountNavigation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ \u0010\f\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationIncentiveInteractor;", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveInteractor;", "Lbr/com/xpinc/finance/digitalaccount/biometry/data/IBiometryRegistrationIncentiveRepository;", "p0", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/biometry/data/IBiometryRegistrationIncentiveRepository;)V", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountNavigation;", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "FlutterError", "", "IsEnabledMessage", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p1", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtils", "Lbr/com/xpinc/finance/digitalaccount/biometry/data/IBiometryRegistrationIncentiveRepository;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometryRegistrationIncentiveInteractor implements IBiometryRegistrationIncentiveInteractor {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IBiometryRegistrationIncentiveRepository ColorUtilsCompanion;

    @Inject
    public BiometryRegistrationIncentiveInteractor(IBiometryRegistrationIncentiveRepository iBiometryRegistrationIncentiveRepository) {
        Intrinsics.checkNotNullParameter(iBiometryRegistrationIncentiveRepository, "");
        this.ColorUtilsCompanion = iBiometryRegistrationIncentiveRepository;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveInteractor
    public final Object IsEnabledMessageCompanion(Continuation<? super DigitalAccountNavigation> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion.IsEnabledMessageCompanion(continuation);
        }
        int i3 = 64 / 0;
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion(continuation);
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveInteractor
    public final Object FlutterError(Continuation<? super String> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion.FlutterError(continuation);
        }
        int i3 = 53 / 0;
        return this.ColorUtilsCompanion.FlutterError(continuation);
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveInteractor
    public final Object IsEnabledMessage(String str, Continuation<? super Boolean> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(str, continuation);
        int i4 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveInteractor
    public final Object IsEnabledMessage(String str, String str2, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        Object objIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(str, str2, continuation);
        if (objIsEnabledMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            int i2 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 14 / 0;
            }
            return objIsEnabledMessage;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
