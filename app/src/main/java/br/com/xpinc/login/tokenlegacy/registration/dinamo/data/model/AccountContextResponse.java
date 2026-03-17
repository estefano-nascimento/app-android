package br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0019J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0019J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001bJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001bJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u001bJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u001bJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001bJ\u0010\u0010*\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b*\u0010+JÈ\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020\u00142\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u0019J\u0010\u00102\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b2\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b6\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b7\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b8\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b9\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b:\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b;\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b<\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b=\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b>\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b?\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b@\u0010\u001bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00105\u001a\u0004\bA\u0010\u001bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00105\u001a\u0004\bB\u0010\u001bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\bC\u0010\u001bR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00105\u001a\u0004\bD\u0010\u001bR\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010E\u001a\u0004\b\u0015\u0010+"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/AccountContextResponse;", "", "", "id", "", DynamicLink.Builder.KEY_DOMAIN, "userLogin", "userState", "userStateDate", "userFlags", "phoneNumber", "code", "device", "skipAvailables", "capabilities", "providerUserObject", "providerDeviceObject", "blob", "additionalProviderData", EventHubConstants.EventDataKeys.VERSION, "", "isByPass", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "()Z", "copy", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/AccountContextResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getDomain", "getUserLogin", "getUserState", "getUserStateDate", "getUserFlags", "getPhoneNumber", "getCode", "getDevice", "getSkipAvailables", "getCapabilities", "getProviderUserObject", "getProviderDeviceObject", "getBlob", "getAdditionalProviderData", "getVersion", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountContextResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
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

    public AccountContextResponse(int i, String str, String str2, int i2, String str3, int i3, String str4, String str5, String str6, int i4, int i5, String str7, String str8, String str9, String str10, String str11, boolean z) {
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
    public /* synthetic */ AccountContextResponse(int i, String str, String str2, int i2, String str3, int i3, String str4, String str5, String str6, int i4, int i5, String str7, String str8, String str9, String str10, String str11, boolean z, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        int i7;
        String str12;
        String str13;
        String str14;
        int i8;
        int i9;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        int i10;
        String str20;
        boolean z2;
        if ((i6 & 1) != 0) {
            int i11 = 2 % 2;
            i7 = 0;
        } else {
            i7 = i;
        }
        if ((i6 & 2) != 0) {
            int i12 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 23 / 0;
            }
            str12 = "";
        } else {
            str12 = str;
        }
        if ((i6 & 4) != 0) {
            int i14 = IsEnabledMessage + 111;
            IsEnabledMessageCompanion = i14 % 128;
            if (i14 % 2 != 0) {
                int i15 = 62 / 0;
            }
            str13 = "";
        } else {
            str13 = str2;
        }
        int i16 = (i6 & 8) != 0 ? 0 : i2;
        if ((i6 & 16) != 0) {
            int i17 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i17 % 128;
            if (i17 % 2 != 0) {
                int i18 = 34 / 0;
            }
            int i19 = 2 % 2;
            str14 = "";
        } else {
            str14 = str3;
        }
        if ((i6 & 32) != 0) {
            int i20 = IsEnabledMessageCompanion + 101;
            IsEnabledMessage = i20 % 128;
            int i21 = i20 % 2;
            int i22 = 2 % 2;
            i8 = 0;
        } else {
            i8 = i3;
        }
        String str21 = (i6 & 64) == 0 ? str4 : "";
        String str22 = (i6 & 128) != 0 ? null : str5;
        String str23 = (i6 & 256) != 0 ? null : str6;
        if ((i6 & 512) != 0) {
            int i23 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i23 % 128;
            i9 = i23 % 2 == 0 ? 1 : 0;
        } else {
            i9 = i4;
        }
        int i24 = (i6 & 1024) != 0 ? 0 : i5;
        if ((i6 & 2048) != 0) {
            int i25 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i25 % 128;
            if (i25 % 2 != 0) {
                int i26 = 2 % 2;
            }
            str15 = null;
        } else {
            str15 = str7;
        }
        if ((i6 & 4096) != 0) {
            int i27 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i27 % 128;
            int i28 = i27 % 2;
            str16 = null;
        } else {
            str16 = str8;
        }
        if ((i6 & 8192) != 0) {
            int i29 = IsEnabledMessageCompanion + 43;
            str17 = str16;
            IsEnabledMessage = i29 % 128;
            int i30 = i29 % 2;
            str18 = null;
        } else {
            str17 = str16;
            str18 = str9;
        }
        String str24 = (i6 & 16384) != 0 ? null : str10;
        if ((i6 & 32768) != 0) {
            int i31 = IsEnabledMessageCompanion + 125;
            str19 = str24;
            IsEnabledMessage = i31 % 128;
            i10 = 2;
            int i32 = i31 % 2;
            str20 = null;
        } else {
            str19 = str24;
            i10 = 2;
            str20 = str11;
        }
        if ((i6 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            int i33 = i10 % i10;
            z2 = false;
        } else {
            z2 = z;
        }
        this(i7, str12, str13, i16, str14, i8, str21, str22, str23, i9, i24, str15, str17, str18, str19, str20, z2);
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
        StringBuilder sb = new StringBuilder("AccountContextResponse(id=");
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
        int i7 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean isByPass() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isByPass;
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i;
        int iHashCode3;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int iHashCode4 = this.domain.hashCode();
        int iHashCode5 = this.userLogin.hashCode();
        int i6 = this.userState;
        int iHashCode6 = this.userStateDate.hashCode();
        int i7 = this.userFlags;
        int iHashCode7 = this.phoneNumber.hashCode();
        String str = this.code;
        if (str == null) {
            int i8 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 / 4;
            }
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.device;
        int iHashCode8 = str2 == null ? 0 : str2.hashCode();
        int i10 = this.skipAvailables;
        int i11 = this.capabilities;
        String str3 = this.providerUserObject;
        if (str3 == null) {
            int i12 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.providerDeviceObject;
        int iHashCode9 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.blob;
        int iHashCode10 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.additionalProviderData;
        if (str6 == null) {
            int i14 = IsEnabledMessageCompanion + 25;
            i = iHashCode10;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            iHashCode3 = 0;
        } else {
            i = iHashCode10;
            iHashCode3 = str6.hashCode();
        }
        String str7 = this.version;
        return (((((((((((((((((((((((((((((((i5 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + i6) * 31) + iHashCode6) * 31) + i7) * 31) + iHashCode7) * 31) + iHashCode) * 31) + iHashCode8) * 31) + i10) * 31) + i11) * 31) + iHashCode2) * 31) + iHashCode9) * 31) + i) * 31) + iHashCode3) * 31) + (str7 != null ? str7.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isByPass);
    }

    public final String getVersion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.version;
        int i4 = i3 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getUserStateDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.userStateDate;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int getUserState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.userState;
        int i6 = i2 + 35;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getUserLogin() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.userLogin;
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return str;
    }

    public final int getUserFlags() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.userFlags;
        int i6 = i3 + 77;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int getSkipAvailables() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.skipAvailables;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getProviderUserObject() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.providerUserObject;
        int i4 = i2 + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getProviderDeviceObject() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.providerDeviceObject;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPhoneNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.phoneNumber;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDomain() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.domain;
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return str;
    }

    public final String getDevice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.device;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getCapabilities() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.capabilities;
        int i6 = i3 + 43;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBlob() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.blob;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAdditionalProviderData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.additionalProviderData;
        int i4 = i2 + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountContextResponse)) {
            return false;
        }
        AccountContextResponse accountContextResponse = (AccountContextResponse) other;
        if (this.id != accountContextResponse.id || !Intrinsics.areEqual(this.domain, accountContextResponse.domain)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.userLogin, accountContextResponse.userLogin)) {
            int i2 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 25 / 0;
            }
            return false;
        }
        if (this.userState != accountContextResponse.userState) {
            int i4 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.userStateDate, accountContextResponse.userStateDate) && this.userFlags == accountContextResponse.userFlags && Intrinsics.areEqual(this.phoneNumber, accountContextResponse.phoneNumber)) {
            if (!(!Intrinsics.areEqual(this.code, accountContextResponse.code))) {
                if (!Intrinsics.areEqual(this.device, accountContextResponse.device) || this.skipAvailables != accountContextResponse.skipAvailables) {
                    return false;
                }
                if (this.capabilities != accountContextResponse.capabilities) {
                    int i6 = IsEnabledMessageCompanion + 113;
                    IsEnabledMessage = i6 % 128;
                    return i6 % 2 == 0;
                }
                if (!Intrinsics.areEqual(this.providerUserObject, accountContextResponse.providerUserObject)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.providerDeviceObject, accountContextResponse.providerDeviceObject)) {
                    return Intrinsics.areEqual(this.blob, accountContextResponse.blob) && Intrinsics.areEqual(this.additionalProviderData, accountContextResponse.additionalProviderData) && Intrinsics.areEqual(this.version, accountContextResponse.version) && this.isByPass == accountContextResponse.isByPass;
                }
                int i7 = IsEnabledMessage + 71;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            int i9 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        return false;
    }

    public final AccountContextResponse copy(int id, String domain, String userLogin, int userState, String userStateDate, int userFlags, String phoneNumber, String code, String device, int skipAvailables, int capabilities, String providerUserObject, String providerDeviceObject, String blob, String additionalProviderData, String version, boolean isByPass) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(domain, "");
        Intrinsics.checkNotNullParameter(userLogin, "");
        Intrinsics.checkNotNullParameter(userStateDate, "");
        Intrinsics.checkNotNullParameter(phoneNumber, "");
        AccountContextResponse accountContextResponse = new AccountContextResponse(id, domain, userLogin, userState, userStateDate, userFlags, phoneNumber, code, device, skipAvailables, capabilities, providerUserObject, providerDeviceObject, blob, additionalProviderData, version, isByPass);
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return accountContextResponse;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.device;
        int i4 = i2 + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.phoneNumber;
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        return str;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.userFlags;
        int i6 = i2 + 67;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.userStateDate;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userState;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userLogin;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.domain;
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        return str;
    }

    public final boolean component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isByPass;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.version;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.additionalProviderData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.blob;
        }
        throw null;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.providerDeviceObject;
        }
        throw null;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.providerUserObject;
        }
        throw null;
    }

    public final int component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.capabilities;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return i4;
    }

    public final int component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.skipAvailables;
        }
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AccountContextResponse copy$default(AccountContextResponse accountContextResponse, int i, String str, String str2, int i2, String str3, int i3, String str4, String str5, String str6, int i4, int i5, String str7, String str8, String str9, String str10, String str11, boolean z, int i6, Object obj) {
        int i7;
        String str12;
        int i8;
        String str13;
        String str14;
        int i9;
        String str15;
        String str16;
        int i10 = 2 % 2;
        if ((i6 & 1) != 0) {
            int i11 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            i7 = accountContextResponse.id;
        } else {
            i7 = i;
        }
        if ((i6 & 2) != 0) {
            int i13 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                String str17 = accountContextResponse.domain;
                throw null;
            }
            str12 = accountContextResponse.domain;
        } else {
            str12 = str;
        }
        String str18 = (i6 & 4) != 0 ? accountContextResponse.userLogin : str2;
        int i14 = (i6 & 8) != 0 ? accountContextResponse.userState : i2;
        String str19 = (i6 & 16) != 0 ? accountContextResponse.userStateDate : str3;
        if ((i6 & 32) != 0) {
            int i15 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i15 % 128;
            if (i15 % 2 != 0) {
                i8 = accountContextResponse.userFlags;
                int i16 = 18 / 0;
            } else {
                i8 = accountContextResponse.userFlags;
            }
        } else {
            i8 = i3;
        }
        if ((i6 & 64) != 0) {
            int i17 = IsEnabledMessage;
            int i18 = i17 + 21;
            IsEnabledMessageCompanion = i18 % 128;
            int i19 = i18 % 2;
            str13 = accountContextResponse.phoneNumber;
            int i20 = i17 + 81;
            IsEnabledMessageCompanion = i20 % 128;
            int i21 = i20 % 2;
        } else {
            str13 = str4;
        }
        if ((i6 & 128) != 0) {
            int i22 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i22 % 128;
            if (i22 % 2 != 0) {
                String str20 = accountContextResponse.code;
                throw null;
            }
            str14 = accountContextResponse.code;
        } else {
            str14 = str5;
        }
        String str21 = (i6 & 256) != 0 ? accountContextResponse.device : str6;
        if ((i6 & 512) != 0) {
            int i23 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i23 % 128;
            if (i23 % 2 != 0) {
                int i24 = accountContextResponse.skipAvailables;
                throw null;
            }
            i9 = accountContextResponse.skipAvailables;
        } else {
            i9 = i4;
        }
        int i25 = (i6 & 1024) != 0 ? accountContextResponse.capabilities : i5;
        String str22 = (i6 & 2048) != 0 ? accountContextResponse.providerUserObject : str7;
        if ((i6 & 4096) != 0) {
            int i26 = IsEnabledMessageCompanion + 57;
            str15 = str22;
            IsEnabledMessage = i26 % 128;
            if (i26 % 2 == 0) {
                String str23 = accountContextResponse.providerDeviceObject;
                throw null;
            }
            str16 = accountContextResponse.providerDeviceObject;
        } else {
            str15 = str22;
            str16 = str8;
        }
        return accountContextResponse.copy(i7, str12, str18, i14, str19, i8, str13, str14, str21, i9, i25, str15, str16, (i6 & 8192) != 0 ? accountContextResponse.blob : str9, (i6 & 16384) != 0 ? accountContextResponse.additionalProviderData : str10, (i6 & 32768) != 0 ? accountContextResponse.version : str11, (i6 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? accountContextResponse.isByPass : z);
    }

    public AccountContextResponse() {
        this(0, null, null, 0, null, 0, null, null, null, 0, 0, null, null, null, null, null, false, 131071, null);
    }
}
