package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.ConnectivityState;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes5.dex */
final class ConnectivityStateManager {
    ArrayList<Listener> ColorUtils = new ArrayList<>();
    volatile ConnectivityState ColorUtilsCompanion = ConnectivityState.IDLE;

    ConnectivityStateManager() {
    }

    final void IsEnabledMessage(@Nonnull ConnectivityState connectivityState) {
        Preconditions.checkNotNull(connectivityState, "newState");
        if (this.ColorUtilsCompanion == connectivityState || this.ColorUtilsCompanion == ConnectivityState.SHUTDOWN) {
            return;
        }
        this.ColorUtilsCompanion = connectivityState;
        if (this.ColorUtils.isEmpty()) {
            return;
        }
        ArrayList<Listener> arrayList = this.ColorUtils;
        this.ColorUtils = new ArrayList<>();
        for (Listener listener : arrayList) {
            listener.IsEnabledMessageCompanion.execute(listener.FlutterError);
        }
    }

    static final class Listener {
        final Runnable FlutterError;
        final Executor IsEnabledMessageCompanion;

        Listener(Runnable runnable, Executor executor) {
            this.FlutterError = runnable;
            this.IsEnabledMessageCompanion = executor;
        }
    }
}
