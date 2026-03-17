package br.com.xpinc.platform.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR@\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/platform/data/PlatformProviderCacheImpl;", "Lbr/com/xpinc/platform/data/PlatformProviderCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "cache", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "clear", "()V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "Lkotlin/Pair;", "", "", "value", "getNotifyValue", "()Lkotlin/Pair;", "setNotifyValue", "(Lkotlin/Pair;)V", "notifyValue", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlatformProviderCacheImpl implements PlatformProviderCache {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    public static final String KEY_NOTIFY = "key_platform_provider_notify_value";
    private final ICache cache;

    @Inject
    public PlatformProviderCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.cache = iCache;
    }

    @Override // br.com.xpinc.platform.data.PlatformProviderCache
    public final Pair<String, Object> getNotifyValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Pair<String, Object> pair = (Pair) this.cache.ColorUtils(KEY_NOTIFY);
        if (pair == null) {
            pair = new Pair<>("", null);
            int i4 = ColorUtilsCompanion + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        clear();
        return pair;
    }

    @Override // br.com.xpinc.platform.data.PlatformProviderCache
    public final void setNotifyValue(Pair<String, ? extends Object> pair) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        this.cache.ColorUtils(KEY_NOTIFY, pair);
        int i4 = ColorUtilsCompanion + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.platform.data.PlatformProviderCache
    public final void clear() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.cache.IsEnabledMessageCompanion(KEY_NOTIFY);
        int i4 = FlutterError + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/platform/data/PlatformProviderCacheImpl$Companion;", "", "<init>", "()V", "", "KEY_NOTIFY", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 35;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
