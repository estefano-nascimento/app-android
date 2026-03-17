package br.com.xpinc.stock.trading.settings.domain.model;

import com.google.firebase.firestore.Exclude;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010 J\u0012\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b'\u0010%J\u0012\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b(\u0010%J\u0012\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010 J\u0010\u0010+\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b-\u0010,J\u0010\u0010.\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b.\u0010,J\u0010\u0010/\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b/\u0010,J\u0010\u00100\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b0\u0010,Jº\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u00106\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u00109R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010:\u001a\u0004\b;\u0010 \"\u0004\b<\u0010=R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010>\u001a\u0004\b?\u0010\"\"\u0004\b@\u0010AR$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010:\u001a\u0004\bB\u0010 \"\u0004\bC\u0010=R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010D\u001a\u0004\bE\u0010%\"\u0004\bF\u0010GR$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010D\u001a\u0004\bH\u0010%\"\u0004\bI\u0010GR$\u0010\f\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010D\u001a\u0004\bJ\u0010%\"\u0004\bK\u0010GR$\u0010\r\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010D\u001a\u0004\bL\u0010%\"\u0004\bM\u0010GR$\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010D\u001a\u0004\bN\u0010%\"\u0004\bO\u0010GR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010:\u001a\u0004\b\u000f\u0010 \"\u0004\bP\u0010=R\"\u0010\u0010\u001a\u00020\t8G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010Q\u001a\u0004\bR\u0010,\"\u0004\bS\u0010TR\"\u0010\u0011\u001a\u00020\t8G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010Q\u001a\u0004\bU\u0010,\"\u0004\bV\u0010TR\"\u0010\u0012\u001a\u00020\t8G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010Q\u001a\u0004\bW\u0010,\"\u0004\bX\u0010TR\"\u0010\u0013\u001a\u00020\t8G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010Q\u001a\u0004\bY\u0010,\"\u0004\bZ\u0010TR\"\u0010\u0014\u001a\u00020\t8G@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010Q\u001a\u0004\b[\u0010,\"\u0004\b\\\u0010T"}, d2 = {"Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;", "defaultTradeType", "", "unlockTurboTrade", "Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;", "orderValidity", "confirmOperations", "", "variationVista", "variationOptions", "variationFutures", "variationIndAndWin", "variationDolAndWdo", "isTermAccepted", "variationVistaStep", "variationOptionsStep", "variationFuturesStep", "variationIndAndWinStep", "variationDolAndWdoStep", "<init>", "(Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;Ljava/lang/Boolean;Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;DDDDD)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;", "component2", "()Ljava/lang/Boolean;", "component3", "()Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;", "component4", "component5", "()Ljava/lang/Double;", "component6", "component7", "component8", "component9", "component10", "component11", "()D", "component12", "component13", "component14", "component15", "copy", "(Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;Ljava/lang/Boolean;Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;DDDDD)Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;", "getDefaultTradeType", "setDefaultTradeType", "(Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;)V", "Ljava/lang/Boolean;", "getUnlockTurboTrade", "setUnlockTurboTrade", "(Ljava/lang/Boolean;)V", "Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;", "getOrderValidity", "setOrderValidity", "(Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;)V", "getConfirmOperations", "setConfirmOperations", "Ljava/lang/Double;", "getVariationVista", "setVariationVista", "(Ljava/lang/Double;)V", "getVariationOptions", "setVariationOptions", "getVariationFutures", "setVariationFutures", "getVariationIndAndWin", "setVariationIndAndWin", "getVariationDolAndWdo", "setVariationDolAndWdo", "setTermAccepted", "D", "getVariationVistaStep", "setVariationVistaStep", "(D)V", "getVariationOptionsStep", "setVariationOptionsStep", "getVariationFuturesStep", "setVariationFuturesStep", "getVariationIndAndWinStep", "setVariationIndAndWinStep", "getVariationDolAndWdoStep", "setVariationDolAndWdoStep"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingSettings {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private Boolean confirmOperations;
    private StockTypeEnum defaultTradeType;
    private Boolean isTermAccepted;
    private ValidityEnum orderValidity;
    private Boolean unlockTurboTrade;
    private Double variationDolAndWdo;
    private double variationDolAndWdoStep;
    private Double variationFutures;
    private double variationFuturesStep;
    private Double variationIndAndWin;
    private double variationIndAndWinStep;
    private Double variationOptions;
    private double variationOptionsStep;
    private Double variationVista;
    private double variationVistaStep;

    public StockTradingSettings(StockTypeEnum stockTypeEnum, Boolean bool, ValidityEnum validityEnum, Boolean bool2, Double d, Double d2, Double d3, Double d4, Double d5, Boolean bool3, double d6, double d7, double d8, double d9, double d10) {
        this.defaultTradeType = stockTypeEnum;
        this.unlockTurboTrade = bool;
        this.orderValidity = validityEnum;
        this.confirmOperations = bool2;
        this.variationVista = d;
        this.variationOptions = d2;
        this.variationFutures = d3;
        this.variationIndAndWin = d4;
        this.variationDolAndWdo = d5;
        this.isTermAccepted = bool3;
        this.variationVistaStep = d6;
        this.variationOptionsStep = d7;
        this.variationFuturesStep = d8;
        this.variationIndAndWinStep = d9;
        this.variationDolAndWdoStep = d10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingSettings(StockTypeEnum stockTypeEnum, Boolean bool, ValidityEnum validityEnum, Boolean bool2, Double d, Double d2, Double d3, Double d4, Double d5, Boolean bool3, double d6, double d7, double d8, double d9, double d10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool4;
        ValidityEnum validityEnum2;
        Double d11;
        Double d12;
        Double d13;
        double d14;
        double d15;
        StockTypeEnum stockTypeEnum2 = (i & 1) != 0 ? null : stockTypeEnum;
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            bool4 = null;
        } else {
            bool4 = bool;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 97;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            validityEnum2 = null;
        } else {
            validityEnum2 = validityEnum;
        }
        Boolean bool5 = (i & 8) != 0 ? null : bool2;
        Double d16 = (i & 16) != 0 ? null : d;
        if ((i & 32) != 0) {
            int i6 = 2 % 2;
            d11 = null;
        } else {
            d11 = d2;
        }
        Double d17 = (i & 64) != 0 ? null : d3;
        if ((i & 128) != 0) {
            int i7 = IsEnabledMessage + 125;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 3 % 3;
            } else {
                int i9 = 2 % 2;
            }
            d12 = null;
        } else {
            d12 = d4;
        }
        if ((i & 256) != 0) {
            int i10 = 2 % 2;
            d13 = null;
        } else {
            d13 = d5;
        }
        Boolean bool6 = (i & 512) == 0 ? bool3 : null;
        double d18 = (i & 1024) != 0 ? 0.1d : d6;
        double d19 = (i & 2048) != 0 ? 0.1d : d7;
        if ((i & 4096) != 0) {
            int i11 = IsEnabledMessage + 111;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            int i13 = 2 % 2;
            d14 = 0.1d;
        } else {
            d14 = d8;
        }
        double d20 = (i & 8192) != 0 ? 50.0d : d9;
        if ((i & 16384) != 0) {
            int i14 = 2 % 2;
            d15 = 0.5d;
        } else {
            d15 = d10;
        }
        this(stockTypeEnum2, bool4, validityEnum2, bool5, d16, d11, d17, d12, d13, bool6, d18, d19, d14, d20, d15);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r7 == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        r5 = r7.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r5) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        r7 = br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.IsEnabledMessage + 27;
        br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.ColorUtils = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r7, "");
        r7 = (br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r6.defaultTradeType == r7.defaultTradeType) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.unlockTurboTrade, r7.unlockTurboTrade) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        r7 = br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.IsEnabledMessage + 105;
        br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.ColorUtils = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (r6.orderValidity == r7.orderValidity) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r7 = br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.ColorUtils + 97;
        br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.IsEnabledMessage = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        if ((r7 % 2) == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.confirmOperations, r7.confirmOperations) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        r7 = br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.IsEnabledMessage + 25;
        br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.ColorUtils = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0087, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.variationVista, r7.variationVista) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.variationOptions, r7.variationOptions) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.variationFutures, r7.variationFutures) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009f, code lost:
    
        r7 = br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.IsEnabledMessage + 23;
        br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.ColorUtils = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.variationIndAndWin, r7.variationIndAndWin) != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b3, code lost:
    
        r7 = br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.IsEnabledMessage + 95;
        r1 = r7 % 128;
        br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.ColorUtils = r1;
        r7 = r7 % 2;
        r1 = r1 + 45;
        br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c3, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cc, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.variationDolAndWdo, r7.variationDolAndWdo) == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ce, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cf, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        r1 = getClass();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        StockTypeEnum stockTypeEnum = this.defaultTradeType;
        int iHashCode3 = stockTypeEnum != null ? stockTypeEnum.hashCode() : 0;
        Boolean bool = this.unlockTurboTrade;
        if (bool != null) {
            int i2 = ColorUtils + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = bool.hashCode();
        } else {
            iHashCode = 0;
        }
        ValidityEnum validityEnum = this.orderValidity;
        int iHashCode4 = validityEnum != null ? validityEnum.hashCode() : 0;
        Boolean bool2 = this.confirmOperations;
        int iHashCode5 = bool2 != null ? bool2.hashCode() : 0;
        Double d = this.variationVista;
        int iHashCode6 = d != null ? d.hashCode() : 0;
        Double d2 = this.variationOptions;
        int iHashCode7 = d2 != null ? d2.hashCode() : 0;
        Double d3 = this.variationFutures;
        int iHashCode8 = d3 != null ? d3.hashCode() : 0;
        Double d4 = this.variationIndAndWin;
        if (d4 != null) {
            int i4 = IsEnabledMessage + 77;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                iHashCode2 = d4.hashCode();
                int i5 = 56 / 0;
            } else {
                iHashCode2 = d4.hashCode();
            }
        } else {
            iHashCode2 = 0;
        }
        Double d5 = this.variationDolAndWdo;
        return (((((((((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode2) * 31) + (d5 != null ? d5.hashCode() : 0);
    }

    public final String toString() {
        int i = 2 % 2;
        StockTypeEnum stockTypeEnum = this.defaultTradeType;
        Boolean bool = this.unlockTurboTrade;
        ValidityEnum validityEnum = this.orderValidity;
        Boolean bool2 = this.confirmOperations;
        Double d = this.variationVista;
        Double d2 = this.variationOptions;
        Double d3 = this.variationFutures;
        Double d4 = this.variationIndAndWin;
        Double d5 = this.variationDolAndWdo;
        Boolean bool3 = this.isTermAccepted;
        double d6 = this.variationVistaStep;
        double d7 = this.variationOptionsStep;
        double d8 = this.variationFuturesStep;
        double d9 = this.variationIndAndWinStep;
        double d10 = this.variationDolAndWdoStep;
        StringBuilder sb = new StringBuilder("StockTradingSettings(defaultTradeType=");
        sb.append(stockTypeEnum);
        sb.append(", unlockTurboTrade=");
        sb.append(bool);
        sb.append(", orderValidity=");
        sb.append(validityEnum);
        sb.append(", confirmOperations=");
        sb.append(bool2);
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
        sb.append(", isTermAccepted=");
        sb.append(bool3);
        sb.append(", variationVistaStep=");
        sb.append(d6);
        sb.append(", variationOptionsStep=");
        sb.append(d7);
        sb.append(", variationFuturesStep=");
        sb.append(d8);
        sb.append(", variationIndAndWinStep=");
        sb.append(d9);
        sb.append(", variationDolAndWdoStep=");
        sb.append(d10);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setVariationVistaStep(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.variationVistaStep = d;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setVariationVista(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.variationVista = d;
        int i5 = i2 + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
    }

    public final void setVariationOptionsStep(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.variationOptionsStep = d;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setVariationOptions(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.variationOptions = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 103;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setVariationIndAndWinStep(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.variationIndAndWinStep = d;
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
    }

    public final void setVariationIndAndWin(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.variationIndAndWin = d;
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
    }

    public final void setVariationFuturesStep(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.variationFuturesStep = d;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setVariationFutures(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.variationFutures = d;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setVariationDolAndWdoStep(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.variationDolAndWdoStep = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setVariationDolAndWdo(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.variationDolAndWdo = d;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setUnlockTurboTrade(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.unlockTurboTrade = bool;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTermAccepted(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.isTermAccepted = bool;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setOrderValidity(ValidityEnum validityEnum) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.orderValidity = validityEnum;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDefaultTradeType(StockTypeEnum stockTypeEnum) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.defaultTradeType = stockTypeEnum;
        if (i3 == 0) {
            int i4 = 2 / 0;
        }
    }

    public final void setConfirmOperations(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.confirmOperations = bool;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 90 / 0;
        }
    }

    @Exclude
    public final Boolean isTermAccepted() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isTermAccepted;
        }
        throw null;
    }

    @Exclude
    public final double getVariationVistaStep() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.variationVistaStep;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getVariationVista() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.variationVista;
        int i4 = i3 + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    @Exclude
    public final double getVariationOptionsStep() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.variationOptionsStep;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getVariationOptions() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.variationOptions;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
        return d;
    }

    @Exclude
    public final double getVariationIndAndWinStep() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.variationIndAndWinStep;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getVariationIndAndWin() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.variationIndAndWin;
        int i4 = i3 + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    @Exclude
    public final double getVariationFuturesStep() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.variationFuturesStep;
        int i4 = i3 + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getVariationFutures() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.variationFutures;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 99 / 0;
        }
        return d;
    }

    @Exclude
    public final double getVariationDolAndWdoStep() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.variationDolAndWdoStep;
        int i4 = i3 + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double getVariationDolAndWdo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.variationDolAndWdo;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Boolean getUnlockTurboTrade() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.unlockTurboTrade;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final ValidityEnum getOrderValidity() {
        ValidityEnum validityEnum;
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            validityEnum = this.orderValidity;
            int i4 = 66 / 0;
        } else {
            validityEnum = this.orderValidity;
        }
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return validityEnum;
    }

    public final StockTypeEnum getDefaultTradeType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        StockTypeEnum stockTypeEnum = this.defaultTradeType;
        int i5 = i2 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return stockTypeEnum;
    }

    public final Boolean getConfirmOperations() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.confirmOperations;
        int i4 = i2 + 17;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final StockTradingSettings copy(StockTypeEnum defaultTradeType, Boolean unlockTurboTrade, ValidityEnum orderValidity, Boolean confirmOperations, Double variationVista, Double variationOptions, Double variationFutures, Double variationIndAndWin, Double variationDolAndWdo, Boolean isTermAccepted, double variationVistaStep, double variationOptionsStep, double variationFuturesStep, double variationIndAndWinStep, double variationDolAndWdoStep) {
        int i = 2 % 2;
        StockTradingSettings stockTradingSettings = new StockTradingSettings(defaultTradeType, unlockTurboTrade, orderValidity, confirmOperations, variationVista, variationOptions, variationFutures, variationIndAndWin, variationDolAndWdo, isTermAccepted, variationVistaStep, variationOptionsStep, variationFuturesStep, variationIndAndWinStep, variationDolAndWdoStep);
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingSettings;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.variationDolAndWdo;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.variationIndAndWin;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.variationFutures;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.variationOptions;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.variationVista;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Boolean bool = this.confirmOperations;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ValidityEnum component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.orderValidity;
        }
        throw null;
    }

    public final Boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.unlockTurboTrade;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component15() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.variationDolAndWdoStep;
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.variationIndAndWinStep;
        int i5 = i3 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component13() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.variationFuturesStep;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return d;
    }

    public final double component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.variationOptionsStep;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.variationVistaStep;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isTermAccepted;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final StockTypeEnum component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        StockTypeEnum stockTypeEnum = this.defaultTradeType;
        int i4 = i2 + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTypeEnum;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingSettings copy$default(StockTradingSettings stockTradingSettings, StockTypeEnum stockTypeEnum, Boolean bool, ValidityEnum validityEnum, Boolean bool2, Double d, Double d2, Double d3, Double d4, Double d5, Boolean bool3, double d6, double d7, double d8, double d9, double d10, int i, Object obj) {
        StockTypeEnum stockTypeEnum2;
        ValidityEnum validityEnum2;
        Boolean bool4;
        Double d11;
        Double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 1;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            stockTypeEnum2 = stockTradingSettings.defaultTradeType;
        } else {
            stockTypeEnum2 = stockTypeEnum;
        }
        Boolean bool5 = (i & 2) != 0 ? stockTradingSettings.unlockTurboTrade : bool;
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 125;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                ValidityEnum validityEnum3 = stockTradingSettings.orderValidity;
                obj2.hashCode();
                throw null;
            }
            validityEnum2 = stockTradingSettings.orderValidity;
        } else {
            validityEnum2 = validityEnum;
        }
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage + 105;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                bool4 = stockTradingSettings.confirmOperations;
                int i7 = 51 / 0;
            } else {
                bool4 = stockTradingSettings.confirmOperations;
            }
        } else {
            bool4 = bool2;
        }
        Double d18 = (i & 16) != 0 ? stockTradingSettings.variationVista : d;
        if ((i & 32) != 0) {
            int i8 = IsEnabledMessage + 125;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                Double d19 = stockTradingSettings.variationOptions;
                obj2.hashCode();
                throw null;
            }
            d11 = stockTradingSettings.variationOptions;
        } else {
            d11 = d2;
        }
        if ((i & 64) != 0) {
            int i9 = IsEnabledMessage + 113;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            d12 = stockTradingSettings.variationFutures;
        } else {
            d12 = d3;
        }
        Double d20 = (i & 128) != 0 ? stockTradingSettings.variationIndAndWin : d4;
        Double d21 = (i & 256) != 0 ? stockTradingSettings.variationDolAndWdo : d5;
        Boolean bool6 = (i & 512) != 0 ? stockTradingSettings.isTermAccepted : bool3;
        double d22 = (i & 1024) != 0 ? stockTradingSettings.variationVistaStep : d6;
        if ((i & 2048) != 0) {
            int i11 = ColorUtils + 15;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            d13 = d22;
            d14 = stockTradingSettings.variationOptionsStep;
            if (i12 == 0) {
                int i13 = 73 / 0;
            }
        } else {
            d13 = d22;
            d14 = d7;
        }
        double d23 = d14;
        double d24 = (i & 4096) != 0 ? stockTradingSettings.variationFuturesStep : d8;
        if ((i & 8192) != 0) {
            int i14 = ColorUtils + 13;
            IsEnabledMessage = i14 % 128;
            if (i14 % 2 == 0) {
                double d25 = stockTradingSettings.variationIndAndWinStep;
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            d15 = d24;
            d16 = stockTradingSettings.variationIndAndWinStep;
        } else {
            d15 = d24;
            d16 = d9;
        }
        if ((i & 16384) != 0) {
            d17 = stockTradingSettings.variationDolAndWdoStep;
            int i15 = IsEnabledMessage + 73;
            ColorUtils = i15 % 128;
            int i16 = i15 % 2;
        } else {
            d17 = d10;
        }
        return stockTradingSettings.copy(stockTypeEnum2, bool5, validityEnum2, bool4, d18, d11, d12, d20, d21, bool6, d13, d23, d15, d16, d17);
    }

    public StockTradingSettings() {
        this(null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 32767, null);
    }
}
