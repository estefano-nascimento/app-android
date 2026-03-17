package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.mapper;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class InputValueMapper_Factory implements Factory<InputValueMapper> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<String> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InputValueMapper inputValueMapperFlutterError = FlutterError();
        int i4 = FlutterError + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return inputValueMapperFlutterError;
        }
        throw null;
    }

    private InputValueMapper_Factory(Provider<String> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private InputValueMapper FlutterError() {
        int i = 2 % 2;
        InputValueMapper inputValueMapper = new InputValueMapper(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 84 / 0;
        }
        return inputValueMapper;
    }

    public static InputValueMapper_Factory FlutterError(Provider<String> provider) {
        int i = 2 % 2;
        InputValueMapper_Factory inputValueMapper_Factory = new InputValueMapper_Factory(provider);
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return inputValueMapper_Factory;
        }
        throw null;
    }
}
