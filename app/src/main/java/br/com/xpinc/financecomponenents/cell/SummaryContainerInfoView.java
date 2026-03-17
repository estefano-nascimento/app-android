package br.com.xpinc.financecomponenents.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.SummaryContainerInfoBinding;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R.\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R.\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R.\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\"\u0010\"\u001a\u00020!8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/SummaryContainerInfoView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "p0", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "Lbr/com/xpinc/financecomponenents/databinding/SummaryContainerInfoBinding;", "FlutterError", "Lbr/com/xpinc/financecomponenents/databinding/SummaryContainerInfoBinding;", "value", "valueText", "Ljava/lang/String;", "getValueText", "()Ljava/lang/String;", "setValueText", "(Ljava/lang/String;)V", "abbreviation", "getAbbreviation", "setAbbreviation", "bank", "getBank", "setBank", "document", "getDocument", "setDocument", "", "removeLabelDocument", "Z", "getRemoveLabelDocument", "()Z", "setRemoveLabelDocument", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SummaryContainerInfoView extends LinearLayout {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final SummaryContainerInfoBinding FlutterError;
    private String abbreviation;
    private String bank;
    private String document;
    private boolean removeLabelDocument;
    private String valueText;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SummaryContainerInfoView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryContainerInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SummaryContainerInfoBinding summaryContainerInfoBindingIsEnabledMessage = SummaryContainerInfoBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(summaryContainerInfoBindingIsEnabledMessage, "");
        this.FlutterError = summaryContainerInfoBindingIsEnabledMessage;
        this.valueText = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.abbreviation = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.bank = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.document = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OnBackPressedDispatcher1);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBank(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcher));
        setDocument(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcher2));
        setAbbreviation(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcher3));
        setValueText(typedArrayObtainStyledAttributes.getString(R.styleable.setEnabledChangedCallbackactivity_release));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setValueText(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.valueText = str;
            this.FlutterError.IsEnabledMessageCompanion.setText(this.valueText);
            setAbbreviation(ColorUtils(str));
            throw null;
        }
        this.valueText = str;
        this.FlutterError.IsEnabledMessageCompanion.setText(this.valueText);
        setAbbreviation(ColorUtils(str));
        int i3 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 44 / 0;
        }
    }

    public final void setAbbreviation(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.abbreviation = str;
        this.FlutterError.ToggleMessageCompanion.setText(this.abbreviation);
        int i4 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
    }

    public final void setBank(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.bank = str;
        this.FlutterError.IsEnabledMessage.setText(this.bank);
        int i4 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setDocument(String str) {
        String str2;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.document = str;
        SomaTextView somaTextView = this.FlutterError.ColorUtils;
        if (this.removeLabelDocument) {
            str2 = this.document;
        } else {
            String string = getContext().getString(R.string.ICustomTabsServiceDefault, this.document);
            int i4 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 % 2;
            }
            str2 = string;
        }
        somaTextView.setText(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b A[Catch: all -> 0x007e, PHI: r9
      0x005b: PHI (r9v11 java.lang.String) = (r9v10 java.lang.String), (r9v18 java.lang.String) binds: [B:22:0x0059, B:19:0x0050] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x007e, blocks: (B:4:0x0007, B:9:0x0026, B:11:0x002e, B:17:0x0047, B:23:0x005b, B:21:0x0053, B:25:0x006e), top: B:30:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String ColorUtils(java.lang.String r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            r2 = 0
            if (r9 == 0) goto L1a
            r3 = r9
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Throwable -> L7e
            r9 = 1
            java.lang.String[] r4 = new java.lang.String[r9]     // Catch: java.lang.Throwable -> L7e
            java.lang.String r9 = " "
            r4[r1] = r9     // Catch: java.lang.Throwable -> L7e
            r5 = 0
            r6 = 0
            r7 = 6
            r8 = 0
            java.util.List r9 = kotlin.text.StringsKt.split$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L7e
            goto L1b
        L1a:
            r9 = r2
        L1b:
            if (r9 == 0) goto L39
            int r3 = br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView.IsEnabledMessage
            int r3 = r3 + 49
            int r4 = r3 % 128
            br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            java.lang.Object r3 = kotlin.collections.CollectionsKt.first(r9)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L7e
            if (r3 == 0) goto L39
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Throwable -> L7e
            char r3 = kotlin.text.StringsKt.first(r3)     // Catch: java.lang.Throwable -> L7e
            java.lang.Character r3 = java.lang.Character.valueOf(r3)     // Catch: java.lang.Throwable -> L7e
            goto L3a
        L39:
            r3 = r2
        L3a:
            if (r9 == 0) goto L6e
            int r4 = br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView.IsEnabledMessage
            int r4 = r4 + 49
            int r5 = r4 % 128
            br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L53
            java.lang.Object r9 = kotlin.collections.CollectionsKt.last(r9)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L7e
            r4 = 92
            int r4 = r4 / r1
            if (r9 == 0) goto L6e
            goto L5b
        L53:
            java.lang.Object r9 = kotlin.collections.CollectionsKt.last(r9)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L7e
            if (r9 == 0) goto L6e
        L5b:
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9     // Catch: java.lang.Throwable -> L7e
            char r9 = kotlin.text.StringsKt.first(r9)     // Catch: java.lang.Throwable -> L7e
            java.lang.Character r2 = java.lang.Character.valueOf(r9)     // Catch: java.lang.Throwable -> L7e
            int r9 = br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView.IsEnabledMessageCompanion
            int r9 = r9 + 51
            int r1 = r9 % 128
            br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView.IsEnabledMessage = r1
            int r9 = r9 % r0
        L6e:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            r9.<init>()     // Catch: java.lang.Throwable -> L7e
            r9.append(r3)     // Catch: java.lang.Throwable -> L7e
            r9.append(r2)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L7e
            goto L80
        L7e:
            java.lang.String r9 = "-"
        L80:
            int r1 = br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView.IsEnabledMessage
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView.ColorUtils(java.lang.String):java.lang.String");
    }

    public final void setRemoveLabelDocument(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.removeLabelDocument = z;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
    }

    public final String getValueText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.valueText;
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 99 / 0;
        }
        return str;
    }

    public final boolean getRemoveLabelDocument() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.removeLabelDocument;
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return z;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.document;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBank() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bank;
        int i4 = i2 + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAbbreviation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.abbreviation;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SummaryContainerInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SummaryContainerInfoView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
