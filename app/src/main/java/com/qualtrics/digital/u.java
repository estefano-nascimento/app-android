package com.qualtrics.digital;

import android.content.Context;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.qualtrics.digital.theming.AppNightMode;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
public class u {
    private String a;
    private String b;
    private String c;
    protected String d;
    private InterceptAssetVersions e;
    private Intercept f;
    private boolean g;
    private String h;
    private v i;
    private v j;
    ClientCallbackUtils k;
    ClientSideInterceptUtils l;
    SDKUtils m;
    D n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ScheduledExecutorService f232o;
    private final AppNightMode p;
    boolean q;
    boolean r;
    int s;

    class c implements Callback {
        final /* synthetic */ v a;

        c(v vVar) {
            this.a = vVar;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            if (!(th instanceof IOException)) {
                u.this.a("Error calling getInterceptDefinition", th);
            }
            this.a.d();
            B.a("Unexpected response getting intercept");
            B.a(th);
            u.this.a(false, th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            this.a.d();
            u.this.f = (Intercept) response.body;
            u.this.a();
        }
    }

    u(String str, String str2, String str3, Context context, SDKUtils sDKUtils, ClientCallbackUtils clientCallbackUtils, ClientSideInterceptUtils clientSideInterceptUtils, ScheduledExecutorService scheduledExecutorService) {
        this.a = "";
        this.b = "";
        this.c = "";
        this.g = false;
        this.p = new AppNightMode();
        this.c = str3;
        this.a = str;
        this.b = str2;
        String strA = a(context);
        this.m = sDKUtils;
        this.k = clientCallbackUtils;
        this.l = clientSideInterceptUtils;
        this.s = -1;
        StringBuilder sb = new StringBuilder("/WRSiteInterceptEngine/MobileTargeting?Q_ZoneID=");
        sb.append(this.b);
        v vVar = new v("targetingResponse", sb.toString());
        this.i = vVar;
        vVar.b();
        StringBuilder sb2 = new StringBuilder("/WRSiteInterceptEngine/MobileXmdDcfEval?Q_ZoneID=");
        sb2.append(this.b);
        v vVar2 = new v("evaluateProject", sb2.toString());
        this.j = vVar2;
        vVar2.b();
        a(str, str2, str3, strA, context.getCacheDir());
        this.f232o = scheduledExecutorService;
    }

    private void d() {
        this.n.a(this.c, this.e.getVersion(), new c(new v("interceptDefinition", String.format(Locale.US, "/WRSiteInterceptEngine/Asset.php?Module=%s&Version=%d&Q_FULL_DEFINITION=true", this.c, Integer.valueOf(this.e.getVersion())))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(", aborting SDK initialization...");
        B.a(sb.toString());
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(", aborting SDK project initialization...");
        map.put("Error", new InitializationResult(bool, sb2.toString()));
        this.k.b(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        this.l.j.run();
    }

    ArrayList c() {
        return new ArrayList(this.l.e.keySet());
    }

    void f() {
        c("hiding");
    }

    void h() {
        try {
            StringBuilder sb = new StringBuilder("/WRSiteInterceptEngine/AssetVersions.php?Q_InterceptID=");
            sb.append(this.c);
            this.n.a(this.c, new a(new v("assetVersions", sb.toString())));
        } catch (Exception e2) {
            if (!(e2 instanceof IOException)) {
                a("Error calling initialize endpoint", e2);
            }
            a(false, (Throwable) e2);
        }
    }

    void i() {
        this.i.c();
        this.n.a(this.b, this.d, new b());
    }

    private void c(String str) {
        B.b(str);
    }

    private String b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return AdkSettings.PLATFORM_TYPE_MOBILE;
        }
    }

    ArrayList e() {
        return new ArrayList(this.l.h.keySet());
    }

    private void b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(", aborting SDK initialization...");
        B.a(sb.toString());
        this.k.a(new InitializationResult(Boolean.FALSE, str));
    }

    void a(String str, String str2, String str3, String str4, File file) {
        this.m.a(file);
        this.m.a(str, str2, str3, str4);
        this.n = D.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, boolean z, Throwable th) {
        this.n.a(String.format("%s zoneId=%s", str, this.b), z, th);
    }

    private String a(Context context) {
        return context.getPackageName();
    }

    private void d(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(", aborting SDK evaluation...");
        B.a(sb.toString());
        HashMap map = new HashMap();
        TargetingResultStatus targetingResultStatus = TargetingResultStatus.error;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(", aborting SDK project evaluation...");
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder("Qualtrics: ");
        sb3.append(str);
        sb3.append(", evaluation cancelled");
        map.put("Error", new TargetingResult(targetingResultStatus, string, new Exception(sb3.toString())));
        this.k.c(map);
    }

