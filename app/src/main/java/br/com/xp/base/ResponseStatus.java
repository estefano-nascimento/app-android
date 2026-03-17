package br.com.xp.base;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bJ\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f"}, d2 = {"Lbr/com/xp/base/ResponseStatus;", "", "", "statusCode", "", FirebaseAnalytics.Param.SUCCESS, "", "message", "<init>", "(IZLjava/lang/String;)V", "component1", "()I", "component2", "()Z", "component3", "()Ljava/lang/String;", "copy", "(IZLjava/lang/String;)Lbr/com/xp/base/ResponseStatus;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getStatusCode", "Z", "getSuccess", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ResponseStatus {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String message;
    private final int statusCode;
    private final boolean success;

    public ResponseStatus(int i, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.statusCode = i;
        this.success = z;
        this.message = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.statusCode;
        boolean z = this.success;
        String str = this.message;
        StringBuilder sb = new StringBuilder("ResponseStatus(statusCode=");
        sb.append(i2);
        sb.append(", success=");
        sb.append(z);
        sb.append(", message=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.statusCode;
        return i3 == 0 ? (((i4 % 36) + ResponseStatus$$ExternalSyntheticBackport0.m(this.success)) / 104) >> this.message.hashCode() : (((i4 * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.success)) * 31) + this.message.hashCode();
    }

    public final boolean getSuccess() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.success;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getStatusCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.statusCode;
        int i6 = i3 + 41;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMessage() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.message;
            int i4 = 11 / 0;
        } else {
            str = this.message;
        }
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ResponseStatus)) {
            int i4 = FlutterError + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ResponseStatus responseStatus = (ResponseStatus) other;
        if (this.statusCode != responseStatus.statusCode) {
            return false;
        }
        if (this.success == responseStatus.success) {
            return Intrinsics.areEqual(this.message, responseStatus.message);
        }
        int i6 = IsEnabledMessageCompanion + 123;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ResponseStatus copy(int statusCode, boolean success, String message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        ResponseStatus responseStatus = new ResponseStatus(statusCode, success, message);
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return responseStatus;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.success;
        }
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.statusCode;
        if (i3 != 0) {
            int i5 = 76 / 0;
        }
        return i4;
    }

    public static /* synthetic */ ResponseStatus copy$default(ResponseStatus responseStatus, int i, boolean z, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = responseStatus.statusCode;
        }
        if ((i2 & 2) != 0) {
            z = responseStatus.success;
            int i4 = FlutterError + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i2 & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 81;
            int i7 = i6 % 128;
            FlutterError = i7;
            int i8 = i6 % 2;
            str = responseStatus.message;
            int i9 = i7 + 109;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        return responseStatus.copy(i, z, str);
    }
}
