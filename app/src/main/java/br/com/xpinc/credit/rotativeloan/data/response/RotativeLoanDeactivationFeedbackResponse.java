package br.com.xpinc.credit.rotativeloan.data.response;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationFeedbackResponse;", "", "", "title", "description", "illustration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationFeedbackResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getIllustration"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanDeactivationFeedbackResponse {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String description;
    private final String illustration;
    private final String title;

    public RotativeLoanDeactivationFeedbackResponse(@Json(name = "title") String str, @Json(name = "description") String str2, @Json(name = "illustration") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.description = str2;
        this.illustration = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.illustration;
        StringBuilder sb = new StringBuilder("RotativeLoanDeactivationFeedbackResponse(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", illustration=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.illustration.hashCode();
        int i4 = ColorUtilsCompanion + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIllustration() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.illustration;
        int i5 = i3 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.description;
            int i4 = 20 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 7;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof RotativeLoanDeactivationFeedbackResponse)) {
            return false;
        }
        RotativeLoanDeactivationFeedbackResponse rotativeLoanDeactivationFeedbackResponse = (RotativeLoanDeactivationFeedbackResponse) other;
        if (!Intrinsics.areEqual(this.title, rotativeLoanDeactivationFeedbackResponse.title)) {
            int i4 = ColorUtilsCompanion + 25;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.description, rotativeLoanDeactivationFeedbackResponse.description)) {
            int i5 = FlutterError + 103;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.illustration, rotativeLoanDeactivationFeedbackResponse.illustration)) {
            return false;
        }
        int i6 = ColorUtilsCompanion + 69;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final RotativeLoanDeactivationFeedbackResponse copy(@Json(name = "title") String title, @Json(name = "description") String description, @Json(name = "illustration") String illustration) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(illustration, "");
        RotativeLoanDeactivationFeedbackResponse rotativeLoanDeactivationFeedbackResponse = new RotativeLoanDeactivationFeedbackResponse(title, description, illustration);
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanDeactivationFeedbackResponse;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.illustration;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.title;
            int i4 = 57 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 57;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RotativeLoanDeactivationFeedbackResponse copy$default(RotativeLoanDeactivationFeedbackResponse rotativeLoanDeactivationFeedbackResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 87;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 37;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str4 = rotativeLoanDeactivationFeedbackResponse.title;
                throw null;
            }
            str = rotativeLoanDeactivationFeedbackResponse.title;
        }
        if ((i & 2) != 0) {
            int i7 = FlutterError + 19;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str2 = rotativeLoanDeactivationFeedbackResponse.description;
        }
        if ((i & 4) != 0) {
            str3 = rotativeLoanDeactivationFeedbackResponse.illustration;
        }
        return rotativeLoanDeactivationFeedbackResponse.copy(str, str2, str3);
    }
}
