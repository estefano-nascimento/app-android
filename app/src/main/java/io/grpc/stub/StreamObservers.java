package io.grpc.stub;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public final class StreamObservers {

    /* JADX INFO: renamed from: io.grpc.stub.StreamObservers$1FlowControllingOnReadyHandler, reason: invalid class name */
    final class C1FlowControllingOnReadyHandler implements Runnable {
        private boolean FlutterError;
        final /* synthetic */ Iterator IsEnabledMessage;
        final /* synthetic */ CallStreamObserver IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.FlutterError) {
                return;
            }
            while (this.IsEnabledMessageCompanion.FlutterError() && this.IsEnabledMessage.hasNext()) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.IsEnabledMessage.next());
            }
            if (this.IsEnabledMessage.hasNext()) {
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessageCompanion.ColorUtils();
        }
    }
}
