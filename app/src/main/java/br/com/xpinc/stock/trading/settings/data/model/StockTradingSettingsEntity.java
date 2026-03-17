package br.com.xpinc.stock.trading.settings.data.model;

import br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings;
import br.com.xpinc.stock.trading.settings.domain.model.StockTypeEnum;
import br.com.xpinc.stock.trading.settings.domain.model.ValidityEnum;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 12\u00020\u0001:\u00011Ba\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\b\b\u0003\u0010\n\u001a\u00020\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\b\u0012\b\b\u0003\u0010\f\u001a\u00020\b\u0012\b\b\u0003\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017Jj\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00042\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\n\u001a\u00020\b2\b\b\u0003\u0010\u000b\u001a\u00020\b2\b\b\u0003\u0010\f\u001a\u00020\b2\b\b\u0003\u0010\r\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b*\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0017R\u001a\u0010\n\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b-\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b.\u0010\u0017R\u001a\u0010\f\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b/\u0010\u0017R\u001a\u0010\r\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b0\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/settings/data/model/StockTradingSettingsEntity;", "", "", "defaultTradeType", "", "unlockTurboTrade", "orderValidity", "confirmOperations", "", "variationVista", "variationOptions", "variationFutures", "variationIndAndWin", "variationDolAndWdo", "<init>", "(Ljava/lang/String;ZLjava/lang/String;ZDDDDD)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "component5", "()D", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;ZLjava/lang/String;ZDDDDD)Lbr/com/xpinc/stock/trading/settings/data/model/StockTradingSettingsEntity;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDefaultTradeType", "Z", "getUnlockTurboTrade", "getOrderValidity", "getConfirmOperations", "D", "getVariationVista", "getVariationOptions", "getVariationFutures", "getVariationIndAndWin", "getVariationDolAndWdo", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingSettingsEntity {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean confirmOperations;
    private final String defaultTradeType;
    private final String orderValidity;
    private final boolean unlockTurboTrade;
    private final double variationDolAndWdo;
    private final double variationFutures;
    private final double variationIndAndWin;
    private final double variationOptions;
    private final double variationVista;

    public StockTradingSettingsEntity(@Json(name = "defaultTradeType") String str, @Json(name = "unlockTurboTrade") boolean z, @Json(name = "orderValidity") String str2, @Json(name = "confirmOperations") boolean z2, @Json(name = "variationVista") double d, @Json(name = "variationOptions") double d2, @Json(name = "variationFutures") double d3, @Json(name = "variationIndAndWin") double d4, @Json(name = "variationDolAndWdo") double d5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.defaultTradeType = str;
        this.unlockTurboTrade = z;
        this.orderValidity = str2;
        this.confirmOperations = z2;
        this.variationVista = d;
        this.variationOptions = d2;
        this.variationFutures = d3;
        this.variationIndAndWin = d4;
        this.variationDolAndWdo = d5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingSettingsEntity(String str, boolean z, String str2, boolean z2, double d, double d2, double d3, double d4, double d5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String value;
        double d6;
        double d7;
        String value2 = (i & 1) != 0 ? StockTypeEnum.marketTrading.getValue() : str;
        boolean z3 = true;
        boolean z4 = (i & 2) != 0 ? true : z;
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage + 61;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                ValidityEnum.fillOrKill.getValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            value = ValidityEnum.fillOrKill.getValue();
        } else {
            value = str2;
        }
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessage + 57;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            z3 = z2;
        }
        double d8 = 1.0d;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessage + 57;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            d6 = 1.0d;
        } else {
            d6 = d;
        }
        double d9 = (i & 32) != 0 ? 1.0d : d2;
        if ((i & 64) != 0) {
            int i7 = IsEnabledMessage + 73;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        } else {
            d8 = d3;
        }
        double d10 = (i & 128) != 0 ? 100.0d : d4;
        if ((i & 256) != 0) {
            int i10 = IsEnabledMessage + 69;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            d7 = 5.0d;
        } else {
            d7 = d5;
        }
        this(value2, z4, value, z3, d6, d9, d8, d10, d7);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/settings/data/model/StockTradingSettingsEntity$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/settings/data/model/StockTradingSettingsEntity;", "p0", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/settings/data/model/StockTradingSettingsEntity;)Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;)Lbr/com/xpinc/stock/trading/settings/data/model/StockTradingSettingsEntity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static StockTradingSettings ColorUtilsCompanion(StockTradingSettingsEntity p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StockTypeEnum.Companion companion = StockTypeEnum.INSTANCE;
            StockTypeEnum stockTypeEnumColorUtilsCompanion = StockTypeEnum.Companion.ColorUtilsCompanion(p0.getDefaultTradeType());
            boolean unlockTurboTrade = p0.getUnlockTurboTrade();
            ValidityEnum.Companion companion2 = ValidityEnum.INSTANCE;
            StockTradingSettings stockTradingSettings = new StockTradingSettings(stockTypeEnumColorUtilsCompanion, Boolean.valueOf(unlockTurboTrade), ValidityEnum.Companion.FlutterError(p0.getOrderValidity()), Boolean.valueOf(p0.getConfirmOperations()), Double.valueOf(p0.getVariationVista()), Double.valueOf(p0.getVariationOptions()), Double.valueOf(p0.getVariationFutures()), Double.valueOf(p0.getVariationIndAndWin()), Double.valueOf(p0.getVariationDolAndWdo()), null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 32256, null);
            int i2 = ColorUtils + 111;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return stockTradingSettings;
        }

        public static StockTradingSettingsEntity ColorUtils(StockTradingSettings p0) {
            boolean z;
            boolean z2;
            double dDoubleValue;
            boolean zBooleanValue;
            boolean zBooleanValue2;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 75;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.getDefaultTradeType();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            StockTypeEnum defaultTradeType = p0.getDefaultTradeType();
            if (defaultTradeType == null) {
                defaultTradeType = StockTypeEnum.marketTrading;
            }
            String value = defaultTradeType.getValue();
            Boolean unlockTurboTrade = p0.getUnlockTurboTrade();
            if (unlockTurboTrade != null) {
                int i3 = ColorUtils + 17;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    zBooleanValue2 = unlockTurboTrade.booleanValue();
                    int i4 = 74 / 0;
                } else {
                    zBooleanValue2 = unlockTurboTrade.booleanValue();
                }
                z = zBooleanValue2;
            } else {
                z = true;
            }
            ValidityEnum orderValidity = p0.getOrderValidity();
            if (orderValidity == null) {
                orderValidity = ValidityEnum.fillOrKill;
            }
            String value2 = orderValidity.getValue();
            Boolean confirmOperations = p0.getConfirmOperations();
            if (confirmOperations != null) {
                int i5 = ColorUtils + 39;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    zBooleanValue = confirmOperations.booleanValue();
                    int i6 = 84 / 0;
                } else {
                    zBooleanValue = confirmOperations.booleanValue();
                }
                z2 = zBooleanValue;
            } else {
                z2 = true;
            }
            Double variationVista = p0.getVariationVista();
            double dDoubleValue2 = variationVista != null ? variationVista.doubleValue() : 1.0d;
            Double variationOptions = p0.getVariationOptions();
            double dDoubleValue3 = variationOptions != null ? variationOptions.doubleValue() : 1.0d;
            Double variationFutures = p0.getVariationFutures();
            double dDoubleValue4 = variationFutures != null ? variationFutures.doubleValue() : 1.0d;
            Double variationIndAndWin = p0.getVariationIndAndWin();
            double dDoubleValue5 = variationIndAndWin != null ? variationIndAndWin.doubleValue() : 100.0d;
            Double variationDolAndWdo = p0.getVariationDolAndWdo();
            if (variationDolAndWdo != null) {
                dDoubleValue = variationDolAndWdo.doubleValue();
            } else {
                int i7 = ColorUtils + 1;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                dDoubleValue = 5.0d;
            }
            return new StockTradingSettingsEntity(value, z, value2, z2, dDoubleValue2, dDoubleValue3, dDoubleValue4, dDoubleValue5, dDoubleValue);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.defaultTradeType;
        boolean z = this.unlockTurboTrade;
        String str2 = this.orderValidity;
        boolean z2 = this.confirmOperations;
        double d = this.variationVista;
        double d2 = this.variationOptions;
        double d3 = this.variationFutures;
        double d4 = this.variationIndAndWin;
        double d5 = this.variationDolAndWdo;
        StringBuilder sb = new StringBuilder("StockTradingSettingsEntity(defaultTradeType=");
        sb.append(str);
        sb.append(", unlockTurboTrade=");
        sb.append(z);
        sb.append(", orderValidity=");
        sb.append(str2);
        sb.append(", confirmOperations=");
        sb.append(z2);
        sb.append(", variationVista=");
        sb.append(d);
        sb.append(", variationOptions=");
        sb.append(d2);
        sb.append(", variationFutures=");
        sb.append(d3);
        sb.append(", variationIndAndWin=");
        sb.append(d4);
        sb.append(", variationDolAndWdo=");
        sb.append(d5);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((this.defaultTradeType.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.unlockTurboTrade)) * 31) + this.orderValidity.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.confirmOperations)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.variationVista)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.variationOptions)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.variationFutures)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.variationIndAndWin)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.variationDolAndWdo);
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
        return iHashCode;
    }

    public final double getVariationVista() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.variationVista;
        int i5 = i2 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getVariationOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.variationOptions;
        int i5 = i3 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getVariationIndAndWin() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        double d = this.variationIndAndWin;
        int i4 = i2 + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getVariationFutures() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.variationFutures;
        }
        int i3 = 2 / 0;
        return this.variationFutures;
    }

    public final double getVariationDolAndWdo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.variationDolAndWdo;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean getUnlockTurboTrade() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.unlockTurboTrade;
        }
        throw null;
    }

    public final String getOrderValidity() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.orderValidity;
            int i4 = 40 / 0;
        } else {
            str = this.orderValidity;
        }
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return str;
    }

    public final String getDefaultTradeType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.defaultTradeType;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final boolean getConfirmOperations() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.confirmOperations;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingSettingsEntity)) {
            return false;
        }
        StockTradingSettingsEntity stockTradingSettingsEntity = (StockTradingSettingsEntity) other;
        if (!Intrinsics.areEqual(this.defaultTradeType, stockTradingSettingsEntity.defaultTradeType)) {
            return false;
        }
        Object obj = null;
        if (this.unlockTurboTrade != stockTradingSettingsEntity.unlockTurboTrade) {
            int i4 = FlutterError + 57;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 67;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.orderValidity, stockTradingSettingsEntity.orderValidity)) {
            int i8 = FlutterError + 115;
            int i9 = i8 % 128;
            IsEnabledMessage = i9;
            boolean z = i8 % 2 != 0;
            int i10 = i9 + 1;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                return z;
            }
            throw null;
        }
        if (this.confirmOperations != stockTradingSettingsEntity.confirmOperations || Double.compare(this.variationVista, stockTradingSettingsEntity.variationVista) != 0) {
            return false;
        }
        if (Double.compare(this.variationOptions, stockTradingSettingsEntity.variationOptions) != 0) {
            int i11 = FlutterError + 15;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (Double.compare(this.variationFutures, stockTradingSettingsEntity.variationFutures) != 0) {
            int i13 = FlutterError + 41;
            IsEnabledMessage = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (Double.compare(this.variationIndAndWin, stockTradingSettingsEntity.variationIndAndWin) != 0) {
            return false;
        }
        if (Double.compare(this.variationDolAndWdo, stockTradingSettingsEntity.variationDolAndWdo) == 0) {
            return true;
        }
        int i15 = IsEnabledMessage + 27;
        FlutterError = i15 % 128;
        int i16 = i15 % 2;
        return false;
    }

    public final StockTradingSettingsEntity copy(@Json(name = "defaultTradeType") String defaultTradeType, @Json(name = "unlockTurboTrade") boolean unlockTurboTrade, @Json(name = "orderValidity") String orderValidity, @Json(name = "confirmOperations") boolean confirmOperations, @Json(name = "variationVista") double variationVista, @Json(name = "variationOptions") double variationOptions, @Json(name = "variationFutures") double variationFutures, @Json(name = "variationIndAndWin") double variationIndAndWin, @Json(name = "variationDolAndWdo") double variationDolAndWdo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(defaultTradeType, "");
        Intrinsics.checkNotNullParameter(orderValidity, "");
        StockTradingSettingsEntity stockTradingSettingsEntity = new StockTradingSettingsEntity(defaultTradeType, unlockTurboTrade, orderValidity, confirmOperations, variationVista, variationOptions, variationFutures, variationIndAndWin, variationDolAndWdo);
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSettingsEntity;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.variationDolAndWdo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.variationIndAndWin;
        }
        int i3 = 17 / 0;
        return this.variationIndAndWin;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.variationFutures;
        }
        throw null;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.variationOptions;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.variationVista;
        int i5 = i3 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 14 / 0;
        }
        return d;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.confirmOperations;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.orderValidity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.unlockTurboTrade;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.defaultTradeType;
        int i5 = i3 + 45;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTradingSettingsEntity copy$default(StockTradingSettingsEntity stockTradingSettingsEntity, String str, boolean z, String str2, boolean z2, double d, double d2, double d3, double d4, double d5, int i, Object obj) {
        boolean z3;
        boolean z4;
        double d6;
        double d7;
        int i2 = 2 % 2;
        String str3 = (i & 1) != 0 ? stockTradingSettingsEntity.defaultTradeType : str;
        if ((i & 2) != 0) {
            z3 = stockTradingSettingsEntity.unlockTurboTrade;
            int i3 = IsEnabledMessage + 27;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 4;
            }
        } else {
            z3 = z;
        }
        String str4 = (i & 4) != 0 ? stockTradingSettingsEntity.orderValidity : str2;
        Object obj2 = null;
        if ((i & 8) != 0) {
            int i5 = FlutterError + 115;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                boolean z5 = stockTradingSettingsEntity.confirmOperations;
                obj2.hashCode();
                throw null;
            }
            z4 = stockTradingSettingsEntity.confirmOperations;
        } else {
            z4 = z2;
        }
        double d8 = (i & 16) != 0 ? stockTradingSettingsEntity.variationVista : d;
        double d9 = (i & 32) != 0 ? stockTradingSettingsEntity.variationOptions : d2;
        if ((i & 64) != 0) {
            int i6 = FlutterError + 119;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                double d10 = stockTradingSettingsEntity.variationFutures;
                throw null;
            }
            d6 = stockTradingSettingsEntity.variationFutures;
        } else {
            d6 = d3;
        }
        double d11 = (i & 128) != 0 ? stockTradingSettingsEntity.variationIndAndWin : d4;
        if ((i & 256) != 0) {
            int i7 = FlutterError + 69;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            d7 = stockTradingSettingsEntity.variationDolAndWdo;
        } else {
            d7 = d5;
        }
        return stockTradingSettingsEntity.copy(str3, z3, str4, z4, d8, d9, d6, d11, d7);
    }

    public StockTradingSettingsEntity() {
        this(null, false, null, false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 511, null);
    }

    static {
        int i = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
