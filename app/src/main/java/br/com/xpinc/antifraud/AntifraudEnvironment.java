package br.com.xpinc.antifraud;

import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u001bR\u001a\u0010 \u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u001f\u0010\u001bR\u001a\u0010\u001e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001bR\u001a\u0010%\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b\u001c\u0010$R \u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001a\u0010\"\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010,\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u001d\u001a\u0004\b!\u0010\u001bR\u001c\u0010)\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b.\u0010\u001b"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudEnvironment;", "", "", "p0", "p1", "p2", "p3", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p4", "", "Lokhttp3/Interceptor;", "p5", "Lbr/com/xpinc/antifraud/OtpProvider;", "p6", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p7", "p8", "p9", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Ljava/util/List;Lbr/com/xpinc/antifraud/OtpProvider;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "FlutterError", "ColorUtilsCompanion", "Messages_gKt", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "()Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "IsEnabledMessageCompanion", "Ljava/util/List;", "()Ljava/util/List;", "Lbr/com/xpinc/antifraud/OtpProvider;", "ToggleMessageCompanion", "()Lbr/com/xpinc/antifraud/OtpProvider;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudEnvironment {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BearerProviderSession IsEnabledMessageCompanion;
    private final String ColorUtilsCompanion;
    private final String FlutterError;
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<Interceptor> Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String ColorUtils;
    private final String ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfig WakelockPlusApiCompanion;
    private final OtpProvider WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String ToggleMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public AntifraudEnvironment(String str, String str2, String str3, String str4, BearerProviderSession bearerProviderSession, List<? extends Interceptor> list, OtpProvider otpProvider, RemoteConfig remoteConfig, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(otpProvider, "");
        this.IsEnabledMessage = str;
        this.FlutterError = str2;
        this.ColorUtilsCompanion = str3;
        this.ColorUtils = str4;
        this.IsEnabledMessageCompanion = bearerProviderSession;
        this.Messages_gKt = list;
        this.WakelockPlusApi = otpProvider;
        this.WakelockPlusApiCompanion = remoteConfig;
        this.ToggleMessage = str5;
        this.ToggleMessageCompanion = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudEnvironment(String str, String str2, String str3, String str4, BearerProviderSession bearerProviderSession, List list, OtpProvider otpProvider, RemoteConfig remoteConfig, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        RemoteConfig remoteConfig2;
        Object obj = null;
        if ((i & 32) != 0) {
            int i2 = WakelockPlusApiCompanioncodec2 + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
                listEmptyList = CollectionsKt.emptyList();
            } else {
                CollectionsKt.emptyList();
                obj.hashCode();
                throw null;
            }
        } else {
            listEmptyList = list;
        }
        if ((i & 128) != 0) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            remoteConfig2 = null;
        } else {
            remoteConfig2 = remoteConfig;
        }
        this(str, str2, str3, str4, bearerProviderSession, listEmptyList, otpProvider, remoteConfig2, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : str6);
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~(i7 | i2);
        int i9 = (~(i7 | (~i2) | i)) | (~(i | i3 | i2));
        int i10 = ~i;
        int i11 = (~(i2 | i3)) | (~(i10 | i2)) | (~(i10 | i3));
        int i12 = i + i3 + i5 + (1698977638 * i6) + (1466394737 * i4);
        int i13 = i12 * i12;
        int i14 = (((-1250291696) * i) - 490274816) + ((-1116082190) * i3) + (i8 * (-67104753)) + ((-67104753) * i9) + (67104753 * i11) + ((-1183186944) * i5) + (1553727488 * i6) + (1859780608 * i4) + (925827072 * i13);
        int i15 = ((i * (-1787956080)) - 1478154965) + (i3 * (-1787955198)) + (i8 * (-441)) + (i9 * (-441)) + (i11 * 441) + (i5 * (-1787955639)) + (i6 * 552005654) + (i4 * (-2013897159)) + (i13 * (-429457408));
        if (i14 + (i15 * i15 * (-402587648)) == 1) {
            return FlutterError(objArr);
        }
        AntifraudEnvironment antifraudEnvironment = (AntifraudEnvironment) objArr[0];
        int i16 = 2 % 2;
        int i17 = WakelockPlusApiCompanioncodec2 + 13;
        int i18 = i17 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i18;
        int i19 = i17 % 2;
        String str = antifraudEnvironment.ColorUtils;
        int i20 = i18 + 37;
        WakelockPlusApiCompanioncodec2 = i20 % 128;
        int i21 = i20 % 2;
        return str;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AntifraudEnvironment antifraudEnvironment = (AntifraudEnvironment) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        if (antifraudEnvironment == obj) {
            return true;
        }
        if (!(obj instanceof AntifraudEnvironment)) {
            return false;
        }
        AntifraudEnvironment antifraudEnvironment2 = (AntifraudEnvironment) obj;
        if (!Intrinsics.areEqual(antifraudEnvironment.IsEnabledMessage, antifraudEnvironment2.IsEnabledMessage)) {
            return false;
        }
        if (!Intrinsics.areEqual(antifraudEnvironment.FlutterError, antifraudEnvironment2.FlutterError)) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(antifraudEnvironment.ColorUtilsCompanion, antifraudEnvironment2.ColorUtilsCompanion)) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(antifraudEnvironment.ColorUtils, antifraudEnvironment2.ColorUtils) || !Intrinsics.areEqual(antifraudEnvironment.IsEnabledMessageCompanion, antifraudEnvironment2.IsEnabledMessageCompanion)) {
            return false;
        }
        if (!Intrinsics.areEqual(antifraudEnvironment.Messages_gKt, antifraudEnvironment2.Messages_gKt)) {
            int i5 = WakelockPlusApiCompanioncodec2 + 103;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(antifraudEnvironment.WakelockPlusApi, antifraudEnvironment2.WakelockPlusApi)) {
            int i7 = WakelockPlusApiCompanioncodec2 + 51;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(antifraudEnvironment.WakelockPlusApiCompanion, antifraudEnvironment2.WakelockPlusApiCompanion)) {
            int i9 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
            WakelockPlusApiCompanioncodec2 = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(antifraudEnvironment.ToggleMessage, antifraudEnvironment2.ToggleMessage)) {
            int i11 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
            WakelockPlusApiCompanioncodec2 = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (Intrinsics.areEqual(antifraudEnvironment.ToggleMessageCompanion, antifraudEnvironment2.ToggleMessageCompanion)) {
            return true;
        }
        int i13 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCompanioncodec2 = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.FlutterError;
        String str3 = this.ColorUtilsCompanion;
        String str4 = this.ColorUtils;
        BearerProviderSession bearerProviderSession = this.IsEnabledMessageCompanion;
        List<Interceptor> list = this.Messages_gKt;
        OtpProvider otpProvider = this.WakelockPlusApi;
        RemoteConfig remoteConfig = this.WakelockPlusApiCompanion;
        String str5 = this.ToggleMessage;
        String str6 = this.ToggleMessageCompanion;
        StringBuilder sb = new StringBuilder("AntifraudEnvironment(IsEnabledMessage=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(str2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str3);
        sb.append(", ColorUtils=");
        sb.append(str4);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(bearerProviderSession);
        sb.append(", Messages_gKt=");
        sb.append(list);
        sb.append(", WakelockPlusApi=");
        sb.append(otpProvider);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(remoteConfig);
        sb.append(", ToggleMessage=");
        sb.append(str5);
        sb.append(", ToggleMessageCompanion=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode3 = this.IsEnabledMessage.hashCode();
        int iHashCode4 = this.FlutterError.hashCode();
        int iHashCode5 = this.ColorUtilsCompanion.hashCode();
        int iHashCode6 = this.ColorUtils.hashCode();
        int iHashCode7 = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode8 = this.Messages_gKt.hashCode();
        int iHashCode9 = this.WakelockPlusApi.hashCode();
        RemoteConfig remoteConfig = this.WakelockPlusApiCompanion;
        if (remoteConfig == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = remoteConfig.hashCode();
        }
        String str = this.ToggleMessage;
        if (str == null) {
            int i6 = WakelockPlusApiCompanioncodec2 + 91;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        String str2 = this.ToggleMessageCompanion;
        return (((((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode) * 31) + iHashCode2) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 81;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ToggleMessage;
        int i5 = i2 + 17;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String WakelockPlusApi() {
        return (String) ColorUtilsCompanion(1613687255, a.IsEnabledMessageCompanion(), -1613687255, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this});
    }

    public final RemoteConfig WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 97;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        RemoteConfig remoteConfig = this.WakelockPlusApiCompanion;
        int i5 = i2 + 125;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return remoteConfig;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        String str = this.ToggleMessageCompanion;
        int i5 = i3 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public final OtpProvider ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        OtpProvider otpProvider = this.WakelockPlusApi;
        int i5 = i3 + 7;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return otpProvider;
    }

    public final List<Interceptor> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        List<Interceptor> list = this.Messages_gKt;
        int i5 = i2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BearerProviderSession IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        BearerProviderSession bearerProviderSession = this.IsEnabledMessageCompanion;
        int i5 = i2 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return bearerProviderSession;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 45;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.FlutterError;
        int i4 = i2 + 93;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i3 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ColorUtilsCompanion;
        int i4 = i3 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return str;
    }

    public final boolean equals(Object p0) {
        return ((Boolean) ColorUtilsCompanion(473139338, a.IsEnabledMessageCompanion(), -473139337, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this, p0})).booleanValue();
    }
}
