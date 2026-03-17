package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0019J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0019J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001bJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001bJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u001bJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u001bJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001bJ\u0010\u0010*\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b*\u0010+JÈ\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u0019J\u0010\u00102\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b2\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b6\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b7\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b8\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b9\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b:\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b;\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b<\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b=\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b>\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b?\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b@\u0010\u001bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00105\u001a\u0004\bA\u0010\u001bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00105\u001a\u0004\bB\u0010\u001bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\bC\u0010\u001bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00105\u001a\u0004\bD\u0010\u001bR\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010E\u001a\u0004\b\u0015\u0010+"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/AccountContext;", "", "", "id", "", DynamicLink.Builder.KEY_DOMAIN, "userLogin", "userState", "userStateDate", "userFlags", "phoneNumber", "code", "device", "skipAvailables", "capabilities", "providerUserObject", "providerDeviceObject", "blob", "additionalProviderData", EventHubConstants.EventDataKeys.VERSION, "", "isByPass", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "()Z", "copy", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/AccountContext;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getDomain", "getUserLogin", "getUserState", "getUserStateDate", "getUserFlags", "getPhoneNumber", "getCode", "getDevice", "getSkipAvailables", "getCapabilities", "getProviderUserObject", "getProviderDeviceObject", "getBlob", "getAdditionalProviderData", "getVersion", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountContext {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String additionalProviderData;
    private final String blob;
    private final int capabilities;
    private final String code;
    private final String device;
    private final String domain;
    private final int id;
    private final boolean isByPass;
    private final String phoneNumber;
    private final String providerDeviceObject;
    private final String providerUserObject;
    private final int skipAvailables;
    private final int userFlags;
    private final String userLogin;
    private final int userState;
    private final String userStateDate;
    private final String version;

    public AccountContext(int i, String str, String str2, int i2, String str3, int i3, String str4, String str5, String str6, int i4, int i5, String str7, String str8, String str9, String str10, String str11, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.id = i;
        this.domain = str;
        this.userLogin = str2;
        this.userState = i2;
        this.userStateDate = str3;
        this.userFlags = i3;
        this.phoneNumber = str4;
        this.code = str5;
        this.device = str6;
        this.skipAvailables = i4;
        this.capabilities = i5;
        this.providerUserObject = str7;
        this.providerDeviceObject = str8;
        this.blob = str9;
        this.additionalProviderData = str10;
        this.version = str11;
        this.isByPass = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AccountContext(int i, String str, String str2, int i2, String str3, int i3, String str4, String str5, String str6, int i4, int i5, String str7, String str8, String str9, String str10, String str11, boolean z, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        int i7;
        String str12;
        int i8;
        String str13;
        int i9;
        int i10;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        boolean z2;
        if ((i6 & 1) != 0) {
            int i11 = IsEnabledMessageCompanion + 85;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            i7 = 0;
        } else {
            i7 = i;
        }
        if ((i6 & 2) != 0) {
            int i13 = 2 % 2;
            str12 = "";
        } else {
            str12 = str;
        }
        String str20 = (i6 & 4) != 0 ? "" : str2;
        if ((i6 & 8) != 0) {
            int i14 = ColorUtils + 15;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
            int i16 = 2 % 2;
            i8 = 0;
        } else {
            i8 = i2;
        }
        if ((i6 & 16) != 0) {
            int i17 = IsEnabledMessageCompanion + 81;
            ColorUtils = i17 % 128;
            int i18 = i17 % 2;
            str13 = "";
        } else {
            str13 = str3;
        }
        if ((i6 & 32) != 0) {
            int i19 = 2 % 2;
            i9 = 0;
        } else {
            i9 = i3;
        }
        String str21 = (i6 & 64) == 0 ? str4 : "";
        String str22 = (i6 & 128) != 0 ? null : str5;
        String str23 = (i6 & 256) != 0 ? null : str6;
        int i20 = (i6 & 512) != 0 ? 0 : i4;
        if ((i6 & 1024) != 0) {
            int i21 = 2 % 2;
            i10 = 0;
        } else {
            i10 = i5;
        }
        if ((i6 & 2048) != 0) {
            int i22 = IsEnabledMessageCompanion + 113;
            ColorUtils = i22 % 128;
            if (i22 % 2 != 0) {
                int i23 = 5 / 0;
            }
            str14 = null;
        } else {
            str14 = str7;
        }
        String str24 = (i6 & 4096) != 0 ? null : str8;
        if ((i6 & 8192) != 0) {
            int i24 = ColorUtils + 93;
            str15 = str24;
            IsEnabledMessageCompanion = i24 % 128;
            int i25 = i24 % 2;
            str16 = null;
        } else {
            str15 = str24;
            str16 = str9;
        }
        if ((i6 & 16384) != 0) {
            int i26 = 2 % 2;
            str17 = null;
        } else {
            str17 = str10;
        }
        if ((i6 & 32768) != 0) {
            int i27 = ColorUtils + 99;
            str18 = str17;
            IsEnabledMessageCompanion = i27 % 128;
            if (i27 % 2 == 0) {
                int i28 = 2 / 0;
            }
            str19 = null;
        } else {
            str18 = str17;
            str19 = str11;
        }
        if ((i6 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            int i29 = ColorUtils + 107;
            IsEnabledMessageCompanion = i29 % 128;
            z2 = i29 % 2 == 0;
        } else {
            z2 = z;
        }
        this(i7, str12, str20, i8, str13, i9, str21, str22, str23, i20, i10, str14, str15, str16, str18, str19, z2);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.domain;
        String str2 = this.userLogin;
        int i3 = this.userState;
        String str3 = this.userStateDate;
        int i4 = this.userFlags;
        String str4 = this.phoneNumber;
        String str5 = this.code;
        String str6 = this.device;
        int i5 = this.skipAvailables;
        int i6 = this.capabilities;
        String str7 = this.providerUserObject;
        String str8 = this.providerDeviceObject;
        String str9 = this.blob;
        String str10 = this.additionalProviderData;
        String str11 = this.version;
        boolean z = this.isByPass;
        StringBuilder sb = new StringBuilder("AccountContext(id=");
        sb.append(i2);
        sb.append(", domain=");
        sb.append(str);
        sb.append(", userLogin=");
        sb.append(str2);
        sb.append(", userState=");
        sb.append(i3);
        sb.append(", userStateDate=");
        sb.append(str3);
        sb.append(", userFlags=");
        sb.append(i4);
        sb.append(", phoneNumber=");
        sb.append(str4);
        sb.append(", code=");
        sb.append(str5);
        sb.append(", device=");
        sb.append(str6);
        sb.append(", skipAvailables=");
        sb.append(i5);
        sb.append(", capabilities=");
        sb.append(i6);
        sb.append(", providerUserObject=");
        sb.append(str7);
        sb.append(", providerDeviceObject=");
        sb.append(str8);
        sb.append(", blob=");
        sb.append(str9);
        sb.append(", additionalProviderData=");
        sb.append(str10);
        sb.append(", version=");
        sb.append(str11);
        sb.append(", isByPass=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i7 = IsEnabledMessageCompanion + 39;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return string;
    }

    public final boolean isByPass() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isByPass;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        int iHashCode2 = this.domain.hashCode();
        int iHashCode3 = this.userLogin.hashCode();
        int i5 = this.userState;
        int iHashCode4 = this.userStateDate.hashCode();
        int i6 = this.userFlags;
        int iHashCode5 = this.phoneNumber.hashCode();
        String str = this.code;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        String str2 = this.device;
        int iHashCode7 = str2 == null ? 0 : str2.hashCode();
        int i7 = this.skipAvailables;
        int i8 = this.capabilities;
        String str3 = this.providerUserObject;
        if (str3 == null) {
            int i9 = ColorUtils + 113;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        String str4 = this.providerDeviceObject;
        int iHashCode8 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.blob;
        int iHashCode9 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.additionalProviderData;
        int iHashCode10 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.version;
        return (((((((((((((((((((((((((((((((i4 * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i5) * 31) + iHashCode4) * 31) + i6) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + i7) * 31) + i8) * 31) + iHashCode) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + (str7 != null ? str7.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isByPass);
    }

    public final String getVersion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.version;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 17 / 0;
        }
        return str;
    }

    public final String getUserStateDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.userStateDate;
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 66 / 0;
        }
        return str;
    }

    public final int getUserState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.userState;
        int i6 = i2 + 11;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getUserLogin() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userLogin;
        }
        throw null;
    }

    public final int getUserFlags() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.userFlags;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final int getSkipAvailables() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.skipAvailables;
        if (i3 != 0) {
            int i5 = 85 / 0;
        }
        return i4;
    }

    public final String getProviderUserObject() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.providerUserObject;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public final String getProviderDeviceObject() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.providerDeviceObject;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPhoneNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.phoneNumber;
        }
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        if (i3 != 0) {
            int i5 = 68 / 0;
        }
        return i4;
    }

    public final String getDomain() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.domain;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDevice() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.device;
        }
        throw null;
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getCapabilities() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.capabilities;
        }
        int i3 = 2 / 0;
        return this.capabilities;
    }

    public final String getBlob() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.blob;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAdditionalProviderData() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.additionalProviderData;
            int i4 = 10 / 0;
        } else {
            str = this.additionalProviderData;
        }
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountContext)) {
            return false;
        }
        AccountContext accountContext = (AccountContext) other;
        if (this.id != accountContext.id) {
            return false;
        }
        if (!Intrinsics.areEqual(this.domain, accountContext.domain)) {
            int i2 = IsEnabledMessageCompanion + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.userLogin, accountContext.userLogin) || this.userState != accountContext.userState || !Intrinsics.areEqual(this.userStateDate, accountContext.userStateDate) || this.userFlags != accountContext.userFlags || !Intrinsics.areEqual(this.phoneNumber, accountContext.phoneNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.code, accountContext.code)) {
            int i4 = ColorUtils + 115;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.device, accountContext.device)) {
            int i6 = IsEnabledMessageCompanion + 109;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.skipAvailables != accountContext.skipAvailables) {
            return false;
        }
        if (this.capabilities == accountContext.capabilities) {
            return Intrinsics.areEqual(this.providerUserObject, accountContext.providerUserObject) && Intrinsics.areEqual(this.providerDeviceObject, accountContext.providerDeviceObject) && Intrinsics.areEqual(this.blob, accountContext.blob) && Intrinsics.areEqual(this.additionalProviderData, accountContext.additionalProviderData) && Intrinsics.areEqual(this.version, accountContext.version) && this.isByPass == accountContext.isByPass;
        }
        int i8 = IsEnabledMessageCompanion + 9;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final AccountContext copy(int id, String domain, String userLogin, int userState, String userStateDate, int userFlags, String phoneNumber, String code, String device, int skipAvailables, int capabilities, String providerUserObject, String providerDeviceObject, String blob, String additionalProviderData, String version, boolean isByPass) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(domain, "");
        Intrinsics.checkNotNullParameter(userLogin, "");
        Intrinsics.checkNotNullParameter(userStateDate, "");
        Intrinsics.checkNotNullParameter(phoneNumber, "");
        AccountContext accountContext = new AccountContext(id, domain, userLogin, userState, userStateDate, userFlags, phoneNumber, code, device, skipAvailables, capabilities, providerUserObject, providerDeviceObject, blob, additionalProviderData, version, isByPass);
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return accountContext;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.device;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.code;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 91 / 0;
        }
        return str;
    }

    public final String component7() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.phoneNumber;
            int i4 = 18 / 0;
        } else {
            str = this.phoneNumber;
        }
        int i5 = i2 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.userFlags;
        int i6 = i2 + 31;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.userStateDate;
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return str;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.userState;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.userLogin;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.domain;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.isByPass;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component16() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.version;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return str;
    }

    public final String component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.additionalProviderData;
        }
        throw null;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.blob;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.providerDeviceObject;
        int i4 = i3 + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.providerUserObject;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 84 / 0;
        }
        return str;
    }

    public final int component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.capabilities;
        int i6 = i2 + 19;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.skipAvailables;
        int i6 = i2 + 75;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        throw null;
    }

    public static /* synthetic */ AccountContext copy$default(AccountContext accountContext, int i, String str, String str2, int i2, String str3, int i3, String str4, String str5, String str6, int i4, int i5, String str7, String str8, String str9, String str10, String str11, boolean z, int i6, Object obj) {
        int i7;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        boolean z2;
        int i8 = 2 % 2;
        int i9 = (i6 & 1) != 0 ? accountContext.id : i;
        String str17 = (i6 & 2) != 0 ? accountContext.domain : str;
        String str18 = (i6 & 4) != 0 ? accountContext.userLogin : str2;
        if ((i6 & 8) != 0) {
            int i10 = ColorUtils + 17;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            i7 = accountContext.userState;
        } else {
            i7 = i2;
        }
        String str19 = (i6 & 16) != 0 ? accountContext.userStateDate : str3;
        int i12 = (i6 & 32) != 0 ? accountContext.userFlags : i3;
        String str20 = (i6 & 64) != 0 ? accountContext.phoneNumber : str4;
        String str21 = (i6 & 128) != 0 ? accountContext.code : str5;
        String str22 = (i6 & 256) != 0 ? accountContext.device : str6;
        int i13 = (i6 & 512) != 0 ? accountContext.skipAvailables : i4;
        int i14 = (i6 & 1024) != 0 ? accountContext.capabilities : i5;
        if ((i6 & 2048) != 0) {
            int i15 = IsEnabledMessageCompanion + 61;
            ColorUtils = i15 % 128;
            int i16 = i15 % 2;
            str12 = accountContext.providerUserObject;
        } else {
            str12 = str7;
        }
        if ((i6 & 4096) != 0) {
            String str23 = accountContext.providerDeviceObject;
            int i17 = IsEnabledMessageCompanion + 61;
            str13 = str23;
            ColorUtils = i17 % 128;
            int i18 = i17 % 2;
        } else {
            str13 = str8;
        }
        String str24 = (i6 & 8192) != 0 ? accountContext.blob : str9;
        String str25 = (i6 & 16384) != 0 ? accountContext.additionalProviderData : str10;
        if ((i6 & 32768) != 0) {
            str15 = str25;
            int i19 = IsEnabledMessageCompanion + 39;
            str14 = str24;
            ColorUtils = i19 % 128;
            int i20 = i19 % 2;
            str16 = accountContext.version;
        } else {
            str14 = str24;
            str15 = str25;
            str16 = str11;
        }
        if ((i6 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            int i21 = IsEnabledMessageCompanion + 109;
            ColorUtils = i21 % 128;
            if (i21 % 2 != 0) {
                boolean z3 = accountContext.isByPass;
                throw null;
            }
            z2 = accountContext.isByPass;
        } else {
            z2 = z;
        }
        return accountContext.copy(i9, str17, str18, i7, str19, i12, str20, str21, str22, i13, i14, str12, str13, str14, str15, str16, z2);
    }

    public AccountContext() {
        this(0, null, null, 0, null, 0, null, null, null, 0, 0, null, null, null, null, null, false, 131071, null);
    }
}
