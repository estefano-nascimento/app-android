package br.com.xpinc.mobile.commons.rasp.domain;

import android.content.Context;
import br.com.xpinc.mobile.commons.rasp.data.RaspCache;
import br.com.xpinc.mobile.commons.rasp.domain.model.RaspDetectionReport;
import br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetectionImpl;", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetection;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;", "p1", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;)V", "Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;)Z", "IsEnabledMessage", "Landroid/content/Context;", "ColorUtils", "FlutterError", "Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RaspDetectionImpl implements RaspDetection {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RaspCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public RaspDetectionReport FlutterError;

    @Inject
    public RaspDetectionImpl(Context context, RaspCache raspCache) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(raspCache, "");
        this.ColorUtils = context;
        this.IsEnabledMessageCompanion = raspCache;
        this.FlutterError = new RaspDetectionReport(false, false, false, false, false, false, false, false, 255, null);
    }

    @Override // br.com.xpinc.mobile.commons.rasp.domain.RaspDetection
    public final boolean ColorUtilsCompanion(RaspDetectionReport p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.getRootedDevice();
        if (!Intrinsics.areEqual(p0, this.FlutterError)) {
            int i4 = Messages_gKt + 35;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            this.FlutterError = p0;
            RaspCache raspCache = this.IsEnabledMessageCompanion;
            raspCache.ColorUtils(p0.getEmulatedDevice());
            raspCache.ColorUtilsCompanion(p0.getHooked());
            raspCache.Messages_gKt(p0.getTampered());
            raspCache.WakelockPlusApi(p0.getVirtualEnvironment());
            raspCache.WakelockPlusApiCompanion(p0.getRootedDevice());
            raspCache.IsEnabledMessage(p0.getFileTampered());
            raspCache.FlutterError(p0.getDebuggedDevice());
            raspCache.IsEnabledMessageCompanion(p0.getCertificateTampered());
            if (!(!p0.getRootedDevice())) {
                int i6 = Messages_gKt + 105;
                ToggleMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    RaspBlockActivity.Companion companion = RaspBlockActivity.INSTANCE;
                    this.ColorUtils.startActivity(RaspBlockActivity.Companion.ColorUtilsCompanion(this.ColorUtils));
                    return false;
                }
                RaspBlockActivity.Companion companion2 = RaspBlockActivity.INSTANCE;
                this.ColorUtils.startActivity(RaspBlockActivity.Companion.ColorUtilsCompanion(this.ColorUtils));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/domain/RaspDetectionImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 67;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
