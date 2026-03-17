package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000e¢\u0006\u0004\b%\u0010&J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010&R\u0011\u0010*\u001a\u00020'8\u0006¢\u0006\u0006\n\u0004\b(\u0010)R\u0011\u0010(\u001a\u00020+8\u0006¢\u0006\u0006\n\u0004\b,\u0010-R\u0011\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\u0006\n\u0004\b*\u0010.R.\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0010"}, d2 = {"Lbr/com/xp/components/XPTagsFilterButton;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "Lbr/com/xp/components/XPFilterInvestment;", "p2", "<init>", "(Landroid/content/Context;Lbr/com/xp/components/XPFilterInvestment;)V", "Lkotlin/Pair;", "", "", "buttonValue", "", "setButtonValue", "(Lkotlin/Pair;)V", "Landroid/view/View;", "IsEnabledMessageCompanion", "(Landroid/view/View;)V", "", "underColor", "setUnderbarColor", "(I)V", TtmlNode.ATTR_TTS_COLOR, "setButtonTextColor", "", "buttonTextSize", "setButtonTextSize", "(F)V", "string", "setButtonText", "(Ljava/lang/String;)V", "", "boolean", "setEnabled", "(Z)V", "setDisabled", "()V", "Landroid/widget/TextView;", "ColorUtilsCompanion", "Landroid/widget/TextView;", "ColorUtils", "Landroid/widget/ImageView;", "FlutterError", "Landroid/widget/ImageView;", "Landroid/view/View;", "mValue", "Lkotlin/Pair;", "getMValue", "()Lkotlin/Pair;", "setMValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPTagsFilterButton extends RelativeLayout {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final View IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextView ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ImageView ColorUtilsCompanion;
    private Pair<String, Double> mValue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPTagsFilterButton(Context context, final XPFilterInvestment xPFilterInvestment) {
        super(context, null);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(xPFilterInvestment, "");
        this.mValue = new Pair<>("", Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R.styleable.ActivityResultCallerLauncherresultContract2, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultLauncherKt);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultCallerLauncherresultContract21, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.ActivityResultKt, 16.0f);
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.ColorUtils, (ViewGroup) this, true);
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "");
        TextView textView = (TextView) ((ViewGroup) childAt).getChildAt(0).findViewById(R.id.MediaBrowserCompatCallbackHandler);
        this.ColorUtils = textView;
        View childAt2 = getChildAt(0);
        Intrinsics.checkNotNull(childAt2, "");
        ImageView imageView = (ImageView) ((ViewGroup) childAt2).getChildAt(2).findViewById(R.id.ICustomTabsServiceDefault);
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessageCompanion = getChildAt(0).findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi213);
        if (string == null) {
            int i = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 4 % 5;
            } else {
                int i3 = 2 % 2;
            }
        } else {
            str = string;
        }
        setButtonText(str);
        setButtonTextSize(f);
        setUnderbarColor(color);
        IsEnabledMessageCompanion(this);
        textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        textView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPTagsFilterButton$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 67;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                XPTagsFilterButton.$r8$lambda$Aen6ZFbj01n1afsizOVvJEjKKiE(xPFilterInvestment, this, view);
                int i7 = FlutterError + 77;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPTagsFilterButton$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                XPTagsFilterButton.m123$r8$lambda$aKOx7r17CLmURfgNclfSYXb9m0(xPFilterInvestment, this, view);
                int i7 = ColorUtilsCompanion + 111;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessageCompanion(XPFilterInvestment xPFilterInvestment, XPTagsFilterButton xPTagsFilterButton) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPFilterInvestment, "");
        Intrinsics.checkNotNullParameter(xPTagsFilterButton, "");
        xPFilterInvestment.ColorUtilsCompanion(xPTagsFilterButton);
        int i4 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(XPFilterInvestment xPFilterInvestment, XPTagsFilterButton xPTagsFilterButton) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPFilterInvestment, "");
        Intrinsics.checkNotNullParameter(xPTagsFilterButton, "");
        xPFilterInvestment.ColorUtilsCompanion(xPTagsFilterButton);
        int i4 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(View p0) {
        int i = 2 % 2;
        p0.setOnTouchListener(new View.OnTouchListener() { // from class: br.com.xp.components.XPTagsFilterButton$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                boolean z$r8$lambda$ZZ10SzXJaQ2CdfEFPC_7sMAmXFI = XPTagsFilterButton.$r8$lambda$ZZ10SzXJaQ2CdfEFPC_7sMAmXFI(this.IsEnabledMessageCompanion, view, motionEvent);
                if (i4 == 0) {
                    int i5 = 83 / 0;
                }
                return z$r8$lambda$ZZ10SzXJaQ2CdfEFPC_7sMAmXFI;
            }
        });
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0019, code lost:
    
        if (r7 != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0023, code lost:
    
        if (r7 != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0025, code lost:
    
        if (r7 != 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0027, code lost:
    
        r7 = br.com.xp.components.XPTagsFilterButton.IsEnabledMessageCompanion + 33;
        br.com.xp.components.XPTagsFilterButton.IsEnabledMessage = r7 % 128;
        r7 = r7 % 2;
        r5.ColorUtils.setAlpha(1.0f);
        r5.IsEnabledMessageCompanion.getBackground().clearColorFilter();
        r5.IsEnabledMessageCompanion.invalidate();
        r6.performClick();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        r5 = br.com.xp.components.XPTagsFilterButton.IsEnabledMessage + 105;
        br.com.xp.components.XPTagsFilterButton.IsEnabledMessageCompanion = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        r5.IsEnabledMessageCompanion.getBackground().setColorFilter(android.graphics.Color.argb(50, 0, 0, 0), android.graphics.PorterDuff.Mode.SRC_ATOP);
        r5.ColorUtils.setAlpha(0.7f);
        r5.ColorUtils.invalidate();
        r5.IsEnabledMessageCompanion.invalidate();
        r5 = br.com.xp.components.XPTagsFilterButton.IsEnabledMessageCompanion + 79;
        br.com.xp.components.XPTagsFilterButton.IsEnabledMessage = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean ColorUtilsCompanion(br.com.xp.components.XPTagsFilterButton r5, android.view.View r6, android.view.MotionEvent r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPTagsFilterButton.IsEnabledMessageCompanion
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xp.components.XPTagsFilterButton.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r7 = r7.getAction()
            if (r7 == 0) goto L53
            goto L25
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r7 = r7.getAction()
            if (r7 == 0) goto L53
        L25:
            if (r7 != r2) goto L48
            int r7 = br.com.xp.components.XPTagsFilterButton.IsEnabledMessageCompanion
            int r7 = r7 + 33
            int r1 = r7 % 128
            br.com.xp.components.XPTagsFilterButton.IsEnabledMessage = r1
            int r7 = r7 % r0
            android.widget.TextView r7 = r5.ColorUtils
            r1 = 1065353216(0x3f800000, float:1.0)
            r7.setAlpha(r1)
            android.view.View r7 = r5.IsEnabledMessageCompanion
            android.graphics.drawable.Drawable r7 = r7.getBackground()
            r7.clearColorFilter()
            android.view.View r5 = r5.IsEnabledMessageCompanion
            r5.invalidate()
            r6.performClick()
        L48:
            int r5 = br.com.xp.components.XPTagsFilterButton.IsEnabledMessage
            int r5 = r5 + 105
            int r6 = r5 % 128
            br.com.xp.components.XPTagsFilterButton.IsEnabledMessageCompanion = r6
            int r5 = r5 % r0
            r2 = r4
            goto L7f
        L53:
            android.view.View r6 = r5.IsEnabledMessageCompanion
            android.graphics.drawable.Drawable r6 = r6.getBackground()
            r7 = 50
            int r7 = android.graphics.Color.argb(r7, r4, r4, r4)
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r6.setColorFilter(r7, r1)
            android.widget.TextView r6 = r5.ColorUtils
            r7 = 1060320051(0x3f333333, float:0.7)
            r6.setAlpha(r7)
            android.widget.TextView r6 = r5.ColorUtils
            r6.invalidate()
            android.view.View r5 = r5.IsEnabledMessageCompanion
            r5.invalidate()
            int r5 = br.com.xp.components.XPTagsFilterButton.IsEnabledMessageCompanion
            int r5 = r5 + 79
            int r6 = r5 % 128
            br.com.xp.components.XPTagsFilterButton.IsEnabledMessage = r6
            int r5 = r5 % r0
        L7f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPTagsFilterButton.ColorUtilsCompanion(br.com.xp.components.XPTagsFilterButton, android.view.View, android.view.MotionEvent):boolean");
    }

    public final void setUnderbarColor(int underColor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.setBackgroundColor(underColor);
        int i4 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtils.setTextColor(i);
        int i5 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setButtonTextSize(float buttonTextSize) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.setTextSize(buttonTextSize);
        int i4 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setButtonText(String string) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(string, "");
        this.ColorUtils.setText(string);
        int i4 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (z) {
            int i5 = i2 + 83;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            setEnabled();
            return;
        }
        setDisabled();
    }

    public final void setDisabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = this.ColorUtils;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        textView.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ColorUtilsCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        setClickable(false);
        int i4 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setEnabled() {
        TextView textView;
        int iIntValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            textView = this.ColorUtils;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            iIntValue = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        } else {
            textView = this.ColorUtils;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            iIntValue = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.IsEnabledMessage)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        }
        textView.setTextColor(iIntValue);
        setClickable(true);
        int i3 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void setMValue(Pair<String, Double> pair) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        this.mValue = pair;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setButtonValue(Pair<String, Double> buttonValue) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(buttonValue, "");
        this.mValue = buttonValue;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Pair<String, Double> getMValue() {
        Pair<String, Double> pair;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            pair = this.mValue;
            int i4 = 79 / 0;
        } else {
            pair = this.mValue;
        }
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void FlutterError(XPFilterInvestment xPFilterInvestment, XPTagsFilterButton xPTagsFilterButton, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(xPFilterInvestment, xPTagsFilterButton);
            } else {
                ColorUtilsCompanion(xPFilterInvestment, xPTagsFilterButton);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(XPFilterInvestment xPFilterInvestment, XPTagsFilterButton xPTagsFilterButton, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(xPFilterInvestment, xPTagsFilterButton);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$aKOx7r17CLmURfgNclfSYXb9-m0 */
    public static /* synthetic */ void m123$r8$lambda$aKOx7r17CLmURfgNclfSYXb9m0(XPFilterInvestment xPFilterInvestment, XPTagsFilterButton xPTagsFilterButton, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPFilterInvestment, xPTagsFilterButton, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ boolean $r8$lambda$ZZ10SzXJaQ2CdfEFPC_7sMAmXFI(XPTagsFilterButton xPTagsFilterButton, View view, MotionEvent motionEvent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(xPTagsFilterButton, view, motionEvent);
        int i4 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ void $r8$lambda$Aen6ZFbj01n1afsizOVvJEjKKiE(XPFilterInvestment xPFilterInvestment, XPTagsFilterButton xPTagsFilterButton, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPFilterInvestment, xPTagsFilterButton, view);
        int i4 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
    }
}
