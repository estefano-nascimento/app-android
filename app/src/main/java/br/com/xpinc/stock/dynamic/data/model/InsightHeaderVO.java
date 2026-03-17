package br.com.xpinc.stock.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/InsightHeaderVO;", "", "", "header", "category", "title", "subtitle", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/dynamic/data/model/InsightHeaderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getHeader", "getCategory", "getTitle", "getSubtitle", "getImage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightHeaderVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String category;
    private final String header;
    private final String image;
    private final String subtitle;
    private final String title;

    @JsonCreator
    public InsightHeaderVO(@JsonProperty("header") String str, @JsonProperty("category") String str2, @JsonProperty("title") String str3, @JsonProperty("value") String str4, @JsonProperty("image") String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.header = str;
        this.category = str2;
        this.title = str3;
        this.subtitle = str4;
        this.image = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.header;
        String str2 = this.category;
        String str3 = this.title;
        String str4 = this.subtitle;
        String str5 = this.image;
        StringBuilder sb = new StringBuilder("InsightHeaderVO(header=");
        sb.append(str);
        sb.append(", category=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(", subtitle=");
        sb.append(str4);
        sb.append(", image=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.header.hashCode() * 31) + this.category.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.image.hashCode();
        int i4 = IsEnabledMessageCompanion + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.subtitle;
        }
        throw null;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.image;
        int i4 = i2 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return str;
    }

    public final String getHeader() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.header;
        int i4 = i2 + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getCategory() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.category;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 83;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 85;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof InsightHeaderVO)) {
            return false;
        }
        InsightHeaderVO insightHeaderVO = (InsightHeaderVO) other;
        if (!Intrinsics.areEqual(this.header, insightHeaderVO.header)) {
            int i7 = FlutterError + 115;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.category, insightHeaderVO.category)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.title, insightHeaderVO.title))) {
            return Intrinsics.areEqual(this.subtitle, insightHeaderVO.subtitle) && Intrinsics.areEqual(this.image, insightHeaderVO.image);
        }
        int i8 = FlutterError + 121;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final InsightHeaderVO copy(@JsonProperty("header") String header, @JsonProperty("category") String category, @JsonProperty("title") String title, @JsonProperty("value") String subtitle, @JsonProperty("image") String image) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(header, "");
        Intrinsics.checkNotNullParameter(category, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(image, "");
        InsightHeaderVO insightHeaderVO = new InsightHeaderVO(header, category, title, subtitle, image);
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return insightHeaderVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.image;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.subtitle;
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.category;
            int i4 = 76 / 0;
        } else {
            str = this.category;
        }
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.header;
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ InsightHeaderVO copy$default(InsightHeaderVO insightHeaderVO, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 117;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = insightHeaderVO.header;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = insightHeaderVO.category;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str3 = insightHeaderVO.title;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            int i7 = FlutterError + 57;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str4 = insightHeaderVO.subtitle;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = insightHeaderVO.image;
        }
        InsightHeaderVO insightHeaderVOCopy = insightHeaderVO.copy(str6, str7, str8, str9, str5);
        int i9 = FlutterError + 95;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return insightHeaderVOCopy;
    }
}
