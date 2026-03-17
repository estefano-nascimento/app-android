package br.com.xpinc.mobile.facialbiometrics.di;

import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0005\u001a\u00020\u00012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlin/Function1;", "Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocator;", "", "Lkotlin/ExtensionFunctionType;", "p0", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/mobile/facialbiometrics/di/FacialServiceLocator;", "T", "Lkotlin/Function0;", "Lkotlin/Lazy;", "ColorUtils", "(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FacialServiceLocatorExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final FacialServiceLocator IsEnabledMessage(Function1<? super FacialServiceLocator, Unit> function1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        FacialServiceLocator facialServiceLocator = new FacialServiceLocator();
        function1.invoke(facialServiceLocator);
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return facialServiceLocator;
    }

    public static final <T> Lazy<T> ColorUtils(Function0<? extends T> function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        FacialServiceLocatorFactory facialServiceLocatorFactory = new FacialServiceLocatorFactory(function0);
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return facialServiceLocatorFactory;
    }
}
