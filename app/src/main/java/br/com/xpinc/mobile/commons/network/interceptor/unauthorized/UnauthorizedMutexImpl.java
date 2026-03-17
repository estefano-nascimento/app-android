package br.com.xpinc.mobile.commons.network.interceptor.unauthorized;

import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutexImpl;", "Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "<init>", "()V", "", "ColorUtils", "FlutterError", "", "ColorUtilsCompanion", "()Z", "Z", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnauthorizedMutexImpl implements UnauthorizedMutex {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    @Inject
    public UnauthorizedMutexImpl() {
    }

    @Override // br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = false;
    }

    @Override // br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion = false;
        } else {
            this.IsEnabledMessageCompanion = true;
        }
        int i4 = i3 + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex
    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.IsEnabledMessageCompanion;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return z;
    }
}
