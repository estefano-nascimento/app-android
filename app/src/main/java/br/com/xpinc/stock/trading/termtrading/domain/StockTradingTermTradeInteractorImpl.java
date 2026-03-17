package br.com.xpinc.stock.trading.termtrading.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.termtrading.R;
import br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepository;
import br.com.xpinc.stock.trading.termtrading.data.model.SendTermOrderResponse;
import br.com.xpinc.stock.trading.termtrading.data.model.StockTradingTermTradeListResponse;
import br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTrade;
import br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTradeKt;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import io.grpc.SynchronizationContext;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JM\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJW\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020 0\u001fj\b\u0012\u0004\u0012\u00020 `!2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010&R\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010'"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractorImpl;", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractor;", "Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepository;", "p0", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p1", "Landroid/content/res/Resources;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "<init>", "(Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepository;Lbr/com/xpinc/mobile/commons/environment/Environments;Landroid/content/res/Resources;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTrade;", "FlutterError", "(Ljava/lang/String;DD)Lio/reactivex/Single;", "", "ColorUtils", "(JDD)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "p4", "p5", "p6", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepository;", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermTradeInteractorImpl implements StockTradingTermTradeInteractor {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Environments IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockTradingTermTradeRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfigRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i5);
        int i9 = (~(i7 | i2)) | i8;
        int i10 = ~i5;
        int i11 = ~(i10 | i3);
        int i12 = i8 | i11 | (~(i10 | i2));
        int i13 = (~((~i2) | i10)) | i8 | i11;
        int i14 = i3 + i5 + i6 + ((-369695973) * i4) + (1794320298 * i);
        int i15 = i14 * i14;
        int i16 = ((-1820121865) * i3) + 1478230016 + (776760710 * i5) + ((-1698084721) * i9) + ((-1731255050) * i12) + (865627525 * i13) + ((-88866816) * i6) + (217841664 * i4) + ((-410517504) * i) + ((-175177728) * i15);
        int i17 = ((i3 * 1872133577) - 2052485254) + (i5 * 1872135674) + (i9 * 2097) + (i12 * (-1398)) + (i13 * 699) + (i6 * 1872134975) + (i4 * (-1328892763)) + (i * (-1296121642)) + (i15 * (-1691287552));
        return i16 + ((i17 * i17) * (-1729036288)) != 1 ? ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public StockTradingTermTradeInteractorImpl(StockTradingTermTradeRepository stockTradingTermTradeRepository, Environments environments, Resources resources, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(stockTradingTermTradeRepository, "");
        Intrinsics.checkNotNullParameter(environments, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.IsEnabledMessageCompanion = stockTradingTermTradeRepository;
        this.IsEnabledMessage = environments;
        this.ColorUtilsCompanion = resources;
        this.FlutterError = remoteConfigRepository;
    }

    private static final List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor
    public final Single<List<StockTradingTermTrade>> FlutterError(String p0, double p1, double p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<List<StockTradingTermTradeListResponse>> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessage = StockTradingTermTradeInteractorImpl.IsEnabledMessage((List) obj);
                int i5 = IsEnabledMessageCompanion + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return listIsEnabledMessage;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessageCompanion = StockTradingTermTradeInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return listIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (String) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        String str = (String) function1.invoke(obj);
        int i3 = 94 / 0;
        return str;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor
    public final Single<String> ColorUtils(long p0, double p1, double p2) {
        int i = 2 % 2;
        Single<SendTermOrderResponse> singleIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                FlutterError = i3 % 128;
                SendTermOrderResponse sendTermOrderResponse = (SendTermOrderResponse) obj;
                if (i3 % 2 == 0) {
                    StockTradingTermTradeInteractorImpl.ColorUtils(sendTermOrderResponse);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                String strColorUtils = StockTradingTermTradeInteractorImpl.ColorUtils(sendTermOrderResponse);
                int i4 = ColorUtilsCompanion + 101;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return strColorUtils;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String strColorUtilsCompanion = StockTradingTermTradeInteractorImpl.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 41;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return strColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String IsEnabledMessage(SendTermOrderResponse sendTermOrderResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(sendTermOrderResponse, "");
            return sendTermOrderResponse.getRequestId();
        }
        Intrinsics.checkNotNullParameter(sendTermOrderResponse, "");
        sendTermOrderResponse.getRequestId();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003e, code lost:
    
        if (br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r9.IsEnabledMessage) == br.com.xpinc.stock.commons.p000enum.PlatformBrand.IsEnabledMessageCompanion) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return new br.com.xpinc.stock.widget.overview.model.OverviewInfoView(br.com.xpinc.stock.trading.termtrading.R.string.ICustomTabsCallback, br.com.xpinc.stock.trading.termtrading.R.string.ICustomTabsCallbackDefault, br.com.xpinc.stock.trading.termtrading.R.attr.FlutterError, br.com.xpinc.stock.trading.termtrading.R.drawable.ColorUtilsCompanion, false, 16, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0031, code lost:
    
        if (br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r9.IsEnabledMessage) == br.com.xpinc.stock.commons.p000enum.PlatformBrand.IsEnabledMessageCompanion) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r9) {
        /*
            r0 = 0
            r9 = r9[r0]
            br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl r9 = (br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl) r9
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl.ColorUtils
            int r2 = r2 + 37
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl.ToggleMessage = r3
            int r2 = r2 % r1
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r2 = r9.FlutterError
            boolean r2 = r2.ICustomTabsService()
            if (r2 == 0) goto L53
            int r2 = br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl.ToggleMessage
            int r2 = r2 + 61
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl.ColorUtils = r3
            int r2 = r2 % r1
            if (r2 == 0) goto L34
            br.com.xpinc.stock.commons.enum.PlatformBrand$Companion r1 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.INSTANCE
            br.com.xpinc.mobile.commons.environment.Environments r9 = r9.IsEnabledMessage
            br.com.xpinc.stock.commons.enum.PlatformBrand r9 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r9)
            br.com.xpinc.stock.commons.enum.PlatformBrand r1 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.IsEnabledMessageCompanion
            r2 = 50
            int r2 = r2 / r0
            if (r9 != r1) goto L53
            goto L40
        L34:
            br.com.xpinc.stock.commons.enum.PlatformBrand$Companion r0 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.INSTANCE
            br.com.xpinc.mobile.commons.environment.Environments r9 = r9.IsEnabledMessage
            br.com.xpinc.stock.commons.enum.PlatformBrand r9 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.Companion.FlutterError(r9)
            br.com.xpinc.stock.commons.enum.PlatformBrand r0 = br.com.xpinc.stock.commons.p000enum.PlatformBrand.IsEnabledMessageCompanion
            if (r9 != r0) goto L53
        L40:
            int r2 = br.com.xpinc.stock.trading.termtrading.R.string.ICustomTabsCallback
            int r3 = br.com.xpinc.stock.trading.termtrading.R.string.ICustomTabsCallbackDefault
            int r4 = br.com.xpinc.stock.trading.termtrading.R.attr.FlutterError
            int r5 = br.com.xpinc.stock.trading.termtrading.R.drawable.ColorUtilsCompanion
            br.com.xpinc.stock.widget.overview.model.OverviewInfoView r9 = new br.com.xpinc.stock.widget.overview.model.OverviewInfoView
            r6 = 0
            r7 = 16
            r8 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            goto L54
        L53:
            r9 = 0
        L54:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor
    public final List<OverviewItem> IsEnabledMessage(String p0, String p1, String p2, double p3, String p4, String p5, String p6) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p5, "");
        Intrinsics.checkNotNullParameter(p6, "");
        String string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtilsCompanion.getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.ColorUtilsCompanion.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.ColorUtilsCompanion.getString(R.string.ICustomTabsServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        String string5 = this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        String string6 = this.ColorUtilsCompanion.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        String string7 = this.ColorUtilsCompanion.getString(R.string._BOUNDARY);
        Intrinsics.checkNotNullExpressionValue(string7, "");
        String string8 = this.ColorUtilsCompanion.getString(R.string.CoroutineDebuggingKt);
        Intrinsics.checkNotNullExpressionValue(string8, "");
        String string9 = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string9, "");
        List<OverviewItem> listMutableListOf = CollectionsKt.mutableListOf(new OverviewItem(string, false, p0, false), new OverviewItem(string2, false, p1, false), new OverviewItem(string3, false, p2, false), new OverviewItem(string4, false, String.valueOf((int) p3), false), new OverviewItem(string5, false, string6, false), new OverviewItem(string7, false, p4, false), new OverviewItem(string8, false, p5, false), new OverviewItem(string9, false, p6, false));
        int i2 = ColorUtils + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return listMutableListOf;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor
    public final ArrayList<FeedbackInfo> IsEnabledMessageCompanion(String p0, String p1, String p2, double p3, String p4, String p5, String p6) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p4, "");
        Intrinsics.checkNotNullParameter(p5, "");
        Intrinsics.checkNotNullParameter(p6, "");
        String string = this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        FeedbackInfo feedbackInfo = new FeedbackInfo(string, p0);
        String string2 = this.ColorUtilsCompanion.getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        FeedbackInfo feedbackInfo2 = new FeedbackInfo(string2, p1);
        String string3 = this.ColorUtilsCompanion.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        FeedbackInfo feedbackInfo3 = new FeedbackInfo(string3, p2);
        String string4 = this.ColorUtilsCompanion.getString(R.string.ICustomTabsServiceDefault);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        FeedbackInfo feedbackInfo4 = new FeedbackInfo(string4, String.valueOf((int) p3));
        String string5 = this.ColorUtilsCompanion.getString(R.string.ICustomTabsCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string5, "");
        String string6 = this.ColorUtilsCompanion.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        FeedbackInfo feedbackInfo5 = new FeedbackInfo(string5, string6);
        String string7 = this.ColorUtilsCompanion.getString(R.string._BOUNDARY);
        Intrinsics.checkNotNullExpressionValue(string7, "");
        FeedbackInfo feedbackInfo6 = new FeedbackInfo(string7, p4);
        String string8 = this.ColorUtilsCompanion.getString(R.string.CoroutineDebuggingKt);
        Intrinsics.checkNotNullExpressionValue(string8, "");
        FeedbackInfo feedbackInfo7 = new FeedbackInfo(string8, p5);
        String string9 = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string9, "");
        ArrayList<FeedbackInfo> arrayListArrayListOf = CollectionsKt.arrayListOf(feedbackInfo, feedbackInfo2, feedbackInfo3, feedbackInfo4, feedbackInfo5, feedbackInfo6, feedbackInfo7, new FeedbackInfo(string9, p6));
        int i2 = ToggleMessage + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayListArrayListOf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List ColorUtilsCompanion(List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        int i2 = ColorUtils + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ColorUtils + 23;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(StockTradingTermTradeKt.IsEnabledMessageCompanion((StockTradingTermTradeListResponse) it.next()));
        }
        return arrayList;
    }

    @Override // br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor
    public final OverviewInfoView ColorUtilsCompanion() {
        return (OverviewInfoView) ColorUtilsCompanion(new Object[]{this}, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1221797243, SynchronizationContext.AnonymousClass2.FlutterError(), 1221797244, SynchronizationContext.AnonymousClass2.FlutterError());
    }

    private static final String IsEnabledMessage(Function1 function1, Object obj) {
        return (String) ColorUtilsCompanion(new Object[]{function1, obj}, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1133477573, SynchronizationContext.AnonymousClass2.FlutterError(), 1133477573, SynchronizationContext.AnonymousClass2.FlutterError());
    }

    public static /* synthetic */ String ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (String) ColorUtilsCompanion(new Object[]{function1, obj}, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1133477573, SynchronizationContext.AnonymousClass2.FlutterError(), 1133477573, SynchronizationContext.AnonymousClass2.FlutterError());
        }
        Object[] objArr = {function1, obj};
        int i3 = 93 / 0;
        return (String) ColorUtilsCompanion(objArr, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1133477573, SynchronizationContext.AnonymousClass2.FlutterError(), 1133477573, SynchronizationContext.AnonymousClass2.FlutterError());
    }

    public static /* synthetic */ List IsEnabledMessage(List list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtilsCompanion = ColorUtilsCompanion(list);
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return listColorUtilsCompanion;
    }

    public static /* synthetic */ String ColorUtils(SendTermOrderResponse sendTermOrderResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(sendTermOrderResponse);
        int i4 = ToggleMessage + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        List listColorUtils = ColorUtils(function1, obj);
        int i3 = ColorUtils + 99;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return listColorUtils;
    }
}
