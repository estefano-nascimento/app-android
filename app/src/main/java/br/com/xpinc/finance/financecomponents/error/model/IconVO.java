package br.com.xpinc.finance.financecomponents.error.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\nJ:\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b%\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b&\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/error/model/IconVO;", "Landroid/os/Parcelable;", "", "valueRes", "colorRes", "heightRes", "widthRes", "<init>", "(ILjava/lang/Integer;II)V", "component1", "()I", "component2", "()Ljava/lang/Integer;", "component3", "component4", "copy", "(ILjava/lang/Integer;II)Lbr/com/xpinc/finance/financecomponents/error/model/IconVO;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getValueRes", "Ljava/lang/Integer;", "getColorRes", "getHeightRes", "getWidthRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IconVO implements Parcelable {
    public static final Parcelable.Creator<IconVO> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Integer colorRes;
    private final int heightRes;
    private final int valueRes;
    private final int widthRes;

    public IconVO(int i, Integer num, int i2, int i3) {
        this.valueRes = i;
        this.colorRes = num;
        this.heightRes = i2;
        this.widthRes = i3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ IconVO(int i, Integer num, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i4 & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 109;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 95;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            num = null;
        }
        this(i, num, i2, i3);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.valueRes);
        Integer num = this.colorRes;
        if (num == null) {
            int i3 = ColorUtilsCompanion + 37;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            dest.writeInt(1);
            int iIntValue = num.intValue();
            int i5 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = iIntValue;
        }
        dest.writeInt(i);
        dest.writeInt(this.heightRes);
        dest.writeInt(this.widthRes);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.valueRes;
        Integer num = this.colorRes;
        int i3 = this.heightRes;
        int i4 = this.widthRes;
        StringBuilder sb = new StringBuilder("IconVO(valueRes=");
        sb.append(i2);
        sb.append(", colorRes=");
        sb.append(num);
        sb.append(", heightRes=");
        sb.append(i3);
        sb.append(", widthRes=");
        sb.append(i4);
        sb.append(")");
        String string = sb.toString();
        int i5 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.valueRes;
        Integer num = this.colorRes;
        if (num == null) {
            int i6 = i3 + 41;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        return (((((i5 * 31) + iHashCode) * 31) + this.heightRes) * 31) + this.widthRes;
    }

    public final int getWidthRes() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 121;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0) {
            i = this.widthRes;
            int i5 = 4 / 0;
        } else {
            i = this.widthRes;
        }
        int i6 = i4 + 37;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 90 / 0;
        }
        return i;
    }

    public final int getValueRes() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 55;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0) {
            i = this.valueRes;
            int i5 = 93 / 0;
        } else {
            i = this.valueRes;
        }
        int i6 = i4 + 103;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int getHeightRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.heightRes;
        int i6 = i2 + 29;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getColorRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.colorRes;
        int i5 = i3 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconVO)) {
            return false;
        }
        IconVO iconVO = (IconVO) other;
        if (this.valueRes != iconVO.valueRes) {
            int i5 = i2 + 29;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.colorRes, iconVO.colorRes)) {
            return false;
        }
        if (this.heightRes != iconVO.heightRes) {
            int i6 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.widthRes == iconVO.widthRes) {
            return true;
        }
        int i8 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final IconVO copy(int valueRes, Integer colorRes, int heightRes, int widthRes) {
        int i = 2 % 2;
        IconVO iconVO = new IconVO(valueRes, colorRes, heightRes, widthRes);
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 76 / 0;
        }
        return iconVO;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<IconVO> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IconVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 75;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                ColorUtils(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IconVO[] iconVOArrColorUtils = ColorUtils(i);
            int i4 = ColorUtilsCompanion + 115;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 11 / 0;
            }
            return iconVOArrColorUtils;
        }

        private static IconVO[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 61;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            IconVO[] iconVOArr = new IconVO[i];
            int i6 = i4 + 3;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return iconVOArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IconVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            IconVO iconVOColorUtils = ColorUtils(parcel);
            int i4 = ColorUtilsCompanion + 29;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return iconVOColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static IconVO ColorUtils(Parcel parcel) {
            Integer numValueOf;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i4 = parcel.readInt();
            if (parcel.readInt() == 0) {
                int i5 = ColorUtilsCompanion + 71;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            IconVO iconVO = new IconVO(i4, numValueOf, parcel.readInt(), parcel.readInt());
            int i7 = FlutterError + 21;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return iconVO;
        }
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.widthRes;
        int i6 = i2 + 53;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.heightRes;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 25 / 0;
        }
        return i4;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.colorRes;
        }
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.valueRes;
        int i6 = i2 + 125;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static /* synthetic */ IconVO copy$default(IconVO iconVO, int i, Integer num, int i2, int i3, int i4, Object obj) {
        int i5 = 2 % 2;
        if ((i4 & 1) != 0) {
            i = iconVO.valueRes;
        }
        if ((i4 & 2) != 0) {
            num = iconVO.colorRes;
            int i6 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i4 & 4) != 0) {
            i2 = iconVO.heightRes;
        }
        if ((i4 & 8) != 0) {
            i3 = iconVO.widthRes;
        }
        IconVO iconVOCopy = iconVO.copy(i, num, i2, i3);
        int i8 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return iconVOCopy;
    }

    static {
        int i = FlutterError + 115;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
