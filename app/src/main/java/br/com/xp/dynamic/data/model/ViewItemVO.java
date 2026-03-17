package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xp/dynamic/data/model/ViewItemVO;", "", "", "id", "name", "category", "variant", "risk", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/ViewItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getName", "getCategory", "getVariant", "getRisk"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ViewItemVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String category;
    private final String id;
    private final String name;
    private final String risk;
    private final String variant;

    @JsonCreator
    public ViewItemVO(@JsonProperty("id") String str, @JsonProperty("name") String str2, @JsonProperty("category") String str3, @JsonProperty("variant") String str4, @JsonProperty("risk") String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.id = str;
        this.name = str2;
        this.category = str3;
        this.variant = str4;
        this.risk = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.name;
        String str3 = this.category;
        String str4 = this.variant;
        String str5 = this.risk;
        StringBuilder sb = new StringBuilder("ViewItemVO(id=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", category=");
        sb.append(str3);
        sb.append(", variant=");
        sb.append(str4);
        sb.append(", risk=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.category.hashCode()) * 31) + this.variant.hashCode()) * 31) + this.risk.hashCode();
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getVariant() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.variant;
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return str;
    }

    public final String getRisk() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.risk;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCategory() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.category;
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewItemVO)) {
            return false;
        }
        ViewItemVO viewItemVO = (ViewItemVO) other;
        if (!Intrinsics.areEqual(this.id, viewItemVO.id)) {
            int i2 = ColorUtils + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.name, viewItemVO.name) || !Intrinsics.areEqual(this.category, viewItemVO.category) || !Intrinsics.areEqual(this.variant, viewItemVO.variant)) {
            return false;
        }
        if (Intrinsics.areEqual(this.risk, viewItemVO.risk)) {
            return true;
        }
        int i4 = ColorUtils + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ViewItemVO copy(@JsonProperty("id") String id, @JsonProperty("name") String name, @JsonProperty("category") String category, @JsonProperty("variant") String variant, @JsonProperty("risk") String risk) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(category, "");
        Intrinsics.checkNotNullParameter(variant, "");
        Intrinsics.checkNotNullParameter(risk, "");
        ViewItemVO viewItemVO = new ViewItemVO(id, name, category, variant, risk);
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return viewItemVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.risk;
        int i5 = i2 + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.variant;
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 22 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.category;
        int i5 = i3 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 37 / 0;
        }
        return str;
    }

    public static /* synthetic */ ViewItemVO copy$default(ViewItemVO viewItemVO, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = viewItemVO.id;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 67;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str2 = viewItemVO.name;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 121;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str3 = viewItemVO.category;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = viewItemVO.variant;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = viewItemVO.risk;
            int i7 = IsEnabledMessage + 109;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        return viewItemVO.copy(str6, str7, str8, str9, str5);
    }
}
