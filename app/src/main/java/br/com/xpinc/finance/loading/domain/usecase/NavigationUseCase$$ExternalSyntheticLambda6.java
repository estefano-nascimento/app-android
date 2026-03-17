package br.com.xpinc.finance.loading.domain.usecase;

import android.os.Process;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class NavigationUseCase$$ExternalSyntheticLambda6 implements Function {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public static int FlutterError;
    public static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    public static int FlutterError() {
        int i = FlutterError;
        int i2 = i % 6799315;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        IsEnabledMessageCompanion = elapsedCpuTime;
        return elapsedCpuTime;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountDataResponse digitalAccountDataResponseColorUtils = NavigationUseCase.ColorUtils(this.IsEnabledMessage, obj);
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return digitalAccountDataResponseColorUtils;
    }

    public /* synthetic */ NavigationUseCase$$ExternalSyntheticLambda6(Function1 function1) {
        this.IsEnabledMessage = function1;
    }
}
