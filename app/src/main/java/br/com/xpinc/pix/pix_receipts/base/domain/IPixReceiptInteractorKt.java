package br.com.xpinc.pix.pix_receipts.base.domain;

import br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceipt;
import br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceiptPurpose;
import br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceiptStatus;
import br.com.xpinc.pix.pix_service.model.PixKeyValueResponse;
import br.com.xpinc.pix.pix_service.model.PixQrCodePurposeResponse;
import br.com.xpinc.pix.pix_service.model.PixReceiptResponse;
import br.com.xpinc.pix.pix_service.model.PixReceiptStatusType;
import br.com.xpinc.pix.pix_service.model.TransactionTypeResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\u0006\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\u0006\u0010\n\u001a\u0011\u0010\u0002\u001a\u00020\f*\u00020\u000b¢\u0006\u0004\b\u0002\u0010\r"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixReceiptResponse;", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceipt;", "ColorUtils", "(Lbr/com/xpinc/pix/pix_service/model/PixReceiptResponse;)Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceipt;", "Lbr/com/xpinc/pix/pix_service/model/TransactionTypeResponse;", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/TransactionType;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_service/model/TransactionTypeResponse;)Lbr/com/xpinc/pix/pix_receipts/base/domain/model/TransactionType;", "Lbr/com/xpinc/pix/pix_service/model/PixReceiptStatusType;", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptStatus;", "(Lbr/com/xpinc/pix/pix_service/model/PixReceiptStatusType;)Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptStatus;", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;", "(Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;)Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class IPixReceiptInteractorKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static final PixReceipt ColorUtils(PixReceiptResponse pixReceiptResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixReceiptResponse, "");
        List<PixKeyValueResponse> data = pixReceiptResponse.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(data, 10));
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (PixKeyValueResponse pixKeyValueResponse : data) {
            int i4 = IsEnabledMessageCompanion + 97;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(TuplesKt.to(pixKeyValueResponse.getKey(), pixKeyValueResponse.getValue()));
        }
        return new PixReceipt(arrayList, pixReceiptResponse.getPaymentDate(), IsEnabledMessageCompanion(pixReceiptResponse.getTransactionType()), ColorUtils(pixReceiptResponse.getPurpose()), IsEnabledMessageCompanion(pixReceiptResponse.getStatus()), pixReceiptResponse.getInfo());
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x001c, code lost:
    
        if (r6 != 1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x002a, code lost:
    
        if (r6 != 1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x002c, code lost:
    
        r1 = br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.IsEnabledMessageCompanion;
        r2 = r1 + 95;
        br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.ColorUtilsCompanion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0036, code lost:
    
        if ((r2 % 2) != 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0038, code lost:
    
        if (r6 == 3) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003b, code lost:
    
        if (r6 == 2) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x003d, code lost:
    
        if (r6 == 3) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0040, code lost:
    
        if (r6 == 4) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0042, code lost:
    
        r2 = r1 + 3;
        br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.ColorUtilsCompanion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0049, code lost:
    
        if ((r2 % 2) != 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004b, code lost:
    
        if (r6 == 3) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x004f, code lost:
    
        if (r6 == 5) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0051, code lost:
    
        r1 = r1 + 1;
        br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0068, code lost:
    
        return br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.Key;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.Undefined;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.Devolution;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        return br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.DynamicQRCode;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
    
        return br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.StaticQRCode;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        return br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.BankAccount;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType IsEnabledMessageCompanion(br.com.xpinc.pix.pix_service.model.TransactionTypeResponse r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.IsEnabledMessageCompanion
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 1
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            int[] r1 = br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r1[r6]
            if (r6 == r3) goto L66
            goto L2c
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            int[] r1 = br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r1[r6]
            if (r6 == r3) goto L66
        L2c:
            int r1 = br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.IsEnabledMessageCompanion
            int r2 = r1 + 95
            int r4 = r2 % 128
            br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.ColorUtilsCompanion = r4
            int r2 = r2 % r0
            r4 = 3
            if (r2 != 0) goto L3b
            if (r6 == r4) goto L63
            goto L3d
        L3b:
            if (r6 == r0) goto L63
        L3d:
            if (r6 == r4) goto L60
            r2 = 4
            if (r6 == r2) goto L5d
            int r2 = r1 + 3
            int r5 = r2 % 128
            br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.ColorUtilsCompanion = r5
            int r2 = r2 % r0
            if (r2 != 0) goto L4e
            if (r6 == r4) goto L5a
            goto L51
        L4e:
            r2 = 5
            if (r6 == r2) goto L5a
        L51:
            int r1 = r1 + r3
            int r6 = r1 % 128
            br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType r6 = br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.Undefined
            goto L68
        L5a:
            br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType r6 = br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.Devolution
            goto L68
        L5d:
            br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType r6 = br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.DynamicQRCode
            goto L68
        L60:
            br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType r6 = br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.StaticQRCode
            goto L68
        L63:
            br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType r6 = br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.BankAccount
            goto L68
        L66:
            br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType r6 = br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType.Key
        L68:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.IsEnabledMessageCompanion(br.com.xpinc.pix.pix_service.model.TransactionTypeResponse):br.com.xpinc.pix.pix_receipts.base.domain.model.TransactionType");
    }

    private static PixReceiptStatus IsEnabledMessageCompanion(PixReceiptStatusType pixReceiptStatusType) {
        PixReceiptStatus pixReceiptStatus;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixReceiptStatusType, "");
        int i2 = WhenMappings.$EnumSwitchMapping$1[pixReceiptStatusType.ordinal()];
        if (i2 != 1) {
            int i3 = ColorUtilsCompanion + 61;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 == 0 ? i2 == 2 : i2 == 2) {
                pixReceiptStatus = PixReceiptStatus.Scheduled;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int i5 = i4 + 1;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                pixReceiptStatus = PixReceiptStatus.Error;
            }
        } else {
            pixReceiptStatus = PixReceiptStatus.Success;
        }
        int i7 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return pixReceiptStatus;
    }

    private static PixReceiptPurpose ColorUtils(PixQrCodePurposeResponse pixQrCodePurposeResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixQrCodePurposeResponse, "");
        int i4 = WhenMappings.$EnumSwitchMapping$2[pixQrCodePurposeResponse.ordinal()];
        if (i4 == 1) {
            return PixReceiptPurpose.PurchaseOrTransfer;
        }
        int i5 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (i4 == 2) {
            return PixReceiptPurpose.Withdraw;
        }
        if (i4 == 3) {
            return PixReceiptPurpose.Change;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[TransactionTypeResponse.values().length];
            try {
                iArr[TransactionTypeResponse.Key.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionTypeResponse.BankAccount.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionTypeResponse.StaticQRCode.ordinal()] = 3;
                int i2 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionTypeResponse.DynamicQRCode.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransactionTypeResponse.Devolution.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PixReceiptStatusType.values().length];
            try {
                iArr2[PixReceiptStatusType.Success.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PixReceiptStatusType.Scheduled.ordinal()] = 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PixReceiptStatusType.Error.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PixQrCodePurposeResponse.values().length];
            try {
                iArr3[PixQrCodePurposeResponse.PurchaseOrTransfer.ordinal()] = 1;
                int i4 = IsEnabledMessageCompanion + 109;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 3 / 5;
                } else {
                    int i6 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[PixQrCodePurposeResponse.Withdraw.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[PixQrCodePurposeResponse.Change.ordinal()] = 3;
                int i7 = IsEnabledMessageCompanion + 57;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                int i9 = 2 % 2;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }
}
