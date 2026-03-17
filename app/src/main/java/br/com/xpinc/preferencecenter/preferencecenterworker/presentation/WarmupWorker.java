package br.com.xpinc.preferencecenter.preferencecenterworker.presentation;

import br.com.xpinc.mobile.commons.activitylifecycle.ActivityLifecycleListener;
import br.com.xpinc.preferencecenter.preferencecenterworker.data.WarmupRepository;
import io.reactivex.Scheduler;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/preferencecenter/preferencecenterworker/presentation/WarmupWorker;", "Lbr/com/xpinc/mobile/commons/activitylifecycle/ActivityLifecycleListener;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupRepository;", "p2", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupRepository;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupRepository;", "", "Z", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WarmupWorker implements ActivityLifecycleListener {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final WarmupRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> ColorUtils = CollectionsKt.listOf((Object[]) new String[]{"br.com.xp.main.v2.main.presentation.MainActivity", "app.sample.DashboardActivity"});

    @Inject
    public WarmupWorker(@Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2, WarmupRepository warmupRepository) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(warmupRepository, "");
        this.FlutterError = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.IsEnabledMessageCompanion = warmupRepository;
    }

    @Override // br.com.xpinc.mobile.commons.activitylifecycle.ActivityLifecycleListener
    public final void ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityLifecycleListener.DefaultImpls.FlutterError(str);
        int i4 = ToggleMessageCompanion + 47;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.activitylifecycle.ActivityLifecycleListener
    public final void FlutterError(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityLifecycleListener.DefaultImpls.IsEnabledMessageCompanion(str);
        int i4 = ToggleMessageCompanion + 125;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.activitylifecycle.ActivityLifecycleListener
    public final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityLifecycleListener.DefaultImpls.ColorUtilsCompanion(str);
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        int i5 = ToggleMessageCompanion + 113;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.activitylifecycle.ActivityLifecycleListener
    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityLifecycleListener.DefaultImpls.IsEnabledMessage(str);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 63;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.activitylifecycle.ActivityLifecycleListener
    public final void Messages_gKt(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityLifecycleListener.DefaultImpls.ToggleMessageCompanion(str);
        int i4 = ToggleMessageCompanion + 83;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.activitylifecycle.ActivityLifecycleListener
    public final void WakelockPlusApiCompanion(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityLifecycleListener.DefaultImpls.ColorUtils(str);
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.activitylifecycle.ActivityLifecycleListener
    public final void ColorUtilsCompanion(String p0) {
        WarmupRepository warmupRepository;
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.ColorUtils && ColorUtils.contains(p0)) {
            int i4 = ToggleMessage + 15;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                this.ColorUtils = false;
                warmupRepository = this.IsEnabledMessageCompanion;
            } else {
                this.ColorUtils = true;
                warmupRepository = this.IsEnabledMessageCompanion;
            }
            warmupRepository.FlutterError().observeOn(this.ColorUtilsCompanion).subscribeOn(this.FlutterError).onErrorComplete().subscribe();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/preferencecenter/preferencecenterworker/presentation/WarmupWorker$Companion;", "", "<init>", "()V", "", "", "ColorUtils", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 75;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            int i2 = 47 / 0;
        }
    }
}
