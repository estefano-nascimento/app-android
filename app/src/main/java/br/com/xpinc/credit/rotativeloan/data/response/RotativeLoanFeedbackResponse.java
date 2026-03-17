package br.com.xpinc.credit.rotativeloan.data.response;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanFeedbackResponse;", "", "", "title", "description", "illustration", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanFeedbackResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getIllustration"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanFeedbackResponse {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final String illustration;
    private final String title;

    public RotativeLoanFeedbackResponse(@Json(name = "title") String str, @Json(name = "description") String str2, @Json(name = "illustration") String str3) {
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
        StringBuilder sb = new StringBuilder("RotativeLoanFeedbackResponse(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", illustration=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.title.hashCode() - 124) >> this.description.hashCode()) / 56) % this.illustration.hashCode() : (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.illustration.hashCode();
        int i3 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getIllustration() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.illustration;
            int i4 = 22 / 0;
        } else {
            str = this.illustration;
        }
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanFeedbackResponse)) {
            int i5 = i3 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        RotativeLoanFeedbackResponse rotativeLoanFeedbackResponse = (RotativeLoanFeedbackResponse) other;
        if (!Intrinsics.areEqual(this.title, rotativeLoanFeedbackResponse.title)) {
            int i7 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.description, rotativeLoanFeedbackResponse.description)) {
            return false;
        }
        if (Intrinsics.areEqual(this.illustration, rotativeLoanFeedbackResponse.illustration)) {
            return true;
        }
        int i8 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i8 % 128;
        return i8 % 2 == 0;
    }

    public final RotativeLoanFeedbackResponse copy(@Json(name = "title") String title, @Json(name = "description") String description, @Json(name = "illustration") String illustration) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(illustration, "");
        RotativeLoanFeedbackResponse rotativeLoanFeedbackResponse = new RotativeLoanFeedbackResponse(title, description, illustration);
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanFeedbackResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.illustration;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ RotativeLoanFeedbackResponse copy$default(RotativeLoanFeedbackResponse rotativeLoanFeedbackResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 111;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = rotativeLoanFeedbackResponse.title;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 41;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = rotativeLoanFeedbackResponse.description;
            int i7 = i4 + 79;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 3 / 2;
            }
        }
        if ((i & 4) != 0) {
            str3 = rotativeLoanFeedbackResponse.illustration;
        }
        RotativeLoanFeedbackResponse rotativeLoanFeedbackResponseCopy = rotativeLoanFeedbackResponse.copy(str, str2, str3);
        int i9 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return rotativeLoanFeedbackResponseCopy;
    }
}
