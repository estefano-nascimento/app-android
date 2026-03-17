package br.com.xpinc.riskgenius.authorizefallback.data.cache;

import br.com.xpinc.mobile.commons.cache.ICache;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R@\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCacheImpl;", "Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "FlutterError", "", "", "", "()Ljava/util/Map;", "ColorUtilsCompanion", "(Ljava/util/Map;)V", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OfflineAuthorizeCacheImpl implements OfflineAuthorizeCache {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ICache FlutterError;

    public OfflineAuthorizeCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.FlutterError = iCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCacheImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.riskgenius.authorizefallback.data.cache.OfflineAuthorizeCache
    public final Map<String, Object> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Map<String, Object> map = (Map) this.FlutterError.ColorUtils("offlineAuthRequestEntry");
            int i3 = 9 / 0;
            if (map != null) {
                return map;
            }
        } else {
            Map<String, Object> map2 = (Map) this.FlutterError.ColorUtils("offlineAuthRequestEntry");
            if (map2 != null) {
                return map2;
            }
        }
        Map<String, Object> mapEmptyMap = MapsKt.emptyMap();
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mapEmptyMap;
    }

    @Override // br.com.xpinc.riskgenius.authorizefallback.data.cache.OfflineAuthorizeCache
    public final void ColorUtilsCompanion(Map<String, ? extends Object> map) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            this.FlutterError.ColorUtils("offlineAuthRequestEntry", map);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        this.FlutterError.ColorUtils("offlineAuthRequestEntry", map);
        int i3 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 57;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
