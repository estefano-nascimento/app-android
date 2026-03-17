package br.com.xpinc.mobile.soma.labelvalue;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpLabelValueBinding;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(level = DeprecationLevel.WARNING, message = "Use SomaXpInfoSheetView instead")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c"}, d2 = {"Lbr/com/xpinc/mobile/soma/labelvalue/SomaXpLabelValueView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "attrs", "ignoreThemeAttr", "", "setupTheme", "(Landroid/util/AttributeSet;Z)V", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpLabelValueBinding;", "ColorUtils", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpLabelValueBinding;", "ColorUtilsCompanion", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaXpLabelValueView extends ConstraintLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewSomaXpLabelValueBinding ColorUtilsCompanion;
    private String subtitle;
    private String title;

    public abstract void setupTheme(AttributeSet attrs, boolean ignoreThemeAttr);

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpLabelValueView(Context context, AttributeSet attributeSet, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 37;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 45;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        }
        this(context, attributeSet, i, (i2 & 8) != 0 ? false : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpLabelValueBinding viewSomaXpLabelValueBindingColorUtilsCompanion = ViewSomaXpLabelValueBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpLabelValueBindingColorUtilsCompanion, "");
        this.ColorUtilsCompanion = viewSomaXpLabelValueBindingColorUtilsCompanion;
        this.title = ExtentionsKt.FlutterError(context);
        this.subtitle = ExtentionsKt.FlutterError(context);
        setupTheme(attributeSet, z);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ComponentActivityfullyDrawnReporter21, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityonBackPressedDispatcher2ExternalSyntheticLambda0);
        if (string != null) {
            viewSomaXpLabelValueBindingColorUtilsCompanion.ColorUtilsCompanion.setText(string);
            int i2 = FlutterError + 113;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityfullyDrawnReporter2);
        if (string2 != null) {
            int i5 = FlutterError + 3;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                viewSomaXpLabelValueBindingColorUtilsCompanion.IsEnabledMessageCompanion.setText(string2);
                int i6 = 23 / 0;
            } else {
                viewSomaXpLabelValueBindingColorUtilsCompanion.IsEnabledMessageCompanion.setText(string2);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        int i7 = FlutterError + 71;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.ColorUtilsCompanion.ColorUtilsCompanion.setText(str);
        int i4 = IsEnabledMessageCompanion + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
    }

    public final void setSubtitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.subtitle = str;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setText(str);
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, false, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, false, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpLabelValueView(Context context) {
        this(context, null, 0, false, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
