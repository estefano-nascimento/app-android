package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import com.google.android.material.internal.NavigationMenuPresenter;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda4 implements Function {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        ApiResult apiResult;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            apiResult = (ApiResult) DinamoRegistrationInteractorImpl.ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -386445938, new Object[]{this.FlutterError, obj}, 386445944, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
            int i3 = 67 / 0;
        } else {
            apiResult = (ApiResult) DinamoRegistrationInteractorImpl.ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -386445938, new Object[]{this.FlutterError, obj}, 386445944, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        }
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return apiResult;
        }
        throw null;
    }
}
