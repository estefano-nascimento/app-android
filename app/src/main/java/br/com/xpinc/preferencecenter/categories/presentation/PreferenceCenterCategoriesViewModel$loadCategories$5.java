package br.com.xpinc.preferencecenter.categories.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterCategoriesViewModel$loadCategories$5 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final void FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        PreferenceCenterCategoriesViewModel.IsEnabledMessage((PreferenceCenterCategoriesViewModel) this.receiver, th);
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    PreferenceCenterCategoriesViewModel$loadCategories$5(Object obj) {
        super(1, obj, PreferenceCenterCategoriesViewModel.class, "FlutterError", "FlutterError(Ljava/lang/Throwable;)V", 0);
    }
}
