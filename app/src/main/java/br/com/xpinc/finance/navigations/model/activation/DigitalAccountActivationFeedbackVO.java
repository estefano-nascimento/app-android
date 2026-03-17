package br.com.xpinc.finance.navigations.model.activation;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\fJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b\b\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "Landroid/os/Parcelable;", "", "illustration", "title", "description", "", "showLink", "isSuccess", "<init>", "(IIIZZ)V", "component1", "()I", "component2", "component3", "component4", "()Z", "component5", "copy", "(IIIZZ)Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getIllustration", "getTitle", "getDescription", "Z", "getShowLink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountActivationFeedbackVO implements Parcelable {
    public static final Parcelable.Creator<DigitalAccountActivationFeedbackVO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int description;
    private final int illustration;
    private final boolean isSuccess;
    private final boolean showLink;
    private final int title;

    public DigitalAccountActivationFeedbackVO(int i, int i2, int i3, boolean z, boolean z2) {
        this.illustration = i;
        this.title = i2;
        this.description = i3;
        this.showLink = z;
        this.isSuccess = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeInt(this.illustration);
            dest.writeInt(this.title);
            dest.writeInt(this.description);
            dest.writeInt(this.showLink ? 1 : 0);
            dest.writeInt(this.isSuccess ? 1 : 0);
            obj.hashCode();
            throw null;
        }
        dest.writeInt(this.illustration);
        dest.writeInt(this.title);
        dest.writeInt(this.description);
        dest.writeInt(this.showLink ? 1 : 0);
        dest.writeInt(this.isSuccess ? 1 : 0);
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.illustration;
        int i3 = this.title;
        int i4 = this.description;
        boolean z = this.showLink;
        boolean z2 = this.isSuccess;
        StringBuilder sb = new StringBuilder("DigitalAccountActivationFeedbackVO(illustration=");
        sb.append(i2);
        sb.append(", title=");
        sb.append(i3);
        sb.append(", description=");
        sb.append(i4);
        sb.append(", showLink=");
        sb.append(z);
        sb.append(", isSuccess=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i5 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return string;
    }

    public final boolean isSuccess() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isSuccess;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.illustration;
        return i3 != 0 ? (((((((i4 >>> 4) + this.title) / 124) >> this.description) >>> 104) - UByte$$ExternalSyntheticBackport0.m(this.showLink)) << 28) % UByte$$ExternalSyntheticBackport0.m(this.isSuccess) : (((((((i4 * 31) + this.title) * 31) + this.description) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showLink)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSuccess);
    }

    public final int getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.title;
        int i6 = i2 + 101;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final boolean getShowLink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showLink;
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIllustration() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.illustration;
        int i6 = i2 + 61;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.description;
        if (i3 != 0) {
            int i5 = 88 / 0;
        }
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalAccountActivationFeedbackVO)) {
            return false;
        }
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = (DigitalAccountActivationFeedbackVO) other;
        if (this.illustration != digitalAccountActivationFeedbackVO.illustration) {
            return false;
        }
        if (this.title == digitalAccountActivationFeedbackVO.title) {
            if (this.description == digitalAccountActivationFeedbackVO.description) {
                return this.showLink == digitalAccountActivationFeedbackVO.showLink && this.isSuccess == digitalAccountActivationFeedbackVO.isSuccess;
            }
            int i5 = i2 + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = i2 + 99;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2 == 0 ? 1 : 0;
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final DigitalAccountActivationFeedbackVO copy(int illustration, int title, int description, boolean showLink, boolean isSuccess) {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = new DigitalAccountActivationFeedbackVO(illustration, title, description, showLink, isSuccess);
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountActivationFeedbackVO;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isSuccess;
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DigitalAccountActivationFeedbackVO> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DigitalAccountActivationFeedbackVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            DigitalAccountActivationFeedbackVO[] digitalAccountActivationFeedbackVOArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = IsEnabledMessage + 15;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return digitalAccountActivationFeedbackVOArrIsEnabledMessageCompanion;
        }

        private static DigitalAccountActivationFeedbackVO[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 99;
            int i4 = i3 % 128;
            FlutterError = i4;
            DigitalAccountActivationFeedbackVO[] digitalAccountActivationFeedbackVOArr = new DigitalAccountActivationFeedbackVO[i];
            if (i3 % 2 == 0) {
                int i5 = 33 / 0;
            }
            int i6 = i4 + 45;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return digitalAccountActivationFeedbackVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DigitalAccountActivationFeedbackVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 67;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static DigitalAccountActivationFeedbackVO IsEnabledMessageCompanion(Parcel parcel) {
            boolean z;
            boolean z2;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                int i5 = IsEnabledMessage + 115;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                int i7 = FlutterError + 111;
                IsEnabledMessage = i7 % 128;
                z2 = i7 % 2 == 0;
            } else {
                z2 = false;
            }
            return new DigitalAccountActivationFeedbackVO(i2, i3, i4, z, z2);
        }
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showLink;
        int i5 = i3 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.title;
        int i6 = i3 + 79;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.illustration;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountActivationFeedbackVO copy$default(DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO, int i, int i2, int i3, boolean z, boolean z2, int i4, Object obj) {
        int i5 = 2 % 2;
        if ((i4 & 1) != 0) {
            int i6 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            i = digitalAccountActivationFeedbackVO.illustration;
        }
        int i8 = i;
        if ((i4 & 2) != 0) {
            i2 = digitalAccountActivationFeedbackVO.title;
            int i9 = IsEnabledMessageCompanion + 61;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        int i11 = i2;
        if ((i4 & 4) != 0) {
            i3 = digitalAccountActivationFeedbackVO.description;
        }
        int i12 = i3;
        if ((i4 & 8) != 0) {
            int i13 = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            z = digitalAccountActivationFeedbackVO.showLink;
            if (i14 == 0) {
                int i15 = 57 / 0;
            }
        }
        boolean z3 = z;
        if ((i4 & 16) != 0) {
            z2 = digitalAccountActivationFeedbackVO.isSuccess;
        }
        return digitalAccountActivationFeedbackVO.copy(i8, i11, i12, z3, z2);
    }

    static {
        int i = ColorUtils + 9;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 75 / 0;
        }
    }
}
