package br.com.xp.shared.repositories.auth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.android.gms.wallet.WalletConstants;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.squareup.moshi.Json;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\bF\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u001f\u001a\u00020\u0002\u0012\b\b\u0001\u0010 \u001a\u00020\u0002\u0012\b\b\u0001\u0010!\u001a\u00020\u0006\u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0002¢\u0006\u0004\b'\u0010&J\r\u0010(\u001a\u00020\u0002¢\u0006\u0004\b(\u0010&J\r\u0010)\u001a\u00020\u0002¢\u0006\u0004\b)\u0010&J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010&J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010&J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010&J\u0010\u0010-\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010&J\u0010\u00100\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b0\u0010.J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010&J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010&J\u0010\u00103\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b3\u0010&J\u0010\u00104\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b4\u0010&J\u0010\u00105\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b5\u0010&J\u0010\u00106\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b6\u0010&J\u0010\u00107\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b7\u0010&J\u0010\u00108\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b8\u0010&J\u0010\u00109\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b9\u0010&J\u0010\u0010:\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b:\u0010&J\u0010\u0010;\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b;\u0010&J\u0010\u0010<\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b<\u0010&J\u0010\u0010=\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b=\u0010&J\u0010\u0010>\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b>\u0010&J\u0010\u0010?\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b?\u0010&J\u0010\u0010@\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b@\u0010&J\u0010\u0010A\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bA\u0010&J\u0010\u0010B\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bB\u0010&J\u0010\u0010C\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bC\u0010&J\u0010\u0010D\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bD\u0010&J\u0010\u0010E\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bE\u0010&J\u0010\u0010F\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bF\u0010&J\u0010\u0010G\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bG\u0010&J\u0010\u0010H\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bH\u0010.J\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u0010&JÈ\u0002\u0010J\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u00022\b\b\u0003\u0010\t\u001a\u00020\u00062\b\b\u0003\u0010\n\u001a\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u00022\b\b\u0003\u0010\u000e\u001a\u00020\u00022\b\b\u0003\u0010\u000f\u001a\u00020\u00022\b\b\u0003\u0010\u0010\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u00022\b\b\u0003\u0010\u0012\u001a\u00020\u00022\b\b\u0003\u0010\u0013\u001a\u00020\u00022\b\b\u0003\u0010\u0014\u001a\u00020\u00022\b\b\u0003\u0010\u0015\u001a\u00020\u00022\b\b\u0003\u0010\u0016\u001a\u00020\u00022\b\b\u0003\u0010\u0017\u001a\u00020\u00022\b\b\u0003\u0010\u0018\u001a\u00020\u00022\b\b\u0003\u0010\u0019\u001a\u00020\u00022\b\b\u0003\u0010\u001a\u001a\u00020\u00022\b\b\u0003\u0010\u001b\u001a\u00020\u00022\b\b\u0003\u0010\u001c\u001a\u00020\u00022\b\b\u0003\u0010\u001d\u001a\u00020\u00022\b\b\u0003\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u001f\u001a\u00020\u00022\b\b\u0003\u0010 \u001a\u00020\u00022\b\b\u0003\u0010!\u001a\u00020\u00062\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0006¢\u0006\u0004\bL\u0010.J\u001a\u0010P\u001a\u00020O2\b\u0010N\u001a\u0004\u0018\u00010MHÖ\u0003¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\bR\u0010.J\u0010\u0010S\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bS\u0010&J\u001d\u0010X\u001a\u00020W2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\u0006¢\u0006\u0004\bX\u0010YR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010Z\u001a\u0004\b[\u0010&R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010Z\u001a\u0004\b\\\u0010&R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010Z\u001a\u0004\b]\u0010&R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010^\u001a\u0004\b_\u0010.R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010Z\u001a\u0004\b`\u0010&R\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010^\u001a\u0004\b%\u0010.R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010Z\u001a\u0004\ba\u0010&R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010Z\u001a\u0004\bb\u0010&R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010Z\u001a\u0004\bc\u0010&R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010Z\u001a\u0004\bd\u0010&R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010Z\u001a\u0004\be\u0010&R\u001a\u0010\u000f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010Z\u001a\u0004\bf\u0010&R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010Z\u001a\u0004\bg\u0010&R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010Z\u001a\u0004\bh\u0010&R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010Z\u001a\u0004\bi\u0010&R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010Z\u001a\u0004\bj\u0010&R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010Z\u001a\u0004\bk\u0010&R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010Z\u001a\u0004\bl\u0010&R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010Z\u001a\u0004\bm\u0010&R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010Z\u001a\u0004\bn\u0010&R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010Z\u001a\u0004\bo\u0010&R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010Z\u001a\u0004\bp\u0010&R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010Z\u001a\u0004\bq\u0010&R\u001a\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010Z\u001a\u0004\br\u0010&R\u001a\u0010\u001c\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010Z\u001a\u0004\bs\u0010&R\u001a\u0010\u001d\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010Z\u001a\u0004\bt\u0010&R\u001a\u0010\u001e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010Z\u001a\u0004\bu\u0010&R\u001a\u0010\u001f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010Z\u001a\u0004\bv\u0010&R\u001a\u0010 \u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010Z\u001a\u0004\bw\u0010&R\u001a\u0010!\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010^\u001a\u0004\bx\u0010.R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010Z\u001a\u0004\by\u0010&"}, d2 = {"Lbr/com/xp/shared/repositories/auth/model/PersonData;", "Landroid/os/Parcelable;", "", "fatherName", "motherName", "gender", "", "civilState", SpaySdk.EXTRA_PARTNER_NAME, "nationality", "naturalness", "issuingAgency", "documentIssuingState", "documentType", "issueDate", "identityDocument", "companyName", "position", "commercialDistrict", "commercialZipCode", "commercialCity", "commercialComplement", "commercialState", "commercialStreet", "commercialNumber", "residentialDistrict", "residentialZipCode", "residentialCity", "residentialComplement", "residentialState", "residentialStreet", "residentialNumber", "cnhSecurityNumber", "profissionCode", "profissionDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getNationality", "()Ljava/lang/String;", "getGenderString", "getCivilStateString", "getFormationString", "component1", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lbr/com/xp/shared/repositories/auth/model/PersonData;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getFatherName", "getMotherName", "getGender", "I", "getCivilState", "getPartnerName", "getNaturalness", "getIssuingAgency", "getDocumentIssuingState", "getDocumentType", "getIssueDate", "getIdentityDocument", "getCompanyName", "getPosition", "getCommercialDistrict", "getCommercialZipCode", "getCommercialCity", "getCommercialComplement", "getCommercialState", "getCommercialStreet", "getCommercialNumber", "getResidentialDistrict", "getResidentialZipCode", "getResidentialCity", "getResidentialComplement", "getResidentialState", "getResidentialStreet", "getResidentialNumber", "getCnhSecurityNumber", "getProfissionCode", "getProfissionDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PersonData implements Parcelable {
    public static final Parcelable.Creator<PersonData> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final int civilState;
    private final String cnhSecurityNumber;
    private final String commercialCity;
    private final String commercialComplement;
    private final String commercialDistrict;
    private final String commercialNumber;
    private final String commercialState;
    private final String commercialStreet;
    private final String commercialZipCode;
    private final String companyName;
    private final String documentIssuingState;
    private final String documentType;
    private final String fatherName;
    private final String gender;
    private final String identityDocument;
    private final String issueDate;
    private final String issuingAgency;
    private final String motherName;
    private final int nationality;
    private final String naturalness;
    private final String partnerName;
    private final String position;
    private final int profissionCode;
    private final String profissionDescription;
    private final String residentialCity;
    private final String residentialComplement;
    private final String residentialDistrict;
    private final String residentialNumber;
    private final String residentialState;
    private final String residentialStreet;
    private final String residentialZipCode;

    public PersonData(@Json(name = "nomePai") String str, @Json(name = "nomeMae") String str2, @Json(name = "sexo") String str3, @Json(name = "estadoCivil") int i, @Json(name = "nomeConjuge") String str4, @Json(name = "nacionalidade") int i2, @Json(name = "naturalidade") String str5, @Json(name = "orgaoEmissor") String str6, @Json(name = "estadoEmissorDocumento") String str7, @Json(name = "tipoDocumento") String str8, @Json(name = "dataEmissao") String str9, @Json(name = "documentoIdentidade") String str10, @Json(name = "nomeEmpresa") String str11, @Json(name = "cargo") String str12, @Json(name = "bairroComercial") String str13, @Json(name = "cepComercial") String str14, @Json(name = "cidadeComercial") String str15, @Json(name = "complementoComercial") String str16, @Json(name = "estadoComercial") String str17, @Json(name = "logradouroComercial") String str18, @Json(name = "numeroComercial") String str19, @Json(name = "bairroResidencial") String str20, @Json(name = "cepResidencial") String str21, @Json(name = "cidadeResidencial") String str22, @Json(name = "complementoResidencial") String str23, @Json(name = "estadoResidencial") String str24, @Json(name = "logradouroResidencial") String str25, @Json(name = "numeroResidencial") String str26, @Json(name = "numeroSegurancaCNH") String str27, @Json(name = "profissao") int i3, @Json(name = "profissaoDescricao") String str28) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        Intrinsics.checkNotNullParameter(str9, "");
        Intrinsics.checkNotNullParameter(str10, "");
        Intrinsics.checkNotNullParameter(str11, "");
        Intrinsics.checkNotNullParameter(str12, "");
        Intrinsics.checkNotNullParameter(str13, "");
        Intrinsics.checkNotNullParameter(str14, "");
        Intrinsics.checkNotNullParameter(str15, "");
        Intrinsics.checkNotNullParameter(str16, "");
        Intrinsics.checkNotNullParameter(str17, "");
        Intrinsics.checkNotNullParameter(str18, "");
        Intrinsics.checkNotNullParameter(str19, "");
        Intrinsics.checkNotNullParameter(str20, "");
        Intrinsics.checkNotNullParameter(str21, "");
        Intrinsics.checkNotNullParameter(str22, "");
        Intrinsics.checkNotNullParameter(str23, "");
        Intrinsics.checkNotNullParameter(str24, "");
        Intrinsics.checkNotNullParameter(str25, "");
        Intrinsics.checkNotNullParameter(str26, "");
        Intrinsics.checkNotNullParameter(str27, "");
        this.fatherName = str;
        this.motherName = str2;
        this.gender = str3;
        this.civilState = i;
        this.partnerName = str4;
        this.nationality = i2;
        this.naturalness = str5;
        this.issuingAgency = str6;
        this.documentIssuingState = str7;
        this.documentType = str8;
        this.issueDate = str9;
        this.identityDocument = str10;
        this.companyName = str11;
        this.position = str12;
        this.commercialDistrict = str13;
        this.commercialZipCode = str14;
        this.commercialCity = str15;
        this.commercialComplement = str16;
        this.commercialState = str17;
        this.commercialStreet = str18;
        this.commercialNumber = str19;
        this.residentialDistrict = str20;
        this.residentialZipCode = str21;
        this.residentialCity = str22;
        this.residentialComplement = str23;
        this.residentialState = str24;
        this.residentialStreet = str25;
        this.residentialNumber = str26;
        this.cnhSecurityNumber = str27;
        this.profissionCode = i3;
        this.profissionDescription = str28;
    }

    /* JADX INFO: renamed from: getNationality, reason: collision with other method in class */
    public final String m427getNationality() {
        String upperCase;
        int i = 2 % 2;
        int i2 = this.nationality;
        if (i2 != 1) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 65;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0 ? i2 == 2 : i2 == 5) {
                upperCase = "Brasileiro naturalizado".toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "");
            } else {
                int i5 = i3 + 21;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    if (i2 != 5) {
                        return "";
                    }
                } else if (i2 != 3) {
                    return "";
                }
                upperCase = "Estrangeiro".toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "");
            }
        } else {
            upperCase = "Brasileiro nato".toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
        }
        return upperCase;
    }

    public final String getGenderString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.gender;
        if (Intrinsics.areEqual(str, "M")) {
            String upperCase = "Masculino".toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            int i4 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return upperCase;
        }
        if (Intrinsics.areEqual(str, CoreConstants.Wrapper.Type.FLUTTER)) {
            String upperCase2 = "Feminino".toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase2, "");
            return upperCase2;
        }
        int i6 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return "";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.fatherName);
        dest.writeString(this.motherName);
        dest.writeString(this.gender);
        dest.writeInt(this.civilState);
        dest.writeString(this.partnerName);
        dest.writeInt(this.nationality);
        dest.writeString(this.naturalness);
        dest.writeString(this.issuingAgency);
        dest.writeString(this.documentIssuingState);
        dest.writeString(this.documentType);
        dest.writeString(this.issueDate);
        dest.writeString(this.identityDocument);
        dest.writeString(this.companyName);
        dest.writeString(this.position);
        dest.writeString(this.commercialDistrict);
        dest.writeString(this.commercialZipCode);
        dest.writeString(this.commercialCity);
        dest.writeString(this.commercialComplement);
        dest.writeString(this.commercialState);
        dest.writeString(this.commercialStreet);
        dest.writeString(this.commercialNumber);
        dest.writeString(this.residentialDistrict);
        dest.writeString(this.residentialZipCode);
        dest.writeString(this.residentialCity);
        dest.writeString(this.residentialComplement);
        dest.writeString(this.residentialState);
        dest.writeString(this.residentialStreet);
        dest.writeString(this.residentialNumber);
        dest.writeString(this.cnhSecurityNumber);
        dest.writeInt(this.profissionCode);
        dest.writeString(this.profissionDescription);
        int i4 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fatherName;
        String str2 = this.motherName;
        String str3 = this.gender;
        int i2 = this.civilState;
        String str4 = this.partnerName;
        int i3 = this.nationality;
        String str5 = this.naturalness;
        String str6 = this.issuingAgency;
        String str7 = this.documentIssuingState;
        String str8 = this.documentType;
        String str9 = this.issueDate;
        String str10 = this.identityDocument;
        String str11 = this.companyName;
        String str12 = this.position;
        String str13 = this.commercialDistrict;
        String str14 = this.commercialZipCode;
        String str15 = this.commercialCity;
        String str16 = this.commercialComplement;
        String str17 = this.commercialState;
        String str18 = this.commercialStreet;
        String str19 = this.commercialNumber;
        String str20 = this.residentialDistrict;
        String str21 = this.residentialZipCode;
        String str22 = this.residentialCity;
        String str23 = this.residentialComplement;
        String str24 = this.residentialState;
        String str25 = this.residentialStreet;
        String str26 = this.residentialNumber;
        String str27 = this.cnhSecurityNumber;
        int i4 = this.profissionCode;
        String str28 = this.profissionDescription;
        StringBuilder sb = new StringBuilder("PersonData(fatherName=");
        sb.append(str);
        sb.append(", motherName=");
        sb.append(str2);
        sb.append(", gender=");
        sb.append(str3);
        sb.append(", civilState=");
        sb.append(i2);
        sb.append(", partnerName=");
        sb.append(str4);
        sb.append(", nationality=");
        sb.append(i3);
        sb.append(", naturalness=");
        sb.append(str5);
        sb.append(", issuingAgency=");
        sb.append(str6);
        sb.append(", documentIssuingState=");
        sb.append(str7);
        sb.append(", documentType=");
        sb.append(str8);
        sb.append(", issueDate=");
        sb.append(str9);
        sb.append(", identityDocument=");
        sb.append(str10);
        sb.append(", companyName=");
        sb.append(str11);
        sb.append(", position=");
        sb.append(str12);
        sb.append(", commercialDistrict=");
        sb.append(str13);
        sb.append(", commercialZipCode=");
        sb.append(str14);
        sb.append(", commercialCity=");
        sb.append(str15);
        sb.append(", commercialComplement=");
        sb.append(str16);
        sb.append(", commercialState=");
        sb.append(str17);
        sb.append(", commercialStreet=");
        sb.append(str18);
        sb.append(", commercialNumber=");
        sb.append(str19);
        sb.append(", residentialDistrict=");
        sb.append(str20);
        sb.append(", residentialZipCode=");
        sb.append(str21);
        sb.append(", residentialCity=");
        sb.append(str22);
        sb.append(", residentialComplement=");
        sb.append(str23);
        sb.append(", residentialState=");
        sb.append(str24);
        sb.append(", residentialStreet=");
        sb.append(str25);
        sb.append(", residentialNumber=");
        sb.append(str26);
        sb.append(", cnhSecurityNumber=");
        sb.append(str27);
        sb.append(", profissionCode=");
        sb.append(i4);
        sb.append(", profissionDescription=");
        sb.append(str28);
        sb.append(")");
        String string = sb.toString();
        int i5 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.fatherName.hashCode();
        int iHashCode2 = this.motherName.hashCode();
        int iHashCode3 = this.gender.hashCode();
        int i3 = this.civilState;
        int iHashCode4 = this.partnerName.hashCode();
        int i4 = this.nationality;
        int iHashCode5 = this.naturalness.hashCode();
        int iHashCode6 = this.issuingAgency.hashCode();
        int iHashCode7 = this.documentIssuingState.hashCode();
        int iHashCode8 = this.documentType.hashCode();
        int iHashCode9 = this.issueDate.hashCode();
        int iHashCode10 = this.identityDocument.hashCode();
        int iHashCode11 = this.companyName.hashCode();
        int iHashCode12 = this.position.hashCode();
        int iHashCode13 = this.commercialDistrict.hashCode();
        int iHashCode14 = this.commercialZipCode.hashCode();
        int iHashCode15 = this.commercialCity.hashCode();
        int iHashCode16 = this.commercialComplement.hashCode();
        int iHashCode17 = this.commercialState.hashCode();
        int iHashCode18 = this.commercialStreet.hashCode();
        int iHashCode19 = this.commercialNumber.hashCode();
        int iHashCode20 = this.residentialDistrict.hashCode();
        int iHashCode21 = this.residentialZipCode.hashCode();
        int iHashCode22 = this.residentialCity.hashCode();
        int iHashCode23 = this.residentialComplement.hashCode();
        int iHashCode24 = this.residentialState.hashCode();
        int iHashCode25 = this.residentialStreet.hashCode();
        int iHashCode26 = this.residentialNumber.hashCode();
        int iHashCode27 = this.cnhSecurityNumber.hashCode();
        int i5 = this.profissionCode;
        String str = this.profissionDescription;
        if (str == null) {
            int i6 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            i = 0;
        } else {
            int iHashCode28 = str.hashCode();
            int i8 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            i = iHashCode28;
        }
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i3) * 31) + iHashCode4) * 31) + i4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + iHashCode26) * 31) + iHashCode27) * 31) + i5) * 31) + i;
    }

    public final String getResidentialZipCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.residentialZipCode;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getResidentialStreet() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.residentialStreet;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getResidentialState() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.residentialState;
            int i4 = 82 / 0;
        } else {
            str = this.residentialState;
        }
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getResidentialNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.residentialNumber;
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return str;
    }

    public final String getResidentialDistrict() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.residentialDistrict;
        }
        throw null;
    }

    public final String getResidentialComplement() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.residentialComplement;
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getResidentialCity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.residentialCity;
        int i4 = i3 + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getProfissionDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.profissionDescription;
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int getProfissionCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.profissionCode;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getPosition() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.position;
        int i4 = i2 + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getPartnerName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.partnerName;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNaturalness() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.naturalness;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    public final int getNationality() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.nationality;
        int i6 = i2 + 31;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getMotherName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.motherName;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final String getIssuingAgency() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.issuingAgency;
        }
        throw null;
    }

    public final String getIssueDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.issueDate;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIdentityDocument() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.identityDocument;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getGender() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.gender;
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return str;
    }

    public final String getFormationString() {
        int i = 2 % 2;
        int i2 = this.profissionCode;
        if (i2 == 171) {
            return "JORNALISTA";
        }
        if (i2 == 172) {
            return "PUBLICITARIO";
        }
        if (i2 == 491) {
            return "DEMONSTRADOR";
        }
        if (i2 == 492) {
            return "MODELO DE MODAS";
        }
        switch (i2) {
            case 101:
                return "ENGENHEIRO";
            case 102:
                return "ARQUITETO";
            case 103:
                return "AGRONOMO";
            case 104:
                return "QUIMICO";
            case 105:
                return "DESENHISTA INDUSTRIAL";
            case 106:
                return "FISICO";
            case 107:
                return "GEOLOGO";
            case 108:
                return "TECNOLOGO";
            case 109:
                return "OUTROS";
            case 168:
                return "ATLETA PROFISSIONAL E TECNICO EM DESPORTOS";
            case 216:
                return "OFICIAIS DAS FORCAS ARMADAS E FORCAS AUXILIARES";
            case 301:
                return "DIRETOR DE EMPRESAS";
            case 391:
                return "CHEFE INTERMEDIARIO";
            case 401:
                return "SUPERIOR, INSPETOR E AGENTE DE COMPRAS E VENDAS";
            case 521:
                return "GOVERNANTA DE HOTEL, CAMAREIRO, PORTEIRO, COZINHEIRO";
            case 543:
                return "LANTERNEIRO E PINTOR DE VEICULOS METALICOS";
            case 601:
                return "TRABALHADOR AGRICOLA";
            case 602:
                return "TRABALHADOR DA PECUARIA";
            case 603:
                return "TRABALHADOR FLORESTAL";
            case 604:
                int i3 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return "TRABALHADOR DA PESCA";
            case 605:
                return "GARIMPEIRO";
            case 701:
                return "MESTRE E CONTRAMESTRE";
            case 702:
                return "MECANICO DE MANUTENCAO, MONTADOR, PREPARADOR, OPERADOR";
            case 703:
                return "ELETRICISTA E ASSEMELHADOS";
            case 704:
                return "TRABALHADOR DE INSTALACOES DE PROCESSAMENTO QUIMICO";
            case 705:
                return "TRABALHADOR DE FABRICACAO DE ROUPAS";
            case 707:
                return "TRABALHADOR METALURGICO E SIDERURGICO";
            case 709:
                return "TRABALHADOR DE CONSTRUCAO CIVIL";
            case 711:
                return "TRABALHADOR DE ARTES GRAFICAS";
            case 712:
                return "TRABALHADOR DE FABRICACAO DE PRODUTOS TEXTEIS";
            case 713:
                return "TRABALHADOR DE FABRICACAO DE ARTEFATOS DE MADEIRA";
            case 714:
                return "TRABALHADOR DE FABRICACAO DE PAPEL E PAPELAO";
            case 717:
                return "JOALHEIROS E OURIVES";
            case 902:
                return "PROPRIETARIO DE ESTABELECIMENTO COMERCIAL";
            case 904:
                return "PROPRIETARIO DE ESTABELECIMENTO DE PRESTACAO DE SERVICOS";
            case 905:
                return "PROPRIETARIO DE MICROEMPRESAS";
            case 906:
                return "PROPRIETARIO DE IMOVEL (RECEBENDO RENDIMENTO DE ALUGUEL)";
            case 910:
                return "SACERDOTE OU MEMBRO DE ORDENS OU SEITAS RELIGIOSAS";
            case 921:
                return "MILITAR REFORMADO";
            case 922:
                return "FUNCIONARIO PUBLICO CIVIL APOSENTADO";
            case 923:
                return "APOSENTADO (EXCETO FUNCIONARIO PUBLICO)";
            case 924:
                return "PENSIONISTA";
            case 931:
                return "BOLSISTA, ESTAGIARIO E ASSEMELHADOS";
            case 932:
                return "ESTUDANTE";
            default:
                switch (i2) {
                    case Primes.SMALL_FACTOR_LIMIT /* 211 */:
                        return "PROCURADOR E ASSEMELHADOS";
                    case 212:
                        return "DIPLOMATA";
                    case 213:
                        return "FISCAL";
                    case 214:
                        return "DELEGADO DE POLICIA";
                    default:
                        switch (i2) {
                            case 292:
                                return "AGENTE ADMINISTRATIVO";
                            case 293:
                                return "SERVENTUARIO DE JUSTICA";
                            case 294:
                                return "TABELIAO";
                            case 295:
                                return "MILITAR EM GERAL";
                            case 296:
                                return "SERVIDOR PUBLICO FEDERAL";
                            case 297:
                                return "SERVIDOR PUBLICO ESTADUAL";
                            case 298:
                                return "SERVIDOR PUBLICO MUNICIPAL";
                            default:
                                switch (i2) {
                                    case 303:
                                        return "GERENTE";
                                    case 304:
                                        return "EMPRESARIO";
                                    case 305:
                                        return "COORDENADOR E SUPERVISOR";
                                    default:
                                        switch (i2) {
                                            case 394:
                                                return "AUXILIAR DE ESCRITORIO E ASSEMELHADOS";
                                            case 395:
                                                return "BANCARIO E ECONOMIARIO";
                                            case 396:
                                                return "SECURITARIO";
                                            default:
                                                switch (i2) {
                                                    case 403:
                                                        return "CORRETOR DE IMOVEIS, SEGUROS, TITULOS E VALORES";
                                                    case WalletConstants.ERROR_CODE_INVALID_PARAMETERS /* 404 */:
                                                        return "LEILOEIRO, AVALIADOR E ASSEMELHADOS";
                                                    case WalletConstants.ERROR_CODE_MERCHANT_ACCOUNT_ERROR /* 405 */:
                                                        return "AGENCIADOR DE PROPAGANDA";
                                                    default:
                                                        switch (i2) {
                                                            case WalletConstants.ERROR_CODE_AUTHENTICATION_FAILURE /* 411 */:
                                                                return "VENDEDOR DE COMERCIO VAREJISTA E ATACADISTA";
                                                            case WalletConstants.ERROR_CODE_UNSUPPORTED_API_VERSION /* 412 */:
                                                                return "JORNALEIRO";
                                                            case WalletConstants.ERROR_CODE_UNKNOWN /* 413 */:
                                                                return "FEIRANTE";
                                                            default:
                                                                switch (i2) {
                                                                    case 531:
                                                                        return "MOTORISTA DE VEICULOS DE TRANSPORTE DE PASSAGEIROS";
                                                                    case 532:
                                                                        return "MOTORISTA DE VEICULOS DE TRANSPORTE DE CARGA";
                                                                    case 533:
                                                                        return "CONTRAMESTRE DE EMBARCACOES";
                                                                    default:
                                                                        switch (i2) {
                                                                            case 591:
                                                                                int i5 = IsEnabledMessage + 87;
                                                                                IsEnabledMessageCompanion = i5 % 128;
                                                                                int i6 = i5 % 2;
                                                                                return "ALFAIATE";
                                                                            case 592:
                                                                                return "PROTETICO";
                                                                            case 593:
                                                                                return "DESPACHANTE, INCLUSIVE O ADUANEIRO";
                                                                            case 594:
                                                                                return "AGENTE DE VIAGEM E GUIA DE TURISMO";
                                                                            case 595:
                                                                                return "AGENTE DE SERVICOS FUNERARIOS E EMBALSAMADOR";
                                                                            case 596:
                                                                                return "AUXILIAR DE LABORATORIO";
                                                                            case 597:
                                                                                return "ESTIVADOR, CARREGADOR, EMBALADOR E ASSEMELHADOS";
                                                                            case 598:
                                                                                return "EMPREGADO DOMESTICO";
                                                                            default:
                                                                                switch (i2) {
                                                                                    case 111:
                                                                                        return "MEDICO";
                                                                                    case 112:
                                                                                        return "VETERINARIO E ZOOTECNISTA";
                                                                                    case 113:
                                                                                        return "ENFERMEIRO E NUTRICIONISTA";
                                                                                    case 114:
                                                                                        return "FISIOTERAPEUTA E TERAPEUTA OCUPACIONAL";
                                                                                    case 115:
                                                                                        int i7 = IsEnabledMessageCompanion + 31;
                                                                                        IsEnabledMessage = i7 % 128;
                                                                                        int i8 = i7 % 2;
                                                                                        return "ODONTOLOGO E DENTISTA";
                                                                                    case 116:
                                                                                        return "BIOLOGO E BIOMEDICO";
                                                                                    case 117:
                                                                                        return "FARMACEUTICO";
                                                                                    case 118:
                                                                                        return "FONOAUDIOLOGO";
                                                                                    default:
                                                                                        switch (i2) {
                                                                                            case 121:
                                                                                                return "ECONOMISTA";
                                                                                            case 122:
                                                                                                int i9 = IsEnabledMessage + 39;
                                                                                                IsEnabledMessageCompanion = i9 % 128;
                                                                                                int i10 = i9 % 2;
                                                                                                return "ESTATISTICO";
                                                                                            case 123:
                                                                                                return "ATUARIO E MATEMATICO";
                                                                                            case 124:
                                                                                                return "CONTADOR";
                                                                                            case 125:
                                                                                                return "ADMINISTRADOR";
                                                                                            case 126:
                                                                                                return "ANALISTA DE SISTEMAS";
                                                                                            case 127:
                                                                                                return "GEOGRAFO";
                                                                                            case 128:
                                                                                                return "ASTRONOMO E METEOROLOGISTA";
                                                                                            default:
                                                                                                switch (i2) {
                                                                                                    case 131:
                                                                                                        return "ADVOGADO";
                                                                                                    case 132:
                                                                                                        return "PSICOLOGO";
                                                                                                    case 133:
                                                                                                        return "SOCIOLOGO";
                                                                                                    case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                                                                                                        return "ASSISTENTE SOCIAL";
                                                                                                    case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                                                                                        return "BIBLIOTECARIO, ARQUIVISTA, MUSEOLOGO E ARQUEOLOGO";
                                                                                                    case 136:
                                                                                                        return "COMUNICOLOGO";
                                                                                                    case 137:
                                                                                                        return "RELACOES PUBLICAS";
                                                                                                    case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                                                                                        return "PROFISSIONAIS DE LETRAS E DE ARTES";
                                                                                                    default:
                                                                                                        switch (i2) {
                                                                                                            case 142:
                                                                                                                return "PROFESSOR DE ENSINO SUPERIOR";
                                                                                                            case 143:
                                                                                                                return "PROFESSOR DE PRIMEIRO E SEGUNDO GRAUS";
                                                                                                            case 144:
                                                                                                                return "DIRETOR DE ESTABELECIMENTO DE ENSINO";
                                                                                                            case 145:
                                                                                                                return "OUTROS TRABALHADORES DE NIVEL SUPERIOR LIGADOS AO ENSINO";
                                                                                                            default:
                                                                                                                switch (i2) {
                                                                                                                    case 153:
                                                                                                                        return "TECNICO EM AGRONOMIA E AGRIMENSURA";
                                                                                                                    case 154:
                                                                                                                        return "TECNICO DE QUIMICA";
                                                                                                                    case 155:
                                                                                                                        return "TECNICO DE MECANICA";
                                                                                                                    case 156:
                                                                                                                        return "TECNICO DE ELETRICIDADE, ELETRONICA E TELECOMUNICACOES";
                                                                                                                    case 157:
                                                                                                                        return "TECNICO DE LABORATORIO E RAIO X";
                                                                                                                    case 158:
                                                                                                                        return "DESENHISTA TECNICO";
                                                                                                                    default:
                                                                                                                        switch (i2) {
                                                                                                                            case 162:
                                                                                                                                return "ATOR E DIRETOR DE ESPETACULOS PUBLICOS";
                                                                                                                            case 163:
                                                                                                                                return "CANTOR E COMPOSITOR";
                                                                                                                            case 164:
                                                                                                                                return "MUSICO";
                                                                                                                            case 165:
                                                                                                                                return "COREOGRAFO E BAILARINO";
                                                                                                                            case 166:
                                                                                                                                return "LOCUTOR E COMENTARISTA DE RADIO E TELEVISAO E RADIALISTA";
                                                                                                                            default:
                                                                                                                                switch (i2) {
                                                                                                                                    case 181:
                                                                                                                                        return "PILOTO DE AERONAVES";
                                                                                                                                    case 182:
                                                                                                                                        return "COMISSARIO DE BORDO";
                                                                                                                                    case 183:
                                                                                                                                        return "COMANDANTE DE EMBARCACOES";
                                                                                                                                    default:
                                                                                                                                        switch (i2) {
                                                                                                                                            case 191:
                                                                                                                                                return "ESCULTOR, PINTOR E ASSEMELHADOS";
                                                                                                                                            case 192:
                                                                                                                                                return "DESENHISTA COMERCIAL";
                                                                                                                                            case 193:
                                                                                                                                                return "DECORADOR";
                                                                                                                                            default:
                                                                                                                                                return "";
                                                                                                                                        }
                                                                                                                                }
                                                                                                                        }
                                                                                                                }
                                                                                                        }
                                                                                                }
                                                                                        }
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public final String getFatherName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.fatherName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDocumentType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.documentType;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDocumentIssuingState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.documentIssuingState;
        int i5 = i2 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final String getCompanyName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.companyName;
        int i4 = i3 + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getCommercialZipCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.commercialZipCode;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCommercialStreet() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.commercialStreet;
            int i4 = 12 / 0;
        } else {
            str = this.commercialStreet;
        }
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCommercialState() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.commercialState;
            int i4 = 90 / 0;
        } else {
            str = this.commercialState;
        }
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCommercialNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.commercialNumber;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCommercialDistrict() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.commercialDistrict;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCommercialComplement() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.commercialComplement;
        }
        throw null;
    }

    public final String getCommercialCity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.commercialCity;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCnhSecurityNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.cnhSecurityNumber;
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCivilStateString() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        switch (this.civilState) {
            case 1:
                str = "SOLTEIRO(A)";
                break;
            case 2:
                str = "DESQUITADO(A)";
                break;
            case 3:
                str = "VIUVO(A)";
                break;
            case 4:
                str = "DIVORCIADO(A)";
                int i4 = i3 + 121;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                break;
            case 5:
                str = "CASADO(A) COM BRASILEIRO(A)  NATO(A)";
                break;
            case 6:
                str = "CASADO(A) COM BRASILEIRO(A) NATURALIZADO";
                break;
            case 7:
                int i6 = i3 + 11;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                str = "CASADO(A) COM ESTRANGEIRO(A)";
                break;
            case 8:
                str = "UNIÃO ESTÁVEL";
                break;
            default:
                str = "";
                break;
        }
        int i8 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int getCivilState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.civilState;
        int i6 = i2 + 67;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonData)) {
            int i2 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        PersonData personData = (PersonData) other;
        if (!Intrinsics.areEqual(this.fatherName, personData.fatherName) || !Intrinsics.areEqual(this.motherName, personData.motherName) || !Intrinsics.areEqual(this.gender, personData.gender) || this.civilState != personData.civilState || !Intrinsics.areEqual(this.partnerName, personData.partnerName)) {
            return false;
        }
        if (this.nationality != personData.nationality) {
            int i4 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.naturalness, personData.naturalness)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.issuingAgency, personData.issuingAgency)) {
            int i6 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.documentIssuingState, personData.documentIssuingState) || !Intrinsics.areEqual(this.documentType, personData.documentType) || !Intrinsics.areEqual(this.issueDate, personData.issueDate)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.identityDocument, personData.identityDocument)) {
            int i7 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.companyName, personData.companyName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.position, personData.position)) {
            int i9 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.commercialDistrict, personData.commercialDistrict) || !Intrinsics.areEqual(this.commercialZipCode, personData.commercialZipCode) || !Intrinsics.areEqual(this.commercialCity, personData.commercialCity) || !Intrinsics.areEqual(this.commercialComplement, personData.commercialComplement) || !Intrinsics.areEqual(this.commercialState, personData.commercialState)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.commercialStreet, personData.commercialStreet)) {
            int i11 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i11 % 128;
            return i11 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.commercialNumber, personData.commercialNumber)) {
            int i12 = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.residentialDistrict, personData.residentialDistrict)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.residentialZipCode, personData.residentialZipCode)) {
            int i14 = IsEnabledMessageCompanion + 85;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.residentialCity, personData.residentialCity)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.residentialComplement, personData.residentialComplement)) {
            int i16 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.residentialState, personData.residentialState) || !Intrinsics.areEqual(this.residentialStreet, personData.residentialStreet) || !Intrinsics.areEqual(this.residentialNumber, personData.residentialNumber) || !Intrinsics.areEqual(this.cnhSecurityNumber, personData.cnhSecurityNumber) || this.profissionCode != personData.profissionCode) {
            return false;
        }
        if (Intrinsics.areEqual(this.profissionDescription, personData.profissionDescription)) {
            return true;
        }
        int i18 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final PersonData copy(@Json(name = "nomePai") String fatherName, @Json(name = "nomeMae") String motherName, @Json(name = "sexo") String gender, @Json(name = "estadoCivil") int civilState, @Json(name = "nomeConjuge") String partnerName, @Json(name = "nacionalidade") int nationality, @Json(name = "naturalidade") String naturalness, @Json(name = "orgaoEmissor") String issuingAgency, @Json(name = "estadoEmissorDocumento") String documentIssuingState, @Json(name = "tipoDocumento") String documentType, @Json(name = "dataEmissao") String issueDate, @Json(name = "documentoIdentidade") String identityDocument, @Json(name = "nomeEmpresa") String companyName, @Json(name = "cargo") String position, @Json(name = "bairroComercial") String commercialDistrict, @Json(name = "cepComercial") String commercialZipCode, @Json(name = "cidadeComercial") String commercialCity, @Json(name = "complementoComercial") String commercialComplement, @Json(name = "estadoComercial") String commercialState, @Json(name = "logradouroComercial") String commercialStreet, @Json(name = "numeroComercial") String commercialNumber, @Json(name = "bairroResidencial") String residentialDistrict, @Json(name = "cepResidencial") String residentialZipCode, @Json(name = "cidadeResidencial") String residentialCity, @Json(name = "complementoResidencial") String residentialComplement, @Json(name = "estadoResidencial") String residentialState, @Json(name = "logradouroResidencial") String residentialStreet, @Json(name = "numeroResidencial") String residentialNumber, @Json(name = "numeroSegurancaCNH") String cnhSecurityNumber, @Json(name = "profissao") int profissionCode, @Json(name = "profissaoDescricao") String profissionDescription) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fatherName, "");
        Intrinsics.checkNotNullParameter(motherName, "");
        Intrinsics.checkNotNullParameter(gender, "");
        Intrinsics.checkNotNullParameter(partnerName, "");
        Intrinsics.checkNotNullParameter(naturalness, "");
        Intrinsics.checkNotNullParameter(issuingAgency, "");
        Intrinsics.checkNotNullParameter(documentIssuingState, "");
        Intrinsics.checkNotNullParameter(documentType, "");
        Intrinsics.checkNotNullParameter(issueDate, "");
        Intrinsics.checkNotNullParameter(identityDocument, "");
        Intrinsics.checkNotNullParameter(companyName, "");
        Intrinsics.checkNotNullParameter(position, "");
        Intrinsics.checkNotNullParameter(commercialDistrict, "");
        Intrinsics.checkNotNullParameter(commercialZipCode, "");
        Intrinsics.checkNotNullParameter(commercialCity, "");
        Intrinsics.checkNotNullParameter(commercialComplement, "");
        Intrinsics.checkNotNullParameter(commercialState, "");
        Intrinsics.checkNotNullParameter(commercialStreet, "");
        Intrinsics.checkNotNullParameter(commercialNumber, "");
        Intrinsics.checkNotNullParameter(residentialDistrict, "");
        Intrinsics.checkNotNullParameter(residentialZipCode, "");
        Intrinsics.checkNotNullParameter(residentialCity, "");
        Intrinsics.checkNotNullParameter(residentialComplement, "");
        Intrinsics.checkNotNullParameter(residentialState, "");
        Intrinsics.checkNotNullParameter(residentialStreet, "");
        Intrinsics.checkNotNullParameter(residentialNumber, "");
        Intrinsics.checkNotNullParameter(cnhSecurityNumber, "");
        PersonData personData = new PersonData(fatherName, motherName, gender, civilState, partnerName, nationality, naturalness, issuingAgency, documentIssuingState, documentType, issueDate, identityDocument, companyName, position, commercialDistrict, commercialZipCode, commercialCity, commercialComplement, commercialState, commercialStreet, commercialNumber, residentialDistrict, residentialZipCode, residentialCity, residentialComplement, residentialState, residentialStreet, residentialNumber, cnhSecurityNumber, profissionCode, profissionDescription);
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 48 / 0;
        }
        return personData;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.documentIssuingState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.issuingAgency;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.naturalness;
        int i4 = i2 + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.nationality;
        int i6 = i3 + 55;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.partnerName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.civilState;
        int i6 = i3 + 9;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 49 / 0;
        }
        return i5;
    }

    public final String component31() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.profissionDescription;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component30() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.profissionCode;
        if (i3 != 0) {
            int i5 = 33 / 0;
        }
        return i4;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.gender;
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        return str;
    }

    public final String component29() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.cnhSecurityNumber;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component28() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.residentialNumber;
        int i4 = i3 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component27() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.residentialStreet;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component26() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.residentialState;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component25() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.residentialComplement;
        int i4 = i2 + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return str;
    }

    public final String component24() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.residentialCity;
        int i4 = i2 + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component23() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.residentialZipCode;
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component22() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.residentialDistrict;
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component21() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.commercialNumber;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component20() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.commercialStreet;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.motherName;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component19() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.commercialState;
        int i5 = i3 + 103;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return str;
    }

    public final String component18() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.commercialComplement;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.commercialCity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.commercialZipCode;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.commercialDistrict;
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.position;
        int i5 = i2 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.companyName;
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PersonData> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PersonData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            PersonData[] personDataArrColorUtils = ColorUtils(i);
            int i5 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return personDataArrColorUtils;
            }
            throw null;
        }

        private static PersonData[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 43;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            PersonData[] personDataArr = new PersonData[i];
            int i6 = i4 + 51;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return personDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PersonData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                IsEnabledMessage(parcel);
                throw null;
            }
            PersonData personDataIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return personDataIsEnabledMessage;
            }
            obj.hashCode();
            throw null;
        }

        private static PersonData IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PersonData personData = new PersonData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
            int i2 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return personData;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.identityDocument;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.issueDate;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.documentType;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.fatherName;
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        return str;
    }

    public static /* synthetic */ PersonData copy$default(PersonData personData, String str, String str2, String str3, int i, String str4, int i2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, int i3, String str28, int i4, Object obj) {
        int i5;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        String str39;
        String str40;
        String str41;
        String str42;
        String str43;
        String str44;
        String str45;
        String str46;
        String str47;
        String str48;
        int i6 = 2 % 2;
        String str49 = (i4 & 1) != 0 ? personData.fatherName : str;
        String str50 = (i4 & 2) != 0 ? personData.motherName : str2;
        String str51 = (i4 & 4) != 0 ? personData.gender : str3;
        int i7 = (i4 & 8) != 0 ? personData.civilState : i;
        String str52 = (i4 & 16) != 0 ? personData.partnerName : str4;
        if ((i4 & 32) != 0) {
            int i8 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            i5 = personData.nationality;
        } else {
            i5 = i2;
        }
        Object obj2 = null;
        if ((i4 & 64) != 0) {
            int i10 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 == 0) {
                String str53 = personData.naturalness;
                obj2.hashCode();
                throw null;
            }
            str29 = personData.naturalness;
        } else {
            str29 = str5;
        }
        String str54 = (i4 & 128) != 0 ? personData.issuingAgency : str6;
        String str55 = (i4 & 256) != 0 ? personData.documentIssuingState : str7;
        String str56 = (i4 & 512) != 0 ? personData.documentType : str8;
        String str57 = (i4 & 1024) != 0 ? personData.issueDate : str9;
        if ((i4 & 2048) != 0) {
            int i11 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            str30 = personData.identityDocument;
        } else {
            str30 = str10;
        }
        String str58 = (i4 & 4096) != 0 ? personData.companyName : str11;
        if ((i4 & 8192) != 0) {
            int i13 = IsEnabledMessage + 105;
            str31 = str58;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                String str59 = personData.position;
                throw null;
            }
            str32 = personData.position;
        } else {
            str31 = str58;
            str32 = str12;
        }
        String str60 = (i4 & 16384) != 0 ? personData.commercialDistrict : str13;
        String str61 = (i4 & 32768) != 0 ? personData.commercialZipCode : str14;
        if ((i4 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            str34 = str61;
            int i14 = IsEnabledMessageCompanion + 65;
            str33 = str32;
            IsEnabledMessage = i14 % 128;
            if (i14 % 2 == 0) {
                String str62 = personData.commercialCity;
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            str35 = personData.commercialCity;
        } else {
            str33 = str32;
            str34 = str61;
            str35 = str15;
        }
        String str63 = (131072 & i4) != 0 ? personData.commercialComplement : str16;
        if ((i4 & 262144) != 0) {
            str37 = str63;
            int i15 = IsEnabledMessageCompanion + 17;
            str36 = str35;
            IsEnabledMessage = i15 % 128;
            if (i15 % 2 == 0) {
                String str64 = personData.commercialState;
                throw null;
            }
            str38 = personData.commercialState;
        } else {
            str36 = str35;
            str37 = str63;
            str38 = str17;
        }
        String str65 = (524288 & i4) != 0 ? personData.commercialStreet : str18;
        String str66 = (i4 & 1048576) != 0 ? personData.commercialNumber : str19;
        String str67 = (i4 & 2097152) != 0 ? personData.residentialDistrict : str20;
        String str68 = (i4 & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? personData.residentialZipCode : str21;
        if ((i4 & 8388608) != 0) {
            str40 = str68;
            int i16 = IsEnabledMessageCompanion + 103;
            str39 = str38;
            IsEnabledMessage = i16 % 128;
            if (i16 % 2 == 0) {
                String str69 = personData.residentialCity;
                throw null;
            }
            str41 = personData.residentialCity;
        } else {
            str39 = str38;
            str40 = str68;
            str41 = str22;
        }
        if ((16777216 & i4) != 0) {
            int i17 = IsEnabledMessage + 83;
            str42 = str41;
            IsEnabledMessageCompanion = i17 % 128;
            int i18 = i17 % 2;
            str43 = personData.residentialComplement;
        } else {
            str42 = str41;
            str43 = str23;
        }
        if ((33554432 & i4) != 0) {
            String str70 = personData.residentialState;
            int i19 = IsEnabledMessageCompanion + 111;
            str44 = str43;
            IsEnabledMessage = i19 % 128;
            int i20 = i19 % 2;
            str45 = str70;
        } else {
            str44 = str43;
            str45 = str24;
        }
        String str71 = (67108864 & i4) != 0 ? personData.residentialStreet : str25;
        if ((i4 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0) {
            str47 = str71;
            String str72 = personData.residentialNumber;
            int i21 = IsEnabledMessage + 45;
            str46 = str45;
            IsEnabledMessageCompanion = i21 % 128;
            int i22 = i21 % 2;
            str48 = str72;
        } else {
            str46 = str45;
            str47 = str71;
            str48 = str26;
        }
        return personData.copy(str49, str50, str51, i7, str52, i5, str29, str54, str55, str56, str57, str30, str31, str33, str60, str34, str36, str37, str39, str65, str66, str67, str40, str42, str44, str46, str47, str48, (268435456 & i4) != 0 ? personData.cnhSecurityNumber : str27, (i4 & 536870912) != 0 ? personData.profissionCode : i3, (i4 & 1073741824) != 0 ? personData.profissionDescription : str28);
    }

    static {
        int i = FlutterError + 113;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 62 / 0;
        }
    }
}
