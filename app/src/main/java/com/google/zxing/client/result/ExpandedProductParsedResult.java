package com.google.zxing.client.result;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public final class ExpandedProductParsedResult extends ParsedResult {
    public static final String KILOGRAM = "KG";
    public static final String POUND = "LB";
    private final String bestBeforeDate;
    private final String expirationDate;
    private final String lotNumber;
    private final String packagingDate;
    private final String price;
    private final String priceCurrency;
    private final String priceIncrement;
    private final String productID;
    private final String productionDate;
    private final String rawText;
    private final String sscc;
    private final Map<String, String> uncommonAIs;
    private final String weight;
    private final String weightIncrement;
    private final String weightType;

    public ExpandedProductParsedResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        super(ParsedResultType.PRODUCT);
        this.rawText = str;
        this.productID = str2;
        this.sscc = str3;
        this.lotNumber = str4;
        this.productionDate = str5;
        this.packagingDate = str6;
        this.bestBeforeDate = str7;
        this.expirationDate = str8;
        this.weight = str9;
        this.weightType = str10;
        this.weightIncrement = str11;
        this.price = str12;
        this.priceIncrement = str13;
        this.priceCurrency = str14;
        this.uncommonAIs = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ExpandedProductParsedResult)) {
            return false;
        }
        ExpandedProductParsedResult expandedProductParsedResult = (ExpandedProductParsedResult) obj;
        return Objects.equals(this.productID, expandedProductParsedResult.productID) && Objects.equals(this.sscc, expandedProductParsedResult.sscc) && Objects.equals(this.lotNumber, expandedProductParsedResult.lotNumber) && Objects.equals(this.productionDate, expandedProductParsedResult.productionDate) && Objects.equals(this.bestBeforeDate, expandedProductParsedResult.bestBeforeDate) && Objects.equals(this.expirationDate, expandedProductParsedResult.expirationDate) && Objects.equals(this.weight, expandedProductParsedResult.weight) && Objects.equals(this.weightType, expandedProductParsedResult.weightType) && Objects.equals(this.weightIncrement, expandedProductParsedResult.weightIncrement) && Objects.equals(this.price, expandedProductParsedResult.price) && Objects.equals(this.priceIncrement, expandedProductParsedResult.priceIncrement) && Objects.equals(this.priceCurrency, expandedProductParsedResult.priceCurrency) && Objects.equals(this.uncommonAIs, expandedProductParsedResult.uncommonAIs);
    }

    public final int hashCode() {
        int iHashCode = Objects.hashCode(this.productID);
        int iHashCode2 = Objects.hashCode(this.sscc);
        int iHashCode3 = Objects.hashCode(this.lotNumber);
        int iHashCode4 = Objects.hashCode(this.productionDate);
        int iHashCode5 = Objects.hashCode(this.bestBeforeDate);
        int iHashCode6 = Objects.hashCode(this.expirationDate);
        int iHashCode7 = Objects.hashCode(this.weight);
        int iHashCode8 = Objects.hashCode(this.weightType);
        int iHashCode9 = Objects.hashCode(this.weightIncrement);
        int iHashCode10 = Objects.hashCode(this.price);
        int iHashCode11 = Objects.hashCode(this.priceIncrement);
        return (((((((((((iHashCode ^ iHashCode2) ^ iHashCode3) ^ iHashCode4) ^ iHashCode5) ^ iHashCode6) ^ iHashCode7) ^ iHashCode8) ^ iHashCode9) ^ iHashCode10) ^ iHashCode11) ^ Objects.hashCode(this.priceCurrency)) ^ Objects.hashCode(this.uncommonAIs);
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public final String getDisplayResult() {
        return String.valueOf(this.rawText);
    }

    public final String getWeightType() {
        return this.weightType;
    }

    public final String getWeightIncrement() {
        return this.weightIncrement;
    }

    public final String getWeight() {
        return this.weight;
    }

    public final Map<String, String> getUncommonAIs() {
        return this.uncommonAIs;
    }

    public final String getSscc() {
        return this.sscc;
    }

    public final String getRawText() {
        return this.rawText;
    }

    public final String getProductionDate() {
        return this.productionDate;
    }

    public final String getProductID() {
        return this.productID;
    }

    public final String getPriceIncrement() {
        return this.priceIncrement;
    }

    public final String getPriceCurrency() {
        return this.priceCurrency;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getPackagingDate() {
        return this.packagingDate;
    }

    public final String getLotNumber() {
        return this.lotNumber;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }

    public final String getBestBeforeDate() {
        return this.bestBeforeDate;
    }
}
