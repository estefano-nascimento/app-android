package br.com.xpinc.xmd.domain.usecase.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import x.w4;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006\"\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lbr/com/xpinc/xmd/domain/usecase/model/ExternalEncryptDataOutput;", "Lx/w4;", "", "iv", "Ljava/lang/String;", "getIv", "()Ljava/lang/String;", "data", "getData", "setData", "(Ljava/lang/String;)V", "alg", "getAlg", "xmd_release"}, k = 1, mv = {1, 7, 1})
public final /* data */ class ExternalEncryptDataOutput extends w4 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String alg;
    private String data;
    private final String iv;

    public final String toString() {
        int i = 2 % 2;
        String str = this.iv;
        String str2 = this.data;
        String str3 = this.alg;
        StringBuilder sb = new StringBuilder("ExternalEncryptDataOutput(iv=");
        sb.append(str);
        sb.append(", data=");
        sb.append(str2);
        sb.append(", alg=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 61 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int iHashCode2 = this.iv.hashCode();
            iHashCode = this.alg.hashCode() << ((this.data.hashCode() / (iHashCode2 >> 13)) * 70);
        } else {
            int iHashCode3 = this.iv.hashCode();
            iHashCode = this.alg.hashCode() + ((this.data.hashCode() + (iHashCode3 * 31)) * 31);
        }
        int i3 = FlutterError + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        if (this == obj) {
            int i2 = ColorUtils + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(obj instanceof ExternalEncryptDataOutput)) {
            int i4 = FlutterError + 45;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ExternalEncryptDataOutput externalEncryptDataOutput = (ExternalEncryptDataOutput) obj;
        if (!Intrinsics.areEqual(this.iv, externalEncryptDataOutput.iv)) {
            int i6 = FlutterError + 3;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.data, externalEncryptDataOutput.data)) {
            int i8 = FlutterError + 61;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.alg, externalEncryptDataOutput.alg)) {
            return true;
        }
        int i10 = FlutterError + 33;
        int i11 = i10 % 128;
        ColorUtils = i11;
        int i12 = i10 % 2;
        int i13 = i11 + 7;
        FlutterError = i13 % 128;
        if (i13 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public ExternalEncryptDataOutput(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.iv = str;
        this.data = str2;
        this.alg = str3;
    }
}