    void b() {
        boolean zA;
        this.k.b(new IQualtricsProjectEvaluationCallback() { // from class: com.qualtrics.digital.u$$ExternalSyntheticLambda1
            @Override // com.qualtrics.digital.IQualtricsProjectEvaluationCallback
            public final void run(Map map) {
                this.f$0.a(map);
            }
        });
        if (this.d != null && this.l.a()) {
            this.j.c();
            zA = this.l.a(new s() { // from class: com.qualtrics.digital.u$$ExternalSyntheticLambda2
                @Override // com.qualtrics.digital.s
                public final void run(Map map) {
                    this.f$0.b(map);
                }
            });
        } else {
            zA = this.l.a((s) null);
        }
        this.s = 2;
        if (zA) {
            D.a().d(this.b, null, null);
        }
    }

    void a(IQualtricsInitializationCallback iQualtricsInitializationCallback) {
        this.k.a(iQualtricsInitializationCallback);
        h();
    }

    void a(IQualtricsProjectInitializationCallback iQualtricsProjectInitializationCallback) {
        this.k.a(iQualtricsProjectInitializationCallback);
        i();
    }

    void a(ProjectAssetVersions projectAssetVersions, v vVar) {
        if (projectAssetVersions == null) {
            b("Could not deserialize asset versions");
            return;
        }
        String str = projectAssetVersions.Message;
        if (str != null && str.equals(SDKUtils.i)) {
            b("Zone is deactivated");
            return;
        }
        this.m.a(this.c, (String) null, (String) null);
        Double d2 = projectAssetVersions.ClientBenchmarkSampleRate;
        if (d2 != null) {
            this.m.a(d2);
            vVar.d();
        }
        Boolean bool = projectAssetVersions.ExecutionEnabled;
        if (bool == null) {
            b("Expected ExecutionEnabled field not present for intercept");
            return;
        }
        if (!bool.booleanValue()) {
            b("Mobile SDK ExecutionEnabled not enabled");
            return;
        }
        Map<String, InterceptAssetVersions> map = projectAssetVersions.Intercepts;
        if (map != null && map.containsKey(this.c)) {
            if (!projectAssetVersions.Intercepts.get(this.c).Active) {
                StringBuilder sb = new StringBuilder("Intercept ");
                sb.append(this.c);
                sb.append(" is not active");
                b(sb.toString());
                return;
            }
            Double d3 = projectAssetVersions.ClientLogSampleRate;
            if (d3 != null) {
                this.m.b(d3);
            }
            String str2 = projectAssetVersions.BrandBaseUrl;
            if (str2 != null) {
                this.h = str2;
            }
            Map<String, Boolean> map2 = projectAssetVersions.FeatureFlippers;
            if (map2 != null) {
                Boolean bool2 = map2.get("DX.EmbeddedFeedback_NewAPIs");
                if (bool2 == null) {
                    this.r = false;
                } else {
                    this.r = bool2.booleanValue();
                }
                this.m.a(this.r);
            }
            this.e = projectAssetVersions.Intercepts.get(this.c);
            d();
            return;
        }
        b("Unexpected intercept asset version received from server");
    }

    u(String str, String str2, Context context, SDKUtils sDKUtils, ClientCallbackUtils clientCallbackUtils, ClientSideInterceptUtils clientSideInterceptUtils, ScheduledExecutorService scheduledExecutorService, String str3) {
        this.a = "";
        this.b = "";
        this.c = "";
        this.g = false;
        this.p = new AppNightMode();
        this.b = str2;
        this.d = str3;
        this.a = str;
        StringBuilder sb = new StringBuilder();
        sb.append(a(context));
        sb.append(Global.UNDERSCORE);
        sb.append(b(context));
        String string = sb.toString();
        this.m = sDKUtils;
        this.k = clientCallbackUtils;
        this.l = clientSideInterceptUtils;
        this.f232o = scheduledExecutorService;
        this.s = -1;
        StringBuilder sb2 = new StringBuilder("/WRSiteInterceptEngine/MobileTargeting?Q_ZoneID=");
        sb2.append(this.b);
        v vVar = new v("targetingResponse", sb2.toString());
        this.i = vVar;
        vVar.b();
        StringBuilder sb3 = new StringBuilder("/WRSiteInterceptEngine/MobileXmdDcfEval?Q_ZoneID=");
        sb3.append(this.b);
        v vVar2 = new v("evaluateProject", sb3.toString());
        this.j = vVar2;
        vVar2.b();
        a(str, str2, null, string, context.getCacheDir());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Map map) {
        this.n.a(this.b, this.d, map, new d());
    }

