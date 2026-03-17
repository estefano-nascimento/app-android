package br.com.xpinc.finance.financecomponents.extensions.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/extensions/model/DisconnectConstraintCommand;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/ConstraintCommand;", "", "id", "side", "<init>", "(II)V", "component1", "()I", "component2", "copy", "(II)Lbr/com/xpinc/finance/financecomponents/extensions/model/DisconnectConstraintCommand;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getId", "getSide"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DisconnectConstraintCommand implements ConstraintCommand {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final int id;
    private final int side;

    public DisconnectConstraintCommand(int i, int i2) {
        this.id = i;
        this.side = i2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        int i3 = this.side;
        StringBuilder sb = new StringBuilder("DisconnectConstraintCommand(id=");
        sb.append(i2);
        sb.append(", side=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = FlutterError + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = (this.id * 31) + this.side;
        int i6 = i3 + 11;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getSide() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.side;
        int i6 = i2 + 3;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 117;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 63 / 0;
        }
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 57;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof DisconnectConstraintCommand)) {
            int i8 = i4 + 27;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        DisconnectConstraintCommand disconnectConstraintCommand = (DisconnectConstraintCommand) other;
        Object obj = null;
        if (this.id != disconnectConstraintCommand.id) {
            int i10 = i4 + 41;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (this.side == disconnectConstraintCommand.side) {
            return true;
        }
        int i11 = i2 + 89;
        ColorUtilsCompanion = i11 % 128;
        if (i11 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final DisconnectConstraintCommand copy(int id, int side) {
        int i = 2 % 2;
        DisconnectConstraintCommand disconnectConstraintCommand = new DisconnectConstraintCommand(id, side);
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return disconnectConstraintCommand;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.side;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        throw null;
    }

    public static /* synthetic */ DisconnectConstraintCommand copy$default(DisconnectConstraintCommand disconnectConstraintCommand, int i, int i2, int i3, Object obj) {
        int i4 = 2 % 2;
        if ((i3 & 1) != 0) {
            int i5 = ColorUtilsCompanion + 79;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i = disconnectConstraintCommand.id;
        }
        if ((i3 & 2) != 0) {
            int i7 = ColorUtilsCompanion + 3;
            int i8 = i7 % 128;
            FlutterError = i8;
            int i9 = i7 % 2;
            i2 = disconnectConstraintCommand.side;
            int i10 = i8 + 15;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
        }
        return disconnectConstraintCommand.copy(i, i2);
    }
}
