package br.com.xpinc.commons.shared.viewmodel;

import androidx.view.Observer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/commons/shared/viewmodel/SafeObserver;", "T", "Landroidx/lifecycle/Observer;", "Lkotlin/Function1;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onChanged", "(Ljava/lang/Object;)V", "FlutterError", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SafeObserver<T> implements Observer<T> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<T, Unit> IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public SafeObserver(Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }

    @Override // androidx.view.Observer
    public final void onChanged(T p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            int i4 = i2 + 113;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                this.IsEnabledMessageCompanion.invoke(p0);
                throw null;
            }
            this.IsEnabledMessageCompanion.invoke(p0);
            int i5 = ColorUtilsCompanion + 37;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }
}
