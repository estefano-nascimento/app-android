package br.com.xpinc.mobile.transactionauth.core.extesions;

import androidx.view.Observer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/core/extesions/SafeObserver;", "T", "Landroidx/lifecycle/Observer;", "p0", "", "onChanged", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SafeObserver<T> implements Observer<T> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<T, Unit> ColorUtils;

    @Override // androidx.view.Observer
    public final void onChanged(T p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.invoke(p0);
            int i3 = 30 / 0;
        } else {
            this.ColorUtils.invoke(p0);
        }
        int i4 = ColorUtils + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
