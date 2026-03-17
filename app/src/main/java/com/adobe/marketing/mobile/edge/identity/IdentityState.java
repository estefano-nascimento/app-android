package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class IdentityState {
    private static final String LOG_SOURCE = "IdentityState";
    private boolean hasBooted;
    private IdentityProperties identityProperties;
    private final IdentityStorageManager identityStorageManager;

    IdentityState() {
        this(new IdentityStorageManager(ServiceProvider.getInstance().getDataStoreService()));
    }

    IdentityState(IdentityStorageManager identityStorageManager) {
        this.identityStorageManager = identityStorageManager;
        IdentityProperties identityPropertiesLoadPropertiesFromPersistence = identityStorageManager.loadPropertiesFromPersistence();
        this.identityProperties = identityPropertiesLoadPropertiesFromPersistence == null ? new IdentityProperties() : identityPropertiesLoadPropertiesFromPersistence;
    }

    boolean bootupIfReady(SharedStateCallback sharedStateCallback) {
        if (this.hasBooted) {
            return true;
        }
        if (this.identityProperties.getECID() == null) {
            SharedStateResult sharedState = sharedStateCallback.getSharedState(EventHubConstants.NAME, null);
            if (sharedState == null || sharedState.getStatus() != SharedStateStatus.SET) {
                return false;
            }
            ECID ecidLoadEcidFromDirectIdentityPersistence = this.identityStorageManager.loadEcidFromDirectIdentityPersistence();
            if (ecidLoadEcidFromDirectIdentityPersistence != null) {
                this.identityProperties.setECID(ecidLoadEcidFromDirectIdentityPersistence);
                StringBuilder sb = new StringBuilder("On bootup Loading ECID from direct Identity extension '");
                sb.append(ecidLoadEcidFromDirectIdentityPersistence);
                sb.append("'");
                Log.debug("EdgeIdentity", LOG_SOURCE, sb.toString(), new Object[0]);
            } else if (isIdentityDirectRegistered(sharedState.getValue())) {
                SharedStateResult sharedState2 = sharedStateCallback.getSharedState(MobileIdentitiesProvider.SharedStateKeys.Identity.EXTENSION_NAME, null);
                if (sharedState2 == null || sharedState2.getStatus() != SharedStateStatus.SET) {
                    Log.debug("EdgeIdentity", LOG_SOURCE, "On bootup direct Identity extension is registered, waiting for its state change.", new Object[0]);
                    return false;
                }
                handleECIDFromIdentityDirect(EventUtils.getECID(sharedState2.getValue()));
            } else {
                this.identityProperties.setECID(new ECID());
                StringBuilder sb2 = new StringBuilder("Generating new ECID on bootup '");
                sb2.append(this.identityProperties.getECID().toString());
                sb2.append("'");
                Log.debug("EdgeIdentity", LOG_SOURCE, sb2.toString(), new Object[0]);
            }
            this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
        }
        this.hasBooted = true;
        Log.debug("EdgeIdentity", LOG_SOURCE, "Edge Identity has successfully booted up", new Object[0]);
        sharedStateCallback.createXDMSharedState(this.identityProperties.toXDMData(), null);
        return this.hasBooted;
    }

    void resetIdentifiers() {
        IdentityProperties identityProperties = new IdentityProperties();
        this.identityProperties = identityProperties;
        identityProperties.setECID(new ECID());
        this.identityProperties.setECIDSecondary(null);
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
    }

    void updateCustomerIdentifiers(IdentityMap identityMap) {
        this.identityProperties.updateCustomerIdentifiers(identityMap);
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
    }

    void removeCustomerIdentifiers(IdentityMap identityMap) {
        this.identityProperties.removeCustomerIdentifiers(identityMap);
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
    }

    void updateAdvertisingIdentifier(Event event, SharedStateCallback sharedStateCallback) {
        String adId = EventUtils.getAdId(event);
        if (this.identityProperties == null) {
            this.identityProperties = new IdentityProperties();
        }
        String adId2 = this.identityProperties.getAdId();
        if (adId2 == null) {
            adId2 = "";
        }
        if (adId2.equals(adId)) {
            return;
        }
        this.identityProperties.setAdId(adId);
        if (adId.isEmpty() || adId2.isEmpty()) {
            dispatchAdIdConsentRequestEvent(adId.isEmpty() ? "n" : "y");
        }
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
        sharedStateCallback.createXDMSharedState(this.identityProperties.toXDMData(), event);
    }

    boolean updateLegacyExperienceCloudId(ECID ecid) {
        ECID ecid2 = this.identityProperties.getECID();
        ECID eCIDSecondary = this.identityProperties.getECIDSecondary();
        if (ecid != null && (ecid.equals(ecid2) || ecid.equals(eCIDSecondary))) {
            return false;
        }
        if (ecid == null && eCIDSecondary == null) {
            return false;
        }
        this.identityProperties.setECIDSecondary(ecid);
        this.identityStorageManager.savePropertiesToPersistence(this.identityProperties);
        StringBuilder sb = new StringBuilder("Identity direct ECID updated to '");
        sb.append(ecid);
        sb.append("', updating the IdentityMap");
        Log.debug("EdgeIdentity", LOG_SOURCE, sb.toString(), new Object[0]);
        return true;
    }

    private void handleECIDFromIdentityDirect(ECID ecid) {
        if (ecid != null) {
            this.identityProperties.setECID(ecid);
            StringBuilder sb = new StringBuilder("Identity direct ECID '");
            sb.append(ecid);
            sb.append("' was migrated to Edge Identity, updating the IdentityMap");
            Log.debug("EdgeIdentity", LOG_SOURCE, sb.toString(), new Object[0]);
            return;
        }
        this.identityProperties.setECID(new ECID());
        StringBuilder sb2 = new StringBuilder("Identity direct ECID is null, generating new ECID '");
        sb2.append(this.identityProperties.getECID());
        sb2.append("', updating the IdentityMap");
        Log.debug("EdgeIdentity", LOG_SOURCE, sb2.toString(), new Object[0]);
    }

    private boolean isIdentityDirectRegistered(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        return !MapUtils.isNullOrEmpty(DataReader.optTypedMap(Object.class, DataReader.optTypedMap(Object.class, map, EventHubConstants.EventDataKeys.EXTENSIONS, null), MobileIdentitiesProvider.SharedStateKeys.Identity.EXTENSION_NAME, null));
    }

    private Map<String, Object> buildConsentAdIdRequestData(String str) {
        HashMap map = new HashMap();
        map.put("val", str);
        map.put("idType", "GAID");
        HashMap map2 = new HashMap();
        map2.put("adID", map);
        HashMap map3 = new HashMap();
        map3.put("consents", map2);
        return map3;
    }

    private void dispatchAdIdConsentRequestEvent(String str) {
        MobileCore.dispatchEvent(new Event.Builder("Consent Update Request for Ad ID", EventType.CONSENT, EventSource.UPDATE_CONSENT).setEventData(buildConsentAdIdRequestData(str)).build());
    }

    IdentityProperties getIdentityProperties() {
        return this.identityProperties;
    }
}
