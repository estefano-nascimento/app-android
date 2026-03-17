package br.com.xpinc.stock.exchange.domain.mapper;

import br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt;
import br.com.xpinc.stock.exchange.domain.model.Booking;
import br.com.xpinc.stock.exchange.model.OfferBookEntity;
import com.dynatrace.android.agent.AdkSettings;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a/\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0001*\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0004\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0004\u0010\t"}, d2 = {"Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/exchange/model/OfferBookEntity;", "Lbr/com/xpinc/stock/exchange/domain/model/Booking;", "IsEnabledMessageCompanion", "(Lkotlin/Pair;)Ljava/util/List;", "", "p0", "", "(Ljava/lang/Double;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BookingMapperKt {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final List<Booking> IsEnabledMessageCompanion(Pair<? extends List<OfferBookEntity>, ? extends List<OfferBookEntity>> pair) {
        String str;
        String strIsEnabledMessageCompanion;
        Double dValueOf;
        String str2;
        String strIsEnabledMessageCompanion2;
        Double dValueOf2;
        String strColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        int size = (pair.getFirst().size() >= pair.getSecond().size() ? pair.getFirst() : pair.getSecond()).size();
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = new IntRange(0, size).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            String strColorUtilsCompanion2 = null;
            if (pair.getFirst().size() > iNextInt) {
                Double quantity = pair.getFirst().get(iNextInt).getQuantity();
                if (quantity != null) {
                    int i2 = IsEnabledMessage + 5;
                    IsEnabledMessageCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        StringExtensionKt.ColorUtilsCompanion((Number) quantity);
                        strColorUtilsCompanion2.hashCode();
                        throw null;
                    }
                    strColorUtilsCompanion = StringExtensionKt.ColorUtilsCompanion((Number) quantity);
                } else {
                    strColorUtilsCompanion = null;
                }
                String strFlutterError = StringExtensionKt.FlutterError(strColorUtilsCompanion);
                Double price = pair.getFirst().get(iNextInt).getPrice();
                str = strFlutterError;
                dValueOf = price;
                strIsEnabledMessageCompanion = IsEnabledMessageCompanion(price);
            } else {
                str = "";
                strIsEnabledMessageCompanion = str;
                dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            }
            if (pair.getSecond().size() > iNextInt) {
                Double quantity2 = pair.getSecond().get(iNextInt).getQuantity();
                if (quantity2 != null) {
                    int i3 = IsEnabledMessageCompanion + 37;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    strColorUtilsCompanion2 = StringExtensionKt.ColorUtilsCompanion((Number) quantity2);
                }
                String strFlutterError2 = StringExtensionKt.FlutterError(strColorUtilsCompanion2);
                Double price2 = pair.getSecond().get(iNextInt).getPrice();
                dValueOf2 = price2;
                str2 = strFlutterError2;
                strIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(price2);
            } else {
                str2 = "";
                strIsEnabledMessageCompanion2 = str2;
                dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            }
            arrayList.add(new Booking(str, strIsEnabledMessageCompanion, str2, strIsEnabledMessageCompanion2, dValueOf, dValueOf2));
        }
        return arrayList;
    }

    private static String IsEnabledMessageCompanion(Double d) {
        String strFlutterError;
        int i = 2 % 2;
        if (d != null) {
            int i2 = IsEnabledMessageCompanion + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            if (Intrinsics.areEqual(d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                strFlutterError = AdkSettings.PLATFORM_TYPE_MOBILE;
            } else {
                strFlutterError = StringExtensionKt.FlutterError(StringExtensionKt.ColorUtilsCompanion(d));
                int i4 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            if (strFlutterError != null) {
                return strFlutterError;
            }
        }
        return "ABER";
    }
}
