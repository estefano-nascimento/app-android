package com.adobe.marketing.mobile.internal.configuration;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/AppIdManager;", "", "<init>", "()V", "", "getAppIDFromManifest", "()Ljava/lang/String;", "getAppIDFromPersistence$core_phoneRelease", "loadAppId$core_phoneRelease", "", "removeAppIdFromPersistence$core_phoneRelease", RemoteConfigConstants.RequestFieldKey.APP_ID, "saveAppIdToPersistence$core_phoneRelease", "(Ljava/lang/String;)V", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "configStateStoreCollection", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AppIdManager {
    private static final String LOG_TAG = "AppIdManager";
    private final NamedCollection configStateStoreCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection("AdobeMobile_ConfigState");

    public final void saveAppIdToPersistence$core_phoneRelease(String appId) {
        Intrinsics.checkNotNullParameter(appId, "");
        if (StringsKt.isBlank(appId)) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to set empty App Id into persistence.", new Object[0]);
            return;
        }
        NamedCollection namedCollection = this.configStateStoreCollection;
        if (namedCollection != null) {
            namedCollection.setString(ConfigurationStateManager.PERSISTED_APPID, appId);
        }
    }

    public final void removeAppIdFromPersistence$core_phoneRelease() {
        Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Attempting to set empty App Id into persistence.", new Object[0]);
        NamedCollection namedCollection = this.configStateStoreCollection;
        if (namedCollection != null) {
            namedCollection.remove(ConfigurationStateManager.PERSISTED_APPID);
        }
    }

    public final String loadAppId$core_phoneRelease() {
        String appIDFromPersistence$core_phoneRelease = getAppIDFromPersistence$core_phoneRelease();
        if (appIDFromPersistence$core_phoneRelease != null) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Retrieved AppId from persistence.", new Object[0]);
        }
        if (appIDFromPersistence$core_phoneRelease == null && (appIDFromPersistence$core_phoneRelease = getAppIDFromManifest()) != null) {
            Log.trace(ConfigurationExtension.TAG, LOG_TAG, "Retrieved AppId from manifest.", new Object[0]);
            saveAppIdToPersistence$core_phoneRelease(appIDFromPersistence$core_phoneRelease);
        }
        return appIDFromPersistence$core_phoneRelease;
    }

    public final String getAppIDFromPersistence$core_phoneRelease() {
        NamedCollection namedCollection = this.configStateStoreCollection;
        if (namedCollection != null) {
            return namedCollection.getString(ConfigurationStateManager.PERSISTED_APPID, null);
        }
        return null;
    }

    private final String getAppIDFromManifest() {
        return ServiceProvider.getInstance().getDeviceInfoService().getPropertyFromManifest(ConfigurationStateManager.CONFIG_MANIFEST_APPID_KEY);
    }
}
