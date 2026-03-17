package br.com.xpinc.xp.local.auth.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\t\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/xp/local/auth/model/RegisterParameters;", "", "", "", "register", "<init>", "(Ljava/util/Map;)V", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)Lbr/com/xpinc/xp/local/auth/model/RegisterParameters;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "isEmpty", "()Z", "Ljava/util/Map;", "getRegister"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RegisterParameters {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @SerializedName("register")
    private final Map<String, String> register;

    public RegisterParameters(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.register = map;
    }

    public final boolean isEmpty() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEmpty = this.register.isEmpty();
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsEmpty;
    }

    public final String toString() {
        int i = 2 % 2;
        Map<String, String> map = this.register;
        StringBuilder sb = new StringBuilder("RegisterParameters(register=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.register.hashCode();
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final Map<String, String> getRegister() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Map<String, String> map = this.register;
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        return map;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterParameters)) {
            return false;
        }
        if (Intrinsics.areEqual(this.register, ((RegisterParameters) other).register)) {
            return true;
        }
        int i3 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final RegisterParameters copy(Map<String, String> register) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(register, "");
        RegisterParameters registerParameters = new RegisterParameters(register);
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return registerParameters;
    }

    public final Map<String, String> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Map<String, String> map = this.register;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegisterParameters copy$default(RegisterParameters registerParameters, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 121;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 23;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            map = registerParameters.register;
        }
        return registerParameters.copy(map);
    }
}
