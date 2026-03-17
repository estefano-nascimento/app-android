package br.com.xpinc.stock.widget.input.options.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016JZ\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000fR\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b\b\u0010\u0014\"\u0004\b&\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b*\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "", "", "title", "description", "primaryTag", "secondaryTag", "", "isChecked", "", "icon", TtmlNode.ATTR_TTS_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "()Ljava/lang/Integer;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;)Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getPrimaryTag", "getSecondaryTag", "Z", "setChecked", "(Z)V", "Ljava/lang/Integer;", "getIcon", "getColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BottomSheetOption {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Integer color;
    private final String description;
    private final Integer icon;
    private boolean isChecked;
    private final String primaryTag;
    private final String secondaryTag;
    private final String title;

    public BottomSheetOption(String str, String str2, String str3, String str4, boolean z, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.description = str2;
        this.primaryTag = str3;
        this.secondaryTag = str4;
        this.isChecked = z;
        this.icon = num;
        this.color = num2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BottomSheetOption(String str, String str2, String str3, String str4, boolean z, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num3;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        String str7 = (i & 8) == 0 ? str4 : "";
        boolean z2 = (i & 16) != 0 ? false : z;
        Integer num4 = null;
        if ((i & 32) != 0) {
            int i2 = ColorUtils + 33;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 121;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 / 2;
            } else {
                int i7 = 2 % 2;
            }
            num3 = null;
        } else {
            num3 = num;
        }
        if ((i & 64) != 0) {
            int i8 = IsEnabledMessageCompanion + 7;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        } else {
            num4 = num2;
        }
        this(str, str5, str6, str7, z2, num3, num4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.primaryTag;
        String str4 = this.secondaryTag;
        boolean z = this.isChecked;
        Integer num = this.icon;
        Integer num2 = this.color;
        StringBuilder sb = new StringBuilder("BottomSheetOption(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", primaryTag=");
        sb.append(str3);
        sb.append(", secondaryTag=");
        sb.append(str4);
        sb.append(", isChecked=");
        sb.append(z);
        sb.append(", icon=");
        sb.append(num);
        sb.append(", color=");
        sb.append(num2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setChecked(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.isChecked = z;
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
    }

    public final boolean isChecked() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.isChecked;
            int i4 = 95 / 0;
        } else {
            z = this.isChecked;
        }
        int i5 = i2 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.description.hashCode();
        int iHashCode4 = this.primaryTag.hashCode();
        int iHashCode5 = this.secondaryTag.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isChecked);
        Integer num = this.icon;
        int iHashCode6 = 0;
        if (num == null) {
            int i4 = IsEnabledMessageCompanion + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        Integer num2 = this.color;
        if (num2 != null) {
            iHashCode6 = num2.hashCode();
            int i6 = IsEnabledMessageCompanion + 119;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iM) * 31) + iHashCode) * 31) + iHashCode6;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSecondaryTag() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.secondaryTag;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 67 / 0;
        }
        return str;
    }

    public final String getPrimaryTag() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.primaryTag;
            int i4 = 46 / 0;
        } else {
            str = this.primaryTag;
        }
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public final Integer getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.icon;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return num;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Integer getColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.color;
        int i4 = i3 + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 111;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof BottomSheetOption)) {
            int i3 = IsEnabledMessageCompanion + 73;
            ColorUtils = i3 % 128;
            return i3 % 2 != 0;
        }
        BottomSheetOption bottomSheetOption = (BottomSheetOption) other;
        if (!Intrinsics.areEqual(this.title, bottomSheetOption.title)) {
            int i4 = IsEnabledMessageCompanion + 13;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.description, bottomSheetOption.description)) {
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 99;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 21;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.primaryTag, bottomSheetOption.primaryTag)) {
            int i10 = ColorUtils + 79;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.secondaryTag, bottomSheetOption.secondaryTag) || this.isChecked != bottomSheetOption.isChecked || !Intrinsics.areEqual(this.icon, bottomSheetOption.icon)) {
            return false;
        }
        if (Intrinsics.areEqual(this.color, bottomSheetOption.color)) {
            return true;
        }
        int i12 = IsEnabledMessageCompanion + 51;
        int i13 = i12 % 128;
        ColorUtils = i13;
        int i14 = i12 % 2;
        int i15 = i13 + 89;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
        return false;
    }

    public final BottomSheetOption copy(String title, String description, String primaryTag, String secondaryTag, boolean isChecked, Integer icon, Integer color) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(primaryTag, "");
        Intrinsics.checkNotNullParameter(secondaryTag, "");
        BottomSheetOption bottomSheetOption = new BottomSheetOption(title, description, primaryTag, secondaryTag, isChecked, icon, color);
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetOption;
    }

    public final Integer component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.color;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isChecked;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return z;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.secondaryTag;
            int i4 = 39 / 0;
        } else {
            str = this.secondaryTag;
        }
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.primaryTag;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public static /* synthetic */ BottomSheetOption copy$default(BottomSheetOption bottomSheetOption, String str, String str2, String str3, String str4, boolean z, Integer num, Integer num2, int i, Object obj) {
        String str5;
        String str6;
        Integer num3;
        Integer num4;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        String str7 = (i & 1) != 0 ? bottomSheetOption.title : str;
        if ((i & 2) != 0) {
            int i6 = i3 + 83;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                str5 = bottomSheetOption.description;
                int i7 = 15 / 0;
            } else {
                str5 = bottomSheetOption.description;
            }
        } else {
            str5 = str2;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtils + 37;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str6 = bottomSheetOption.primaryTag;
        } else {
            str6 = str3;
        }
        String str8 = (i & 8) != 0 ? bottomSheetOption.secondaryTag : str4;
        boolean z2 = (i & 16) != 0 ? bottomSheetOption.isChecked : z;
        if ((i & 32) != 0) {
            int i10 = ColorUtils + 111;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            num3 = bottomSheetOption.icon;
        } else {
            num3 = num;
        }
        if ((i & 64) != 0) {
            num4 = bottomSheetOption.color;
            int i12 = IsEnabledMessageCompanion + 111;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
        } else {
            num4 = num2;
        }
        return bottomSheetOption.copy(str7, str5, str6, str8, z2, num3, num4);
    }
}
