package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import com.google.android.material.internal.NavigationMenuPresenter;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda2 implements Function {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            obj2.hashCode();
            throw null;
        }
        ApiResult apiResult = (ApiResult) DinamoRegistrationInteractorImpl.ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -524098146, new Object[]{this.IsEnabledMessageCompanion, obj}, 524098147, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        int i3 = IsEnabledMessage + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return apiResult;
        }
        obj2.hashCode();
        throw null;
    }
}