    void a(TargetingResponse targetingResponse, v vVar) {
        if (targetingResponse == null) {
            e("Error calling Targeting");
            b("Received null targetingResponse ", true, null);
            return;
        }
        String str = targetingResponse.Message;
        if (str != null && str.equals(SDKUtils.i)) {
            e("Zone is deactivated");
            b("Received targetingResponse for deactivated project", false, null);
            return;
        }
        Map<String, Boolean> map = targetingResponse.FeatureFlags;
        if (map == null) {
            e("Error calling Targeting");
            b("Received null feature flags", true, null);
            return;
        }
        Boolean bool = map.get("DX.MobileTargeting");
        if (bool == null) {
            e("Error calling Targeting");
            return;
        }
        Boolean bool2 = targetingResponse.FeatureFlags.get("DX.MobileEmbeddedFeedbackVisitor");
        if (bool2 == null) {
            this.q = false;
        } else {
            this.q = bool2.booleanValue();
        }
        Boolean bool3 = targetingResponse.FeatureFlags.get("DX.EmbeddedFeedback_NewAPIs");
        if (bool3 == null) {
            this.r = false;
        } else {
            this.r = bool3.booleanValue();
        }
        if (!bool.booleanValue()) {
            e("Project level APIs not enabled for this brand");
            return;
        }
        Targeting targeting = targetingResponse.Targeting;
        if (targeting == null) {
            e("Unexpected Targeting response received from server");
            b("Unable to decode targeting object", true, null);
            return;
        }
        this.l.a(targeting.ClientSideIntercepts);
        this.l.c(targeting.BrandBaseUrl);
        this.l.c();
        if (this.d != null) {
            XMDUtils.getInstance().setXMDImpressionTouchpointParams(this.d, targeting.BrandID, targeting.BrandDC);
        }
        this.m.b(targeting.ClientLogSampleRate);
        this.m.a(targeting.ClientBenchmarkSampleRate);
        this.m.a(this.r);
        vVar.d();
        this.l.b();
        this.n.d(this.b, null, null);
    }

    void a(ContactFrequencyResponse contactFrequencyResponse, v vVar) {
        if (contactFrequencyResponse == null) {
            d("Error calling Contact Frequency");
            b("Received null contact frequency response", false, null);
            return;
        }
        String str = contactFrequencyResponse.Message;
        if (str != null && str.equals(XMDUtils.h)) {
            XMDUtils.getInstance().contactFrequencyRetrier.backOffAndRetry(new Runnable() { // from class: com.qualtrics.digital.u$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.g();
                }
            }, this.f232o);
            return;
        }
        XMDUtils.getInstance().contactFrequencyRetrier.resetRetryCount();
        this.l.a((q) null);
        Map<String, Boolean> map = contactFrequencyResponse.ContactFrequencyIntercepts;
        for (String str2 : map.keySet()) {
            Boolean bool = map.get(str2);
            boolean zContains = this.l.f.contains(str2);
            if (!XMDUtils.getInstance().isXMDContactAnonymous && !bool.booleanValue() && zContains) {
                this.l.i.put(str2, new TargetingResult(TargetingResultStatus.contactFrequencyFailed, null, null, str2, null, null, null));
                this.k.c(this.l.i);
            } else {
                this.l.fetchCreativeDefinition(str2);
            }
        }
        vVar.d();
    }

    void a() {
        this.g = true;
        if (this.f.getInterceptDefinition() != null) {
            this.f.getInterceptDefinition().setSurveyBaseUrl(this.h);
            a(true, "Qualtrics: Intercept has been loaded");
        }
    }

