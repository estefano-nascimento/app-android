package br.com.xpinc.xp.local.auth.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/xp/local/auth/model/TypeResult;", "", "", "type", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/xp/local/auth/model/TypeResult;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TypeResult {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @SerializedName("type")
    private final String type;

    public TypeResult(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.type = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        StringBuilder sb = new StringBuilder("TypeResult(type=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.type.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.type.hashCode();
        int i3 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.type;
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeResult)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.type, ((TypeResult) other).type))) {
            int i4 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TypeResult copy(String type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        TypeResult typeResult = new TypeResult(type);
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return typeResult;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TypeResult copy$default(TypeResult typeResult, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 7;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = typeResult.type;
        }
        return typeResult.copy(str);
    }
}
