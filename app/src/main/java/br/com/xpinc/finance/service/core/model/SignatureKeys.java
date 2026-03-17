package br.com.xpinc.finance.service.core.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/SignatureKeys;", "", "", "", "signatureKeys", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/finance/service/core/model/SignatureKeys;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getSignatureKeys"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SignatureKeys {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final List<String> signatureKeys;

    public SignatureKeys(@Json(name = "SignatureKeys") List<String> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.signatureKeys = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.signatureKeys;
        StringBuilder sb = new StringBuilder("SignatureKeys(signatureKeys=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 65;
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
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = this.signatureKeys.hashCode();
            int i3 = 16 / 0;
        } else {
            iHashCode = this.signatureKeys.hashCode();
        }
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final List<String> getSignatureKeys() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.signatureKeys;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignatureKeys)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.signatureKeys, ((SignatureKeys) other).signatureKeys)) {
            int i3 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i3 % 128;
            return i3 % 2 == 0;
        }
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
        return true;
    }

    public final SignatureKeys copy(@Json(name = "SignatureKeys") List<String> signatureKeys) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signatureKeys, "");
        SignatureKeys signatureKeys2 = new SignatureKeys(signatureKeys);
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return signatureKeys2;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.signatureKeys;
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SignatureKeys copy$default(SignatureKeys signatureKeys, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            list = signatureKeys.signatureKeys;
        }
        SignatureKeys signatureKeysCopy = signatureKeys.copy(list);
        int i5 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return signatureKeysCopy;
    }
}
