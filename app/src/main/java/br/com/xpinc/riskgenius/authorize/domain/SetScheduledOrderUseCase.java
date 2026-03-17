package br.com.xpinc.riskgenius.authorize.domain;

import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.authorize.domain.mapper.RequestSimulateMapperKt;
import br.com.xpinc.riskgenius.authorizefallback.data.cache.OfflineAuthorizeCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/riskgenius/authorize/domain/SetScheduledOrderUseCase;", "", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "p0", "Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;", "p1", "<init>", "(Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;)V", "", "", "ColorUtilsCompanion", "(Z)V", "FlutterError", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SetScheduledOrderUseCase {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AuthorizeRequestCache ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final OfflineAuthorizeCache FlutterError;

    public SetScheduledOrderUseCase(AuthorizeRequestCache authorizeRequestCache, OfflineAuthorizeCache offlineAuthorizeCache) {
        Intrinsics.checkNotNullParameter(authorizeRequestCache, "");
        Intrinsics.checkNotNullParameter(offlineAuthorizeCache, "");
        this.ColorUtils = authorizeRequestCache;
        this.FlutterError = offlineAuthorizeCache;
    }

    public final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtils(p0);
        if (!this.ColorUtils.IsEnabledMessageCompanion().isEmpty()) {
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                AuthorizeRequestCache authorizeRequestCache = this.ColorUtils;
                authorizeRequestCache.ColorUtils(RequestSimulateMapperKt.FlutterError(authorizeRequestCache.IsEnabledMessageCompanion(), p0));
                int i5 = 32 / 0;
            } else {
                AuthorizeRequestCache authorizeRequestCache2 = this.ColorUtils;
                authorizeRequestCache2.ColorUtils(RequestSimulateMapperKt.FlutterError(authorizeRequestCache2.IsEnabledMessageCompanion(), p0));
            }
        }
        OfflineAuthorizeCache offlineAuthorizeCache = this.FlutterError;
        offlineAuthorizeCache.ColorUtilsCompanion(RequestSimulateMapperKt.FlutterError(offlineAuthorizeCache.ColorUtils(), p0));
        int i6 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }
}
