package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import br.com.xp.productoperations.acquisition.domain.model.AcquisitionType;
import br.com.xp.productoperations.redemption.data.model.BankAccount;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bg\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bç\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010!\u001a\u00020\u0005\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\u0010$\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u001e\u0012\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001e\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010,\u001a\u00020\u0005\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b0\u00101J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010t\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010u\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00109J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010w\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010x\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010y\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010DJ\u0010\u0010z\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010IJ\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0010\u0010}\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u00105J\u0010\u0010~\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010DJ\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00109J\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00109J\u0011\u0010\u0082\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00109J\u0011\u0010\u0083\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00109J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eHÆ\u0003J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u00109J\n\u0010\u0087\u0001\u001a\u00020\u0005HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010#HÆ\u0003J\u0011\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010DJ\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010&HÆ\u0003J\u0012\u0010\u008b\u0001\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u001eHÆ\u0003J\u0012\u0010\u008c\u0001\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001eHÆ\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\u0005HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009c\u0003\u0010\u0091\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010!\u001a\u00020\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u001e2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001e2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010,\u001a\u00020\u00052\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0003\u0010\u0092\u0001J\u0007\u0010\u0093\u0001\u001a\u00020\u000eJ\u0016\u0010\u0094\u0001\u001a\u00020\u00052\n\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0096\u0001HÖ\u0003J\n\u0010\u0097\u0001\u001a\u00020\u000eHÖ\u0001J\n\u0010\u0098\u0001\u001a\u00020\u0003HÖ\u0001J\u001b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\b\u0010\u009b\u0001\u001a\u00030\u009c\u00012\u0007\u0010\u009d\u0001\u001a\u00020\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00103R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\b;\u00109\"\u0004\b<\u0010=R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00103R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\b?\u00109\"\u0004\b@\u0010=R\u001e\u0010\f\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\bA\u00109\"\u0004\bB\u0010=R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010J\u001a\u0004\bH\u0010IR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u00103R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00106\u001a\u0004\bN\u00105R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010G\u001a\u0004\bO\u0010DR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0015\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010:\u001a\u0004\bR\u00109R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010:\u001a\u0004\bS\u00109R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010:\u001a\u0004\bT\u00109R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010:\u001a\u0004\bU\u00109R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00103R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0015\u0010 \u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010:\u001a\u0004\bY\u00109R\u0011\u0010!\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001e\u0010$\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\b`\u0010D\"\u0004\ba\u0010FR\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0019\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bd\u0010XR\u0019\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\be\u0010XR\u0013\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u00103R\u001a\u0010,\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010[\"\u0004\bh\u0010iR\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001c\u0010/\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u00103\"\u0004\bo\u0010p¨\u0006\u009e\u0001"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/Validations;", "Landroid/os/Parcelable;", "bacenJud", "", "qualifiedInvestor", "", "type", "minimalInitialInvestment", "", "unityPrice", "schedulerDate", "minimumQuantity", "maximumQuantity", "factor", "", "quantityAvailable", "", "category", "fgc", "Lbr/com/xp/productoperations/acquisition/domain/model/FGCInfo;", "contractOfAdherence", "code", "maximalPosition", "Lbr/com/xp/productoperations/acquisition/domain/model/MaximalPosition;", "totalRedemption", "minimalRedemption", "permanenceBalance", "permanenceBalanceDiscounted", "duplicateOrder", "terms", "", "Lbr/com/xp/productoperations/acquisition/domain/model/TermItem;", "balance", "validatePrivateCredit", "customerBoundCompany", "Lbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;", "acquisitionType", "acquisitionTypeEnum", "Lbr/com/xp/productoperations/acquisition/domain/model/AcquisitionType;", "modality", "Lbr/com/xp/productoperations/acquisition/domain/model/ModalityValidation;", "bankAccounts", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "duration", "shouldTruncateValue", "maxRedemptionAmountAvailable", "Lbr/com/xp/productoperations/acquisition/domain/model/MaxRedemptionAmountAvailable;", "digitalAccountMessage", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/FGCInfo;Ljava/lang/Boolean;Ljava/lang/Integer;Lbr/com/xp/productoperations/acquisition/domain/model/MaximalPosition;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/lang/Double;ZLbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;Ljava/lang/Integer;Lbr/com/xp/productoperations/acquisition/domain/model/AcquisitionType;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLbr/com/xp/productoperations/acquisition/domain/model/MaxRedemptionAmountAvailable;Ljava/lang/String;)V", "getBacenJud", "()Ljava/lang/String;", "getQualifiedInvestor", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getType", "getMinimalInitialInvestment", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUnityPrice", "setUnityPrice", "(Ljava/lang/Double;)V", "getSchedulerDate", "getMinimumQuantity", "setMinimumQuantity", "getMaximumQuantity", "setMaximumQuantity", "getFactor", "()Ljava/lang/Integer;", "setFactor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getQuantityAvailable", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getCategory", "getFgc", "()Lbr/com/xp/productoperations/acquisition/domain/model/FGCInfo;", "getContractOfAdherence", "getCode", "getMaximalPosition", "()Lbr/com/xp/productoperations/acquisition/domain/model/MaximalPosition;", "getTotalRedemption", "getMinimalRedemption", "getPermanenceBalance", "getPermanenceBalanceDiscounted", "getDuplicateOrder", "getTerms", "()Ljava/util/List;", "getBalance", "getValidatePrivateCredit", "()Z", "getCustomerBoundCompany", "()Lbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;", "setCustomerBoundCompany", "(Lbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;)V", "getAcquisitionType", "setAcquisitionType", "getAcquisitionTypeEnum", "()Lbr/com/xp/productoperations/acquisition/domain/model/AcquisitionType;", "getModality", "getBankAccounts", "getDuration", "getShouldTruncateValue", "setShouldTruncateValue", "(Z)V", "getMaxRedemptionAmountAvailable", "()Lbr/com/xp/productoperations/acquisition/domain/model/MaxRedemptionAmountAvailable;", "setMaxRedemptionAmountAvailable", "(Lbr/com/xp/productoperations/acquisition/domain/model/MaxRedemptionAmountAvailable;)V", "getDigitalAccountMessage", "setDigitalAccountMessage", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/FGCInfo;Ljava/lang/Boolean;Ljava/lang/Integer;Lbr/com/xp/productoperations/acquisition/domain/model/MaximalPosition;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/lang/Double;ZLbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;Ljava/lang/Integer;Lbr/com/xp/productoperations/acquisition/domain/model/AcquisitionType;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLbr/com/xp/productoperations/acquisition/domain/model/MaxRedemptionAmountAvailable;Ljava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/Validations;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Validations implements Parcelable {
    public static final Parcelable.Creator<Validations> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private Integer acquisitionType;
    private final AcquisitionType acquisitionTypeEnum;
    private final String bacenJud;
    private final Double balance;
    private final List<BankAccount> bankAccounts;
    private final String category;
    private final Integer code;
    private final Boolean contractOfAdherence;
    private CustomerBoundCompany customerBoundCompany;
    private String digitalAccountMessage;
    private final String duplicateOrder;
    private final String duration;
    private Integer factor;
    private final FGCInfo fgc;
    private MaxRedemptionAmountAvailable maxRedemptionAmountAvailable;
    private final MaximalPosition maximalPosition;
    private Double maximumQuantity;
    private final Double minimalInitialInvestment;
    private final Double minimalRedemption;
    private Double minimumQuantity;
    private final List<ModalityValidation> modality;
    private final Double permanenceBalance;
    private final Double permanenceBalanceDiscounted;
    private final Boolean qualifiedInvestor;
    private final Float quantityAvailable;
    private final String schedulerDate;
    private boolean shouldTruncateValue;
    private final List<TermItem> terms;
    private final Double totalRedemption;
    private final String type;
    private Double unityPrice;
    private final boolean validatePrivateCredit;

    public Validations(String str, Boolean bool, String str2, Double d, Double d2, String str3, Double d3, Double d4, Integer num, Float f, String str4, FGCInfo fGCInfo, Boolean bool2, Integer num2, MaximalPosition maximalPosition, Double d5, Double d6, Double d7, Double d8, String str5, List<TermItem> list, Double d9, boolean z, CustomerBoundCompany customerBoundCompany, Integer num3, AcquisitionType acquisitionType, List<ModalityValidation> list2, List<BankAccount> list3, String str6, boolean z2, MaxRedemptionAmountAvailable maxRedemptionAmountAvailable, String str7) {
        Intrinsics.checkNotNullParameter(list, "");
        this.bacenJud = str;
        this.qualifiedInvestor = bool;
        this.type = str2;
        this.minimalInitialInvestment = d;
        this.unityPrice = d2;
        this.schedulerDate = str3;
        this.minimumQuantity = d3;
        this.maximumQuantity = d4;
        this.factor = num;
        this.quantityAvailable = f;
        this.category = str4;
        this.fgc = fGCInfo;
        this.contractOfAdherence = bool2;
        this.code = num2;
        this.maximalPosition = maximalPosition;
        this.totalRedemption = d5;
        this.minimalRedemption = d6;
        this.permanenceBalance = d7;
        this.permanenceBalanceDiscounted = d8;
        this.duplicateOrder = str5;
        this.terms = list;
        this.balance = d9;
        this.validatePrivateCredit = z;
        this.customerBoundCompany = customerBoundCompany;
        this.acquisitionType = num3;
        this.acquisitionTypeEnum = acquisitionType;
        this.modality = list2;
        this.bankAccounts = list3;
        this.duration = str6;
        this.shouldTruncateValue = z2;
        this.maxRedemptionAmountAvailable = maxRedemptionAmountAvailable;
        this.digitalAccountMessage = str7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Validations(String str, Boolean bool, String str2, Double d, Double d2, String str3, Double d3, Double d4, Integer num, Float f, String str4, FGCInfo fGCInfo, Boolean bool2, Integer num2, MaximalPosition maximalPosition, Double d5, Double d6, Double d7, Double d8, String str5, List list, Double d9, boolean z, CustomerBoundCompany customerBoundCompany, Integer num3, AcquisitionType acquisitionType, List list2, List list3, String str6, boolean z2, MaxRedemptionAmountAvailable maxRedemptionAmountAvailable, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        List listEmptyList;
        Double d10;
        CustomerBoundCompany customerBoundCompany2;
        AcquisitionType acquisitionTypeIsEnabledMessageCompanion;
        String str9;
        MaxRedemptionAmountAvailable maxRedemptionAmountAvailable2;
        Object obj = null;
        if ((i & 524288) != 0) {
            int i2 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i & 1048576) != 0) {
            int i5 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                CollectionsKt.emptyList();
                obj.hashCode();
                throw null;
            }
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = list;
        }
        if ((i & 2097152) != 0) {
            int i6 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 % 4;
            } else {
                int i8 = 2 % 2;
            }
            d10 = null;
        } else {
            d10 = d9;
        }
        boolean z3 = (i & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? false : z;
        if ((i & 8388608) != 0) {
            int i9 = 2 % 2;
            customerBoundCompany2 = null;
        } else {
            customerBoundCompany2 = customerBoundCompany;
        }
        if ((i & 33554432) != 0) {
            AcquisitionType.Companion companion = AcquisitionType.INSTANCE;
            acquisitionTypeIsEnabledMessageCompanion = AcquisitionType.Companion.IsEnabledMessageCompanion(num3);
        } else {
            acquisitionTypeIsEnabledMessageCompanion = acquisitionType;
        }
        if ((i & 268435456) != 0) {
            int i10 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 2 % 2;
            }
            str9 = null;
        } else {
            str9 = str6;
        }
        boolean z4 = (i & 536870912) != 0 ? false : z2;
        if ((i & 1073741824) != 0) {
            int i12 = IsEnabledMessage + 101;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            maxRedemptionAmountAvailable2 = null;
        } else {
            maxRedemptionAmountAvailable2 = maxRedemptionAmountAvailable;
        }
        this(str, bool, str2, d, d2, str3, d3, d4, num, f, str4, fGCInfo, bool2, num2, maximalPosition, d5, d6, d7, d8, str8, listEmptyList, d10, z3, customerBoundCompany2, num3, acquisitionTypeIsEnabledMessageCompanion, list2, list3, str9, z4, maxRedemptionAmountAvailable2, (i & Integer.MIN_VALUE) != 0 ? null : str7);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.bacenJud);
        Boolean bool = this.qualifiedInvestor;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.type);
        Double d = this.minimalInitialInvestment;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.unityPrice;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        dest.writeString(this.schedulerDate);
        Double d3 = this.minimumQuantity;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
        Double d4 = this.maximumQuantity;
        if (d4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d4.doubleValue());
        }
        Integer num = this.factor;
        if (num == null) {
            int i2 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Float f = this.quantityAvailable;
        if (f == null) {
            int i4 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeString(this.category);
        FGCInfo fGCInfo = this.fgc;
        if (fGCInfo == null) {
            int i6 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fGCInfo.writeToParcel(dest, flags);
        }
        Boolean bool2 = this.contractOfAdherence;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.code;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        MaximalPosition maximalPosition = this.maximalPosition;
        if (maximalPosition == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            maximalPosition.writeToParcel(dest, flags);
        }
        Double d5 = this.totalRedemption;
        if (d5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d5.doubleValue());
        }
        Double d6 = this.minimalRedemption;
        if (d6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d6.doubleValue());
        }
        Double d7 = this.permanenceBalance;
        if (d7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d7.doubleValue());
        }
        Double d8 = this.permanenceBalanceDiscounted;
        if (d8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d8.doubleValue());
        }
        dest.writeString(this.duplicateOrder);
        List<TermItem> list = this.terms;
        dest.writeInt(list.size());
        Iterator<TermItem> it = list.iterator();
        while (it.hasNext()) {
            int i8 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            it.next().writeToParcel(dest, flags);
        }
        Double d9 = this.balance;
        if (d9 == null) {
            int i10 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeDouble(d9.doubleValue());
        }
        dest.writeInt(this.validatePrivateCredit ? 1 : 0);
        CustomerBoundCompany customerBoundCompany = this.customerBoundCompany;
        if (customerBoundCompany == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            customerBoundCompany.writeToParcel(dest, flags);
        }
        Integer num3 = this.acquisitionType;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        AcquisitionType acquisitionType = this.acquisitionTypeEnum;
        if (acquisitionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(acquisitionType.name());
        }
        List<ModalityValidation> list2 = this.modality;
        if (list2 == null) {
            int i11 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<ModalityValidation> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        List<BankAccount> list3 = this.bankAccounts;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<BankAccount> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.duration);
        dest.writeInt(this.shouldTruncateValue ? 1 : 0);
        MaxRedemptionAmountAvailable maxRedemptionAmountAvailable = this.maxRedemptionAmountAvailable;
        if (maxRedemptionAmountAvailable == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            maxRedemptionAmountAvailable.writeToParcel(dest, flags);
        }
        dest.writeString(this.digitalAccountMessage);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.bacenJud;
        Boolean bool = this.qualifiedInvestor;
        String str2 = this.type;
        Double d = this.minimalInitialInvestment;
        Double d2 = this.unityPrice;
        String str3 = this.schedulerDate;
        Double d3 = this.minimumQuantity;
        Double d4 = this.maximumQuantity;
        Integer num = this.factor;
        Float f = this.quantityAvailable;
        String str4 = this.category;
        FGCInfo fGCInfo = this.fgc;
        Boolean bool2 = this.contractOfAdherence;
        Integer num2 = this.code;
        MaximalPosition maximalPosition = this.maximalPosition;
        Double d5 = this.totalRedemption;
        Double d6 = this.minimalRedemption;
        Double d7 = this.permanenceBalance;
        Double d8 = this.permanenceBalanceDiscounted;
        String str5 = this.duplicateOrder;
        List<TermItem> list = this.terms;
        Double d9 = this.balance;
        boolean z = this.validatePrivateCredit;
        CustomerBoundCompany customerBoundCompany = this.customerBoundCompany;
        Integer num3 = this.acquisitionType;
        AcquisitionType acquisitionType = this.acquisitionTypeEnum;
        List<ModalityValidation> list2 = this.modality;
        List<BankAccount> list3 = this.bankAccounts;
        String str6 = this.duration;
        boolean z2 = this.shouldTruncateValue;
        MaxRedemptionAmountAvailable maxRedemptionAmountAvailable = this.maxRedemptionAmountAvailable;
        String str7 = this.digitalAccountMessage;
        StringBuilder sb = new StringBuilder("Validations(bacenJud=");
        sb.append(str);
        sb.append(", qualifiedInvestor=");
        sb.append(bool);
        sb.append(", type=");
        sb.append(str2);
        sb.append(", minimalInitialInvestment=");
        sb.append(d);
        sb.append(", unityPrice=");
        sb.append(d2);
        sb.append(", schedulerDate=");
        sb.append(str3);
        sb.append(", minimumQuantity=");
        sb.append(d3);
        sb.append(", maximumQuantity=");
        sb.append(d4);
        sb.append(", factor=");
        sb.append(num);
        sb.append(", quantityAvailable=");
        sb.append(f);
        sb.append(", category=");
        sb.append(str4);
        sb.append(", fgc=");
        sb.append(fGCInfo);
        sb.append(", contractOfAdherence=");
        sb.append(bool2);
        sb.append(", code=");
        sb.append(num2);
        sb.append(", maximalPosition=");
        sb.append(maximalPosition);
        sb.append(", totalRedemption=");
        sb.append(d5);
        sb.append(", minimalRedemption=");
        sb.append(d6);
        sb.append(", permanenceBalance=");
        sb.append(d7);
        sb.append(", permanenceBalanceDiscounted=");
        sb.append(d8);
        sb.append(", duplicateOrder=");
        sb.append(str5);
        sb.append(", terms=");
        sb.append(list);
        sb.append(", balance=");
        sb.append(d9);
        sb.append(", validatePrivateCredit=");
        sb.append(z);
        sb.append(", customerBoundCompany=");
        sb.append(customerBoundCompany);
        sb.append(", acquisitionType=");
        sb.append(num3);
        sb.append(", acquisitionTypeEnum=");
        sb.append(acquisitionType);
        sb.append(", modality=");
        sb.append(list2);
        sb.append(", bankAccounts=");
        sb.append(list3);
        sb.append(", duration=");
        sb.append(str6);
        sb.append(", shouldTruncateValue=");
        sb.append(z2);
        sb.append(", maxRedemptionAmountAvailable=");
        sb.append(maxRedemptionAmountAvailable);
        sb.append(", digitalAccountMessage=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setUnityPrice(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.unityPrice = d;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setShouldTruncateValue(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.shouldTruncateValue = z;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMinimumQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.minimumQuantity = d;
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setMaximumQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.maximumQuantity = d;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setMaxRedemptionAmountAvailable(MaxRedemptionAmountAvailable maxRedemptionAmountAvailable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.maxRedemptionAmountAvailable = maxRedemptionAmountAvailable;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFactor(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.factor = num;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setDigitalAccountMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.digitalAccountMessage = str;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setCustomerBoundCompany(CustomerBoundCompany customerBoundCompany) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.customerBoundCompany = customerBoundCompany;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAcquisitionType(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.acquisitionType = num;
        if (i4 != 0) {
            int i5 = 90 / 0;
        }
        int i6 = i2 + 27;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i;
        int iHashCode5;
        int i2;
        int iHashCode6;
        int i3;
        int iHashCode7;
        int i4;
        int iHashCode8;
        int i5;
        int iHashCode9;
        int i6;
        int iHashCode10;
        int i7 = 2 % 2;
        String str = this.bacenJud;
        if (str == null) {
            int i8 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i8 % 128;
            iHashCode = i8 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        Boolean bool = this.qualifiedInvestor;
        int iHashCode11 = bool == null ? 0 : bool.hashCode();
        String str2 = this.type;
        int iHashCode12 = str2 == null ? 0 : str2.hashCode();
        Double d = this.minimalInitialInvestment;
        if (d == null) {
            int i9 = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d.hashCode();
        }
        Double d2 = this.unityPrice;
        int iHashCode13 = d2 == null ? 0 : d2.hashCode();
        String str3 = this.schedulerDate;
        if (str3 == null) {
            int i11 = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        Double d3 = this.minimumQuantity;
        int iHashCode14 = d3 == null ? 0 : d3.hashCode();
        Double d4 = this.maximumQuantity;
        int iHashCode15 = d4 == null ? 0 : d4.hashCode();
        Integer num = this.factor;
        int iHashCode16 = num == null ? 0 : num.hashCode();
        Float f = this.quantityAvailable;
        int iHashCode17 = f == null ? 0 : f.hashCode();
        String str4 = this.category;
        if (str4 == null) {
            int i13 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i13 % 128;
            iHashCode4 = i13 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode4 = str4.hashCode();
        }
        FGCInfo fGCInfo = this.fgc;
        int iHashCode18 = fGCInfo == null ? 0 : fGCInfo.hashCode();
        Boolean bool2 = this.contractOfAdherence;
        int iHashCode19 = bool2 == null ? 0 : bool2.hashCode();
        Integer num2 = this.code;
        if (num2 == null) {
            int i14 = IsEnabledMessageCompanion + 65;
            i = iHashCode19;
            IsEnabledMessage = i14 % 128;
            iHashCode5 = i14 % 2 == 0 ? 1 : 0;
        } else {
            i = iHashCode19;
            iHashCode5 = num2.hashCode();
        }
        MaximalPosition maximalPosition = this.maximalPosition;
        if (maximalPosition == null) {
            int i15 = IsEnabledMessage + 29;
            i2 = iHashCode5;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            iHashCode6 = 0;
        } else {
            i2 = iHashCode5;
            iHashCode6 = maximalPosition.hashCode();
        }
        Double d5 = this.totalRedemption;
        if (d5 == null) {
            int i17 = IsEnabledMessageCompanion + 47;
            i3 = iHashCode6;
            IsEnabledMessage = i17 % 128;
            int i18 = i17 % 2;
            iHashCode7 = 0;
        } else {
            i3 = iHashCode6;
            iHashCode7 = d5.hashCode();
        }
        Double d6 = this.minimalRedemption;
        int iHashCode20 = d6 == null ? 0 : d6.hashCode();
        Double d7 = this.permanenceBalance;
        int iHashCode21 = d7 == null ? 0 : d7.hashCode();
        Double d8 = this.permanenceBalanceDiscounted;
        int iHashCode22 = d8 == null ? 0 : d8.hashCode();
        String str5 = this.duplicateOrder;
        int iHashCode23 = str5 == null ? 0 : str5.hashCode();
        int iHashCode24 = this.terms.hashCode();
        Double d9 = this.balance;
        int iHashCode25 = d9 == null ? 0 : d9.hashCode();
        int iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.validatePrivateCredit);
        CustomerBoundCompany customerBoundCompany = this.customerBoundCompany;
        if (customerBoundCompany == null) {
            int i19 = IsEnabledMessage + 113;
            i4 = iHashCode20;
            IsEnabledMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
            iHashCode8 = 0;
        } else {
            i4 = iHashCode20;
            iHashCode8 = customerBoundCompany.hashCode();
        }
        Integer num3 = this.acquisitionType;
        int iHashCode26 = num3 == null ? 0 : num3.hashCode();
        AcquisitionType acquisitionType = this.acquisitionTypeEnum;
        if (acquisitionType == null) {
            int i21 = IsEnabledMessageCompanion + 25;
            i5 = iHashCode8;
            IsEnabledMessage = i21 % 128;
            int i22 = i21 % 2;
            iHashCode9 = 0;
        } else {
            i5 = iHashCode8;
            iHashCode9 = acquisitionType.hashCode();
        }
        List<ModalityValidation> list = this.modality;
        int iHashCode27 = list == null ? 0 : list.hashCode();
        List<BankAccount> list2 = this.bankAccounts;
        if (list2 == null) {
            int i23 = IsEnabledMessageCompanion + 71;
            i6 = iHashCode9;
            IsEnabledMessage = i23 % 128;
            int i24 = i23 % 2;
            iHashCode10 = 0;
        } else {
            i6 = iHashCode9;
            iHashCode10 = list2.hashCode();
        }
        String str6 = this.duration;
        int iHashCode28 = str6 == null ? 0 : str6.hashCode();
        int iM2 = ResponseStatus$$ExternalSyntheticBackport0.m(this.shouldTruncateValue);
        MaxRedemptionAmountAvailable maxRedemptionAmountAvailable = this.maxRedemptionAmountAvailable;
        int iHashCode29 = maxRedemptionAmountAvailable == null ? 0 : maxRedemptionAmountAvailable.hashCode();
        String str7 = this.digitalAccountMessage;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode2) * 31) + iHashCode13) * 31) + iHashCode3) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode4) * 31) + iHashCode18) * 31) + i) * 31) + i2) * 31) + i3) * 31) + iHashCode7) * 31) + i4) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + iM) * 31) + i5) * 31) + iHashCode26) * 31) + i6) * 31) + iHashCode27) * 31) + iHashCode10) * 31) + iHashCode28) * 31) + iM2) * 31) + iHashCode29) * 31) + (str7 != null ? str7.hashCode() : 0);
    }

    public final boolean getValidatePrivateCredit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.validatePrivateCredit;
        int i4 = i2 + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final Double getUnityPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Double d = this.unityPrice;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getTotalRedemption() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.totalRedemption;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<TermItem> getTerms() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<TermItem> list = this.terms;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getShouldTruncateValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.shouldTruncateValue;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getSchedulerDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.schedulerDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Float getQuantityAvailable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.quantityAvailable;
        }
        throw null;
    }

    public final Boolean getQualifiedInvestor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.qualifiedInvestor;
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        return bool;
    }

    public final Double getPermanenceBalanceDiscounted() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.permanenceBalanceDiscounted;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getPermanenceBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.permanenceBalance;
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        return d;
    }

    public final List<ModalityValidation> getModality() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<ModalityValidation> list = this.modality;
        int i4 = i2 + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getMinimumQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.minimumQuantity;
        int i5 = i2 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getMinimalRedemption() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.minimalRedemption;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getMinimalInitialInvestment() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.minimalInitialInvestment;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getMaximumQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.maximumQuantity;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final MaximalPosition getMaximalPosition() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        MaximalPosition maximalPosition = this.maximalPosition;
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return maximalPosition;
    }

    public final MaxRedemptionAmountAvailable getMaxRedemptionAmountAvailable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MaxRedemptionAmountAvailable maxRedemptionAmountAvailable = this.maxRedemptionAmountAvailable;
        int i4 = i3 + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return maxRedemptionAmountAvailable;
    }

    public final FGCInfo getFgc() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        FGCInfo fGCInfo = this.fgc;
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return fGCInfo;
        }
        throw null;
    }

    public final Integer getFactor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.factor;
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
        return num;
    }

    public final String getDuration() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.duration;
        int i5 = i3 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDuplicateOrder() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.duplicateOrder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDigitalAccountMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.digitalAccountMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CustomerBoundCompany getCustomerBoundCompany() {
        CustomerBoundCompany customerBoundCompany;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            customerBoundCompany = this.customerBoundCompany;
            int i4 = 92 / 0;
        } else {
            customerBoundCompany = this.customerBoundCompany;
        }
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return customerBoundCompany;
        }
        throw null;
    }

    public final Boolean getContractOfAdherence() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            bool = this.contractOfAdherence;
            int i4 = 79 / 0;
        } else {
            bool = this.contractOfAdherence;
        }
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 83 / 0;
        }
        return bool;
    }

    public final Integer getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.code;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCategory() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.category;
        int i4 = i2 + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final List<BankAccount> getBankAccounts() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        List<BankAccount> list = this.bankAccounts;
        int i4 = i3 + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final Double getBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.balance;
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getBacenJud() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bacenJud;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionType getAcquisitionTypeEnum() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionType acquisitionType = this.acquisitionTypeEnum;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 3 / 0;
        }
        return acquisitionType;
    }

    public final Integer getAcquisitionType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.acquisitionType;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Validations)) {
            return false;
        }
        Validations validations = (Validations) other;
        if (!Intrinsics.areEqual(this.bacenJud, validations.bacenJud)) {
            int i2 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.qualifiedInvestor, validations.qualifiedInvestor) || !Intrinsics.areEqual(this.type, validations.type) || !Intrinsics.areEqual((Object) this.minimalInitialInvestment, (Object) validations.minimalInitialInvestment)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.unityPrice, (Object) validations.unityPrice)) {
            int i4 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.schedulerDate, validations.schedulerDate)) {
            int i6 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.minimumQuantity, (Object) validations.minimumQuantity) || !Intrinsics.areEqual((Object) this.maximumQuantity, (Object) validations.maximumQuantity) || !Intrinsics.areEqual(this.factor, validations.factor) || !Intrinsics.areEqual((Object) this.quantityAvailable, (Object) validations.quantityAvailable) || (!Intrinsics.areEqual(this.category, validations.category)) || !Intrinsics.areEqual(this.fgc, validations.fgc)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.contractOfAdherence, validations.contractOfAdherence)) {
            int i8 = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i8 % 128;
            return i8 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.code, validations.code)) {
            int i9 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.maximalPosition, validations.maximalPosition) || !Intrinsics.areEqual((Object) this.totalRedemption, (Object) validations.totalRedemption) || !Intrinsics.areEqual((Object) this.minimalRedemption, (Object) validations.minimalRedemption)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.permanenceBalance, (Object) validations.permanenceBalance)) {
            int i11 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i11 % 128;
            return i11 % 2 == 0;
        }
        if ((!Intrinsics.areEqual((Object) this.permanenceBalanceDiscounted, (Object) validations.permanenceBalanceDiscounted)) || !Intrinsics.areEqual(this.duplicateOrder, validations.duplicateOrder) || !Intrinsics.areEqual(this.terms, validations.terms)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.balance, (Object) validations.balance)) {
            int i12 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (this.validatePrivateCredit != validations.validatePrivateCredit || !Intrinsics.areEqual(this.customerBoundCompany, validations.customerBoundCompany) || !Intrinsics.areEqual(this.acquisitionType, validations.acquisitionType) || this.acquisitionTypeEnum != validations.acquisitionTypeEnum || !Intrinsics.areEqual(this.modality, validations.modality)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.bankAccounts, validations.bankAccounts)) {
            int i14 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i14 % 128;
            return i14 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.duration, validations.duration) || this.shouldTruncateValue != validations.shouldTruncateValue) {
            return false;
        }
        if (Intrinsics.areEqual(this.maxRedemptionAmountAvailable, validations.maxRedemptionAmountAvailable)) {
            return Intrinsics.areEqual(this.digitalAccountMessage, validations.digitalAccountMessage);
        }
        int i15 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return 0;
    }

    public final Validations copy(String bacenJud, Boolean qualifiedInvestor, String type, Double minimalInitialInvestment, Double unityPrice, String schedulerDate, Double minimumQuantity, Double maximumQuantity, Integer factor, Float quantityAvailable, String category, FGCInfo fgc, Boolean contractOfAdherence, Integer code, MaximalPosition maximalPosition, Double totalRedemption, Double minimalRedemption, Double permanenceBalance, Double permanenceBalanceDiscounted, String duplicateOrder, List<TermItem> terms, Double balance, boolean validatePrivateCredit, CustomerBoundCompany customerBoundCompany, Integer acquisitionType, AcquisitionType acquisitionTypeEnum, List<ModalityValidation> modality, List<BankAccount> bankAccounts, String duration, boolean shouldTruncateValue, MaxRedemptionAmountAvailable maxRedemptionAmountAvailable, String digitalAccountMessage) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(terms, "");
        Validations validations = new Validations(bacenJud, qualifiedInvestor, type, minimalInitialInvestment, unityPrice, schedulerDate, minimumQuantity, maximumQuantity, factor, quantityAvailable, category, fgc, contractOfAdherence, code, maximalPosition, totalRedemption, minimalRedemption, permanenceBalance, permanenceBalanceDiscounted, duplicateOrder, terms, balance, validatePrivateCredit, customerBoundCompany, acquisitionType, acquisitionTypeEnum, modality, bankAccounts, duration, shouldTruncateValue, maxRedemptionAmountAvailable, digitalAccountMessage);
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return validations;
    }

    public final Integer component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.factor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.maximumQuantity;
        }
        throw null;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.minimumQuantity;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.schedulerDate;
        int i4 = i2 + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.unityPrice;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.minimalInitialInvestment;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component32() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.digitalAccountMessage;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final MaxRedemptionAmountAvailable component31() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        MaxRedemptionAmountAvailable maxRedemptionAmountAvailable = this.maxRedemptionAmountAvailable;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return maxRedemptionAmountAvailable;
    }

    public final boolean component30() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.shouldTruncateValue;
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return z;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component29() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.duration;
        int i4 = i3 + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<BankAccount> component28() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<BankAccount> list = this.bankAccounts;
        int i4 = i2 + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<ModalityValidation> component27() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<ModalityValidation> list = this.modality;
        int i4 = i3 + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final AcquisitionType component26() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionType acquisitionType = this.acquisitionTypeEnum;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionType;
    }

    public final Integer component25() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.acquisitionType;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final CustomerBoundCompany component24() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.customerBoundCompany;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component23() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.validatePrivateCredit;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return z;
    }

    public final Double component22() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.balance;
            int i4 = 80 / 0;
        } else {
            d = this.balance;
        }
        int i5 = i2 + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final List<TermItem> component21() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<TermItem> list = this.terms;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 40 / 0;
        }
        return list;
    }

    public final String component20() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.duplicateOrder;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.qualifiedInvestor;
        }
        throw null;
    }

    public final Double component19() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.permanenceBalanceDiscounted;
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double component18() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.permanenceBalance;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.minimalRedemption;
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        return d;
    }

    public final Double component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.totalRedemption;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MaximalPosition component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        MaximalPosition maximalPosition = this.maximalPosition;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return maximalPosition;
    }

    public final Integer component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.code;
        int i4 = i3 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Boolean component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Boolean bool = this.contractOfAdherence;
        int i4 = i2 + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return bool;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Validations> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Validations[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 105;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Validations[] validationsArrFlutterError = FlutterError(i);
            int i5 = IsEnabledMessage + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return validationsArrFlutterError;
        }

        private static Validations[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 21;
            ColorUtils = i3 % 128;
            Validations[] validationsArr = new Validations[i];
            if (i3 % 2 == 0) {
                int i4 = 40 / 0;
            }
            return validationsArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Validations createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtilsCompanion(parcel);
            }
            ColorUtilsCompanion(parcel);
            throw null;
        }

        private static Validations ColorUtilsCompanion(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Double dValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Double dValueOf2;
            Double dValueOf3;
            Double dValueOf4;
            boolean z3;
            AcquisitionType acquisitionTypeValueOf;
            ArrayList arrayList;
            ArrayList arrayList2;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    int i2 = IsEnabledMessage + 97;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string2 = parcel.readString();
            Double dValueOf5 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i4 = IsEnabledMessage + 47;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 96 / 0;
                }
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
                int i6 = ColorUtils + 95;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            String string3 = parcel.readString();
            Double dValueOf6 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf7 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
            String string4 = parcel.readString();
            FGCInfo fGCInfoCreateFromParcel = parcel.readInt() == 0 ? null : FGCInfo.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    int i8 = ColorUtils + 81;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            MaximalPosition maximalPositionCreateFromParcel = parcel.readInt() == 0 ? null : MaximalPosition.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                int i10 = ColorUtils + 3;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                dValueOf2 = null;
            } else {
                dValueOf2 = Double.valueOf(parcel.readDouble());
            }
            if (parcel.readInt() == 0) {
                int i12 = IsEnabledMessage + 35;
                ColorUtils = i12 % 128;
                int i13 = i12 % 2;
                dValueOf3 = null;
            } else {
                dValueOf3 = Double.valueOf(parcel.readDouble());
            }
            Double dValueOf8 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf9 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string5 = parcel.readString();
            int i14 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i14);
            int i15 = 0;
            while (i15 != i14) {
                int i16 = ColorUtils + 51;
                IsEnabledMessage = i16 % 128;
                int i17 = i16 % 2;
                arrayList3.add(TermItem.CREATOR.createFromParcel(parcel));
                i15++;
                i14 = i14;
            }
            ArrayList arrayList4 = arrayList3;
            if (parcel.readInt() == 0) {
                int i18 = IsEnabledMessage + 25;
                ColorUtils = i18 % 128;
                int i19 = i18 % 2;
                dValueOf4 = null;
            } else {
                dValueOf4 = Double.valueOf(parcel.readDouble());
            }
            if (parcel.readInt() != 0) {
                int i20 = ColorUtils + 107;
                IsEnabledMessage = i20 % 128;
                int i21 = i20 % 2;
                z3 = true;
            } else {
                z3 = false;
            }
            CustomerBoundCompany customerBoundCompanyCreateFromParcel = parcel.readInt() == 0 ? null : CustomerBoundCompany.CREATOR.createFromParcel(parcel);
            Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                int i22 = ColorUtils + 21;
                IsEnabledMessage = i22 % 128;
                int i23 = i22 % 2;
                acquisitionTypeValueOf = null;
            } else {
                acquisitionTypeValueOf = AcquisitionType.valueOf(parcel.readString());
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i24 = parcel.readInt();
                arrayList = new ArrayList(i24);
                int i25 = 0;
                while (i25 != i24) {
                    arrayList.add(ModalityValidation.CREATOR.createFromParcel(parcel));
                    i25++;
                    i24 = i24;
                }
            }
            ArrayList arrayList5 = arrayList;
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i26 = parcel.readInt();
                arrayList2 = new ArrayList(i26);
                int i27 = 0;
                while (i27 != i26) {
                    arrayList2.add(BankAccount.CREATOR.createFromParcel(parcel));
                    i27++;
                    i26 = i26;
                }
            }
            return new Validations(string, boolValueOf, string2, dValueOf5, dValueOf, string3, dValueOf6, dValueOf7, numValueOf, fValueOf, string4, fGCInfoCreateFromParcel, boolValueOf2, numValueOf2, maximalPositionCreateFromParcel, dValueOf2, dValueOf3, dValueOf8, dValueOf9, string5, arrayList4, dValueOf4, z3, customerBoundCompanyCreateFromParcel, numValueOf3, acquisitionTypeValueOf, arrayList5, arrayList2, parcel.readString(), parcel.readInt() != 0, parcel.readInt() == 0 ? null : MaxRedemptionAmountAvailable.CREATOR.createFromParcel(parcel), parcel.readString());
        }
    }

    public final FGCInfo component12() {
        FGCInfo fGCInfo;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            fGCInfo = this.fgc;
            int i4 = 93 / 0;
        } else {
            fGCInfo = this.fgc;
        }
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return fGCInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component11() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.category;
            int i4 = 19 / 0;
        } else {
            str = this.category;
        }
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Float component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Float f = this.quantityAvailable;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return f;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.bacenJud;
            int i4 = 9 / 0;
        } else {
            str = this.bacenJud;
        }
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Validations copy$default(Validations validations, String str, Boolean bool, String str2, Double d, Double d2, String str3, Double d3, Double d4, Integer num, Float f, String str4, FGCInfo fGCInfo, Boolean bool2, Integer num2, MaximalPosition maximalPosition, Double d5, Double d6, Double d7, Double d8, String str5, List list, Double d9, boolean z, CustomerBoundCompany customerBoundCompany, Integer num3, AcquisitionType acquisitionType, List list2, List list3, String str6, boolean z2, MaxRedemptionAmountAvailable maxRedemptionAmountAvailable, String str7, int i, Object obj) {
        Boolean bool3;
        Double d10;
        Double d11;
        Float f2;
        FGCInfo fGCInfo2;
        Double d12;
        Boolean bool4;
        Double d13;
        Double d14;
        List list4;
        Double d15;
        Double d16;
        CustomerBoundCompany customerBoundCompany2;
        Integer num4;
        Integer num5;
        AcquisitionType acquisitionType2;
        List list5;
        List list6;
        List list7;
        int i2 = 2 % 2;
        String str8 = (i & 1) != 0 ? validations.bacenJud : str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                bool3 = validations.qualifiedInvestor;
                int i4 = 70 / 0;
            } else {
                bool3 = validations.qualifiedInvestor;
            }
        } else {
            bool3 = bool;
        }
        String str9 = (i & 4) != 0 ? validations.type : str2;
        Double d17 = (i & 8) != 0 ? validations.minimalInitialInvestment : d;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                Double d18 = validations.unityPrice;
                throw null;
            }
            d10 = validations.unityPrice;
        } else {
            d10 = d2;
        }
        String str10 = (i & 32) != 0 ? validations.schedulerDate : str3;
        if ((i & 64) != 0) {
            int i6 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            d11 = validations.minimumQuantity;
        } else {
            d11 = d3;
        }
        Double d19 = (i & 128) != 0 ? validations.maximumQuantity : d4;
        Integer num6 = (i & 256) != 0 ? validations.factor : num;
        if ((i & 512) != 0) {
            int i8 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            f2 = validations.quantityAvailable;
        } else {
            f2 = f;
        }
        String str11 = (i & 1024) != 0 ? validations.category : str4;
        if ((i & 2048) != 0) {
            FGCInfo fGCInfo3 = validations.fgc;
            int i10 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            fGCInfo2 = fGCInfo3;
        } else {
            fGCInfo2 = fGCInfo;
        }
        Boolean bool5 = (i & 4096) != 0 ? validations.contractOfAdherence : bool2;
        Integer num7 = (i & 8192) != 0 ? validations.code : num2;
        MaximalPosition maximalPosition2 = (i & 16384) != 0 ? validations.maximalPosition : maximalPosition;
        Double d20 = (i & 32768) != 0 ? validations.totalRedemption : d5;
        Double d21 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? validations.minimalRedemption : d6;
        if ((i & 131072) != 0) {
            d12 = d21;
            int i12 = IsEnabledMessage + 109;
            bool4 = bool5;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                d13 = validations.permanenceBalance;
                int i13 = 83 / 0;
            } else {
                d13 = validations.permanenceBalance;
            }
        } else {
            d12 = d21;
            bool4 = bool5;
            d13 = d7;
        }
        Double d22 = (262144 & i) != 0 ? validations.permanenceBalanceDiscounted : d8;
        String str12 = (i & 524288) != 0 ? validations.duplicateOrder : str5;
        List list8 = (i & 1048576) != 0 ? validations.terms : list;
        if ((i & 2097152) != 0) {
            list4 = list8;
            int i14 = IsEnabledMessageCompanion + 35;
            d14 = d13;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            d15 = validations.balance;
            if (i15 == 0) {
                int i16 = 71 / 0;
            }
        } else {
            d14 = d13;
            list4 = list8;
            d15 = d9;
        }
        boolean z3 = (4194304 & i) != 0 ? validations.validatePrivateCredit : z;
        CustomerBoundCompany customerBoundCompany3 = (i & 8388608) != 0 ? validations.customerBoundCompany : customerBoundCompany;
        if ((i & 16777216) != 0) {
            customerBoundCompany2 = customerBoundCompany3;
            int i17 = IsEnabledMessage + 81;
            d16 = d15;
            IsEnabledMessageCompanion = i17 % 128;
            int i18 = i17 % 2;
            num4 = validations.acquisitionType;
        } else {
            d16 = d15;
            customerBoundCompany2 = customerBoundCompany3;
            num4 = num3;
        }
        AcquisitionType acquisitionType3 = (33554432 & i) != 0 ? validations.acquisitionTypeEnum : acquisitionType;
        if ((i & 67108864) != 0) {
            acquisitionType2 = acquisitionType3;
            int i19 = IsEnabledMessageCompanion + 49;
            num5 = num4;
            IsEnabledMessage = i19 % 128;
            int i20 = i19 % 2;
            list5 = validations.modality;
            if (i20 == 0) {
                int i21 = 57 / 0;
            }
        } else {
            num5 = num4;
            acquisitionType2 = acquisitionType3;
            list5 = list2;
        }
        if ((134217728 & i) != 0) {
            int i22 = IsEnabledMessage + 57;
            list6 = list5;
            IsEnabledMessageCompanion = i22 % 128;
            int i23 = i22 % 2;
            list7 = validations.bankAccounts;
            if (i23 != 0) {
                int i24 = 95 / 0;
            }
        } else {
            list6 = list5;
            list7 = list3;
        }
        return validations.copy(str8, bool3, str9, d17, d10, str10, d11, d19, num6, f2, str11, fGCInfo2, bool4, num7, maximalPosition2, d20, d12, d14, d22, str12, list4, d16, z3, customerBoundCompany2, num5, acquisitionType2, list6, list7, (268435456 & i) != 0 ? validations.duration : str6, (i & 536870912) != 0 ? validations.shouldTruncateValue : z2, (i & 1073741824) != 0 ? validations.maxRedemptionAmountAvailable : maxRedemptionAmountAvailable, (i & Integer.MIN_VALUE) != 0 ? validations.digitalAccountMessage : str7);
    }

    static {
        int i = FlutterError + 23;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 7 / 0;
        }
    }
}
