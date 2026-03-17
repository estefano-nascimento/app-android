package br.com.xpinc.stock.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001BK\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JR\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0015R\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010*"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/OptionPreviewVO;", "", "", "title", "name", "description", "", "id", "", "symbols", "", "showLoading", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "()Ljava/util/List;", "component6", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Z)Lbr/com/xpinc/stock/dynamic/data/model/OptionPreviewVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getName", "getDescription", "I", "getId", "Ljava/util/List;", "getSymbols", "Z", "getShowLoading", "setShowLoading", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OptionPreviewVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final int id;
    private final String name;
    private boolean showLoading;
    private final List<String> symbols;
    private final String title;

    @JsonCreator
    public OptionPreviewVO(@JsonProperty("title") String str, @JsonProperty("name") String str2, @JsonProperty("description") String str3, @JsonProperty("id") int i, @JsonProperty("symbols") List<String> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.name = str2;
        this.description = str3;
        this.id = i;
        this.symbols = list;
        this.showLoading = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OptionPreviewVO(String str, String str2, String str3, int i, List list, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 32) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 7;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            z = false;
        }
        this(str, str2, str3, i, list, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.name;
        String str3 = this.description;
        int i2 = this.id;
        List<String> list = this.symbols;
        boolean z = this.showLoading;
        StringBuilder sb = new StringBuilder("OptionPreviewVO(title=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", id=");
        sb.append(i2);
        sb.append(", symbols=");
        sb.append(list);
        sb.append(", showLoading=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final void setShowLoading(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.showLoading = z;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.title.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.id) * 31) + this.symbols.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showLoading);
        int i4 = ColorUtils + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> getSymbols() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.symbols;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getShowLoading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.showLoading;
        }
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 25;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionPreviewVO)) {
            int i2 = IsEnabledMessage + 61;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 83;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        OptionPreviewVO optionPreviewVO = (OptionPreviewVO) other;
        if ((!Intrinsics.areEqual(this.title, optionPreviewVO.title)) || !Intrinsics.areEqual(this.name, optionPreviewVO.name) || !Intrinsics.areEqual(this.description, optionPreviewVO.description) || this.id != optionPreviewVO.id || !Intrinsics.areEqual(this.symbols, optionPreviewVO.symbols)) {
            return false;
        }
        if (this.showLoading == optionPreviewVO.showLoading) {
            return true;
        }
        int i7 = ColorUtils + 65;
        IsEnabledMessage = i7 % 128;
        return i7 % 2 != 0;
    }

    public final OptionPreviewVO copy(@JsonProperty("title") String title, @JsonProperty("name") String name, @JsonProperty("description") String description, @JsonProperty("id") int id, @JsonProperty("symbols") List<String> symbols, boolean showLoading) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(symbols, "");
        OptionPreviewVO optionPreviewVO = new OptionPreviewVO(title, name, description, id, symbols, showLoading);
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return optionPreviewVO;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.showLoading;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.symbols;
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        return list;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.description;
            int i4 = 16 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OptionPreviewVO copy$default(OptionPreviewVO optionPreviewVO, String str, String str2, String str3, int i, List list, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage;
        int i5 = i4 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i4 + 47;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                String str4 = optionPreviewVO.title;
                throw null;
            }
            str = optionPreviewVO.title;
        }
        String str5 = str;
        if ((i2 & 2) != 0) {
            str2 = optionPreviewVO.name;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            int i8 = i4 + 69;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                String str7 = optionPreviewVO.description;
                throw null;
            }
            str3 = optionPreviewVO.description;
        }
        String str8 = str3;
        if ((i2 & 8) != 0) {
            i = optionPreviewVO.id;
        }
        int i9 = i;
        if ((i2 & 16) != 0) {
            list = optionPreviewVO.symbols;
        }
        List list2 = list;
        if ((i2 & 32) != 0) {
            z = optionPreviewVO.showLoading;
        }
        return optionPreviewVO.copy(str5, str6, str8, i9, list2, z);
    }
}
