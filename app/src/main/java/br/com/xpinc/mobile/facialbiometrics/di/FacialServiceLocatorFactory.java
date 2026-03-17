package br.com.xpinc.mobile.facialbiometrics.di;

import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00028\u00008WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocatorFactory;", "T", "Lkotlin/Lazy;", "Lkotlin/Function0;", "p0", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "isInitialized", "()Z", "FlutterError", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessage", "getValue", "()Ljava/lang/Object;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialServiceLocatorFactory<T> implements Lazy<T> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function0<T> IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public FacialServiceLocatorFactory(Function0<? extends T> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.IsEnabledMessage = function0;
    }

    @Override // kotlin.Lazy
    public final T getValue() {
        T tInvoke;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            tInvoke = this.IsEnabledMessage.invoke();
            int i3 = 67 / 0;
        } else {
            tInvoke = this.IsEnabledMessage.invoke();
        }
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return tInvoke;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return false;
    }
}
