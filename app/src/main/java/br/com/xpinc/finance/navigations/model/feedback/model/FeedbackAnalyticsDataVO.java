package br.com.xpinc.finance.navigations.model.feedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\nJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "Landroid/os/Parcelable;", "", "screenViewName", "buttonCategory", "buttonAction", "buttonLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getScreenViewName", "getButtonCategory", "getButtonAction", "getButtonLabel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeedbackAnalyticsDataVO implements Parcelable {
    public static final Parcelable.Creator<FeedbackAnalyticsDataVO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String buttonAction;
    private final String buttonCategory;
    private final String buttonLabel;
    private final String screenViewName;

    public FeedbackAnalyticsDataVO(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.screenViewName = str;
        this.buttonCategory = str2;
        this.buttonAction = str3;
        this.buttonLabel = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.screenViewName);
            dest.writeString(this.buttonCategory);
            dest.writeString(this.buttonAction);
            dest.writeString(this.buttonLabel);
            throw null;
        }
        dest.writeString(this.screenViewName);
        dest.writeString(this.buttonCategory);
        dest.writeString(this.buttonAction);
        dest.writeString(this.buttonLabel);
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.screenViewName;
        String str2 = this.buttonCategory;
        String str3 = this.buttonAction;
        String str4 = this.buttonLabel;
        StringBuilder sb = new StringBuilder("FeedbackAnalyticsDataVO(screenViewName=");
        sb.append(str);
        sb.append(", buttonCategory=");
        sb.append(str2);
        sb.append(", buttonAction=");
        sb.append(str3);
        sb.append(", buttonLabel=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.screenViewName.hashCode() * 31) + this.buttonCategory.hashCode()) * 31) + this.buttonAction.hashCode()) * 31) + this.buttonLabel.hashCode();
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return iHashCode;
    }

    public final String getScreenViewName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.screenViewName;
        int i4 = i2 + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getButtonLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonLabel;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return str;
    }

    public final String getButtonCategory() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.buttonCategory;
        int i4 = i3 + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getButtonAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.buttonAction;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FeedbackAnalyticsDataVO)) {
            int i4 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = (FeedbackAnalyticsDataVO) other;
        if (!Intrinsics.areEqual(this.screenViewName, feedbackAnalyticsDataVO.screenViewName)) {
            int i6 = ColorUtilsCompanion;
            int i7 = i6 + 35;
            IsEnabledMessageCompanion = i7 % 128;
            boolean z = true ^ (i7 % 2 == 0);
            int i8 = i6 + 119;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return z;
        }
        if (!Intrinsics.areEqual(this.buttonCategory, feedbackAnalyticsDataVO.buttonCategory) || !Intrinsics.areEqual(this.buttonAction, feedbackAnalyticsDataVO.buttonAction) || (!Intrinsics.areEqual(this.buttonLabel, feedbackAnalyticsDataVO.buttonLabel))) {
            return false;
        }
        int i10 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i10 % 128;
        if (i10 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FeedbackAnalyticsDataVO copy(String screenViewName, String buttonCategory, String buttonAction, String buttonLabel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(screenViewName, "");
        Intrinsics.checkNotNullParameter(buttonCategory, "");
        Intrinsics.checkNotNullParameter(buttonAction, "");
        Intrinsics.checkNotNullParameter(buttonLabel, "");
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = new FeedbackAnalyticsDataVO(screenViewName, buttonCategory, buttonAction, buttonLabel);
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return feedbackAnalyticsDataVO;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FeedbackAnalyticsDataVO> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FeedbackAnalyticsDataVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            FeedbackAnalyticsDataVO[] feedbackAnalyticsDataVOArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessage + 53;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return feedbackAnalyticsDataVOArrColorUtilsCompanion;
        }

        private static FeedbackAnalyticsDataVO[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 9;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            FeedbackAnalyticsDataVO[] feedbackAnalyticsDataVOArr = new FeedbackAnalyticsDataVO[i];
            int i6 = i4 + 77;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return feedbackAnalyticsDataVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FeedbackAnalyticsDataVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static FeedbackAnalyticsDataVO IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = new FeedbackAnalyticsDataVO(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = FlutterError + 23;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 12 / 0;
            }
            return feedbackAnalyticsDataVO;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.buttonLabel;
        int i4 = i2 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.buttonAction;
            int i4 = 50 / 0;
        } else {
            str = this.buttonAction;
        }
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.buttonCategory;
        int i4 = i2 + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.screenViewName;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return str;
    }

    public static /* synthetic */ FeedbackAnalyticsDataVO copy$default(FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 33;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i4 + 25;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = feedbackAnalyticsDataVO.screenViewName;
        }
        if ((i & 2) != 0) {
            str2 = feedbackAnalyticsDataVO.buttonCategory;
        }
        if ((i & 4) != 0) {
            int i7 = i4 + 89;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                String str5 = feedbackAnalyticsDataVO.buttonAction;
                throw null;
            }
            str3 = feedbackAnalyticsDataVO.buttonAction;
        }
        if ((i & 8) != 0) {
            int i8 = ColorUtilsCompanion;
            int i9 = i8 + 17;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            String str6 = feedbackAnalyticsDataVO.buttonLabel;
            int i11 = i8 + 87;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            str4 = str6;
        }
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVOCopy = feedbackAnalyticsDataVO.copy(str, str2, str3, str4);
        int i13 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i13 % 128;
        int i14 = i13 % 2;
        return feedbackAnalyticsDataVOCopy;
    }

    static {
        int i = IsEnabledMessage + 93;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 88 / 0;
        }
    }
}
