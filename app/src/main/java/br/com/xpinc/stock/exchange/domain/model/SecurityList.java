package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001aJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0012\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001aJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010\u001dJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b*\u0010\u001dJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b+\u0010\u001dJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010\u001dJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001aJè\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b6\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010:R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u00107\u001a\u0004\b;\u0010\u001a\"\u0004\b<\u0010:R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010=\u001a\u0004\b>\u0010\u001d\"\u0004\b?\u0010@R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010=\u001a\u0004\bA\u0010\u001d\"\u0004\bB\u0010@R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010=\u001a\u0004\bC\u0010\u001d\"\u0004\bD\u0010@R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00107\u001a\u0004\bE\u0010\u001a\"\u0004\bF\u0010:R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00107\u001a\u0004\bG\u0010\u001a\"\u0004\bH\u0010:R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00107\u001a\u0004\bI\u0010\u001a\"\u0004\bJ\u0010:R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010=\u001a\u0004\bK\u0010\u001d\"\u0004\bL\u0010@R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00107\u001a\u0004\bM\u0010\u001a\"\u0004\bN\u0010:R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010=\u001a\u0004\bO\u0010\u001d\"\u0004\bP\u0010@R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010Q\u001a\u0004\bR\u0010'\"\u0004\bS\u0010TR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u00107\u001a\u0004\bU\u0010\u001a\"\u0004\bV\u0010:R$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010=\u001a\u0004\bW\u0010\u001d\"\u0004\bX\u0010@R$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010=\u001a\u0004\bY\u0010\u001d\"\u0004\bZ\u0010@R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010=\u001a\u0004\b[\u0010\u001d\"\u0004\b\\\u0010@R$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010=\u001a\u0004\b]\u0010\u001d\"\u0004\b^\u0010@R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u00107\u001a\u0004\b_\u0010\u001a\"\u0004\b`\u0010:"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "", "", "id", "stock", "", "minOrderQuantity", "contractMultiplier", "priceDivisor", "shortSecurity", "securityId", "asset", "minPriceIncrement", "description", "securitySubType", "", "decimalPlaces", "idSource", "putOrCall", "exerciseStyle", "currencyIndex", "multiplier", "securityExchange", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/lang/Integer;", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getStock", "setStock", "Ljava/lang/Double;", "getMinOrderQuantity", "setMinOrderQuantity", "(Ljava/lang/Double;)V", "getContractMultiplier", "setContractMultiplier", "getPriceDivisor", "setPriceDivisor", "getShortSecurity", "setShortSecurity", "getSecurityId", "setSecurityId", "getAsset", "setAsset", "getMinPriceIncrement", "setMinPriceIncrement", "getDescription", "setDescription", "getSecuritySubType", "setSecuritySubType", "Ljava/lang/Integer;", "getDecimalPlaces", "setDecimalPlaces", "(Ljava/lang/Integer;)V", "getIdSource", "setIdSource", "getPutOrCall", "setPutOrCall", "getExerciseStyle", "setExerciseStyle", "getCurrencyIndex", "setCurrencyIndex", "getMultiplier", "setMultiplier", "getSecurityExchange", "setSecurityExchange"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SecurityList {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private String asset;
    private Double contractMultiplier;
    private Double currencyIndex;
    private Integer decimalPlaces;
    private String description;
    private Double exerciseStyle;
    private String id;
    private String idSource;
    private Double minOrderQuantity;
    private Double minPriceIncrement;
    private Double multiplier;
    private Double priceDivisor;
    private Double putOrCall;
    private String securityExchange;
    private String securityId;
    private Double securitySubType;
    private String shortSecurity;
    private String stock;

    public SecurityList(String str, String str2, Double d, Double d2, Double d3, String str3, String str4, String str5, Double d4, String str6, Double d5, Integer num, String str7, Double d6, Double d7, Double d8, Double d9, String str8) {
        this.id = str;
        this.stock = str2;
        this.minOrderQuantity = d;
        this.contractMultiplier = d2;
        this.priceDivisor = d3;
        this.shortSecurity = str3;
        this.securityId = str4;
        this.asset = str5;
        this.minPriceIncrement = d4;
        this.description = str6;
        this.securitySubType = d5;
        this.decimalPlaces = num;
        this.idSource = str7;
        this.putOrCall = d6;
        this.exerciseStyle = d7;
        this.currencyIndex = d8;
        this.multiplier = d9;
        this.securityExchange = str8;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.stock;
        Double d = this.minOrderQuantity;
        Double d2 = this.contractMultiplier;
        Double d3 = this.priceDivisor;
        String str3 = this.shortSecurity;
        String str4 = this.securityId;
        String str5 = this.asset;
        Double d4 = this.minPriceIncrement;
        String str6 = this.description;
        Double d5 = this.securitySubType;
        Integer num = this.decimalPlaces;
        String str7 = this.idSource;
        Double d6 = this.putOrCall;
        Double d7 = this.exerciseStyle;
        Double d8 = this.currencyIndex;
        Double d9 = this.multiplier;
        String str8 = this.securityExchange;
        StringBuilder sb = new StringBuilder("SecurityList(id=");
        sb.append(str);
        sb.append(", stock=");
        sb.append(str2);
        sb.append(", minOrderQuantity=");
        sb.append(d);
        sb.append(", contractMultiplier=");
        sb.append(d2);
        sb.append(", priceDivisor=");
        sb.append(d3);
        sb.append(", shortSecurity=");
        sb.append(str3);
        sb.append(", securityId=");
        sb.append(str4);
        sb.append(", asset=");
        sb.append(str5);
        sb.append(", minPriceIncrement=");
        sb.append(d4);
        sb.append(", description=");
        sb.append(str6);
        sb.append(", securitySubType=");
        sb.append(d5);
        sb.append(", decimalPlaces=");
        sb.append(num);
        sb.append(", idSource=");
        sb.append(str7);
        sb.append(", putOrCall=");
        sb.append(d6);
        sb.append(", exerciseStyle=");
        sb.append(d7);
        sb.append(", currencyIndex=");
        sb.append(d8);
        sb.append(", multiplier=");
        sb.append(d9);
        sb.append(", securityExchange=");
        sb.append(str8);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setStock(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.stock = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setShortSecurity(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.shortSecurity = str;
        int i5 = i3 + 27;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSecuritySubType(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.securitySubType = d;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSecurityId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.securityId = str;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setSecurityExchange(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.securityExchange = str;
        int i5 = i2 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPutOrCall(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.putOrCall = d;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPriceDivisor(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.priceDivisor = d;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setMultiplier(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.multiplier = d;
        if (i4 == 0) {
            int i5 = 37 / 0;
        }
        int i6 = i2 + 53;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setMinPriceIncrement(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.minPriceIncrement = d;
        int i5 = i3 + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
    }

    public final void setMinOrderQuantity(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.minOrderQuantity = d;
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setIdSource(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.idSource = str;
        int i5 = i3 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.id = str;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setExerciseStyle(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.exerciseStyle = d;
        int i5 = i2 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.description = str;
        if (i4 == 0) {
            int i5 = 13 / 0;
        }
        int i6 = i3 + 21;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setDecimalPlaces(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.decimalPlaces = num;
        if (i4 != 0) {
            int i5 = 87 / 0;
        }
        int i6 = i2 + 53;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setCurrencyIndex(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.currencyIndex = d;
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
    }

    public final void setContractMultiplier(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.contractMultiplier = d;
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAsset(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.asset = str;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        String str = this.id;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.stock;
        int iHashCode6 = 1;
        if (str2 == null) {
            int i2 = ColorUtilsCompanion + 87;
            IsEnabledMessageCompanion = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str2.hashCode();
        }
        Double d = this.minOrderQuantity;
        int iHashCode7 = d == null ? 0 : d.hashCode();
        Double d2 = this.contractMultiplier;
        int iHashCode8 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.priceDivisor;
        if (d3 == null) {
            int i3 = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i3 % 128;
            iHashCode2 = i3 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = d3.hashCode();
        }
        String str3 = this.shortSecurity;
        if (str3 == null) {
            int i4 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                iHashCode6 = 0;
            }
        } else {
            iHashCode6 = str3.hashCode();
        }
        String str4 = this.securityId;
        int iHashCode9 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.asset;
        if (str5 == null) {
            int i5 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str5.hashCode();
        }
        Double d4 = this.minPriceIncrement;
        int iHashCode10 = d4 == null ? 0 : d4.hashCode();
        String str6 = this.description;
        if (str6 == null) {
            int i7 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str6.hashCode();
        }
        Double d5 = this.securitySubType;
        int iHashCode11 = d5 == null ? 0 : d5.hashCode();
        Integer num = this.decimalPlaces;
        int iHashCode12 = num == null ? 0 : num.hashCode();
        String str7 = this.idSource;
        int iHashCode13 = str7 == null ? 0 : str7.hashCode();
        Double d6 = this.putOrCall;
        int iHashCode14 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.exerciseStyle;
        int iHashCode15 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.currencyIndex;
        int iHashCode16 = d8 == null ? 0 : d8.hashCode();
        Double d9 = this.multiplier;
        int iHashCode17 = d9 == null ? 0 : d9.hashCode();
        String str8 = this.securityExchange;
        return (((((((((((((((((((((((((((((((((iHashCode5 * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode2) * 31) + iHashCode6) * 31) + iHashCode9) * 31) + iHashCode3) * 31) + iHashCode10) * 31) + iHashCode4) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + (str8 != null ? str8.hashCode() : 0);
    }

    public final String getStock() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.stock;
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public final String getShortSecurity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.shortSecurity;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getSecuritySubType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.securitySubType;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getSecurityId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.securityId;
        int i4 = i3 + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getSecurityExchange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.securityExchange;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getPutOrCall() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.putOrCall;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getPriceDivisor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Double d = this.priceDivisor;
        int i4 = i3 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getMultiplier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.multiplier;
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getMinPriceIncrement() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.minPriceIncrement;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getMinOrderQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.minOrderQuantity;
        int i4 = i2 + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String getIdSource() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.idSource;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getId() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.id;
            int i4 = 78 / 0;
        } else {
            str = this.id;
        }
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getExerciseStyle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.exerciseStyle;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final Integer getDecimalPlaces() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.decimalPlaces;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return num;
    }

    public final Double getCurrencyIndex() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.currencyIndex;
        int i4 = i3 + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double getContractMultiplier() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.contractMultiplier;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getAsset() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.asset;
        int i5 = i3 + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecurityList)) {
            return false;
        }
        SecurityList securityList = (SecurityList) other;
        if (!Intrinsics.areEqual(this.id, securityList.id) || !Intrinsics.areEqual(this.stock, securityList.stock) || !Intrinsics.areEqual((Object) this.minOrderQuantity, (Object) securityList.minOrderQuantity) || !Intrinsics.areEqual((Object) this.contractMultiplier, (Object) securityList.contractMultiplier)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.priceDivisor, (Object) securityList.priceDivisor)) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 1;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 19;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 25 / 0;
            }
            return false;
        }
        if (Intrinsics.areEqual(this.shortSecurity, securityList.shortSecurity) && Intrinsics.areEqual(this.securityId, securityList.securityId) && !(!Intrinsics.areEqual(this.asset, securityList.asset))) {
            if (!Intrinsics.areEqual((Object) this.minPriceIncrement, (Object) securityList.minPriceIncrement)) {
                int i7 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.description, securityList.description) && Intrinsics.areEqual((Object) this.securitySubType, (Object) securityList.securitySubType) && Intrinsics.areEqual(this.decimalPlaces, securityList.decimalPlaces)) {
                if (!Intrinsics.areEqual(this.idSource, securityList.idSource)) {
                    int i9 = ColorUtilsCompanion + 27;
                    IsEnabledMessageCompanion = i9 % 128;
                    int i10 = i9 % 2;
                    return false;
                }
                if (!Intrinsics.areEqual((Object) this.putOrCall, (Object) securityList.putOrCall)) {
                    return false;
                }
                if (!Intrinsics.areEqual((Object) this.exerciseStyle, (Object) securityList.exerciseStyle)) {
                    int i11 = IsEnabledMessageCompanion + 61;
                    ColorUtilsCompanion = i11 % 128;
                    return i11 % 2 == 0;
                }
                if (!Intrinsics.areEqual((Object) this.currencyIndex, (Object) securityList.currencyIndex)) {
                    int i12 = ColorUtilsCompanion + 89;
                    IsEnabledMessageCompanion = i12 % 128;
                    return i12 % 2 != 0;
                }
                if (Intrinsics.areEqual((Object) this.multiplier, (Object) securityList.multiplier)) {
                    return Intrinsics.areEqual(this.securityExchange, securityList.securityExchange);
                }
                int i13 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i13 % 128;
                int i14 = i13 % 2;
                return false;
            }
        }
        return false;
    }

    public final SecurityList copy(String id, String stock, Double minOrderQuantity, Double contractMultiplier, Double priceDivisor, String shortSecurity, String securityId, String asset, Double minPriceIncrement, String description, Double securitySubType, Integer decimalPlaces, String idSource, Double putOrCall, Double exerciseStyle, Double currencyIndex, Double multiplier, String securityExchange) {
        int i = 2 % 2;
        SecurityList securityList = new SecurityList(id, stock, minOrderQuantity, contractMultiplier, priceDivisor, shortSecurity, securityId, asset, minPriceIncrement, description, securitySubType, decimalPlaces, idSource, putOrCall, exerciseStyle, currencyIndex, multiplier, securityExchange);
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return securityList;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.minPriceIncrement;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.asset;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.securityId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.shortSecurity;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.priceDivisor;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
        return d;
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.contractMultiplier;
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.minOrderQuantity;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component18() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.securityExchange;
        int i4 = i2 + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.multiplier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component16() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.currencyIndex;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return d;
    }

    public final Double component15() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.exerciseStyle;
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.putOrCall;
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.idSource;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer component12() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.decimalPlaces;
        int i5 = i3 + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.securitySubType;
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SecurityList copy$default(SecurityList securityList, String str, String str2, Double d, Double d2, Double d3, String str3, String str4, String str5, Double d4, String str6, Double d5, Integer num, String str7, Double d6, Double d7, Double d8, Double d9, String str8, int i, Object obj) {
        String str9;
        Double d10;
        String str10;
        String str11;
        Double d11;
        String str12;
        Double d12;
        Double d13;
        Double d14;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 1;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 || (i & 1) == 0) {
            str9 = str;
        } else {
            int i5 = i4 + 95;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str13 = securityList.id;
                throw null;
            }
            str9 = securityList.id;
        }
        String str14 = (i & 2) != 0 ? securityList.stock : str2;
        Double d15 = (i & 4) != 0 ? securityList.minOrderQuantity : d;
        Double d16 = (i & 8) != 0 ? securityList.contractMultiplier : d2;
        if ((i & 16) != 0) {
            int i6 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            d10 = securityList.priceDivisor;
        } else {
            d10 = d3;
        }
        String str15 = (i & 32) != 0 ? securityList.shortSecurity : str3;
        if ((i & 64) != 0) {
            int i8 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str10 = securityList.securityId;
        } else {
            str10 = str4;
        }
        if ((i & 128) != 0) {
            str11 = securityList.asset;
            int i10 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            str11 = str5;
        }
        if ((i & 256) != 0) {
            int i12 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            d11 = securityList.minPriceIncrement;
        } else {
            d11 = d4;
        }
        String str16 = (i & 512) != 0 ? securityList.description : str6;
        Double d17 = (i & 1024) != 0 ? securityList.securitySubType : d5;
        Integer num2 = (i & 2048) != 0 ? securityList.decimalPlaces : num;
        String str17 = (i & 4096) != 0 ? securityList.idSource : str7;
        Double d18 = (i & 8192) != 0 ? securityList.putOrCall : d6;
        if ((i & 16384) != 0) {
            int i14 = IsEnabledMessageCompanion + 35;
            str12 = str17;
            ColorUtilsCompanion = i14 % 128;
            if (i14 % 2 == 0) {
                Double d19 = securityList.exerciseStyle;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d12 = securityList.exerciseStyle;
        } else {
            str12 = str17;
            d12 = d7;
        }
        if ((32768 & i) != 0) {
            int i15 = IsEnabledMessageCompanion + 9;
            d13 = d12;
            ColorUtilsCompanion = i15 % 128;
            if (i15 % 2 == 0) {
                Double d20 = securityList.currencyIndex;
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            d14 = securityList.currencyIndex;
        } else {
            d13 = d12;
            d14 = d8;
        }
        return securityList.copy(str9, str14, d15, d16, d10, str15, str10, str11, d11, str16, d17, num2, str12, d18, d13, d14, (65536 & i) != 0 ? securityList.multiplier : d9, (i & 131072) != 0 ? securityList.securityExchange : str8);
    }
}
