package br.com.xpinc.stock.trading.basetrade.domain;

import android.content.res.Resources;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.p000enum.PlatformBrand;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepository;
import br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt;
import br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJU\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J_\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001c\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0003\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010\u001c\u001a\u00020%H\u0016¢\u0006\u0004\b\u001c\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'R\u0014\u0010#\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010,"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractorImpl;", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractor;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p0", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p1", "Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepository;", "p2", "Landroid/content/res/Resources;", "p3", "<init>", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/mobile/commons/environment/Environments;Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepository;Landroid/content/res/Resources;)V", "", "", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "Ljava/util/Date;", "p4", "p5", "Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;", "p6", "p7", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;DLbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Ljava/lang/String;Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;Ljava/lang/String;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;DLbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Ljava/util/Date;Ljava/lang/String;Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;Ljava/lang/String;)Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;DD)Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/util/List;", "", "IsEnabledMessageCompanion", "()Z", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepository;", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBaseTradeInteractorImpl implements StockBaseTradeInteractor {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private final StockBaseTradeRepository ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Environments ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Resources FlutterError;

    @Inject
    public StockBaseTradeInteractorImpl(RemoteConfigRepository remoteConfigRepository, Environments environments, StockBaseTradeRepository stockBaseTradeRepository, Resources resources) {
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(environments, "");
        Intrinsics.checkNotNullParameter(stockBaseTradeRepository, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessage = remoteConfigRepository;
        this.ColorUtilsCompanion = environments;
        this.ColorUtils = stockBaseTradeRepository;
        this.FlutterError = resources;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor
    public final List<OverviewItem> ColorUtils(String p0, String p1, double p2, OrderTimeInForce p3, Date p4, String p5, StockBaseTradeTypeEnum p6, String p7) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p5, "");
        Intrinsics.checkNotNullParameter(p6, "");
        Intrinsics.checkNotNullParameter(p7, "");
        String string = this.FlutterError.getString(R.string.RemoteActionCompatParcelizer);
        Intrinsics.checkNotNullExpressionValue(string, "");
        OverviewItem overviewItem = new OverviewItem(string, false, p0, false);
        String string2 = this.FlutterError.getString(R.string.INotificationSideChannelStub);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        OverviewItem overviewItem2 = new OverviewItem(string2, false, p1, false);
        String string3 = this.FlutterError.getString(R.string.read);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        List<OverviewItem> listMutableListOf = CollectionsKt.mutableListOf(overviewItem, overviewItem2, new OverviewItem(string3, false, String.valueOf((int) p2), false));
        String string4 = this.FlutterError.getString(R.string.INotificationSideChannelStubProxy);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        String string5 = this.FlutterError.getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        listMutableListOf.add(new OverviewItem(string4, false, string5, false));
        String string6 = this.FlutterError.getString(R.string.write);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        listMutableListOf.add(new OverviewItem(string6, false, StockBaseTradeMapperKt.IsEnabledMessage(p3, this.FlutterError), false));
        if (p3 == OrderTimeInForce.GOOD_TILL_DATE) {
            String string7 = this.FlutterError.getString(R.string.INotificationSideChannelDefault);
            Intrinsics.checkNotNullExpressionValue(string7, "");
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            listMutableListOf.add(new OverviewItem(string7, false, (String) KotlinExtensionsKt.ColorUtils(399050292, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -399050287, new Object[]{p4, "dd/MM/yyyy"}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()), false));
            int i2 = IsEnabledMessageCompanion + 65;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        if (!Intrinsics.areEqual(p7, "FUTURE")) {
            String string8 = this.FlutterError.getString(R.string.INotificationSideChannel_Parcel);
            Intrinsics.checkNotNullExpressionValue(string8, "");
            listMutableListOf.add(new OverviewItem(string8, false, p5, true));
            int i4 = IsEnabledMessageCompanion + 5;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return listMutableListOf;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor
    public final ArrayList<FeedbackInfo> FlutterError(String p0, String p1, double p2, OrderTimeInForce p3, Date p4, String p5, StockBaseTradeTypeEnum p6, String p7) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p5, "");
        Intrinsics.checkNotNullParameter(p6, "");
        Intrinsics.checkNotNullParameter(p7, "");
        String string = this.FlutterError.getString(R.string.RemoteActionCompatParcelizer);
        Intrinsics.checkNotNullExpressionValue(string, "");
        FeedbackInfo feedbackInfo = new FeedbackInfo(string, p0);
        String string2 = this.FlutterError.getString(R.string.INotificationSideChannelStub);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        FeedbackInfo feedbackInfo2 = new FeedbackInfo(string2, p1);
        String string3 = this.FlutterError.getString(R.string.read);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        ArrayList<FeedbackInfo> arrayListArrayListOf = CollectionsKt.arrayListOf(feedbackInfo, feedbackInfo2, new FeedbackInfo(string3, String.valueOf((int) p2)));
        String string4 = this.FlutterError.getString(R.string.INotificationSideChannelStubProxy);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        String string5 = this.FlutterError.getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        arrayListArrayListOf.add(new FeedbackInfo(string4, string5));
        String string6 = this.FlutterError.getString(R.string.write);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        arrayListArrayListOf.add(new FeedbackInfo(string6, StockBaseTradeMapperKt.IsEnabledMessage(p3, this.FlutterError)));
        if (p3 == OrderTimeInForce.GOOD_TILL_DATE) {
            String string7 = this.FlutterError.getString(R.string.INotificationSideChannelDefault);
            Intrinsics.checkNotNullExpressionValue(string7, "");
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            arrayListArrayListOf.add(new FeedbackInfo(string7, (String) KotlinExtensionsKt.ColorUtils(399050292, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -399050287, new Object[]{p4, "dd/MM/yyyy"}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())));
            int i2 = ToggleMessage + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        if (!Intrinsics.areEqual(p7, "FUTURE")) {
            String string8 = this.FlutterError.getString(R.string.INotificationSideChannel_Parcel);
            Intrinsics.checkNotNullExpressionValue(string8, "");
            arrayListArrayListOf.add(new FeedbackInfo(string8, p5));
        }
        int i4 = ToggleMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return arrayListArrayListOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor
    public final OverviewInfoView FlutterError(Side p0, double p1, double p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 == Side.BUY && this.IsEnabledMessage.ICustomTabsService()) {
            int i2 = ToggleMessage + 121;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PlatformBrand.Companion companion = PlatformBrand.INSTANCE;
            if (PlatformBrand.Companion.FlutterError(this.ColorUtilsCompanion) == PlatformBrand.IsEnabledMessageCompanion) {
                return new OverviewInfoView(R.string.INotificationSideChannel, R.string.ITrustedWebActivityService_Parcel, R.attr.IsEnabledMessageCompanion, R.drawable.IsEnabledMessage, false, 16, null);
            }
        }
        if (p0 == Side.SELL && p1 > p2) {
            int i4 = IsEnabledMessageCompanion + 59;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                PlatformBrand.Companion companion2 = PlatformBrand.INSTANCE;
                PlatformBrand.Companion.FlutterError(this.ColorUtilsCompanion);
                PlatformBrand platformBrand = PlatformBrand.FlutterError;
                throw null;
            }
            PlatformBrand.Companion companion3 = PlatformBrand.INSTANCE;
            if (PlatformBrand.Companion.FlutterError(this.ColorUtilsCompanion) == PlatformBrand.FlutterError) {
                OverviewInfoView overviewInfoView = new OverviewInfoView(R.string.ITrustedWebActivityServiceStub, R.string.ITrustedWebActivityServiceStubProxy, R.attr.FlutterError, R.drawable.ColorUtilsCompanion, false, 16, null);
                int i5 = ToggleMessage + 5;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return overviewInfoView;
            }
        }
        return null;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor
    public final List<BottomSheetOption> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        if (this.IsEnabledMessage.IsEnabledMessage("stocks_show_market_trading")) {
            String string = this.FlutterError.getString(R.string.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string, "");
            arrayList.add(new BottomSheetOption(string, null, "MARKET_TRADING", null, false, null, null, 106, null));
        }
        String string2 = this.FlutterError.getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        BottomSheetOption bottomSheetOption = new BottomSheetOption(string2, null, "SIMPLE_TRADING", null, true, null, null, 106, null);
        String string3 = this.FlutterError.getString(R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        arrayList.addAll(CollectionsKt.listOf((Object[]) new BottomSheetOption[]{bottomSheetOption, new BottomSheetOption(string3, null, "TURBO_TRADING", null, false, null, null, 106, null)}));
        if (this.IsEnabledMessage.IsEnabledMessage("stocks_show_stop_trading")) {
            String string4 = this.FlutterError.getString(R.string.WakelockPlusApi);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            arrayList.add(new BottomSheetOption(string4, null, "STOP_LOSS_TRADING", null, false, null, null, 106, null));
        }
        if (this.IsEnabledMessage.IsEnabledMessage("stocks_show_term_trading")) {
            int i2 = ToggleMessage + 11;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.areEqual(p0, "FUTURE");
                throw null;
            }
            if (!Intrinsics.areEqual(p0, "FUTURE")) {
                String string5 = this.FlutterError.getString(R.string.Messages_gKt);
                Intrinsics.checkNotNullExpressionValue(string5, "");
                arrayList.add(new BottomSheetOption(string5, null, "TERM_TRADING", null, false, null, null, 106, null));
            }
        }
        int i3 = ToggleMessage + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 66 / 0;
        }
        return arrayList;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        if (!this.IsEnabledMessage.IsEnabledMessage("stocks_show_market_trading")) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 73;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 1;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 6 / 0;
            }
            return false;
        }
        boolean zIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        if (!(!zIsEnabledMessage)) {
            this.ColorUtils.ColorUtils();
        }
        int i7 = ToggleMessage + 11;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return zIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.IsEnabledMessage("stocks_flutter_trading_settings_is_enabled");
        }
        this.IsEnabledMessage.IsEnabledMessage("stocks_flutter_trading_settings_is_enabled");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor
    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.IsEnabledMessage("stocks_show_simple_trading_flutter");
        }
        this.IsEnabledMessage.IsEnabledMessage("stocks_show_simple_trading_flutter");
        throw null;
    }
}
