package br.com.xpinc.stock.trading.stoptrading.domain;

import android.content.res.Resources;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.trading.stoptrading.R;
import br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeRepository;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopType;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import com.dynatrace.android.agent.Global;
import io.reactivex.Single;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0083\u0001\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010\u001e\u001a\u0004\u0018\u00010 2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010!Ja\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u001bH\u0016¢\u0006\u0004\b$\u0010%Jk\u0010)\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u001bH\u0016¢\u0006\u0004\b)\u0010*J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020+0\"H\u0016¢\u0006\u0004\b$\u0010,R\u0014\u0010-\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00101R\u0016\u0010/\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00102"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeInteractorImpl;", "Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeInteractor;", "Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepository;", "p0", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p1", "Landroid/content/res/Resources;", "p2", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p3", "<init>", "(Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/environment/Environments;)V", "", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "", "p4", "Ljava/util/Date;", "p5", "p6", "p7", "p8", "p9", "p10", "Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;", "p11", "", "p12", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(DLbr/com/xpinc/stock/exchange/domain/model/TradeModule;Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Lbr/com/xpinc/stock/exchange/domain/model/Side;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;DDLbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;Z)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;DD)Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "()Ljava/util/List;", "FlutterError", "Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepository;", "ColorUtils", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/mobile/commons/environment/Environments;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingStopTradeInteractorImpl implements StockTradingStopTradeInteractor {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RemoteConfigRepository IsEnabledMessage;
    private final Resources ColorUtilsCompanion;
    private final StockTradingStopTradeRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Environments ColorUtils;

    @Inject
    public StockTradingStopTradeInteractorImpl(StockTradingStopTradeRepository stockTradingStopTradeRepository, RemoteConfigRepository remoteConfigRepository, Resources resources, Environments environments) {
        Intrinsics.checkNotNullParameter(stockTradingStopTradeRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(environments, "");
        this.FlutterError = stockTradingStopTradeRepository;
        this.IsEnabledMessage = remoteConfigRepository;
        this.ColorUtilsCompanion = resources;
        this.ColorUtils = environments;
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractor
    public final Single<String> ColorUtilsCompanion(double p0, TradeModule p1, OrderTimeInForce p2, Side p3, String p4, Date p5, String p6, Double p7, Double p8, double p9, double p10, StockTradingStopType p11, boolean p12) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p6, "");
        Intrinsics.checkNotNullParameter(p11, "");
        Single<String> singleFlutterError = this.FlutterError.FlutterError(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        int i4 = IsEnabledMessageCompanion + 49;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        if (br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r8.ColorUtils) == br.com.xpinc.stock.commons.p000enum.PlatformBrand.FlutterError) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return new br.com.xpinc.stock.widget.overview.model.OverviewInfoView(br.com.xpinc.stock.trading.stoptrading.R.string.IPostMessageServiceStubProxy, br.com.xpinc.stock.trading.stoptrading.R.string.IPostMessageService, br.com.xpinc.stock.trading.stoptrading.R.color.ColorUtilsCompanion, br.com.xpinc.stock.trading.stoptrading.R.drawable.IsEnabledMessage, false, 16, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r8.ColorUtils) == br.com.xpinc.stock.commons.p000enum.PlatformBrand.FlutterError) goto L13;
     */
    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.stock.widget.overview.model.OverviewInfoView ColorUtilsCompanion(br.com.xpinc.stock.exchange.domain.model.Side r9, double r10, double r12) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractorImpl.IsEnabledMessageCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractorImpl.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            br.com.xpinc.stock.exchange.domain.model.Side r1 = br.com.xpinc.stock.exchange.domain.model.Side.SELL
            if (r9 != r1) goto L5b
            int r9 = br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractorImpl.IsEnabledMessageCompanion
            int r1 = r9 + 73
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractorImpl.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 <= 0) goto L5b
            int r9 = r9 + 33
            int r10 = r9 % 128
            br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractorImpl.WakelockPlusApiCompanion = r10
            int r9 = r9 % r0
            if (r9 != 0) goto L3c
            br.com.xpinc.stock.commons.enum.PlatformBrand$Companion r9 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.INSTANCE
            br.com.xpinc.mobile.commons.environment.Environments r9 = r8.ColorUtils
            br.com.xpinc.stock.commons.enum.PlatformBrand r9 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r9)
            br.com.xpinc.stock.commons.enum.PlatformBrand r10 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.FlutterError
            r11 = 15
            int r11 = r11 / 0
            if (r9 != r10) goto L5b
            goto L48
        L3c:
            br.com.xpinc.stock.commons.enum.PlatformBrand$Companion r9 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.INSTANCE
            br.com.xpinc.mobile.commons.environment.Environments r9 = r8.ColorUtils
            br.com.xpinc.stock.commons.enum.PlatformBrand r9 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r9)
            br.com.xpinc.stock.commons.enum.PlatformBrand r10 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.FlutterError
            if (r9 != r10) goto L5b
        L48:
            int r1 = br.com.xpinc.stock.trading.stoptrading.R.string.IPostMessageServiceStubProxy
            int r2 = br.com.xpinc.stock.trading.stoptrading.R.string.IPostMessageService
            int r3 = br.com.xpinc.stock.trading.stoptrading.R.color.ColorUtilsCompanion
            int r4 = br.com.xpinc.stock.trading.stoptrading.R.drawable.IsEnabledMessage
            br.com.xpinc.stock.widget.overview.model.OverviewInfoView r9 = new br.com.xpinc.stock.widget.overview.model.OverviewInfoView
            r5 = 0
            r6 = 16
            r7 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            goto L5c
        L5b:
            r9 = 0
        L5c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractorImpl.ColorUtilsCompanion(br.com.xpinc.stock.exchange.domain.model.Side, double, double):br.com.xpinc.stock.widget.overview.model.OverviewInfoView");
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractor
    public final List<OverviewItem> IsEnabledMessageCompanion(String p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, boolean p8) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p5, "");
        Intrinsics.checkNotNullParameter(p6, "");
        Intrinsics.checkNotNullParameter(p7, "");
        String string = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        OverviewItem overviewItem = new OverviewItem(string, false, p0, false);
        String string2 = this.ColorUtilsCompanion.getString(R.string.IPostMessageService_Parcel);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        OverviewItem overviewItem2 = new OverviewItem(string2, false, p1, false);
        String string3 = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityCallbackStub);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        List<OverviewItem> listMutableListOf = CollectionsKt.mutableListOf(overviewItem, overviewItem2, new OverviewItem(string3, false, p2, false));
        boolean zBooleanValue = ((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, new Object[]{p3}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue();
        String str2 = Global.HYPHEN;
        if (zBooleanValue) {
            String string4 = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityCallbackDefault);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            if (p3 == null) {
                int i2 = WakelockPlusApiCompanion;
                int i3 = i2 + 33;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i4 = i2 + 101;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                str = Global.HYPHEN;
            } else {
                str = p3;
            }
            listMutableListOf.add(new OverviewItem(string4, false, str, false));
        }
        if (((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, new Object[]{p4}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue()) {
            int i6 = IsEnabledMessageCompanion + 13;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            String string5 = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityCallback_Parcel);
            Intrinsics.checkNotNullExpressionValue(string5, "");
            if (p4 != null) {
                str2 = p4;
            }
            listMutableListOf.add(new OverviewItem(string5, false, str2, false));
        }
        OverviewItem[] overviewItemArr = new OverviewItem[4];
        String string6 = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityService);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        overviewItemArr[0] = new OverviewItem(string6, false, p5, false);
        String string7 = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityCallback);
        Intrinsics.checkNotNullExpressionValue(string7, "");
        String string8 = this.ColorUtilsCompanion.getString(p8 ? R.string.IEngagementSignalsCallback : R.string.ICustomTabsServiceStub);
        Intrinsics.checkNotNull(string8);
        overviewItemArr[1] = new OverviewItem(string7, false, string8, false);
        String string9 = this.ColorUtilsCompanion.getString(R.string.ITrustedWebActivityCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string9, "");
        overviewItemArr[2] = new OverviewItem(string9, false, p6, false);
        String string10 = this.ColorUtilsCompanion.getString(R.string.IPostMessageServiceStub);
        Intrinsics.checkNotNullExpressionValue(string10, "");
        overviewItemArr[3] = new OverviewItem(string10, false, p7, true);
        listMutableListOf.addAll(CollectionsKt.mutableListOf(overviewItemArr));
        return listMutableListOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ff A[PHI: r3
      0x00ff: PHI (r3v17 java.lang.String) = (r3v16 java.lang.String), (r3v21 java.lang.String) binds: [B:17:0x00fd, B:14:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0109 A[PHI: r3
      0x0109: PHI (r3v19 java.lang.String) = (r3v16 java.lang.String), (r3v21 java.lang.String) binds: [B:17:0x00fd, B:14:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList<br.com.xpinc.stock.widget.feedback.model.FeedbackInfo> IsEnabledMessage(java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, boolean r35) {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractorImpl.IsEnabledMessage(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):java.util.ArrayList");
    }

    @Override // br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractor
    public final List<BottomSheetOption> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String string = OrderTimeInForce.DAY.toString();
        String string2 = this.ColorUtilsCompanion.getString(R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        BottomSheetOption bottomSheetOption = new BottomSheetOption(string2, string3, string, null, true, null, null, 104, null);
        String string4 = OrderTimeInForce.GOOD_TILL_DATE.toString();
        String string5 = this.ColorUtilsCompanion.getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        String string6 = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        BottomSheetOption bottomSheetOption2 = new BottomSheetOption(string5, string6, string4, null, false, null, null, 120, null);
        String string7 = OrderTimeInForce.GOOD_TILL_CANCEL.toString();
        String string8 = this.ColorUtilsCompanion.getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string8, "");
        String string9 = this.ColorUtilsCompanion.getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string9, "");
        List<BottomSheetOption> listListOf = CollectionsKt.listOf((Object[]) new BottomSheetOption[]{bottomSheetOption, bottomSheetOption2, new BottomSheetOption(string8, string9, string7, null, false, null, null, 120, null)});
        int i2 = WakelockPlusApiCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return listListOf;
    }
}
