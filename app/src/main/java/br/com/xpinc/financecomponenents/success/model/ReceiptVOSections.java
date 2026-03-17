package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOAction;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOHeaderImage;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOInfo;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u0000 >2\u00020\u0001:\u0002>?BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0012\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJZ\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u001dJ\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b(\u0010\u001dJ\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001d\u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u000b¢\u0006\u0004\b0\u00101R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010\u0019R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b9\u0010\u001bR\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b=\u0010\u001f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "status", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", "info", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "receiptAction", "", "Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "receipts", "", "itemsToShow", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", "headerImage", "<init>", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;Ljava/util/List;ILbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections$Builder;", "builder", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections$Builder;)V", "component1", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "component2", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", "component3", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "component4", "()Ljava/util/List;", "component5", "()I", "component6", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", "copy", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;Ljava/util/List;ILbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "getStatus", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", "getInfo", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "getReceiptAction", "Ljava/util/List;", "getReceipts", "I", "getItemsToShow", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", "getHeaderImage", "Companion", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptVOSections implements Parcelable {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ReceiptVOHeaderImage headerImage;
    private final ReceiptVOInfo info;
    private final int itemsToShow;
    private final ReceiptVOAction receiptAction;
    private final List<Receipt> receipts;
    private final ReceiptVOStatus status;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ReceiptVOSections> CREATOR = new Creator();

    public ReceiptVOSections(ReceiptVOStatus receiptVOStatus, ReceiptVOInfo receiptVOInfo, ReceiptVOAction receiptVOAction, List<Receipt> list, int i, ReceiptVOHeaderImage receiptVOHeaderImage) {
        Intrinsics.checkNotNullParameter(list, "");
        this.status = receiptVOStatus;
        this.info = receiptVOInfo;
        this.receiptAction = receiptVOAction;
        this.receipts = list;
        this.itemsToShow = i;
        this.headerImage = receiptVOHeaderImage;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ReceiptVOSections(ReceiptVOStatus receiptVOStatus, ReceiptVOInfo receiptVOInfo, ReceiptVOAction receiptVOAction, List list, int i, ReceiptVOHeaderImage receiptVOHeaderImage, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        ReceiptVOStatus receiptVOStatus2;
        ReceiptVOInfo receiptVOInfo2;
        int i3;
        ReceiptVOHeaderImage receiptVOHeaderImage2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion + 41;
            int i5 = i4 % 128;
            FlutterError = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 115;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 3;
            } else {
                int i9 = 2 % 2;
            }
            receiptVOStatus2 = null;
        } else {
            receiptVOStatus2 = receiptVOStatus;
        }
        if ((i2 & 2) != 0) {
            int i10 = IsEnabledMessageCompanion + 95;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            receiptVOInfo2 = null;
        } else {
            receiptVOInfo2 = receiptVOInfo;
        }
        if ((i2 & 16) != 0) {
            int i13 = FlutterError + 75;
            IsEnabledMessageCompanion = i13 % 128;
            i3 = i13 % 2 == 0 ? 5 : 3;
        } else {
            i3 = i;
        }
        if ((i2 & 32) != 0) {
            int i14 = 2 % 2;
            receiptVOHeaderImage2 = null;
        } else {
            receiptVOHeaderImage2 = receiptVOHeaderImage;
        }
        this(receiptVOStatus2, receiptVOInfo2, receiptVOAction, list, i3, receiptVOHeaderImage2);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private ReceiptVOSections(Builder builder) {
        this(builder.getStatus(), builder.getInfo(), builder.getAction(), builder.getReceipts(), builder.getItemsToBeShown(), builder.getHeaderImage());
    }

    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\f\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000f\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\u000f\u0010\rJ&\u0010\u0011\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\u0011\u0010\rJ&\u0010\u0013\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\u0013\u0010\rJ&\u0010\u0015\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\u0015\u0010\rR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\f\u001a\u0004\u0018\u00010$8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010+\u001a\u0004\u0018\u00010*8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u000202018\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "Lkotlin/Function1;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage$Builder;", "", "Lkotlin/ExtensionFunctionType;", "block", "headerImage", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo$Builder;", "paymentInfo", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus$Builder;", "paymentStatus", "Lbr/com/xpinc/financecomponenents/success/model/Receipts;", "receipts", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction$Builder;", "callToAction", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "status", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "getStatus", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;", "setStatus", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatus;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", "info", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", "getInfo", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;", "setInfo", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOInfo;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", "getHeaderImage", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;", "setHeaderImage", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOHeaderImage;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "action", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "getAction", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;", "setAction", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOAction;)V", "", "Lbr/com/xpinc/financecomponenents/success/model/Receipt;", "Ljava/util/List;", "getReceipts", "()Ljava/util/List;", "setReceipts", "(Ljava/util/List;)V", "", "itemsToBeShown", "I", "getItemsToBeShown", "()I", "setItemsToBeShown", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private ReceiptVOAction action;
        private ReceiptVOHeaderImage headerImage;
        private ReceiptVOInfo info;
        private ReceiptVOStatus status;
        private List<Receipt> receipts = new ArrayList();
        private int itemsToBeShown = 3;

        public final ReceiptVOSections build() {
            int i = 2 % 2;
            ReceiptVOSections receiptVOSections = new ReceiptVOSections(this, null);
            int i2 = ColorUtils + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return receiptVOSections;
        }

        public final void headerImage(Function1<? super ReceiptVOHeaderImage.Builder, Unit> block) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(block, "");
            ReceiptVOHeaderImage.Builder builder = new ReceiptVOHeaderImage.Builder();
            block.invoke(builder);
            this.headerImage = builder.build();
            int i2 = ColorUtilsCompanion + 103;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }

        public final void paymentInfo(Function1<? super ReceiptVOInfo.Builder, Unit> block) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(block, "");
            ReceiptVOInfo.Builder builder = new ReceiptVOInfo.Builder();
            block.invoke(builder);
            this.info = builder.build();
            int i2 = ColorUtilsCompanion + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        public final void paymentStatus(Function1<? super ReceiptVOStatus.Builder, Unit> block) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(block, "");
            ReceiptVOStatus.Builder builder = new ReceiptVOStatus.Builder();
            block.invoke(builder);
            this.status = builder.build();
            int i2 = ColorUtilsCompanion + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        public final void receipts(Function1<? super Receipts, Unit> block) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(block, "");
            List<Receipt> list = this.receipts;
            Receipts receipts = new Receipts();
            block.invoke(receipts);
            list.addAll(receipts);
            int i2 = ColorUtils + 65;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void callToAction(Function1<? super ReceiptVOAction.Builder, Unit> block) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(block, "");
            ReceiptVOAction.Builder builder = new ReceiptVOAction.Builder();
            block.invoke(builder);
            this.action = builder.build();
            int i2 = ColorUtils + 29;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void setStatus(ReceiptVOStatus receiptVOStatus) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            this.status = receiptVOStatus;
            int i5 = i3 + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }

        public final void setReceipts(List<Receipt> list) {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(list, "");
            this.receipts = list;
            int i4 = ColorUtils + 3;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void setItemsToBeShown(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 99;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            this.itemsToBeShown = i;
            int i6 = i3 + 7;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 14 / 0;
            }
        }

        public final void setInfo(ReceiptVOInfo receiptVOInfo) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            this.info = receiptVOInfo;
            if (i3 != 0) {
                int i4 = 4 / 0;
            }
        }

        public final void setHeaderImage(ReceiptVOHeaderImage receiptVOHeaderImage) {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            this.headerImage = receiptVOHeaderImage;
            int i5 = i3 + 27;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        }

        public final void setAction(ReceiptVOAction receiptVOAction) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 17;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Object obj = null;
            this.action = receiptVOAction;
            if (i4 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 77;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }

        public final ReceiptVOStatus getStatus() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 125;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            ReceiptVOStatus receiptVOStatus = this.status;
            int i5 = i2 + 91;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 93 / 0;
            }
            return receiptVOStatus;
        }

        public final List<Receipt> getReceipts() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 43;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            List<Receipt> list = this.receipts;
            int i4 = i2 + 107;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 18 / 0;
            }
            return list;
        }

        public final int getItemsToBeShown() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = this.itemsToBeShown;
            int i6 = i3 + 31;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 59 / 0;
            }
            return i5;
        }

        public final ReceiptVOInfo getInfo() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            ReceiptVOInfo receiptVOInfo = this.info;
            int i5 = i3 + 51;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return receiptVOInfo;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ReceiptVOHeaderImage getHeaderImage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            ReceiptVOHeaderImage receiptVOHeaderImage = this.headerImage;
            int i5 = i3 + 47;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return receiptVOHeaderImage;
        }

        public final ReceiptVOAction getAction() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 109;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            ReceiptVOAction receiptVOAction = this.action;
            int i5 = i3 + 99;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return receiptVOAction;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            throw null;
        }
        ReceiptVOStatus receiptVOStatus = this.status;
        if (receiptVOStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            receiptVOStatus.writeToParcel(dest, flags);
        }
        ReceiptVOInfo receiptVOInfo = this.info;
        if (receiptVOInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            receiptVOInfo.writeToParcel(dest, flags);
        }
        ReceiptVOAction receiptVOAction = this.receiptAction;
        if (receiptVOAction == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            receiptVOAction.writeToParcel(dest, flags);
        }
        List<Receipt> list = this.receipts;
        dest.writeInt(list.size());
        Iterator<Receipt> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.itemsToShow);
        ReceiptVOHeaderImage receiptVOHeaderImage = this.headerImage;
        if (receiptVOHeaderImage != null) {
            dest.writeInt(1);
            receiptVOHeaderImage.writeToParcel(dest, flags);
        } else {
            int i4 = FlutterError + 95;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        ReceiptVOStatus receiptVOStatus = this.status;
        ReceiptVOInfo receiptVOInfo = this.info;
        ReceiptVOAction receiptVOAction = this.receiptAction;
        List<Receipt> list = this.receipts;
        int i2 = this.itemsToShow;
        ReceiptVOHeaderImage receiptVOHeaderImage = this.headerImage;
        StringBuilder sb = new StringBuilder("ReceiptVOSections(status=");
        sb.append(receiptVOStatus);
        sb.append(", info=");
        sb.append(receiptVOInfo);
        sb.append(", receiptAction=");
        sb.append(receiptVOAction);
        sb.append(", receipts=");
        sb.append(list);
        sb.append(", itemsToShow=");
        sb.append(i2);
        sb.append(", headerImage=");
        sb.append(receiptVOHeaderImage);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        ReceiptVOStatus receiptVOStatus = this.status;
        int iHashCode3 = receiptVOStatus == null ? 0 : receiptVOStatus.hashCode();
        ReceiptVOInfo receiptVOInfo = this.info;
        if (receiptVOInfo == null) {
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = receiptVOInfo.hashCode();
            int i4 = FlutterError + 59;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        ReceiptVOAction receiptVOAction = this.receiptAction;
        if (receiptVOAction == null) {
            int i6 = FlutterError + 113;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = receiptVOAction.hashCode();
        }
        int iHashCode4 = this.receipts.hashCode();
        int i8 = this.itemsToShow;
        ReceiptVOHeaderImage receiptVOHeaderImage = this.headerImage;
        return (((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode4) * 31) + i8) * 31) + (receiptVOHeaderImage != null ? receiptVOHeaderImage.hashCode() : 0);
    }

    public final ReceiptVOStatus getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ReceiptVOStatus receiptVOStatus = this.status;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return receiptVOStatus;
        }
        throw null;
    }

    public final List<Receipt> getReceipts() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Receipt> list = this.receipts;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final ReceiptVOAction getReceiptAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.receiptAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getItemsToShow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.itemsToShow;
        if (i3 != 0) {
            int i5 = 21 / 0;
        }
        return i4;
    }

    public final ReceiptVOInfo getInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVOInfo receiptVOInfo = this.info;
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return receiptVOInfo;
    }

    public final ReceiptVOHeaderImage getHeaderImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.headerImage;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiptVOSections)) {
            int i2 = IsEnabledMessageCompanion + 49;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        ReceiptVOSections receiptVOSections = (ReceiptVOSections) other;
        if (!Intrinsics.areEqual(this.status, receiptVOSections.status) || !Intrinsics.areEqual(this.info, receiptVOSections.info)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.receiptAction, receiptVOSections.receiptAction)) {
            int i3 = FlutterError + 65;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.receipts, receiptVOSections.receipts)) {
            int i5 = FlutterError + 39;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.itemsToShow == receiptVOSections.itemsToShow) {
            return !(Intrinsics.areEqual(this.headerImage, receiptVOSections.headerImage) ^ true);
        }
        int i7 = IsEnabledMessageCompanion + 33;
        FlutterError = i7 % 128;
        return i7 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final ReceiptVOSections copy(ReceiptVOStatus status, ReceiptVOInfo info, ReceiptVOAction receiptAction, List<Receipt> receipts, int itemsToShow, ReceiptVOHeaderImage headerImage) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(receipts, "");
        ReceiptVOSections receiptVOSections = new ReceiptVOSections(status, info, receiptAction, receipts, itemsToShow, headerImage);
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return receiptVOSections;
    }

    public final ReceiptVOHeaderImage component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVOHeaderImage receiptVOHeaderImage = this.headerImage;
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return receiptVOHeaderImage;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.itemsToShow;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final List<Receipt> component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<Receipt> list = this.receipts;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReceiptVOSections> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOSections[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 5;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ReceiptVOSections[] receiptVOSectionsArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessage + 11;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return receiptVOSectionsArrColorUtilsCompanion;
            }
            throw null;
        }

        private static ReceiptVOSections[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 21;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            ReceiptVOSections[] receiptVOSectionsArr = new ReceiptVOSections[i];
            int i6 = i4 + 123;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 65 / 0;
            }
            return receiptVOSectionsArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVOSections createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ReceiptVOSections receiptVOSectionsFlutterError = FlutterError(parcel);
            int i4 = IsEnabledMessage + 65;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 52 / 0;
            }
            return receiptVOSectionsFlutterError;
        }

        private static ReceiptVOSections FlutterError(Parcel parcel) {
            ReceiptVOStatus receiptVOStatusCreateFromParcel;
            ReceiptVOInfo receiptVOInfoCreateFromParcel;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ReceiptVOHeaderImage receiptVOHeaderImageCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                receiptVOStatusCreateFromParcel = null;
            } else {
                receiptVOStatusCreateFromParcel = ReceiptVOStatus.CREATOR.createFromParcel(parcel);
                int i2 = IsEnabledMessage + 73;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
            }
            ReceiptVOStatus receiptVOStatus = receiptVOStatusCreateFromParcel;
            if (parcel.readInt() == 0) {
                receiptVOInfoCreateFromParcel = null;
            } else {
                receiptVOInfoCreateFromParcel = ReceiptVOInfo.CREATOR.createFromParcel(parcel);
                int i4 = IsEnabledMessage + 109;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
            ReceiptVOInfo receiptVOInfo = receiptVOInfoCreateFromParcel;
            ReceiptVOAction receiptVOActionCreateFromParcel = parcel.readInt() == 0 ? null : ReceiptVOAction.CREATOR.createFromParcel(parcel);
            int i6 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i6);
            int i7 = 0;
            while (i7 != i6) {
                arrayList.add(Receipt.CREATOR.createFromParcel(parcel));
                i7++;
                int i8 = IsEnabledMessage + 17;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }
            ArrayList arrayList2 = arrayList;
            int i10 = parcel.readInt();
            if (parcel.readInt() == 0) {
                int i11 = ColorUtils + 123;
                IsEnabledMessage = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
            } else {
                receiptVOHeaderImageCreateFromParcel = ReceiptVOHeaderImage.CREATOR.createFromParcel(parcel);
            }
            return new ReceiptVOSections(receiptVOStatus, receiptVOInfo, receiptVOActionCreateFromParcel, arrayList2, i10, receiptVOHeaderImageCreateFromParcel);
        }
    }

    public final ReceiptVOAction component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ReceiptVOAction receiptVOAction = this.receiptAction;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return receiptVOAction;
    }

    public final ReceiptVOInfo component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ReceiptVOInfo receiptVOInfo = this.info;
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return receiptVOInfo;
    }

    public final ReceiptVOStatus component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReceiptVOSections copy$default(ReceiptVOSections receiptVOSections, ReceiptVOStatus receiptVOStatus, ReceiptVOInfo receiptVOInfo, ReceiptVOAction receiptVOAction, List list, int i, ReceiptVOHeaderImage receiptVOHeaderImage, int i2, Object obj) {
        ReceiptVOStatus receiptVOStatus2;
        int i3 = 2 % 2;
        Object obj2 = null;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 29;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                ReceiptVOStatus receiptVOStatus3 = receiptVOSections.status;
                throw null;
            }
            receiptVOStatus2 = receiptVOSections.status;
            int i6 = i4 + 97;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        } else {
            receiptVOStatus2 = receiptVOStatus;
        }
        if ((i2 & 2) != 0) {
            receiptVOInfo = receiptVOSections.info;
        }
        ReceiptVOInfo receiptVOInfo2 = receiptVOInfo;
        if ((i2 & 4) != 0) {
            receiptVOAction = receiptVOSections.receiptAction;
        }
        ReceiptVOAction receiptVOAction2 = receiptVOAction;
        if ((i2 & 8) != 0) {
            list = receiptVOSections.receipts;
        }
        List list2 = list;
        if ((i2 & 16) != 0) {
            int i8 = FlutterError + 105;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            i = receiptVOSections.itemsToShow;
        }
        int i10 = i;
        if ((i2 & 32) != 0) {
            int i11 = IsEnabledMessageCompanion + 49;
            FlutterError = i11 % 128;
            if (i11 % 2 != 0) {
                ReceiptVOHeaderImage receiptVOHeaderImage2 = receiptVOSections.headerImage;
                obj2.hashCode();
                throw null;
            }
            receiptVOHeaderImage = receiptVOSections.headerImage;
        }
        return receiptVOSections.copy(receiptVOStatus2, receiptVOInfo2, receiptVOAction2, list2, i10, receiptVOHeaderImage);
    }

    public /* synthetic */ ReceiptVOSections(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    static {
        int i = ColorUtilsCompanion + 17;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 43 / 0;
        }
    }
}
