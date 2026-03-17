package br.com.xpinc.mobile.soma.list.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/TitleSubtitleVO;", "Landroid/os/Parcelable;", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/soma/list/data/TitleSubtitleVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TitleSubtitleVO implements Parcelable {
    public static final Parcelable.Creator<TitleSubtitleVO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String label;
    private final String value;

    public TitleSubtitleVO(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.label = str;
        this.value = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.label);
        dest.writeString(this.value);
        if (i3 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("TitleSubtitleVO(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.label.hashCode();
        return (i3 == 0 ? iHashCode + PaymentManager.ERROR_SPAY_RESET : iHashCode * 31) + this.value.hashCode();
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitleSubtitleVO)) {
            int i5 = i2 + 21;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.label, ((TitleSubtitleVO) other).label)) {
            int i6 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.value, r6.value))) {
            return true;
        }
        int i8 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TitleSubtitleVO> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TitleSubtitleVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                ColorUtils(i);
                throw null;
            }
            TitleSubtitleVO[] titleSubtitleVOArrColorUtils = ColorUtils(i);
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return titleSubtitleVOArrColorUtils;
        }

        private static TitleSubtitleVO[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 53;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            TitleSubtitleVO[] titleSubtitleVOArr = new TitleSubtitleVO[i];
            int i6 = i3 + 95;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 77 / 0;
            }
            return titleSubtitleVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TitleSubtitleVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtils(parcel);
            }
            ColorUtils(parcel);
            throw null;
        }

        private static TitleSubtitleVO ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            TitleSubtitleVO titleSubtitleVO = new TitleSubtitleVO(parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return titleSubtitleVO;
            }
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public final TitleSubtitleVO copy(String label, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        TitleSubtitleVO titleSubtitleVO = new TitleSubtitleVO(label, value);
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return titleSubtitleVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TitleSubtitleVO copy$default(TitleSubtitleVO titleSubtitleVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = titleSubtitleVO.label;
        }
        if ((i & 2) != 0) {
            str2 = titleSubtitleVO.value;
            int i5 = i3 + 53;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return titleSubtitleVO.copy(str, str2);
    }

    static {
        int i = FlutterError + 89;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
