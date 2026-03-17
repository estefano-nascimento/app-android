package br.com.xpinc.mobile.facialbiometrics.shared.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/extensions/FacialBiometricEventParam;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricEventParam {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public int IsEnabledMessage;
    public String IsEnabledMessageCompanion;

    private FacialBiometricEventParam(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FacialBiometricEventParam(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            int i3 = FlutterError + 65;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 117;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 / 5;
            } else {
                int i8 = 2 % 2;
            }
            str = "";
        }
        this(str, (i2 & 2) != 0 ? 2 : i);
    }

    public FacialBiometricEventParam() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }
}
