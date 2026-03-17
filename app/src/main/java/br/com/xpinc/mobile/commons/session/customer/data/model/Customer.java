package br.com.xpinc.mobile.commons.session.customer.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.common.Scopes;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b7\b\u0086\b\u0018\u0000 \u008c\u00012\u00020\u0001:\u0004\u008c\u0001\u008d\u0001B«\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u000b¢\u0006\u0004\b(\u0010%J\r\u0010)\u001a\u00020\u000b¢\u0006\u0004\b)\u0010%J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010+J\u0010\u0010.\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b0\u0010/J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010+J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010+J\u0012\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010+J\u0010\u00106\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b6\u0010/J\u0010\u00107\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b7\u0010%J\u0010\u00108\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b8\u0010%J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010+J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010+J\u0010\u0010;\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b;\u0010/J\u0012\u0010<\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b<\u00104J\u0012\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b=\u00104J\u0012\u0010>\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b>\u00104J\u0010\u0010?\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b?\u0010%J\u0010\u0010@\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b@\u0010%J\u0012\u0010A\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bA\u0010+J\u0012\u0010B\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u0010+J\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u0010+J\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010+J\u0010\u0010E\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bE\u0010+J\u0012\u0010F\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010 HÆ\u0003¢\u0006\u0004\bH\u0010IJ¼\u0002\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 HÆ\u0001¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0006¢\u0006\u0004\bL\u0010/J\u001a\u0010O\u001a\u00020\u000b2\b\u0010N\u001a\u0004\u0018\u00010MHÖ\u0003¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bQ\u0010/J\u0010\u0010R\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bR\u0010+J\u001d\u0010W\u001a\u00020V2\u0006\u0010T\u001a\u00020S2\u0006\u0010U\u001a\u00020\u0006¢\u0006\u0004\bW\u0010XR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010Y\u001a\u0004\bZ\u0010+R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010Y\u001a\u0004\b[\u0010+R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010Y\u001a\u0004\b\\\u0010+R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010]\u001a\u0004\b^\u0010/R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010]\u001a\u0004\b_\u0010/R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010Y\u001a\u0004\b`\u0010+\"\u0004\ba\u0010bR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010Y\u001a\u0004\bc\u0010+\"\u0004\bd\u0010bR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010e\u001a\u0004\bf\u00104\"\u0004\bg\u0010hR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010Y\u001a\u0004\bi\u0010+\"\u0004\bj\u0010bR\"\u0010\u000e\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010]\u001a\u0004\bk\u0010/\"\u0004\bl\u0010mR\"\u0010\u000f\u001a\u00020\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010n\u001a\u0004\bo\u0010%\"\u0004\bp\u0010qR\"\u0010\u0010\u001a\u00020\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010n\u001a\u0004\br\u0010%\"\u0004\bs\u0010qR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010Y\u001a\u0004\bt\u0010+\"\u0004\bu\u0010bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010Y\u001a\u0004\bv\u0010+\"\u0004\bw\u0010bR\"\u0010\u0013\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010]\u001a\u0004\bx\u0010/\"\u0004\by\u0010mR$\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010e\u001a\u0004\b\u0014\u00104\"\u0004\bz\u0010hR$\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010e\u001a\u0004\b\u0015\u00104\"\u0004\b{\u0010hR$\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010e\u001a\u0004\b\u0016\u00104\"\u0004\b|\u0010hR\u001a\u0010\u0017\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010n\u001a\u0004\b}\u0010%R\u001a\u0010\u0018\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010n\u001a\u0004\b~\u0010%R%\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0013\n\u0004\b\u0019\u0010Y\u001a\u0004\b\u007f\u0010+\"\u0005\b\u0080\u0001\u0010bR&\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001a\u0010Y\u001a\u0005\b\u0081\u0001\u0010+\"\u0005\b\u0082\u0001\u0010bR&\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010Y\u001a\u0005\b\u0083\u0001\u0010+\"\u0005\b\u0084\u0001\u0010bR&\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010Y\u001a\u0005\b\u0085\u0001\u0010+\"\u0005\b\u0086\u0001\u0010bR\u001b\u0010\u001d\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\r\n\u0004\b\u001d\u0010Y\u001a\u0005\b\u0087\u0001\u0010+R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001f\u0010\u0088\u0001\u001a\u0005\b\u0089\u0001\u0010GR\u001e\u0010!\u001a\u0004\u0018\u00010 8\u0007X\u0087\u0004¢\u0006\u000e\n\u0005\b!\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u0010I"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "Landroid/os/Parcelable;", "", "branch", "account", "name", "", "entityType", "brand", "credentials", "encryptionIv", "", "hasBiometry", SpaySdk.DEVICE_ID, "type", "hasAbs", "hasOffshore", "cpf", "uniqueId", "officeType", "isPrivate", "isUnique", "isRPPS", "byPass", "hasToken", Scopes.EMAIL, "cellPhoneDDD", "cellPhone", "advisorCode", "agency", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer$CompanyUser;", "companyUser", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/LoginProfileType;", "loginProfileType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer$CompanyUser;Lbr/com/xpinc/mobile/commons/session/customer/data/model/LoginProfileType;)V", "isPJ", "()Z", "isCorrectOfficeCode", "(Ljava/lang/String;)Z", "isOwner", "isCoOwner", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "component8", "()Ljava/lang/Boolean;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "()Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer$CompanyUser;", "component27", "()Lbr/com/xpinc/mobile/commons/session/customer/data/model/LoginProfileType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer$CompanyUser;Lbr/com/xpinc/mobile/commons/session/customer/data/model/LoginProfileType;)Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getBranch", "getAccount", "getName", "I", "getEntityType", "getBrand", "getCredentials", "setCredentials", "(Ljava/lang/String;)V", "getEncryptionIv", "setEncryptionIv", "Ljava/lang/Boolean;", "getHasBiometry", "setHasBiometry", "(Ljava/lang/Boolean;)V", "getDeviceId", "setDeviceId", "getType", "setType", "(I)V", "Z", "getHasAbs", "setHasAbs", "(Z)V", "getHasOffshore", "setHasOffshore", "getCpf", "setCpf", "getUniqueId", "setUniqueId", "getOfficeType", "setOfficeType", "setPrivate", "setUnique", "setRPPS", "getByPass", "getHasToken", "getEmail", "setEmail", "getCellPhoneDDD", "setCellPhoneDDD", "getCellPhone", "setCellPhone", "getAdvisorCode", "setAdvisorCode", "getAgency", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer$CompanyUser;", "getCompanyUser", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/LoginProfileType;", "getLoginProfileType", "Companion", "CompanyUser"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Customer implements Parcelable {
    private static final int B2B_NUMBER = 2;
    private static final int B2C_NUMBER = 1;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static final int NONE_NUMBER = 0;
    public static final int TYPE_PF = 0;
    public static final int TYPE_PJ = 1;
    private final String account;
    private String advisorCode;
    private final String agency;
    private final String branch;
    private final int brand;
    private final boolean byPass;
    private String cellPhone;
    private String cellPhoneDDD;
    private final CompanyUser companyUser;
    private String cpf;
    private String credentials;
    private String deviceId;
    private String email;
    private String encryptionIv;
    private final int entityType;
    private boolean hasAbs;
    private Boolean hasBiometry;
    private boolean hasOffshore;
    private final boolean hasToken;
    private Boolean isPrivate;
    private Boolean isRPPS;
    private Boolean isUnique;
    private final LoginProfileType loginProfileType;
    private final String name;
    private int officeType;
    private int type;
    private String uniqueId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<Customer> CREATOR = new Creator();
    private static final HashMap<String, Integer> officeTypeHash = MapsKt.hashMapOf(TuplesKt.to(CoreConstants.Wrapper.Name.NONE, 0), TuplesKt.to("b2c", 1), TuplesKt.to("b2b", 2));

    public Customer(String str, String str2, String str3, int i, int i2, String str4, String str5, Boolean bool, String str6, int i3, boolean z, boolean z2, String str7, String str8, int i4, Boolean bool2, Boolean bool3, Boolean bool4, boolean z3, boolean z4, String str9, String str10, String str11, String str12, String str13, CompanyUser companyUser, LoginProfileType loginProfileType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str13, "");
        this.branch = str;
        this.account = str2;
        this.name = str3;
        this.entityType = i;
        this.brand = i2;
        this.credentials = str4;
        this.encryptionIv = str5;
        this.hasBiometry = bool;
        this.deviceId = str6;
        this.type = i3;
        this.hasAbs = z;
        this.hasOffshore = z2;
        this.cpf = str7;
        this.uniqueId = str8;
        this.officeType = i4;
        this.isPrivate = bool2;
        this.isUnique = bool3;
        this.isRPPS = bool4;
        this.byPass = z3;
        this.hasToken = z4;
        this.email = str9;
        this.cellPhoneDDD = str10;
        this.cellPhone = str11;
        this.advisorCode = str12;
        this.agency = str13;
        this.companyUser = companyUser;
        this.loginProfileType = loginProfileType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Customer(String str, String str2, String str3, int i, int i2, String str4, String str5, Boolean bool, String str6, int i3, boolean z, boolean z2, String str7, String str8, int i4, Boolean bool2, Boolean bool3, Boolean bool4, boolean z3, boolean z4, String str9, String str10, String str11, String str12, String str13, CompanyUser companyUser, LoginProfileType loginProfileType, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        int i6;
        String str14;
        int i7;
        String str15;
        String str16;
        Boolean bool5;
        boolean z5;
        LoginProfileType loginProfileType2;
        if ((i5 & 16) != 0) {
            int i8 = 2 % 2;
            i6 = 3;
        } else {
            i6 = i2;
        }
        Object obj = null;
        if ((i5 & 32) != 0) {
            int i9 = ColorUtils + 125;
            int i10 = i9 % 128;
            ColorUtilsCompanion = i10;
            if (i9 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i11 = i10 + 65;
            ColorUtils = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 2 % 2;
            }
            str14 = "";
        } else {
            str14 = str4;
        }
        String str17 = (i5 & 64) != 0 ? "" : str5;
        Boolean bool6 = (i5 & 128) != 0 ? null : bool;
        String str18 = (i5 & 256) != 0 ? null : str6;
        if ((i5 & 512) != 0) {
            int i13 = ColorUtils + 25;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
            i7 = 0;
        } else {
            i7 = i3;
        }
        boolean z6 = (i5 & 1024) != 0 ? false : z;
        boolean z7 = (i5 & 2048) != 0 ? false : z2;
        if ((i5 & 4096) != 0) {
            int i15 = ColorUtilsCompanion + 17;
            ColorUtils = i15 % 128;
            if (i15 % 2 == 0) {
                throw null;
            }
            str15 = null;
        } else {
            str15 = str7;
        }
        if ((i5 & 8192) != 0) {
            int i16 = ColorUtilsCompanion + 81;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            int i18 = 2 % 2;
            str16 = null;
        } else {
            str16 = str8;
        }
        int i19 = (i5 & 16384) != 0 ? 0 : i4;
        Boolean bool7 = (32768 & i5) != 0 ? null : bool2;
        if ((65536 & i5) != 0) {
            int i20 = ColorUtils + 35;
            ColorUtilsCompanion = i20 % 128;
            if (i20 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            bool5 = null;
        } else {
            bool5 = bool3;
        }
        Boolean bool8 = (131072 & i5) != 0 ? null : bool4;
        boolean z8 = (262144 & i5) != 0 ? false : z3;
        if ((524288 & i5) != 0) {
            int i21 = 2 % 2;
            z5 = false;
        } else {
            z5 = z4;
        }
        String str19 = (1048576 & i5) != 0 ? "" : str9;
        String str20 = (2097152 & i5) != 0 ? "" : str10;
        String str21 = (4194304 & i5) != 0 ? "" : str11;
        String str22 = (8388608 & i5) != 0 ? "" : str12;
        String str23 = (16777216 & i5) != 0 ? "0001" : str13;
        CompanyUser companyUser2 = (33554432 & i5) != 0 ? null : companyUser;
        if ((i5 & 67108864) != 0) {
            int i22 = ColorUtils + 89;
            ColorUtilsCompanion = i22 % 128;
            int i23 = i22 % 2;
            loginProfileType2 = null;
        } else {
            loginProfileType2 = loginProfileType;
        }
        this(str, str2, str3, i, i6, str14, str17, bool6, str18, i7, z6, z7, str15, str16, i19, bool7, bool5, bool8, z8, z5, str19, str20, str21, str22, str23, companyUser2, loginProfileType2);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000b8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer$Companion;", "", "<init>", "()V", "", "TYPE_PJ", "I", "TYPE_PF", "NONE_NUMBER", "B2C_NUMBER", "B2B_NUMBER", "Ljava/util/HashMap;", "", "officeTypeHash", "Ljava/util/HashMap;", "getOfficeTypeHash", "()Ljava/util/HashMap;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public final HashMap<String, Integer> getOfficeTypeHash() {
            int i = 2 % 2;
            int i2 = FlutterError + 9;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return Customer.access$getOfficeTypeHash$cp();
            }
            Customer.access$getOfficeTypeHash$cp();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 75;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 83 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isCorrectOfficeCode(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtilsCompanion
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r2)
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xpinc.mobile.commons.session.customer.data.model.Customer.officeTypeHash
            java.lang.Object r2 = r1.get(r9)
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            if (r2 == 0) goto L23
            r6 = r4
            goto L35
        L23:
            r3 = r4
            goto L74
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r2)
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xpinc.mobile.commons.session.customer.data.model.Customer.officeTypeHash
            java.lang.Object r2 = r1.get(r9)
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            if (r2 == 0) goto L74
            r6 = r3
        L35:
            int r2 = r2.intValue()
            if (r2 != r4) goto L73
            int r2 = br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtilsCompanion
            int r2 = r2 + 15
            int r7 = r2 % 128
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtils = r7
            int r2 = r2 % r0
            java.lang.Object r2 = r1.get(r9)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r7 = r8.officeType
            if (r2 == 0) goto L73
            int r2 = r2.intValue()
            if (r2 != r7) goto L73
            java.lang.Boolean r9 = r8.isPrivate
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
            if (r9 != 0) goto L72
            java.lang.Boolean r9 = r8.isRPPS
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r5)
            if (r9 != 0) goto L72
            int r9 = br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtilsCompanion
            int r9 = r9 + 3
            int r1 = r9 % 128
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtils = r1
            int r9 = r9 % r0
            if (r9 != 0) goto L71
            int r0 = r0 % 4
        L71:
            r3 = r4
        L72:
            return r3
        L73:
            r3 = r6
        L74:
            java.lang.Object r9 = r1.get(r9)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r1 = r8.officeType
            if (r9 == 0) goto L8e
            int r2 = br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtilsCompanion
            int r2 = r2 + 77
            int r5 = r2 % 128
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtils = r5
            int r2 = r2 % r0
            int r9 = r9.intValue()
            if (r9 != r1) goto L8e
            goto L8f
        L8e:
            r4 = r3
        L8f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.session.customer.data.model.Customer.isCorrectOfficeCode(java.lang.String):boolean");
    }

    public final boolean isOwner() {
        int i = 2 % 2;
        if (this.loginProfileType != LoginProfileType.OWNER) {
            return false;
        }
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isCoOwner() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtils
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L19
            br.com.xpinc.mobile.commons.session.customer.data.model.LoginProfileType r1 = r5.loginProfileType
            br.com.xpinc.mobile.commons.session.customer.data.model.LoginProfileType r3 = br.com.xpinc.mobile.commons.session.customer.data.model.LoginProfileType.CO_OWNER
            r4 = 73
            int r4 = r4 / r2
            if (r1 != r3) goto L20
            goto L1f
        L19:
            br.com.xpinc.mobile.commons.session.customer.data.model.LoginProfileType r1 = r5.loginProfileType
            br.com.xpinc.mobile.commons.session.customer.data.model.LoginProfileType r3 = br.com.xpinc.mobile.commons.session.customer.data.model.LoginProfileType.CO_OWNER
            if (r1 != r3) goto L20
        L1f:
            r2 = 1
        L20:
            int r1 = br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtils
            int r1 = r1 + 85
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.session.customer.data.model.Customer.isCoOwner():boolean");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer$CompanyUser;", "Landroid/os/Parcelable;", "", "cpf", "fullName", Scopes.EMAIL, "phone", "profileName", "hashIdentifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCpf", "()Ljava/lang/String;", "getFullName", "getEmail", "getPhone", "getProfileName", "getHashIdentifier", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CompanyUser implements Parcelable {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion = 0;
        public static final String PROFILE_ADMIN = "Administrador";
        public static final String PROFILE_MASTER = "Master";
        public static final String PROFILE_OPERATOR = "Operador";
        public static final String PROFILE_VIEW = "Consulta";
        private final String cpf;
        private final String email;
        private final String fullName;
        private final String hashIdentifier;
        private final String phone;
        private final String profileName;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final Parcelable.Creator<CompanyUser> CREATOR = new Creator();

        public CompanyUser(String str, String str2, String str3, String str4, String str5, String str6) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            this.cpf = str;
            this.fullName = str2;
            this.email = str3;
            this.phone = str4;
            this.profileName = str5;
            this.hashIdentifier = str6;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ CompanyUser(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str7;
            String str8;
            if ((i & 16) != 0) {
                int i2 = ColorUtilsCompanion + 45;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 79;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                str7 = null;
            } else {
                str7 = str5;
            }
            if ((i & 32) != 0) {
                int i8 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                int i10 = 2 % 2;
                str8 = null;
            } else {
                str8 = str6;
            }
            this(str, str2, str3, str4, str7, str8);
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer$CompanyUser$Companion;", "", "<init>", "()V", "", "PROFILE_MASTER", "Ljava/lang/String;", "PROFILE_ADMIN", "PROFILE_OPERATOR", "PROFILE_VIEW"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.cpf);
            dest.writeString(this.fullName);
            dest.writeString(this.email);
            dest.writeString(this.phone);
            dest.writeString(this.profileName);
            dest.writeString(this.hashIdentifier);
            int i4 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String getProfileName() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.profileName;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getPhone() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 101;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.phone;
            int i5 = i3 + 79;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CompanyUser> {
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ CompanyUser[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 121;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    ColorUtilsCompanion(i);
                    throw null;
                }
                CompanyUser[] companyUserArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i4 = ColorUtilsCompanion + 45;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return companyUserArrColorUtilsCompanion;
                }
                throw null;
            }

            private static CompanyUser[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                int i4 = i3 % 128;
                FlutterError = i4;
                CompanyUser[] companyUserArr = new CompanyUser[i];
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i5 = i4 + 49;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return companyUserArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ CompanyUser createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 29;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    ColorUtils(parcel);
                    throw null;
                }
                CompanyUser companyUserColorUtils = ColorUtils(parcel);
                int i3 = FlutterError + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return companyUserColorUtils;
            }

            private static CompanyUser ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                CompanyUser companyUser = new CompanyUser(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                int i2 = ColorUtilsCompanion + 3;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return companyUser;
                }
                throw null;
            }
        }

        public final String getHashIdentifier() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.hashIdentifier;
            int i5 = i3 + 39;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getFullName() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.fullName;
            int i5 = i3 + 65;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getEmail() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 47;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.email;
            int i5 = i2 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getCpf() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.cpf;
            int i5 = i2 + 17;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        static {
            int i = FlutterError + 99;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.branch);
        dest.writeString(this.account);
        dest.writeString(this.name);
        dest.writeInt(this.entityType);
        dest.writeInt(this.brand);
        dest.writeString(this.credentials);
        dest.writeString(this.encryptionIv);
        Boolean bool = this.hasBiometry;
        if (bool == null) {
            int i4 = ColorUtilsCompanion + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
            int i6 = ColorUtilsCompanion + 101;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 / 2;
            }
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.deviceId);
        dest.writeInt(this.type);
        dest.writeInt(this.hasAbs ? 1 : 0);
        dest.writeInt(this.hasOffshore ? 1 : 0);
        dest.writeString(this.cpf);
        dest.writeString(this.uniqueId);
        dest.writeInt(this.officeType);
        Boolean bool2 = this.isPrivate;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
            int i8 = ColorUtils + 125;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        Boolean bool3 = this.isUnique;
        if (bool3 == null) {
            int i10 = ColorUtils + 115;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.isRPPS;
        if (bool4 == null) {
            int i12 = ColorUtilsCompanion + 53;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.byPass ? 1 : 0);
        dest.writeInt(this.hasToken ? 1 : 0);
        dest.writeString(this.email);
        dest.writeString(this.cellPhoneDDD);
        dest.writeString(this.cellPhone);
        dest.writeString(this.advisorCode);
        dest.writeString(this.agency);
        CompanyUser companyUser = this.companyUser;
        if (companyUser == null) {
            int i14 = ColorUtilsCompanion + 117;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            companyUser.writeToParcel(dest, flags);
        }
        LoginProfileType loginProfileType = this.loginProfileType;
        if (loginProfileType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(loginProfileType.name());
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.branch;
        String str2 = this.account;
        String str3 = this.name;
        int i2 = this.entityType;
        int i3 = this.brand;
        String str4 = this.credentials;
        String str5 = this.encryptionIv;
        Boolean bool = this.hasBiometry;
        String str6 = this.deviceId;
        int i4 = this.type;
        boolean z = this.hasAbs;
        boolean z2 = this.hasOffshore;
        String str7 = this.cpf;
        String str8 = this.uniqueId;
        int i5 = this.officeType;
        Boolean bool2 = this.isPrivate;
        Boolean bool3 = this.isUnique;
        Boolean bool4 = this.isRPPS;
        boolean z3 = this.byPass;
        boolean z4 = this.hasToken;
        String str9 = this.email;
        String str10 = this.cellPhoneDDD;
        String str11 = this.cellPhone;
        String str12 = this.advisorCode;
        String str13 = this.agency;
        CompanyUser companyUser = this.companyUser;
        LoginProfileType loginProfileType = this.loginProfileType;
        StringBuilder sb = new StringBuilder("Customer(branch=");
        sb.append(str);
        sb.append(", account=");
        sb.append(str2);
        sb.append(", name=");
        sb.append(str3);
        sb.append(", entityType=");
        sb.append(i2);
        sb.append(", brand=");
        sb.append(i3);
        sb.append(", credentials=");
        sb.append(str4);
        sb.append(", encryptionIv=");
        sb.append(str5);
        sb.append(", hasBiometry=");
        sb.append(bool);
        sb.append(", deviceId=");
        sb.append(str6);
        sb.append(", type=");
        sb.append(i4);
        sb.append(", hasAbs=");
        sb.append(z);
        sb.append(", hasOffshore=");
        sb.append(z2);
        sb.append(", cpf=");
        sb.append(str7);
        sb.append(", uniqueId=");
        sb.append(str8);
        sb.append(", officeType=");
        sb.append(i5);
        sb.append(", isPrivate=");
        sb.append(bool2);
        sb.append(", isUnique=");
        sb.append(bool3);
        sb.append(", isRPPS=");
        sb.append(bool4);
        sb.append(", byPass=");
        sb.append(z3);
        sb.append(", hasToken=");
        sb.append(z4);
        sb.append(", email=");
        sb.append(str9);
        sb.append(", cellPhoneDDD=");
        sb.append(str10);
        sb.append(", cellPhone=");
        sb.append(str11);
        sb.append(", advisorCode=");
        sb.append(str12);
        sb.append(", agency=");
        sb.append(str13);
        sb.append(", companyUser=");
        sb.append(companyUser);
        sb.append(", loginProfileType=");
        sb.append(loginProfileType);
        sb.append(")");
        String string = sb.toString();
        int i6 = ColorUtils + 61;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return string;
    }

    public final void setUniqueId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.uniqueId = str;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setUnique(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.isUnique = bool;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setType(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 31;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        this.type = i;
        int i6 = i4 + 69;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setRPPS(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.isRPPS = bool;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPrivate(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.isPrivate = bool;
        int i5 = i2 + 103;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 75 / 0;
        }
    }

    public final void setOfficeType(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.officeType = i;
        if (i4 != 0) {
            int i5 = 58 / 0;
        }
    }

    public final void setHasOffshore(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.hasOffshore = z;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setHasBiometry(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.hasBiometry = bool;
        int i5 = i3 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setHasAbs(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.hasAbs = z;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
    }

    public final void setEncryptionIv(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.encryptionIv = str;
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
    }

    public final void setEmail(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.email = str;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setDeviceId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.deviceId = str;
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
    }

    public final void setCredentials(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.credentials = str;
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
    }

    public final void setCpf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.cpf = str;
        int i5 = i3 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCellPhoneDDD(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.cellPhoneDDD = str;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setCellPhone(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.cellPhone = str;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 51 / 0;
        }
    }

    public final void setAdvisorCode(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.advisorCode = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final Boolean isUnique() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isUnique;
        }
        throw null;
    }

    public final Boolean isRPPS() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isRPPS;
        }
        throw null;
    }

    public final Boolean isPrivate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Boolean bool = this.isPrivate;
        int i4 = i2 + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isPJ() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtilsCompanion
            int r2 = r1 + 125
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtils = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L12
            int r2 = r5.entityType
            goto L17
        L12:
            int r2 = r5.entityType
            r4 = 1
            if (r2 == r4) goto L18
        L17:
            r4 = r3
        L18:
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L24
            r0 = 43
            int r0 = r0 / r3
        L24:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.session.customer.data.model.Customer.isPJ():boolean");
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i;
        int i2;
        int i3;
        int i4;
        int iHashCode3;
        int iHashCode4;
        int i5;
        int iHashCode5;
        int i6 = 2 % 2;
        int iHashCode6 = this.branch.hashCode();
        int iHashCode7 = this.account.hashCode();
        int iHashCode8 = this.name.hashCode();
        int i7 = this.entityType;
        int i8 = this.brand;
        String str = this.credentials;
        if (str == null) {
            int i9 = ColorUtils + 123;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.encryptionIv;
        int iHashCode9 = str2 == null ? 0 : str2.hashCode();
        Boolean bool = this.hasBiometry;
        int iHashCode10 = bool == null ? 0 : bool.hashCode();
        String str3 = this.deviceId;
        int iHashCode11 = str3 == null ? 0 : str3.hashCode();
        int i11 = this.type;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasAbs);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.hasOffshore);
        String str4 = this.cpf;
        if (str4 == null) {
            int i12 = ColorUtils + 17;
            ColorUtilsCompanion = i12 % 128;
            iHashCode2 = i12 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = str4.hashCode();
        }
        String str5 = this.uniqueId;
        int iHashCode12 = str5 == null ? 0 : str5.hashCode();
        int i13 = this.officeType;
        Boolean bool2 = this.isPrivate;
        int iHashCode13 = bool2 == null ? 0 : bool2.hashCode();
        Boolean bool3 = this.isUnique;
        int iHashCode14 = bool3 == null ? 0 : bool3.hashCode();
        Boolean bool4 = this.isRPPS;
        int iHashCode15 = bool4 == null ? 0 : bool4.hashCode();
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.byPass);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.hasToken);
        String str6 = this.email;
        if (str6 == null) {
            int i14 = ColorUtilsCompanion + 3;
            i = iHashCode12;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            i3 = 2;
            i2 = 0;
        } else {
            i = iHashCode12;
            int iHashCode16 = str6.hashCode();
            int i16 = ColorUtilsCompanion + 23;
            i2 = iHashCode16;
            ColorUtils = i16 % 128;
            i3 = 2;
            int i17 = i16 % 2;
        }
        String str7 = this.cellPhoneDDD;
        if (str7 == null) {
            int i18 = ColorUtilsCompanion + 51;
            i4 = iHashCode2;
            ColorUtils = i18 % 128;
            int i19 = i18 % i3;
            iHashCode3 = 0;
        } else {
            i4 = iHashCode2;
            iHashCode3 = str7.hashCode();
        }
        String str8 = this.cellPhone;
        if (str8 == null) {
            int i20 = ColorUtilsCompanion + 41;
            ColorUtils = i20 % 128;
            int i21 = i20 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str8.hashCode();
        }
        String str9 = this.advisorCode;
        if (str9 == null) {
            int i22 = ColorUtils + 73;
            i5 = iHashCode4;
            ColorUtilsCompanion = i22 % 128;
            int i23 = i22 % 2;
            iHashCode5 = 0;
        } else {
            i5 = iHashCode4;
            iHashCode5 = str9.hashCode();
        }
        int iHashCode17 = this.agency.hashCode();
        CompanyUser companyUser = this.companyUser;
        int iHashCode18 = companyUser == null ? 0 : companyUser.hashCode();
        LoginProfileType loginProfileType = this.loginProfileType;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode6 * 31) + iHashCode7) * 31) + iHashCode8) * 31) + i7) * 31) + i8) * 31) + iHashCode) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + i11) * 31) + iM) * 31) + iM2) * 31) + i4) * 31) + i) * 31) + i13) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iM3) * 31) + iM4) * 31) + i2) * 31) + iHashCode3) * 31) + i5) * 31) + iHashCode5) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + (loginProfileType != null ? loginProfileType.hashCode() : 0);
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
        return str;
    }

    public final int getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.type;
        if (i3 != 0) {
            int i5 = 96 / 0;
        }
        return i4;
    }

    public final int getOfficeType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.officeType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final LoginProfileType getLoginProfileType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        LoginProfileType loginProfileType = this.loginProfileType;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return loginProfileType;
    }

    public final boolean getHasToken() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.hasToken;
        int i4 = i3 + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean getHasOffshore() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasOffshore;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final Boolean getHasBiometry() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Boolean bool = this.hasBiometry;
        int i4 = i2 + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean getHasAbs() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.hasAbs;
        int i4 = i3 + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final int getEntityType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.entityType;
        if (i3 != 0) {
            int i5 = 85 / 0;
        }
        return i4;
    }

    public final String getEncryptionIv() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.encryptionIv;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getEmail() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.email;
        int i4 = i2 + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 53 / 0;
        }
        return str;
    }

    public final String getDeviceId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deviceId;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getCredentials() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.credentials;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCpf() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.cpf;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final CompanyUser getCompanyUser() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CompanyUser companyUser = this.companyUser;
        int i4 = i3 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return companyUser;
    }

    public final String getCellPhoneDDD() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cellPhoneDDD;
        }
        throw null;
    }

    public final String getCellPhone() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cellPhone;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getByPass() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.byPass;
            int i4 = 48 / 0;
        } else {
            z = this.byPass;
        }
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int getBrand() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.brand;
        int i6 = i3 + 29;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.branch;
        }
        throw null;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.agency;
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAdvisorCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.advisorCode;
        int i4 = i3 + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.account;
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Customer)) {
            return false;
        }
        Customer customer = (Customer) other;
        if (!Intrinsics.areEqual(this.branch, customer.branch)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.account, customer.account)) {
            int i2 = ColorUtilsCompanion + 65;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.name, customer.name) || this.entityType != customer.entityType) {
            return false;
        }
        if (this.brand != customer.brand) {
            int i4 = ColorUtilsCompanion + 27;
            ColorUtils = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.credentials, customer.credentials) || !Intrinsics.areEqual(this.encryptionIv, customer.encryptionIv)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.hasBiometry, customer.hasBiometry)) {
            int i5 = ColorUtils + 117;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.deviceId, customer.deviceId) || this.type != customer.type) {
            return false;
        }
        if (this.hasAbs != customer.hasAbs) {
            int i7 = ColorUtils + 69;
            ColorUtilsCompanion = i7 % 128;
            return i7 % 2 != 0;
        }
        if (this.hasOffshore != customer.hasOffshore || !Intrinsics.areEqual(this.cpf, customer.cpf) || !Intrinsics.areEqual(this.uniqueId, customer.uniqueId)) {
            return false;
        }
        if (this.officeType != customer.officeType) {
            int i8 = ColorUtils + 11;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.isPrivate, customer.isPrivate)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.isUnique, customer.isUnique)) {
            int i10 = ColorUtils + 89;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.isRPPS, customer.isRPPS) || this.byPass != customer.byPass || this.hasToken != customer.hasToken || !Intrinsics.areEqual(this.email, customer.email) || !Intrinsics.areEqual(this.cellPhoneDDD, customer.cellPhoneDDD) || !Intrinsics.areEqual(this.cellPhone, customer.cellPhone)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.advisorCode, customer.advisorCode)) {
            int i11 = ColorUtils + 125;
            ColorUtilsCompanion = i11 % 128;
            return i11 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.agency, customer.agency)) {
            int i12 = ColorUtils + 41;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.companyUser, customer.companyUser)) {
            int i14 = ColorUtilsCompanion + 67;
            ColorUtils = i14 % 128;
            return i14 % 2 == 0;
        }
        if (this.loginProfileType == customer.loginProfileType) {
            return true;
        }
        int i15 = ColorUtilsCompanion + 87;
        ColorUtils = i15 % 128;
        int i16 = i15 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final Customer copy(String branch, String account, String name, int entityType, int brand, String credentials, String encryptionIv, Boolean hasBiometry, String deviceId, int type, boolean hasAbs, boolean hasOffshore, String cpf, String uniqueId, int officeType, Boolean isPrivate, Boolean isUnique, Boolean isRPPS, boolean byPass, boolean hasToken, String email, String cellPhoneDDD, String cellPhone, String advisorCode, String agency, CompanyUser companyUser, LoginProfileType loginProfileType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Customer customer = new Customer(branch, account, name, entityType, brand, credentials, encryptionIv, hasBiometry, deviceId, type, hasAbs, hasOffshore, cpf, uniqueId, officeType, isPrivate, isUnique, isRPPS, byPass, hasToken, email, cellPhoneDDD, cellPhone, advisorCode, agency, companyUser, loginProfileType);
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return customer;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.deviceId;
        int i4 = i2 + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Boolean component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasBiometry;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.encryptionIv;
            int i4 = 66 / 0;
        } else {
            str = this.encryptionIv;
        }
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.credentials;
        int i5 = i3 + 111;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.brand;
        if (i3 != 0) {
            int i5 = 74 / 0;
        }
        return i4;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.entityType;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 73 / 0;
        }
        return str;
    }

    public final LoginProfileType component27() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        LoginProfileType loginProfileType = this.loginProfileType;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return loginProfileType;
    }

    public final CompanyUser component26() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        CompanyUser companyUser = this.companyUser;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return companyUser;
        }
        throw null;
    }

    public final String component25() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agency;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component24() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.advisorCode;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component23() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.cellPhone;
        int i4 = i3 + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component22() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.cellPhoneDDD;
        int i5 = i3 + 91;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component21() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.email;
        }
        throw null;
    }

    public final boolean component20() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.hasToken;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.account;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component19() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.byPass;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final Boolean component18() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isRPPS;
        }
        throw null;
    }

    public final Boolean component17() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.isUnique;
        int i4 = i3 + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final Boolean component16() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isPrivate;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final int component15() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.officeType;
        int i6 = i3 + 7;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 56 / 0;
        }
        return str;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cpf;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Customer> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Customer[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 59;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return ColorUtils(i);
            }
            ColorUtils(i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static Customer[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 95;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Customer[] customerArr = new Customer[i];
            int i6 = i3 + 93;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return customerArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Customer createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 55;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static Customer IsEnabledMessageCompanion(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            boolean z3;
            Boolean boolValueOf2;
            boolean z4;
            Boolean boolValueOf3;
            boolean z5;
            boolean z6;
            Boolean boolValueOf4;
            LoginProfileType loginProfileTypeValueOf;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    int i4 = ColorUtils + 61;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string6 = parcel.readString();
            int i6 = parcel.readInt();
            if (parcel.readInt() != 0) {
                int i7 = IsEnabledMessage + 91;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z7 = parcel.readInt() != 0;
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            int i9 = parcel.readInt();
            if (parcel.readInt() == 0) {
                int i10 = ColorUtils + 23;
                IsEnabledMessage = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    int i11 = IsEnabledMessage + 35;
                    ColorUtils = i11 % 128;
                    int i12 = i11 % 2;
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf2 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    int i13 = ColorUtils + 27;
                    IsEnabledMessage = i13 % 128;
                    int i14 = i13 % 2;
                    z4 = false;
                }
                boolValueOf3 = Boolean.valueOf(z4);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
                z5 = true;
            } else {
                if (parcel.readInt() != 0) {
                    z5 = true;
                    z6 = false;
                } else {
                    z5 = true;
                    z6 = true;
                }
                boolValueOf4 = Boolean.valueOf(!z6);
            }
            boolean z8 = parcel.readInt() != 0 ? z5 : false;
            boolean z9 = parcel.readInt() != 0 ? z5 : false;
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            CompanyUser companyUserCreateFromParcel = parcel.readInt() == 0 ? null : CompanyUser.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                int i15 = IsEnabledMessage + 103;
                ColorUtils = i15 % 128;
                int i16 = i15 % 2;
                loginProfileTypeValueOf = null;
            } else {
                loginProfileTypeValueOf = LoginProfileType.valueOf(parcel.readString());
            }
            return new Customer(string, string2, string3, i2, i3, string4, string5, boolValueOf, string6, i6, z2, z7, string7, string8, i9, boolValueOf2, boolValueOf3, boolValueOf4, z8, z9, string9, string10, string11, string12, string13, companyUserCreateFromParcel, loginProfileTypeValueOf);
        }
    }

    public final boolean component12() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hasOffshore;
        }
        throw null;
    }

    public final boolean component11() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasAbs;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.branch;
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public static /* synthetic */ Customer copy$default(Customer customer, String str, String str2, String str3, int i, int i2, String str4, String str5, Boolean bool, String str6, int i3, boolean z, boolean z2, String str7, String str8, int i4, Boolean bool2, Boolean bool3, Boolean bool4, boolean z3, boolean z4, String str9, String str10, String str11, String str12, String str13, CompanyUser companyUser, LoginProfileType loginProfileType, int i5, Object obj) {
        String str14;
        boolean z5;
        boolean z6;
        String str15;
        String str16;
        int i6;
        Boolean bool5;
        String str17;
        Boolean bool6;
        Boolean bool7;
        boolean z7;
        boolean z8;
        boolean z9;
        String str18;
        String str19;
        String str20;
        String str21;
        int i7 = 2 % 2;
        int i8 = ColorUtils + 83;
        int i9 = i8 % 128;
        ColorUtilsCompanion = i9;
        if (i8 % 2 == 0 ? (i5 & 1) == 0 : (i5 & 1) == 0) {
            str14 = str;
        } else {
            int i10 = i9 + 3;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            str14 = customer.branch;
        }
        String str22 = (i5 & 2) != 0 ? customer.account : str2;
        String str23 = (i5 & 4) != 0 ? customer.name : str3;
        int i12 = (i5 & 8) != 0 ? customer.entityType : i;
        int i13 = (i5 & 16) != 0 ? customer.brand : i2;
        String str24 = (i5 & 32) != 0 ? customer.credentials : str4;
        String str25 = (i5 & 64) != 0 ? customer.encryptionIv : str5;
        Boolean bool8 = (i5 & 128) != 0 ? customer.hasBiometry : bool;
        String str26 = (i5 & 256) != 0 ? customer.deviceId : str6;
        int i14 = (i5 & 512) != 0 ? customer.type : i3;
        boolean z10 = (i5 & 1024) != 0 ? customer.hasAbs : z;
        Object obj2 = null;
        if ((i5 & 2048) != 0) {
            int i15 = i9 + 91;
            z5 = z10;
            ColorUtils = i15 % 128;
            if (i15 % 2 == 0) {
                boolean z11 = customer.hasOffshore;
                obj2.hashCode();
                throw null;
            }
            z6 = customer.hasOffshore;
        } else {
            z5 = z10;
            z6 = z2;
        }
        String str27 = (i5 & 4096) != 0 ? customer.cpf : str7;
        if ((i5 & 8192) != 0) {
            int i16 = i9 + 69;
            str15 = str27;
            ColorUtils = i16 % 128;
            if (i16 % 2 == 0) {
                String str28 = customer.uniqueId;
                obj2.hashCode();
                throw null;
            }
            str16 = customer.uniqueId;
        } else {
            str15 = str27;
            str16 = str8;
        }
        int i17 = (i5 & 16384) != 0 ? customer.officeType : i4;
        if ((i5 & 32768) != 0) {
            int i18 = i9 + 85;
            i6 = i17;
            ColorUtils = i18 % 128;
            if (i18 % 2 == 0) {
                bool5 = customer.isPrivate;
                int i19 = 95 / 0;
            } else {
                bool5 = customer.isPrivate;
            }
        } else {
            i6 = i17;
            bool5 = bool2;
        }
        if ((65536 & i5) != 0) {
            int i20 = ColorUtils;
            bool6 = bool5;
            int i21 = i20 + 99;
            str17 = str16;
            ColorUtilsCompanion = i21 % 128;
            int i22 = i21 % 2;
            int i23 = i20 + 91;
            bool7 = customer.isUnique;
            ColorUtilsCompanion = i23 % 128;
            int i24 = i23 % 2;
        } else {
            str17 = str16;
            bool6 = bool5;
            bool7 = bool3;
        }
        Boolean bool9 = (131072 & i5) != 0 ? customer.isRPPS : bool4;
        if ((262144 & i5) != 0) {
            int i25 = ColorUtils + 3;
            ColorUtilsCompanion = i25 % 128;
            if (i25 % 2 != 0) {
                z7 = customer.byPass;
                int i26 = 50 / 0;
            } else {
                z7 = customer.byPass;
            }
        } else {
            z7 = z3;
        }
        boolean z12 = (524288 & i5) != 0 ? customer.hasToken : z4;
        if ((i5 & 1048576) != 0) {
            z9 = z12;
            int i27 = ColorUtils + 123;
            z8 = z7;
            ColorUtilsCompanion = i27 % 128;
            int i28 = i27 % 2;
            str18 = customer.email;
        } else {
            z8 = z7;
            z9 = z12;
            str18 = str9;
        }
        String str29 = (2097152 & i5) != 0 ? customer.cellPhoneDDD : str10;
        if ((i5 & ErrorCode.YT_SDK_VERIFY_ERROR) != 0) {
            str20 = str29;
            int i29 = ColorUtilsCompanion + 55;
            str19 = str18;
            ColorUtils = i29 % 128;
            int i30 = i29 % 2;
            str21 = customer.cellPhone;
        } else {
            str19 = str18;
            str20 = str29;
            str21 = str11;
        }
        return customer.copy(str14, str22, str23, i12, i13, str24, str25, bool8, str26, i14, z5, z6, str15, str17, i6, bool6, bool7, bool9, z8, z9, str19, str20, str21, (8388608 & i5) != 0 ? customer.advisorCode : str12, (i5 & 16777216) != 0 ? customer.agency : str13, (i5 & 33554432) != 0 ? customer.companyUser : companyUser, (i5 & 67108864) != 0 ? customer.loginProfileType : loginProfileType);
    }

    public static final /* synthetic */ HashMap access$getOfficeTypeHash$cp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        HashMap<String, Integer> map = officeTypeHash;
        int i4 = i2 + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
        return map;
    }
}
