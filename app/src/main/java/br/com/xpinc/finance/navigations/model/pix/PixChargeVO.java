package br.com.xpinc.finance.navigations.model.pix;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.finance.navigations.model.pix.PixChargeScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;", "inputValueScreenVO", "<init>", "(Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;", "copy", "(Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;)Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;", "getInputValueScreenVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixChargeVO implements Parcelable {
    public static final Parcelable.Creator<PixChargeVO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final PixChargeScreen.InputValue inputValueScreenVO;

    public PixChargeVO(PixChargeScreen.InputValue inputValue) {
        Intrinsics.checkNotNullParameter(inputValue, "");
        this.inputValueScreenVO = inputValue;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        this.inputValueScreenVO.writeToParcel(dest, flags);
        int i4 = IsEnabledMessage + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        PixChargeScreen.InputValue inputValue = this.inputValueScreenVO;
        StringBuilder sb = new StringBuilder("PixChargeVO(inputValueScreenVO=");
        sb.append(inputValue);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixChargeScreen.InputValue inputValue = this.inputValueScreenVO;
        if (i3 != 0) {
            return inputValue.hashCode();
        }
        inputValue.hashCode();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixChargeScreen.InputValue getInputValueScreenVO() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        PixChargeScreen.InputValue inputValue = this.inputValueScreenVO;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 45 / 0;
        }
        return inputValue;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PixChargeVO> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixChargeVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                IsEnabledMessageCompanion(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PixChargeVO[] pixChargeVOArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i4 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return pixChargeVOArrIsEnabledMessageCompanion;
        }

        private static PixChargeVO[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 49;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            PixChargeVO[] pixChargeVOArr = new PixChargeVO[i];
            int i6 = i4 + 89;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return pixChargeVOArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixChargeVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            PixChargeVO pixChargeVOColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 != 0) {
                int i4 = 6 / 0;
            }
            return pixChargeVOColorUtilsCompanion;
        }

        private static PixChargeVO ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PixChargeVO pixChargeVO = new PixChargeVO(PixChargeScreen.InputValue.CREATOR.createFromParcel(parcel));
            int i2 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 37 / 0;
            }
            return pixChargeVO;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this != other) {
            return (other instanceof PixChargeVO) && Intrinsics.areEqual(this.inputValueScreenVO, ((PixChargeVO) other).inputValueScreenVO);
        }
        int i4 = i2 + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final PixChargeVO copy(PixChargeScreen.InputValue inputValueScreenVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(inputValueScreenVO, "");
        PixChargeVO pixChargeVO = new PixChargeVO(inputValueScreenVO);
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeVO;
    }

    public final PixChargeScreen.InputValue component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        PixChargeScreen.InputValue inputValue = this.inputValueScreenVO;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return inputValue;
    }

    public static /* synthetic */ PixChargeVO copy$default(PixChargeVO pixChargeVO, PixChargeScreen.InputValue inputValue, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 35;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            inputValue = pixChargeVO.inputValueScreenVO;
        }
        PixChargeVO pixChargeVOCopy = pixChargeVO.copy(inputValue);
        int i5 = IsEnabledMessage + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return pixChargeVOCopy;
    }

    static {
        int i = ColorUtilsCompanion + 41;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
