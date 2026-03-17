package br.com.xpinc.finance.digitalaccount.home.presentation.pattern;

import android.content.res.Resources;
import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.payment.vehiculardebts.IVehicularDebtsFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.transference.portability.ISalaryPortabilityFeatureToggle;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.home.data.datasource.IDigitalAccountShortcutDataSource;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeSectionFactory;
import br.com.xpinc.finance.financecomponents.allowlist.insurance.IInsuranceFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.payment.ICreditCardFeatureFlag;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.navigations.deeplinks.cards.CardsDetailsDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.cards.CardsSettingDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink;
import br.com.xpinc.finance.navigations.model.payment.vehiculardebits.VehiclesListNavDirection;
import br.com.xpinc.finance.navigations.model.pix.ToPixTransactionQrCodeReader;
import br.com.xpinc.finance.navigations.model.portability.PortabilityListNavigation;
import br.com.xpinc.finance.navigations.routes.directdebit.DirectDebitRoutes;
import br.com.xpinc.finance.navigations.routes.overdraft.OverdraftRoutes;
import br.com.xpinc.financecomponenents.patterns.ServiceActionAnalytics;
import br.com.xpinc.financecomponenents.patterns.ServiceNavigationAction;
import br.com.xpinc.financecomponenents.recycler.home.model.Assistance;
import br.com.xpinc.financecomponenents.recycler.home.model.AssistanceSection;
import br.com.xpinc.financecomponenents.recycler.home.model.BankCardSection;
import br.com.xpinc.financecomponenents.recycler.home.model.BannerCardExpandableSection;
import br.com.xpinc.financecomponenents.recycler.home.model.BannerCardSection;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.financecomponenents.recycler.home.model.Service;
import br.com.xpinc.financecomponenents.recycler.home.model.ServiceSection;
import br.com.xpinc.financecomponenents.recycler.home.model.ShortcutSection;
import br.com.xpinc.financecomponenents.recycler.home.model.TitleSection;
import br.com.xpinc.financecomponenents.recycler.home.model.portability.BankCardPortabilitySection;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsSection;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import com.facetec.sdk.fp;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u0000 <2\u00020\u0001:\u0001<BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0003\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001a\u0010\u001dJ%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0003\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010!J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\"\u0010 J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001a\u0010 J\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001e\u0010 J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b#\u0010 J%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020$H\u0002¢\u0006\u0004\b\u001f\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010#\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010(\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00106R\u0014\u00108\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00107R\u0014\u0010*\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010;\u001a\u00020\u00068CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010:\u001a\u0004\b8\u0010'"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/DigitalHomeSectionFactory;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeSectionFactory;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p1", "", "p2", "Lbr/com/xpinc/finance/digitalaccount/home/data/datasource/IDigitalAccountShortcutDataSource;", "p3", "Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/IVehicularDebtsFeatureToggle;", "p4", "Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/ISalaryPortabilityFeatureToggle;", "p5", "Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;", "p6", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/ICreditCardFeatureFlag;", "p7", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p8", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "p9", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/home/data/datasource/IDigitalAccountShortcutDataSource;Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/IVehicularDebtsFeatureToggle;Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/ISalaryPortabilityFeatureToggle;Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;Lbr/com/xpinc/finance/financecomponents/allowlist/payment/ICreditCardFeatureFlag;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "(ZZZZ)Ljava/util/List;", "ColorUtilsCompanion", "FlutterError", "()Ljava/util/List;", "(Ljava/lang/String;)Ljava/util/List;", "ColorUtils", "IsEnabledMessage", "", "(Ljava/lang/String;I)Ljava/util/List;", "Messages_gKt", "()Ljava/lang/String;", "ToggleMessage", "Landroid/content/res/Resources;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "ArtificialStackFrames", "Ljava/lang/String;", "WakelockPlusApiCodec", "Lbr/com/xpinc/finance/digitalaccount/home/data/datasource/IDigitalAccountShortcutDataSource;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/IVehicularDebtsFeatureToggle;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/ISalaryPortabilityFeatureToggle;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/ICreditCardFeatureFlag;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "WakelockPlusApi", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "Lkotlin/Lazy;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalHomeSectionFactory implements IDigitalAccountHomeSectionFactory {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ICreditCardFeatureFlag ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RemoteConfig WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Resources ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IInsuranceFeatureFlag Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IOverdraftFeatureToggle WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final IDigitalAccountShortcutDataSource IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IRunningAppStrategy IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final IVehicularDebtsFeatureToggle FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final ISalaryPortabilityFeatureToggle ToggleMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ServiceActionAnalytics.AnalyticsGa4 IsEnabledMessageCompanion = new ServiceActionAnalytics.AnalyticsGa4("card", "app_lg_subhome-conta-digital_clique_detran", "detran");
    private static final ServiceActionAnalytics.AnalyticsGa4 FlutterError = new ServiceActionAnalytics.AnalyticsGa4("card", "app_lg_home_click_servicos-limite-da-conta", "servicos-limite-da-conta");
    private static final ServiceActionAnalytics.AnalyticsGa4 ColorUtils = new ServiceActionAnalytics.AnalyticsGa4("card", "app_lg_home_click_portabilidade-de-salario", "portabilidade-de-salario");

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i4);
        int i9 = (~(i7 | i6)) | i8 | (~(i4 | i6));
        int i10 = (~(i7 | (~i6))) | i8;
        int i11 = (~(i6 | i5)) | (~((~i4) | i5));
        int i12 = i5 + i4 + i + (929125522 * i2) + (1849324972 * i3);
        int i13 = i12 * i12;
        int i14 = (1419820811 * i5) + 1146290176 + ((-1462591364) * i4) + (i9 * 470851707) + (470851707 * i10) + ((-470851707) * i11) + ((-1933443072) * i) + ((-291241984) * i2) + (1012400128 * i3) + ((-1810169856) * i13);
        int i15 = ((i5 * (-2058557531)) - 518432259) + (i4 * (-2058559676)) + (i9 * (-715)) + (i10 * (-715)) + (i11 * 715) + (i * (-2058558961)) + (i2 * 548722830) + (i3 * 1549712660) + (i13 * (-2087387136));
        return i14 + ((i15 * i15) * (-343605248)) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public DigitalHomeSectionFactory(Resources resources, IRunningAppStrategy iRunningAppStrategy, String str, IDigitalAccountShortcutDataSource iDigitalAccountShortcutDataSource, IVehicularDebtsFeatureToggle iVehicularDebtsFeatureToggle, ISalaryPortabilityFeatureToggle iSalaryPortabilityFeatureToggle, IInsuranceFeatureFlag iInsuranceFeatureFlag, ICreditCardFeatureFlag iCreditCardFeatureFlag, RemoteConfig remoteConfig, IOverdraftFeatureToggle iOverdraftFeatureToggle) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountShortcutDataSource, "");
        Intrinsics.checkNotNullParameter(iVehicularDebtsFeatureToggle, "");
        Intrinsics.checkNotNullParameter(iSalaryPortabilityFeatureToggle, "");
        Intrinsics.checkNotNullParameter(iInsuranceFeatureFlag, "");
        Intrinsics.checkNotNullParameter(iCreditCardFeatureFlag, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(iOverdraftFeatureToggle, "");
        this.ColorUtils = resources;
        this.IsEnabledMessage = iRunningAppStrategy;
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = iDigitalAccountShortcutDataSource;
        this.FlutterError = iVehicularDebtsFeatureToggle;
        this.ToggleMessageCompanion = iSalaryPortabilityFeatureToggle;
        this.Messages_gKt = iInsuranceFeatureFlag;
        this.ToggleMessage = iCreditCardFeatureFlag;
        this.WakelockPlusApi = remoteConfig;
        this.WakelockPlusApiCompanion = iOverdraftFeatureToggle;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalHomeSectionFactory$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 51;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DigitalHomeSectionFactory digitalHomeSectionFactory = this.ColorUtilsCompanion;
                if (i3 == 0) {
                    return DigitalHomeSectionFactory.FlutterError(digitalHomeSectionFactory);
                }
                DigitalHomeSectionFactory.FlutterError(digitalHomeSectionFactory);
                throw null;
            }
        });
    }

    private static final String ColorUtilsCompanion(DigitalHomeSectionFactory digitalHomeSectionFactory) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalHomeSectionFactory, "");
        String strColorUtils = new CardsDetailsDeeplink(digitalHomeSectionFactory.ColorUtilsCompanion).ColorUtils();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return strColorUtils;
    }

    private final String WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (String) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeSectionFactory
    public final List<IHomeSection> IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String string = this.ColorUtils.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        List<IHomeSection> listListOf = CollectionsKt.listOf((Object[]) new IHomeSection[]{new TitleSection(Messages_gKt(), R.style.ColorUtils), new TitleSection(string, R.style.IsEnabledMessage), new BankCardSection(this.IsEnabledMessage.IsEnabledMessage(), p0, p1)});
        int i2 = ICustomTabsCallback + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return listListOf;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeSectionFactory
    public final List<IHomeSection> IsEnabledMessageCompanion(boolean p0, boolean p1, boolean p2, boolean p3) {
        Object objFromJson;
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        if (p1) {
            String string = this.ColorUtils.getString(R.string.Messages_gKt, this.IsEnabledMessage.IsEnabledMessageCompanion());
            Intrinsics.checkNotNullExpressionValue(string, "");
            String string2 = this.ColorUtils.getString(R.string.ToggleMessage);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            arrayList.add(new Service(string2, string, R.drawable.ColorUtilsCompanion, true, new ServiceNavigationAction(null, null, null, DirectDebitRoutes.INSTANCE, 7, null)));
        } else if (this.ToggleMessage.ColorUtilsCompanion()) {
            RemoteConfig remoteConfig = this.WakelockPlusApi;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("show_cards_in_automatic_payments"));
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    int i2 = ICustomTabsCallback + 115;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
                    int i3 = i2 % 2;
                    remoteConfig.IsEnabledMessageCompanion().getLong("show_cards_in_automatic_payments");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    int i4 = ICustomTabsCallback + 13;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
                    if (i4 % 2 != 0) {
                        remoteConfig.IsEnabledMessageCompanion().getDouble("show_cards_in_automatic_payments");
                        int i5 = 37 / 0;
                    } else {
                        remoteConfig.IsEnabledMessageCompanion().getDouble("show_cards_in_automatic_payments");
                    }
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    remoteConfig.IsEnabledMessageCompanion().getString("show_cards_in_automatic_payments");
                } else {
                    try {
                        String string3 = remoteConfig.IsEnabledMessageCompanion().getString("show_cards_in_automatic_payments");
                        Intrinsics.checkNotNullExpressionValue(string3, "");
                        objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string3);
                    } catch (Exception unused) {
                        objFromJson = null;
                    }
                }
                objFromJson = null;
            }
            if (Intrinsics.areEqual(objFromJson, Boolean.TRUE)) {
                String string4 = this.ColorUtils.getString(R.string.FlutterError);
                Intrinsics.checkNotNullExpressionValue(string4, "");
                String string5 = this.ColorUtils.getString(R.string.ColorUtilsCompanion);
                Intrinsics.checkNotNullExpressionValue(string5, "");
                arrayList.add(new Service(string5, string4, R.drawable.ColorUtilsCompanion, false, new ServiceNavigationAction(null, WakelockPlusApi(), null, null, 13, null)));
                int i6 = ICustomTabsCallback + 13;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
                int i7 = i6 % 2;
            }
        }
        if (p3) {
            int i8 = ICustomTabsCallback + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
            if (i8 % 2 != 0) {
                this.WakelockPlusApiCompanion.IsEnabledMessage();
                throw null;
            }
            if (this.WakelockPlusApiCompanion.IsEnabledMessage()) {
                String string6 = this.ColorUtils.getString(R.string.INotificationSideChannelStub);
                Intrinsics.checkNotNullExpressionValue(string6, "");
                String string7 = this.ColorUtils.getString(R.string.INotificationSideChannel_Parcel);
                Intrinsics.checkNotNullExpressionValue(string7, "");
                arrayList.add(new Service(string7, string6, R.drawable.ToggleMessage, true, new ServiceNavigationAction(null, null, FlutterError, OverdraftRoutes.INSTANCE, 3, null)));
            }
        }
        if (this.FlutterError.FlutterError()) {
            int i9 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
            ICustomTabsCallback = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            if (p2) {
                String string8 = this.ColorUtils.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
                Intrinsics.checkNotNullExpressionValue(string8, "");
                String string9 = this.ColorUtils.getString(R.string.MediaBrowserCompatItemCallbackItemCallbackApi23);
                Intrinsics.checkNotNullExpressionValue(string9, "");
                arrayList.add(new Service(string9, string8, R.drawable.ColorUtils, true, new ServiceNavigationAction(VehiclesListNavDirection.INSTANCE, null, IsEnabledMessageCompanion, null, 10, null)));
            }
        }
        if (this.Messages_gKt.FlutterError()) {
            String string10 = this.ColorUtils.getString(R.string.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string10, "");
            String string11 = this.ColorUtils.getString(R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(string11, "");
            arrayList.add(new Service(string11, string10, R.drawable.WakelockPlusApiCodec, true, new ServiceNavigationAction(null, new InsuranceLandingPageDeeplink(this.ColorUtilsCompanion).IsEnabledMessage(), new ServiceActionAnalytics.Analytics("botao_seguro_conta_e_cartao"), null, 9, null)));
        }
        if (p0) {
            String string12 = this.ColorUtils.getString(R.string.ICustomTabsServiceStubProxy);
            Intrinsics.checkNotNullExpressionValue(string12, "");
            String string13 = this.ColorUtils.getString(R.string.IEngagementSignalsCallbackDefault);
            Intrinsics.checkNotNullExpressionValue(string13, "");
            arrayList.add(new Service(string12, string13, R.drawable.WakelockPlusApi, true, new ServiceNavigationAction(null, new CardsSettingDeeplink(this.ColorUtilsCompanion).IsEnabledMessageCompanion(), null, null, 13, null)));
        }
        if (this.ToggleMessageCompanion.IsEnabledMessageCompanion()) {
            String string14 = this.ColorUtils.getString(R.string.MediaBrowserCompatConnectionCallback, this.IsEnabledMessage.IsEnabledMessageCompanion());
            Intrinsics.checkNotNullExpressionValue(string14, "");
            String string15 = this.ColorUtils.getString(R.string.MediaBrowserCompatItemCallback);
            Intrinsics.checkNotNullExpressionValue(string15, "");
            arrayList.add(new Service(string15, string14, R.drawable.WakelockPlusApiCompanion, false, new ServiceNavigationAction(PortabilityListNavigation.INSTANCE, null, ColorUtils, null, 10, null)));
        }
        String string16 = this.ColorUtils.getString(R.string.write);
        Intrinsics.checkNotNullExpressionValue(string16, "");
        String string17 = this.ColorUtils.getString(R.string.AudioAttributesImplApi26Parcelizer);
        Intrinsics.checkNotNullExpressionValue(string17, "");
        arrayList.add(new Service(string17, string16, R.drawable.Messages_gKt, false, new ServiceNavigationAction(ToPixTransactionQrCodeReader.INSTANCE, null, null, null, 14, null)));
        return CollectionsKt.listOf(new ServiceSection(arrayList));
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeSectionFactory
    public final List<IHomeSection> ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String string = this.ColorUtils.getString(R.string.MediaBrowserCompatCallbackHandler);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String strIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        String string2 = this.ColorUtils.getString(R.string.MediaBrowserCompatApi21Impl);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.ColorUtils.getString(R.string.AudioAttributesImplBaseParcelizer);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.ColorUtils.getString(R.string.IconCompatParcelizer);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        List<IHomeSection> listListOf = CollectionsKt.listOf(new BankCardPortabilitySection(string, strIsEnabledMessage, string2, p0, p1, string3, string4));
        int i2 = ICustomTabsCallback + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return listListOf;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalHomeSectionFactory digitalHomeSectionFactory = (DigitalHomeSectionFactory) objArr[0];
        int i = 2 % 2;
        String string = digitalHomeSectionFactory.ColorUtils.getString(R.string.ITrustedWebActivityService_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = digitalHomeSectionFactory.ColorUtils.getString(R.string.ITrustedWebActivityCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = digitalHomeSectionFactory.ColorUtils.getString(R.string.ITrustedWebActivityCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = digitalHomeSectionFactory.ColorUtils.getString(R.string.WakelockPlusApiCodec);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        List listListOf = CollectionsKt.listOf((Object[]) new IHomeSection[]{new TitleSection(string, R.style.ColorUtils), new BannerCardExpandableSection(string2, string3, string4, R.drawable.ICustomTabsCallbackStub)});
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return listListOf;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // br.com.xpinc.financecomponenents.patterns.IHomeSectionFactory
    public final List<IHomeSection> ColorUtilsCompanion(String p0) {
        List<IHomeSection> listIsEnabledMessageCompanion;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        switch (p0.hashCode()) {
            case -2003257134:
                if (p0.equals("banner_section")) {
                    listIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                    i = ICustomTabsCallback + 69;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
                    int i3 = i % 2;
                    int i4 = ICustomTabsCallback + 9;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
                    int i5 = i4 % 2;
                    return listIsEnabledMessageCompanion;
                }
                StringBuilder sb = new StringBuilder("Unknown item: ");
                sb.append(p0);
                throw new RuntimeException(sb.toString());
            case -1722830770:
                if (p0.equals("service_title")) {
                    String string = this.ColorUtils.getString(R.string.MediaBrowserCompatCustomActionResultReceiver);
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    listIsEnabledMessageCompanion = (List) IsEnabledMessageCompanion(fp.AnonymousClass4.ColorUtils(), new Object[]{string, Integer.valueOf(R.style.FlutterError)}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -409789400, 409789400, fp.AnonymousClass4.ColorUtils());
                    int i42 = ICustomTabsCallback + 9;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i42 % 128;
                    int i52 = i42 % 2;
                    return listIsEnabledMessageCompanion;
                }
                StringBuilder sb2 = new StringBuilder("Unknown item: ");
                sb2.append(p0);
                throw new RuntimeException(sb2.toString());
            case -342500282:
                if (p0.equals("shortcut")) {
                    listIsEnabledMessageCompanion = CollectionsKt.listOf(new ShortcutSection(this.IsEnabledMessageCompanion.IsEnabledMessage()));
                    int i422 = ICustomTabsCallback + 9;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i422 % 128;
                    int i522 = i422 % 2;
                    return listIsEnabledMessageCompanion;
                }
                StringBuilder sb22 = new StringBuilder("Unknown item: ");
                sb22.append(p0);
                throw new RuntimeException(sb22.toString());
            case -30168060:
                if (p0.equals("last_transactions_section")) {
                    int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
                    ICustomTabsCallback = i6 % 128;
                    int i7 = i6 % 2;
                    listIsEnabledMessageCompanion = ColorUtils();
                    i = ICustomTabsCallback + 61;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
                    int i32 = i % 2;
                    int i4222 = ICustomTabsCallback + 9;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i4222 % 128;
                    int i5222 = i4222 % 2;
                    return listIsEnabledMessageCompanion;
                }
                StringBuilder sb222 = new StringBuilder("Unknown item: ");
                sb222.append(p0);
                throw new RuntimeException(sb222.toString());
            case 91824785:
                if (p0.equals("assistance_title")) {
                    listIsEnabledMessageCompanion = ColorUtilsCompanion();
                    int i42222 = ICustomTabsCallback + 9;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i42222 % 128;
                    int i52222 = i42222 % 2;
                    return listIsEnabledMessageCompanion;
                }
                StringBuilder sb2222 = new StringBuilder("Unknown item: ");
                sb2222.append(p0);
                throw new RuntimeException(sb2222.toString());
            case 1375004472:
                if (p0.equals("assistance")) {
                    listIsEnabledMessageCompanion = IsEnabledMessage();
                    int i422222 = ICustomTabsCallback + 9;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i422222 % 128;
                    int i522222 = i422222 % 2;
                    return listIsEnabledMessageCompanion;
                }
                StringBuilder sb22222 = new StringBuilder("Unknown item: ");
                sb22222.append(p0);
                throw new RuntimeException(sb22222.toString());
            default:
                StringBuilder sb222222 = new StringBuilder("Unknown item: ");
                sb222222.append(p0);
                throw new RuntimeException(sb222222.toString());
        }
    }

    private static List<IHomeSection> ColorUtils() {
        int i = 2 % 2;
        List<IHomeSection> listListOf = CollectionsKt.listOf(new LastTransactionsSection(LastTransactionsState.Idle.INSTANCE, null, Integer.valueOf(R.string.IEngagementSignalsCallbackStubProxy), 2, null));
        int i2 = ICustomTabsCallback + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
        return listListOf;
    }

    private final List<IHomeSection> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String string = this.ColorUtils.getString(R.string.ITrustedWebActivityServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtils.getString(R.string.ITrustedWebActivityCallbackStub, this.IsEnabledMessage.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.ColorUtils.getString(R.string.ArtificialStackFrames);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        List<IHomeSection> listListOf = CollectionsKt.listOf((Object[]) new IHomeSection[]{new TitleSection(string, R.style.FlutterError), new BannerCardSection(string2, string3, R.drawable.FlutterError)});
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return listListOf;
    }

    private final List<IHomeSection> ColorUtilsCompanion() {
        List<IHomeSection> listEmptyList;
        int i = 2 % 2;
        Object obj = null;
        if (this.IsEnabledMessage.ColorUtils()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            int i2 = ICustomTabsCallback + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 != 0) {
                String string = this.ColorUtils.getString(R.string.RemoteActionCompatParcelizer);
                Intrinsics.checkNotNullExpressionValue(string, "");
                obj.hashCode();
                throw null;
            }
            String string2 = this.ColorUtils.getString(R.string.RemoteActionCompatParcelizer);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            listEmptyList = (List) IsEnabledMessageCompanion(fp.AnonymousClass4.ColorUtils(), new Object[]{string2, Integer.valueOf(R.style.ColorUtils)}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -409789400, 409789400, fp.AnonymousClass4.ColorUtils());
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            return listEmptyList;
        }
        throw null;
    }

    private final List<IHomeSection> IsEnabledMessage() {
        List<IHomeSection> listEmptyList;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        if (this.IsEnabledMessage.ColorUtils()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            int i4 = R.drawable.ToggleMessageCompanion;
            String string = this.ColorUtils.getString(R.string.ITrustedWebActivityServiceStubProxy);
            Intrinsics.checkNotNullExpressionValue(string, "");
            AssistanceSection assistanceSection = new AssistanceSection(i4, string, Assistance.NEED_HELP);
            int i5 = R.drawable.WakelockPlusApiCompanioncodec2;
            String string2 = this.ColorUtils.getString(R.string.ITrustedWebActivityService);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            listEmptyList = CollectionsKt.listOf((Object[]) new AssistanceSection[]{assistanceSection, new AssistanceSection(i5, string2, Assistance.FEEDBACK)});
        }
        int i6 = ICustomTabsCallback + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 21 / 0;
        }
        return listEmptyList;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        List listListOf = CollectionsKt.listOf(new TitleSection((String) objArr[0], ((Number) objArr[1]).intValue()));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return listListOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        r1 = r4.ColorUtils.getString(br.com.xpinc.finance.digitalaccount.R.string.ToggleMessageCompanion);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r4.IsEnabledMessage.ColorUtils() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r4.IsEnabledMessage.ColorUtils() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        r1 = r4.ColorUtils.getString(br.com.xpinc.finance.digitalaccount.R.string.WakelockPlusApi);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        r2 = br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalHomeSectionFactory.WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalHomeSectionFactory.ICustomTabsCallback = r2 % 128;
        r2 = r2 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String Messages_gKt() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalHomeSectionFactory.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalHomeSectionFactory.ICustomTabsCallback = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1b
            br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy r1 = r4.IsEnabledMessage
            boolean r1 = r1.ColorUtils()
            r2 = 15
            int r2 = r2 / 0
            if (r1 != 0) goto L38
            goto L23
        L1b:
            br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy r1 = r4.IsEnabledMessage
            boolean r1 = r1.ColorUtils()
            if (r1 != 0) goto L38
        L23:
            android.content.res.Resources r1 = r4.ColorUtils
            int r2 = br.com.xpinc.finance.digitalaccount.R.string.WakelockPlusApi
            java.lang.String r1 = r1.getString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r2 = br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalHomeSectionFactory.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r2 = r2 + 99
            int r3 = r2 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalHomeSectionFactory.ICustomTabsCallback = r3
            int r2 = r2 % r0
            goto L43
        L38:
            android.content.res.Resources r0 = r4.ColorUtils
            int r1 = br.com.xpinc.finance.digitalaccount.R.string.ToggleMessageCompanion
            java.lang.String r1 = r0.getString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalHomeSectionFactory.Messages_gKt():java.lang.String");
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0011\u0010\b\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/DigitalHomeSectionFactory$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics$AnalyticsGa4;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics$AnalyticsGa4;", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ICustomTabsCallbackDefault + 55;
        CoroutineDebuggingKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeSectionFactory
    public final List<IHomeSection> FlutterError() {
        return (List) IsEnabledMessageCompanion(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), 622085089, -622085088, fp.AnonymousClass4.ColorUtils());
    }

    private static List<IHomeSection> FlutterError(String p0, int p1) {
        return (List) IsEnabledMessageCompanion(fp.AnonymousClass4.ColorUtils(), new Object[]{p0, Integer.valueOf(p1)}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), -409789400, 409789400, fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ String FlutterError(DigitalHomeSectionFactory digitalHomeSectionFactory) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(digitalHomeSectionFactory);
            obj.hashCode();
            throw null;
        }
        String strColorUtilsCompanion = ColorUtilsCompanion(digitalHomeSectionFactory);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }
}
