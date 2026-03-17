package com.adobe.marketing.mobile.internal.configuration;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.eventhub.EventHub;
import com.adobe.marketing.mobile.internal.eventhub.EventPreprocessor;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngine;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 L2\u00020\u0001:\u0002LMB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fB9\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0004\u0010\u0011J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b!\u0010 J!\u0010\"\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\"\u0010 J%\u0010'\u001a\u00020\u00162\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010%0#H\u0002¢\u0006\u0004\b'\u0010(J1\u0010*\u001a\u00020\u00162\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010%0#2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020$H\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020$H\u0014¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020$H\u0014¢\u0006\u0004\b/\u0010-J\u0017\u00100\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b0\u00101J\u001f\u00105\u001a\u0002032\u0006\u00102\u001a\u00020$2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0016H\u0002¢\u0006\u0004\b7\u0010\u001aJ\u000f\u00108\u001a\u00020\u0016H\u0014¢\u0006\u0004\b8\u0010\u001aJ\u0017\u00109\u001a\u0002032\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b;\u00101J\u0017\u0010<\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b<\u00101J\u001b\u0010?\u001a\u0006\u0012\u0002\b\u00030>2\u0006\u0010=\u001a\u00020$H\u0002¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\bA\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010BR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010CR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010ER\u001c\u0010F\u001a\b\u0012\u0002\b\u0003\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010K"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension;", "Lcom/adobe/marketing/mobile/Extension;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;", "appIdManager", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;", "launchRulesEngine", "Ljava/util/concurrent/ScheduledExecutorService;", "retryWorker", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;Ljava/util/concurrent/ScheduledExecutorService;)V", "Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationStateManager;", "configurationStateManager", "Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationRulesManager;", "configurationRulesManager", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;Ljava/util/concurrent/ScheduledExecutorService;Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationStateManager;Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationRulesManager;)V", "Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension$RulesSource;", "rulesSource", "Lcom/adobe/marketing/mobile/SharedStateResolver;", "sharedStateResolver", "", "applyConfigurationChanges", "(Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension$RulesSource;Lcom/adobe/marketing/mobile/SharedStateResolver;)V", "cancelConfigRetry", "()V", "clearUpdatedConfiguration", "(Lcom/adobe/marketing/mobile/SharedStateResolver;)V", "Lcom/adobe/marketing/mobile/Event;", "event", "configureWithAppID", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/SharedStateResolver;)V", "configureWithFileAsset", "configureWithFilePath", "", "", "", FlutterAEPCoreDataBridge.EVENT_DATA_KEY, "dispatchConfigurationRequest", "(Ljava/util/Map;)V", "triggerEvent", "dispatchConfigurationResponse", "(Ljava/util/Map;Lcom/adobe/marketing/mobile/Event;)V", "getFriendlyName", "()Ljava/lang/String;", "getName", "getVersion", "handleConfigurationRequestEvent$core_phoneRelease", "(Lcom/adobe/marketing/mobile/Event;)V", "newAppId", "", "isInternalEvent", "isStaleAppIdUpdateRequest", "(Ljava/lang/String;Z)Z", "loadInitialConfiguration", "onRegistered", "replaceRules", "(Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension$RulesSource;)Z", "retrieveConfiguration", "retrieveSDKIdentifiers$core_phoneRelease", RemoteConfigConstants.RequestFieldKey.APP_ID, "Ljava/util/concurrent/Future;", "retryConfigDownload", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "updateConfiguration", "Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;", "Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationRulesManager;", "Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationStateManager;", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;", "retryConfigTaskHandle", "Ljava/util/concurrent/Future;", "", "retryConfigurationCounter", "I", "Ljava/util/concurrent/ScheduledExecutorService;", "Companion", "RulesSource"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConfigurationExtension extends Extension {
    public static final String CONFIGURATION_REQUEST_CONTENT_CLEAR_UPDATED_CONFIG = "config.clearUpdates";
    public static final String CONFIGURATION_REQUEST_CONTENT_IS_INTERNAL_EVENT = "config.isinternalevent";
    public static final String CONFIGURATION_REQUEST_CONTENT_JSON_APP_ID = "config.appId";
    public static final String CONFIGURATION_REQUEST_CONTENT_JSON_ASSET_FILE = "config.assetFile";
    public static final String CONFIGURATION_REQUEST_CONTENT_JSON_FILE_PATH = "config.filePath";
    public static final String CONFIGURATION_REQUEST_CONTENT_RETRIEVE_CONFIG = "config.getData";
    public static final String CONFIGURATION_REQUEST_CONTENT_UPDATE_CONFIG = "config.update";
    public static final String CONFIGURATION_RESPONSE_IDENTITY_ALL_IDENTIFIERS = "config.allIdentifiers";
    public static final long CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS = 5000;
    public static final String DATASTORE_KEY = "AdobeMobile_ConfigState";
    public static final String EVENT_STATE_OWNER = "stateowner";
    private static final String EXTENSION_FRIENDLY_NAME = "Configuration";
    private static final String EXTENSION_NAME = "com.adobe.module.configuration";
    private static final String EXTENSION_VERSION = "3.6.0";
    public static final String GLOBAL_CONFIG_PRIVACY = "global.privacy";
    public static final String RULES_CONFIG_URL = "rules.url";
    public static final String TAG = "Configuration";
    private final AppIdManager appIdManager;
    private final ConfigurationRulesManager configurationRulesManager;
    private final ConfigurationStateManager configurationStateManager;
    private final LaunchRulesEngine launchRulesEngine;
    private Future<?> retryConfigTaskHandle;
    private int retryConfigurationCounter;
    private final ScheduledExecutorService retryWorker;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension$RulesSource;", "", "<init>", "(Ljava/lang/String;I)V", "CACHE", "BUNDLED", "REMOTE"}, k = 1, mv = {1, 5, 1}, xi = 48)
    enum RulesSource {
        CACHE,
        BUNDLED,
        REMOTE
    }

    public ConfigurationExtension(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "");
        AppIdManager appIdManager = new AppIdManager();
        LaunchRulesEngine launchRulesEngine = new LaunchRulesEngine("Configuration", extensionApi);
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "");
        this(extensionApi, appIdManager, launchRulesEngine, scheduledExecutorServiceNewSingleThreadScheduledExecutor);
    }

    private ConfigurationExtension(ExtensionApi extensionApi, AppIdManager appIdManager, LaunchRulesEngine launchRulesEngine, ScheduledExecutorService scheduledExecutorService) {
        this(extensionApi, appIdManager, launchRulesEngine, scheduledExecutorService, new ConfigurationStateManager(appIdManager), new ConfigurationRulesManager(launchRulesEngine));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationExtension(ExtensionApi extensionApi, AppIdManager appIdManager, final LaunchRulesEngine launchRulesEngine, ScheduledExecutorService scheduledExecutorService, ConfigurationStateManager configurationStateManager, ConfigurationRulesManager configurationRulesManager) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "");
        Intrinsics.checkNotNullParameter(appIdManager, "");
        Intrinsics.checkNotNullParameter(launchRulesEngine, "");
        Intrinsics.checkNotNullParameter(scheduledExecutorService, "");
        Intrinsics.checkNotNullParameter(configurationStateManager, "");
        Intrinsics.checkNotNullParameter(configurationRulesManager, "");
        this.appIdManager = appIdManager;
        this.launchRulesEngine = launchRulesEngine;
        this.retryWorker = scheduledExecutorService;
        this.configurationStateManager = configurationStateManager;
        this.configurationRulesManager = configurationRulesManager;
        loadInitialConfiguration();
        EventHub.INSTANCE.getShared().registerEventPreprocessor$core_phoneRelease(new EventPreprocessor() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension.1
            @Override // com.adobe.marketing.mobile.internal.eventhub.EventPreprocessor
            public final Event process(Event event) {
                Intrinsics.checkNotNullParameter(event, "");
                Event eventProcessEvent = launchRulesEngine.processEvent(event);
                Intrinsics.checkNotNullExpressionValue(eventProcessEvent, "");
                return eventProcessEvent;
            }
        });
    }

    private final void loadInitialConfiguration() {
        String strLoadAppId$core_phoneRelease = this.appIdManager.loadAppId$core_phoneRelease();
        String str = strLoadAppId$core_phoneRelease;
        if (str != null && !StringsKt.isBlank(str)) {
            dispatchConfigurationRequest(MapsKt.mutableMapOf(TuplesKt.to("config.appId", strLoadAppId$core_phoneRelease), TuplesKt.to(CONFIGURATION_REQUEST_CONTENT_IS_INTERNAL_EVENT, Boolean.TRUE)));
        }
        if (!this.configurationStateManager.loadInitialConfig$core_phoneRelease().isEmpty()) {
            applyConfigurationChanges(RulesSource.CACHE, null);
        } else {
            Log.trace("Configuration", "Configuration", "Initial configuration loaded is empty.", new Object[0]);
        }
    }

    @Override // com.adobe.marketing.mobile.Extension
    public final void onRegistered() {
        super.onRegistered();
        Map<String, Object> environmentAwareConfiguration$core_phoneRelease = this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease();
        if (!environmentAwareConfiguration$core_phoneRelease.isEmpty()) {
            getApi().createSharedState(environmentAwareConfiguration$core_phoneRelease, null);
        }
        getApi().registerEventListener(EventType.CONFIGURATION, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                ConfigurationExtension.onRegistered$lambda$0(this.f$0, event);
            }
        });
        getApi().registerEventListener(EventType.CONFIGURATION, EventSource.REQUEST_IDENTITY, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension$$ExternalSyntheticLambda2
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                ConfigurationExtension.onRegistered$lambda$1(this.f$0, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRegistered$lambda$0(ConfigurationExtension configurationExtension, Event event) {
        Intrinsics.checkNotNullParameter(configurationExtension, "");
        Intrinsics.checkNotNullParameter(event, "");
        configurationExtension.handleConfigurationRequestEvent$core_phoneRelease(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRegistered$lambda$1(ConfigurationExtension configurationExtension, Event event) {
        Intrinsics.checkNotNullParameter(configurationExtension, "");
        Intrinsics.checkNotNullParameter(event, "");
        configurationExtension.retrieveSDKIdentifiers$core_phoneRelease(event);
    }

    public final void handleConfigurationRequestEvent$core_phoneRelease(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        if (event.getEventData() == null) {
            return;
        }
        if (event.getEventData().containsKey("config.appId")) {
            configureWithAppID(event, getApi().createPendingSharedState(event));
            return;
        }
        if (event.getEventData().containsKey("config.assetFile")) {
            configureWithFileAsset(event, getApi().createPendingSharedState(event));
            return;
        }
        if (event.getEventData().containsKey("config.filePath")) {
            configureWithFilePath(event, getApi().createPendingSharedState(event));
            return;
        }
        if (event.getEventData().containsKey("config.update")) {
            updateConfiguration(event, getApi().createPendingSharedState(event));
        } else if (event.getEventData().containsKey("config.clearUpdates")) {
            clearUpdatedConfiguration(getApi().createPendingSharedState(event));
        } else if (event.getEventData().containsKey("config.getData")) {
            retrieveConfiguration(event);
        }
    }

    private final void configureWithAppID(Event event, final SharedStateResolver sharedStateResolver) {
        Map<String, Object> eventData = event.getEventData();
        Object obj = eventData != null ? eventData.get("config.appId") : null;
        final String str = obj instanceof String ? (String) obj : null;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            Log.trace("Configuration", "Configuration", "AppId in configureWithAppID event is null.", new Object[0]);
            this.appIdManager.removeAppIdFromPersistence$core_phoneRelease();
            if (sharedStateResolver != null) {
                sharedStateResolver.resolve(this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease());
                return;
            }
            return;
        }
        if (!this.configurationStateManager.hasConfigExpired$core_phoneRelease(str)) {
            if (sharedStateResolver != null) {
                sharedStateResolver.resolve(this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease());
            }
        } else {
            if (isStaleAppIdUpdateRequest(str, DataReader.optBoolean(event.getEventData(), CONFIGURATION_REQUEST_CONTENT_IS_INTERNAL_EVENT, false))) {
                Log.trace("Configuration", "Configuration", "An explicit configure with AppId request has preceded this internal event.", new Object[0]);
                if (sharedStateResolver != null) {
                    sharedStateResolver.resolve(this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease());
                    return;
                }
                return;
            }
            getApi().stopEvents();
            this.configurationStateManager.updateConfigWithAppId$core_phoneRelease(str, new Function1<Map<String, ? extends Object>, Unit>() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension.configureWithAppID.1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map) {
                    invoke2(map);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Map<String, ? extends Object> map) {
                    if (map != null) {
                        ConfigurationExtension.this.cancelConfigRetry();
                        ConfigurationExtension.this.applyConfigurationChanges(RulesSource.REMOTE, sharedStateResolver);
                    } else {
                        Log.trace("Configuration", "Configuration", "Failed to download configuration. Applying Will retry download.", new Object[0]);
                        SharedStateResolver sharedStateResolver2 = sharedStateResolver;
                        if (sharedStateResolver2 != null) {
                            sharedStateResolver2.resolve(ConfigurationExtension.this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease());
                        }
                        ConfigurationExtension configurationExtension = ConfigurationExtension.this;
                        configurationExtension.retryConfigTaskHandle = configurationExtension.retryConfigDownload(str);
                    }
                    ConfigurationExtension.this.getApi().startEvents();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }
    }

    private final void configureWithFilePath(Event event, SharedStateResolver sharedStateResolver) {
        Map<String, Object> eventData = event.getEventData();
        String str = (String) (eventData != null ? eventData.get("config.filePath") : null);
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            StringBuilder sb = new StringBuilder("Unable to read config from provided file (filePath: ");
            sb.append(str);
            sb.append(" is invalid)");
            Log.warning("Configuration", "Configuration", sb.toString(), new Object[0]);
            if (sharedStateResolver != null) {
                sharedStateResolver.resolve(this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease());
                return;
            }
            return;
        }
        if (this.configurationStateManager.updateConfigWithFilePath$core_phoneRelease(str)) {
            applyConfigurationChanges(RulesSource.REMOTE, sharedStateResolver);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Could not update configuration from file path: ");
        sb2.append(str);
        Log.debug("Configuration", "Configuration", sb2.toString(), new Object[0]);
        if (sharedStateResolver != null) {
            sharedStateResolver.resolve(this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease());
        }
    }

    private final void configureWithFileAsset(Event event, SharedStateResolver sharedStateResolver) {
        Map<String, Object> eventData = event.getEventData();
        String str = (String) (eventData != null ? eventData.get("config.assetFile") : null);
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            Log.debug("Configuration", "Configuration", "Asset file name for configuration is null or empty.", new Object[0]);
            if (sharedStateResolver != null) {
                sharedStateResolver.resolve(this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease());
                return;
            }
            return;
        }
        if (this.configurationStateManager.updateConfigWithFileAsset$core_phoneRelease(str)) {
            applyConfigurationChanges(RulesSource.REMOTE, sharedStateResolver);
            return;
        }
        StringBuilder sb = new StringBuilder("Could not update configuration from file asset: ");
        sb.append(str);
        Log.debug("Configuration", "Configuration", sb.toString(), new Object[0]);
        if (sharedStateResolver != null) {
            sharedStateResolver.resolve(this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease());
        }
    }

    private final void updateConfiguration(Event event, SharedStateResolver sharedStateResolver) {
        Map<String, ? extends Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "config.update", null);
        if (mapOptTypedMap == null) {
            Log.debug("Configuration", "Configuration", "Invalid configuration. Provided configuration is null or contains non string keys.", new Object[0]);
            if (sharedStateResolver != null) {
                sharedStateResolver.resolve(this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease());
                return;
            }
            return;
        }
        this.configurationStateManager.updateProgrammaticConfig$core_phoneRelease(mapOptTypedMap);
        applyConfigurationChanges(RulesSource.REMOTE, sharedStateResolver);
    }

    private final void clearUpdatedConfiguration(SharedStateResolver sharedStateResolver) {
        this.configurationStateManager.clearProgrammaticConfig$core_phoneRelease();
        applyConfigurationChanges(RulesSource.REMOTE, sharedStateResolver);
    }

    private final void retrieveConfiguration(Event event) {
        dispatchConfigurationResponse(this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease(), event);
    }

    public final void retrieveSDKIdentifiers$core_phoneRelease(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MobileIdentitiesProvider mobileIdentitiesProvider = MobileIdentitiesProvider.INSTANCE;
        ExtensionApi api = getApi();
        Intrinsics.checkNotNullExpressionValue(api, "");
        linkedHashMap.put("config.allIdentifiers", mobileIdentitiesProvider.collectSdkIdentifiers$core_phoneRelease(event, api));
        getApi().dispatch(new Event.Builder("Configuration Response Identity", EventType.CONFIGURATION, EventSource.RESPONSE_IDENTITY).setEventData(linkedHashMap).inResponseToEvent(event).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Future<?> retryConfigDownload(final String appId) {
        int i = this.retryConfigurationCounter + 1;
        this.retryConfigurationCounter = i;
        ScheduledFuture<?> scheduledFutureSchedule = this.retryWorker.schedule(new Runnable() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ConfigurationExtension.retryConfigDownload$lambda$3(this.f$0, appId);
            }
        }, ((long) i) * 5000, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureSchedule, "");
        return scheduledFutureSchedule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retryConfigDownload$lambda$3(ConfigurationExtension configurationExtension, String str) {
        Intrinsics.checkNotNullParameter(configurationExtension, "");
        Intrinsics.checkNotNullParameter(str, "");
        configurationExtension.dispatchConfigurationRequest(MapsKt.mutableMapOf(TuplesKt.to("config.appId", str), TuplesKt.to(CONFIGURATION_REQUEST_CONTENT_IS_INTERNAL_EVENT, Boolean.TRUE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelConfigRetry() {
        Future<?> future = this.retryConfigTaskHandle;
        if (future != null) {
            future.cancel(false);
        }
        this.retryConfigTaskHandle = null;
        this.retryConfigurationCounter = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyConfigurationChanges(RulesSource rulesSource, SharedStateResolver sharedStateResolver) {
        Map<String, Object> environmentAwareConfiguration$core_phoneRelease = this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease();
        if (sharedStateResolver != null) {
            sharedStateResolver.resolve(environmentAwareConfiguration$core_phoneRelease);
        }
        dispatchConfigurationResponse$default(this, environmentAwareConfiguration$core_phoneRelease, null, 2, null);
        boolean zReplaceRules = replaceRules(rulesSource);
        if (rulesSource != RulesSource.CACHE || zReplaceRules) {
            return;
        }
        ConfigurationRulesManager configurationRulesManager = this.configurationRulesManager;
        ExtensionApi api = getApi();
        Intrinsics.checkNotNullExpressionValue(api, "");
        configurationRulesManager.applyBundledRules$core_phoneRelease(api);
    }

    static /* synthetic */ void dispatchConfigurationResponse$default(ConfigurationExtension configurationExtension, Map map, Event event, int i, Object obj) {
        if ((i & 2) != 0) {
            event = null;
        }
        configurationExtension.dispatchConfigurationResponse(map, event);
    }

    private final void dispatchConfigurationResponse(Map<String, ? extends Object> eventData, Event triggerEvent) {
        Event eventBuild;
        Event.Builder eventData2 = new Event.Builder(CoreConstants.EventNames.CONFIGURATION_RESPONSE, EventType.CONFIGURATION, EventSource.RESPONSE_CONTENT).setEventData(eventData);
        if (triggerEvent == null) {
            eventBuild = eventData2.build();
            Intrinsics.checkNotNullExpressionValue(eventBuild, "");
        } else {
            eventBuild = eventData2.inResponseToEvent(triggerEvent).build();
            Intrinsics.checkNotNullExpressionValue(eventBuild, "");
        }
        getApi().dispatch(eventBuild);
    }

    private final void dispatchConfigurationRequest(Map<String, ? extends Object> eventData) {
        getApi().dispatch(new Event.Builder(CoreConstants.EventNames.CONFIGURATION_REQUEST, EventType.CONFIGURATION, EventSource.REQUEST_CONTENT).setEventData(eventData).build());
    }

    private final boolean replaceRules(RulesSource rulesSource) {
        int i = WhenMappings.$EnumSwitchMapping$0[rulesSource.ordinal()];
        if (i == 1) {
            ConfigurationRulesManager configurationRulesManager = this.configurationRulesManager;
            ExtensionApi api = getApi();
            Intrinsics.checkNotNullExpressionValue(api, "");
            return configurationRulesManager.applyCachedRules$core_phoneRelease(api);
        }
        if (i == 2) {
            ConfigurationRulesManager configurationRulesManager2 = this.configurationRulesManager;
            ExtensionApi api2 = getApi();
            Intrinsics.checkNotNullExpressionValue(api2, "");
            return configurationRulesManager2.applyBundledRules$core_phoneRelease(api2);
        }
        if (i == 3) {
            Object obj = this.configurationStateManager.getEnvironmentAwareConfiguration$core_phoneRelease().get(RULES_CONFIG_URL);
            String str = obj instanceof String ? (String) obj : null;
            String str2 = str;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                ConfigurationRulesManager configurationRulesManager3 = this.configurationRulesManager;
                ExtensionApi api3 = getApi();
                Intrinsics.checkNotNullExpressionValue(api3, "");
                return configurationRulesManager3.applyDownloadedRules$core_phoneRelease(str, api3);
            }
            Log.debug("Configuration", "Configuration", "Rules URL is empty or null", new Object[0]);
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean isStaleAppIdUpdateRequest(String newAppId, boolean isInternalEvent) {
        if (!isInternalEvent) {
            return false;
        }
        String appIDFromPersistence$core_phoneRelease = this.appIdManager.getAppIDFromPersistence$core_phoneRelease();
        String str = appIDFromPersistence$core_phoneRelease;
        return (str == null || StringsKt.isBlank(str) || Intrinsics.areEqual(newAppId, appIDFromPersistence$core_phoneRelease)) ? false : true;
    }

    @Override // com.adobe.marketing.mobile.Extension
    public final String getVersion() {
        return "3.6.0";
    }

    @Override // com.adobe.marketing.mobile.Extension
    public final String getName() {
        return "com.adobe.module.configuration";
    }

    @Override // com.adobe.marketing.mobile.Extension
    public final String getFriendlyName() {
        return "Configuration";
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RulesSource.values().length];
            try {
                iArr[RulesSource.CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RulesSource.BUNDLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RulesSource.REMOTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
