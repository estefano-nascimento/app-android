package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\u00118\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0014R\u0016\u0010\u0010\u001a\u00020'8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010("}, d2 = {"Lbr/com/xp/components/XPNotify;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "p0", "", "IsEnabledMessageCompanion", "(I)V", "textColor", "setTextColor", "()V", "FlutterError", "", "text", "setText", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "textViewValue", "Landroid/widget/TextView;", "getTextViewValue", "()Landroid/widget/TextView;", "setTextViewValue", "(Landroid/widget/TextView;)V", TtmlNode.RUBY_CONTAINER, "Landroid/widget/LinearLayout;", "getContainer", "()Landroid/widget/LinearLayout;", "setContainer", "(Landroid/widget/LinearLayout;)V", "mText", "Ljava/lang/String;", "getMText", "()Ljava/lang/String;", "setMText", "Landroid/view/View;", "Landroid/view/View;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPNotify extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private View FlutterError;
    private LinearLayout container;
    private String mText;
    private TextView textViewValue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPNotify(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ReportDrawnKtReportDrawnAfter11, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ContextAwareHelper);
        if (string == null) {
            int i = ColorUtilsCompanion + 5;
            FlutterError = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
            string = "";
        }
        this.mText = string;
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ReportDrawnKtReportDrawnWhen11invokeinlinedonDispose2, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.ReportDrawnKtReportDrawnAfter2, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.ICustomTabsCallbackStubProxy, (ViewGroup) this, true);
        this.textViewValue = (TextView) findViewById(R.id.MediaBrowserCompatItemCallback);
        this.FlutterError = findViewById(R.id.ICustomTabsCallbackStubProxy);
        this.container = (LinearLayout) findViewById(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.textViewValue.setText(this.mText);
        IsEnabledMessageCompanion();
        setTextColor(color);
        IsEnabledMessageCompanion(color2);
        int i4 = FlutterError + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.setBackgroundColor(p0);
            throw null;
        }
        this.FlutterError.setBackgroundColor(p0);
        int i3 = ColorUtilsCompanion + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setTextColor(int textColor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.textViewValue.setTextColor(textColor);
        int i4 = ColorUtilsCompanion + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.container.animate();
        viewPropertyAnimatorAnimate.alpha(1.0f);
        viewPropertyAnimatorAnimate.start();
        int i4 = ColorUtilsCompanion + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        float f;
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewPropertyAnimatorAnimate = this.container.animate();
            f = 1.0f;
        } else {
            viewPropertyAnimatorAnimate = this.container.animate();
            f = 0.0f;
        }
        viewPropertyAnimatorAnimate.alpha(f);
        viewPropertyAnimatorAnimate.start();
        int i3 = ColorUtilsCompanion + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void setText(String text) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(text, "");
            this.mText = text;
            this.textViewValue.setText(text);
            IsEnabledMessageCompanion();
            return;
        }
        Intrinsics.checkNotNullParameter(text, "");
        this.mText = text;
        this.textViewValue.setText(text);
        IsEnabledMessageCompanion();
        int i3 = 28 / 0;
    }

    public final void setTextViewValue(TextView textView) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(textView, "");
        this.textViewValue = textView;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
    }

    public final void setMText(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.mText = str;
        if (i3 == 0) {
            int i4 = 97 / 0;
        }
    }

    public final void setContainer(LinearLayout linearLayout) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(linearLayout, "");
        this.container = linearLayout;
        int i4 = FlutterError + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TextView getTextViewValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        TextView textView = this.textViewValue;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return textView;
        }
        throw null;
    }

    public final String getMText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.mText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LinearLayout getContainer() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        LinearLayout linearLayout = this.container;
        int i4 = i2 + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return linearLayout;
    }
}
