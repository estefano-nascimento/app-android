package br.com.xpinc.financeui.bankcontacts.contacts.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceChooseTypeHostDeeplink;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.BankTransferContactsLobbyType;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.HeaderLobbyOptionsVO;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.LobbyNavigation;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.PixNavType;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO;
import br.com.xpinc.financeui.bankcontacts.contacts.model.BetweenMyAccountsText;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsUIModel;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/IBankContactsUIModel;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "p1", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p2", "", "p3", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;Ljava/lang/String;)V", "Lbr/com/xpinc/financeui/bankcontacts/contacts/model/BetweenMyAccountsText;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/model/BetweenMyAccountsText;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/HeaderLobbyOptionsVO;", "IsEnabledMessage", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/HeaderLobbyOptionsVO;", "ColorUtils", "FlutterError", "Landroid/content/res/Resources;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/BankTransferContactsLobbyType;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsUIModel implements IBankContactsUIModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Resources IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IRunningAppStrategy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BankTransferContactsLobbyType ColorUtils;

    @Inject
    public BankContactsUIModel(Resources resources, BankTransferContactsLobbyType bankTransferContactsLobbyType, IRunningAppStrategy iRunningAppStrategy, String str) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(bankTransferContactsLobbyType, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = resources;
        this.ColorUtils = bankTransferContactsLobbyType;
        this.IsEnabledMessageCompanion = iRunningAppStrategy;
        this.ColorUtilsCompanion = str;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/BankContactsUIModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.financeui.bankcontacts.contacts.presentation.IBankContactsUIModel
    public final BetweenMyAccountsText IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String string = this.IsEnabledMessage.getString(R.string.FlutterError, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.IsEnabledMessage.getString(R.string.ICustomTabsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        BetweenMyAccountsText betweenMyAccountsText = new BetweenMyAccountsText(string, string2);
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return betweenMyAccountsText;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.contacts.presentation.IBankContactsUIModel
    public final HeaderLobbyOptionsVO IsEnabledMessage() {
        HeaderLobbyOptionsVO headerLobbyOptionsVOColorUtils;
        int i = 2 % 2;
        if (Intrinsics.areEqual(this.ColorUtils, BankTransferContactsLobbyType.Pix.INSTANCE)) {
            headerLobbyOptionsVOColorUtils = FlutterError();
        } else {
            if (!Intrinsics.areEqual(r1, BankTransferContactsLobbyType.Transference.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i2 = ToggleMessageCompanion + 9;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            headerLobbyOptionsVOColorUtils = ColorUtils();
        }
        int i4 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 37 / 0;
        }
        return headerLobbyOptionsVOColorUtils;
    }

    private final HeaderLobbyOptionsVO ColorUtils() {
        int i = 2 % 2;
        String string = this.IsEnabledMessage.getString(R.string.IEngagementSignalsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.IsEnabledMessage.getString(R.string.ICustomTabsCallbackStub);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.IsEnabledMessage.getString(R.string.ICustomTabsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        TransferOptionsVO transferOptionsVO = new TransferOptionsVO(string2, string3, new LobbyNavigation.UsingDeeplink(new TransferenceChooseTypeHostDeeplink(this.ColorUtilsCompanion, 0).ColorUtilsCompanion()), R.drawable.Messages_gKt, R.color.IsEnabledMessageCompanion);
        String string4 = this.IsEnabledMessage.getString(R.string.ICustomTabsServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        String string5 = this.IsEnabledMessage.getString(R.string.ICustomTabsCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        HeaderLobbyOptionsVO headerLobbyOptionsVO = new HeaderLobbyOptionsVO(string, CollectionsKt.listOf((Object[]) new TransferOptionsVO[]{transferOptionsVO, new TransferOptionsVO(string4, string5, new LobbyNavigation.UsingDeeplink(new TransferenceChooseTypeHostDeeplink(this.ColorUtilsCompanion, 1).ColorUtilsCompanion()), R.drawable.ColorUtilsCompanion, R.color.IsEnabledMessageCompanion)}), true);
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return headerLobbyOptionsVO;
    }

    private final HeaderLobbyOptionsVO FlutterError() {
        int i = 2 % 2;
        String string = this.IsEnabledMessage.getString(R.string._CREATION);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.IsEnabledMessage.getString(R.string.ICustomTabsService_Parcel);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.IsEnabledMessage.getString(R.string.IEngagementSignalsCallback);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.IsEnabledMessage.getString(R.string.ICustomTabsService);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        String string5 = this.IsEnabledMessage.getString(R.string.CoroutineDebuggingKt);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        HeaderLobbyOptionsVO headerLobbyOptionsVO = new HeaderLobbyOptionsVO(string, CollectionsKt.listOf((Object[]) new TransferOptionsVO[]{new TransferOptionsVO(string2, string3, new LobbyNavigation.UsingPixHandler(PixNavType.Key), R.drawable.IsEnabledMessageCompanion, R.color.ColorUtilsCompanion), new TransferOptionsVO(string4, string5, new LobbyNavigation.UsingPixHandler(PixNavType.Account), R.drawable.ColorUtilsCompanion, R.color.ColorUtilsCompanion)}), false, 4, null);
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 73 / 0;
        }
        return headerLobbyOptionsVO;
    }

    static {
        int i = Messages_gKt + 99;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
