package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model;

import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankLabel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "", "name", "Ljava/util/UUID;", MobileIdentitiesProvider.SharedStateKeys.Audience.UUID, "<init>", "(Ljava/lang/String;Ljava/util/UUID;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/UUID;", "copy", "(Ljava/lang/String;Ljava/util/UUID;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankLabel;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "Ljava/util/UUID;", "getUuid"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankLabel implements BankListable {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String name;
    private final UUID uuid;

    public BankLabel(String str, UUID uuid) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(uuid, "");
        this.name = str;
        this.uuid = uuid;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BankLabel(String str, UUID uuid, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? "Ordem alfabética" : str;
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            uuid = UUID.randomUUID();
            int i4 = FlutterError + 101;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
        }
        this(str, uuid);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        UUID uuid = this.uuid;
        StringBuilder sb = new StringBuilder("BankLabel(name=");
        sb.append(str);
        sb.append(", uuid=");
        sb.append(uuid);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.name.hashCode() * 31) + this.uuid.hashCode();
        int i4 = ColorUtilsCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable
    public final UUID getUuid() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        UUID uuid = this.uuid;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return uuid;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable
    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof BankLabel)) {
            int i4 = ColorUtilsCompanion + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        BankLabel bankLabel = (BankLabel) other;
        if (!Intrinsics.areEqual(this.name, bankLabel.name)) {
            int i6 = ColorUtilsCompanion + 63;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.uuid, bankLabel.uuid)) {
            return true;
        }
        int i8 = ColorUtilsCompanion + 87;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final BankLabel copy(String name, UUID uuid) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(uuid, "");
        BankLabel bankLabel = new BankLabel(name, uuid);
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bankLabel;
    }

    public final UUID component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UUID uuid = this.uuid;
        int i4 = i2 + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return uuid;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public static /* synthetic */ BankLabel copy$default(BankLabel bankLabel, String str, UUID uuid, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 7;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str = bankLabel.name;
                int i4 = 70 / 0;
            } else {
                str = bankLabel.name;
            }
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 63;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                UUID uuid2 = bankLabel.uuid;
                throw null;
            }
            uuid = bankLabel.uuid;
        }
        return bankLabel.copy(str, uuid);
    }

    public BankLabel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
