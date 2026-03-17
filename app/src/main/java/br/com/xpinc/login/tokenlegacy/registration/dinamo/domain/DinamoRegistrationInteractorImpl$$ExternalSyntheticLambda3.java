package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import com.google.android.material.internal.NavigationMenuPresenter;
import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DinamoRegistrationInteractorImpl$$ExternalSyntheticLambda3 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        Response response = (Response) obj;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = response;
            return (ApiResult) DinamoRegistrationInteractorImpl.ColorUtilsCompanion(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 2064047459, objArr, -2064047459, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        }
        objArr[0] = response;
        throw null;
    }
}
