package br.com.xpinc.mobile.commons.analytics;

import br.com.xpinc.mobile.commons.cache.ICache;
import com.google.firebase.dynamiclinks.DynamicLink;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalyticsCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "()Ljava/lang/String;", "ColorUtils", "()V", "FlutterError", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnalyticsCache implements IAnalyticsCache {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ICache ColorUtilsCompanion;

    @Inject
    public AnalyticsCache(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.ColorUtilsCompanion = iCache;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalyticsCache
    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.ColorUtils("prefix", p0);
        int i4 = ColorUtils + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalyticsCache
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = (String) this.ColorUtilsCompanion.ColorUtils("prefix");
        if (str != null) {
            return str;
        }
        int i3 = ColorUtils;
        int i4 = i3 + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 25;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return "";
    }

    @Override // br.com.xpinc.mobile.commons.analytics.IAnalyticsCache
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(DynamicLink.Builder.KEY_SUFFIX);
        int i4 = ColorUtilsCompanion + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
    }

    static {
        int i = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
