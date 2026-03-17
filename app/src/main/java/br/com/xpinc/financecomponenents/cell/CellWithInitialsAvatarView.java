package br.com.xpinc.financecomponenents.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.FinanceViewCellListWithInitialsAvatarBinding;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000b\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u0010R*\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u0010R*\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010$\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R*\u0010'\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/CellWithInitialsAvatarView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "ColorUtilsCompanion", "()V", "", "url", "setImageFromUrl", "(Ljava/lang/String;)V", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewCellListWithInitialsAvatarBinding;", "FlutterError", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewCellListWithInitialsAvatarBinding;", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "abbreviation", "getAbbreviation", "setAbbreviation", "", "hasAction", "Z", "getHasAction", "()Z", "setHasAction", "(Z)V", "hasDivider", "getHasDivider", "setHasDivider", "icon", "I", "getIcon", "()I", "setIcon", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CellWithInitialsAvatarView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FinanceViewCellListWithInitialsAvatarBinding ColorUtilsCompanion;
    private String abbreviation;
    private boolean hasAction;
    private boolean hasDivider;
    private int icon;
    private String label;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CellWithInitialsAvatarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessage + 35;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessage + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellWithInitialsAvatarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        FinanceViewCellListWithInitialsAvatarBinding financeViewCellListWithInitialsAvatarBindingIsEnabledMessageCompanion = FinanceViewCellListWithInitialsAvatarBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(financeViewCellListWithInitialsAvatarBindingIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = financeViewCellListWithInitialsAvatarBindingIsEnabledMessageCompanion;
        this.label = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.abbreviation = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IPostMessageService_Parcel);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ITrustedWebActivityServiceDefault);
        if (string != null) {
            setLabel(string);
            int i2 = ColorUtils + 121;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 5 % 4;
            } else {
                int i4 = 2 % 2;
            }
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.IPostMessageServiceStubProxy);
        if (string2 != null) {
            int i5 = IsEnabledMessage + 97;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                setAbbreviation(string2);
                throw null;
            }
            setAbbreviation(string2);
            int i6 = 2 % 2;
        }
        setHasAction(typedArrayObtainStyledAttributes.getBoolean(R.styleable.ITrustedWebActivityCallbackDefault, false));
        setHasDivider(typedArrayObtainStyledAttributes.getBoolean(R.styleable.IPostMessageServiceStub, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.ColorUtilsCompanion.IsEnabledMessage.setText(this.label);
        int i4 = ColorUtils + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAbbreviation(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.abbreviation = str;
        this.ColorUtilsCompanion.FlutterError.setText(str);
        this.ColorUtilsCompanion.FlutterError.setVisibility(0);
        ColorUtilsCompanion();
        int i4 = ColorUtils + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002a A[PHI: r1
      0x002a: PHI (r1v6 android.graphics.drawable.Drawable) = (r1v5 android.graphics.drawable.Drawable), (r1v12 android.graphics.drawable.Drawable) binds: [B:23:0x0028, B:20:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.cell.CellWithInitialsAvatarView.IsEnabledMessage
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.cell.CellWithInitialsAvatarView.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1e
            android.content.Context r1 = r5.getContext()
            int r2 = br.com.xpinc.financecomponenents.R.drawable.ColorUtilsCompanion
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r2)
            r2 = 3
            int r2 = r2 / 0
            if (r1 == 0) goto L45
            goto L2a
        L1e:
            android.content.Context r1 = r5.getContext()
            int r2 = br.com.xpinc.financecomponenents.R.drawable.ColorUtilsCompanion
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r1, r2)
            if (r1 == 0) goto L45
        L2a:
            android.content.Context r2 = r5.getContext()
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            int r3 = br.com.xpinc.financecomponenents.R.attr.WakelockPlusApi
            int r2 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r2, r3)
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuffColorFilter r4 = new android.graphics.PorterDuffColorFilter
            r4.<init>(r2, r3)
            android.graphics.ColorFilter r4 = (android.graphics.ColorFilter) r4
            r1.setColorFilter(r4)
        L45:
            br.com.xpinc.financecomponenents.databinding.FinanceViewCellListWithInitialsAvatarBinding r2 = r5.ColorUtilsCompanion
            android.widget.ImageView r2 = r2.ColorUtilsCompanion
            r2.setImageDrawable(r1)
            int r1 = br.com.xpinc.financecomponenents.cell.CellWithInitialsAvatarView.ColorUtils
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.cell.CellWithInitialsAvatarView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L5b
            r0 = 92
            int r0 = r0 / 0
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.cell.CellWithInitialsAvatarView.ColorUtilsCompanion():void");
    }

    public final void setHasAction(boolean z) {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.hasAction = z;
        ImageView imageView = this.ColorUtilsCompanion.ColorUtils;
        if (z) {
            int i5 = ColorUtils + 119;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public final void setHasDivider(boolean z) {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.hasDivider = z;
        View view = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
        if (z) {
            int i5 = IsEnabledMessage + 21;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void setIcon(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 113;
        ColorUtils = i3 % 128;
        Integer num = null;
        if (i3 % 2 != 0) {
            this.icon = i;
            Integer.valueOf(i).intValue();
            num.hashCode();
            throw null;
        }
        this.icon = i;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() == 0) {
            int i4 = ColorUtils + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            num = numValueOf;
        }
        if (num != null) {
            int i6 = ColorUtils + 53;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            this.ColorUtilsCompanion.FlutterError.setVisibility(8);
            this.ColorUtilsCompanion.ColorUtilsCompanion.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
        }
    }

    public final void setImageFromUrl(String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(url, "");
        final FinanceViewCellListWithInitialsAvatarBinding financeViewCellListWithInitialsAvatarBinding = this.ColorUtilsCompanion;
        Picasso.IsEnabledMessage().ColorUtils(url).IsEnabledMessage(financeViewCellListWithInitialsAvatarBinding.ColorUtilsCompanion, new Callback() { // from class: br.com.xpinc.financecomponenents.cell.CellWithInitialsAvatarView$setImageFromUrl$1$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.squareup.picasso.Callback
            public final void ColorUtilsCompanion() {
                SomaTextView somaTextView;
                int i2;
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    somaTextView = financeViewCellListWithInitialsAvatarBinding.FlutterError;
                    i2 = 1;
                } else {
                    somaTextView = financeViewCellListWithInitialsAvatarBinding.FlutterError;
                    i2 = 8;
                }
                somaTextView.setVisibility(i2);
                ImageViewCompat.IsEnabledMessage(financeViewCellListWithInitialsAvatarBinding.ColorUtilsCompanion, null);
            }

            @Override // com.squareup.picasso.Callback
            public final void IsEnabledMessage(Exception p0) {
                SomaTextView somaTextView;
                int i2;
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 31;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    somaTextView = financeViewCellListWithInitialsAvatarBinding.FlutterError;
                    i2 = 1;
                } else {
                    somaTextView = financeViewCellListWithInitialsAvatarBinding.FlutterError;
                    i2 = 0;
                }
                somaTextView.setVisibility(i2);
                int i5 = IsEnabledMessageCompanion + 71;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        return str;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.icon;
        int i6 = i2 + 19;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean getHasDivider() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.hasDivider;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean getHasAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasAction;
        int i5 = i2 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return z;
    }

    public final String getAbbreviation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.abbreviation;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellWithInitialsAvatarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CellWithInitialsAvatarView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
