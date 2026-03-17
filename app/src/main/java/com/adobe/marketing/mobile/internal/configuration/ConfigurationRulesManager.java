package com.adobe.marketing.mobile.internal.configuration;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngine;
import com.adobe.marketing.mobile.launch.rulesengine.download.RulesLoadResult;
import com.adobe.marketing.mobile.launch.rulesengine.download.RulesLoader;
import com.adobe.marketing.mobile.launch.rulesengine.json.JSONRulesParser;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationRulesManager;", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;", "launchRulesEngine", "<init>", "(Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;)V", "Lcom/adobe/marketing/mobile/launch/rulesengine/download/RulesLoader;", "rulesLoader", "(Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;Lcom/adobe/marketing/mobile/launch/rulesengine/download/RulesLoader;)V", "Lcom/adobe/marketing/mobile/ExtensionApi;", "api", "", "applyBundledRules$core_phoneRelease", "(Lcom/adobe/marketing/mobile/ExtensionApi;)Z", "extensionApi", "applyCachedRules$core_phoneRelease", "", "url", "applyDownloadedRules$core_phoneRelease", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionApi;)Z", "rulesJson", "replaceRules", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "configDataStore", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesEngine;", "Lcom/adobe/marketing/mobile/launch/rulesengine/download/RulesLoader;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConfigurationRulesManager {
    public static final String BUNDLED_RULES_FILE_NAME = "ADBMobileConfig-rules.zip";
    private static final String LOG_TAG = "ConfigurationRulesManager";
    public static final String PERSISTED_RULES_URL = "config.last.rules.url";
    public static final String RULES_CACHE_NAME = "config.rules";
    private final NamedCollection configDataStore;
    private final LaunchRulesEngine launchRulesEngine;
    private final RulesLoader rulesLoader;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigurationRulesManager(LaunchRulesEngine launchRulesEngine) {
        this(launchRulesEngine, new RulesLoader(RULES_CACHE_NAME));
        Intrinsics.checkNotNullParameter(launchRulesEngine, "");
    }

    public ConfigurationRulesManager(LaunchRulesEngine launchRulesEngine, RulesLoader rulesLoader) {
        Intrinsics.checkNotNullParameter(launchRulesEngine, "");
        Intrinsics.checkNotNullParameter(rulesLoader, "");
        this.launchRulesEngine = launchRulesEngine;
        this.rulesLoader = rulesLoader;
        this.configDataStore = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");
    }

    public final boolean applyCachedRules$core_phoneRelease(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "");
        NamedCollection namedCollection = this.configDataStore;
        if (namedCollection == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Cannot load rules from AdobeMobile_ConfigState. Cannot apply cached rules", new Object[0]);
            return false;
        }
        String string = namedCollection.getString(PERSISTED_RULES_URL, null);
        String str = string;
        if (str == null || StringsKt.isBlank(str)) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Persisted rules url is null or empty. Cannot apply cached rules", new Object[0]);
            return false;
        }
        RulesLoadResult rulesLoadResultLoadFromCache = this.rulesLoader.loadFromCache(string);
        Intrinsics.checkNotNullExpressionValue(rulesLoadResultLoadFromCache, "");
        if (rulesLoadResultLoadFromCache.getReason() != RulesLoadResult.Reason.SUCCESS) {
            StringBuilder sb = new StringBuilder("Cannot apply cached rules - ");
            sb.append(rulesLoadResultLoadFromCache.getReason());
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, sb.toString(), new Object[0]);
            return false;
        }
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to replace rules with cached rules", new Object[0]);
        return replaceRules(rulesLoadResultLoadFromCache.getData(), extensionApi);
    }

    public final boolean applyDownloadedRules$core_phoneRelease(final String url, final ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(extensionApi, "");
        NamedCollection namedCollection = this.configDataStore;
        if (namedCollection == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Cannot load rules from AdobeMobile_ConfigState. Cannot apply downloaded rules", new Object[0]);
            return false;
        }
        namedCollection.setString(PERSISTED_RULES_URL, url);
        this.rulesLoader.loadFromUrl(url, new AdobeCallback() { // from class: com.adobe.marketing.mobile.internal.configuration.ConfigurationRulesManager$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                ConfigurationRulesManager.applyDownloadedRules$lambda$0(url, this, extensionApi, (RulesLoadResult) obj);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyDownloadedRules$lambda$0(String str, ConfigurationRulesManager configurationRulesManager, ExtensionApi extensionApi, RulesLoadResult rulesLoadResult) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(configurationRulesManager, "");
        Intrinsics.checkNotNullParameter(extensionApi, "");
        RulesLoadResult.Reason reason = rulesLoadResult.getReason();
        Intrinsics.checkNotNullExpressionValue(reason, "");
        StringBuilder sb = new StringBuilder("Rule Download result: ");
        sb.append(reason);
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, sb.toString(), new Object[0]);
        if (reason != RulesLoadResult.Reason.NOT_MODIFIED) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to replace rules with downloaded rules.", new Object[0]);
            configurationRulesManager.replaceRules(rulesLoadResult.getData(), extensionApi);
        } else {
            StringBuilder sb2 = new StringBuilder("Rules from ");
            sb2.append(str);
            sb2.append(" have not been modified. Will not apply rules.");
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, sb2.toString(), new Object[0]);
        }
    }

    public final boolean applyBundledRules$core_phoneRelease(ExtensionApi api) {
        Intrinsics.checkNotNullParameter(api, "");
        RulesLoadResult rulesLoadResultLoadFromAsset = this.rulesLoader.loadFromAsset(BUNDLED_RULES_FILE_NAME);
        Intrinsics.checkNotNullExpressionValue(rulesLoadResultLoadFromAsset, "");
        if (rulesLoadResultLoadFromAsset.getReason() != RulesLoadResult.Reason.SUCCESS) {
            StringBuilder sb = new StringBuilder("Cannot apply bundled rules - ");
            sb.append(rulesLoadResultLoadFromAsset.getReason());
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, sb.toString(), new Object[0]);
            return false;
        }
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to replace rules with bundled rules", new Object[0]);
        return replaceRules(rulesLoadResultLoadFromAsset.getData(), api);
    }

    private final boolean replaceRules(String rulesJson, ExtensionApi extensionApi) {
        if (rulesJson == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Rules file content is null. Cannot apply new rules.", new Object[0]);
            return false;
        }
        List<LaunchRule> list = JSONRulesParser.parse(rulesJson, extensionApi);
        if (list == null) {
            Log.debug(ConfigurationExtension.TAG, LOG_TAG, "Parsed rules are null. Cannot apply new rules.", new Object[0]);
            return false;
        }
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Replacing rules.", new Object[0]);
        this.launchRulesEngine.replaceRules(list);
        return true;
    }
}
