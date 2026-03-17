package br.com.xpinc.finance.navigations.model.schedules;

import br.com.xpinc.finance.navigations.model.schedules.model.ScheduleInformation;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/schedules/ToScheduleDetailNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformation;", "scheduleInformation", "<init>", "(Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformation;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformation;", "copy", "(Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformation;)Lbr/com/xpinc/finance/navigations/model/schedules/ToScheduleDetailNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformation;", "getScheduleInformation", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToScheduleDetailNavDirection implements NavDirection {
    public static final String CONTRACT_REQUEST_IDENTIFIER = "request_scheduler_information";
    public static final String CONTRACT_RESULT_IDENTIFIER = "result_identifier";
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ScheduleInformation scheduleInformation;

    public ToScheduleDetailNavDirection(ScheduleInformation scheduleInformation) {
        Intrinsics.checkNotNullParameter(scheduleInformation, "");
        this.scheduleInformation = scheduleInformation;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/schedules/ToScheduleDetailNavDirection$Companion;", "", "<init>", "()V", "", "CONTRACT_RESULT_IDENTIFIER", "Ljava/lang/String;", "CONTRACT_REQUEST_IDENTIFIER"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        ScheduleInformation scheduleInformation = this.scheduleInformation;
        StringBuilder sb = new StringBuilder("ToScheduleDetailNavDirection(scheduleInformation=");
        sb.append(scheduleInformation);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ScheduleInformation scheduleInformation = this.scheduleInformation;
        if (i3 != 0) {
            return scheduleInformation.hashCode();
        }
        scheduleInformation.hashCode();
        throw null;
    }

    public final ScheduleInformation getScheduleInformation() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ScheduleInformation scheduleInformation = this.scheduleInformation;
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return scheduleInformation;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 77;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof ToScheduleDetailNavDirection)) {
            return false;
        }
        if (Intrinsics.areEqual(this.scheduleInformation, ((ToScheduleDetailNavDirection) other).scheduleInformation)) {
            return true;
        }
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 57;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final ToScheduleDetailNavDirection copy(ScheduleInformation scheduleInformation) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scheduleInformation, "");
        ToScheduleDetailNavDirection toScheduleDetailNavDirection = new ToScheduleDetailNavDirection(scheduleInformation);
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toScheduleDetailNavDirection;
    }

    public final ScheduleInformation component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        ScheduleInformation scheduleInformation = this.scheduleInformation;
        int i4 = i2 + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return scheduleInformation;
        }
        throw null;
    }

    public static /* synthetic */ ToScheduleDetailNavDirection copy$default(ToScheduleDetailNavDirection toScheduleDetailNavDirection, ScheduleInformation scheduleInformation, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 15;
        FlutterError = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
            scheduleInformation = toScheduleDetailNavDirection.scheduleInformation;
            int i6 = i3 + 125;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return toScheduleDetailNavDirection.copy(scheduleInformation);
    }

    static {
        int i = IsEnabledMessage + 65;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
