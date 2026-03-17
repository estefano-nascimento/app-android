package br.com.xpinc.finance.digitalaccount.home.presentation.di;

import android.content.ClipboardManager;
import android.content.Context;
import androidx.view.ViewModel;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.DigitalAccountFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.overdraft.OverdraftFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.payment.vehiculardebts.IVehicularDebtsFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.payment.vehiculardebts.VehicularDebtsFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.transference.portability.ISalaryPortabilityFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.transference.portability.SalaryPortabilityFeatureToggle;
import br.com.xpinc.finance.digitalaccount.home.data.datasource.DigitalAccountShortcutDataSource;
import br.com.xpinc.finance.digitalaccount.home.data.datasource.IDigitalAccountShortcutDataSource;
import br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository;
import br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository;
import br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate;
import br.com.xpinc.finance.digitalaccount.home.domain.delegate.IDigitalAccountStateDelegate;
import br.com.xpinc.finance.digitalaccount.home.domain.interactor.DigitalAccountHomeInteractor;
import br.com.xpinc.finance.digitalaccount.home.domain.interactor.IDigitalAccountHomeInteractor;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.IOverdraftMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.IToInvestmentAccountWidgetPortfolioMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.LastTransactionEntryTypeMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.LastTransactionsResponseToLastTransactionStateMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.LastTransactionsToTransactionSectionMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.OverdraftMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.ToInvestmentAccountWidgetPortfolioMapper;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.DigitalAccountHomeDeeplinkFactory;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IClipboardStrategy;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeSectionFactory;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.ShowDigitalHomeAccountDisclaimer;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel;
import br.com.xpinc.finance.digitalaccount.home.presentation.analytics.DigitalAccountHomeAnalytics;
import br.com.xpinc.finance.digitalaccount.home.presentation.analytics.IDigitalAccountHomeAnalytics;
import br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegate;
import br.com.xpinc.finance.digitalaccount.home.presentation.analytics.PaymentActionsAnalyticsDelegateImpl;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalHomeSectionFactory;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardStrategy;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.IClipboardValidator;
import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.PixClipboardValidator;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsEntryType;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.remoteconfig.payments.IPaymentFeatureToggle;
import br.com.xpinc.finance.remoteconfig.payments.PaymentFeatureToggle;
import br.com.xpinc.financecomponenents.patterns.EyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import br.com.xpinc.financecomponenents.patterns.IEyeToggleCommand;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import br.com.xpinc.financecomponenents.patterns.ResponseToStateMapper;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsSection;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionStatementEntryType;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.inject.Qualifier;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 S2\u00020\u0001:\u0002TSB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\r2\u0006\u0010\u0005\u001a\u00020\u0012H'¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u0005\u001a\u00020\u0016H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0007\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001cH'¢\u0006\u0004\b\u0007\u0010\u001eJ\u0017\u0010\u001a\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u001fH'¢\u0006\u0004\b\u001a\u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\"H'¢\u0006\u0004\b$\u0010%J\u0017\u0010\u001a\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020&H'¢\u0006\u0004\b\u001a\u0010(J\u0017\u0010\u0007\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020)H'¢\u0006\u0004\b\u0007\u0010+J\u0017\u0010$\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020,H'¢\u0006\u0004\b$\u0010.J\u0017\u0010\u0007\u001a\u0002002\u0006\u0010\u0005\u001a\u00020/H'¢\u0006\u0004\b\u0007\u00101J\u0017\u0010\u001a\u001a\u0002032\u0006\u0010\u0005\u001a\u000202H'¢\u0006\u0004\b\u001a\u00104J\u0017\u0010\u001a\u001a\u0002062\u0006\u0010\u0005\u001a\u000205H'¢\u0006\u0004\b\u001a\u00107J\u0017\u0010\u001a\u001a\u0002092\u0006\u0010\u0005\u001a\u000208H'¢\u0006\u0004\b\u001a\u0010:J\u0017\u0010\u0007\u001a\u00020<2\u0006\u0010\u0005\u001a\u00020;H'¢\u0006\u0004\b\u0007\u0010=J\u0017\u0010\u001a\u001a\u00020?2\u0006\u0010\u0005\u001a\u00020>H'¢\u0006\u0004\b\u001a\u0010@J\u0017\u0010$\u001a\u00020B2\u0006\u0010\u0005\u001a\u00020AH'¢\u0006\u0004\b$\u0010CJ\u0017\u0010\u0014\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020DH'¢\u0006\u0004\b\u0014\u0010FJ\u0017\u0010\u0007\u001a\u00020H2\u0006\u0010\u0005\u001a\u00020GH'¢\u0006\u0004\b\u0007\u0010IJ\u0017\u0010\u0010\u001a\u00020K2\u0006\u0010\u0005\u001a\u00020JH'¢\u0006\u0004\b\u0010\u0010LJ\u0017\u0010$\u001a\u00020N2\u0006\u0010\u0005\u001a\u00020MH'¢\u0006\u0004\b$\u0010OJ\u0017\u0010\u0014\u001a\u00020Q2\u0006\u0010\u0005\u001a\u00020PH'¢\u0006\u0004\b\u0014\u0010R"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/di/DigitalAccountHomeModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/DigitalAccountHomeViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/ToInvestmentAccountWidgetPortfolioMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IToInvestmentAccountWidgetPortfolioMapper;", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/ToInvestmentAccountWidgetPortfolioMapper;)Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IToInvestmentAccountWidgetPortfolioMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/LastTransactionsToTransactionSectionMapper;", "Lbr/com/xpinc/financecomponenents/patterns/ResponseToStateMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsSection;", "ColorUtils", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/LastTransactionsToTransactionSectionMapper;)Lbr/com/xpinc/financecomponenents/patterns/ResponseToStateMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/LastTransactionsResponseToLastTransactionStateMapper;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "FlutterError", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/LastTransactionsResponseToLastTransactionStateMapper;)Lbr/com/xpinc/financecomponenents/patterns/ResponseToStateMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/LastTransactionEntryTypeMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/LastTransactionEntryTypeMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/OverdraftMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IOverdraftMapper;", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/OverdraftMapper;)Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IOverdraftMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/DigitalAccountHomeInteractor;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/IDigitalAccountHomeInteractor;", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/DigitalAccountHomeInteractor;)Lbr/com/xpinc/finance/digitalaccount/home/domain/interactor/IDigitalAccountHomeInteractor;", "Lbr/com/xpinc/finance/digitalaccount/home/data/datasource/DigitalAccountShortcutDataSource;", "Lbr/com/xpinc/finance/digitalaccount/home/data/datasource/IDigitalAccountShortcutDataSource;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/digitalaccount/home/data/datasource/DigitalAccountShortcutDataSource;)Lbr/com/xpinc/finance/digitalaccount/home/data/datasource/IDigitalAccountShortcutDataSource;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/ShowDigitalHomeAccountDisclaimer;", "Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/ShowDigitalHomeAccountDisclaimer;)Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "Lbr/com/xpinc/finance/digitalaccount/home/data/repository/DigitalAccountHomeRepository;", "Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;", "(Lbr/com/xpinc/finance/digitalaccount/home/data/repository/DigitalAccountHomeRepository;)Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;", "Lbr/com/xpinc/finance/remoteconfig/payments/PaymentFeatureToggle;", "Lbr/com/xpinc/finance/remoteconfig/payments/IPaymentFeatureToggle;", "(Lbr/com/xpinc/finance/remoteconfig/payments/PaymentFeatureToggle;)Lbr/com/xpinc/finance/remoteconfig/payments/IPaymentFeatureToggle;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/DigitalAccountHomeAnalytics;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/IDigitalAccountHomeAnalytics;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/DigitalAccountHomeAnalytics;)Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/IDigitalAccountHomeAnalytics;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/DigitalAccountHomeUIModel;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeUIModel;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/DigitalAccountHomeUIModel;)Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeUIModel;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardStrategy;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IClipboardStrategy;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardStrategy;)Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IClipboardStrategy;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/DigitalHomeSectionFactory;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeSectionFactory;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/DigitalHomeSectionFactory;)Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeSectionFactory;", "Lbr/com/xpinc/financecomponenents/patterns/EyeToggleCommand;", "Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "(Lbr/com/xpinc/financecomponenents/patterns/EyeToggleCommand;)Lbr/com/xpinc/financecomponenents/patterns/IEyeToggleCommand;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/DigitalAccountFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "(Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/DigitalAccountFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/IDigitalAccountStateDelegate;", "(Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/DigitalAccountStateDelegate;)Lbr/com/xpinc/finance/digitalaccount/home/domain/delegate/IDigitalAccountStateDelegate;", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/OverdraftFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "(Lbr/com/xpinc/finance/appconfig/firebase/overdraft/OverdraftFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/PixClipboardValidator;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/IClipboardValidator;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/PixClipboardValidator;)Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/IClipboardValidator;", "Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/VehicularDebtsFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/IVehicularDebtsFeatureToggle;", "(Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/VehicularDebtsFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/IVehicularDebtsFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/SalaryPortabilityFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/ISalaryPortabilityFeatureToggle;", "(Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/SalaryPortabilityFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/ISalaryPortabilityFeatureToggle;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegateImpl;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegate;", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegateImpl;)Lbr/com/xpinc/finance/digitalaccount/home/presentation/analytics/PaymentActionsAnalyticsDelegate;", "Companion", "MoshiDigitalAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountHomeModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Qualifier
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u001b\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/di/DigitalAccountHomeModule$MoshiDigitalAccount;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface MoshiDigitalAccount {
    }

    @Binds
    public abstract IVehicularDebtsFeatureToggle ColorUtils(VehicularDebtsFeatureToggle p0);

    @Binds
    public abstract ResponseToStateMapper<LastTransactionsResponse, LastTransactionsSection> ColorUtils(LastTransactionsToTransactionSectionMapper p0);

    @Binds
    public abstract ISalaryPortabilityFeatureToggle ColorUtilsCompanion(SalaryPortabilityFeatureToggle p0);

    @Binds
    public abstract IDigitalAccountShortcutDataSource ColorUtilsCompanion(DigitalAccountShortcutDataSource p0);

    @Binds
    public abstract IDigitalAccountStateDelegate ColorUtilsCompanion(DigitalAccountStateDelegate p0);

    @Binds
    public abstract IPaymentFeatureToggle ColorUtilsCompanion(PaymentFeatureToggle p0);

    @Binds
    public abstract IOverdraftFeatureToggle FlutterError(OverdraftFeatureToggle p0);

    @Binds
    public abstract PaymentActionsAnalyticsDelegate FlutterError(PaymentActionsAnalyticsDelegateImpl p0);

    @Binds
    public abstract ResponseToStateMapper<LastTransactionsResponse, LastTransactionsState> FlutterError(LastTransactionsResponseToLastTransactionStateMapper p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(DigitalAccountHomeViewModel p0);

    @Binds
    public abstract IDigitalAccountHomeRepository IsEnabledMessage(DigitalAccountHomeRepository p0);

    @Binds
    public abstract IOverdraftMapper IsEnabledMessage(OverdraftMapper p0);

    @Binds
    public abstract IToInvestmentAccountWidgetPortfolioMapper IsEnabledMessage(ToInvestmentAccountWidgetPortfolioMapper p0);

    @Binds
    public abstract IDigitalAccountHomeAnalytics IsEnabledMessage(DigitalAccountHomeAnalytics p0);

    @Binds
    @IntoSet
    public abstract IClipboardValidator IsEnabledMessage(PixClipboardValidator p0);

    @Binds
    public abstract IEyeToggleCommand IsEnabledMessage(EyeToggleCommand p0);

    @Binds
    public abstract IDigitalAccountFeatureToggle IsEnabledMessageCompanion(DigitalAccountFeatureToggle p0);

    @Binds
    public abstract IDigitalAccountHomeInteractor IsEnabledMessageCompanion(DigitalAccountHomeInteractor p0);

    @Binds
    public abstract IClipboardStrategy IsEnabledMessageCompanion(ClipboardStrategy p0);

    @Binds
    public abstract IDigitalAccountHomeSectionFactory IsEnabledMessageCompanion(DigitalHomeSectionFactory p0);

    @Binds
    public abstract IDigitalAccountHomeUIModel IsEnabledMessageCompanion(DigitalAccountHomeUIModel p0);

    @Binds
    public abstract IMapper<LastTransactionsEntryType, TransactionStatementEntryType> IsEnabledMessageCompanion(LastTransactionEntryTypeMapper p0);

    @Binds
    public abstract IShowDisclaimerStrategy IsEnabledMessageCompanion(ShowDigitalHomeAccountDisclaimer p0);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/di/DigitalAccountHomeModule$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "ColorUtilsCompanion", "(Ljava/lang/String;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "Landroid/content/Context;", "Landroid/content/ClipboardManager;", "FlutterError", "(Landroid/content/Context;)Landroid/content/ClipboardManager;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final IDeeplinkFactory ColorUtilsCompanion(String p0, IRunningAppStrategy p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            DigitalAccountHomeDeeplinkFactory digitalAccountHomeDeeplinkFactory = new DigitalAccountHomeDeeplinkFactory(p0, p1);
            int i2 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return digitalAccountHomeDeeplinkFactory;
        }

        @Provides
        @JvmStatic
        public final ClipboardManager FlutterError(Context p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 29;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object systemService = p0.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            int i4 = ColorUtilsCompanion + 19;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return clipboardManager;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final IDeeplinkFactory ColorUtilsCompanion(String str, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IDeeplinkFactory iDeeplinkFactoryColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(str, iRunningAppStrategy);
        int i4 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iDeeplinkFactoryColorUtilsCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final ClipboardManager ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ClipboardManager clipboardManagerFlutterError = INSTANCE.FlutterError(context);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return clipboardManagerFlutterError;
    }

    static {
        int i = FlutterError + 101;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
