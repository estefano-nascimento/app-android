package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.XpbigRadioButtonBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0015\u001a\u00020\u001c8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isCheked", "", "setIsChecked", "(Z)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioButtonListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setCustomListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioButtonListener;)V", "", "text", "setText", "(Ljava/lang/String;)V", "FlutterError", "()Z", "Lbr/com/xpinc/stock/widget/databinding/XpbigRadioButtonBinding;", "ColorUtils", "Lbr/com/xpinc/stock/widget/databinding/XpbigRadioButtonBinding;", "IsEnabledMessageCompanion", "Z", "", "I", "IsEnabledMessage", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPBigRadioButtonListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPBigRadioButton extends ConstraintLayout {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private XpbigRadioButtonBinding IsEnabledMessageCompanion;
    private final int FlutterError;
    private XPBigRadioButtonListener IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPBigRadioButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = 200;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultCompanionCREATOR1, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.getData);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ActivityResultCallback, false);
        typedArrayObtainStyledAttributes.recycle();
        this.IsEnabledMessageCompanion = XpbigRadioButtonBinding.FlutterError(LayoutInflater.from(context), this);
        this.ColorUtils = z;
        setIsChecked(z);
        if (string == null) {
            int i = ToggleMessage + 91;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 % 4;
            } else {
                int i3 = 2 % 2;
            }
        } else {
            str = string;
        }
        setText(str);
        this.IsEnabledMessageCompanion.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 37;
                IsEnabledMessage = i5 % 128;
                Object obj = null;
                if (i5 % 2 != 0) {
                    XPBigRadioButton.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                    obj.hashCode();
                    throw null;
                }
                XPBigRadioButton.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                int i6 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i4 = ToggleMessage + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if ((r2 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        r1.FlutterError(r4);
        r4 = 33 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        r1.FlutterError(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        r4.setIsChecked(r4.ColorUtils);
        r4 = br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ColorUtilsCompanion + 45;
        br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ToggleMessage = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if ((r4 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        r4 = null;
        r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        r2 = br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ToggleMessage + 93;
        br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ColorUtilsCompanion = r2 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ColorUtilsCompanion
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButtonListener r1 = r4.IsEnabledMessage
            r2 = 83
            int r2 = r2 / 0
            if (r1 == 0) goto L3a
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButtonListener r1 = r4.IsEnabledMessage
            if (r1 == 0) goto L3a
        L23:
            int r2 = br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ToggleMessage
            int r2 = r2 + 93
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L36
            r1.FlutterError(r4)
            r4 = 33
            int r4 = r4 / 0
            goto L39
        L36:
            r1.FlutterError(r4)
        L39:
            return
        L3a:
            boolean r1 = r4.ColorUtils
            r4.setIsChecked(r1)
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ColorUtilsCompanion
            int r4 = r4 + 45
            int r1 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.ToggleMessage = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L4b
            return
        L4b:
            r4 = 0
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton.IsEnabledMessageCompanion(br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton):void");
    }

    public final void setIsChecked(boolean isCheked) {
        int i = 2 % 2;
        this.ColorUtils = isCheked;
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{ContextCompat.getDrawable(getContext(), R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda1), ContextCompat.getDrawable(getContext(), R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda0)});
        TransitionDrawable transitionDrawable2 = new TransitionDrawable(new Drawable[]{ContextCompat.getDrawable(getContext(), R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda0), ContextCompat.getDrawable(getContext(), R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda1)});
        if (!isCheked) {
            this.IsEnabledMessageCompanion.FlutterError.setBackground(transitionDrawable2);
            transitionDrawable2.startTransition(this.FlutterError);
            this.IsEnabledMessageCompanion.ColorUtils.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.WakelockPlusApiCompanion));
            int i2 = ColorUtilsCompanion + 31;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i3 = ColorUtilsCompanion + 107;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion.FlutterError.setBackground(transitionDrawable);
        transitionDrawable.startTransition(this.FlutterError);
        this.IsEnabledMessageCompanion.ColorUtils.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.Messages_gKt));
    }

    public final void setText(String text) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(text, "");
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(text);
        } else {
            Intrinsics.checkNotNullParameter(text, "");
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(text);
            throw null;
        }
    }

    public final void setCustomListener(XPBigRadioButtonListener listener) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listener, "");
        this.IsEnabledMessage = listener;
        int i4 = ToggleMessage + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.ColorUtils;
        int i4 = i2 + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    private static /* synthetic */ void IsEnabledMessage(XPBigRadioButton xPBigRadioButton, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(xPBigRadioButton);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 49;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(XPBigRadioButton xPBigRadioButton, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPBigRadioButton, view);
        if (i3 == 0) {
            throw null;
        }
    }
}
