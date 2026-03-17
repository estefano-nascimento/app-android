package br.com.xpinc.finance.transference.commons.pattern.command.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/command/model/OperationTypeValidationCommandException;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OperationTypeValidationCommandException extends Throwable {
    private static int ColorUtils = 0;
    public static final OperationTypeValidationCommandException INSTANCE = new OperationTypeValidationCommandException();
    private static int IsEnabledMessage = 1;

    private OperationTypeValidationCommandException() {
        super("This kind of Command is not allowed here! We should check it");
    }

    static {
        int i = IsEnabledMessage + 119;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
