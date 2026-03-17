package br.com.xpinc.commons.biometric.model;

import com.squareup.moshi.Json;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\t\u001a\u00020\u00002\u0014\b\u0003\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0011\u0010\u0016\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/commons/biometric/model/RegisterParameters;", "", "", "", "register", "<init>", "(Ljava/util/Map;)V", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)Lbr/com/xpinc/commons/biometric/model/RegisterParameters;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/Map;", "getRegister", "isEmpty", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RegisterParameters {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Map<String, String> register;

    public RegisterParameters(@Json(name = "register") Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.register = map;
    }

    public final boolean isEmpty() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.register.isEmpty();
        }
        int i3 = 29 / 0;
        return this.register.isEmpty();
    }

    public final String toString() {
        int i = 2 % 2;
        Map<String, String> map = this.register;
        StringBuilder sb = new StringBuilder("RegisterParameters(register=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.register.hashCode();
        int i4 = ColorUtilsCompanion + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final Map<String, String> getRegister() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Map<String, String> map = this.register;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterParameters)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.register, ((RegisterParameters) other).register)) {
            int i2 = FlutterError + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ColorUtilsCompanion + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final RegisterParameters copy(@Json(name = "register") Map<String, String> register) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(register, "");
        RegisterParameters registerParameters = new RegisterParameters(register);
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 81 / 0;
        }
        return registerParameters;
    }

    public final Map<String, String> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.register;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegisterParameters copy$default(RegisterParameters registerParameters, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 27;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            map = registerParameters.register;
        }
        RegisterParameters registerParametersCopy = registerParameters.copy(map);
        int i8 = FlutterError + 9;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return registerParametersCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
