package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.MonitoringClient;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class MutableMonitoringRegistry {
    private final AtomicReference<MonitoringClient> monitoringClient = new AtomicReference<>();
    private static final MutableMonitoringRegistry GLOBAL_INSTANCE = new MutableMonitoringRegistry();
    private static final DoNothingClient DO_NOTHING_CLIENT = new DoNothingClient();

    static class DoNothingClient implements MonitoringClient {
        private DoNothingClient() {
        }

        @Override // com.google.crypto.tink.internal.MonitoringClient
        public MonitoringClient.Logger createLogger(MonitoringKeysetInfo monitoringKeysetInfo, String str, String str2) {
            return MonitoringUtil.DO_NOTHING_LOGGER;
        }
    }

    public final void clear() {
        synchronized (this) {
            this.monitoringClient.set(null);
        }
    }

    public final void registerMonitoringClient(MonitoringClient monitoringClient) {
        synchronized (this) {
            if (this.monitoringClient.get() != null) {
                throw new IllegalStateException("a monitoring client has already been registered");
            }
            this.monitoringClient.set(monitoringClient);
        }
    }

    public final MonitoringClient getMonitoringClient() {
        MonitoringClient monitoringClient = this.monitoringClient.get();
        return monitoringClient == null ? DO_NOTHING_CLIENT : monitoringClient;
    }

    public static MutableMonitoringRegistry globalInstance() {
        return GLOBAL_INSTANCE;
    }
}
