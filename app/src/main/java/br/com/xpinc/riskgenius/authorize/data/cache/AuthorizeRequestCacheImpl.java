package br.com.xpinc.riskgenius.authorize.data.cache;

import br.com.xpinc.mobile.commons.cache.ICache;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR@\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00118W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0012\"\u0004\b\t\u0010\u0013R$\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00118W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u000f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCacheImpl;", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "IsEnabledMessage", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "", "", "", "()Ljava/util/Map;", "ColorUtils", "(Ljava/util/Map;)V", "", "()Z", "(Z)V", "ColorUtilsCompanion", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthorizeRequestCacheImpl implements AuthorizeRequestCache {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ICache IsEnabledMessageCompanion;

    public AuthorizeRequestCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.IsEnabledMessageCompanion = iCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCacheImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache
    public final Map<String, Object> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Map<String, Object> map = (Map) this.IsEnabledMessageCompanion.ColorUtils("authRequestEntry");
        if (map != null) {
            return map;
        }
        Map<String, Object> mapEmptyMap = MapsKt.emptyMap();
        int i3 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return mapEmptyMap;
    }

    @Override // br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache
    public final void ColorUtils(Map<String, ? extends Object> map) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        this.IsEnabledMessageCompanion.ColorUtils("authRequestEntry", map);
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache
    public final boolean ColorUtils() {
        boolean zBooleanValue;
        int i = 2 % 2;
        Boolean bool = (Boolean) this.IsEnabledMessageCompanion.ColorUtils("shouldAuthorizeEntry");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
            int i2 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } else {
            zBooleanValue = true;
        }
        int i4 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    @Override // br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache
    public final void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtils("shouldAuthorizeEntry", Boolean.valueOf(z));
        int i4 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = (Boolean) this.IsEnabledMessageCompanion.ColorUtils("riskGeniusScheduledOrder");
        if (bool == null) {
            return false;
        }
        boolean zBooleanValue = bool.booleanValue();
        int i3 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return zBooleanValue;
    }

    @Override // br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache
    public final void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.ColorUtils("riskGeniusScheduledOrder", Boolean.valueOf(z));
            int i3 = 93 / 0;
        } else {
            this.IsEnabledMessageCompanion.ColorUtils("riskGeniusScheduledOrder", Boolean.valueOf(z));
        }
        int i4 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion("authRequestEntry");
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion("shouldAuthorizeEntry");
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion("riskGeniusScheduledOrder");
            int i3 = 49 / 0;
        } else {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion("authRequestEntry");
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion("shouldAuthorizeEntry");
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion("riskGeniusScheduledOrder");
        }
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = FlutterError + 95;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
