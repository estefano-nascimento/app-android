package br.com.xpinc.xp.local.auth.model;

import com.google.gson.annotations.SerializedName;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/xp/local/auth/model/IsRegisteredParameters;", "", "", Constants.KEY, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/xp/local/auth/model/IsRegisteredParameters;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "isEmpty", "()Z", "Ljava/lang/String;", "getKey"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IsRegisteredParameters {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @SerializedName(Constants.KEY)
    private final String key;

    public IsRegisteredParameters(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
    }

    public final boolean isEmpty() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this.key.length() != 0) {
            return false;
        }
        int i4 = FlutterError + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        StringBuilder sb = new StringBuilder("IsRegisteredParameters(key=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = this.key.hashCode();
            int i3 = 36 / 0;
        } else {
            iHashCode = this.key.hashCode();
        }
        int i4 = IsEnabledMessage + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.key;
        int i4 = i2 + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof IsRegisteredParameters)) {
            int i2 = FlutterError + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.key, ((IsRegisteredParameters) other).key))) {
            return true;
        }
        int i4 = FlutterError + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final IsRegisteredParameters copy(String key) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        IsRegisteredParameters isRegisteredParameters = new IsRegisteredParameters(key);
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return isRegisteredParameters;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 69;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ IsRegisteredParameters copy$default(IsRegisteredParameters isRegisteredParameters, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 73;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 107;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = isRegisteredParameters.key;
        }
        return isRegisteredParameters.copy(str);
    }
}
