package br.com.xp.shared.repositories.auth.data;

import io.reactivex.functions.Function;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class LoginAuthRepositoryImpl$$ExternalSyntheticLambda3 implements Function {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Result resultM420$r8$lambda$92OWMXvOEVyWXa3j6ApE0i8yAo = LoginAuthRepositoryImpl.m420$r8$lambda$92OWMXvOEVyWXa3j6ApE0i8yAo(this.IsEnabledMessageCompanion, obj);
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return resultM420$r8$lambda$92OWMXvOEVyWXa3j6ApE0i8yAo;
    }
}
