package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.finance.appconfig.firebase.pix.limits.IPixBeneficiaryLimitsFeatureToggle;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IUUIDGenerationStrategy;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.ContactBankAccount;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountHeaderCellVO;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactAccountCellTypesEnum;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.ChangeLimitCTACellVO;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.PixAccountContactCellVO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u000b\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u000b\u0010\u0019J\u0017\u0010\u000e\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u000e\u0010\u001cR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailUIModel;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/IBankContactDetailUIModel;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;", "p0", "Lbr/com/xpinc/finance/appconfig/firebase/pix/limits/IPixBeneficiaryLimitsFeatureToggle;", "p1", "<init>", "(Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;Lbr/com/xpinc/finance/appconfig/firebase/pix/limits/IPixBeneficiaryLimitsFeatureToggle;)V", "", "", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "ColorUtilsCompanion", "(I)Ljava/util/List;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;", "ColorUtils", "(Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;)Ljava/util/List;", "", "IsEnabledMessageCompanion", "(D)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/ContactBankAccount;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "FlutterError", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/ContactBankAccount;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/PixKeyContact;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/PixKeyContact;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountHeaderCellVO;", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountHeaderCellVO;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/limits/IPixBeneficiaryLimitsFeatureToggle;", "", "IsEnabledMessage", "Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactDetailUIModel implements IBankContactDetailUIModel {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IUUIDGenerationStrategy IsEnabledMessageCompanion;
    public List<BankContactListItem> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IPixBeneficiaryLimitsFeatureToggle ColorUtilsCompanion;

    @Inject
    public BankContactDetailUIModel(IUUIDGenerationStrategy iUUIDGenerationStrategy, IPixBeneficiaryLimitsFeatureToggle iPixBeneficiaryLimitsFeatureToggle) {
        Intrinsics.checkNotNullParameter(iUUIDGenerationStrategy, "");
        Intrinsics.checkNotNullParameter(iPixBeneficiaryLimitsFeatureToggle, "");
        this.IsEnabledMessageCompanion = iUUIDGenerationStrategy;
        this.ColorUtilsCompanion = iPixBeneficiaryLimitsFeatureToggle;
        this.IsEnabledMessage = new ArrayList();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/BankContactDetailUIModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.IBankContactDetailUIModel
    public final List<BankContactListItem> ColorUtilsCompanion(int p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<BankContactListItem> list = this.IsEnabledMessage;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = p0 + 1;
        } else {
            Iterator<T> it = list.iterator();
            while (!(!it.hasNext())) {
                int i5 = WakelockPlusApiCompanion + 77;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                if (((BankContactListItem) it.next()).getType() == BankContactAccountCellTypesEnum.ChangeLimitCell) {
                    i = p0 + 2;
                    break;
                }
            }
            i = p0 + 1;
        }
        if (i <= this.IsEnabledMessage.size()) {
            List<BankContactListItem> list2 = this.IsEnabledMessage;
            list2.remove(i);
            return list2;
        }
        int i7 = WakelockPlusApiCompanion + 57;
        ToggleMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return this.IsEnabledMessage;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.IBankContactDetailUIModel
    public final List<BankContactListItem> ColorUtils(IBankContact p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<BankContactListItem> list = this.IsEnabledMessage;
        BankContact bankContact = p0.getBankContact();
        list.add(ColorUtils(bankContact));
        if (this.ColorUtilsCompanion.IsEnabledMessage() && (p0 instanceof IBankContact.WithLimit)) {
            list.add(IsEnabledMessageCompanion(((IBankContact.WithLimit) p0).getValue()));
        }
        List<PixKeyContact> pixKeys = bankContact.getPixKeys();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(pixKeys, 10));
        Iterator<T> it = pixKeys.iterator();
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        while (it.hasNext()) {
            arrayList.add(ColorUtilsCompanion((PixKeyContact) it.next()));
        }
        list.addAll(arrayList);
        List<ContactBankAccount> accounts = bankContact.getAccounts();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(accounts, 10));
        Iterator<T> it2 = accounts.iterator();
        while (it2.hasNext()) {
            int i6 = WakelockPlusApiCompanion + 83;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                arrayList2.add(FlutterError((ContactBankAccount) it2.next()));
                int i7 = 66 / 0;
            } else {
                arrayList2.add(FlutterError((ContactBankAccount) it2.next()));
            }
        }
        list.addAll(arrayList2);
        return list;
    }

    private final BankContactListItem IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = R.string._BOUNDARY;
        String strIsEnabledMessage = FinanceCurrencyExtKt.IsEnabledMessage(p0, null, null, 3);
        int i3 = R.string.IsEnabledMessageCompanion;
        String string = this.IsEnabledMessageCompanion.ColorUtilsCompanion().toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        ChangeLimitCTACellVO changeLimitCTACellVO = new ChangeLimitCTACellVO(i2, strIsEnabledMessage, i3, string);
        int i4 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return changeLimitCTACellVO;
    }

    private static BankAccountContactCellVO FlutterError(ContactBankAccount p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 53;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            String accountId = p0.getAccountId();
            String nickName = p0.getNickName();
            int i4 = R.string.IsEnabledMessage;
            String agency = p0.getAgency();
            String account = p0.getAccount();
            if (p0.getTransactionOptions().contains(TransactionOptions.XP)) {
                i = R.drawable.ColorUtils;
            } else {
                i = R.drawable.ColorUtilsCompanion;
            }
            int i5 = i;
            BankAccountContactCellVO bankAccountContactCellVO = new BankAccountContactCellVO(accountId, i5, i4, agency, account, nickName, p0.getTransactionOptions(), p0.getBankCode(), p0.getBankIspbCode(), p0.getAccountType());
            int i6 = ToggleMessageCompanion + 95;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            return bankAccountContactCellVO;
        }
        p0.getAccountId();
        p0.getNickName();
        int i8 = R.string.IsEnabledMessage;
        p0.getAgency();
        p0.getAccount();
        p0.getTransactionOptions().contains(TransactionOptions.XP);
        throw null;
    }

    private static PixAccountContactCellVO ColorUtilsCompanion(PixKeyContact p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            String accountId = p0.getAccountId();
            String nickName = p0.getNickName();
            if (nickName == null) {
                int i3 = ToggleMessageCompanion + 125;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                nickName = "";
            }
            return new PixAccountContactCellVO(accountId, R.drawable.FlutterError, nickName, p0.getKey());
        }
        p0.getAccountId();
        p0.getNickName();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final BankAccountHeaderCellVO ColorUtils(BankContact p0) {
        int i = 2 % 2;
        String string = this.IsEnabledMessageCompanion.ColorUtilsCompanion().toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        String strColorUtilsCompanion = BankContactDetailUIModelKt.ColorUtilsCompanion(p0.getName());
        String document = p0.getDocument();
        String strColorUtils = null;
        if (!(!StringsKt.isBlank(document))) {
            int i2 = ToggleMessageCompanion + 49;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            document = null;
        }
        if (document != null) {
            int i4 = WakelockPlusApiCompanion + 55;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                FinanceStringExtKt.ColorUtils(document);
                strColorUtils.hashCode();
                throw null;
            }
            strColorUtils = FinanceStringExtKt.ColorUtils(document);
        }
        return new BankAccountHeaderCellVO(string, p0.getName(), strColorUtilsCompanion, strColorUtils);
    }

    static {
        int i = FlutterError + 113;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
