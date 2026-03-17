package com.adobe.marketing.mobile.internal.configuration;

import com.adobe.marketing.mobile.internal.util.FileUtils;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.File;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000f2\u0006\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001d\u0010\u0011J'\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0011J\u001d\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0000¢\u0006\u0004\b\u001f\u0010\u0017J3\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0000¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\t2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000fH\u0000¢\u0006\u0004\b#\u0010$J;\u0010'\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\r2\"\u0010&\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000f\u0012\u0004\u0012\u00020\t0%H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\rH\u0000¢\u0006\u0004\b*\u0010\u001bJ\u0017\u0010+\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b+\u0010\u001bJ%\u0010,\u001a\u00020\t2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0000¢\u0006\u0004\b,\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R.\u00103\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010.8\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b3\u00101\u0012\u0004\b5\u0010\u000b\u001a\u0004\b4\u0010\u0017R@\u00107\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f8\u0001@BX\u0081\u000e¢\u0006\f\n\u0004\b7\u00101\u001a\u0004\b8\u0010\u0017R\"\u00109\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010.8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b9\u00101R\"\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010.8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b:\u00101"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationStateManager;", "", "Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;", "appIdManager", "<init>", "(Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;)V", "Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationDownloader;", "configDownloader", "(Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationDownloader;)V", "", "clearProgrammaticConfig$core_phoneRelease", "()V", "computeEnvironmentAwareConfig", "", "filePath", "", "getConfigFromFile$core_phoneRelease", "(Ljava/lang/String;)Ljava/util/Map;", "baseKey", "environment", "getKeyForEnvironment", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getPersistedProgrammaticConfig", "()Ljava/util/Map;", RemoteConfigConstants.RequestFieldKey.APP_ID, "", "hasConfigExpired$core_phoneRelease", "(Ljava/lang/String;)Z", "bundledConfigFileName", "loadBundledConfig$core_phoneRelease", "loadCachedConfig", "loadInitialConfig$core_phoneRelease", ConfigurationDownloader.CONFIG_CACHE_NAME, "mapToEnvironmentAwareKeys$core_phoneRelease", "(Ljava/util/Map;)Ljava/util/Map;", "replaceConfiguration$core_phoneRelease", "(Ljava/util/Map;)V", "Lkotlin/Function1;", "completion", "updateConfigWithAppId$core_phoneRelease", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "fileAssetName", "updateConfigWithFileAsset$core_phoneRelease", "updateConfigWithFilePath$core_phoneRelease", "updateProgrammaticConfig$core_phoneRelease", "Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;", "", "Ljava/util/Date;", "configDownloadMap", "Ljava/util/Map;", "Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationDownloader;", "currentConfiguration", "getCurrentConfiguration$core_phoneRelease", "getCurrentConfiguration$core_phoneRelease$annotations", "p0", "environmentAwareConfiguration", "getEnvironmentAwareConfiguration$core_phoneRelease", "programmaticConfiguration", "unmergedConfiguration", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConfigurationStateManager {
    private static final String BUILD_ENVIRONMENT = "build.environment";
    private static final long CONFIGURATION_TTL_MS = 15000;
    private static final String CONFIGURATION_URL_BASE = "https://assets.adobedtm.com/%s.json";
    public static final String CONFIG_BUNDLED_FILE_NAME = "ADBMobileConfig.json";
    public static final String CONFIG_MANIFEST_APPID_KEY = "ADBMobileAppID";
    public static final String DATASTORE_KEY = "AdobeMobile_ConfigState";
    private static final String ENVIRONMENT_PREFIX_DELIMITER = "__";
    private static final String LOG_TAG = "ConfigurationStateManager";
    public static final String PERSISTED_APPID = "config.appID";
    public static final String PERSISTED_OVERRIDDEN_CONFIG = "config.overridden.map";
    private final AppIdManager appIdManager;
    private final Map<String, Date> configDownloadMap;
    private final ConfigurationDownloader configDownloader;
    private final Map<String, Object> currentConfiguration;
    private Map<String, ? extends Object> environmentAwareConfiguration;
    private final Map<String, Object> programmaticConfiguration;
    private final Map<String, Object> unmergedConfiguration;

    public static /* synthetic */ void getCurrentConfiguration$core_phoneRelease$annotations() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigurationStateManager(AppIdManager appIdManager) {
        this(appIdManager, new ConfigurationDownloader());
        Intrinsics.checkNotNullParameter(appIdManager, "");
    }

    public ConfigurationStateManager(AppIdManager appIdManager, ConfigurationDownloader configurationDownloader) {
        Intrinsics.checkNotNullParameter(appIdManager, "");
        Intrinsics.checkNotNullParameter(configurationDownloader, "");
        this.unmergedConfiguration = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.programmaticConfiguration = linkedHashMap;
        this.currentConfiguration = new LinkedHashMap();
        this.environmentAwareConfiguration = MapsKt.emptyMap();
        this.configDownloadMap = new LinkedHashMap();
        this.appIdManager = appIdManager;
        this.configDownloader = configurationDownloader;
        Map<String, Object> persistedProgrammaticConfig = getPersistedProgrammaticConfig();
        if (persistedProgrammaticConfig != null) {
            linkedHashMap.putAll(persistedProgrammaticConfig);
        }
    }

    public final Map<String, Object> loadInitialConfig$core_phoneRelease() {
        Map<String, Object> mapLoadBundledConfig$core_phoneRelease;
        this.currentConfiguration.clear();
        String strLoadAppId$core_phoneRelease = this.appIdManager.loadAppId$core_phoneRelease();
        String str = strLoadAppId$core_phoneRelease;
        if (str == null || str.length() == 0) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "AppID from persistence and manifest is null.", new Object[0]);
            mapLoadBundledConfig$core_phoneRelease = loadBundledConfig$core_phoneRelease(CONFIG_BUNDLED_FILE_NAME);
        } else {
            mapLoadBundledConfig$core_phoneRelease = loadCachedConfig(strLoadAppId$core_phoneRelease);
            if (mapLoadBundledConfig$core_phoneRelease == null) {
                mapLoadBundledConfig$core_phoneRelease = loadBundledConfig$core_phoneRelease(CONFIG_BUNDLED_FILE_NAME);
            }
        }
        replaceConfiguration$core_phoneRelease(mapLoadBundledConfig$core_phoneRelease);
        return this.environmentAwareConfiguration;
    }

    public final Map<String, Object> loadBundledConfig$core_phoneRelease(String bundledConfigFileName) {
        Intrinsics.checkNotNullParameter(bundledConfigFileName, "");
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to load bundled config.", new Object[0]);
        String asString = StreamUtils.readAsString(ServiceProvider.getInstance().getDeviceInfoService().getAsset(bundledConfigFileName));
        String str = asString;
        if (str == null || str.length() == 0) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Bundled config asset is not present/is empty. Cannot load bundled config.", new Object[0]);
            return null;
        }
        try {
            return JSONExtensionsKt.toMap(new JSONObject(new JSONTokener(asString)));
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("Failed to load bundled config ");
            sb.append(e);
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, sb.toString(), new Object[0]);
            return null;
        }
    }

    public final boolean updateConfigWithFileAsset$core_phoneRelease(String fileAssetName) {
        Intrinsics.checkNotNullParameter(fileAssetName, "");
        Map<String, Object> mapLoadBundledConfig$core_phoneRelease = loadBundledConfig$core_phoneRelease(fileAssetName);
        if (mapLoadBundledConfig$core_phoneRelease == null || mapLoadBundledConfig$core_phoneRelease.isEmpty()) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Empty configuration found when processing JSON string.", new Object[0]);
            return false;
        }
        replaceConfiguration$core_phoneRelease(mapLoadBundledConfig$core_phoneRelease);
        return true;
    }

    public final boolean updateConfigWithFilePath$core_phoneRelease(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "");
        Map<String, Object> configFromFile$core_phoneRelease = getConfigFromFile$core_phoneRelease(filePath);
        if (configFromFile$core_phoneRelease == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Unable to read config from provided file (content is invalid)", new Object[0]);
            return false;
        }
        replaceConfiguration$core_phoneRelease(configFromFile$core_phoneRelease);
        return true;
    }

    public final Map<String, Object> getConfigFromFile$core_phoneRelease(String filePath) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(filePath, "");
        String asString = FileUtils.readAsString(new File(filePath));
        String str = asString;
        if (str == null || str.length() == 0) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Empty configuration from file path while configuring with file path.", new Object[0]);
            return null;
        }
        try {
            map = JSONExtensionsKt.toMap(new JSONObject(new JSONTokener(asString)));
        } catch (JSONException unused) {
            Log.warning(ConfigurationExtension.TAG, LOG_TAG, "Failed to parse JSON config from file while configuring with file path.", new Object[0]);
            map = null;
        }
        if (map != null && !map.isEmpty()) {
            return map;
        }
        Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Empty configuration found when processing JSON string.", new Object[0]);
        return null;
    }

    private final Map<String, Object> getPersistedProgrammaticConfig() {
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
        Intrinsics.checkNotNullExpressionValue(namedCollection, "");
        String string = namedCollection.getString("config.overridden.map", null);
        String str = string;
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(new JSONTokener(string));
                Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Loaded persisted programmatic Configuration", new Object[0]);
                return JSONExtensionsKt.toMap(jSONObject);
            } catch (JSONException e) {
                StringBuilder sb = new StringBuilder("Unable to parse the Configuration from JSON Object. Exception: (");
                sb.append(e);
                sb.append(')');
                Log.debug(ConfigurationExtension.TAG, LOG_TAG, sb.toString(), new Object[0]);
            }
        }
        return null;
    }

    private final Map<String, Object> loadCachedConfig(String appId) {
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to load cached config.", new Object[0]);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(CONFIGURATION_URL_BASE, Arrays.copyOf(new Object[]{appId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        CacheResult cacheResult = ServiceProvider.getInstance().getCacheService().get(ConfigurationDownloader.CONFIG_CACHE_NAME, str);
        String asString = StreamUtils.readAsString(cacheResult != null ? cacheResult.getData() : null);
        String str2 = asString;
        if (str2 == null || str2.length() == 0) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Cached config is null/empty.", new Object[0]);
            return null;
        }
        try {
            return JSONExtensionsKt.toMap(new JSONObject(new JSONTokener(asString)));
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("Failed to load cached config ");
            sb.append(e);
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, sb.toString(), new Object[0]);
            return null;
        }
    }

    public final void updateConfigWithAppId$core_phoneRelease(final String appId, final Function1<? super Map<String, ? extends Object>, Unit> completion) {
        Intrinsics.checkNotNullParameter(appId, "");
        Intrinsics.checkNotNullParameter(completion, "");
        if (StringsKt.isBlank(appId)) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to set empty App Id into persistence.", new Object[0]);
            return;
        }
        this.appIdManager.saveAppIdToPersistence$core_phoneRelease(appId);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(CONFIGURATION_URL_BASE, Arrays.copyOf(new Object[]{appId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        this.configDownloader.download(str, new Function1<Map<String, ? extends Object>, Unit>() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationStateManager$updateConfigWithAppId$1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map) {
                invoke2(map);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Map<String, ? extends Object> map) {
                if (map != null) {
                    this.this$0.replaceConfiguration$core_phoneRelease(map);
                    this.this$0.configDownloadMap.put(appId, new Date());
                    completion.invoke(this.this$0.getEnvironmentAwareConfiguration$core_phoneRelease());
                    return;
                }
                completion.invoke(null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public final void clearProgrammaticConfig$core_phoneRelease() {
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
        Intrinsics.checkNotNullExpressionValue(namedCollection, "");
        namedCollection.remove("config.overridden.map");
        this.programmaticConfiguration.clear();
        this.currentConfiguration.clear();
        this.currentConfiguration.putAll(this.unmergedConfiguration);
        computeEnvironmentAwareConfig();
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Cleared programmatic configuration.", new Object[0]);
    }

    public final void replaceConfiguration$core_phoneRelease(Map<String, ? extends Object> config) {
        this.unmergedConfiguration.clear();
        if (config != null) {
            this.unmergedConfiguration.putAll(config);
        }
        this.currentConfiguration.clear();
        this.currentConfiguration.putAll(this.unmergedConfiguration);
        this.currentConfiguration.putAll(this.programmaticConfiguration);
        computeEnvironmentAwareConfig();
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Replaced configuration.", new Object[0]);
    }

    public final void updateProgrammaticConfig$core_phoneRelease(Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(config, "");
        this.programmaticConfiguration.putAll(mapToEnvironmentAwareKeys$core_phoneRelease(config));
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
        Intrinsics.checkNotNullExpressionValue(namedCollection, "");
        String string = new JSONObject(this.programmaticConfiguration).toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        namedCollection.setString("config.overridden.map", string);
        this.currentConfiguration.putAll(this.programmaticConfiguration);
        computeEnvironmentAwareConfig();
        Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Updated programmatic configuration.", new Object[0]);
    }

    public final boolean hasConfigExpired$core_phoneRelease(String appId) {
        Intrinsics.checkNotNullParameter(appId, "");
        Date date = this.configDownloadMap.get(appId);
        return date == null || new Date(date.getTime() + 15000).compareTo(new Date()) < 0;
    }

    private final void computeEnvironmentAwareConfig() {
        Object obj = this.currentConfiguration.get(BUILD_ENVIRONMENT);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = this.currentConfiguration.entrySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) ((Map.Entry) it.next()).getKey();
            if (!StringsKt.startsWith$default(str2, ENVIRONMENT_PREFIX_DELIMITER, false, 2, (Object) null)) {
                String keyForEnvironment = getKeyForEnvironment(str2, str);
                if (this.currentConfiguration.get(keyForEnvironment) == null) {
                    keyForEnvironment = str2;
                }
                Object obj2 = this.currentConfiguration.get(keyForEnvironment);
                if (obj2 != null) {
                    linkedHashMap.put(str2, obj2);
                }
            }
        }
        this.environmentAwareConfiguration = linkedHashMap;
    }

    public final Map<String, Object> mapToEnvironmentAwareKeys$core_phoneRelease(Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(config, "");
        Object obj = this.currentConfiguration.get(BUILD_ENVIRONMENT);
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return config;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = config.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            String keyForEnvironment = getKeyForEnvironment(str2, str);
            if (this.currentConfiguration.get(keyForEnvironment) != null) {
                str2 = keyForEnvironment;
            }
            linkedHashMap.put(str2, entry.getValue());
        }
        return linkedHashMap;
    }

    private final String getKeyForEnvironment(String baseKey, String environment) {
        if (environment.length() == 0) {
            return baseKey;
        }
        StringBuilder sb = new StringBuilder(ENVIRONMENT_PREFIX_DELIMITER);
        sb.append(environment);
        sb.append(ENVIRONMENT_PREFIX_DELIMITER);
        sb.append(baseKey);
        return sb.toString();
    }

    public final Map<String, Object> getEnvironmentAwareConfiguration$core_phoneRelease() {
        return this.environmentAwareConfiguration;
    }

    public final Map<String, Object> getCurrentConfiguration$core_phoneRelease() {
        return this.currentConfiguration;
    }
}
