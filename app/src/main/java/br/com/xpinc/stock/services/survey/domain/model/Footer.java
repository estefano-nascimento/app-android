package br.com.xpinc.stock.services.survey.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/services/survey/domain/model/Footer;", "Landroid/os/Parcelable;", "", "buttonNextQuestion", "buttonSend", "checkbox", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/survey/domain/model/Footer;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getButtonNextQuestion", "getButtonSend", "getCheckbox"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Footer implements Parcelable {
    public static final Parcelable.Creator<Footer> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String buttonNextQuestion;
    private final String buttonSend;
    private final String checkbox;

    public Footer(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.buttonNextQuestion = str;
        this.buttonSend = str2;
        this.checkbox = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.buttonNextQuestion);
        dest.writeString(this.buttonSend);
        dest.writeString(this.checkbox);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.buttonNextQuestion;
        String str2 = this.buttonSend;
        String str3 = this.checkbox;
        StringBuilder sb = new StringBuilder("Footer(buttonNextQuestion=");
        sb.append(str);
        sb.append(", buttonSend=");
        sb.append(str2);
        sb.append(", checkbox=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035 A[PHI: r1 r3 r4
      0x0035: PHI (r1v12 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r3v7 int) = (r3v1 int), (r3v9 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033 A[PHI: r1 r3
      0x0033: PHI (r1v6 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r3v2 int) = (r3v1 int), (r3v9 int) binds: [B:8:0x0031, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.survey.domain.model.Footer.ColorUtilsCompanion
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.stock.services.survey.domain.model.Footer.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L23
            java.lang.String r1 = r6.buttonNextQuestion
            int r1 = r1.hashCode()
            java.lang.String r3 = r6.buttonSend
            int r3 = r3.hashCode()
            java.lang.String r4 = r6.checkbox
            r5 = 65
            int r5 = r5 / r2
            if (r4 != 0) goto L35
            goto L33
        L23:
            java.lang.String r1 = r6.buttonNextQuestion
            int r1 = r1.hashCode()
            java.lang.String r3 = r6.buttonSend
            int r3 = r3.hashCode()
            java.lang.String r4 = r6.checkbox
            if (r4 != 0) goto L35
        L33:
            r4 = r2
            goto L39
        L35:
            int r4 = r4.hashCode()
        L39:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r3 = br.com.xpinc.stock.services.survey.domain.model.Footer.IsEnabledMessageCompanion
            int r3 = r3 + 61
            int r4 = r3 % 128
            br.com.xpinc.stock.services.survey.domain.model.Footer.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L4d
            r0 = 82
            int r0 = r0 / r2
        L4d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.domain.model.Footer.hashCode():int");
    }

    public final String getCheckbox() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.checkbox;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getButtonSend() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.buttonSend;
        int i4 = i3 + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getButtonNextQuestion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.buttonNextQuestion;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof Footer)) {
            return false;
        }
        Footer footer = (Footer) other;
        if (!Intrinsics.areEqual(this.buttonNextQuestion, footer.buttonNextQuestion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.buttonSend, footer.buttonSend)) {
            int i4 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.checkbox, footer.checkbox)) {
            int i5 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        int i6 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Footer> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Footer[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 3;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Footer[] footerArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 == 0) {
                int i5 = 16 / 0;
            }
            int i6 = ColorUtilsCompanion + 103;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return footerArrColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static Footer[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 53;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            Footer[] footerArr = new Footer[i];
            int i6 = i4 + 107;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return footerArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Footer createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Footer footerFlutterError = FlutterError(parcel);
            int i4 = ColorUtilsCompanion + 41;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return footerFlutterError;
        }

        private static Footer FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Footer footer = new Footer(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtils + 11;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return footer;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final Footer copy(String buttonNextQuestion, String buttonSend, String checkbox) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(buttonNextQuestion, "");
        Intrinsics.checkNotNullParameter(buttonSend, "");
        Footer footer = new Footer(buttonNextQuestion, buttonSend, checkbox);
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return footer;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.checkbox;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.buttonSend;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buttonNextQuestion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Footer copy$default(Footer footer, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = footer.buttonNextQuestion;
            int i3 = IsEnabledMessageCompanion + 73;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = footer.buttonSend;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str3 = footer.checkbox;
        }
        return footer.copy(str, str2, str3);
    }

    static {
        int i = IsEnabledMessage + 61;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
