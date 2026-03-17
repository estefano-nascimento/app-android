package br.com.xpinc.financecomponenents.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.FinanceViewBoxInfoBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 12\u00020\u0001:\u00011B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R.\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R.\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R.\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R.\u0010(\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0013\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u0017R.\u0010+\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0013\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R.\u0010.\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfo;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "p0", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewBoxInfoBinding;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewBoxInfoBinding;", "value", "valueText", "Ljava/lang/String;", "getValueText", "()Ljava/lang/String;", "setValueText", "(Ljava/lang/String;)V", "labelText", "getLabelText", "setLabelText", "abbreviation", "getAbbreviation", "setAbbreviation", "Landroid/graphics/drawable/Drawable;", "abbreviationIcon", "Landroid/graphics/drawable/Drawable;", "getAbbreviationIcon", "()Landroid/graphics/drawable/Drawable;", "setAbbreviationIcon", "(Landroid/graphics/drawable/Drawable;)V", "bank", "getBank", "setBank", "agency", "getAgency", "setAgency", "document", "getDocument", "setDocument", "account", "getAccount", "setAccount", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HeaderSummaryInfo extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FinanceViewBoxInfoBinding IsEnabledMessage;
    private String abbreviation;
    private Drawable abbreviationIcon;
    private String account;
    private String agency;
    private String bank;
    private String document;
    private String labelText;
    private String valueText;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HeaderSummaryInfo(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 97;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 83 / 0;
            }
            int i6 = i3 + 5;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i8 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderSummaryInfo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        FinanceViewBoxInfoBinding financeViewBoxInfoBindingIsEnabledMessage = FinanceViewBoxInfoBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(financeViewBoxInfoBindingIsEnabledMessage, "");
        this.IsEnabledMessage = financeViewBoxInfoBindingIsEnabledMessage;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaMetadataCompat1);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setAccount(typedArrayObtainStyledAttributes.getString(R.styleable.MediaMetadataCompatBuilder));
        setAgency(typedArrayObtainStyledAttributes.getString(R.styleable.RatingCompat));
        setBank(typedArrayObtainStyledAttributes.getString(R.styleable.RatingCompatApi19Impl));
        setDocument(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaControllerCallbackDefault));
        setAbbreviation(typedArrayObtainStyledAttributes.getString(R.styleable.RatingCompatStarStyle));
        setAbbreviationIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.RatingCompat1));
        setValueText(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaControllerCallbackStub));
        setLabelText(typedArrayObtainStyledAttributes.getString(R.styleable.RatingCompatStyle));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setValueText(String str) {
        FinanceViewBoxInfoBinding financeViewBoxInfoBinding;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.valueText = str;
            setAbbreviation(ColorUtilsCompanion(str));
            obj.hashCode();
            throw null;
        }
        this.valueText = str;
        setAbbreviation(ColorUtilsCompanion(str));
        if (str != null) {
            int i3 = ColorUtils + 39;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                this.IsEnabledMessage.ToggleMessage.setText(str);
                financeViewBoxInfoBinding = this.IsEnabledMessage;
            } else {
                this.IsEnabledMessage.ToggleMessage.setText(str);
                financeViewBoxInfoBinding = this.IsEnabledMessage;
            }
            financeViewBoxInfoBinding.ToggleMessage.setVisibility(0);
        }
        int i4 = ColorUtils + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setLabelText(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.labelText = str;
            throw null;
        }
        this.labelText = str;
        if (str != null) {
            this.IsEnabledMessage.ToggleMessageCompanion.setText(str);
        }
        int i3 = ColorUtils + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setAbbreviation(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.abbreviation = str;
            obj.hashCode();
            throw null;
        }
        this.abbreviation = str;
        FinanceViewBoxInfoBinding financeViewBoxInfoBinding = this.IsEnabledMessage;
        String str2 = str;
        if (str2 != null) {
            int i4 = i2 + 11;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (str2.length() != 0) {
                int i6 = ColorUtilsCompanion + 21;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    financeViewBoxInfoBinding.WakelockPlusApiCompanion.setText(this.abbreviation);
                    financeViewBoxInfoBinding.WakelockPlusApiCompanion.setVisibility(1);
                    financeViewBoxInfoBinding.WakelockPlusApi.setVisibility(54);
                    return;
                } else {
                    financeViewBoxInfoBinding.WakelockPlusApiCompanion.setText(this.abbreviation);
                    financeViewBoxInfoBinding.WakelockPlusApiCompanion.setVisibility(0);
                    financeViewBoxInfoBinding.WakelockPlusApi.setVisibility(8);
                    return;
                }
            }
        }
        financeViewBoxInfoBinding.WakelockPlusApiCompanion.setVisibility(0);
        int i7 = ColorUtils + 19;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setAbbreviationIcon(Drawable drawable) {
        int i = 2 % 2;
        this.abbreviationIcon = drawable;
        FinanceViewBoxInfoBinding financeViewBoxInfoBinding = this.IsEnabledMessage;
        if (drawable == null) {
            financeViewBoxInfoBinding.WakelockPlusApi.setVisibility(8);
            int i2 = ColorUtils + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = ColorUtilsCompanion + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        financeViewBoxInfoBinding.WakelockPlusApi.setImageDrawable(this.abbreviationIcon);
        financeViewBoxInfoBinding.WakelockPlusApi.setVisibility(0);
        financeViewBoxInfoBinding.WakelockPlusApiCompanion.setVisibility(8);
    }

    public final void setBank(String str) {
        int i = 2 % 2;
        this.bank = str;
        if (str != null) {
            FinanceViewBoxInfoBinding financeViewBoxInfoBinding = this.IsEnabledMessage;
            if (str.length() > 0) {
                int i2 = ColorUtilsCompanion + 41;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                financeViewBoxInfoBinding.IsEnabledMessageCompanion.setText(this.bank);
                financeViewBoxInfoBinding.IsEnabledMessageCompanion.setVisibility(0);
            }
        }
        int i4 = ColorUtilsCompanion + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setAgency(String str) {
        int i = 2 % 2;
        this.agency = str;
        if (str != null) {
            FinanceViewBoxInfoBinding financeViewBoxInfoBinding = this.IsEnabledMessage;
            if (str.length() > 0) {
                int i2 = ColorUtils + 79;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                financeViewBoxInfoBinding.ColorUtils.setVisibility(0);
                financeViewBoxInfoBinding.ColorUtils.setText(getContext().getString(R.string.ICustomTabsService, this.agency));
            }
        }
        int i4 = ColorUtils + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c A[PHI: r1
      0x004c: PHI (r1v8 com.xpinc.soma.typography.SomaTextView) = (r1v5 com.xpinc.soma.typography.SomaTextView), (r1v9 com.xpinc.soma.typography.SomaTextView) binds: [B:12:0x004a, B:9:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setDocument(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtils
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r8.document = r9
            if (r9 == 0) goto L70
            br.com.xpinc.financecomponenents.databinding.FinanceViewBoxInfoBinding r1 = r8.IsEnabledMessage
            r2 = r9
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r3 = r2.length()
            if (r3 <= 0) goto L70
            int r3 = br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtilsCompanion
            int r3 = r3 + 45
            int r4 = r3 % 128
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtils = r4
            int r3 = r3 % r0
            r4 = 1
            r5 = 0
            java.lang.String r6 = ":"
            r7 = 0
            if (r3 == 0) goto L3c
            com.xpinc.soma.typography.SomaTextView r3 = r1.Messages_gKt
            r3.setVisibility(r7)
            com.xpinc.soma.typography.SomaTextView r1 = r1.Messages_gKt
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r3 = 4
            boolean r2 = kotlin.text.StringsKt.contains$default(r2, r6, r7, r3, r5)
            if (r2 == 0) goto L4c
            goto L5d
        L3c:
            com.xpinc.soma.typography.SomaTextView r3 = r1.Messages_gKt
            r3.setVisibility(r7)
            com.xpinc.soma.typography.SomaTextView r1 = r1.Messages_gKt
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r2 = kotlin.text.StringsKt.contains$default(r2, r6, r7, r0, r5)
            r2 = r2 ^ r4
            if (r2 == 0) goto L5d
        L4c:
            android.content.Context r2 = r8.getContext()
            int r3 = br.com.xpinc.financecomponenents.R.string.ICustomTabsServiceDefault
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r7] = r9
            java.lang.String r9 = r2.getString(r3, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
        L5d:
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            r1.setText(r9)
            int r9 = br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtilsCompanion
            int r9 = r9 + 53
            int r1 = r9 % 128
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtils = r1
            int r9 = r9 % r0
            if (r9 == 0) goto L70
            r9 = 3
            int r9 = r9 / 5
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.setDocument(java.lang.String):void");
    }

    public final void setAccount(String str) {
        int i = 2 % 2;
        this.account = str;
        if (str != null) {
            int i2 = ColorUtils + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            FinanceViewBoxInfoBinding financeViewBoxInfoBinding = this.IsEnabledMessage;
            if (str.length() > 0) {
                int i4 = ColorUtils + 19;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                financeViewBoxInfoBinding.ColorUtilsCompanion.setVisibility(0);
                financeViewBoxInfoBinding.ColorUtilsCompanion.setText(getContext().getString(R.string.ICustomTabsCallback_Parcel, this.account));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0019 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String ColorUtilsCompanion(java.lang.String r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtilsCompanion
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = "-"
            if (r1 == 0) goto L17
            r1 = 64
            int r1 = r1 / r2
            if (r10 == 0) goto L5d
            goto L19
        L17:
            if (r10 == 0) goto L5d
        L19:
            r4 = r10
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Throwable -> L4f
            r10 = 1
            java.lang.String[] r5 = new java.lang.String[r10]     // Catch: java.lang.Throwable -> L4f
            java.lang.String r10 = " "
            r5[r2] = r10     // Catch: java.lang.Throwable -> L4f
            r6 = 0
            r7 = 0
            r8 = 6
            r9 = 0
            java.util.List r10 = kotlin.text.StringsKt.split$default(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r10)     // Catch: java.lang.Throwable -> L4f
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L4f
            char r1 = kotlin.text.StringsKt.first(r1)     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r10 = kotlin.collections.CollectionsKt.last(r10)     // Catch: java.lang.Throwable -> L4f
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10     // Catch: java.lang.Throwable -> L4f
            char r10 = kotlin.text.StringsKt.first(r10)     // Catch: java.lang.Throwable -> L4f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
            r2.<init>()     // Catch: java.lang.Throwable -> L4f
            r2.append(r1)     // Catch: java.lang.Throwable -> L4f
            r2.append(r10)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r10 = r2.toString()     // Catch: java.lang.Throwable -> L4f
            goto L50
        L4f:
            r10 = r3
        L50:
            if (r10 != 0) goto L5c
            int r10 = br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtilsCompanion
            int r10 = r10 + 117
            int r1 = r10 % 128
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtils = r1
            int r10 = r10 % r0
            goto L5d
        L5c:
            r3 = r10
        L5d:
            int r10 = br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtilsCompanion
            int r10 = r10 + 73
            int r1 = r10 % 128
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtils = r1
            int r10 = r10 % r0
            if (r10 != 0) goto L69
            return r3
        L69:
            r10 = 0
            r10.hashCode()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.ColorUtilsCompanion(java.lang.String):java.lang.String");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfo$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfo;", "p0", "Landroid/graphics/drawable/Drawable;", "p1", "", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfo;Landroid/graphics/drawable/Drawable;)V", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfo;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @BindingAdapter({"abbreviationIcon"})
        @JvmStatic
        public static void ColorUtils(HeaderSummaryInfo p0, Drawable p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = ColorUtilsCompanion + 123;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                p0.setAbbreviationIcon(p1);
            }
        }

        @BindingAdapter({"headerValueText"})
        @JvmStatic
        public static void ColorUtilsCompanion(HeaderSummaryInfo p0, String p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                p0.setValueText(p1);
            }
            int i3 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 19 / 0;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String getValueText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.valueText;
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLabelText() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.labelText;
        int i5 = i2 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBank() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bank;
        }
        throw null;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.agency;
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return str;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
        return str;
    }

    public final Drawable getAbbreviationIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Drawable drawable = this.abbreviationIcon;
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return drawable;
        }
        throw null;
    }

    public final String getAbbreviation() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.abbreviation;
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @BindingAdapter({"headerValueText"})
    @JvmStatic
    public static final void setHeaderValueText(HeaderSummaryInfo headerSummaryInfo, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtilsCompanion(headerSummaryInfo, str);
        if (i3 == 0) {
            throw null;
        }
    }

    @BindingAdapter({"abbreviationIcon"})
    @JvmStatic
    public static final void setAbbreviationIcon(HeaderSummaryInfo headerSummaryInfo, Drawable drawable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(headerSummaryInfo, drawable);
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        int i5 = ColorUtilsCompanion + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 40 / 0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderSummaryInfo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderSummaryInfo(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = FlutterError + 77;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
