package br.com.xpinc.stock.trading.custody.domain;

import android.content.res.Resources;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.trading.custody.R;
import com.dynatrace.android.agent.Global;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aO\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\f\u001a#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0007\u001a\u00020\u0010*\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0007\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "", "p0", "Landroid/content/res/Resources;", "p1", "", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/Custody;DLandroid/content/res/Resources;)Ljava/util/List;", "p2", "p3", "p4", "(Lbr/com/xpinc/stock/exchange/domain/model/Custody;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Landroid/content/res/Resources;)Ljava/util/List;", "IsEnabledMessage", "(Landroid/content/res/Resources;)Ljava/util/List;", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "Lbr/com/xpinc/stock/trading/custody/domain/model/StockTradingCustody;", "(Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;)Lbr/com/xpinc/stock/trading/custody/domain/model/StockTradingCustody;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingCustodyMapperKt {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static final List<List<String>> IsEnabledMessageCompanion(Custody custody, double d, Resources resources) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(custody, "");
        Intrinsics.checkNotNullParameter(resources, "");
        List<List<String>> listListOf = CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.IsEnabledMessage), String.valueOf((int) custody.getQuantity())}), CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.FlutterError), StringExtensionKt.ColorUtilsCompanion(Double.valueOf(custody.getAverage()))}), CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.ColorUtils), StringExtensionKt.ColorUtilsCompanion(Double.valueOf(custody.getGainLoss() + (custody.getQuantity() * d)))}), CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.IsEnabledMessageCompanion), StringExtensionKt.ColorUtilsCompanion(Double.valueOf(d * custody.getQuantity()))})});
        int i4 = FlutterError + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return listListOf;
    }

    public static final List<List<String>> IsEnabledMessageCompanion(Custody custody, Double d, Double d2, Double d3, Double d4, Resources resources) {
        Integer numValueOf;
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(custody, "");
        Intrinsics.checkNotNullParameter(resources, "");
        List[] listArr = new List[4];
        String[] strArr = new String[2];
        strArr[0] = resources.getString(R.string.IsEnabledMessage);
        if (d != null) {
            int i4 = ColorUtils + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            numValueOf = Integer.valueOf((int) d.doubleValue());
        } else {
            numValueOf = null;
        }
        strArr[1] = String.valueOf(numValueOf);
        listArr[0] = CollectionsKt.listOf((Object[]) strArr);
        int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        listArr[1] = CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.FlutterError), (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d2}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())});
        int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        listArr[2] = CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.ColorUtils), (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d3}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())});
        int iColorUtilsCompanion3 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
        listArr[3] = CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.IsEnabledMessageCompanion), (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion3, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{d4}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())});
        return CollectionsKt.listOf((Object[]) listArr);
    }

    public static final List<List<String>> IsEnabledMessage(Resources resources) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(resources, "");
        List<List<String>> listListOf = CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.IsEnabledMessage), Global.HYPHEN}), CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.FlutterError), Global.HYPHEN}), CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.ColorUtils), Global.HYPHEN}), CollectionsKt.listOf((Object[]) new String[]{resources.getString(R.string.IsEnabledMessageCompanion), Global.HYPHEN})});
        int i4 = FlutterError + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return listListOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.stock.trading.custody.domain.model.StockTradingCustody IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.StockPosition r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            if (r9 == 0) goto L15
            int r2 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.ColorUtils
            int r2 = r2 + 101
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.FlutterError = r3
            int r2 = r2 % r0
            java.lang.Double r2 = r9.getTotalQuantity()
            r4 = r2
            goto L16
        L15:
            r4 = r1
        L16:
            if (r9 == 0) goto L1e
            java.lang.Double r2 = r9.getAveragePrice()
            r5 = r2
            goto L1f
        L1e:
            r5 = r1
        L1f:
            if (r9 == 0) goto L3b
            int r2 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.ColorUtils
            int r2 = r2 + 7
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.FlutterError = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L37
            java.lang.Double r2 = r9.getTotalProfitLoss()
            if (r2 == 0) goto L3b
            double r2 = r2.doubleValue()
            goto L3d
        L37:
            r9.getTotalProfitLoss()
            throw r1
        L3b:
            r2 = 0
        L3d:
            r6 = r2
            if (r9 == 0) goto L5a
            int r2 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.ColorUtils
            int r2 = r2 + 113
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.FlutterError = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L54
            java.lang.Double r9 = r9.getTotalPosition()
            r2 = 60
            int r2 = r2 / 0
            goto L58
        L54:
            java.lang.Double r9 = r9.getTotalPosition()
        L58:
            r8 = r9
            goto L5b
        L5a:
            r8 = r1
        L5b:
            br.com.xpinc.stock.trading.custody.domain.model.StockTradingCustody r9 = new br.com.xpinc.stock.trading.custody.domain.model.StockTradingCustody
            r3 = r9
            r3.<init>(r4, r5, r6, r8)
            int r2 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.ColorUtils
            int r2 = r2 + 101
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.FlutterError = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L6d
            return r9
        L6d:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.StockPosition):br.com.xpinc.stock.trading.custody.domain.model.StockTradingCustody");
    }
}
