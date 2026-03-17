package br.com.xpinc.mobile.commons.flutter.facade.bearer;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.facade.BearerTokenChannel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/bearer/BearerTokenChannelImpl;", "Lbr/com/xpinc/mobile/facade/BearerTokenChannel;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "bearerProviderSession", "<init>", "(Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;)V", "", "getBearerToken", "()Ljava/lang/String;", "", "deleteBearerToken", "()V", "bearer", "putBearerToken", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BearerTokenChannelImpl implements BearerTokenChannel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final BearerProviderSession bearerProviderSession;

    @Inject
    public BearerTokenChannelImpl(BearerProviderSession bearerProviderSession) {
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        this.bearerProviderSession = bearerProviderSession;
    }

    @Override // br.com.xpinc.mobile.facade.BearerTokenChannel, br.com.xpinc.mobile.facade.BaseChannel
    public final String getChannelName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String channelName = BearerTokenChannel.DefaultImpls.getChannelName(this);
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return channelName;
    }

    @Override // br.com.xpinc.mobile.facade.BearerTokenChannel
    public final String getBearerToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = this.bearerProviderSession.FlutterError();
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.BearerTokenChannel
    public final void deleteBearerToken() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.bearerProviderSession.ColorUtils();
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.facade.BearerTokenChannel
    public final void putBearerToken(String bearer) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bearer, "");
        this.bearerProviderSession.ColorUtilsCompanion(bearer);
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
