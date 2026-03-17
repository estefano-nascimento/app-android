package io.flutter.plugins.pathprovider;

import android.os.Process;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugins.pathprovider.Messages;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class Messages$PathProviderApi$$ExternalSyntheticLambda6 implements BasicMessageChannel.MessageHandler {
    public static int ColorUtilsCompanion;
    public static int FlutterError;
    public final /* synthetic */ Messages.PathProviderApi f$0;

    public static int IsEnabledMessageCompanion() {
        int i = ColorUtilsCompanion;
        int i2 = i % 9546149;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        FlutterError = elapsedCpuTime;
        return elapsedCpuTime;
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        Messages.PathProviderApi.CC.lambda$setUp$6(this.f$0, obj, reply);
    }

    public /* synthetic */ Messages$PathProviderApi$$ExternalSyntheticLambda6(Messages.PathProviderApi pathProviderApi) {
        this.f$0 = pathProviderApi;
    }
}
