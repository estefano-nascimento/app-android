package com.adobe.marketing.mobile.identity;

import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.identity.IdentityConstants;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class ConfigurationSharedStateIdentity {
    private final String experienceCloudServer;
    private final String orgID;
    private final MobilePrivacyStatus privacyStatus;

    ConfigurationSharedStateIdentity(Map<String, Object> map) {
        this.orgID = DataReader.optString(map, MobileIdentitiesProvider.SharedStateKeys.Configuration.CONFIG_EXPERIENCE_CLOUD_ORG_ID, null);
        String strOptString = DataReader.optString(map, "experienceCloud.server", "dpm.demdex.net");
        this.experienceCloudServer = StringUtils.isNullOrEmpty(strOptString) ? "dpm.demdex.net" : strOptString;
        this.privacyStatus = MobilePrivacyStatus.fromString(DataReader.optString(map, "global.privacy", IdentityConstants.Defaults.DEFAULT_MOBILE_PRIVACY.getValue()));
    }

    final boolean canSyncIdentifiersWithCurrentConfiguration() {
        return (StringUtils.isNullOrEmpty(this.orgID) || this.privacyStatus == MobilePrivacyStatus.OPT_OUT) ? false : true;
    }

    final MobilePrivacyStatus getPrivacyStatus() {
        return this.privacyStatus;
    }

    final String getOrgID() {
        return this.orgID;
    }

    final String getExperienceCloudServer() {
        return this.experienceCloudServer;
    }
}
