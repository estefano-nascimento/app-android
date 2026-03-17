package br.com.xpinc.preferencecenter.core.data;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepositoryImpl;", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepository;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "", "IsEnabledMessage", "()I", "ColorUtils", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterRemoteConfigRepositoryImpl implements PreferenceCenterRemoteConfigRepository {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessageCompanion;

    @Inject
    public PreferenceCenterRemoteConfigRepositoryImpl(FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.IsEnabledMessageCompanion = firebaseRemoteConfig;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.preferencecenter.core.data.PreferenceCenterRemoteConfigRepository
    public final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (int) this.IsEnabledMessageCompanion.getLong("preference_center_exhibition_type");
        }
        int i3 = 55 / 0;
        return (int) this.IsEnabledMessageCompanion.getLong("preference_center_exhibition_type");
    }

    static {
        int i = ColorUtilsCompanion + 119;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
