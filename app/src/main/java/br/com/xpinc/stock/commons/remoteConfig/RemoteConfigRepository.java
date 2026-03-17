package br.com.xpinc.stock.commons.remoteConfig;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u0016H&¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b\u001f\u0010\nJ\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\nJ\u000f\u0010 \u001a\u00020\u0004H&¢\u0006\u0004\b \u0010\nJ\u000f\u0010!\u001a\u00020\u0004H&¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\u0004H&¢\u0006\u0004\b#\u0010\nJ\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\nJ\u000f\u0010$\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\u0004H&¢\u0006\u0004\b%\u0010\nJ\u000f\u0010&\u001a\u00020\u0004H&¢\u0006\u0004\b&\u0010\nJ\u000f\u0010'\u001a\u00020\u0004H&¢\u0006\u0004\b'\u0010\nJ\u000f\u0010(\u001a\u00020\u0002H&¢\u0006\u0004\b(\u0010\rJ\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160)H&¢\u0006\u0004\b*\u0010+"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "", "", "p0", "", "IsEnabledMessage", "(Ljava/lang/String;)Z", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "_BOUNDARY", "()Z", "ICustomTabsServiceStubProxy", "WakelockPlusApiCodec", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigEnvironmentType;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigEnvironmentType;", "CoroutineDebuggingKt", "ICustomTabsCallbackDefault", "Messages_gKt", "_CREATION", "ICustomTabsCallback", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()I", "WakelockPlusApiCompanioncodec2", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "IEngagementSignalsCallbackDefault", "ICustomTabsServiceStub", "FlutterError", "ICustomTabsServiceDefault", "ICustomTabsCallbackStub", "ICustomTabsCallbackStubProxy", "ICustomTabsService_Parcel", "ICustomTabsCallback_Parcel", "ICustomTabsService", "WakelockPlusApiCompanion", "", "IsEnabledMessageCompanion", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RemoteConfigRepository {
    String ArtificialStackFrames();

    String ColorUtils(String p0);

    boolean ColorUtils();

    RemoteConfigEnvironmentType ColorUtilsCompanion();

    String CoroutineDebuggingKt();

    boolean FlutterError();

    boolean ICustomTabsCallback();

    String ICustomTabsCallbackDefault();

    boolean ICustomTabsCallbackStub();

    boolean ICustomTabsCallbackStubProxy();

    boolean ICustomTabsCallback_Parcel();

    boolean ICustomTabsService();

    boolean ICustomTabsServiceDefault();

    boolean ICustomTabsServiceStub();

    boolean ICustomTabsServiceStubProxy();

    boolean ICustomTabsService_Parcel();

    boolean IEngagementSignalsCallbackDefault();

    boolean IsEnabledMessage();

    boolean IsEnabledMessage(String p0);

    List<Integer> IsEnabledMessageCompanion();

    String Messages_gKt();

    int ToggleMessage();

    String ToggleMessageCompanion();

    String WakelockPlusApi();

    String WakelockPlusApiCodec();

    String WakelockPlusApiCompanion();

    String WakelockPlusApiCompanionExternalSyntheticLambda0();

    int WakelockPlusApiCompanionExternalSyntheticLambda1();

    String WakelockPlusApiCompanioncodec2();

    boolean _BOUNDARY();

    boolean _CREATION();
}
