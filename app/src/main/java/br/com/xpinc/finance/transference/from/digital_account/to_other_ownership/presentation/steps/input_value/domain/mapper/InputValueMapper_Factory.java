package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class InputValueMapper_Factory implements Factory<InputValueMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static final InputValueMapper_Factory IsEnabledMessage = new InputValueMapper_Factory();
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InputValueMapper inputValueMapperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return inputValueMapperColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 43;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static InputValueMapper ColorUtilsCompanion() {
        int i = 2 % 2;
        InputValueMapper inputValueMapper = new InputValueMapper();
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return inputValueMapper;
    }

    public static InputValueMapper_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        InputValueMapper_Factory inputValueMapper_Factory = IsEnabledMessage;
        int i5 = i3 + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return inputValueMapper_Factory;
    }
}
