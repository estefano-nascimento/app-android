package br.com.xpinc.pix.pix_service.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixKeyValueResponse;", "", "", Constants.KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixKeyValueResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKey", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixKeyValueResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String key;
    private final String value;

    public PixKeyValueResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.key = str;
        this.value = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("PixKeyValueResponse(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.key.hashCode() * 31) + this.value.hashCode();
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return iHashCode;
    }

    public final String getValue() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.value;
            int i4 = 9 / 0;
        } else {
            str = this.value;
        }
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.key;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        Object obj = null;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof PixKeyValueResponse)) {
            int i3 = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.key, ((PixKeyValueResponse) other).key)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.value, r7.value))) {
            return true;
        }
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 11;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        int i8 = i5 + 121;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final PixKeyValueResponse copy(String key, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(value, "");
        PixKeyValueResponse pixKeyValueResponse = new PixKeyValueResponse(key, value);
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixKeyValueResponse;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.value;
            int i4 = 3 / 0;
        } else {
            str = this.value;
        }
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.key;
        int i4 = i2 + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ PixKeyValueResponse copy$default(PixKeyValueResponse pixKeyValueResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 35;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 105;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = pixKeyValueResponse.key;
        }
        if ((i & 2) != 0) {
            str2 = pixKeyValueResponse.value;
        }
        return pixKeyValueResponse.copy(str, str2);
    }
}
