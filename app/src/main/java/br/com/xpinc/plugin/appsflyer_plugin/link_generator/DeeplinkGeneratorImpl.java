package br.com.xpinc.plugin.appsflyer_plugin.link_generator;

import android.content.Context;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.share.LinkGenerator;
import com.appsflyer.share.ShareInviteHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0017\u0010\r\u001a\u0013\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f0\n2\u0017\u0010\u000e\u001a\u0013\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/plugin/appsflyer_plugin/link_generator/DeeplinkGeneratorImpl;", "Lbr/com/xpinc/plugin/appsflyer_plugin/link_generator/DeeplinkGenerator;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "", "", "p1", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "p2", "p3", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "FlutterError", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeeplinkGeneratorImpl implements DeeplinkGenerator {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    public static final /* synthetic */ void IsEnabledMessageCompanion(Context context, String str, String str2, String str3) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(context, str, str2, str3);
        int i4 = ColorUtils + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.plugin.appsflyer_plugin.link_generator.DeeplinkGenerator
    public final void IsEnabledMessageCompanion(final Context p0, final Map<String, ? extends Object> p1, final Function1<? super String, Unit> p2, final Function1<? super String, Unit> p3) {
        String str;
        String str2;
        Map<String, String> map;
        String str3;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
        Intrinsics.checkNotNullExpressionValue(appsFlyerLib, "");
        final String appsFlyerUID = appsFlyerLib.getAppsFlyerUID(p0);
        Object obj = p1.get("one_link_template_id");
        String str4 = obj instanceof String ? (String) obj : null;
        if (str4 == null) {
            str4 = "";
        }
        appsFlyerLib.setAppInviteOneLink(str4);
        LinkGenerator linkGeneratorGenerateInviteUrl = ShareInviteHelper.generateInviteUrl(p0);
        Object obj2 = p1.get("referrer_name");
        String str5 = !(obj2 instanceof String) ? null : (String) obj2;
        if (str5 == null) {
            str5 = "";
        }
        LinkGenerator referrerName = linkGeneratorGenerateInviteUrl.setReferrerName(str5);
        Object obj3 = p1.get("brand_domain");
        if (obj3 instanceof String) {
            int i2 = IsEnabledMessageCompanion + 75;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            str = (String) obj3;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        LinkGenerator brandDomain = referrerName.setBrandDomain(str);
        Object obj4 = p1.get("referrer_image_url");
        String str6 = !(obj4 instanceof String) ? null : (String) obj4;
        if (str6 == null) {
            str6 = "";
        }
        LinkGenerator referrerImageURL = brandDomain.setReferrerImageURL(str6);
        Object obj5 = p1.get("campaign");
        if (obj5 instanceof String) {
            int i4 = IsEnabledMessageCompanion + 35;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str2 = (String) obj5;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            int i6 = IsEnabledMessageCompanion + 45;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str2 = "";
        }
        LinkGenerator campaign = referrerImageURL.setCampaign(str2);
        Object obj6 = p1.get(AppsFlyerProperties.CHANNEL);
        String str7 = obj6 instanceof String ? (String) obj6 : null;
        if (str7 == null) {
            str7 = "";
        }
        LinkGenerator channel = campaign.setChannel(str7);
        Object obj7 = p1.get("extras");
        if (!(obj7 instanceof Map)) {
            map = null;
        } else {
            int i8 = IsEnabledMessageCompanion + 77;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                str.hashCode();
                throw null;
            }
            map = (Map) obj7;
        }
        if (map != null) {
            try {
                channel.addParameters(map);
            } catch (Exception unused) {
                Unit unit = Unit.INSTANCE;
            }
        }
        if (p1.get("base_deeplink") != null) {
            Object obj8 = p1.get("base_deeplink");
            if (obj8 instanceof String) {
                str3 = (String) obj8;
                int i9 = ColorUtils + 113;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
            } else {
                str3 = null;
            }
            if (str3 == null) {
                int i11 = ColorUtils + 75;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
                str3 = "";
            }
            channel.setBaseDeeplink(str3);
        }
        if (p1.get("short_link") != null) {
            Object obj9 = p1.get("short_link");
            Intrinsics.checkNotNull(obj9, "");
            channel.addParameter("af_custom_shortlink", (String) obj9);
        }
        channel.setReferrerUID(appsFlyerUID);
        channel.addParameter("af_sub1", appsFlyerUID);
        Object obj10 = p1.get("af_force_deeplink");
        str = obj10 instanceof String ? (String) obj10 : null;
        if (str == null) {
            int i13 = IsEnabledMessageCompanion + 93;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            str = "true";
        }
        channel.addParameter("af_force_deeplink", str);
        channel.generateLink(p0, new CreateOneLinkHttpTask.ResponseListener() { // from class: br.com.xpinc.plugin.appsflyer_plugin.link_generator.DeeplinkGeneratorImpl$generateShortLink$4
            private static int ToggleMessageCompanion = 1;
            private static int WakelockPlusApi;

            @Override // com.appsflyer.CreateOneLinkHttpTask.ResponseListener
            public final void onResponse(String p02) {
                String str8;
                int i15 = 2 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                String str9 = appsFlyerUID;
                Unit unit2 = null;
                if (str9 != null) {
                    int i16 = ToggleMessageCompanion + 23;
                    WakelockPlusApi = i16 % 128;
                    int i17 = i16 % 2;
                    Context context = p0;
                    Map<String, Object> map2 = p1;
                    Function1<String, Unit> function1 = p2;
                    Object obj11 = map2.get("campaign");
                    if (obj11 instanceof String) {
                        str8 = (String) obj11;
                        int i18 = ToggleMessageCompanion + 69;
                        WakelockPlusApi = i18 % 128;
                        int i19 = i18 % 2;
                    } else {
                        str8 = null;
                    }
                    Object obj12 = map2.get(AppsFlyerProperties.CHANNEL);
                    DeeplinkGeneratorImpl.IsEnabledMessageCompanion(context, str8, obj12 instanceof String ? (String) obj12 : null, str9);
                    function1.invoke(p02);
                    unit2 = Unit.INSTANCE;
                }
                if (unit2 == null) {
                    p3.invoke("referrerId is required in generateShortLink Actual is: null.");
                }
            }

            @Override // com.appsflyer.CreateOneLinkHttpTask.ResponseListener
            public final void onResponseError(String p02) {
                int i15 = 2 % 2;
                int i16 = WakelockPlusApi + 121;
                ToggleMessageCompanion = i16 % 128;
                int i17 = i16 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                p3.invoke(p02);
                int i18 = ToggleMessageCompanion + 105;
                WakelockPlusApi = i18 % 128;
                int i19 = i18 % 2;
            }
        });
    }

    private static void FlutterError(Context p0, String p1, String p2, String p3) {
        int i = 2 % 2;
        HashMap map = new HashMap();
        map.put("referrerId", p3);
        if (p1 == null) {
            int i2 = ColorUtils + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            p1 = "";
        }
        map.put("campaign", p1);
        if (p2 == null) {
            int i4 = ColorUtils + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            p2 = "";
        }
        ShareInviteHelper.logInvite(p0, p2, map);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/appsflyer_plugin/link_generator/DeeplinkGeneratorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 81;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
