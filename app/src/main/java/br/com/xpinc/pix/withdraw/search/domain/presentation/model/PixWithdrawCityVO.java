package br.com.xpinc.pix.withdraw.search.domain.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\t"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawCityVO;", "", "", "id", "", "name", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "I", "getId", "()I", "Ljava/lang/String;", "getName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawCityVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final int id;
    private final String name;

    public PixWithdrawCityVO(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = i;
        this.name = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
