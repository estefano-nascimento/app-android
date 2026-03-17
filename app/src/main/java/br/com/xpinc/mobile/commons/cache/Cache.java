package br.com.xpinc.mobile.commons.cache;

import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\fJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/cache/Cache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "<init>", "()V", "", "T", "", "p0", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/Object;", "p1", "", "(Ljava/lang/String;Ljava/lang/Object;)V", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Ljava/util/HashMap;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Cache implements ICache {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final HashMap<String, Object> ColorUtilsCompanion = new HashMap<>();

    @Inject
    public Cache() {
    }

    @Override // br.com.xpinc.mobile.commons.cache.ICache
    public final <T> T ColorUtils(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        T t = (T) this.ColorUtilsCompanion.get(p0);
        if (t == null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 21;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            t = null;
        }
        int i7 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return t;
    }

    @Override // br.com.xpinc.mobile.commons.cache.ICache
    public final void ColorUtils(String p0, Object p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.put(p0, p1);
        int i4 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.cache.ICache
    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.remove(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.remove(p0);
        int i3 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }
}
