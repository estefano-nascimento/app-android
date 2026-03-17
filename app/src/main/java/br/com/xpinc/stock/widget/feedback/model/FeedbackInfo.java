package br.com.xpinc.stock.widget.feedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Landroid/os/Parcelable;", "", Constants.KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getKey", "setKey", "(Ljava/lang/String;)V", "getValue", "setValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeedbackInfo implements Parcelable {
    public static final Parcelable.Creator<FeedbackInfo> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private String key;
    private String value;

    public FeedbackInfo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.key = str;
        this.value = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.key);
        dest.writeString(this.value);
        int i4 = FlutterError + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("FeedbackInfo(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 60 / 0;
        }
        return string;
    }

    public final void setValue(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.value = str;
        int i4 = ColorUtils + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setKey(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        int i5 = FlutterError + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.key.hashCode();
        return i3 == 0 ? (iHashCode + 4) >>> this.value.hashCode() : (iHashCode * 31) + this.value.hashCode();
    }

    public final String getValue() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.value;
            int i4 = 48 / 0;
        } else {
            str = this.value;
        }
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 59;
            ColorUtils = i5 % 128;
            return !(i5 % 2 == 0);
        }
        if (!(other instanceof FeedbackInfo)) {
            return false;
        }
        FeedbackInfo feedbackInfo = (FeedbackInfo) other;
        return Intrinsics.areEqual(this.key, feedbackInfo.key) && Intrinsics.areEqual(this.value, feedbackInfo.value);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FeedbackInfo> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FeedbackInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 119;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return ColorUtils(i);
            }
            ColorUtils(i);
            throw null;
        }

        private static FeedbackInfo[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 109;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            FeedbackInfo[] feedbackInfoArr = new FeedbackInfo[i];
            if (i3 % 2 == 0) {
                throw null;
            }
            int i5 = i4 + 11;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 81 / 0;
            }
            return feedbackInfoArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FeedbackInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FeedbackInfo feedbackInfoFlutterError = FlutterError(parcel);
            int i4 = ColorUtils + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return feedbackInfoFlutterError;
        }

        private static FeedbackInfo FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            FeedbackInfo feedbackInfo = new FeedbackInfo(parcel.readString(), parcel.readString());
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return feedbackInfo;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final FeedbackInfo copy(String key, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(value, "");
        FeedbackInfo feedbackInfo = new FeedbackInfo(key, value);
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return feedbackInfo;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ FeedbackInfo copy$default(FeedbackInfo feedbackInfo, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 113;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = feedbackInfo.key;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 7;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = feedbackInfo.value;
                throw null;
            }
            str2 = feedbackInfo.value;
        }
        FeedbackInfo feedbackInfoCopy = feedbackInfo.copy(str, str2);
        int i6 = ColorUtils + 43;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return feedbackInfoCopy;
    }

    static {
        int i = IsEnabledMessage + 115;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
