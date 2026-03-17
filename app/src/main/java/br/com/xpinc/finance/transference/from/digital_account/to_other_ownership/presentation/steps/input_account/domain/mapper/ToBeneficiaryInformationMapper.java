package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.mapper;

import android.content.res.Resources;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.transference.commons.model.PersonType;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BankInformation;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_account/domain/mapper/ToBeneficiaryInformationMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "ColorUtils", "(Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;)Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "IsEnabledMessageCompanion", "Landroid/content/res/Resources;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToBeneficiaryInformationMapper implements IMapper<XPDigitalAccountResponse<AccountDetailsResponse>, BeneficiaryInformation> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    @Inject
    public ToBeneficiaryInformationMapper(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtilsCompanion = resources;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ BeneficiaryInformation IsEnabledMessageCompanion(XPDigitalAccountResponse<AccountDetailsResponse> xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        XPDigitalAccountResponse<AccountDetailsResponse> xPDigitalAccountResponse2 = xPDigitalAccountResponse;
        if (i2 % 2 != 0) {
            return ColorUtils(xPDigitalAccountResponse2);
        }
        ColorUtils(xPDigitalAccountResponse2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BeneficiaryInformation ColorUtils(XPDigitalAccountResponse<AccountDetailsResponse> p0) {
        PersonType personType;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AccountDetailsResponse result = p0.getResult();
        if (result == null) {
            throw new NullPointerException("result cannot be null");
        }
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String name = result.getPersonalInformation().getName();
        String document = result.getPersonalInformation().getDocument();
        String accountCode = result.getAccountCode();
        String string = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityCallbackStub);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String accountCode2 = result.getAccountCode();
        if (result.getPersonalInformation().getPersonType() == PersonType.NATURAL.ordinal()) {
            int i4 = ColorUtils + 11;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                PersonType personType2 = PersonType.NATURAL;
                throw null;
            }
            personType = PersonType.NATURAL;
        } else {
            personType = PersonType.LEGAL;
        }
        BeneficiaryInformation beneficiaryInformation = new BeneficiaryInformation(name, document, accountCode, new BankInformation(string, string2, string3, accountCode2, personType.toString()), null, 16, null);
        int i5 = ColorUtils + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return beneficiaryInformation;
    }
}
