package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern;

import br.com.xpinc.finance.transference.commons.pattern.builder.ITransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0006\u0010\rJ\u0019\u0010\u000e\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0010\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/UsingXPAccountTransferenceBuilder;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "<init>", "()V", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "p0", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "", "Lbr/com/xpinc/finance/transference/commons/pattern/builder/ITransferenceBuilder;", "(D)Lbr/com/xpinc/finance/transference/commons/pattern/builder/ITransferenceBuilder;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/finance/transference/commons/pattern/builder/ITransferenceBuilder;", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UsingXPAccountTransferenceBuilder implements IUsingXPAccountTransferenceBuilder {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private UsingAnXPAccount IsEnabledMessage = new UsingAnXPAccount();

    @Inject
    public UsingXPAccountTransferenceBuilder() {
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder
    public final IUsingXPAccountTransferenceBuilder ColorUtils(BeneficiaryInformation p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.setBeneficiaryInformation(p0);
        UsingXPAccountTransferenceBuilder usingXPAccountTransferenceBuilder = this;
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return usingXPAccountTransferenceBuilder;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder
    public final IUsingXPAccountTransferenceBuilder IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.setNote(p0);
            return this;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.setNote(p0);
        int i3 = 25 / 0;
        return this;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.builder.ITransferenceBuilder
    public final ITransferenceBuilder ColorUtils(double p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.setValue(p0);
            return this;
        }
        this.IsEnabledMessage.setValue(p0);
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.builder.ITransferenceBuilder
    public final ITransferenceBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.setSchedulingDate(p0);
        UsingXPAccountTransferenceBuilder usingXPAccountTransferenceBuilder = this;
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return usingXPAccountTransferenceBuilder;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder
    public final IUsingXPAccountTransferenceBuilder IsEnabledMessageCompanion(String p0) {
        UsingXPAccountTransferenceBuilder usingXPAccountTransferenceBuilder;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.setOtp(p0);
            usingXPAccountTransferenceBuilder = this;
            int i3 = 88 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.setOtp(p0);
            usingXPAccountTransferenceBuilder = this;
        }
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return usingXPAccountTransferenceBuilder;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.builder.ITransferenceBuilder
    public final ITransferenceBuilder FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.setUuid(p0);
            return this;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.setUuid(p0);
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder
    public final UsingAnXPAccount IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        UsingAnXPAccount usingAnXPAccount = this.IsEnabledMessage;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return usingAnXPAccount;
    }
}
