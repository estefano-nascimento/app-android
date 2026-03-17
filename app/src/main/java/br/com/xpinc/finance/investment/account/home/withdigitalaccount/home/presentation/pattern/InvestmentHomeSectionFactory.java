package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.pattern;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.investment.account.home.R;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.IInvestmentAccountHomeSectionFactory;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeAction;
import br.com.xpinc.finance.navigations.deeplinks.transference.WithdrawalLobbyDeeplink;
import br.com.xpinc.financecomponenents.recycler.home.model.Assistance;
import br.com.xpinc.financecomponenents.recycler.home.model.AssistanceSection;
import br.com.xpinc.financecomponenents.recycler.home.model.BankCardSection;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.financecomponenents.recycler.home.model.Shortcut;
import br.com.xpinc.financecomponenents.recycler.home.model.ShortcutSection;
import br.com.xpinc.financecomponenents.recycler.home.model.TitleSection;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionItemAction;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionSectionMenu;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionSectionMenuItem;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0011J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0015J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/pattern/InvestmentHomeSectionFactory;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/IInvestmentAccountHomeSectionFactory;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p1", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p2", "", "p3", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;Ljava/lang/String;)V", "", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/util/List;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "ColorUtilsCompanion", "(Ljava/lang/String;I)Ljava/util/List;", "()Ljava/util/List;", "FlutterError", "ColorUtils", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)Ljava/lang/String;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentHomeSectionFactory implements IInvestmentAccountHomeSectionFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IRunningAppStrategy FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SelectedFlavor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources ColorUtils;

    @Inject
    public InvestmentHomeSectionFactory(Resources resources, SelectedFlavor selectedFlavor, IRunningAppStrategy iRunningAppStrategy, String str) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = resources;
        this.IsEnabledMessageCompanion = selectedFlavor;
        this.FlutterError = iRunningAppStrategy;
        this.IsEnabledMessage = str;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/pattern/InvestmentHomeSectionFactory$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.IInvestmentAccountHomeSectionFactory
    public final List<IHomeSection> IsEnabledMessage(String str) {
        List<IHomeSection> listColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        switch (str.hashCode()) {
            case -1722830770:
                if (str.equals("service_title")) {
                    int i4 = ToggleMessage + 19;
                    ToggleMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        String string = this.ColorUtils.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        listColorUtilsCompanion = ColorUtilsCompanion(string, R.style.FlutterError);
                        int i5 = 19 / 0;
                    } else {
                        String string2 = this.ColorUtils.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        Intrinsics.checkNotNullExpressionValue(string2, "");
                        listColorUtilsCompanion = ColorUtilsCompanion(string2, R.style.FlutterError);
                    }
                    int i6 = ToggleMessage + 21;
                    ToggleMessageCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        return listColorUtilsCompanion;
                    }
                    int i7 = 5 / 2;
                    return listColorUtilsCompanion;
                }
                break;
            case -1399637577:
                if (str.equals("transaction_title")) {
                    String string3 = this.ColorUtils.getString(R.string.ICustomTabsCallback);
                    Intrinsics.checkNotNullExpressionValue(string3, "");
                    return ColorUtilsCompanion(string3, R.style.FlutterError);
                }
                break;
            case -342500282:
                if (!(!str.equals("shortcut"))) {
                    return FlutterError();
                }
                break;
            case 3198785:
                if (str.equals("help")) {
                    int i8 = ToggleMessage + 7;
                    ToggleMessageCompanion = i8 % 128;
                    if (i8 % 2 != 0) {
                        return IsEnabledMessage();
                    }
                    IsEnabledMessage();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                break;
            case 577082655:
                if (str.equals("shortcut_title")) {
                    String string4 = this.ColorUtils.getString(R.string.WakelockPlusApiCompanioncodec2);
                    Intrinsics.checkNotNullExpressionValue(string4, "");
                    return ColorUtilsCompanion(string4, R.style.FlutterError);
                }
                break;
            case 1564418010:
                if (str.equals("help_title")) {
                    int i9 = ToggleMessage + 63;
                    ToggleMessageCompanion = i9 % 128;
                    if (i9 % 2 != 0) {
                        String string5 = this.ColorUtils.getString(R.string.ToggleMessage);
                        Intrinsics.checkNotNullExpressionValue(string5, "");
                        return ColorUtilsCompanion(string5, R.style.ColorUtils);
                    }
                    String string6 = this.ColorUtils.getString(R.string.ToggleMessage);
                    Intrinsics.checkNotNullExpressionValue(string6, "");
                    int i10 = 21 / 0;
                    return ColorUtilsCompanion(string6, R.style.ColorUtils);
                }
                break;
            case 2141246174:
                if (str.equals("transaction")) {
                    List<IHomeSection> listColorUtils = ColorUtils();
                    int i11 = ToggleMessage + 63;
                    ToggleMessageCompanion = i11 % 128;
                    int i12 = i11 % 2;
                    return listColorUtils;
                }
                break;
        }
        throw new RuntimeException("Unknown item");
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.IInvestmentAccountHomeSectionFactory
    public final List<IHomeSection> IsEnabledMessage(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String string = this.ColorUtils.getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtils.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        List<IHomeSection> listListOf = CollectionsKt.listOf((Object[]) new IHomeSection[]{new TitleSection(IsEnabledMessageCompanion(this.IsEnabledMessageCompanion), R.style.ColorUtils), new TitleSection(string, R.style.ColorUtilsCompanion), new BankCardSection(string2, p0, p1)});
        int i2 = ToggleMessage + 27;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return listListOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static List<IHomeSection> ColorUtilsCompanion(String p0, int p1) {
        int i = 2 % 2;
        List<IHomeSection> listListOf = CollectionsKt.listOf(new TitleSection(p0, p1));
        int i2 = ToggleMessageCompanion + 55;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return listListOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final List<IHomeSection> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = R.drawable.ColorUtils;
        String string = this.ColorUtils.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        List<IHomeSection> listListOf = CollectionsKt.listOf(new AssistanceSection(i2, string, Assistance.NEED_HELP));
        int i3 = ToggleMessageCompanion + 93;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return listListOf;
    }

    private final List<IHomeSection> FlutterError() {
        int i = 2 % 2;
        int i2 = R.drawable.ToggleMessageCompanion;
        String string = this.ColorUtils.getString(R.string.ICustomTabsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        List listMutableListOf = CollectionsKt.mutableListOf(new Shortcut(i2, string, new InvestmentAccountHomeAction.OnShortCut.TransferenceClicked(new WithdrawalLobbyDeeplink(this.IsEnabledMessage).FlutterError())));
        if (this.IsEnabledMessageCompanion.IsEnabledMessage() != Flavor.Messages_gKt) {
            int i3 = R.drawable.WakelockPlusApiCompanion;
            String string2 = this.ColorUtils.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            listMutableListOf.add(new Shortcut(i3, string2, new InvestmentAccountHomeAction.OnShortCut.InvestmentClicked(this.FlutterError.ColorUtilsCompanion())));
            int i4 = ToggleMessage + 89;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        List<IHomeSection> listListOf = CollectionsKt.listOf(new ShortcutSection(listMutableListOf));
        int i6 = ToggleMessage + 37;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return listListOf;
    }

    private final List<IHomeSection> ColorUtils() {
        int i = 2 % 2;
        String[] stringArray = this.ColorUtils.getStringArray(R.array.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(stringArray, "");
        String str = stringArray[0];
        Intrinsics.checkNotNullExpressionValue(str, "");
        TransactionSectionMenuItem transactionSectionMenuItem = new TransactionSectionMenuItem(str, R.drawable.ToggleMessage, TransactionItemAction.OnStatementMenuClicked.INSTANCE);
        String str2 = stringArray[1];
        Intrinsics.checkNotNullExpressionValue(str2, "");
        TransactionSectionMenuItem transactionSectionMenuItem2 = new TransactionSectionMenuItem(str2, R.drawable.IsEnabledMessageCompanion, TransactionItemAction.OnSchedulingMenuClicked.INSTANCE);
        String str3 = stringArray[2];
        Intrinsics.checkNotNullExpressionValue(str3, "");
        List<IHomeSection> listListOf = CollectionsKt.listOf(new TransactionSectionMenu(CollectionsKt.listOf((Object[]) new TransactionSectionMenuItem[]{transactionSectionMenuItem, transactionSectionMenuItem2, new TransactionSectionMenuItem(str3, R.drawable.ColorUtilsCompanion, TransactionItemAction.OnReceiptsMenuClicked.INSTANCE)})));
        int i2 = ToggleMessage + 105;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return listListOf;
        }
        throw null;
    }

    private final String IsEnabledMessageCompanion(SelectedFlavor p0) {
        int i = 2 % 2;
        if (p0.IsEnabledMessage() != Flavor.WakelockPlusApiCompanioncodec2) {
            int i2 = ToggleMessage + 121;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String string = this.ColorUtils.getString(R.string.ColorUtilsCompanion);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.ColorUtils.getString(R.string.CoroutineDebuggingKt);
        Intrinsics.checkNotNull(string2);
        int i4 = ToggleMessageCompanion + 17;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return string2;
    }

    static {
        int i = IsEnabledMessage + 43;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            int i2 = 70 / 0;
        }
    }
}
