package br.com.xpinc.pix.withdraw.search.domain.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\u000b\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawStateVO;", "", "", "state", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getState", "getName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawStateVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String name;
    private final String state;

    public PixWithdrawStateVO(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.state = str;
        this.name = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getState() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.state;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return str;
    }
}
