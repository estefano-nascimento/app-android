package com.adobe.marketing.mobile.services;

import com.adobe.marketing.mobile.services.caching.CacheService;
import com.adobe.marketing.mobile.services.internal.caching.FileCacheService;
import com.adobe.marketing.mobile.services.internal.context.App;
import com.adobe.marketing.mobile.services.ui.AEPUIService;
import com.adobe.marketing.mobile.services.ui.UIService;
import com.adobe.marketing.mobile.services.uri.UriOpening;
import com.adobe.marketing.mobile.services.uri.UriService;

/* JADX INFO: loaded from: classes4.dex */
public class ServiceProvider {
    private DataQueuing dataQueueService;
    private CacheService defaultCacheService;
    private DataStoring defaultDataStoreService;
    private DeviceInfoService defaultDeviceInfoService;
    private Logging defaultLoggingService;
    private NetworkService defaultNetworkService;
    private UIService defaultUIService;
    private UriOpening defaultUriService;
    private AppContextService overrideAppContextService;
    private DeviceInforming overrideDeviceInfoService;
    private Logging overrideLoggingService;
    private Networking overrideNetworkService;

    static class ServiceProviderSingleton {
        private static final ServiceProvider INSTANCE = new ServiceProvider();

        private ServiceProviderSingleton() {
        }
    }

    public static ServiceProvider getInstance() {
        return ServiceProviderSingleton.INSTANCE;
    }

    private ServiceProvider() {
        this.defaultNetworkService = new NetworkService();
        this.defaultDeviceInfoService = new DeviceInfoService();
        this.dataQueueService = new DataQueueService();
        this.defaultDataStoreService = new LocalDataStoreService();
        this.defaultUIService = new AEPUIService();
        this.defaultLoggingService = new AndroidLoggingService();
        this.defaultCacheService = new FileCacheService();
        this.defaultUriService = new UriService();
    }

    public AppContextService getAppContextService() {
        AppContextService appContextService = this.overrideAppContextService;
        return appContextService == null ? App.INSTANCE : appContextService;
    }

    void resetServices() {
        this.defaultDeviceInfoService = new DeviceInfoService();
        this.defaultNetworkService = new NetworkService();
        this.dataQueueService = new DataQueueService();
        this.defaultDataStoreService = new LocalDataStoreService();
        this.defaultLoggingService = new AndroidLoggingService();
        this.defaultUIService = new AEPUIService();
        this.defaultCacheService = new FileCacheService();
        this.defaultUriService = new UriService();
        this.overrideDeviceInfoService = null;
        this.overrideNetworkService = null;
        this.overrideAppContextService = null;
    }

    public void setNetworkService(Networking networking) {
        this.overrideNetworkService = networking;
    }

    public void setLoggingService(Logging logging) {
        this.overrideLoggingService = logging;
    }

    void setDeviceInfoService(DeviceInforming deviceInforming) {
        this.overrideDeviceInfoService = deviceInforming;
    }

    void setAppContextService(AppContextService appContextService) {
        this.overrideAppContextService = appContextService;
    }

    public UriOpening getUriService() {
        return this.defaultUriService;
    }

    public UIService getUIService() {
        return this.defaultUIService;
    }

    public Networking getNetworkService() {
        Networking networking = this.overrideNetworkService;
        return networking == null ? this.defaultNetworkService : networking;
    }

    public Logging getLoggingService() {
        Logging logging = this.overrideLoggingService;
        return logging == null ? this.defaultLoggingService : logging;
    }

    public DeviceInforming getDeviceInfoService() {
        DeviceInforming deviceInforming = this.overrideDeviceInfoService;
        return deviceInforming == null ? this.defaultDeviceInfoService : deviceInforming;
    }

    public DataStoring getDataStoreService() {
        return this.defaultDataStoreService;
    }

    public DataQueuing getDataQueueService() {
        return this.dataQueueService;
    }

    public CacheService getCacheService() {
        return this.defaultCacheService;
    }
}
