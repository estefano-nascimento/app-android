package androidx.browser.trusted;

import androidx.concurrent.futures.CallbackToFutureAdapter;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ConnectionHolder$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ ConnectionHolder IsEnabledMessage;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) throws Exception {
        ConnectionHolder connectionHolder = this.IsEnabledMessage;
        int i = connectionHolder.FlutterError;
        if (i == 0) {
            connectionHolder.IsEnabledMessageCompanion.add(completer);
        } else {
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("Service has been disconnected.");
                }
                if (i != 3) {
                    throw new IllegalStateException("Connection state is invalid");
                }
                throw connectionHolder.ColorUtilsCompanion;
            }
            TrustedWebActivityServiceConnection trustedWebActivityServiceConnection = connectionHolder.ColorUtils;
            if (trustedWebActivityServiceConnection == null) {
                throw new IllegalStateException("ConnectionHolder state is incorrect.");
            }
            completer.FlutterError(trustedWebActivityServiceConnection);
        }
        StringBuilder sb = new StringBuilder("ConnectionHolder, state = ");
        sb.append(connectionHolder.FlutterError);
        return sb.toString();
    }
}
