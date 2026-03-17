package br.com.xpinc.stock.exchange.domain.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lbr/com/xpinc/stock/exchange/domain/model/StockStatus;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/domain/model/StockStatus;", "Lrico/com/br/library/bull/socketsdk/utils/StockStatus;", "IsEnabledMessage", "(Lrico/com/br/library/bull/socketsdk/utils/StockStatus;)Lbr/com/xpinc/stock/exchange/domain/model/StockStatus;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockStatusKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static final StockStatus ColorUtilsCompanion(String str) {
        StockStatus stockStatus;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        StockStatus[] stockStatusArrValues = StockStatus.values();
        int length = stockStatusArrValues.length;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 4 / 4;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                stockStatus = null;
                break;
            }
            stockStatus = stockStatusArrValues[i4];
            if (Intrinsics.areEqual(stockStatus.name(), str)) {
                break;
            }
            i4++;
        }
        if (stockStatus != null) {
            return stockStatus;
        }
        StockStatus stockStatus2 = StockStatus.UNKNOWN;
        int i5 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return stockStatus2;
    }

    public static final StockStatus IsEnabledMessage(rico.com.br.library.bull.socketsdk.utils.StockStatus stockStatus) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockStatus, "");
        String str = stockStatus.ColorUtils;
        int iHashCode = str.hashCode();
        if (iHashCode != 75) {
            if (iHashCode != 85) {
                if (iHashCode != 90) {
                    if (iHashCode != 433141802) {
                        int i4 = ColorUtilsCompanion + 85;
                        IsEnabledMessage = i4 % 128;
                        int i5 = i4 % 2;
                        if (iHashCode != 82) {
                            if (iHashCode != 83) {
                                switch (iHashCode) {
                                    case 66:
                                        if (str.equals("B")) {
                                            int i6 = IsEnabledMessage + 39;
                                            ColorUtilsCompanion = i6 % 128;
                                            if (i6 % 2 != 0) {
                                                return StockStatus.B;
                                            }
                                            int i7 = 4 / 0;
                                            return StockStatus.B;
                                        }
                                        break;
                                    case 67:
                                        if (str.equals(CoreConstants.Wrapper.Type.CORDOVA)) {
                                            return StockStatus.C;
                                        }
                                        break;
                                    case 68:
                                        if (str.equals("D")) {
                                            return StockStatus.D;
                                        }
                                        break;
                                    case 69:
                                        if (str.equals("E")) {
                                            return StockStatus.E;
                                        }
                                        break;
                                    case 70:
                                        if (str.equals(CoreConstants.Wrapper.Type.FLUTTER)) {
                                            int i8 = IsEnabledMessage + 21;
                                            ColorUtilsCompanion = i8 % 128;
                                            if (i8 % 2 == 0) {
                                                StockStatus stockStatus2 = StockStatus.F;
                                                throw null;
                                            }
                                            StockStatus stockStatus3 = StockStatus.F;
                                            int i9 = IsEnabledMessage + 91;
                                            ColorUtilsCompanion = i9 % 128;
                                            int i10 = i9 % 2;
                                            return stockStatus3;
                                        }
                                        break;
                                    case 71:
                                        if (str.equals("G")) {
                                            int i11 = IsEnabledMessage + 95;
                                            ColorUtilsCompanion = i11 % 128;
                                            int i12 = i11 % 2;
                                            return StockStatus.G;
                                        }
                                        break;
                                    case 72:
                                        if (str.equals("H")) {
                                            return StockStatus.H;
                                        }
                                        break;
                                    case 73:
                                        if (str.equals("I")) {
                                            int i13 = IsEnabledMessage + 37;
                                            ColorUtilsCompanion = i13 % 128;
                                            int i14 = i13 % 2;
                                            return StockStatus.I;
                                        }
                                        break;
                                    default:
                                        switch (iHashCode) {
                                            case 78:
                                                if (str.equals(CoreConstants.Wrapper.Type.NONE)) {
                                                    return StockStatus.N;
                                                }
                                                break;
                                            case 79:
                                                if (str.equals("O")) {
                                                    return StockStatus.O;
                                                }
                                                break;
                                            case 80:
                                                if (str.equals("P")) {
                                                    return StockStatus.P;
                                                }
                                                break;
                                        }
                                        break;
                                }
                            } else if (str.equals("S")) {
                                return StockStatus.S;
                            }
                        } else if (!(!str.equals(CoreConstants.Wrapper.Type.REACT_NATIVE))) {
                            return StockStatus.R;
                        }
                    } else if (str.equals("UNKNOWN")) {
                        return StockStatus.UNKNOWN;
                    }
                } else if (str.equals("Z")) {
                    return StockStatus.Z;
                }
            } else if (str.equals(CoreConstants.Wrapper.Type.UNITY)) {
                int i15 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i15 % 128;
                int i16 = i15 % 2;
                return StockStatus.U;
            }
        } else if (str.equals("K")) {
            return StockStatus.K;
        }
        return StockStatus.UNKNOWN;
    }
}
