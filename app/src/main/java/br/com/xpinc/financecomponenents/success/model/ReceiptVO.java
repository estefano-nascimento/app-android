package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOSections;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOText;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u0000 22\u00020\u0001:\u000223B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0012\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JF\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\"\u0010\u001dJ\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010\u0015J\u001d\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001b¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b0\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b\n\u0010\u0018"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "text", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "sections", "", "screenView", "identification", "", "isChurn", "<init>", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;Ljava/lang/String;Ljava/lang/String;Z)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO$Builder;", "builder", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO$Builder;)V", "component1", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "component2", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "component3", "()Ljava/lang/String;", "component4", "component5", "()Z", "copy", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "getText", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "getSections", "Ljava/lang/String;", "getScreenView", "getIdentification", "Z", "Companion", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReceiptVO implements Parcelable {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String identification;
    private final boolean isChurn;
    private final String screenView;
    private final ReceiptVOSections sections;
    private final ReceiptVOText text;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ReceiptVO> CREATOR = new Creator();

    public ReceiptVO(ReceiptVOText receiptVOText, ReceiptVOSections receiptVOSections, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(receiptVOText, "");
        Intrinsics.checkNotNullParameter(receiptVOSections, "");
        this.text = receiptVOText;
        this.sections = receiptVOSections;
        this.screenView = str;
        this.identification = str2;
        this.isChurn = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ReceiptVO(ReceiptVOText receiptVOText, ReceiptVOSections receiptVOSections, String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        String str4 = (i & 4) != 0 ? null : str;
        if ((i & 8) != 0) {
            int i2 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str3 = null;
        } else {
            str3 = str2;
        }
        if ((i & 16) != 0) {
            int i4 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i4 % 128;
            z = i4 % 2 != 0;
        }
        this(receiptVOText, receiptVOSections, str4, str3, z);
    }

    private ReceiptVO(Builder builder) {
        this(builder.getText(), builder.getSections(), builder.getScreenView(), builder.getIdentification(), builder.isChurn());
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ&\u0010\u0011\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0011\u0010\nJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010)\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\"\u0010-\u001a\u00020,8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/\"\u0004\b0\u00101"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO$Builder;", "", "<init>", "()V", "Lkotlin/Function1;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections$Builder;", "", "Lkotlin/ExtensionFunctionType;", "block", "withSections", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "", "id", "(Lkotlin/jvm/functions/Function0;)V", "withScreenView", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText$Builder;", "usingAs", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "text", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "getText", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;", "setText", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOText;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "sections", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "getSections", "()Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;", "setSections", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOSections;)V", "screenView", "Ljava/lang/String;", "getScreenView", "()Ljava/lang/String;", "setScreenView", "(Ljava/lang/String;)V", "identification", "getIdentification", "setIdentification", "", "isChurn", "Z", "()Z", "setChurn", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private String identification;
        private boolean isChurn;
        private String screenView;
        public ReceiptVOSections sections;
        public ReceiptVOText text;

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
            r1 = br.com.xpinc.financecomponenents.success.model.ReceiptVO.Builder.ColorUtilsCompanion + 29;
            br.com.xpinc.financecomponenents.success.model.ReceiptVO.Builder.ColorUtils = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r1 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            if (r1 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final br.com.xpinc.financecomponenents.success.model.ReceiptVOText getText() {
            /*
                r3 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.financecomponenents.success.model.ReceiptVO.Builder.ColorUtils
                int r1 = r1 + 57
                int r2 = r1 % 128
                br.com.xpinc.financecomponenents.success.model.ReceiptVO.Builder.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L16
                br.com.xpinc.financecomponenents.success.model.ReceiptVOText r1 = r3.text
                r2 = 3
                int r2 = r2 / 0
                if (r1 == 0) goto L1b
                goto L1a
            L16:
                br.com.xpinc.financecomponenents.success.model.ReceiptVOText r1 = r3.text
                if (r1 == 0) goto L1b
            L1a:
                return r1
            L1b:
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                int r1 = br.com.xpinc.financecomponenents.success.model.ReceiptVO.Builder.ColorUtilsCompanion
                int r1 = r1 + 29
                int r2 = r1 % 128
                br.com.xpinc.financecomponenents.success.model.ReceiptVO.Builder.ColorUtils = r2
                int r1 = r1 % r0
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.success.model.ReceiptVO.Builder.getText():br.com.xpinc.financecomponenents.success.model.ReceiptVOText");
        }

        public final ReceiptVOSections getSections() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 83;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ReceiptVOSections receiptVOSections = this.sections;
            if (receiptVOSections != null) {
                return receiptVOSections;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtilsCompanion + 53;
            ColorUtils = i4 % 128;
            Object obj = null;
            if (i4 % 2 == 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }

        public final void withSections(Function1<? super ReceiptVOSections.Builder, Unit> block) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(block, "");
            ReceiptVOSections.Companion companion = ReceiptVOSections.INSTANCE;
            ReceiptVOSections.Builder builder = new ReceiptVOSections.Builder();
            block.invoke(builder);
            setSections(builder.build());
            int i2 = ColorUtils + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        public final void id(Function0<String> block) {
            int i = 2 % 2;
            int i2 = ColorUtils + 37;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(block, "");
                this.identification = block.invoke();
            } else {
                Intrinsics.checkNotNullParameter(block, "");
                this.identification = block.invoke();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public final void withScreenView(Function0<String> block) {
            int i = 2 % 2;
            int i2 = ColorUtils + 45;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(block, "");
            this.screenView = block.invoke();
            int i4 = ColorUtilsCompanion + 71;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void usingAs(Function1<? super ReceiptVOText.Builder, Unit> block) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(block, "");
            ReceiptVOText.Builder builder = new ReceiptVOText.Builder();
            block.invoke(builder);
            setText(builder.build());
            int i2 = ColorUtilsCompanion + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        public final ReceiptVO build() {
            int i = 2 % 2;
            DefaultConstructorMarker defaultConstructorMarker = null;
            ReceiptVO receiptVO = new ReceiptVO(this, defaultConstructorMarker);
            int i2 = ColorUtilsCompanion + 83;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return receiptVO;
            }
            defaultConstructorMarker.hashCode();
            throw null;
        }

        public final void setText(ReceiptVOText receiptVOText) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 35;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(receiptVOText, "");
            this.text = receiptVOText;
            int i4 = ColorUtils + 67;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void setSections(ReceiptVOSections receiptVOSections) {
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(receiptVOSections, "");
            this.sections = receiptVOSections;
            int i4 = ColorUtilsCompanion + 5;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void setScreenView(String str) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 107;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            this.screenView = str;
            if (i4 != 0) {
                throw null;
            }
            int i5 = i3 + 107;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 / 0;
            }
        }

        public final void setIdentification(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            this.identification = str;
            int i5 = i3 + 47;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }

        public final void setChurn(boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtils + 35;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            this.isChurn = z;
            int i5 = i3 + 113;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }

        public final boolean isChurn() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 31;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            boolean z = this.isChurn;
            int i4 = i2 + 99;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return z;
            }
            throw null;
        }

        public final String getScreenView() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.screenView;
            }
            throw null;
        }

        public final String getIdentification() {
            int i = 2 % 2;
            int i2 = ColorUtils + 107;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.identification;
            int i5 = i3 + 99;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        ReceiptVOText receiptVOText = this.text;
        if (i3 == 0) {
            receiptVOText.writeToParcel(dest, flags);
            this.sections.writeToParcel(dest, flags);
            dest.writeString(this.screenView);
            dest.writeString(this.identification);
            dest.writeInt(this.isChurn ? 1 : 0);
            return;
        }
        receiptVOText.writeToParcel(dest, flags);
        this.sections.writeToParcel(dest, flags);
        dest.writeString(this.screenView);
        dest.writeString(this.identification);
        dest.writeInt(this.isChurn ? 1 : 0);
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        ReceiptVOText receiptVOText = this.text;
        ReceiptVOSections receiptVOSections = this.sections;
        String str = this.screenView;
        String str2 = this.identification;
        boolean z = this.isChurn;
        StringBuilder sb = new StringBuilder("ReceiptVO(text=");
        sb.append(receiptVOText);
        sb.append(", sections=");
        sb.append(receiptVOSections);
        sb.append(", screenView=");
        sb.append(str);
        sb.append(", identification=");
        sb.append(str2);
        sb.append(", isChurn=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isChurn() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isChurn;
        int i5 = i3 + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.text.hashCode();
        int iHashCode3 = this.sections.hashCode();
        String str = this.screenView;
        int iHashCode4 = 0;
        if (str == null) {
            int i2 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.identification;
        if (str2 != null) {
            iHashCode4 = str2.hashCode();
            int i3 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + iHashCode4) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isChurn);
    }

    public final ReceiptVOText getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ReceiptVOText receiptVOText = this.text;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return receiptVOText;
        }
        throw null;
    }

    public final ReceiptVOSections getSections() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ReceiptVOSections receiptVOSections = this.sections;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return receiptVOSections;
    }

    public final String getScreenView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.screenView;
        }
        throw null;
    }

    public final String getIdentification() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.identification;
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
        if (!(other instanceof ReceiptVO)) {
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ReceiptVO receiptVO = (ReceiptVO) other;
        if (!Intrinsics.areEqual(this.text, receiptVO.text)) {
            int i4 = IsEnabledMessage + 23;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 69 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.sections, receiptVO.sections) || !Intrinsics.areEqual(this.screenView, receiptVO.screenView)) {
            return false;
        }
        if (Intrinsics.areEqual(this.identification, receiptVO.identification)) {
            return this.isChurn == receiptVO.isChurn;
        }
        int i6 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final ReceiptVO copy(ReceiptVOText text, ReceiptVOSections sections, String screenView, String identification, boolean isChurn) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(sections, "");
        ReceiptVO receiptVO = new ReceiptVO(text, sections, screenView, identification, isChurn);
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return receiptVO;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isChurn;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.identification;
        int i4 = i2 + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ReceiptVO> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            ReceiptVO[] receiptVOArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return receiptVOArrColorUtilsCompanion;
        }

        private static ReceiptVO[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 7;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            ReceiptVO[] receiptVOArr = new ReceiptVO[i];
            int i6 = i3 + 39;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return receiptVOArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ReceiptVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ReceiptVO receiptVOFlutterError = FlutterError(parcel);
            int i4 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 93 / 0;
            }
            return receiptVOFlutterError;
        }

        private static ReceiptVO FlutterError(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ReceiptVOText receiptVOTextCreateFromParcel = ReceiptVOText.CREATOR.createFromParcel(parcel);
            ReceiptVOSections receiptVOSectionsCreateFromParcel = ReceiptVOSections.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                int i4 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                z = false;
            }
            ReceiptVO receiptVO = new ReceiptVO(receiptVOTextCreateFromParcel, receiptVOSectionsCreateFromParcel, string, string2, z);
            int i6 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return receiptVO;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.screenView;
        int i4 = i2 + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final ReceiptVOSections component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ReceiptVOSections receiptVOSections = this.sections;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return receiptVOSections;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ReceiptVOText component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ReceiptVOText receiptVOText = this.text;
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return receiptVOText;
    }

    public static /* synthetic */ ReceiptVO copy$default(ReceiptVO receiptVO, ReceiptVOText receiptVOText, ReceiptVOSections receiptVOSections, String str, String str2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            receiptVOText = receiptVO.text;
        }
        ReceiptVOText receiptVOText2 = receiptVOText;
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            receiptVOSections = receiptVO.sections;
        }
        ReceiptVOSections receiptVOSections2 = receiptVOSections;
        if ((i & 4) != 0) {
            str = receiptVO.screenView;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str2 = receiptVO.identification;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            z = receiptVO.isChurn;
        }
        ReceiptVO receiptVOCopy = receiptVO.copy(receiptVOText2, receiptVOSections2, str3, str4, z);
        int i7 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return receiptVOCopy;
        }
        throw null;
    }

    public /* synthetic */ ReceiptVO(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    static {
        int i = ColorUtils + 7;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
