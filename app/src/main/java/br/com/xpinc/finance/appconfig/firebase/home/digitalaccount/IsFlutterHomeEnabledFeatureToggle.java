package br.com.xpinc.finance.appconfig.firebase.home.digitalaccount;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IsFlutterHomeEnabledFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IIsFlutterHomeEnabledFeatureToggle;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "ColorUtils", "()Z", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IsFlutterHomeEnabledFeatureToggle implements IIsFlutterHomeEnabledFeatureToggle {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final RemoteConfig ColorUtilsCompanion;

    @Inject
    public IsFlutterHomeEnabledFeatureToggle(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.ColorUtilsCompanion = remoteConfig;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IsFlutterHomeEnabledFeatureToggle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066 A[PHI: r1 r4
      0x0066: PHI (r1v17 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig) = 
      (r1v4 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
      (r1v28 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
     binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r4v7 kotlin.reflect.KClass) = (r4v1 kotlin.reflect.KClass), (r4v14 kotlin.reflect.KClass) binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d A[PHI: r1
      0x003d: PHI (r1v5 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig) = 
      (r1v4 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
      (r1v28 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
     binds: [B:8:0x003b, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IIsFlutterHomeEnabledFeatureToggle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtils() {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IsFlutterHomeEnabledFeatureToggle.ColorUtils():boolean");
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 119;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
