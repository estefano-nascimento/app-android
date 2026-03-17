package br.com.xpinc.stock.trading.stoptrading.domain.model;

import android.content.res.Resources;
import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.trading.stoptrading.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "Landroid/content/res/Resources;", "p0", "", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;Landroid/content/res/Resources;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingStopMapperKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static final String FlutterError(OrderTimeInForce orderTimeInForce, Resources resources) {
        String string;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        Intrinsics.checkNotNullParameter(resources, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[orderTimeInForce.ordinal()];
        if (i2 != 1) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (i2 != 2) {
                int i6 = i3 + 7;
                IsEnabledMessageCompanion = i6 % 128;
                string = (i6 % 2 == 0 ? i2 == 3 : i2 == 2) ? resources.getString(R.string.FlutterError) : "not mapped";
            } else {
                string = resources.getString(R.string.Messages_gKt);
            }
        } else {
            string = resources.getString(R.string.ToggleMessageCompanion);
        }
        Intrinsics.checkNotNull(string);
        int i7 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 26 / 0;
        }
        return string;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[OrderTimeInForce.values().length];
            try {
                iArr[OrderTimeInForce.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderTimeInForce.GOOD_TILL_DATE.ordinal()] = 2;
                int i = FlutterError + 63;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderTimeInForce.GOOD_TILL_CANCEL.ordinal()] = 3;
                int i3 = FlutterError + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i6 = IsEnabledMessage + 69;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
    }
}
