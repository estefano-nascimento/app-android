package br.com.xpinc.xmd.common.external;

import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\bj\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019"}, d2 = {"Lbr/com/xpinc/xmd/common/external/XMDExtractorType;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ICustomTabsCallback", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessage", "ICustomTabsCallbackDefault", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "_BOUNDARY", "IsEnabledMessageCompanion", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {1, 7, 1})
public enum XMDExtractorType {
    ACCESSIBILITY("accessibility"),
    APPLICATION(MimeTypes.BASE_TYPE_APPLICATION),
    BATTERY("battery"),
    BROWSER("browser"),
    DEVICE("device"),
    DISPLAY(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION),
    INSTALLATION("installation"),
    LOCATION(FirebaseAnalytics.Param.LOCATION),
    PRECISE_LOCATION("precise_location"),
    MEDIA(LinkHeader.Parameters.Media),
    NETWORK("network"),
    OS("os"),
    AUTHENTICATION("authentication"),
    SECURITY("security"),
    ADS("ads"),
    PLATFORM_PROTECT("platformProtect"),
    PERMISSION("permission");

    private static int ICustomTabsCallbackStub = 1;
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int ICustomTabsService;
    private static int _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStub + 101;
        int i3 = i2 % 128;
        ICustomTabsService = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.ColorUtilsCompanion;
        int i4 = i3 + 107;
        ICustomTabsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static XMDExtractorType[] valuesCustom() {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 95;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        XMDExtractorType[] xMDExtractorTypeArr = (XMDExtractorType[]) values().clone();
        int i4 = ICustomTabsCallbackStub + 39;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return xMDExtractorTypeArr;
    }

    public static XMDExtractorType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsService + 71;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        XMDExtractorType xMDExtractorType = (XMDExtractorType) Enum.valueOf(XMDExtractorType.class, str);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ICustomTabsCallbackStub + 87;
        ICustomTabsService = i4 % 128;
        int i5 = i4 % 2;
        return xMDExtractorType;
    }

    XMDExtractorType(String str) {
        this.ColorUtilsCompanion = str;
    }

    static {
        int i = _CREATION + 21;
        ICustomTabsCallbackStubProxy = i % 128;
        int i2 = i % 2;
    }
}
