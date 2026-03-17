package br.com.xpinc.stock.exchange.data.model;

import br.com.xpinc.stock.exchange.domain.model.SecurityList;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.squareup.moshi.Json;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010 J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001dJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001dJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0012\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b-\u0010 J\u0012\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b.\u0010 J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010 J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001dJè\u0001\u00101\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u0002042\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b9\u0010\u001dR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010\u001d\"\u0004\b<\u0010=R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010:\u001a\u0004\b>\u0010\u001d\"\u0004\b?\u0010=R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010@\u001a\u0004\bA\u0010 \"\u0004\bB\u0010CR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010@\u001a\u0004\bD\u0010 \"\u0004\bE\u0010CR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010@\u001a\u0004\bF\u0010 \"\u0004\bG\u0010CR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010:\u001a\u0004\bH\u0010\u001d\"\u0004\bI\u0010=R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010:\u001a\u0004\bJ\u0010\u001d\"\u0004\bK\u0010=R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010:\u001a\u0004\bL\u0010\u001d\"\u0004\bM\u0010=R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010@\u001a\u0004\bN\u0010 \"\u0004\bO\u0010CR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010:\u001a\u0004\bP\u0010\u001d\"\u0004\bQ\u0010=R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010@\u001a\u0004\bR\u0010 \"\u0004\bS\u0010CR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010T\u001a\u0004\bU\u0010*\"\u0004\bV\u0010WR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010:\u001a\u0004\bX\u0010\u001d\"\u0004\bY\u0010=R$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010@\u001a\u0004\bZ\u0010 \"\u0004\b[\u0010CR$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010@\u001a\u0004\b\\\u0010 \"\u0004\b]\u0010CR$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010@\u001a\u0004\b^\u0010 \"\u0004\b_\u0010CR$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010@\u001a\u0004\b`\u0010 \"\u0004\ba\u0010CR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010:\u001a\u0004\bb\u0010\u001d\"\u0004\bc\u0010="}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "", "", "id", "stock", "", "minOrderQuantity", "contractMultiplier", "priceDivisor", "shortSecurity", "securityId", "asset", "minPriceIncrement", "description", "securitySubType", "", "decimalPlaces", "idSource", "putOrCall", "exerciseStyle", "currencyIndex", "multiplier", "securityExchange", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "toDomain", "()Lbr/com/xpinc/stock/exchange/domain/model/SecurityList;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/lang/Integer;", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getStock", "setStock", "Ljava/lang/Double;", "getMinOrderQuantity", "setMinOrderQuantity", "(Ljava/lang/Double;)V", "getContractMultiplier", "setContractMultiplier", "getPriceDivisor", "setPriceDivisor", "getShortSecurity", "setShortSecurity", "getSecurityId", "setSecurityId", "getAsset", "setAsset", "getMinPriceIncrement", "setMinPriceIncrement", "getDescription", "setDescription", "getSecuritySubType", "setSecuritySubType", "Ljava/lang/Integer;", "getDecimalPlaces", "setDecimalPlaces", "(Ljava/lang/Integer;)V", "getIdSource", "setIdSource", "getPutOrCall", "setPutOrCall", "getExerciseStyle", "setExerciseStyle", "getCurrencyIndex", "setCurrencyIndex", "getMultiplier", "setMultiplier", "getSecurityExchange", "setSecurityExchange"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SecurityListResponse {
    private static int IsEnabledMessage = 1;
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

    public SecurityListResponse(@Json(name = "Id") String str, @Json(name = "Stock") String str2, @Json(name = "MinOrderQuantity") Double d, @Json(name = "ContractMultiplier") Double d2, @Json(name = "PriceDivisor") Double d3, @Json(name = "ShortSecurity") String str3, @Json(name = "SecurityId") String str4, @Json(name = "Asset") String str5, @Json(name = "MinPriceIncrement") Double d4, @Json(name = "Description") String str6, @Json(name = "SecuritySubType") Double d5, @Json(name = "DecimalPlaces") Integer num, @Json(name = "IdSource") String str7, @Json(name = "PutOrCall") Double d6, @Json(name = "ExerciseStyle") Double d7, @Json(name = "CurrencyIndex") Double d8, @Json(name = "Multiplier") Double d9, @Json(name = "SecurityExchange") String str8) {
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

    public final SecurityList toDomain() {
        int i = 2 % 2;
        SecurityList securityList = new SecurityList(this.id, this.stock, this.minOrderQuantity, this.contractMultiplier, this.priceDivisor, this.shortSecurity, this.securityId, this.asset, this.minPriceIncrement, this.description, this.securitySubType, this.decimalPlaces, this.idSource, this.putOrCall, this.exerciseStyle, this.currencyIndex, this.multiplier, this.securityExchange);
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return securityList;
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
        StringBuilder sb = new StringBuilder("SecurityListResponse(id=");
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
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setStock(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.stock = str;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setShortSecurity(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.shortSecurity = str;
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSecuritySubType(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.securitySubType = d;
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setSecurityId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.securityId = str;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setSecurityExchange(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.securityExchange = str;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setPutOrCall(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.putOrCall = d;
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
    }

    public final void setPriceDivisor(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.priceDivisor = d;
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
    }

    public final void setMultiplier(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.multiplier = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMinPriceIncrement(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.minPriceIncrement = d;
        int i5 = i3 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMinOrderQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.minOrderQuantity = d;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
    }

    public final void setIdSource(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.idSource = str;
        int i5 = i3 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.id = str;
        int i5 = i2 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setExerciseStyle(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.exerciseStyle = d;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDecimalPlaces(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.decimalPlaces = num;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setCurrencyIndex(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.currencyIndex = d;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setContractMultiplier(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.contractMultiplier = d;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAsset(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.asset = str;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        int iHashCode4;
        int i2 = 2 % 2;
        String str = this.id;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.stock;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        Double d = this.minOrderQuantity;
        if (d == null) {
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
            int i3 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 % 4;
            }
        }
        Double d2 = this.contractMultiplier;
        int iHashCode7 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.priceDivisor;
        int iHashCode8 = d3 == null ? 0 : d3.hashCode();
        String str3 = this.shortSecurity;
        int iHashCode9 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.securityId;
        int iHashCode10 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.asset;
        if (str5 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str5.hashCode();
            int i5 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        Double d4 = this.minPriceIncrement;
        int iHashCode11 = d4 == null ? 0 : d4.hashCode();
        String str6 = this.description;
        if (str6 == null) {
            int i7 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str6.hashCode();
        }
        Double d5 = this.securitySubType;
        int iHashCode12 = d5 == null ? 0 : d5.hashCode();
        Integer num = this.decimalPlaces;
        int iHashCode13 = num == null ? 0 : num.hashCode();
        String str7 = this.idSource;
        int iHashCode14 = str7 == null ? 0 : str7.hashCode();
        Double d6 = this.putOrCall;
        if (d6 == null) {
            int i9 = IsEnabledMessage + 35;
            i = iHashCode14;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            iHashCode4 = 0;
        } else {
            i = iHashCode14;
            iHashCode4 = d6.hashCode();
        }
        Double d7 = this.exerciseStyle;
        int iHashCode15 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.currencyIndex;
        int iHashCode16 = d8 == null ? 0 : d8.hashCode();
        Double d9 = this.multiplier;
        int iHashCode17 = d9 == null ? 0 : d9.hashCode();
        String str8 = this.securityExchange;
        return (((((((((((((((((((((((((((((((((iHashCode5 * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode2) * 31) + iHashCode11) * 31) + iHashCode3) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + i) * 31) + iHashCode4) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + (str8 != null ? str8.hashCode() : 0);
    }

    public final String getStock() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.stock;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    public final String getShortSecurity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.shortSecurity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getSecuritySubType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.securitySubType;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getSecurityId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.securityId;
        }
        throw null;
    }

    public final String getSecurityExchange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.securityExchange;
        int i5 = i2 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getPutOrCall() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Double d = this.putOrCall;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double getPriceDivisor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.priceDivisor;
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return d;
    }

    public final Double getMultiplier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.multiplier;
        int i5 = i3 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getMinPriceIncrement() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.minPriceIncrement;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getMinOrderQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.minOrderQuantity;
        int i4 = i3 + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String getIdSource() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.idSource;
        int i4 = i2 + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return str;
    }

    public final Double getExerciseStyle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.exerciseStyle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getDecimalPlaces() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.decimalPlaces;
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getCurrencyIndex() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.currencyIndex;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getContractMultiplier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.contractMultiplier;
        }
        throw null;
    }

    public final String getAsset() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.asset;
        int i4 = i2 + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.exchange.data.model.SecurityListResponse) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        r6 = (br.com.xpinc.stock.exchange.data.model.SecurityListResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.id, r6.id) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        r6 = br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessage + 43;
        br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessageCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if ((r6 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.stock, r6.stock) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.minOrderQuantity, (java.lang.Object) r6.minOrderQuantity) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.contractMultiplier, (java.lang.Object) r6.contractMultiplier) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
    
        r6 = br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessage + 7;
        br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.priceDivisor, (java.lang.Object) r6.priceDivisor) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0070, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0079, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.shortSecurity, r6.shortSecurity) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.securityId, r6.securityId) == true) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.asset, r6.asset) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        r6 = br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessageCompanion + 101;
        br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009a, code lost:
    
        if ((r6 % 2) == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a7, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.minPriceIncrement, (java.lang.Object) r6.minPriceIncrement) != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a9, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b2, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b4, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00be, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.securitySubType, (java.lang.Object) r6.securitySubType)) == true) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c8, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.decimalPlaces, r6.decimalPlaces) != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ca, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d3, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.idSource, r6.idSource) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d5, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00de, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.putOrCall, (java.lang.Object) r6.putOrCall) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e0, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e9, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.exerciseStyle, (java.lang.Object) r6.exerciseStyle) != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00eb, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f5, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.currencyIndex, (java.lang.Object) r6.currencyIndex)) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f7, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0100, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r5.multiplier, (java.lang.Object) r6.multiplier) != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0102, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x010b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.securityExchange, r6.securityExchange) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x010d, code lost:
    
        r6 = br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessageCompanion + 81;
        br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0116, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0117, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0118, code lost:
    
        r6 = br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessageCompanion + 9;
        br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0121, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r3 = r3 + 1;
        br.com.xpinc.stock.exchange.data.model.SecurityListResponse.IsEnabledMessageCompanion = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.model.SecurityListResponse.equals(java.lang.Object):boolean");
    }

    public final SecurityListResponse copy(@Json(name = "Id") String id, @Json(name = "Stock") String stock, @Json(name = "MinOrderQuantity") Double minOrderQuantity, @Json(name = "ContractMultiplier") Double contractMultiplier, @Json(name = "PriceDivisor") Double priceDivisor, @Json(name = "ShortSecurity") String shortSecurity, @Json(name = "SecurityId") String securityId, @Json(name = "Asset") String asset, @Json(name = "MinPriceIncrement") Double minPriceIncrement, @Json(name = "Description") String description, @Json(name = "SecuritySubType") Double securitySubType, @Json(name = "DecimalPlaces") Integer decimalPlaces, @Json(name = "IdSource") String idSource, @Json(name = "PutOrCall") Double putOrCall, @Json(name = "ExerciseStyle") Double exerciseStyle, @Json(name = "CurrencyIndex") Double currencyIndex, @Json(name = "Multiplier") Double multiplier, @Json(name = "SecurityExchange") String securityExchange) {
        int i = 2 % 2;
        SecurityListResponse securityListResponse = new SecurityListResponse(id, stock, minOrderQuantity, contractMultiplier, priceDivisor, shortSecurity, securityId, asset, minPriceIncrement, description, securitySubType, decimalPlaces, idSource, putOrCall, exerciseStyle, currencyIndex, multiplier, securityExchange);
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return securityListResponse;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.minPriceIncrement;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.asset;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.securityId;
        int i4 = i3 + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.shortSecurity;
        int i4 = i2 + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.priceDivisor;
        int i5 = i3 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.contractMultiplier;
        }
        int i3 = 2 / 0;
        return this.contractMultiplier;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.minOrderQuantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.stock;
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component18() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.securityExchange;
        }
        throw null;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.multiplier;
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
        return d;
    }

    public final Double component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.currencyIndex;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.exerciseStyle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.putOrCall;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component13() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.idSource;
            int i4 = 12 / 0;
        } else {
            str = this.idSource;
        }
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.decimalPlaces;
        }
        throw null;
    }

    public final Double component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.securitySubType;
        int i5 = i2 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
        return str;
    }

    public static /* synthetic */ SecurityListResponse copy$default(SecurityListResponse securityListResponse, String str, String str2, Double d, Double d2, Double d3, String str3, String str4, String str5, Double d4, String str6, Double d5, Integer num, String str7, Double d6, Double d7, Double d8, Double d9, String str8, int i, Object obj) {
        Double d10;
        String str9;
        String str10;
        Integer num2;
        String str11;
        int i2 = 2 % 2;
        String str12 = (i & 1) != 0 ? securityListResponse.id : str;
        String str13 = (i & 2) != 0 ? securityListResponse.stock : str2;
        Double d11 = (i & 4) != 0 ? securityListResponse.minOrderQuantity : d;
        Double d12 = (i & 8) != 0 ? securityListResponse.contractMultiplier : d2;
        if ((i & 16) != 0) {
            int i3 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            d10 = securityListResponse.priceDivisor;
        } else {
            d10 = d3;
        }
        String str14 = (i & 32) != 0 ? securityListResponse.shortSecurity : str3;
        if ((i & 64) != 0) {
            int i5 = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str9 = securityListResponse.securityId;
        } else {
            str9 = str4;
        }
        if ((i & 128) != 0) {
            int i7 = IsEnabledMessageCompanion;
            int i8 = i7 + 23;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                String str15 = securityListResponse.asset;
                throw null;
            }
            str10 = securityListResponse.asset;
            int i9 = i7 + 75;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        } else {
            str10 = str5;
        }
        Double d13 = (i & 256) != 0 ? securityListResponse.minPriceIncrement : d4;
        String str16 = (i & 512) != 0 ? securityListResponse.description : str6;
        Double d14 = (i & 1024) != 0 ? securityListResponse.securitySubType : d5;
        Integer num3 = (i & 2048) != 0 ? securityListResponse.decimalPlaces : num;
        if ((i & 4096) != 0) {
            int i11 = IsEnabledMessageCompanion + 19;
            num2 = num3;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            str11 = securityListResponse.idSource;
        } else {
            num2 = num3;
            str11 = str7;
        }
        return securityListResponse.copy(str12, str13, d11, d12, d10, str14, str9, str10, d13, str16, d14, num2, str11, (i & 8192) != 0 ? securityListResponse.putOrCall : d6, (i & 16384) != 0 ? securityListResponse.exerciseStyle : d7, (i & 32768) != 0 ? securityListResponse.currencyIndex : d8, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? securityListResponse.multiplier : d9, (i & 131072) != 0 ? securityListResponse.securityExchange : str8);
    }
}
