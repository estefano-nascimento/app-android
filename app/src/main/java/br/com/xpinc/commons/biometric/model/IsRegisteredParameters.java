package br.com.xpinc.commons.biometric.model;

import com.squareup.moshi.Json;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/commons/biometric/model/IsRegisteredParameters;", "", "", Constants.KEY, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/commons/biometric/model/IsRegisteredParameters;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getKey", "isEmpty", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IsRegisteredParameters {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String key;

    public IsRegisteredParameters(@Json(name = Constants.KEY) String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
    }

    public final boolean isEmpty() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.key.length();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.key.length() != 0) {
            return false;
        }
        int i3 = IsEnabledMessageCompanion + 57;
        FlutterError = i3 % 128;
        return i3 % 2 == 0;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        StringBuilder sb = new StringBuilder("IsRegisteredParameters(key=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.key.hashCode();
        int i4 = IsEnabledMessageCompanion + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 101;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (other instanceof IsRegisteredParameters) {
            if (Intrinsics.areEqual(this.key, ((IsRegisteredParameters) other).key)) {
                return true;
            }
            int i7 = IsEnabledMessageCompanion + 5;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = i3 + 45;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final IsRegisteredParameters copy(@Json(name = Constants.KEY) String key) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        IsRegisteredParameters isRegisteredParameters = new IsRegisteredParameters(key);
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 70 / 0;
        }
        return isRegisteredParameters;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ IsRegisteredParameters copy$default(IsRegisteredParameters isRegisteredParameters, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 29;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 87;
            int i6 = i5 % 128;
            IsEnabledMessageCompanion = i6;
            int i7 = i5 % 2;
            String str2 = isRegisteredParameters.key;
            int i8 = i6 + 123;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str = str2;
        }
        return isRegisteredParameters.copy(str);
    }
}
