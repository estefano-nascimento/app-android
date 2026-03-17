package androidx.compose.material3;

import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0012\u0010\r\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/SelectedRangeInfo;", "", "Landroidx/compose/ui/unit/IntOffset;", "p0", "p1", "", "p2", "p3", "<init>", "(JJZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "ColorUtilsCompanion", "Z", "FlutterError", "()Z", "IsEnabledMessage", "J", "IsEnabledMessageCompanion", "()J", "ColorUtils", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SelectedRangeInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;
    private final long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    private SelectedRangeInfo(long j, long j2, boolean z, boolean z2) {
        this.IsEnabledMessageCompanion = j;
        this.FlutterError = j2;
        this.IsEnabledMessage = z;
        this.ColorUtils = z2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/material3/SelectedRangeInfo$Companion;", "", "<init>", "()V", "Landroidx/compose/material3/CalendarMonth;", "p0", "Landroidx/compose/material3/CalendarDate;", "p1", "p2", "Landroidx/compose/material3/SelectedRangeInfo;", "IsEnabledMessage", "(Landroidx/compose/material3/CalendarMonth;Landroidx/compose/material3/CalendarDate;Landroidx/compose/material3/CalendarDate;)Landroidx/compose/material3/SelectedRangeInfo;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static SelectedRangeInfo IsEnabledMessage(CalendarMonth p0, CalendarDate p1, CalendarDate p2) {
            int flutterError;
            int flutterError2;
            if (p1.getColorUtilsCompanion() > p0.getIsEnabledMessage() || p2.getColorUtilsCompanion() < p0.getIsEnabledMessageCompanion()) {
                return null;
            }
            boolean z = p1.getColorUtilsCompanion() >= p0.getIsEnabledMessageCompanion();
            boolean z2 = p2.getColorUtilsCompanion() <= p0.getIsEnabledMessage();
            if (z) {
                flutterError = (p0.getFlutterError() + p1.getIsEnabledMessageCompanion()) - 1;
            } else {
                flutterError = p0.getFlutterError();
            }
            if (z2) {
                flutterError2 = (p0.getFlutterError() + p2.getIsEnabledMessageCompanion()) - 1;
            } else {
                flutterError2 = (p0.getFlutterError() + p0.getColorUtilsCompanion()) - 1;
            }
            return new SelectedRangeInfo(IntOffsetKt.ColorUtilsCompanion(flutterError % 7, flutterError / 7), IntOffsetKt.ColorUtilsCompanion(flutterError2 % 7, flutterError2 / 7), z, z2, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final boolean getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public /* synthetic */ SelectedRangeInfo(long j, long j2, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, z, z2);
    }
}
