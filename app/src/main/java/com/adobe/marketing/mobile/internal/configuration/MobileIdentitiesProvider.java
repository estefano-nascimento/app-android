package com.adobe.marketing.mobile.internal.configuration;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.VisitorID;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.adobe.marketing.mobile.internal.util.VisitorIDSerializer;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0019\bÀ\u0002\u0018\u00002\u00020\u0001:\u000201B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\nJ)\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0014\u0010 \u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010!\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0014\u0010\"\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010#\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u0014\u0010$\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0014\u0010%\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0014\u0010&\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0014\u0010'\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u0014\u0010(\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u0014\u0010)\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u001cR\u0014\u0010*\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u001cR\u0014\u0010+\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\u001cR\u0014\u0010,\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u001cR\u0014\u0010-\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u001cR\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/Event;", "event", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "", "collectSdkIdentifiers$core_phoneRelease", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)Ljava/lang/String;", "", "Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider$ID;", "getAnalyticsIdentifiers", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)Ljava/util/List;", "getAudienceIdentifiers", "getCompanyContext", "name", "Lcom/adobe/marketing/mobile/SharedStateResult;", "getSharedState", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)Lcom/adobe/marketing/mobile/SharedStateResult;", "getTargetIdentifiers", "getVisitorIdentifiers", "sharedState", "", "isSharedStateSet", "(Lcom/adobe/marketing/mobile/SharedStateResult;)Z", "JSON_KEY_COMPANY_CONTEXTS", "Ljava/lang/String;", "JSON_KEY_NAMESPACE", "JSON_KEY_TYPE", "JSON_KEY_USERS", "JSON_KEY_USER_IDS", "JSON_KEY_VALUE", "JSON_VALUE_NAMESPACE_ANALYTICS_AID", "JSON_VALUE_NAMESPACE_AUDIENCE_UUID", "JSON_VALUE_NAMESPACE_COMPANY_CONTEXTS", "JSON_VALUE_NAMESPACE_MCID", "JSON_VALUE_NAMESPACE_MCPNS_DPID", "JSON_VALUE_NAMESPACE_TARGET_THIRD_PARTY_ID", "JSON_VALUE_NAMESPACE_TARGET_TNTID", "JSON_VALUE_NAMESPACE_USER_IDENTIFIER", "JSON_VALUE_TYPE_ANALYTICS", "JSON_VALUE_TYPE_INTEGRATION_CODE", "JSON_VALUE_TYPE_NAMESPACE_ID", "JSON_VALUE_TYPE_TARGET", "REQUIRED_READY_EXTENSIONS", "Ljava/util/List;", "ID", "SharedStateKeys"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MobileIdentitiesProvider {
    private static final String JSON_KEY_COMPANY_CONTEXTS = "companyContexts";
    private static final String JSON_KEY_NAMESPACE = "namespace";
    private static final String JSON_KEY_TYPE = "type";
    private static final String JSON_KEY_USERS = "users";
    private static final String JSON_KEY_USER_IDS = "userIDs";
    private static final String JSON_KEY_VALUE = "value";
    private static final String JSON_VALUE_NAMESPACE_ANALYTICS_AID = "AVID";
    private static final String JSON_VALUE_NAMESPACE_AUDIENCE_UUID = "0";
    private static final String JSON_VALUE_NAMESPACE_COMPANY_CONTEXTS = "imsOrgID";
    private static final String JSON_VALUE_NAMESPACE_MCID = "4";
    private static final String JSON_VALUE_NAMESPACE_MCPNS_DPID = "20919";
    private static final String JSON_VALUE_NAMESPACE_TARGET_THIRD_PARTY_ID = "3rdpartyid";
    private static final String JSON_VALUE_NAMESPACE_TARGET_TNTID = "tntid";
    private static final String JSON_VALUE_NAMESPACE_USER_IDENTIFIER = "vid";
    private static final String JSON_VALUE_TYPE_ANALYTICS = "analytics";
    private static final String JSON_VALUE_TYPE_INTEGRATION_CODE = "integrationCode";
    private static final String JSON_VALUE_TYPE_NAMESPACE_ID = "namespaceId";
    private static final String JSON_VALUE_TYPE_TARGET = "target";
    public static final MobileIdentitiesProvider INSTANCE = new MobileIdentitiesProvider();
    private static final List<String> REQUIRED_READY_EXTENSIONS = CollectionsKt.listOf((Object[]) new String[]{SharedStateKeys.Analytics.EXTENSION_NAME, SharedStateKeys.Audience.EXTENSION_NAME, "com.adobe.module.configuration", SharedStateKeys.Target.EXTENSION_NAME, SharedStateKeys.Identity.EXTENSION_NAME});

    private MobileIdentitiesProvider() {
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider$SharedStateKeys;", "", "<init>", "()V", "Analytics", "Audience", ConfigurationExtension.TAG, "Identity", "Target"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SharedStateKeys {
        public static final SharedStateKeys INSTANCE = new SharedStateKeys();

        private SharedStateKeys() {
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider$SharedStateKeys$Analytics;", "", "<init>", "()V", "", "ANALYTICS_ID", "Ljava/lang/String;", "EXTENSION_NAME", "VISITOR_IDENTIFIER"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Analytics {
            public static final String ANALYTICS_ID = "aid";
            public static final String EXTENSION_NAME = "com.adobe.module.analytics";
            public static final Analytics INSTANCE = new Analytics();
            public static final String VISITOR_IDENTIFIER = "vid";

            private Analytics() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider$SharedStateKeys$Audience;", "", "<init>", "()V", "", "DPID", "Ljava/lang/String;", "DPUUID", "EXTENSION_NAME", "UUID"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Audience {
            public static final String DPID = "dpid";
            public static final String DPUUID = "dpuuid";
            public static final String EXTENSION_NAME = "com.adobe.module.audience";
            public static final Audience INSTANCE = new Audience();
            public static final String UUID = "uuid";

            private Audience() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider$SharedStateKeys$Identity;", "", "<init>", "()V", "", "ADVERTISING_IDENTIFIER", "Ljava/lang/String;", "EXTENSION_NAME", "MID", "PUSH_IDENTIFIER", "VISITOR_IDS_LIST"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Identity {
            public static final String ADVERTISING_IDENTIFIER = "advertisingidentifier";
            public static final String EXTENSION_NAME = "com.adobe.module.identity";
            public static final Identity INSTANCE = new Identity();
            public static final String MID = "mid";
            public static final String PUSH_IDENTIFIER = "pushidentifier";
            public static final String VISITOR_IDS_LIST = "visitoridslist";

            private Identity() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider$SharedStateKeys$Target;", "", "<init>", "()V", "", "EXTENSION_NAME", "Ljava/lang/String;", MigrationConstants.V5.Target.THIRD_PARTY_ID, MigrationConstants.V5.Target.TNT_ID}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Target {
            public static final String EXTENSION_NAME = "com.adobe.module.target";
            public static final Target INSTANCE = new Target();
            public static final String THIRD_PARTY_ID = "thirdpartyid";
            public static final String TNT_ID = "tntid";

            private Target() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider$SharedStateKeys$Configuration;", "", "<init>", "()V", "", "CONFIG_EXPERIENCE_CLOUD_ORG_ID", "Ljava/lang/String;", "EXTENSION_NAME"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class Configuration {
            public static final String CONFIG_EXPERIENCE_CLOUD_ORG_ID = "experienceCloud.org";
            public static final String EXTENSION_NAME = "com.adobe.module.configuration";
            public static final Configuration INSTANCE = new Configuration();

            private Configuration() {
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider$ID;", "", "", MobileIdentitiesProvider.JSON_KEY_NAMESPACE, "value", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adobe/marketing/mobile/internal/configuration/MobileIdentitiesProvider$ID;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNamespace", "getType", "getValue"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final /* data */ class ID {
        private final String namespace;
        private final String type;
        private final String value;

        public ID(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.namespace = str;
            this.value = str2;
            this.type = str3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ID(namespace=");
            sb.append(this.namespace);
            sb.append(", value=");
            sb.append(this.value);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((this.namespace.hashCode() * 31) + this.value.hashCode()) * 31) + this.type.hashCode();
        }

        public final String getValue() {
            return this.value;
        }

        public final String getType() {
            return this.type;
        }

        public final String getNamespace() {
            return this.namespace;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ID)) {
                return false;
            }
            ID id = (ID) other;
            return Intrinsics.areEqual(this.namespace, id.namespace) && Intrinsics.areEqual(this.value, id.value) && Intrinsics.areEqual(this.type, id.type);
        }

        public final ID copy(String namespace, String value, String type) {
            Intrinsics.checkNotNullParameter(namespace, "");
            Intrinsics.checkNotNullParameter(value, "");
            Intrinsics.checkNotNullParameter(type, "");
            return new ID(namespace, value, type);
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNamespace() {
            return this.namespace;
        }

        public static /* synthetic */ ID copy$default(ID id, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = id.namespace;
            }
            if ((i & 2) != 0) {
                str2 = id.value;
            }
            if ((i & 4) != 0) {
                str3 = id.type;
            }
            return id.copy(str, str2, str3);
        }
    }

    public final String collectSdkIdentifiers$core_phoneRelease(Event event, ExtensionApi extensionApi) {
        String string;
        Intrinsics.checkNotNullParameter(event, "");
        Intrinsics.checkNotNullParameter(extensionApi, "");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getAnalyticsIdentifiers(event, extensionApi));
        arrayList.addAll(getAudienceIdentifiers(event, extensionApi));
        arrayList.addAll(getVisitorIdentifiers(event, extensionApi));
        arrayList.addAll(getTargetIdentifiers(event, extensionApi));
        ArrayList<ID> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (ID id : arrayList2) {
            arrayList3.add(MapsKt.mapOf(TuplesKt.to(JSON_KEY_NAMESPACE, id.getNamespace()), TuplesKt.to("value", id.getValue()), TuplesKt.to("type", id.getType())));
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        String companyContext = getCompanyContext(event, extensionApi);
        if (companyContext != null) {
            arrayList5.add(MapsKt.mapOf(TuplesKt.to(JSON_KEY_NAMESPACE, JSON_VALUE_NAMESPACE_COMPANY_CONTEXTS), TuplesKt.to("value", companyContext)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!arrayList5.isEmpty()) {
            linkedHashMap.put(JSON_KEY_COMPANY_CONTEXTS, arrayList5);
        }
        if (!arrayList4.isEmpty()) {
            linkedHashMap.put(JSON_KEY_USERS, CollectionsKt.listOf(MapsKt.mapOf(TuplesKt.to(JSON_KEY_USER_IDS, arrayList4))));
        }
        try {
            string = new JSONObject(linkedHashMap).toString();
        } catch (JSONException unused) {
            string = new JSONObject().toString();
        }
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private final List<ID> getVisitorIdentifiers(Event event, ExtensionApi extensionApi) {
        ArrayList arrayList = new ArrayList();
        SharedStateResult sharedState = getSharedState(SharedStateKeys.Identity.EXTENSION_NAME, event, extensionApi);
        String strOptString = DataReader.optString(sharedState != null ? sharedState.getValue() : null, "mid", null);
        if (strOptString != null) {
            arrayList.add(new ID(JSON_VALUE_NAMESPACE_MCID, strOptString, JSON_VALUE_TYPE_NAMESPACE_ID));
        }
        List listOptTypedList = DataReader.optTypedList(Map.class, sharedState != null ? sharedState.getValue() : null, "visitoridslist", CollectionsKt.emptyList());
        if (listOptTypedList != null) {
            List<VisitorID> listConvertToVisitorIds = VisitorIDSerializer.convertToVisitorIds(listOptTypedList);
            Intrinsics.checkNotNullExpressionValue(listConvertToVisitorIds, "");
            for (VisitorID visitorID : listConvertToVisitorIds) {
                String id = visitorID.getId();
                if (id != null && id.length() != 0) {
                    String idType = visitorID.getIdType();
                    Intrinsics.checkNotNullExpressionValue(idType, "");
                    String id2 = visitorID.getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "");
                    arrayList.add(new ID(idType, id2, JSON_VALUE_TYPE_INTEGRATION_CODE));
                }
            }
        }
        String strOptString2 = DataReader.optString(sharedState != null ? sharedState.getValue() : null, "pushidentifier", null);
        if (strOptString2 != null && strOptString2.length() > 0) {
            arrayList.add(new ID(JSON_VALUE_NAMESPACE_MCPNS_DPID, strOptString2, JSON_VALUE_TYPE_INTEGRATION_CODE));
        }
        return arrayList;
    }

    private final List<ID> getAnalyticsIdentifiers(Event event, ExtensionApi extensionApi) {
        SharedStateResult sharedState = getSharedState(SharedStateKeys.Analytics.EXTENSION_NAME, event, extensionApi);
        ArrayList arrayList = new ArrayList();
        if (!isSharedStateSet(sharedState)) {
            return arrayList;
        }
        String strOptString = DataReader.optString(sharedState != null ? sharedState.getValue() : null, SharedStateKeys.Analytics.ANALYTICS_ID, null);
        if (strOptString != null && strOptString.length() > 0) {
            arrayList.add(new ID(JSON_VALUE_NAMESPACE_ANALYTICS_AID, strOptString, JSON_VALUE_TYPE_INTEGRATION_CODE));
        }
        String strOptString2 = DataReader.optString(sharedState != null ? sharedState.getValue() : null, "vid", null);
        if (strOptString2 != null && strOptString2.length() > 0) {
            arrayList.add(new ID("vid", strOptString2, JSON_VALUE_TYPE_ANALYTICS));
        }
        return arrayList;
    }

    private final List<ID> getAudienceIdentifiers(Event event, ExtensionApi extensionApi) {
        SharedStateResult sharedState = getSharedState(SharedStateKeys.Audience.EXTENSION_NAME, event, extensionApi);
        ArrayList arrayList = new ArrayList();
        if (!isSharedStateSet(sharedState)) {
            return arrayList;
        }
        String strOptString = DataReader.optString(sharedState != null ? sharedState.getValue() : null, SharedStateKeys.Audience.DPUUID, null);
        if (strOptString != null && strOptString.length() > 0) {
            String strOptString2 = DataReader.optString(sharedState != null ? sharedState.getValue() : null, SharedStateKeys.Audience.DPID, "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "");
            arrayList.add(new ID(strOptString2, strOptString, JSON_VALUE_TYPE_NAMESPACE_ID));
        }
        String strOptString3 = DataReader.optString(sharedState != null ? sharedState.getValue() : null, SharedStateKeys.Audience.UUID, null);
        if (strOptString3 != null && strOptString3.length() > 0) {
            arrayList.add(new ID("0", strOptString3, JSON_VALUE_TYPE_NAMESPACE_ID));
        }
        return arrayList;
    }

    private final List<ID> getTargetIdentifiers(Event event, ExtensionApi extensionApi) {
        ArrayList arrayList = new ArrayList();
        SharedStateResult sharedState = getSharedState(SharedStateKeys.Target.EXTENSION_NAME, event, extensionApi);
        if (!isSharedStateSet(sharedState)) {
            return arrayList;
        }
        String strOptString = DataReader.optString(sharedState != null ? sharedState.getValue() : null, "tntid", null);
        if (strOptString != null && strOptString.length() > 0) {
            arrayList.add(new ID("tntid", strOptString, JSON_VALUE_TYPE_TARGET));
        }
        String strOptString2 = DataReader.optString(sharedState != null ? sharedState.getValue() : null, SharedStateKeys.Target.THIRD_PARTY_ID, null);
        if (strOptString2 != null && strOptString2.length() > 0) {
            arrayList.add(new ID(JSON_VALUE_NAMESPACE_TARGET_THIRD_PARTY_ID, strOptString2, JSON_VALUE_TYPE_TARGET));
        }
        return arrayList;
    }

    private final String getCompanyContext(Event event, ExtensionApi extensionApi) {
        SharedStateResult sharedState = getSharedState("com.adobe.module.configuration", event, extensionApi);
        if (!isSharedStateSet(sharedState)) {
            return null;
        }
        String strOptString = DataReader.optString(sharedState != null ? sharedState.getValue() : null, SharedStateKeys.Configuration.CONFIG_EXPERIENCE_CLOUD_ORG_ID, null);
        if (strOptString == null || strOptString.length() <= 0) {
            return null;
        }
        return strOptString;
    }

    private final SharedStateResult getSharedState(String name, Event event, ExtensionApi extensionApi) {
        return extensionApi.getSharedState(name, event, false, SharedStateResolution.ANY);
    }

    private final boolean isSharedStateSet(SharedStateResult sharedState) {
        return (sharedState != null ? sharedState.getStatus() : null) == SharedStateStatus.SET;
    }
}
