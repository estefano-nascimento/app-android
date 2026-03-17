package br.com.xpinc.finance.digitalaccount.biometry.domain;

import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.antifraud.MFAResultStatus;
import br.com.xpinc.finance.logger.model.FinanceEventFirestore;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0011J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\r\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationIncentiveLogFactory;", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveLogFactory;", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", "", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "p1", "p2", "ColorUtils", "(ZLbr/com/xpinc/antifraud/MFAEnrollmentResult;Z)Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", "ColorUtilsCompanion", "(Z)Ljava/lang/String;", "(Ljava/lang/String;)Ljava/lang/String;", "Lbr/com/xpinc/antifraud/MFAResultStatus;", "(Lbr/com/xpinc/antifraud/MFAResultStatus;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometryRegistrationIncentiveLogFactory implements IBiometryRegistrationIncentiveLogFactory {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Inject
    public BiometryRegistrationIncentiveLogFactory() {
    }

    private static final String FlutterError(boolean z, BiometryRegistrationIncentiveLogFactory biometryRegistrationIncentiveLogFactory, MFAEnrollmentResult mFAEnrollmentResult, boolean z2) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(biometryRegistrationIncentiveLogFactory, "");
        Intrinsics.checkNotNullParameter(mFAEnrollmentResult, "");
        if (!z) {
            String strColorUtils = ColorUtils(mFAEnrollmentResult.getStatus());
            String strColorUtilsCompanion = ColorUtilsCompanion(z2);
            StringBuilder sb = new StringBuilder("Not signed term ID. MFAEnrollmentResult: ");
            sb.append(strColorUtils);
            sb.append(" and TID ");
            sb.append(strColorUtilsCompanion);
            return sb.toString();
        }
        String strColorUtils2 = ColorUtils(mFAEnrollmentResult.getStatus());
        StringBuilder sb2 = new StringBuilder("Signed term ID. MFAEnrollmentResult: ");
        sb2.append(strColorUtils2);
        String string = sb2.toString();
        int i4 = FlutterError + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        int i5 = 4 % 5;
        return string;
    }

    private static String ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (p0) {
            int i6 = i4 + 101;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return "was null.";
        }
        if (!(!p0)) {
            throw new NoWhenBranchMatchedException();
        }
        int i8 = i2 + 3;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 44 / 0;
        }
        int i10 = i2 + 75;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return "was not null.";
    }

    private static String ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (p0 == null) {
            int i4 = i2 + 51;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return "";
        }
        StringBuilder sb = new StringBuilder(" The cause was: ");
        sb.append(p0);
        String string = sb.toString();
        int i6 = ColorUtils + 99;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return string;
    }

    private static String ColorUtils(MFAResultStatus p0) {
        int i = 2 % 2;
        if (!Intrinsics.areEqual(p0, MFAResultStatus.SUCCESS.INSTANCE)) {
            if (!(p0 instanceof MFAResultStatus.FAILED)) {
                throw new NoWhenBranchMatchedException();
            }
            String strName = ((MFAResultStatus.FAILED) p0).getFailStatus().name();
            StringBuilder sb = new StringBuilder("FAILED - ");
            sb.append(strName);
            return sb.toString();
        }
        int i2 = FlutterError;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return "SUCCESS";
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveLogFactory
    public final FinanceEventFirestore IsEnabledMessage(String p0) {
        int i = 2 % 2;
        FinanceEventFirestore.Companion companion = FinanceEventFirestore.INSTANCE;
        FinanceEventFirestore.Builder builder = new FinanceEventFirestore.Builder();
        builder.setAction("overturn");
        String strColorUtilsCompanion = ColorUtilsCompanion(p0);
        StringBuilder sb = new StringBuilder("registerMFA error. Probably Command returned an error.");
        sb.append(strColorUtilsCompanion);
        builder.setDetail(sb.toString());
        builder.setError(Boolean.TRUE);
        FinanceEventFirestore financeEventFirestoreBuild = builder.build();
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return financeEventFirestoreBuild;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveLogFactory
    public final FinanceEventFirestore ColorUtils(final boolean p0, final MFAEnrollmentResult p1, final boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        FinanceEventFirestore.Companion companion = FinanceEventFirestore.INSTANCE;
        FinanceEventFirestore.Builder builder = new FinanceEventFirestore.Builder();
        builder.setAction("overturn");
        builder.detail(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationIncentiveLogFactory$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int Messages_gKt = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = Messages_gKt + 79;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String strColorUtils = BiometryRegistrationIncentiveLogFactory.ColorUtils(p0, this, p1, p2);
                int i5 = ColorUtils + 83;
                Messages_gKt = i5 % 128;
                if (i5 % 2 != 0) {
                    return strColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        builder.setError(Boolean.valueOf(!p0));
        FinanceEventFirestore financeEventFirestoreBuild = builder.build();
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 47 / 0;
        }
        return financeEventFirestoreBuild;
    }

    public static /* synthetic */ String ColorUtils(boolean z, BiometryRegistrationIncentiveLogFactory biometryRegistrationIncentiveLogFactory, MFAEnrollmentResult mFAEnrollmentResult, boolean z2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(z, biometryRegistrationIncentiveLogFactory, mFAEnrollmentResult, z2);
        int i4 = FlutterError + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return strFlutterError;
    }
}
