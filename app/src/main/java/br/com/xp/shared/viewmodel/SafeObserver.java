package br.com.xp.shared.viewmodel;

import androidx.view.Observer;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/shared/viewmodel/SafeObserver;", "T", "Landroidx/lifecycle/Observer;", "Lkotlin/Function1;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onChanged", "(Ljava/lang/Object;)V", "ColorUtils", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SafeObserver<T> implements Observer<T> {
    public static int ColorUtilsCompanion = 0;
    public static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Function1<T, Unit> ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    public SafeObserver(Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
    }

    @Override // androidx.view.Observer
    public final void onChanged(T p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.invoke(p0);
        int i4 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static int ColorUtils() {
        int i = ColorUtilsCompanion;
        int i2 = i % 5467079;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iNextInt = new Random().nextInt();
        FlutterError = iNextInt;
        return iNextInt;
    }
}
