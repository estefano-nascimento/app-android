package br.com.xpinc.acquisition.base.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;", "", "", "theme", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTheme"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionComponentStyleResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String theme;

    public AcquisitionComponentStyleResponse(String str) {
        this.theme = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionComponentStyleResponse(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.theme;
        StringBuilder sb = new StringBuilder("AcquisitionComponentStyleResponse(theme=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 58 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.theme;
        if (str != null) {
            return str.hashCode();
        }
        int i4 = i3 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return 0;
    }

    public final String getTheme() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.theme;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(!(other instanceof AcquisitionComponentStyleResponse))) {
            return !(Intrinsics.areEqual(this.theme, ((AcquisitionComponentStyleResponse) other).theme) ^ true);
        }
        int i4 = IsEnabledMessage;
        int i5 = i4 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 71;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 8 / 0;
        }
        return false;
    }

    public final AcquisitionComponentStyleResponse copy(String theme) {
        int i = 2 % 2;
        AcquisitionComponentStyleResponse acquisitionComponentStyleResponse = new AcquisitionComponentStyleResponse(theme);
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionComponentStyleResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.theme;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionComponentStyleResponse copy$default(AcquisitionComponentStyleResponse acquisitionComponentStyleResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 85;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = acquisitionComponentStyleResponse.theme;
        }
        AcquisitionComponentStyleResponse acquisitionComponentStyleResponseCopy = acquisitionComponentStyleResponse.copy(str);
        int i8 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 != 0) {
            return acquisitionComponentStyleResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public AcquisitionComponentStyleResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
