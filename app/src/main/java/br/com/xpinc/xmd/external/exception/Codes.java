package br.com.xpinc.xmd.external.exception;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f"}, d2 = {"Lbr/com/xpinc/xmd/external/exception/Codes;", "", "IEngagementSignalsCallback", "IsEnabledMessage", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessageCompanion", "ColorUtils", "ToggleMessageCompanion", "Messages_gKt", "ToggleMessage", "WakelockPlusApi", "WakelockPlusApiCompanion", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "_CREATION", "CoroutineDebuggingKt", "_BOUNDARY", "ICustomTabsCallbackDefault", "ICustomTabsCallback", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStubProxy", "ICustomTabsCallbackStub", "ICustomTabsService", "ICustomTabsServiceDefault", "ICustomTabsServiceStub", "IEngagementSignalsCallbackDefault", "ICustomTabsService_Parcel", "ICustomTabsServiceStubProxy"}, k = 1, mv = {1, 7, 1})
public enum Codes {
    CODE_900,
    CODE_001,
    CODE_100,
    CODE_101,
    CODE_102,
    CODE_103,
    CODE_104,
    CODE_105,
    CODE_106,
    CODE_107,
    CODE_108,
    CODE_109,
    CODE_110,
    CODE_111,
    CODE_112,
    CODE_113,
    CODE_114,
    CODE_115,
    CODE_116,
    CODE_117,
    CODE_118,
    CODE_119,
    CODE_120,
    CODE_200,
    CODE_201,
    CODE_202,
    CODE_203,
    CODE_204,
    CODE_205,
    CODE_206;

    private static int IEngagementSignalsCallbackStubProxy = 1;
    private static int IEngagementSignalsCallback_Parcel = 0;
    private static int IPostMessageService = 0;
    private static int IPostMessageServiceDefault = 1;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Codes[] valuesCustom() {
        int i = 2 % 2;
        int i2 = IPostMessageService + 63;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Codes[] codesArrValuesCustom = values();
        if (i3 != 0) {
            return (Codes[]) codesArrValuesCustom.clone();
        }
        int i4 = 99 / 0;
        return (Codes[]) codesArrValuesCustom.clone();
    }

    public static Codes valueOf(String str) {
        int i = 2 % 2;
        int i2 = IPostMessageService + 15;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Codes codes = (Codes) Enum.valueOf(Codes.class, str);
        int i4 = IEngagementSignalsCallbackStubProxy + 125;
        IPostMessageService = i4 % 128;
        int i5 = i4 % 2;
        return codes;
    }

    static {
        int i = IEngagementSignalsCallback_Parcel + 35;
        IPostMessageServiceDefault = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
