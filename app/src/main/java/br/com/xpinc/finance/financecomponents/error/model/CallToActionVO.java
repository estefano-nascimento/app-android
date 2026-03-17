package br.com.xpinc.finance.financecomponents.error.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/error/model/CallToActionVO;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "message", "", "icon", "<init>", "(Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;I)V", "component1", "()Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "component2", "()I", "copy", "(Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;I)Lbr/com/xpinc/finance/financecomponents/error/model/CallToActionVO;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "getMessage", "I", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CallToActionVO implements Parcelable {
    public static final Parcelable.Creator<CallToActionVO> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final int icon;
    private final TextVO message;

    public CallToActionVO(TextVO textVO, int i) {
        Intrinsics.checkNotNullParameter(textVO, "");
        this.message = textVO;
        this.icon = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeParcelable(this.message, flags);
            dest.writeInt(this.icon);
            throw null;
        }
        dest.writeParcelable(this.message, flags);
        dest.writeInt(this.icon);
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        TextVO textVO = this.message;
        int i2 = this.icon;
        StringBuilder sb = new StringBuilder("CallToActionVO(message=");
        sb.append(textVO);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 11 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.message.hashCode() * 31) + this.icon;
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final TextVO getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        TextVO textVO = this.message;
        int i4 = i3 + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return textVO;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof CallToActionVO)) {
            int i3 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return false;
            }
            throw null;
        }
        CallToActionVO callToActionVO = (CallToActionVO) other;
        if (!Intrinsics.areEqual(this.message, callToActionVO.message)) {
            return false;
        }
        if (this.icon == callToActionVO.icon) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CallToActionVO> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CallToActionVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 61;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            CallToActionVO[] callToActionVOArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = ColorUtilsCompanion + 105;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return callToActionVOArrIsEnabledMessage;
        }

        private static CallToActionVO[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 23;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            CallToActionVO[] callToActionVOArr = new CallToActionVO[i];
            int i6 = i4 + 3;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 93 / 0;
            }
            return callToActionVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CallToActionVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                FlutterError(parcel);
                throw null;
            }
            CallToActionVO callToActionVOFlutterError = FlutterError(parcel);
            int i3 = ColorUtilsCompanion + 71;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 4 / 0;
            }
            return callToActionVOFlutterError;
        }

        private static CallToActionVO FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            CallToActionVO callToActionVO = new CallToActionVO((TextVO) parcel.readParcelable(CallToActionVO.class.getClassLoader()), parcel.readInt());
            int i2 = ColorUtilsCompanion + 55;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return callToActionVO;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final CallToActionVO copy(TextVO message, int icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        CallToActionVO callToActionVO = new CallToActionVO(message, icon);
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return callToActionVO;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.icon;
        int i6 = i3 + 119;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final TextVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        throw null;
    }

    public static /* synthetic */ CallToActionVO copy$default(CallToActionVO callToActionVO, TextVO textVO, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 5;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        if (i4 % 2 == 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            textVO = callToActionVO.message;
        }
        if ((i2 & 2) != 0) {
            int i6 = i5 + 121;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = callToActionVO.icon;
                throw null;
            }
            i = callToActionVO.icon;
        }
        return callToActionVO.copy(textVO, i);
    }

    static {
        int i = FlutterError + 71;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
