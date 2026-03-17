package br.com.xpinc.xmd.domain.core.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lbr/com/xpinc/xmd/domain/core/model/CollectModel;", "", "", "iv", "Ljava/lang/String;", "getIv", "()Ljava/lang/String;", "data", "getData", "alg", "getAlg", "xmd_release"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CollectModel {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @SerializedName("alg")
    private final String alg;

    @SerializedName("data")
    private final String data;

    @SerializedName("iv")
    private final String iv;

    public final String toString() {
        int i = 2 % 2;
        String str = this.iv;
        String str2 = this.data;
        String str3 = this.alg;
        StringBuilder sb = new StringBuilder("CollectModel(iv=");
        sb.append(str);
        sb.append(", data=");
        sb.append(str2);
        sb.append(", alg=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.iv;
        if (str == null) {
            int i5 = i3 + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return this.alg.hashCode() + ((this.data.hashCode() + (iHashCode * 31)) * 31);
    }

    public final boolean equals(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == obj) {
            int i5 = i2 + 49;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(obj instanceof CollectModel)) {
            int i6 = i2 + 57;
            int i7 = i6 % 128;
            IsEnabledMessage = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 37;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        CollectModel collectModel = (CollectModel) obj;
        if (!Intrinsics.areEqual(this.iv, collectModel.iv) || !Intrinsics.areEqual(this.data, collectModel.data)) {
            return false;
        }
        if (Intrinsics.areEqual(this.alg, collectModel.alg)) {
            return true;
        }
        int i11 = IsEnabledMessage + 69;
        ColorUtils = i11 % 128;
        return i11 % 2 == 0;
    }

    public CollectModel(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.iv = str;
        this.data = str2;
        this.alg = str3;
    }
}
