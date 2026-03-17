package br.com.xp.dynamic.data.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BI\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJP\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b!\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b#\u0010\u000f"}, d2 = {"Lbr/com/xp/dynamic/data/model/ProductDetailRiskGeniusDisclaimerVo;", "", "", "riskValue", "", TtmlNode.ATTR_TTS_COLOR, "title", "body", "action", "riskLevel", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/ProductDetailRiskGeniusDisclaimerVo;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getRiskValue", "Ljava/lang/String;", "getColor", "getTitle", "getBody", "getAction", "getRiskLevel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductDetailRiskGeniusDisclaimerVo {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String action;
    private final String body;
    private final String color;
    private final String riskLevel;
    private final int riskValue;
    private final String title;

    @JsonCreator
    public ProductDetailRiskGeniusDisclaimerVo(@JsonProperty("riskValue") int i, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String str, @JsonProperty("title") String str2, @JsonProperty("text") String str3, @JsonProperty("action") String str4, @JsonProperty("riskLevel") String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.riskValue = i;
        this.color = str;
        this.title = str2;
        this.body = str3;
        this.action = str4;
        this.riskLevel = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ProductDetailRiskGeniusDisclaimerVo(int i, String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        if ((i2 & 32) != 0) {
            int i3 = ColorUtilsCompanion + 111;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = 2 % 2;
            str6 = null;
        } else {
            str6 = str5;
        }
        this(i, str, str2, str3, str4, str6);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.riskValue;
        String str = this.color;
        String str2 = this.title;
        String str3 = this.body;
        String str4 = this.action;
        String str5 = this.riskLevel;
        StringBuilder sb = new StringBuilder("ProductDetailRiskGeniusDisclaimerVo(riskValue=");
        sb.append(i2);
        sb.append(", color=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", body=");
        sb.append(str3);
        sb.append(", action=");
        sb.append(str4);
        sb.append(", riskLevel=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.riskValue;
        int iHashCode2 = this.color.hashCode();
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.body.hashCode();
        String str = this.action;
        if (str == null) {
            int i5 = ColorUtils + 15;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.riskLevel;
        return (((((((((i4 * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getRiskValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.riskValue;
        int i6 = i3 + 3;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 24 / 0;
        }
        return i5;
    }

    public final String getRiskLevel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.riskLevel;
        int i5 = i2 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return str;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.color;
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBody() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.body;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetailRiskGeniusDisclaimerVo)) {
            return false;
        }
        ProductDetailRiskGeniusDisclaimerVo productDetailRiskGeniusDisclaimerVo = (ProductDetailRiskGeniusDisclaimerVo) other;
        if (this.riskValue != productDetailRiskGeniusDisclaimerVo.riskValue) {
            int i4 = i3 + 15;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.color, productDetailRiskGeniusDisclaimerVo.color)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, productDetailRiskGeniusDisclaimerVo.title)) {
            int i6 = ColorUtilsCompanion + 25;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.body, productDetailRiskGeniusDisclaimerVo.body)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.action, productDetailRiskGeniusDisclaimerVo.action)) {
            int i8 = ColorUtils + 99;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.riskLevel, productDetailRiskGeniusDisclaimerVo.riskLevel)) {
            return true;
        }
        int i10 = ColorUtils + 45;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final ProductDetailRiskGeniusDisclaimerVo copy(@JsonProperty("riskValue") int riskValue, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String color, @JsonProperty("title") String title, @JsonProperty("text") String body, @JsonProperty("action") String action, @JsonProperty("riskLevel") String riskLevel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(color, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(body, "");
        ProductDetailRiskGeniusDisclaimerVo productDetailRiskGeniusDisclaimerVo = new ProductDetailRiskGeniusDisclaimerVo(riskValue, color, title, body, action, riskLevel);
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return productDetailRiskGeniusDisclaimerVo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.riskLevel;
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.action;
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.body;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.riskValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ProductDetailRiskGeniusDisclaimerVo copy$default(ProductDetailRiskGeniusDisclaimerVo productDetailRiskGeniusDisclaimerVo, int i, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = productDetailRiskGeniusDisclaimerVo.riskValue;
        }
        int i4 = i;
        if ((i2 & 2) != 0) {
            int i5 = ColorUtilsCompanion + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = productDetailRiskGeniusDisclaimerVo.color;
        }
        String str6 = str;
        if ((i2 & 4) != 0) {
            str2 = productDetailRiskGeniusDisclaimerVo.title;
        }
        String str7 = str2;
        if ((i2 & 8) != 0) {
            str3 = productDetailRiskGeniusDisclaimerVo.body;
        }
        String str8 = str3;
        if ((i2 & 16) != 0) {
            int i7 = ColorUtils + 65;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                String str9 = productDetailRiskGeniusDisclaimerVo.action;
                throw null;
            }
            str4 = productDetailRiskGeniusDisclaimerVo.action;
        }
        String str10 = str4;
        if ((i2 & 32) != 0) {
            int i8 = ColorUtilsCompanion + 19;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str5 = productDetailRiskGeniusDisclaimerVo.riskLevel;
        }
        return productDetailRiskGeniusDisclaimerVo.copy(i4, str6, str7, str8, str10, str5);
    }
}
