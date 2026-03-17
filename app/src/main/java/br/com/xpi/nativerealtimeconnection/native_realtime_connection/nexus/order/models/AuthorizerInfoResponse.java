package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0017J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0017J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0017J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0017J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0017J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0017J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0017J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0017J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0017JÜ\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b3\u0010\u0017R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\b4\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b5\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b6\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b\u000e\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b\u0010\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b\u000f\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b7\u0010\u0017R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00102\u001a\u0004\b8\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b9\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b:\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b;\u0010\u0017R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b<\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b=\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b>\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b?\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b@\u0010\u0017"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/AuthorizerInfoResponse;", "", "", "messageVersion", "advisor", "userType", "source", "clientCode", "expireDate", "timeInForce", FirebaseAnalytics.Event.LOGIN, "uniqueID", "messageType", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "isManager", "isTradingDesk", "isMultiUser", "referenceID", "market", "bypassSuitability", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/AuthorizerInfoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAdvisor", "getBypassSuitability", "getClientCode", "getExpireDate", "getLogin", "getMarket", "getMessageType", "getMessageVersion", "getPort", "getReferenceID", "getSource", "getTimeInForce", "getUniqueID", "getUserType"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AuthorizerInfoResponse {

    @SerializedName("advisor")
    private final String advisor;

    @SerializedName("bypassSuitability")
    private final String bypassSuitability;

    @SerializedName("clientCode")
    private final String clientCode;

    @SerializedName("expireDate")
    private final String expireDate;

    @SerializedName("isManager")
    private final String isManager;

    @SerializedName("isMultiUser")
    private final String isMultiUser;

    @SerializedName("isTradingDesk")
    private final String isTradingDesk;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    private final String login;

    @SerializedName("market")
    private final String market;

    @SerializedName("messageType")
    private final String messageType;

    @SerializedName("messageVersion")
    private final String messageVersion;

    @SerializedName(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT)
    private final String port;

    @SerializedName("referenceId")
    private final String referenceID;

    @SerializedName("source")
    private final String source;

    @SerializedName("timeInForce")
    private final String timeInForce;

    @SerializedName("uniqueId")
    private final String uniqueID;

    @SerializedName("userType")
    private final String userType;

    public AuthorizerInfoResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        this.messageVersion = str;
        this.advisor = str2;
        this.userType = str3;
        this.source = str4;
        this.clientCode = str5;
        this.expireDate = str6;
        this.timeInForce = str7;
        this.login = str8;
        this.uniqueID = str9;
        this.messageType = str10;
        this.port = str11;
        this.isManager = str12;
        this.isTradingDesk = str13;
        this.isMultiUser = str14;
        this.referenceID = str15;
        this.market = str16;
        this.bypassSuitability = str17;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuthorizerInfoResponse(messageVersion=");
        sb.append(this.messageVersion);
        sb.append(", advisor=");
        sb.append(this.advisor);
        sb.append(", userType=");
        sb.append(this.userType);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", clientCode=");
        sb.append(this.clientCode);
        sb.append(", expireDate=");
        sb.append(this.expireDate);
        sb.append(", timeInForce=");
        sb.append(this.timeInForce);
        sb.append(", login=");
        sb.append(this.login);
        sb.append(", uniqueID=");
        sb.append(this.uniqueID);
        sb.append(", messageType=");
        sb.append(this.messageType);
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", isManager=");
        sb.append(this.isManager);
        sb.append(", isTradingDesk=");
        sb.append(this.isTradingDesk);
        sb.append(", isMultiUser=");
        sb.append(this.isMultiUser);
        sb.append(", referenceID=");
        sb.append(this.referenceID);
        sb.append(", market=");
        sb.append(this.market);
        sb.append(", bypassSuitability=");
        sb.append(this.bypassSuitability);
        sb.append(')');
        return sb.toString();
    }

    public final String isTradingDesk() {
        return this.isTradingDesk;
    }

    public final String isMultiUser() {
        return this.isMultiUser;
    }

    public final String isManager() {
        return this.isManager;
    }

    public final int hashCode() {
        String str = this.messageVersion;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.advisor;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.userType;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.source;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.clientCode;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.expireDate;
        int iHashCode6 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.timeInForce;
        int iHashCode7 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.login;
        int iHashCode8 = str8 == null ? 0 : str8.hashCode();
        String str9 = this.uniqueID;
        int iHashCode9 = str9 == null ? 0 : str9.hashCode();
        String str10 = this.messageType;
        int iHashCode10 = str10 == null ? 0 : str10.hashCode();
        String str11 = this.port;
        int iHashCode11 = str11 == null ? 0 : str11.hashCode();
        String str12 = this.isManager;
        int iHashCode12 = str12 == null ? 0 : str12.hashCode();
        String str13 = this.isTradingDesk;
        int iHashCode13 = str13 == null ? 0 : str13.hashCode();
        String str14 = this.isMultiUser;
        int iHashCode14 = str14 == null ? 0 : str14.hashCode();
        String str15 = this.referenceID;
        int iHashCode15 = str15 == null ? 0 : str15.hashCode();
        String str16 = this.market;
        int iHashCode16 = str16 == null ? 0 : str16.hashCode();
        String str17 = this.bypassSuitability;
        return (((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + (str17 != null ? str17.hashCode() : 0);
    }

    public final String getUserType() {
        return this.userType;
    }

    public final String getUniqueID() {
        return this.uniqueID;
    }

    public final String getTimeInForce() {
        return this.timeInForce;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getReferenceID() {
        return this.referenceID;
    }

    public final String getPort() {
        return this.port;
    }

    public final String getMessageVersion() {
        return this.messageVersion;
    }

    public final String getMessageType() {
        return this.messageType;
    }

    public final String getMarket() {
        return this.market;
    }

    public final String getLogin() {
        return this.login;
    }

    public final String getExpireDate() {
        return this.expireDate;
    }

    public final String getClientCode() {
        return this.clientCode;
    }

    public final String getBypassSuitability() {
        return this.bypassSuitability;
    }

    public final String getAdvisor() {
        return this.advisor;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthorizerInfoResponse)) {
            return false;
        }
        AuthorizerInfoResponse authorizerInfoResponse = (AuthorizerInfoResponse) other;
        return Intrinsics.areEqual(this.messageVersion, authorizerInfoResponse.messageVersion) && Intrinsics.areEqual(this.advisor, authorizerInfoResponse.advisor) && Intrinsics.areEqual(this.userType, authorizerInfoResponse.userType) && Intrinsics.areEqual(this.source, authorizerInfoResponse.source) && Intrinsics.areEqual(this.clientCode, authorizerInfoResponse.clientCode) && Intrinsics.areEqual(this.expireDate, authorizerInfoResponse.expireDate) && Intrinsics.areEqual(this.timeInForce, authorizerInfoResponse.timeInForce) && Intrinsics.areEqual(this.login, authorizerInfoResponse.login) && Intrinsics.areEqual(this.uniqueID, authorizerInfoResponse.uniqueID) && Intrinsics.areEqual(this.messageType, authorizerInfoResponse.messageType) && Intrinsics.areEqual(this.port, authorizerInfoResponse.port) && Intrinsics.areEqual(this.isManager, authorizerInfoResponse.isManager) && Intrinsics.areEqual(this.isTradingDesk, authorizerInfoResponse.isTradingDesk) && Intrinsics.areEqual(this.isMultiUser, authorizerInfoResponse.isMultiUser) && Intrinsics.areEqual(this.referenceID, authorizerInfoResponse.referenceID) && Intrinsics.areEqual(this.market, authorizerInfoResponse.market) && Intrinsics.areEqual(this.bypassSuitability, authorizerInfoResponse.bypassSuitability);
    }

    public final AuthorizerInfoResponse copy(String messageVersion, String advisor, String userType, String source, String clientCode, String expireDate, String timeInForce, String login, String uniqueID, String messageType, String port, String isManager, String isTradingDesk, String isMultiUser, String referenceID, String market, String bypassSuitability) {
        return new AuthorizerInfoResponse(messageVersion, advisor, userType, source, clientCode, expireDate, timeInForce, login, uniqueID, messageType, port, isManager, isTradingDesk, isMultiUser, referenceID, market, bypassSuitability);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUniqueID() {
        return this.uniqueID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLogin() {
        return this.login;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTimeInForce() {
        return this.timeInForce;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExpireDate() {
        return this.expireDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClientCode() {
        return this.clientCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdvisor() {
        return this.advisor;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBypassSuitability() {
        return this.bypassSuitability;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMarket() {
        return this.market;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getReferenceID() {
        return this.referenceID;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getIsMultiUser() {
        return this.isMultiUser;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getIsTradingDesk() {
        return this.isTradingDesk;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getIsManager() {
        return this.isManager;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMessageType() {
        return this.messageType;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageVersion() {
        return this.messageVersion;
    }
}
