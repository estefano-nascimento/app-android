package br.com.xpinc.financeui.bankcontacts.contacts.di;

import android.os.Bundle;
import androidx.view.ViewModel;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.ContactBankAccount;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact;
import br.com.xpinc.finance.remoteconfig.transfer.BetweenMyAccountsFeatureToggle;
import br.com.xpinc.finance.remoteconfig.transfer.IBetweenMyAccountsFeatureToggle;
import br.com.xpinc.financecomponenents.patterns.IListMapper;
import br.com.xpinc.financeui.bankcontacts.contacts.data.BankContactsRepository;
import br.com.xpinc.financeui.bankcontacts.contacts.data.IBankContactsRepository;
import br.com.xpinc.financeui.bankcontacts.contacts.data.mapper.BankAccountMapper;
import br.com.xpinc.financeui.bankcontacts.contacts.data.mapper.BankContactsMapper;
import br.com.xpinc.financeui.bankcontacts.contacts.data.mapper.PixKeyContactMapper;
import br.com.xpinc.financeui.bankcontacts.contacts.di.model.BundleBankTransferContactsLobbyTypeException;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.BankContactsInteractor;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.IBankContactsInteractor;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsActivity;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsUIModel;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.IBankContactsUIModel;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics.BankContactsAnalytics;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.analytics.IBankContactsAnalytics;
import br.com.xpinc.financeui.bankcontacts.service.model.BankAccountResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.PixKeyContactResponse;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00112\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\u0007\u0010\u0019J#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00112\u0006\u0010\u0005\u001a\u00020\u001aH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u001fH'¢\u0006\u0004\b!\u0010\"J\u0017\u0010\u000b\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020#H'¢\u0006\u0004\b\u000b\u0010%J\u0017\u0010\u0014\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020&H'¢\u0006\u0004\b\u0014\u0010("}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/di/BankContactsModule;", "", "<init>", "()V", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/BankContactsInteractor;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/IBankContactsInteractor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/BankContactsInteractor;)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/IBankContactsInteractor;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsUIModel;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/IBankContactsUIModel;", "ColorUtils", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsUIModel;)Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/IBankContactsUIModel;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/data/BankContactsRepository;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/data/IBankContactsRepository;", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/data/BankContactsRepository;)Lbr/com/xpinc/financeui/bankcontacts/contacts/data/IBankContactsRepository;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/data/mapper/BankContactsMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactResponse;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "IsEnabledMessage", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/data/mapper/BankContactsMapper;)Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/data/mapper/BankAccountMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankAccountResponse;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/ContactBankAccount;", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/data/mapper/BankAccountMapper;)Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/data/mapper/PixKeyContactMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/PixKeyContactResponse;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/PixKeyContact;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/data/mapper/PixKeyContactMapper;)Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/BankContactsAnalytics;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/IBankContactsAnalytics;", "FlutterError", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/BankContactsAnalytics;)Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/analytics/IBankContactsAnalytics;", "Lbr/com/xpinc/finance/remoteconfig/transfer/BetweenMyAccountsFeatureToggle;", "Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;", "(Lbr/com/xpinc/finance/remoteconfig/transfer/BetweenMyAccountsFeatureToggle;)Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class BankContactsModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract IBetweenMyAccountsFeatureToggle ColorUtils(BetweenMyAccountsFeatureToggle p0);

    @Binds
    public abstract IBankContactsUIModel ColorUtils(BankContactsUIModel p0);

    @Binds
    public abstract IListMapper<BankAccountResponse, ContactBankAccount> ColorUtilsCompanion(BankAccountMapper p0);

    @Binds
    public abstract IBankContactsRepository ColorUtilsCompanion(BankContactsRepository p0);

    @Binds
    public abstract IBankContactsInteractor ColorUtilsCompanion(BankContactsInteractor p0);

    @Binds
    public abstract IBankContactsAnalytics FlutterError(BankContactsAnalytics p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessage(BankContactsViewModel p0);

    @Binds
    public abstract IListMapper<BankContactResponse, BankContact> IsEnabledMessage(BankContactsMapper p0);

    @Binds
    public abstract IListMapper<PixKeyContactResponse, PixKeyContact> IsEnabledMessageCompanion(PixKeyContactMapper p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/di/BankContactsModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsActivity;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "IsEnabledMessage", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsActivity;)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final BankTransferContactsLobbyType IsEnabledMessage(BankContactsActivity p0) throws BundleBankTransferContactsLobbyTypeException {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.getIntent().getExtras();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Bundle extras = p0.getIntent().getExtras();
            if (extras != null) {
                int i3 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                BankTransferContactsLobbyType bankTransferContactsLobbyType = (BankTransferContactsLobbyType) extras.getParcelable("lobby_type_bundle");
                if (bankTransferContactsLobbyType != null) {
                    return bankTransferContactsLobbyType;
                }
            }
            throw BundleBankTransferContactsLobbyTypeException.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final BankTransferContactsLobbyType FlutterError(BankContactsActivity bankContactsActivity) throws BundleBankTransferContactsLobbyTypeException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessage(bankContactsActivity);
            throw null;
        }
        BankTransferContactsLobbyType bankTransferContactsLobbyTypeIsEnabledMessage = INSTANCE.IsEnabledMessage(bankContactsActivity);
        int i3 = IsEnabledMessageCompanion + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return bankTransferContactsLobbyTypeIsEnabledMessage;
    }

    static {
        int i = ColorUtilsCompanion + 39;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
