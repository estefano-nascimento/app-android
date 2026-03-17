package com.qualtrics.digital;

import android.content.Context;
import android.net.Uri;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes10.dex */
class ActionSet {
    private ActionOptions ActionOptions;
    String Creative;
    private ArrayList<EmbeddedData> EmbeddedData;
    String ID;
    protected String InterceptID;
    private Logic Logic;
    protected Target Target;
    protected Map<String, String> embeddedDataMap = new HashMap();
    protected Creative mCreative;
    String mSurveyBaseUrl;

    class a implements Callback {
        final /* synthetic */ v a;
        final /* synthetic */ IQualtricsCallback b;

        a(v vVar, IQualtricsCallback iQualtricsCallback) {
            this.a = vVar;
            this.b = iQualtricsCallback;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            this.a.d();
            th.getMessage();
            this.b.run(new TargetingResult(TargetingResultStatus.error, null, new Exception(th)));
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            this.a.d();
            String creativeType = DecoderUtils.getCreativeType(response);
            ActionSet.this.mCreative = DecoderUtils.getDecodedCreativeDefinition(response);
            ActionSet actionSet = ActionSet.this;
            Creative creative = actionSet.mCreative;
            if (creative == null) {
                this.b.run(new TargetingResult(TargetingResultStatus.error, null, new Exception("Creative JSON contains invalid type")));
                return;
            }
            creative.setSurveyUrl(actionSet.getTargetUrl());
            IQualtricsCallback iQualtricsCallback = this.b;
            TargetingResultStatus targetingResultStatus = TargetingResultStatus.passed;
            String targetUrl = ActionSet.this.getTargetUrl();
            ActionSet actionSet2 = ActionSet.this;
            iQualtricsCallback.run(new TargetingResult(targetingResultStatus, targetUrl, null, actionSet2.InterceptID, actionSet2.Creative, actionSet2.ID, AbstractC0375d.a(creativeType)));
        }
    }

    ActionSet() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.net.Uri.Builder appendEmbeddedData(android.net.Uri.Builder r13) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.ActionSet.appendEmbeddedData(android.net.Uri$Builder):android.net.Uri$Builder");
    }

    private Callback<JsonObject> getCreativeDefinitionCallback(IQualtricsCallback iQualtricsCallback, int i) {
        Locale locale = Locale.US;
        return new a(new v(String.format(locale, "creativeDefinition.%s", this.Creative), String.format(locale, "/WRSiteInterceptEngine/Asset.php?Module=%s&Version=%d&Q_InterceptID=%s", this.Creative, Integer.valueOf(i), this.InterceptID)), iQualtricsCallback);
    }

    boolean evaluate() {
        Logic logic = this.Logic;
        return logic != null && logic.evaluate() && SamplingUtil.checkSampling(this.ActionOptions.getActionSetSampleRate());
    }

    String getTargetUrl() {
        Uri.Builder builderBuildUpon;
        if (!this.Target.getType().equalsIgnoreCase("survey")) {
            if (this.Target.getType().equalsIgnoreCase("userdefined")) {
                return appendEmbeddedData(Uri.parse(this.Target.getPrimaryElement()).buildUpon()).build().toString();
            }
            this.Target.getType();
            return null;
        }
        String str = this.mSurveyBaseUrl;
        if (str == null) {
            builderBuildUpon = new Uri.Builder();
            builderBuildUpon.scheme("https");
            builderBuildUpon.authority(BuildConfig.SURVEY_BASE_URL);
        } else {
            builderBuildUpon = Uri.parse(str).buildUpon();
        }
        if (builderBuildUpon == null) {
            return null;
        }
        builderBuildUpon.appendPath("jfe").appendPath("form").appendPath(this.Target.getPrimaryElement());
        return appendEmbeddedData(builderBuildUpon).build().toString();
    }

    boolean display(Context context, int i, boolean z) {
        Creative creative = this.mCreative;
        if (creative == null) {
            return false;
        }
        boolean zDisplay = creative.display(context, getTargetUrl(), this.InterceptID, this.Creative, this.ID, i, this.Target.PrimaryElement, this.mSurveyBaseUrl, this.embeddedDataMap, z);
        if (!zDisplay) {
            return zDisplay;
        }
        D.a().c(this.InterceptID, this.Creative, this.ID);
        return zDisplay;
    }

    void loadCreative(IQualtricsCallback iQualtricsCallback, InterceptAssetVersions interceptAssetVersions, String str, String str2) {
        this.mSurveyBaseUrl = str2;
        this.InterceptID = str;
        Properties.instance(null).c();
        if (this.mCreative == null) {
            int creativeVersion = interceptAssetVersions.getCreativeVersion(this.Creative);
            D.a().a(this.Creative, creativeVersion, str, getCreativeDefinitionCallback(iQualtricsCallback, creativeVersion));
        } else {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.passed, getTargetUrl(), null));
        }
    }
}
