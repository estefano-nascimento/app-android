package br.com.xpinc.preferencecenter.categories.presentation;

import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO;
import com.google.android.gms.measurement.internal.zzga;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterCategoriesViewModel$loadCategories$4 extends FunctionReferenceImpl implements Function1<PreferenceCenterCategoriesVO, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessage(PreferenceCenterCategoriesVO preferenceCenterCategoriesVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterCategoriesVO, "");
            Object[] objArr = {(PreferenceCenterCategoriesViewModel) this.receiver, preferenceCenterCategoriesVO};
            PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 419862504, objArr, zzga.ColorUtils(), -419862496, zzga.ColorUtils());
            int i3 = 97 / 0;
        } else {
            Intrinsics.checkNotNullParameter(preferenceCenterCategoriesVO, "");
            Object[] objArr2 = {(PreferenceCenterCategoriesViewModel) this.receiver, preferenceCenterCategoriesVO};
            PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 419862504, objArr2, zzga.ColorUtils(), -419862496, zzga.ColorUtils());
        }
        int i4 = FlutterError + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PreferenceCenterCategoriesVO preferenceCenterCategoriesVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(preferenceCenterCategoriesVO);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        throw null;
    }

    PreferenceCenterCategoriesViewModel$loadCategories$4(Object obj) {
        super(1, obj, PreferenceCenterCategoriesViewModel.class, "onLoadSuccess", "onLoadSuccess(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;)V", 0);
    }
}
