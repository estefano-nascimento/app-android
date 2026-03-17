package br.com.xpinc.acquisition.base.model.button;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;", "", "", "title", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionLinkTextButtonDataResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String action;
    private final String title;

    public AcquisitionLinkTextButtonDataResponse(String str, String str2) {
        this.title = str;
        this.action = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        StringBuilder sb = new StringBuilder("AcquisitionLinkTextButtonDataResponse(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = ColorUtils + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = IsEnabledMessage + 87;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.action;
        if (str2 != null) {
            int i6 = IsEnabledMessage + 29;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int iHashCode3 = str2.hashCode();
                int i7 = 14 / 0;
                iHashCode2 = iHashCode3;
            } else {
                iHashCode2 = str2.hashCode();
            }
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 105;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (other instanceof AcquisitionLinkTextButtonDataResponse) {
            AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse = (AcquisitionLinkTextButtonDataResponse) other;
            return Intrinsics.areEqual(this.title, acquisitionLinkTextButtonDataResponse.title) && Intrinsics.areEqual(this.action, acquisitionLinkTextButtonDataResponse.action);
        }
        int i7 = i3 + 111;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 23 / 0;
        }
        return false;
    }

    public final AcquisitionLinkTextButtonDataResponse copy(String title, String action) {
        int i = 2 % 2;
        AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse = new AcquisitionLinkTextButtonDataResponse(title, action);
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionLinkTextButtonDataResponse;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionLinkTextButtonDataResponse copy$default(AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 9;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 5;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = acquisitionLinkTextButtonDataResponse.title;
                throw null;
            }
            str = acquisitionLinkTextButtonDataResponse.title;
        }
        if ((i & 2) != 0) {
            int i7 = ColorUtils + 115;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str2 = acquisitionLinkTextButtonDataResponse.action;
        }
        return acquisitionLinkTextButtonDataResponse.copy(str, str2);
    }
}
