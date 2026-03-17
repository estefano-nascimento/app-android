package br.com.xpinc.finance.transference.commons.pattern.command;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountOperationTypeValidationCommand_Factory implements Factory<DigitalAccountOperationTypeValidationCommand> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final DigitalAccountOperationTypeValidationCommand_Factory FlutterError = new DigitalAccountOperationTypeValidationCommand_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountOperationTypeValidationCommand digitalAccountOperationTypeValidationCommandColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountOperationTypeValidationCommandColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 37;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static DigitalAccountOperationTypeValidationCommand ColorUtils() {
        int i = 2 % 2;
        DigitalAccountOperationTypeValidationCommand digitalAccountOperationTypeValidationCommand = new DigitalAccountOperationTypeValidationCommand();
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountOperationTypeValidationCommand;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountOperationTypeValidationCommand_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError;
        }
        throw null;
    }
}
