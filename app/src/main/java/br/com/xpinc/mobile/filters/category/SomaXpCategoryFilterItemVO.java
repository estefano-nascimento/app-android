package br.com.xpinc.mobile.filters.category;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsamurai.storyly.exoplayer2.common.C;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B½\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bHÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0019J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0019J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0019J\u0012\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0019J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u0019J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0019J\u0010\u0010+\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b+\u0010\u001cJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u0019JÊ\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\b¢\u0006\u0004\b/\u0010\u001fJ\u001a\u00102\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b4\u0010\u001fJ\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010\u0019J\u001d\u0010:\u001a\u0002092\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\b¢\u0006\u0004\b:\u0010;R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010<\u001a\u0004\b>\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010?\u001a\u0004\b\u0006\u0010\u001c\"\u0004\b@\u0010AR\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010?\u001a\u0004\b\u0007\u0010\u001cR\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010B\u001a\u0004\bC\u0010\u001f\"\u0004\bD\u0010ER\"\u0010\n\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010B\u001a\u0004\bF\u0010\u001f\"\u0004\bG\u0010ER\u001a\u0010\u000b\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010B\u001a\u0004\bH\u0010\u001fR\u001a\u0010\f\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010B\u001a\u0004\bI\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\bJ\u0010\u0019R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\bK\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\bL\u0010\u0019R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010M\u001a\u0004\bN\u0010'R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\bO\u0010\u0019R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010<\u001a\u0004\bP\u0010\u0019\"\u0004\bQ\u0010RR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010<\u001a\u0004\bS\u0010\u0019\"\u0004\bT\u0010RR\u001a\u0010\u0014\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010?\u001a\u0004\b\u0014\u0010\u001cR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010<\u001a\u0004\bU\u0010\u0019"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "Landroid/os/Parcelable;", "", "label", "value", "", "isSelected", "isDatePicker", "", "minSelected", "maxSelected", "min", "max", "minLabel", "maxLabel", "subtitleLabel", "steps", "icon", "initialDate", "finalDate", "isChangedColorEnable", "iconColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "()I", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/lang/Integer;", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLabel", "getValue", "Z", "setSelected", "(Z)V", "I", "getMinSelected", "setMinSelected", "(I)V", "getMaxSelected", "setMaxSelected", "getMin", "getMax", "getMinLabel", "getMaxLabel", "getSubtitleLabel", "Ljava/lang/Integer;", "getSteps", "getIcon", "getInitialDate", "setInitialDate", "(Ljava/lang/String;)V", "getFinalDate", "setFinalDate", "getIconColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpCategoryFilterItemVO implements Parcelable {
    public static final Parcelable.Creator<SomaXpCategoryFilterItemVO> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private String finalDate;
    private final String icon;
    private final String iconColor;
    private String initialDate;
    private final boolean isChangedColorEnable;
    private final boolean isDatePicker;
    private boolean isSelected;
    private final String label;
    private final int max;
    private final String maxLabel;
    private int maxSelected;
    private final int min;
    private final String minLabel;
    private int minSelected;
    private final Integer steps;
    private final String subtitleLabel;
    private final String value;

    public SomaXpCategoryFilterItemVO(String str, String str2, boolean z, boolean z2, int i, int i2, int i3, int i4, String str3, String str4, String str5, Integer num, String str6, String str7, String str8, boolean z3, String str9) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.label = str;
        this.value = str2;
        this.isSelected = z;
        this.isDatePicker = z2;
        this.minSelected = i;
        this.maxSelected = i2;
        this.min = i3;
        this.max = i4;
        this.minLabel = str3;
        this.maxLabel = str4;
        this.subtitleLabel = str5;
        this.steps = num;
        this.icon = str6;
        this.initialDate = str7;
        this.finalDate = str8;
        this.isChangedColorEnable = z3;
        this.iconColor = str9;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCategoryFilterItemVO(String str, String str2, boolean z, boolean z2, int i, int i2, int i3, int i4, String str3, String str4, String str5, Integer num, String str6, String str7, String str8, boolean z3, String str9, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        int i6;
        String str10;
        String str11;
        String str12;
        boolean z4;
        boolean z5 = (i5 & 4) != 0 ? false : z;
        boolean z6 = (i5 & 8) != 0 ? false : z2;
        int i7 = (i5 & 16) != 0 ? 0 : i;
        if ((i5 & 32) != 0) {
            int i8 = ColorUtils + 115;
            IsEnabledMessage = i8 % 128;
            i6 = i8 % 2 == 0 ? 1 : 0;
        } else {
            i6 = i2;
        }
        int i9 = (i5 & 64) != 0 ? 0 : i3;
        int i10 = (i5 & 128) != 0 ? 0 : i4;
        Object obj = null;
        if ((i5 & 256) != 0) {
            int i11 = IsEnabledMessage + 55;
            ColorUtils = i11 % 128;
            if (i11 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str10 = null;
        } else {
            str10 = str3;
        }
        String str13 = (i5 & 512) != 0 ? null : str4;
        String str14 = (i5 & 1024) != 0 ? null : str5;
        Integer num2 = (i5 & 2048) != 0 ? null : num;
        if ((i5 & 4096) != 0) {
            int i12 = IsEnabledMessage + 91;
            ColorUtils = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 50 / 0;
            }
            str11 = null;
        } else {
            str11 = str6;
        }
        if ((i5 & 8192) != 0) {
            int i14 = ColorUtils + 71;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            str12 = null;
        } else {
            str12 = str7;
        }
        String str15 = (i5 & 16384) != 0 ? null : str8;
        if ((32768 & i5) != 0) {
            int i16 = 2 % 2;
            z4 = false;
        } else {
            z4 = z3;
        }
        this(str, str2, z5, z6, i7, i6, i9, i10, str10, str13, str14, num2, str11, str12, str15, z4, (i5 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str9);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.label);
        dest.writeString(this.value);
        dest.writeInt(this.isSelected ? 1 : 0);
        dest.writeInt(this.isDatePicker ? 1 : 0);
        dest.writeInt(this.minSelected);
        dest.writeInt(this.maxSelected);
        dest.writeInt(this.min);
        dest.writeInt(this.max);
        dest.writeString(this.minLabel);
        dest.writeString(this.maxLabel);
        dest.writeString(this.subtitleLabel);
        Integer num = this.steps;
        if (num == null) {
            int i2 = IsEnabledMessage + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.icon);
        dest.writeString(this.initialDate);
        dest.writeString(this.finalDate);
        dest.writeInt(this.isChangedColorEnable ? 1 : 0);
        dest.writeString(this.iconColor);
        int i4 = ColorUtils + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.value;
        boolean z = this.isSelected;
        boolean z2 = this.isDatePicker;
        int i2 = this.minSelected;
        int i3 = this.maxSelected;
        int i4 = this.min;
        int i5 = this.max;
        String str3 = this.minLabel;
        String str4 = this.maxLabel;
        String str5 = this.subtitleLabel;
        Integer num = this.steps;
        String str6 = this.icon;
        String str7 = this.initialDate;
        String str8 = this.finalDate;
        boolean z3 = this.isChangedColorEnable;
        String str9 = this.iconColor;
        StringBuilder sb = new StringBuilder("SomaXpCategoryFilterItemVO(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", isSelected=");
        sb.append(z);
        sb.append(", isDatePicker=");
        sb.append(z2);
        sb.append(", minSelected=");
        sb.append(i2);
        sb.append(", maxSelected=");
        sb.append(i3);
        sb.append(", min=");
        sb.append(i4);
        sb.append(", max=");
        sb.append(i5);
        sb.append(", minLabel=");
        sb.append(str3);
        sb.append(", maxLabel=");
        sb.append(str4);
        sb.append(", subtitleLabel=");
        sb.append(str5);
        sb.append(", steps=");
        sb.append(num);
        sb.append(", icon=");
        sb.append(str6);
        sb.append(", initialDate=");
        sb.append(str7);
        sb.append(", finalDate=");
        sb.append(str8);
        sb.append(", isChangedColorEnable=");
        sb.append(z3);
        sb.append(", iconColor=");
        sb.append(str9);
        sb.append(")");
        String string = sb.toString();
        int i6 = IsEnabledMessage + 59;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return string;
    }

    public final void setSelected(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.isSelected = z;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 64 / 0;
        }
    }

    public final void setMinSelected(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 11;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        Object obj = null;
        this.minSelected = i;
        if (i5 == 0) {
            obj.hashCode();
            throw null;
        }
        int i6 = i4 + 45;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setMaxSelected(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        this.maxSelected = i;
        int i6 = i3 + 87;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setInitialDate(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.initialDate = str;
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFinalDate(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.finalDate = str;
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
    }

    public final boolean isSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isSelected;
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        return z;
    }

    public final boolean isDatePicker() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isDatePicker;
        }
        throw null;
    }

    public final boolean isChangedColorEnable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isChangedColorEnable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i;
        int iHashCode3;
        int i2;
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        int iHashCode4 = this.label.hashCode();
        int iHashCode5 = this.value.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isSelected);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.isDatePicker);
        int i6 = this.minSelected;
        int i7 = this.maxSelected;
        int i8 = this.min;
        int i9 = this.max;
        String str = this.minLabel;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        String str2 = this.maxLabel;
        if (str2 == null) {
            int i10 = ColorUtils + 101;
            IsEnabledMessage = i10 % 128;
            iHashCode = i10 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.subtitleLabel;
        if (str3 == null) {
            int i11 = IsEnabledMessage + 5;
            ColorUtils = i11 % 128;
            iHashCode2 = i11 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        Integer num = this.steps;
        int iHashCode7 = num == null ? 0 : num.hashCode();
        String str4 = this.icon;
        int iHashCode8 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.initialDate;
        if (str5 == null) {
            int i12 = IsEnabledMessage + 89;
            i = iHashCode8;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            iHashCode3 = 0;
        } else {
            i = iHashCode8;
            iHashCode3 = str5.hashCode();
        }
        String str6 = this.finalDate;
        if (str6 == null) {
            i2 = 0;
        } else {
            int iHashCode9 = str6.hashCode();
            int i14 = IsEnabledMessage + 1;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            i2 = iHashCode9;
        }
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.isChangedColorEnable);
        String str7 = this.iconColor;
        int iHashCode10 = (((((((((((((((((((((((((((((((iHashCode4 * 31) + iHashCode5) * 31) + iM) * 31) + iM2) * 31) + i6) * 31) + i7) * 31) + i8) * 31) + i9) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode7) * 31) + i) * 31) + iHashCode3) * 31) + i2) * 31) + iM3) * 31) + (str7 != null ? str7.hashCode() : 0);
        int i16 = IsEnabledMessage + 9;
        ColorUtils = i16 % 128;
        int i17 = i16 % 2;
        return iHashCode10;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitleLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.subtitleLabel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getSteps() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.steps;
        int i4 = i2 + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final int getMinSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.minSelected;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
        return i4;
    }

    public final String getMinLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.minLabel;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 46 / 0;
        }
        return str;
    }

    public final int getMin() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.min;
        int i6 = i2 + 67;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 17 / 0;
        }
        return i5;
    }

    public final int getMaxSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.maxSelected;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getMaxLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.maxLabel;
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        return str;
    }

    public final int getMax() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.max;
        int i6 = i3 + 77;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        throw null;
    }

    public final String getInitialDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.initialDate;
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFinalDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.finalDate;
        if (i3 == 0) {
            int i4 = 79 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaXpCategoryFilterItemVO)) {
            return false;
        }
        SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) other;
        if (!Intrinsics.areEqual(this.label, somaXpCategoryFilterItemVO.label) || !Intrinsics.areEqual(this.value, somaXpCategoryFilterItemVO.value) || this.isSelected != somaXpCategoryFilterItemVO.isSelected || this.isDatePicker != somaXpCategoryFilterItemVO.isDatePicker) {
            return false;
        }
        if (this.minSelected != somaXpCategoryFilterItemVO.minSelected) {
            int i4 = ColorUtils + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.maxSelected != somaXpCategoryFilterItemVO.maxSelected || this.min != somaXpCategoryFilterItemVO.min || this.max != somaXpCategoryFilterItemVO.max || !Intrinsics.areEqual(this.minLabel, somaXpCategoryFilterItemVO.minLabel) || !Intrinsics.areEqual(this.maxLabel, somaXpCategoryFilterItemVO.maxLabel) || !Intrinsics.areEqual(this.subtitleLabel, somaXpCategoryFilterItemVO.subtitleLabel)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.steps, somaXpCategoryFilterItemVO.steps)) {
            int i6 = ColorUtils + 87;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.icon, somaXpCategoryFilterItemVO.icon) || (!Intrinsics.areEqual(this.initialDate, somaXpCategoryFilterItemVO.initialDate))) {
            return false;
        }
        if (Intrinsics.areEqual(this.finalDate, somaXpCategoryFilterItemVO.finalDate)) {
            return this.isChangedColorEnable == somaXpCategoryFilterItemVO.isChangedColorEnable && !(Intrinsics.areEqual(this.iconColor, somaXpCategoryFilterItemVO.iconColor) ^ true);
        }
        int i7 = IsEnabledMessage + 61;
        ColorUtils = i7 % 128;
        return i7 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final SomaXpCategoryFilterItemVO copy(String label, String value, boolean isSelected, boolean isDatePicker, int minSelected, int maxSelected, int min, int max, String minLabel, String maxLabel, String subtitleLabel, Integer steps, String icon, String initialDate, String finalDate, boolean isChangedColorEnable, String iconColor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = new SomaXpCategoryFilterItemVO(label, value, isSelected, isDatePicker, minSelected, maxSelected, min, max, minLabel, maxLabel, subtitleLabel, steps, icon, initialDate, finalDate, isChangedColorEnable, iconColor);
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return somaXpCategoryFilterItemVO;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.minLabel;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.max;
        int i6 = i3 + 61;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.min;
        if (i3 == 0) {
            int i5 = 59 / 0;
        }
        return i4;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maxSelected;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.minSelected;
        int i6 = i2 + 125;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 5 / 0;
        }
        return i5;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isDatePicker;
        int i4 = i2 + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isSelected;
        int i5 = i3 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component17() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.iconColor;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 28 / 0;
        }
        return str;
    }

    public final boolean component16() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.isChangedColorEnable;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component15() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.finalDate;
            int i4 = 62 / 0;
        } else {
            str = this.finalDate;
        }
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.initialDate;
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        return str;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.icon;
        int i4 = i2 + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SomaXpCategoryFilterItemVO> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SomaXpCategoryFilterItemVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                FlutterError(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            SomaXpCategoryFilterItemVO[] somaXpCategoryFilterItemVOArrFlutterError = FlutterError(i);
            int i4 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return somaXpCategoryFilterItemVOArrFlutterError;
        }

        private static SomaXpCategoryFilterItemVO[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            SomaXpCategoryFilterItemVO[] somaXpCategoryFilterItemVOArr = new SomaXpCategoryFilterItemVO[i];
            int i6 = i3 + 31;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return somaXpCategoryFilterItemVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SomaXpCategoryFilterItemVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVOIsEnabledMessage = IsEnabledMessage(parcel);
            if (i3 == 0) {
                int i4 = 96 / 0;
            }
            return somaXpCategoryFilterItemVOIsEnabledMessage;
        }

        private static SomaXpCategoryFilterItemVO IsEnabledMessage(Parcel parcel) {
            boolean z;
            boolean z2;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i2 = IsEnabledMessage + 37;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 93;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                int i7 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                z2 = true;
            } else {
                int i9 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 3 % 4;
                }
                z2 = false;
            }
            return new SomaXpCategoryFilterItemVO(string, string2, z, z2, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
        }
    }

    public final Integer component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.steps;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.subtitleLabel;
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.maxLabel;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SomaXpCategoryFilterItemVO copy$default(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO, String str, String str2, boolean z, boolean z2, int i, int i2, int i3, int i4, String str3, String str4, String str5, Integer num, String str6, String str7, String str8, boolean z3, String str9, int i5, Object obj) {
        String str10;
        String str11;
        boolean z4;
        int i6;
        String str12;
        String str13;
        String str14;
        boolean z5;
        int i7 = 2 % 2;
        Object obj2 = null;
        if ((i5 & 1) != 0) {
            int i8 = ColorUtils + 69;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                String str15 = somaXpCategoryFilterItemVO.label;
                throw null;
            }
            str10 = somaXpCategoryFilterItemVO.label;
        } else {
            str10 = str;
        }
        if ((i5 & 2) != 0) {
            str11 = somaXpCategoryFilterItemVO.value;
            int i9 = IsEnabledMessage + 21;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        } else {
            str11 = str2;
        }
        boolean z6 = (i5 & 4) != 0 ? somaXpCategoryFilterItemVO.isSelected : z;
        if ((i5 & 8) != 0) {
            int i11 = IsEnabledMessage + 77;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            z4 = somaXpCategoryFilterItemVO.isDatePicker;
        } else {
            z4 = z2;
        }
        if ((i5 & 16) != 0) {
            int i13 = ColorUtils + 11;
            IsEnabledMessage = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = somaXpCategoryFilterItemVO.minSelected;
                obj2.hashCode();
                throw null;
            }
            i6 = somaXpCategoryFilterItemVO.minSelected;
        } else {
            i6 = i;
        }
        int i15 = (i5 & 32) != 0 ? somaXpCategoryFilterItemVO.maxSelected : i2;
        int i16 = (i5 & 64) != 0 ? somaXpCategoryFilterItemVO.min : i3;
        int i17 = (i5 & 128) != 0 ? somaXpCategoryFilterItemVO.max : i4;
        String str16 = (i5 & 256) != 0 ? somaXpCategoryFilterItemVO.minLabel : str3;
        if ((i5 & 512) != 0) {
            int i18 = IsEnabledMessage + 55;
            ColorUtils = i18 % 128;
            int i19 = i18 % 2;
            str12 = somaXpCategoryFilterItemVO.maxLabel;
        } else {
            str12 = str4;
        }
        String str17 = (i5 & 1024) != 0 ? somaXpCategoryFilterItemVO.subtitleLabel : str5;
        Integer num2 = (i5 & 2048) != 0 ? somaXpCategoryFilterItemVO.steps : num;
        String str18 = (i5 & 4096) != 0 ? somaXpCategoryFilterItemVO.icon : str6;
        String str19 = (i5 & 8192) != 0 ? somaXpCategoryFilterItemVO.initialDate : str7;
        String str20 = (i5 & 16384) != 0 ? somaXpCategoryFilterItemVO.finalDate : str8;
        if ((i5 & 32768) != 0) {
            str13 = str20;
            int i20 = IsEnabledMessage + 89;
            str14 = str18;
            ColorUtils = i20 % 128;
            if (i20 % 2 != 0) {
                boolean z7 = somaXpCategoryFilterItemVO.isChangedColorEnable;
                throw null;
            }
            z5 = somaXpCategoryFilterItemVO.isChangedColorEnable;
        } else {
            str13 = str20;
            str14 = str18;
            z5 = z3;
        }
        return somaXpCategoryFilterItemVO.copy(str10, str11, z6, z4, i6, i15, i16, i17, str16, str12, str17, num2, str14, str19, str13, z5, (i5 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? somaXpCategoryFilterItemVO.iconColor : str9);
    }

    static {
        int i = FlutterError + 97;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 11 / 0;
        }
    }
}
