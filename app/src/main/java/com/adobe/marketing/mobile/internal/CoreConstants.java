package com.adobe.marketing.mobile.internal;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants;", "", "<init>", "()V", "", "LOG_TAG", "Ljava/lang/String;", "VERSION", "EventDataKeys", "EventNames", "Wrapper"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CoreConstants {
    public static final CoreConstants INSTANCE = new CoreConstants();
    public static final String LOG_TAG = "MobileCore";
    public static final String VERSION = "3.6.0";

    private CoreConstants() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys;", "", "<init>", "()V", "Analytics", ConfigurationExtension.TAG, "Identity", "Lifecycle", "Signal"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class EventDataKeys {
        public static final int $stable = 0;
        public static final EventDataKeys INSTANCE = new EventDataKeys();

        private EventDataKeys() {
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Analytics;", "", "<init>", "()V", "", "CONTEXT_DATA", "Ljava/lang/String;", "TRACK_ACTION", "TRACK_STATE"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Analytics {
            public static final int $stable = 0;
            public static final String CONTEXT_DATA = "contextdata";
            public static final Analytics INSTANCE = new Analytics();
            public static final String TRACK_ACTION = "action";
            public static final String TRACK_STATE = "state";

            private Analytics() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Configuration;", "", "<init>", "()V", "", "CONFIGURATION_REQUEST_CONTENT_CLEAR_UPDATED_CONFIG", "Ljava/lang/String;", "CONFIGURATION_REQUEST_CONTENT_JSON_APP_ID", "CONFIGURATION_REQUEST_CONTENT_JSON_ASSET_FILE", "CONFIGURATION_REQUEST_CONTENT_JSON_FILE_PATH", "CONFIGURATION_REQUEST_CONTENT_RETRIEVE_CONFIG", "CONFIGURATION_REQUEST_CONTENT_UPDATE_CONFIG", "CONFIGURATION_RESPONSE_IDENTITY_ALL_IDENTIFIERS", "GLOBAL_CONFIG_PRIVACY"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Configuration {
            public static final int $stable = 0;
            public static final String CONFIGURATION_REQUEST_CONTENT_CLEAR_UPDATED_CONFIG = "config.clearUpdates";
            public static final String CONFIGURATION_REQUEST_CONTENT_JSON_APP_ID = "config.appId";
            public static final String CONFIGURATION_REQUEST_CONTENT_JSON_ASSET_FILE = "config.assetFile";
            public static final String CONFIGURATION_REQUEST_CONTENT_JSON_FILE_PATH = "config.filePath";
            public static final String CONFIGURATION_REQUEST_CONTENT_RETRIEVE_CONFIG = "config.getData";
            public static final String CONFIGURATION_REQUEST_CONTENT_UPDATE_CONFIG = "config.update";
            public static final String CONFIGURATION_RESPONSE_IDENTITY_ALL_IDENTIFIERS = "config.allIdentifiers";
            public static final String GLOBAL_CONFIG_PRIVACY = "global.privacy";
            public static final Configuration INSTANCE = new Configuration();

            private Configuration() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Identity;", "", "<init>", "()V", "", "ADVERTISING_IDENTIFIER", "Ljava/lang/String;", "PUSH_IDENTIFIER"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Identity {
            public static final int $stable = 0;
            public static final String ADVERTISING_IDENTIFIER = "advertisingidentifier";
            public static final Identity INSTANCE = new Identity();
            public static final String PUSH_IDENTIFIER = "pushidentifier";

            private Identity() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Lifecycle;", "", "<init>", "()V", "", "ADDITIONAL_CONTEXT_DATA", "Ljava/lang/String;", "LIFECYCLE_ACTION_KEY", "LIFECYCLE_PAUSE", "LIFECYCLE_START"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Lifecycle {
            public static final int $stable = 0;
            public static final String ADDITIONAL_CONTEXT_DATA = "additionalcontextdata";
            public static final Lifecycle INSTANCE = new Lifecycle();
            public static final String LIFECYCLE_ACTION_KEY = "action";
            public static final String LIFECYCLE_PAUSE = "pause";
            public static final String LIFECYCLE_START = "start";

            private Lifecycle() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Signal;", "", "<init>", "()V", "", "SIGNAL_CONTEXT_DATA", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Signal {
            public static final int $stable = 0;
            public static final Signal INSTANCE = new Signal();
            public static final String SIGNAL_CONTEXT_DATA = "contextdata";

            private Signal() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$Wrapper;", "", "<init>", "()V", "Name", "Type"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Wrapper {
        public static final int $stable = 0;
        public static final Wrapper INSTANCE = new Wrapper();

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$Wrapper$Name;", "", "<init>", "()V", "", "CORDOVA", "Ljava/lang/String;", "FLUTTER", "NONE", "REACT_NATIVE", "UNITY", "XAMARIN"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Name {
            public static final int $stable = 0;
            public static final String CORDOVA = "Cordova";
            public static final String FLUTTER = "Flutter";
            public static final Name INSTANCE = new Name();
            public static final String NONE = "None";
            public static final String REACT_NATIVE = "React Native";
            public static final String UNITY = "Unity";
            public static final String XAMARIN = "Xamarin";

            private Name() {
            }
        }

        private Wrapper() {
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$Wrapper$Type;", "", "<init>", "()V", "", "CORDOVA", "Ljava/lang/String;", "FLUTTER", "NONE", "REACT_NATIVE", "UNITY", "XAMARIN"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Type {
            public static final int $stable = 0;
            public static final String CORDOVA = "C";
            public static final String FLUTTER = "F";
            public static final Type INSTANCE = new Type();
            public static final String NONE = "N";
            public static final String REACT_NATIVE = "R";
            public static final String UNITY = "U";
            public static final String XAMARIN = "X";

            private Type() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventNames;", "", "<init>", "()V", "", "ANALYTICS_TRACK", "Ljava/lang/String;", "CLEAR_UPDATED_CONFIGURATION", "COLLECT_DATA", "COLLECT_PII", "CONFIGURATION_REQUEST", "CONFIGURATION_RESPONSE", "CONFIGURATION_UPDATE", "CONFIGURE_WITH_APP_ID", "CONFIGURE_WITH_FILE_PATH", "GET_SDK_IDENTITIES", "LIFECYCLE_PAUSE", "LIFECYCLE_RESUME", "PRIVACY_STATUS_REQUEST", "RESET_IDENTITIES_REQUEST", "SET_ADVERTISING_IDENTIFIER", "SET_PUSH_IDENTIFIER"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class EventNames {
        public static final int $stable = 0;
        public static final String ANALYTICS_TRACK = "Analytics Track";
        public static final String CLEAR_UPDATED_CONFIGURATION = "Clear Updated Configuration";
        public static final String COLLECT_DATA = "Collect Data";
        public static final String COLLECT_PII = "Collect PII";
        public static final String CONFIGURATION_REQUEST = "Configuration Request";
        public static final String CONFIGURATION_RESPONSE = "Configuration Response";
        public static final String CONFIGURATION_UPDATE = "Configuration Update";
        public static final String CONFIGURE_WITH_APP_ID = "Configure with App ID";
        public static final String CONFIGURE_WITH_FILE_PATH = "Configure with File Path";
        public static final String GET_SDK_IDENTITIES = "Get SDK Identities";
        public static final EventNames INSTANCE = new EventNames();
        public static final String LIFECYCLE_PAUSE = "Lifecycle Pause";
        public static final String LIFECYCLE_RESUME = "Lifecycle Resume";
        public static final String PRIVACY_STATUS_REQUEST = "Privacy Status Request";
        public static final String RESET_IDENTITIES_REQUEST = "Reset Identities Request";
        public static final String SET_ADVERTISING_IDENTIFIER = "Set Advertising Identifier";
        public static final String SET_PUSH_IDENTIFIER = "Set Push Identifier";

        private EventNames() {
        }
    }
}
