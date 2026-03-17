package br.com.xpinc.commons.privacysecurity.data;

import br.com.xpinc.commons.privacysecurity.domain.model.PrivacyOption;
import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityCacheImpl;", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "Lbr/com/xpinc/commons/privacysecurity/domain/model/PrivacyOption;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/commons/privacysecurity/domain/model/PrivacyOption;", "p1", "", "ColorUtils", "(Ljava/lang/String;Lbr/com/xpinc/commons/privacysecurity/domain/model/PrivacyOption;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrivacySecurityCacheImpl implements PrivacySecurityCache {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ICache FlutterError;

    @Inject
    public PrivacySecurityCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.FlutterError = iCache;
    }

    @Override // br.com.xpinc.commons.privacysecurity.data.PrivacySecurityCache
    public final PrivacyOption ColorUtilsCompanion(String p0) {
        PrivacyOption privacyOption;
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            privacyOption = (PrivacyOption) this.FlutterError.ColorUtils(p0);
            int i3 = 35 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            privacyOption = (PrivacyOption) this.FlutterError.ColorUtils(p0);
        }
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
        return privacyOption;
    }

    @Override // br.com.xpinc.commons.privacysecurity.data.PrivacySecurityCache
    public final void ColorUtils(String p0, PrivacyOption p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError.ColorUtils(p0, p1);
        int i4 = ColorUtilsCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
    }
}
