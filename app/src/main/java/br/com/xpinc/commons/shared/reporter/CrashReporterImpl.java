package br.com.xpinc.commons.shared.reporter;

import br.com.xpinc.commons.shared.util.NetInfo;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014"}, d2 = {"Lbr/com/xpinc/commons/shared/reporter/CrashReporterImpl;", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p0", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p1", "Lbr/com/xpinc/commons/shared/util/NetInfo;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/commons/shared/util/NetInfo;)V", "", "", "FlutterError", "(Ljava/lang/Throwable;)V", "", "ColorUtils", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/commons/shared/util/NetInfo;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CrashReporterImpl implements CrashReporter {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;
    private final NetInfo FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository ColorUtils;

    @Inject
    public CrashReporterImpl(IReporter iReporter, RemoteConfigRepository remoteConfigRepository, NetInfo netInfo) {
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(netInfo, "");
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtils = remoteConfigRepository;
        this.FlutterError = netInfo;
    }

    @Override // br.com.xpinc.commons.shared.reporter.CrashReporter
    public final void FlutterError(Throwable p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.FlutterError(p0);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.FlutterError(p0);
        int i3 = ToggleMessage + 45;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.commons.shared.reporter.CrashReporter
    public final void ColorUtils(Throwable p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p1;
        if (str != null) {
            int i2 = WakelockPlusApi + 51;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                StringsKt.isBlank(str);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!StringsKt.isBlank(str)) {
                int i3 = ToggleMessage + 35;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                this.IsEnabledMessageCompanion.FlutterError("stock_connection_server_name", p1);
                int i5 = ToggleMessage + 37;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        this.IsEnabledMessageCompanion.FlutterError("stock_connection_ip_address", this.FlutterError.IsEnabledMessage());
        this.IsEnabledMessageCompanion.FlutterError("stock_connection_type", this.ColorUtils.ColorUtilsCompanion().FlutterError());
        this.IsEnabledMessageCompanion.FlutterError("stock_connection_url_quote", this.ColorUtils.CoroutineDebuggingKt());
        this.IsEnabledMessageCompanion.FlutterError("stock_connection_url_trade", this.ColorUtils.ICustomTabsCallbackDefault());
        this.IsEnabledMessageCompanion.FlutterError(p0);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/shared/reporter/CrashReporterImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 95;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 68 / 0;
        }
    }
}
