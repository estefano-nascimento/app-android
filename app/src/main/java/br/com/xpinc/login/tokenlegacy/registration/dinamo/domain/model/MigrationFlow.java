package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import br.com.xpinc.login.tokenlegacy.registration.model.SeedResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrationFlow;", "", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;", "migrationStep", "Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;", "seedResult", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;)V", "component1", "()Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;", "component2", "()Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;", "copy", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrationFlow;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;", "getMigrationStep", "Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;", "getSeedResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MigrationFlow {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final MigrateStatus migrationStep;
    private final SeedResult seedResult;

    public MigrationFlow(MigrateStatus migrateStatus, SeedResult seedResult) {
        Intrinsics.checkNotNullParameter(migrateStatus, "");
        this.migrationStep = migrateStatus;
        this.seedResult = seedResult;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MigrationFlow(MigrateStatus migrateStatus, SeedResult seedResult, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 65;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 11;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 % 2;
            } else {
                int i7 = 2 % 2;
            }
            seedResult = null;
        }
        this(migrateStatus, seedResult);
    }

    public final String toString() {
        int i = 2 % 2;
        MigrateStatus migrateStatus = this.migrationStep;
        SeedResult seedResult = this.seedResult;
        StringBuilder sb = new StringBuilder("MigrationFlow(migrationStep=");
        sb.append(migrateStatus);
        sb.append(", seedResult=");
        sb.append(seedResult);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.migrationStep.hashCode();
            throw null;
        }
        int iHashCode2 = this.migrationStep.hashCode();
        SeedResult seedResult = this.seedResult;
        if (seedResult == null) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 91;
            FlutterError = i4 % 128;
            iHashCode = i4 % 2 != 0 ? 1 : 0;
            int i5 = i3 + 23;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        } else {
            iHashCode = seedResult.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final SeedResult getSeedResult() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SeedResult seedResult = this.seedResult;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return seedResult;
    }

    public final MigrateStatus getMigrationStep() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        MigrateStatus migrateStatus = this.migrationStep;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return migrateStatus;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 15;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof MigrationFlow)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.migrationStep, ((MigrationFlow) other).migrationStep) || (!Intrinsics.areEqual(this.seedResult, r6.seedResult))) {
            return false;
        }
        int i4 = IsEnabledMessageCompanion + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final MigrationFlow copy(MigrateStatus migrationStep, SeedResult seedResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(migrationStep, "");
        MigrationFlow migrationFlow = new MigrationFlow(migrationStep, seedResult);
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return migrationFlow;
    }

    public final SeedResult component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        SeedResult seedResult = this.seedResult;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return seedResult;
    }

    public final MigrateStatus component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        MigrateStatus migrateStatus = this.migrationStep;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return migrateStatus;
    }

    public static /* synthetic */ MigrationFlow copy$default(MigrationFlow migrationFlow, MigrateStatus migrateStatus, SeedResult seedResult, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 63;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 5;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            migrateStatus = migrationFlow.migrationStep;
        }
        if ((i & 2) != 0) {
            seedResult = migrationFlow.seedResult;
        }
        return migrationFlow.copy(migrateStatus, seedResult);
    }
}
