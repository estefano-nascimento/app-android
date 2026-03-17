package com.qualtrics.digital;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
class InterceptDefinition {
    ArrayList<ActionSet> ActionSets;
    DisplayOptions DisplayOptions;
    String InterceptID;
    Logic Logic;
    boolean actionSetEvaluate;
    boolean displayRateSampling;
    boolean logicEvaluate;
    private String mSurveyBaseUrl;
    ActionSet mTriggeredActionSet;
    boolean shouldDisplay;

    InterceptDefinition(Logic logic, ArrayList<ActionSet> arrayList, DisplayOptions displayOptions, String str) {
        this.Logic = logic;
        this.ActionSets = arrayList;
        this.DisplayOptions = displayOptions;
        this.InterceptID = str;
    }

    private boolean evaluate() {
        this.shouldDisplay = shouldDisplayIntercept();
        Logic logic = this.Logic;
        this.logicEvaluate = logic != null && logic.evaluate();
        boolean zCheckSampling = SamplingUtil.checkSampling(Double.valueOf(this.DisplayOptions.getSamplingRate()));
        this.displayRateSampling = zCheckSampling;
        return this.shouldDisplay && this.logicEvaluate && zCheckSampling;
    }

    void evaluateAndExecuteCallback(IQualtricsCallback iQualtricsCallback, InterceptAssetVersions interceptAssetVersions) {
        v vVar = new v("evaluateTargetingLogic", "");
        if (evaluate()) {
            if (this.DisplayOptions.getHasActionSetRandomization() && this.ActionSets.size() > 1) {
                Collections.shuffle(this.ActionSets);
            }
            ArrayList<ActionSet> arrayList = this.ActionSets;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ActionSet actionSet = arrayList.get(i);
                i++;
                ActionSet actionSet2 = actionSet;
                if (actionSet2.evaluate()) {
                    this.mTriggeredActionSet = actionSet2;
                    D dA = D.a();
                    String str = this.InterceptID;
                    ActionSet actionSet3 = this.mTriggeredActionSet;
                    dA.d(str, actionSet3.Creative, actionSet3.ID);
                    actionSet2.loadCreative(iQualtricsCallback, interceptAssetVersions, this.InterceptID, this.mSurveyBaseUrl);
                    vVar.d();
                    return;
                }
            }
            this.actionSetEvaluate = false;
        }
        D.a().d(this.InterceptID, null, null);
        if (!this.shouldDisplay) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.multipleDisplayPrevented, null, null));
        } else if (!this.logicEvaluate) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.failedLogic, null, null));
        } else if (!this.displayRateSampling) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.sampledOut, null, null));
        } else if (this.actionSetEvaluate) {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.error, null, null));
        } else {
            iQualtricsCallback.run(new TargetingResult(TargetingResultStatus.failedLogic, null, null));
        }
        vVar.d();
    }

    boolean shouldDisplayIntercept() {
        return Properties.instance(null).a() + ((long) ((((this.DisplayOptions.getPreventRepeatedDisplayInDays() * 24.0d) * 60.0d) * 60.0d) * 1000.0d)) <= System.currentTimeMillis();
    }

    boolean display(Context context, int i, boolean z) {
        ActionSet actionSet = this.mTriggeredActionSet;
        if (actionSet == null) {
            return false;
        }
        boolean zDisplay = actionSet.display(context, i, z);
        this.mTriggeredActionSet = null;
        return zDisplay;
    }

    void setSurveyBaseUrl(String str) {
        this.mSurveyBaseUrl = str;
    }

    String getSurveyBaseUrl() {
        return this.mSurveyBaseUrl;
    }
}
