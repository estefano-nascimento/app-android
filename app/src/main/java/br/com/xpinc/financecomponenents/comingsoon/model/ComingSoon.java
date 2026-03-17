package br.com.xpinc.financecomponenents.comingsoon.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.financecomponenents.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "Landroid/os/Parcelable;", "", "illustrationRes", "headingText", "descriptionText", "buttonText", "analyticsTag", "<init>", "(IIIII)V", "component1", "()I", "component2", "component3", "component4", "component5", "copy", "(IIIII)Lbr/com/xpinc/financecomponenents/comingsoon/model/ComingSoon;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getIllustrationRes", "getHeadingText", "getDescriptionText", "getButtonText", "getAnalyticsTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ComingSoon implements Parcelable {
    public static final Parcelable.Creator<ComingSoon> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int analyticsTag;
    private final int buttonText;
    private final int descriptionText;
    private final int headingText;
    private final int illustrationRes;

    public ComingSoon(int i, int i2, int i3, int i4, int i5) {
        this.illustrationRes = i;
        this.headingText = i2;
        this.descriptionText = i3;
        this.buttonText = i4;
        this.analyticsTag = i5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ComingSoon(int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i6 & 1) != 0) {
            i = R.drawable.ICustomTabsService;
            int i7 = IsEnabledMessageCompanion + 103;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
        }
        int i9 = i;
        int i10 = (i6 & 2) != 0 ? R.string.Messages_gKt : i2;
        if ((i6 & 4) != 0) {
            int i11 = IsEnabledMessageCompanion + 25;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            i3 = R.string.WakelockPlusApiCompanion;
            int i13 = 2 % 2;
        }
        int i14 = i3;
        if ((i6 & 8) != 0) {
            int i15 = FlutterError + 53;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            i4 = R.string.IsEnabledMessage;
        }
        int i17 = i4;
        if ((i6 & 16) != 0) {
            int i18 = FlutterError + 89;
            IsEnabledMessageCompanion = i18 % 128;
            if (i18 % 2 == 0) {
                int i19 = R.string.ToggleMessageCompanion;
                throw null;
            }
            i5 = R.string.ToggleMessageCompanion;
        }
        this(i9, i10, i14, i17, i5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.illustrationRes);
        dest.writeInt(this.headingText);
        dest.writeInt(this.descriptionText);
        dest.writeInt(this.buttonText);
        dest.writeInt(this.analyticsTag);
        int i4 = IsEnabledMessageCompanion + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.illustrationRes;
        int i3 = this.headingText;
        int i4 = this.descriptionText;
        int i5 = this.buttonText;
        int i6 = this.analyticsTag;
        StringBuilder sb = new StringBuilder("ComingSoon(illustrationRes=");
        sb.append(i2);
        sb.append(", headingText=");
        sb.append(i3);
        sb.append(", descriptionText=");
        sb.append(i4);
        sb.append(", buttonText=");
        sb.append(i5);
        sb.append(", analyticsTag=");
        sb.append(i6);
        sb.append(")");
        String string = sb.toString();
        int i7 = FlutterError + 35;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = (((((((this.illustrationRes * 31) + this.headingText) * 31) + this.descriptionText) * 31) + this.buttonText) * 31) + this.analyticsTag;
        int i6 = i2 + 121;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int getIllustrationRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.illustrationRes;
        int i6 = i2 + 3;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getHeadingText() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.headingText;
        }
        throw null;
    }

    public final int getDescriptionText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.descriptionText;
        if (i3 != 0) {
            int i5 = 6 / 0;
        }
        return i4;
    }

    public final int getButtonText() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.buttonText;
            int i5 = 87 / 0;
        } else {
            i = this.buttonText;
        }
        int i6 = i3 + 47;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getAnalyticsTag() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.analyticsTag;
            int i5 = 96 / 0;
        } else {
            i = this.analyticsTag;
        }
        int i6 = i3 + 69;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComingSoon)) {
            return false;
        }
        ComingSoon comingSoon = (ComingSoon) other;
        if (this.illustrationRes != comingSoon.illustrationRes) {
            int i2 = FlutterError + 101;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (this.headingText != comingSoon.headingText) {
            int i3 = IsEnabledMessageCompanion + 13;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.descriptionText == comingSoon.descriptionText) {
            return this.buttonText == comingSoon.buttonText && this.analyticsTag == comingSoon.analyticsTag;
        }
        int i5 = IsEnabledMessageCompanion + 29;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return 0;
    }

    public final ComingSoon copy(int illustrationRes, int headingText, int descriptionText, int buttonText, int analyticsTag) {
        int i = 2 % 2;
        ComingSoon comingSoon = new ComingSoon(illustrationRes, headingText, descriptionText, buttonText, analyticsTag);
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return comingSoon;
        }
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.analyticsTag;
        int i6 = i2 + 95;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.buttonText;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ComingSoon> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ComingSoon[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 91;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return ColorUtilsCompanion(i);
            }
            ColorUtilsCompanion(i);
            throw null;
        }

        private static ComingSoon[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 103;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            ComingSoon[] comingSoonArr = new ComingSoon[i];
            int i6 = i4 + 21;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return comingSoonArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ComingSoon createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ComingSoon comingSoonIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = FlutterError + 59;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return comingSoonIsEnabledMessage;
        }

        private static ComingSoon IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ComingSoon comingSoon = new ComingSoon(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            int i2 = IsEnabledMessageCompanion + 3;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return comingSoon;
        }
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.descriptionText;
        int i6 = i2 + 53;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.headingText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.illustrationRes;
        int i5 = i3 + 27;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static /* synthetic */ ComingSoon copy$default(ComingSoon comingSoon, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        int i7;
        int i8 = 2 % 2;
        if ((i6 & 1) != 0) {
            int i9 = IsEnabledMessageCompanion + 19;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            i = comingSoon.illustrationRes;
        }
        int i11 = i;
        if ((i6 & 2) != 0) {
            int i12 = IsEnabledMessageCompanion + 83;
            int i13 = i12 % 128;
            FlutterError = i13;
            if (i12 % 2 != 0) {
                int i14 = comingSoon.headingText;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            int i15 = comingSoon.headingText;
            int i16 = i13 + 103;
            IsEnabledMessageCompanion = i16 % 128;
            if (i16 % 2 == 0) {
                int i17 = 4 / 3;
            }
            i7 = i15;
        } else {
            i7 = i2;
        }
        if ((i6 & 4) != 0) {
            int i18 = IsEnabledMessageCompanion + 113;
            FlutterError = i18 % 128;
            int i19 = i18 % 2;
            i3 = comingSoon.descriptionText;
        }
        int i20 = i3;
        if ((i6 & 8) != 0) {
            i4 = comingSoon.buttonText;
        }
        int i21 = i4;
        if ((i6 & 16) != 0) {
            i5 = comingSoon.analyticsTag;
        }
        return comingSoon.copy(i11, i7, i20, i21, i5);
    }

    public ComingSoon() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    static {
        int i = ColorUtilsCompanion + 83;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
