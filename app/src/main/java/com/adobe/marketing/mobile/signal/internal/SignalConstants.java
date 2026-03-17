package com.adobe.marketing.mobile.signal.internal;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.google.zxing.client.android.Intents;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0017\u0010\r\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00078\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u00078\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants;", "", "<init>", "()V", "", "DEFAULT_NETWORK_TIMEOUT_SECONDS", "I", "", "DEPRECATED_1X_HIT_DATABASE_FILENAME", "Ljava/lang/String;", "EXTENSION_NAME", "FRIENDLY_NAME", "", "HTTP_SUCCESS_CODES", "[I", "getHTTP_SUCCESS_CODES", "()[I", "LOG_TAG", "NETWORK_REQUEST_HEATER_CONTENT_TYPE", "RECOVERABLE_ERROR_CODES", "getRECOVERABLE_ERROR_CODES", "EventDataKeys"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SignalConstants {
    public static final int DEFAULT_NETWORK_TIMEOUT_SECONDS = 2;
    public static final String DEPRECATED_1X_HIT_DATABASE_FILENAME = "ADBMobileSignalDataCache.sqlite";
    public static final String EXTENSION_NAME = "com.adobe.module.signal";
    public static final String FRIENDLY_NAME = "Signal";
    public static final String LOG_TAG = "Signal";
    public static final String NETWORK_REQUEST_HEATER_CONTENT_TYPE = "Content-Type";
    public static final SignalConstants INSTANCE = new SignalConstants();
    private static final int[] RECOVERABLE_ERROR_CODES = {408, 504, 503};
    private static final int[] HTTP_SUCCESS_CODES = CollectionsKt.toIntArray(CollectionsKt.toList(new IntRange(200, 299)));

    private SignalConstants() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants$EventDataKeys;", "", "<init>", "()V", ConfigurationExtension.TAG, "RuleEngine", "Signal"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class EventDataKeys {
        public static final EventDataKeys INSTANCE = new EventDataKeys();

        private EventDataKeys() {
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants$EventDataKeys$Configuration;", "", "<init>", "()V", "", "GLOBAL_CONFIG_PRIVACY", "Ljava/lang/String;", "MODULE_NAME"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Configuration {
            public static final String GLOBAL_CONFIG_PRIVACY = "global.privacy";
            public static final Configuration INSTANCE = new Configuration();
            public static final String MODULE_NAME = "com.adobe.module.configuration";

            private Configuration() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants$EventDataKeys$RuleEngine;", "", "<init>", "()V", "", "CONSEQUENCE_TRIGGERED", "Ljava/lang/String;", "CONTENT_TYPE", "RULES_RESPONSE_CONSEQUENCE_KEY_DETAIL", "RULES_RESPONSE_CONSEQUENCE_KEY_ID", "RULES_RESPONSE_CONSEQUENCE_KEY_TYPE", "TEMPLATE_BODY", "TEMPLATE_URL", Intents.Scan.TIMEOUT, "URL"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class RuleEngine {
            public static final String CONSEQUENCE_TRIGGERED = "triggeredconsequence";
            public static final String CONTENT_TYPE = "contenttype";
            public static final RuleEngine INSTANCE = new RuleEngine();
            public static final String RULES_RESPONSE_CONSEQUENCE_KEY_DETAIL = "detail";
            public static final String RULES_RESPONSE_CONSEQUENCE_KEY_ID = "id";
            public static final String RULES_RESPONSE_CONSEQUENCE_KEY_TYPE = "type";
            public static final String TEMPLATE_BODY = "templatebody";
            public static final String TEMPLATE_URL = "templateurl";
            public static final String TIMEOUT = "timeout";
            public static final String URL = "url";

            private RuleEngine() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants$EventDataKeys$Signal;", "", "<init>", "()V", "", "RULES_RESPONSE_CONSEQUENCE_TYPE_OPEN_URL", "Ljava/lang/String;", "RULES_RESPONSE_CONSEQUENCE_TYPE_PII", "RULES_RESPONSE_CONSEQUENCE_TYPE_POSTBACKS"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Signal {
            public static final Signal INSTANCE = new Signal();
            public static final String RULES_RESPONSE_CONSEQUENCE_TYPE_OPEN_URL = "url";
            public static final String RULES_RESPONSE_CONSEQUENCE_TYPE_PII = "pii";
            public static final String RULES_RESPONSE_CONSEQUENCE_TYPE_POSTBACKS = "pb";

            private Signal() {
            }
        }
    }

    public final int[] getRECOVERABLE_ERROR_CODES() {
        return RECOVERABLE_ERROR_CODES;
    }

    public final int[] getHTTP_SUCCESS_CODES() {
        return HTTP_SUCCESS_CODES;
    }
}
