package br.com.xpinc.xmd.common.crypto.model;

import com.appsamurai.storyly.util.ui.blur.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006"}, d2 = {"Lbr/com/xpinc/xmd/common/crypto/model/CipherModel;", "", "", "iv", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "output", c.c, "alg", "a"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CipherModel {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String alg;
    private final String iv;
    private final String output;

    public final String toString() {
        int i = 2 % 2;
        String str = this.iv;
        String str2 = this.output;
        String str3 = this.alg;
        StringBuilder sb = new StringBuilder("CipherModel(iv=");
        sb.append(str);
        sb.append(", output=");
        sb.append(str2);
        sb.append(", alg=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.iv.hashCode();
        int iHashCode2 = this.alg.hashCode() + ((this.output.hashCode() + (iHashCode * 31)) * 31);
        int i4 = FlutterError + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode2;
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CipherModel)) {
            int i2 = FlutterError + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        CipherModel cipherModel = (CipherModel) obj;
        if (!Intrinsics.areEqual(this.iv, cipherModel.iv)) {
            int i4 = ColorUtilsCompanion + 103;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.output, cipherModel.output)) {
            return Intrinsics.areEqual(this.alg, cipherModel.alg);
        }
        int i5 = FlutterError + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final String c() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.output;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 28 / 0;
        }
        return str;
    }

    public final String b() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.iv;
        int i4 = i3 + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String a() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.alg;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
        return str;
    }

    public CipherModel(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.iv = str;
        this.output = str2;
        this.alg = str3;
    }
}
