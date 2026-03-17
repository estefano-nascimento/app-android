package br.com.xpinc.mobile.commons.widgets.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/model/AnalyticsContextualModel;", "", "", "product", "section", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/widgets/domain/model/AnalyticsContextualModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getProduct", "getSection"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnalyticsContextualModel {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String product;
    private final String section;

    public AnalyticsContextualModel(@JsonProperty("product") String str, @JsonProperty("section") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.product = str;
        this.section = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.product;
        String str2 = this.section;
        StringBuilder sb = new StringBuilder("AnalyticsContextualModel(product=");
        sb.append(str);
        sb.append(", section=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.product.hashCode() * 31) + this.section.hashCode();
        int i4 = ColorUtilsCompanion + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getSection() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.section;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getProduct() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.product;
            int i4 = 66 / 0;
        } else {
            str = this.product;
        }
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsContextualModel)) {
            int i2 = ColorUtils + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AnalyticsContextualModel analyticsContextualModel = (AnalyticsContextualModel) other;
        if (Intrinsics.areEqual(this.product, analyticsContextualModel.product)) {
            return Intrinsics.areEqual(this.section, analyticsContextualModel.section);
        }
        int i4 = ColorUtilsCompanion + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final AnalyticsContextualModel copy(@JsonProperty("product") String product, @JsonProperty("section") String section) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(product, "");
        Intrinsics.checkNotNullParameter(section, "");
        AnalyticsContextualModel analyticsContextualModel = new AnalyticsContextualModel(product, section);
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsContextualModel;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.section;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 84 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.product;
        int i5 = i2 + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AnalyticsContextualModel copy$default(AnalyticsContextualModel analyticsContextualModel, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 105;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = analyticsContextualModel.product;
            if (i7 == 0) {
                int i8 = 36 / 0;
            }
        }
        if ((i & 2) != 0) {
            str2 = analyticsContextualModel.section;
        }
        return analyticsContextualModel.copy(str, str2);
    }
}