    void a(IQualtricsCallback iQualtricsCallback) {
        Intercept intercept;
        if (this.g && (intercept = this.f) != null) {
            intercept.getInterceptDefinition().evaluateAndExecuteCallback(iQualtricsCallback, this.e);
        } else {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, null));
        }
        this.s = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Map map) {
        this.k.d(map);
    }

    void a(final String str) {
        boolean zA;
        StringBuilder sb = new StringBuilder("/WRSiteInterceptEngine/MobileXmdDcfEval?Q_ZoneID=");
        sb.append(this.b);
        sb.append(" interceptId: ");
        sb.append(str);
        final v vVar = new v("evaluateIntercept", sb.toString());
        this.k.b(new IQualtricsProjectEvaluationCallback() { // from class: com.qualtrics.digital.u$$ExternalSyntheticLambda3
            @Override // com.qualtrics.digital.IQualtricsProjectEvaluationCallback
            public final void run(Map map) {
                this.f$0.a(str, map);
            }
        });
        if (this.d != null && this.l.f.contains(str)) {
            zA = this.l.a(str, new s() { // from class: com.qualtrics.digital.u$$ExternalSyntheticLambda4
                @Override // com.qualtrics.digital.s
                public final void run(Map map) {
                    this.f$0.a(vVar, map);
                }
            });
        } else {
            zA = this.l.a(str, (s) null);
        }
        if (zA) {
            D.a().d(str, null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Map map) {
        this.k.a((TargetingResult) map.get(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(v vVar, Map map) {
        this.n.a(this.b, this.d, map, new e(vVar));
    }

    boolean a(Context context, int i, boolean z) {
        boolean zA;
        boolean zDisplay;
        Intercept intercept;
        c("Displaying...");
        int i2 = this.s;
        if (i2 == 2) {
            zA = this.l.a(context, i, z);
            zDisplay = false;
        } else if (i2 == 1 && this.g && (intercept = this.f) != null) {
            zDisplay = intercept.getInterceptDefinition().display(context, i, z);
            zA = false;
        } else {
            zA = false;
            zDisplay = false;
        }
        return zA || zDisplay;
    }

    boolean a(Context context, String str, int i, boolean z) {
        this.p.makeNightAware(context.getApplicationContext());
        return this.l.a(context, str, i, z);
    }

    private void a(boolean z, String str) {
        this.k.a(new InitializationResult(Boolean.valueOf(z), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, Throwable th) {
        a(z, (th == null || th.toString() == null) ? "Unexpected error during initialization" : th.toString());
    }

    private void a(String str, boolean z, String str2) {
        HashMap map = new HashMap();
        map.put(str, new InitializationResult(Boolean.valueOf(z), str2));
        this.k.b(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, boolean z, Throwable th) {
        a(str, z, (th == null || th.toString() == null) ? "Unexpected error during initialization" : th.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Throwable th) {
        this.m.a(String.format("%s-%s-%s-%s", this.a, this.b, this.f, str), th, true);
    }

    class a implements Callback {
        final /* synthetic */ v a;

        a(v vVar) {
            this.a = vVar;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            if (!(th instanceof IOException)) {
                u.this.a("Error calling initialize endpoint", th);
            }
            this.a.d();
            B.a("Unexpected response getting asset versions");
            B.a(th);
            u.this.a(false, th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            u.this.a((ProjectAssetVersions) response.body, this.a);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class b implements Callback {
        public static int IsEnabledMessage;
        public static int IsEnabledMessageCompanion;

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            u.this.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            u.this.e("Exceeded initialize retry limit");
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            if (!(th instanceof IOException)) {
                u.this.a("Error calling loadProject", th);
            }
            u.this.i.d();
            B.a("Unexpected response getting asset versions");
            B.a(th);
            u.this.a("Error", false, th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            try {
                TargetingResponse targetingResponse = (TargetingResponse) response.body;
                String str = targetingResponse.Message;
                if (str == null || !str.equals(XMDUtils.h)) {
                    u uVar = u.this;
                    uVar.a(targetingResponse, uVar.i);
                } else {
                    XMDUtils.getInstance().targetingRetrier.backOffAndRetry(new Runnable() { // from class: com.qualtrics.digital.u$b$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.a();
                        }
                    }, new Runnable() { // from class: com.qualtrics.digital.u$b$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.b();
                        }
                    }, u.this.f232o);
                }
            } catch (Exception e) {
                u uVar2 = u.this;
                StringBuilder sb = new StringBuilder();
                sb.append(e.getMessage());
                sb.append(", mobileTargeting Error calling Targeting, initialization cancelled");
                uVar2.e(sb.toString());
                u.this.b("Error loading project", true, e);
            }
        }

        public static int ColorUtilsCompanion() {
            int i = IsEnabledMessage;
            int i2 = i % 8287072;
            IsEnabledMessage = i + 1;
            if (i2 != 0) {
                return IsEnabledMessageCompanion;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            IsEnabledMessageCompanion = iMaxMemory;
            return iMaxMemory;
        }
    }

    class d implements Callback {
        d() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            if (!(th instanceof IOException)) {
                u.this.a("Unexpected response getting contact frequency response", th);
            }
            u.this.j.d();
            B.a("Unexpected response getting contact frequency response");
            B.a(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            u.this.a((ContactFrequencyResponse) response.body, u.this.j);
        }
    }

    class e implements Callback {
        final /* synthetic */ v a;

        e(v vVar) {
            this.a = vVar;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            if (!(th instanceof IOException)) {
                u.this.a("Unexpected response getting contact frequency response", th);
            }
            this.a.d();
            B.a("Unexpected response getting contact frequency response");
            B.a(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            u.this.a((ContactFrequencyResponse) response.body, this.a);
        }
    }
}
