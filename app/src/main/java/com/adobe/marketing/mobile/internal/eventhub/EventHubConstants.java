package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventHubConstants;", "", "<init>", "()V", "", "FRIENDLY_NAME", "Ljava/lang/String;", "NAME", "STATE_CHANGE", "VERSION_NUMBER", "XDM_STATE_CHANGE", "EventDataKeys"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EventHubConstants {
    public static final String FRIENDLY_NAME = "EventHub";
    public static final EventHubConstants INSTANCE = new EventHubConstants();
    public static final String NAME = "com.adobe.module.eventhub";
    public static final String STATE_CHANGE = "Shared state change";
    public static final String VERSION_NUMBER = "3.6.0";
    public static final String XDM_STATE_CHANGE = "Shared state change (XDM)";

    private EventHubConstants() {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventHubConstants$EventDataKeys;", "", "<init>", "()V", "", "EXTENSIONS", "Ljava/lang/String;", "FRIENDLY_NAME", "METADATA", "TYPE", "VERSION", "WRAPPER", ConfigurationExtension.TAG}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class EventDataKeys {
        public static final int $stable = 0;
        public static final String EXTENSIONS = "extensions";
        public static final String FRIENDLY_NAME = "friendlyName";
        public static final EventDataKeys INSTANCE = new EventDataKeys();
        public static final String METADATA = "metadata";
        public static final String TYPE = "type";
        public static final String VERSION = "version";
        public static final String WRAPPER = "wrapper";

        private EventDataKeys() {
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventHubConstants$EventDataKeys$Configuration;", "", "<init>", "()V", "", "EVENT_STATE_OWNER", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Configuration {
            public static final int $stable = 0;
            public static final String EVENT_STATE_OWNER = "stateowner";
            public static final Configuration INSTANCE = new Configuration();

            private Configuration() {
            }
        }
    }
}
