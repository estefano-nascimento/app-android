package br.com.xpinc.riskgenius.simulate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/TermContentVO;", "", "", "icon", "title", "content", "checkbox", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/riskgenius/simulate/model/TermContentVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getContent", "getCheckbox"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermContentVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String checkbox;
    private final String content;
    private final String icon;
    private final String title;

    public TermContentVO(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.icon = str;
        this.title = str2;
        this.content = str3;
        this.checkbox = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.title;
        String str3 = this.content;
        String str4 = this.checkbox;
        StringBuilder sb = new StringBuilder("TermContentVO(icon=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", content=");
        sb.append(str3);
        sb.append(", checkbox=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.icon.hashCode();
            this.title.hashCode();
            this.content.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode2 = this.icon.hashCode();
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.content.hashCode();
        String str = this.checkbox;
        if (str == null) {
            int i3 = ColorUtils + 105;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.title;
            int i4 = 17 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getContent() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.content;
            int i4 = 56 / 0;
        } else {
            str = this.content;
        }
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCheckbox() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.checkbox;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 1;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (other instanceof TermContentVO) {
            TermContentVO termContentVO = (TermContentVO) other;
            if (Intrinsics.areEqual(this.icon, termContentVO.icon)) {
                return !(Intrinsics.areEqual(this.title, termContentVO.title) ^ true) && Intrinsics.areEqual(this.content, termContentVO.content) && Intrinsics.areEqual(this.checkbox, termContentVO.checkbox);
            }
            int i7 = ColorUtils + 47;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = i2 + 23;
        int i10 = i9 % 128;
        IsEnabledMessage = i10;
        int i11 = i9 % 2;
        int i12 = i10 + 81;
        ColorUtils = i12 % 128;
        if (i12 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final TermContentVO copy(String icon, String title, String content, String checkbox) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(content, "");
        TermContentVO termContentVO = new TermContentVO(icon, title, content, checkbox);
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return termContentVO;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.checkbox;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.content;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return str;
    }

    public static /* synthetic */ TermContentVO copy$default(TermContentVO termContentVO, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = termContentVO.icon;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 3;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str2 = termContentVO.title;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtils + 21;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                String str5 = termContentVO.content;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = termContentVO.content;
        }
        if ((i & 8) != 0) {
            int i9 = IsEnabledMessage + 113;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            str4 = termContentVO.checkbox;
        }
        return termContentVO.copy(str, str2, str3, str4);
    }
}
