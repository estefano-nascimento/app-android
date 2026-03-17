package br.com.xpinc.mobile.commons.security.screencaching.domain;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfigImpl;", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "", "p1", "Lkotlin/Function0;", "", "p2", "p3", "ColorUtils", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SecurityScreenCachingConfigImpl implements SecurityScreenCachingConfig {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;
    private final RemoteConfig ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> IsEnabledMessage = CollectionsKt.listOf("BrokerageNotesPreviewActivity");

    @Inject
    public SecurityScreenCachingConfigImpl(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.ColorUtils = remoteConfig;
    }

    @Override // br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig
    public final void ColorUtils(String p0, boolean p1, Function0<Unit> p2, Function0<Unit> p3) {
        Object objFromJson;
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        RemoteConfig remoteConfig = this.ColorUtils;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        Object obj = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_security_screen_caching_enabled"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("is_security_screen_caching_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("is_security_screen_caching_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                int i4 = FlutterError + 99;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                remoteConfig.IsEnabledMessageCompanion().getString("is_security_screen_caching_enabled");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("is_security_screen_caching_enabled");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            }
            objFromJson = null;
        }
        if (Intrinsics.areEqual(objFromJson, Boolean.TRUE)) {
            int i6 = FlutterError;
            int i7 = i6 + 35;
            Messages_gKt = i7 % 128;
            if (i7 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            if (!p1) {
                p2.invoke();
                return;
            }
            int i8 = i6 + 41;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
            if (!IsEnabledMessage.contains(p0)) {
                int i10 = Messages_gKt + 51;
                FlutterError = i10 % 128;
                if (i10 % 2 == 0) {
                    p3.invoke();
                } else {
                    p3.invoke();
                    int i11 = 36 / 0;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfigImpl$Companion;", "", "<init>", "()V", "", "", "IsEnabledMessage", "Ljava/util/List;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
