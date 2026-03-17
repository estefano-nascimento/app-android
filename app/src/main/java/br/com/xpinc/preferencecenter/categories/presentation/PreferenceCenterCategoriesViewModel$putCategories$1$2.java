package br.com.xpinc.preferencecenter.categories.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterCategoriesViewModel$putCategories$1$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public final void ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        PreferenceCenterCategoriesViewModel.ColorUtilsCompanion((PreferenceCenterCategoriesViewModel) this.receiver, th);
        int i4 = IsEnabledMessage + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(th);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return unit;
    }

    PreferenceCenterCategoriesViewModel$putCategories$1$2(Object obj) {
        super(1, obj, PreferenceCenterCategoriesViewModel.class, "IsEnabledMessage", "IsEnabledMessage(Ljava/lang/Throwable;)V", 0);
    }
}
