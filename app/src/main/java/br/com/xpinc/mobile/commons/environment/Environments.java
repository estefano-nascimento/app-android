package br.com.xpinc.mobile.commons.environment;

import br.com.topaz.g0.f;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\b\u0016\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0016\u0010\u001dR\u001a\u0010\u0016\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\u001e\u0010#R\u001a\u0010\"\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/environment/Environments;", "", "", "p0", "p1", "p2", "p3", "p4", "", "p5", "Lbr/com/xpinc/mobile/commons/environment/EnvironmentType;", "p6", "", "p7", "p8", "p9", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/mobile/commons/environment/EnvironmentType;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "WakelockPlusApiCompanion", "Messages_gKt", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "ToggleMessage", "Z", "()Z", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/environment/EnvironmentType;", "()Lbr/com/xpinc/mobile/commons/environment/EnvironmentType;", "Ljava/util/List;", "WakelockPlusApi", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Environments {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;
    private final List<String> Messages_gKt;
    private final boolean ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final EnvironmentType WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final List<String> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i6);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i | i5));
        int i11 = ~(i7 | i9);
        int i12 = (~i5) | i9;
        int i13 = i11 | (~i12);
        int i14 = ~(i12 | i);
        int i15 = i + i6 + i2 + ((-1261570137) * i3) + (2040842291 * i4);
        int i16 = i15 * i15;
        int i17 = ((i * (-750812765)) - 1471086592) + ((-750812765) * i6) + (1493335646 * i10) + ((-1308296004) * i13) + ((-1493335646) * i14) + (742522880 * i2) + ((-1928462336) * i3) + (1629880320 * i4) + (2096168960 * i16);
        int i18 = ((i * 1408203179) - 1033136887) + (i6 * 1408203179) + (i10 * (-338)) + (i13 * (-676)) + (i14 * 338) + (i2 * 1408202841) + (i3 * (-1046847217)) + (i4 * (-121732677)) + (i16 * 1741225984);
        return i17 + ((i18 * i18) * 838795264) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    public Environments(String str, String str2, String str3, String str4, String str5, boolean z, EnvironmentType environmentType, List<String> list, List<String> list2, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(environmentType, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.FlutterError = str;
        this.ColorUtilsCompanion = str2;
        this.IsEnabledMessage = str3;
        this.IsEnabledMessageCompanion = str4;
        this.ColorUtils = str5;
        this.ToggleMessage = z;
        this.WakelockPlusApiCompanion = environmentType;
        this.Messages_gKt = list;
        this.ToggleMessageCompanion = list2;
        this.WakelockPlusApi = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Environments(String str, String str2, String str3, String str4, String str5, boolean z, EnvironmentType environmentType, List list, List list2, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        String str9;
        boolean z2;
        String str10 = (i & 1) != 0 ? "XP" : str;
        String str11 = "";
        if ((i & 2) != 0) {
            int i2 = 2 % 2;
            str7 = "";
        } else {
            str7 = str2;
        }
        if ((i & 4) != 0) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            str8 = "";
        } else {
            str8 = str3;
        }
        String str12 = (i & 8) != 0 ? "" : str4;
        if ((i & 16) != 0) {
            int i6 = WakelockPlusApiCompanioncodec2 + 71;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str9 = "";
        } else {
            str9 = str5;
        }
        if ((i & 32) != 0) {
            int i9 = WakelockPlusApiCompanioncodec2 + 43;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i9 % 128;
            int i10 = i9 % 2;
            z2 = false;
        } else {
            z2 = z;
        }
        EnvironmentType environmentType2 = (i & 64) != 0 ? EnvironmentType.ColorUtils : environmentType;
        List list3 = (i & 128) != 0 ? null : list;
        List list4 = (i & 256) == 0 ? list2 : null;
        if ((i & 512) != 0) {
            int i11 = WakelockPlusApiCompanioncodec2 + 57;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i11 % 128;
            int i12 = i11 % 2;
            int i13 = 2 % 2;
        } else {
            str11 = str6;
        }
        this(str10, str7, str8, str12, str9, z2, environmentType2, list3, list4, str11);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Environments environments = (Environments) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        String str = environments.WakelockPlusApi;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Environments environments = (Environments) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        String str = environments.ColorUtils;
        if (i4 != 0) {
            int i5 = 89 / 0;
        }
        int i6 = i3 + 99;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        if (i6 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 13;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.ToggleMessage;
        int i4 = i2 + 101;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final EnvironmentType ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        EnvironmentType environmentType = this.WakelockPlusApiCompanion;
        int i5 = i3 + 49;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return environmentType;
    }

    public final String Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        return str;
    }

    public final List<String> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.Messages_gKt;
        int i5 = i2 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final List<String> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.ToggleMessageCompanion;
        int i5 = i2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String IsEnabledMessageCompanion() {
        return (String) ColorUtilsCompanion(427552803, f.ColorUtils(), new Object[]{this}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -427552802);
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        String str = this.FlutterError;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return str;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 71;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.IsEnabledMessage;
        int i4 = i2 + 59;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
        return str;
    }

    public final String ColorUtils() {
        return (String) ColorUtilsCompanion(96135778, f.ColorUtils(), new Object[]{this}, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), -96135778);
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 59;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i3 + 51;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public Environments() {
        this(null, null, null, null, null, false, null, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }
}
