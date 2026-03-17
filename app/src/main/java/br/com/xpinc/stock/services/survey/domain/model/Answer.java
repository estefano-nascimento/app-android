package br.com.xpinc.stock.services.survey.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "Landroid/os/Parcelable;", "", "id", "title", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "getTitle", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Answer implements Parcelable {
    public static final Parcelable.Creator<Answer> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String id;
    private final String text;
    private final String title;

    public Answer(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = str;
        this.title = str2;
        this.text = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.id);
        dest.writeString(this.title);
        dest.writeString(this.text);
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.text;
        StringBuilder sb = new StringBuilder("Answer(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", text=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.id.hashCode();
        int iHashCode2 = this.title.hashCode();
        String str = this.text;
        if (str == null) {
            int i3 = FlutterError + 49;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode3 = str.hashCode();
            int i5 = FlutterError + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode3;
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + i;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 42 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
        return str;
    }

    public final String getText() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.text;
            int i4 = 78 / 0;
        } else {
            str = this.text;
        }
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 117;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof Answer)) {
            int i7 = i3 + 69;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        Answer answer = (Answer) other;
        if (!Intrinsics.areEqual(this.id, answer.id)) {
            int i9 = FlutterError + 99;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, answer.title)) {
            int i11 = FlutterError + 73;
            IsEnabledMessage = i11 % 128;
            return i11 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.text, answer.text)) {
            return true;
        }
        int i12 = FlutterError + 1;
        IsEnabledMessage = i12 % 128;
        if (i12 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Answer> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Answer[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 53;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                ColorUtils(i);
                throw null;
            }
            Answer[] answerArrColorUtils = ColorUtils(i);
            int i4 = FlutterError + 73;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return answerArrColorUtils;
        }

        private static Answer[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 75;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            Answer[] answerArr = new Answer[i];
            int i6 = i4 + 109;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 67 / 0;
            }
            return answerArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Answer createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Answer answerIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = IsEnabledMessage + 89;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return answerIsEnabledMessageCompanion;
        }

        private static Answer IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Answer answer = new Answer(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = IsEnabledMessage + 49;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return answer;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final Answer copy(String id, String title, String text) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Answer answer = new Answer(id, title, text);
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return answer;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.text;
        int i4 = i2 + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        throw null;
    }

    public static /* synthetic */ Answer copy$default(Answer answer, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = answer.id;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 117;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            String str4 = answer.title;
            int i6 = i3 + 39;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str2 = str4;
        }
        if ((i & 4) != 0) {
            int i8 = IsEnabledMessage + 21;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str3 = answer.text;
        }
        return answer.copy(str, str2, str3);
    }

    static {
        int i = IsEnabledMessageCompanion + 51;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 35 / 0;
        }
    }
}
