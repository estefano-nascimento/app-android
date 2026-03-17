package br.com.xpinc.credit.rotativeloan.data.response;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationFeedbackResponse;", "", "", "icon", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationFeedbackResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanActivationFeedbackResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String description;
    private final String icon;
    private final String title;

    public RotativeLoanActivationFeedbackResponse(@Json(name = "icon") String str, @Json(name = "title") String str2, @Json(name = "description") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.icon = str;
        this.title = str2;
        this.description = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.title;
        String str3 = this.description;
        StringBuilder sb = new StringBuilder("RotativeLoanActivationFeedbackResponse(icon=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.icon.hashCode() % 32) << this.title.hashCode()) - 37) << this.description.hashCode() : (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
        int i3 = IsEnabledMessage + 1;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 101;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof RotativeLoanActivationFeedbackResponse)) {
            return false;
        }
        RotativeLoanActivationFeedbackResponse rotativeLoanActivationFeedbackResponse = (RotativeLoanActivationFeedbackResponse) other;
        if (!Intrinsics.areEqual(this.icon, rotativeLoanActivationFeedbackResponse.icon)) {
            int i4 = ColorUtils + 41;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.title, rotativeLoanActivationFeedbackResponse.title)) {
            int i5 = ColorUtils + 53;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.description, rotativeLoanActivationFeedbackResponse.description)) {
            return true;
        }
        int i6 = IsEnabledMessage + 45;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final RotativeLoanActivationFeedbackResponse copy(@Json(name = "icon") String icon, @Json(name = "title") String title, @Json(name = "description") String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        RotativeLoanActivationFeedbackResponse rotativeLoanActivationFeedbackResponse = new RotativeLoanActivationFeedbackResponse(icon, title, description);
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationFeedbackResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.icon;
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
        return str;
    }

    public static /* synthetic */ RotativeLoanActivationFeedbackResponse copy$default(RotativeLoanActivationFeedbackResponse rotativeLoanActivationFeedbackResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = rotativeLoanActivationFeedbackResponse.icon;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 19;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                String str4 = rotativeLoanActivationFeedbackResponse.title;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = rotativeLoanActivationFeedbackResponse.title;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 109;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                str3 = rotativeLoanActivationFeedbackResponse.description;
                int i5 = 30 / 0;
            } else {
                str3 = rotativeLoanActivationFeedbackResponse.description;
            }
        }
        return rotativeLoanActivationFeedbackResponse.copy(str, str2, str3);
    }
}
