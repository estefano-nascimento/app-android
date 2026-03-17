package br.com.xpinc.mobile.facade;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/facade/BearerTokenChannel;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "", "deleteBearerToken", "()V", "", "getBearerToken", "()Ljava/lang/String;", "getChannelName", "bearer", "putBearerToken", "(Ljava/lang/String;)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface BearerTokenChannel extends BaseChannel {
    void deleteBearerToken();

    String getBearerToken();

    @Override // br.com.xpinc.mobile.facade.BaseChannel
    String getChannelName();

    void putBearerToken(String bearer);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        public static String getChannelName(BearerTokenChannel bearerTokenChannel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 11;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return "xpinc.flutter.facade/bearer_token";
            }
            int i3 = 82 / 0;
            return "xpinc.flutter.facade/bearer_token";
        }
    }
}
