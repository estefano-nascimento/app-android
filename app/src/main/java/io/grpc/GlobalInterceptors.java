package io.grpc;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class GlobalInterceptors {
    private static List<ClientInterceptor> FlutterError;
    private static boolean IsEnabledMessageCompanion;

    private GlobalInterceptors() {
    }

    static List<ClientInterceptor> IsEnabledMessage() {
        List<ClientInterceptor> list;
        synchronized (GlobalInterceptors.class) {
            IsEnabledMessageCompanion = true;
            list = FlutterError;
        }
        return list;
    }
}
