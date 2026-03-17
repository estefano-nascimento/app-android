package br.com.xp.main.v2.main.data;

import br.com.xpinc.mobile.commons.monitor.log.logger.dynatrace.DynatraceLoggerImpl;
import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigCache;
import com.dynatrace.android.agent.DTXAction;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/main/v2/main/data/AppInitTrackerImpl;", "Lbr/com/xp/main/v2/main/data/AppInitTracker;", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/dynatrace/DynatraceLoggerImpl;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/monitor/log/logger/dynatrace/DynatraceLoggerImpl;Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigCache;)V", "", "IsEnabledMessage", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/dynatrace/DynatraceLoggerImpl;", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppInitTrackerImpl implements AppInitTracker {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RemoteConfigCache IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final DynatraceLoggerImpl ColorUtilsCompanion;

    @Inject
    public AppInitTrackerImpl(DynatraceLoggerImpl dynatraceLoggerImpl, RemoteConfigCache remoteConfigCache) {
        Intrinsics.checkNotNullParameter(dynatraceLoggerImpl, "");
        Intrinsics.checkNotNullParameter(remoteConfigCache, "");
        this.ColorUtilsCompanion = dynatraceLoggerImpl;
        this.IsEnabledMessage = remoteConfigCache;
    }

    @Override // br.com.xp.main.v2.main.data.AppInitTracker
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessage(AppInitTrackerKt.IsEnabledMessage(), new Function1() { // from class: br.com.xp.main.v2.main.data.AppInitTrackerImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM203$r8$lambda$F8sOr8GOSHb6YkUEBTXz2xUPFk = AppInitTrackerImpl.m203$r8$lambda$F8sOr8GOSHb6YkUEBTXz2xUPFk(this.ColorUtilsCompanion, (DTXAction) obj);
                int i5 = IsEnabledMessage + 27;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitM203$r8$lambda$F8sOr8GOSHb6YkUEBTXz2xUPFk;
            }
        });
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(AppInitTrackerImpl appInitTrackerImpl, DTXAction dTXAction) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appInitTrackerImpl, "");
        Intrinsics.checkNotNullParameter(dTXAction, "");
        dTXAction.reportValue("xconfig_init_duration", appInitTrackerImpl.IsEnabledMessage.IsEnabledMessage());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/main/v2/main/data/AppInitTrackerImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApi + 95;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 60 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-F8sOr8GOSHb6YkUEBTXz2xUPFk, reason: not valid java name */
    public static /* synthetic */ Unit m203$r8$lambda$F8sOr8GOSHb6YkUEBTXz2xUPFk(AppInitTrackerImpl appInitTrackerImpl, DTXAction dTXAction) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(appInitTrackerImpl, dTXAction);
        }
        FlutterError(appInitTrackerImpl, dTXAction);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
