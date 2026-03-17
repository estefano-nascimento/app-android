package androidx.constraintlayout.solver;

import com.dynatrace.android.agent.Global;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Metrics {
    public long ArtificialStackFrames;
    public long ColorUtils;
    public long ColorUtilsCompanion;
    public long CoroutineDebuggingKt;
    public long FlutterError;
    public long ICustomTabsCallback;
    public long ICustomTabsCallbackDefault;
    public long ICustomTabsCallbackStub;
    public long ICustomTabsCallbackStubProxy;
    public long ICustomTabsCallback_Parcel;
    public long ICustomTabsService;
    public long ICustomTabsServiceDefault;
    public long ICustomTabsServiceStub;
    public ArrayList<String> ICustomTabsServiceStubProxy = new ArrayList<>();
    public long ICustomTabsService_Parcel;
    public long IEngagementSignalsCallback;
    public long IEngagementSignalsCallbackDefault;
    public long IEngagementSignalsCallbackStub;
    public long IPostMessageServiceDefault;
    public long IsEnabledMessage;
    public long IsEnabledMessageCompanion;
    public long Messages_gKt;
    public long ToggleMessage;
    public long ToggleMessageCompanion;
    public long WakelockPlusApi;
    public long WakelockPlusApiCodec;
    public long WakelockPlusApiCompanion;
    public long WakelockPlusApiCompanionExternalSyntheticLambda0;
    public long WakelockPlusApiCompanionExternalSyntheticLambda1;
    public long WakelockPlusApiCompanioncodec2;
    public long _BOUNDARY;
    public long _CREATION;

    public String toString() {
        StringBuilder sb = new StringBuilder("\n*** Metrics ***\nmeasures: ");
        sb.append(this._CREATION);
        sb.append("\nmeasuresWrap: ");
        sb.append(this.ICustomTabsService);
        sb.append("\nmeasuresWrapInfeasible: ");
        sb.append(this.ICustomTabsCallbackStubProxy);
        sb.append("\ndetermineGroups: ");
        sb.append(this.ColorUtilsCompanion);
        sb.append("\ninfeasibleDetermineGroups: ");
        sb.append(this.WakelockPlusApi);
        sb.append("\ngraphOptimizer: ");
        sb.append(this.Messages_gKt);
        sb.append("\nwidgets: ");
        sb.append(this.IEngagementSignalsCallbackStub);
        sb.append("\ngraphSolved: ");
        sb.append(this.ToggleMessageCompanion);
        sb.append("\nlinearSolved: ");
        sb.append(this.WakelockPlusApiCodec);
        sb.append(Global.NEWLINE);
        return sb.toString();
    }
}
