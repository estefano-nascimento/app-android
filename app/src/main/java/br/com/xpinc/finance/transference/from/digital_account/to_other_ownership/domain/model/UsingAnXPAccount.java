package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model;

import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IBankTransferRequest;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u00048\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\"\u0010\u0016\u001a\u00020\u00158\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00048\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\nR$\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IBankTransferRequest;", "<init>", "()V", "", "schedulingDate", "Ljava/lang/String;", "getSchedulingDate", "()Ljava/lang/String;", "setSchedulingDate", "(Ljava/lang/String;)V", "", "value", "D", "getValue", "()D", "setValue", "(D)V", MobileIdentitiesProvider.SharedStateKeys.Audience.UUID, "getUuid", "setUuid", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "beneficiaryInformation", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "getBeneficiaryInformation", "()Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "setBeneficiaryInformation", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;)V", "otp", "getOtp", "setOtp", "note", "getNote", "setNote"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UsingAnXPAccount implements IBankTransferRequest {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public BeneficiaryInformation beneficiaryInformation;
    private String note;
    public String otp;
    private String schedulingDate;
    public String uuid;
    private double value;

    public final String getUuid() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uuid;
        Object obj = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final BeneficiaryInformation getBeneficiaryInformation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        BeneficiaryInformation beneficiaryInformation = this.beneficiaryInformation;
        if (beneficiaryInformation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return beneficiaryInformation;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r1 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        r1 = r1 + 73;
        br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount.IsEnabledMessage = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getOtp() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount.FlutterError
            int r2 = r1 + 3
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L18
            java.lang.String r2 = r5.otp
            r4 = 27
            int r4 = r4 / 0
            if (r2 == 0) goto L2a
            goto L1c
        L18:
            java.lang.String r2 = r5.otp
            if (r2 == 0) goto L2a
        L1c:
            int r1 = r1 + 73
            int r4 = r1 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount.IsEnabledMessage = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L26
            return r2
        L26:
            r3.hashCode()
            throw r3
        L2a:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount.getOtp():java.lang.String");
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IBankTransferRequest
    public final void setValue(double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.value = d;
        int i5 = i3 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setUuid(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.uuid = str;
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IBankTransferRequest
    public final void setSchedulingDate(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.schedulingDate = str;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 12 / 0;
        }
    }

    public final void setOtp(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.otp = str;
        int i4 = IsEnabledMessage + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNote(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.note = str;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 96 / 0;
        }
    }

    public final void setBeneficiaryInformation(BeneficiaryInformation beneficiaryInformation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(beneficiaryInformation, "");
        this.beneficiaryInformation = beneficiaryInformation;
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IBankTransferRequest
    public final double getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.value;
        int i4 = i2 + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IBankTransferRequest
    public final String getSchedulingDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.schedulingDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNote() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.note;
        int i4 = i3 + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }
}
