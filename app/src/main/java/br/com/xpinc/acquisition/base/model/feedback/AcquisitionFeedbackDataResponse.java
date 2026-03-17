package br.com.xpinc.acquisition.base.model.feedback;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/feedback/AcquisitionFeedbackDataResponse;", "", "", "title", "androidFormId", "category", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/feedback/AcquisitionFeedbackDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAndroidFormId", "getCategory"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionFeedbackDataResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String androidFormId;
    private final String category;
    private final String title;

    public AcquisitionFeedbackDataResponse(String str, String str2, String str3) {
        this.title = str;
        this.androidFormId = str2;
        this.category = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.androidFormId;
        String str3 = this.category;
        StringBuilder sb = new StringBuilder("AcquisitionFeedbackDataResponse(title=");
        sb.append(str);
        sb.append(", androidFormId=");
        sb.append(str2);
        sb.append(", category=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.androidFormId;
        if (str2 == null) {
            int i4 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.category;
        if (str3 != null) {
            int i6 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = str3.hashCode();
        }
        return (((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getCategory() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.category;
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getAndroidFormId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.androidFormId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionFeedbackDataResponse)) {
            int i2 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse = (AcquisitionFeedbackDataResponse) other;
        if (!Intrinsics.areEqual(this.title, acquisitionFeedbackDataResponse.title)) {
            int i3 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.androidFormId, acquisitionFeedbackDataResponse.androidFormId)) {
            int i5 = ColorUtilsCompanion + 125;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.category, acquisitionFeedbackDataResponse.category)) {
            return true;
        }
        int i7 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final AcquisitionFeedbackDataResponse copy(String title, String androidFormId, String category) {
        int i = 2 % 2;
        AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse = new AcquisitionFeedbackDataResponse(title, androidFormId, category);
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFeedbackDataResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.category;
        int i4 = i2 + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.androidFormId;
        int i4 = i2 + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionFeedbackDataResponse copy$default(AcquisitionFeedbackDataResponse acquisitionFeedbackDataResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 79;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = acquisitionFeedbackDataResponse.title;
        }
        if ((i & 2) != 0) {
            str2 = acquisitionFeedbackDataResponse.androidFormId;
        }
        if ((i & 4) != 0) {
            int i6 = i4 + 105;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str3 = acquisitionFeedbackDataResponse.category;
        }
        return acquisitionFeedbackDataResponse.copy(str, str2, str3);
    }
}
