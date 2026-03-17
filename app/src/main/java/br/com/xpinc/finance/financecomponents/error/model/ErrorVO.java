package br.com.xpinc.finance.financecomponents.error.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JF\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b \u0010\u001aJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0018¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b.\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/error/model/ErrorVO;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/finance/financecomponents/error/model/IconVO;", "icon", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "heading", "description", "Lbr/com/xpinc/finance/financecomponents/error/model/ButtonVO;", "buttonVO", "Lbr/com/xpinc/finance/financecomponents/error/model/CallToActionVO;", "callToActionVO", "<init>", "(Lbr/com/xpinc/finance/financecomponents/error/model/IconVO;Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;Lbr/com/xpinc/finance/financecomponents/error/model/ButtonVO;Lbr/com/xpinc/finance/financecomponents/error/model/CallToActionVO;)V", "component1", "()Lbr/com/xpinc/finance/financecomponents/error/model/IconVO;", "component2", "()Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "component3", "component4", "()Lbr/com/xpinc/finance/financecomponents/error/model/ButtonVO;", "component5", "()Lbr/com/xpinc/finance/financecomponents/error/model/CallToActionVO;", "copy", "(Lbr/com/xpinc/finance/financecomponents/error/model/IconVO;Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;Lbr/com/xpinc/finance/financecomponents/error/model/ButtonVO;Lbr/com/xpinc/finance/financecomponents/error/model/CallToActionVO;)Lbr/com/xpinc/finance/financecomponents/error/model/ErrorVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/finance/financecomponents/error/model/IconVO;", "getIcon", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "getHeading", "getDescription", "Lbr/com/xpinc/finance/financecomponents/error/model/ButtonVO;", "getButtonVO", "Lbr/com/xpinc/finance/financecomponents/error/model/CallToActionVO;", "getCallToActionVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ErrorVO implements Parcelable {
    public static final Parcelable.Creator<ErrorVO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private final ButtonVO buttonVO;
    private final CallToActionVO callToActionVO;
    private final TextVO description;
    private final TextVO heading;
    private final IconVO icon;

    public ErrorVO(IconVO iconVO, TextVO textVO, TextVO textVO2, ButtonVO buttonVO, CallToActionVO callToActionVO) {
        Intrinsics.checkNotNullParameter(iconVO, "");
        Intrinsics.checkNotNullParameter(textVO, "");
        Intrinsics.checkNotNullParameter(textVO2, "");
        this.icon = iconVO;
        this.heading = textVO;
        this.description = textVO2;
        this.buttonVO = buttonVO;
        this.callToActionVO = callToActionVO;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ErrorVO(IconVO iconVO, TextVO textVO, TextVO textVO2, ButtonVO buttonVO, CallToActionVO callToActionVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ButtonVO buttonVO2;
        CallToActionVO callToActionVO2;
        Object obj = null;
        if ((i & 8) != 0) {
            int i2 = ColorUtils + 63;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            buttonVO2 = null;
        } else {
            buttonVO2 = buttonVO;
        }
        if ((i & 16) != 0) {
            int i3 = IsEnabledMessage + 87;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 86 / 0;
            }
            int i5 = 2 % 2;
            callToActionVO2 = null;
        } else {
            callToActionVO2 = callToActionVO;
        }
        this(iconVO, textVO, textVO2, buttonVO2, callToActionVO2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        this.icon.writeToParcel(dest, flags);
        dest.writeParcelable(this.heading, flags);
        dest.writeParcelable(this.description, flags);
        ButtonVO buttonVO = this.buttonVO;
        if (buttonVO == null) {
            int i2 = IsEnabledMessage + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            buttonVO.writeToParcel(dest, flags);
        }
        CallToActionVO callToActionVO = this.callToActionVO;
        if (callToActionVO != null) {
            dest.writeInt(1);
            callToActionVO.writeToParcel(dest, flags);
        } else {
            int i4 = IsEnabledMessage + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        IconVO iconVO = this.icon;
        TextVO textVO = this.heading;
        TextVO textVO2 = this.description;
        ButtonVO buttonVO = this.buttonVO;
        CallToActionVO callToActionVO = this.callToActionVO;
        StringBuilder sb = new StringBuilder("ErrorVO(icon=");
        sb.append(iconVO);
        sb.append(", heading=");
        sb.append(textVO);
        sb.append(", description=");
        sb.append(textVO2);
        sb.append(", buttonVO=");
        sb.append(buttonVO);
        sb.append(", callToActionVO=");
        sb.append(callToActionVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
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
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.icon.hashCode();
        int iHashCode3 = this.heading.hashCode();
        int iHashCode4 = this.description.hashCode();
        ButtonVO buttonVO = this.buttonVO;
        int iHashCode5 = 0;
        if (buttonVO == null) {
            int i4 = ColorUtils + 105;
            IsEnabledMessage = i4 % 128;
            iHashCode = i4 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = buttonVO.hashCode();
        }
        CallToActionVO callToActionVO = this.callToActionVO;
        if (callToActionVO != null) {
            int i5 = IsEnabledMessage + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode5 = callToActionVO.hashCode();
        }
        int i7 = (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode5;
        int i8 = IsEnabledMessage + 35;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            return i7;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final IconVO getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        IconVO iconVO = this.icon;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 48 / 0;
        }
        return iconVO;
    }

    public final TextVO getHeading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        TextVO textVO = this.heading;
        int i4 = i2 + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return textVO;
        }
        obj.hashCode();
        throw null;
    }

    public final TextVO getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        TextVO textVO = this.description;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return textVO;
        }
        throw null;
    }

    public final CallToActionVO getCallToActionVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        CallToActionVO callToActionVO = this.callToActionVO;
        int i5 = i2 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return callToActionVO;
        }
        throw null;
    }

    public final ButtonVO getButtonVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ButtonVO buttonVO = this.buttonVO;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return buttonVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorVO)) {
            return false;
        }
        ErrorVO errorVO = (ErrorVO) other;
        if (!Intrinsics.areEqual(this.icon, errorVO.icon)) {
            int i2 = ColorUtils + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.heading, errorVO.heading)) {
            int i4 = IsEnabledMessage + 121;
            ColorUtils = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.description, errorVO.description)) {
            int i5 = ColorUtils + 93;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.buttonVO, errorVO.buttonVO))) {
            return Intrinsics.areEqual(this.callToActionVO, errorVO.callToActionVO);
        }
        int i7 = IsEnabledMessage + 9;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final ErrorVO copy(IconVO icon, TextVO heading, TextVO description, ButtonVO buttonVO, CallToActionVO callToActionVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(heading, "");
        Intrinsics.checkNotNullParameter(description, "");
        ErrorVO errorVO = new ErrorVO(icon, heading, description, buttonVO, callToActionVO);
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 59 / 0;
        }
        return errorVO;
    }

    public final CallToActionVO component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        CallToActionVO callToActionVO = this.callToActionVO;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 19 / 0;
        }
        return callToActionVO;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ErrorVO> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ErrorVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 79;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            ErrorVO[] errorVOArrColorUtils = ColorUtils(i);
            int i5 = IsEnabledMessage + 1;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return errorVOArrColorUtils;
            }
            throw null;
        }

        private static ErrorVO[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 1;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            ErrorVO[] errorVOArr = new ErrorVO[i];
            int i6 = i3 + 45;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return errorVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ErrorVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 77;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ErrorVO IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            IconVO iconVOCreateFromParcel = IconVO.CREATOR.createFromParcel(parcel);
            TextVO textVO = (TextVO) parcel.readParcelable(ErrorVO.class.getClassLoader());
            TextVO textVO2 = (TextVO) parcel.readParcelable(ErrorVO.class.getClassLoader());
            CallToActionVO callToActionVOCreateFromParcel = null;
            ButtonVO buttonVOCreateFromParcel = parcel.readInt() == 0 ? null : ButtonVO.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                int i4 = IsEnabledMessage + 53;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } else {
                callToActionVOCreateFromParcel = CallToActionVO.CREATOR.createFromParcel(parcel);
            }
            return new ErrorVO(iconVOCreateFromParcel, textVO, textVO2, buttonVOCreateFromParcel, callToActionVOCreateFromParcel);
        }
    }

    public final ButtonVO component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ButtonVO buttonVO = this.buttonVO;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return buttonVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TextVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        TextVO textVO = this.description;
        int i5 = i3 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return textVO;
    }

    public final TextVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        TextVO textVO = this.heading;
        int i5 = i3 + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return textVO;
    }

    public final IconVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IconVO iconVO = this.icon;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return iconVO;
    }

    public static /* synthetic */ ErrorVO copy$default(ErrorVO errorVO, IconVO iconVO, TextVO textVO, TextVO textVO2, ButtonVO buttonVO, CallToActionVO callToActionVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            iconVO = errorVO.icon;
        }
        IconVO iconVO2 = iconVO;
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i6 = i3 + 109;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                TextVO textVO3 = errorVO.heading;
                throw null;
            }
            textVO = errorVO.heading;
        }
        TextVO textVO4 = textVO;
        if ((i & 4) != 0) {
            int i7 = i3 + 39;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            textVO2 = errorVO.description;
        }
        TextVO textVO5 = textVO2;
        if ((i & 8) != 0) {
            buttonVO = errorVO.buttonVO;
        }
        ButtonVO buttonVO2 = buttonVO;
        if ((i & 16) != 0) {
            int i9 = i3 + 95;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                CallToActionVO callToActionVO2 = errorVO.callToActionVO;
                obj2.hashCode();
                throw null;
            }
            callToActionVO = errorVO.callToActionVO;
        }
        return errorVO.copy(iconVO2, textVO4, textVO5, buttonVO2, callToActionVO);
    }

    static {
        int i = FlutterError + 123;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
