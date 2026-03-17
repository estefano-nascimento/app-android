package br.com.xpinc.stock.analysis.assetlist.domain;

import br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO;
import br.com.xpinc.stock.commons.extensions.StringExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import rico.com.br.library.bull.socketsdk.utils.StockStatus;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListMapper;", "", "<init>", "()V", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p0", "Ljava/util/Locale;", "p1", "Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Ljava/util/Locale;)Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAssetsListMapper {
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    public static final StockAssetsListMapper INSTANCE = new StockAssetsListMapper();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    private StockAssetsListMapper() {
    }

    public static StockAssetItemVO FlutterError(Quote p0, Locale p1) {
        double dDoubleValue;
        boolean z;
        String strFlutterError;
        String strColorUtilsCompanion;
        int i = 2 % 2;
        String string = "";
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String name = p0.getName();
        String valueString = p0.getValueString();
        String strColorUtils = ColorUtils(p0);
        String symbolName = p0.getSymbolName();
        String str = (symbolName == null || (strFlutterError = StringExtensionsKt.FlutterError(symbolName, p1)) == null || (strColorUtilsCompanion = StringExtensionsKt.ColorUtilsCompanion(strFlutterError)) == null) ? "" : strColorUtilsCompanion;
        Double previousClosing = p0.getPreviousClosing();
        if (previousClosing != null) {
            int i2 = FlutterError + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            dDoubleValue = previousClosing.doubleValue();
            int i4 = IsEnabledMessageCompanion + 19;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        Double netChange = p0.getNetChange();
        Double value = p0.getValue();
        Double oldValue = p0.getOldValue();
        String lastTimeString = p0.getLastTimeString();
        if (lastTimeString != null) {
            int i6 = IsEnabledMessageCompanion + 81;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            if (StringsKt.isBlank(lastTimeString)) {
                int i8 = IsEnabledMessageCompanion + 85;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 55 / 0;
                }
            } else {
                String lastTimeString2 = p0.getLastTimeString();
                StringBuilder sb = new StringBuilder();
                sb.append(lastTimeString2);
                sb.append(" | ");
                string = sb.toString();
            }
        }
        String statusIsSale = p0.getStatusIsSale();
        if (statusIsSale != null) {
            boolean zEquals = statusIsSale.equals(StockStatus.WakelockPlusApiCompanion.ColorUtils);
            int i10 = IsEnabledMessageCompanion + 5;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            z = zEquals;
        } else {
            z = false;
        }
        return new StockAssetItemVO(name, valueString, value, strColorUtils, oldValue, string, z, str, Double.valueOf(dDoubleValue), netChange, false, 1024, null);
    }

    private static String ColorUtils(Quote p0) {
        String strSubstring;
        int i = 2 % 2;
        String name = p0.getName();
        if (name == null && (name = p0.getAsset()) == null) {
            int i2 = IsEnabledMessageCompanion + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            name = "";
        }
        if (name.length() >= 4) {
            int i4 = FlutterError + 11;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                strSubstring = name.substring(1, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            } else {
                strSubstring = name.substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            }
            name = strSubstring;
            int i5 = IsEnabledMessageCompanion + 9;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        StringBuilder sb = new StringBuilder("https://xpmobilestatic.xpi.com.br/tickers/");
        sb.append(name);
        sb.append(".png");
        return sb.toString();
    }

    static {
        int i = IsEnabledMessage + 95;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
