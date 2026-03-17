package br.com.xpinc.mobile.facade;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/facade/RemoteConfigChannel;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "", Constants.KEY, "paramTypeDescription", "", "get", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "getChannelName", "()Ljava/lang/String;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface RemoteConfigChannel extends BaseChannel {
    Object get(String key, String paramTypeDescription);

    @Override // br.com.xpinc.mobile.facade.BaseChannel
    String getChannelName();

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        public static String getChannelName(RemoteConfigChannel remoteConfigChannel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 81;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return "xpinc.flutter.facade/remote_config";
        }
    }
}
