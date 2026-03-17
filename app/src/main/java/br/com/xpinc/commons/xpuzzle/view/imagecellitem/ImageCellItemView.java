package br.com.xpinc.commons.xpuzzle.view.imagecellitem;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.commons.xpuzzle.view.R;
import br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding;
import br.com.xpinc.commons.xpuzzle.view.databinding.ViewImageCellItemBinding;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\r\u001a\u00020\u00148CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\"\u0010\u001d\u001a\u00020\u001c8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R.\u0010,\u001a\u0004\u0018\u00010+2\b\u0010$\u001a\u0004\u0018\u00010+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R.\u00102\u001a\u0004\u0018\u00010+2\b\u0010$\u001a\u0004\u0018\u00010+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R.\u00106\u001a\u0004\u0018\u0001052\b\u0010$\u001a\u0004\u0018\u0001058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010<\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0012\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010A\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010\u0012\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@R.\u0010D\u001a\u0004\u0018\u0001052\b\u0010$\u001a\u0004\u0018\u0001058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u00107\u001a\u0004\bE\u00109\"\u0004\bF\u0010;"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/imagecellitem/ImageCellItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "()V", "FlutterError", "IsEnabledMessage", "Landroid/util/AttributeSet;", "I", "ColorUtils", "Landroid/view/LayoutInflater;", "()Landroid/view/LayoutInflater;", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/ViewImageCellItemBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/ViewImageCellItemBinding;", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/SkeletonImageCellItemBinding;", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/SkeletonImageCellItemBinding;", "ToggleMessage", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "description", "getDescription", "setDescription", "Landroid/graphics/drawable/Drawable;", "iconDrawable", "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "iconResource", "getIconResource", "()I", "setIconResource", "(I)V", "iconColor", "getIconColor", "setIconColor", "backgroundIcon", "getBackgroundIcon", "setBackgroundIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ImageCellItemView extends ConstraintLayout implements StateComponent {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private SkeletonImageCellItemBinding ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;
    private final AttributeSet IsEnabledMessage;
    private ViewImageCellItemBinding IsEnabledMessageCompanion;
    private Drawable backgroundIcon;
    private StateComponent.State currentState;
    private View currentView;
    private String description;
    private int iconColor;
    private Drawable iconDrawable;
    private int iconResource;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImageCellItemView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = WakelockPlusApi + 57;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 % 4;
            } else {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = WakelockPlusApi + 65;
            Messages_gKt = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = R.attr.IsEnabledMessageCompanion;
                throw null;
            }
            i = R.attr.IsEnabledMessageCompanion;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ImageCellItemView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = attributeSet;
        this.ColorUtils = i;
        this.FlutterError = i2;
        ViewImageCellItemBinding viewImageCellItemBindingIsEnabledMessage = ViewImageCellItemBinding.IsEnabledMessage(ColorUtils(), this);
        Intrinsics.checkNotNullExpressionValue(viewImageCellItemBindingIsEnabledMessage, "");
        this.IsEnabledMessageCompanion = viewImageCellItemBindingIsEnabledMessage;
        ConstraintLayout constraintLayoutIsEnabledMessage = viewImageCellItemBindingIsEnabledMessage.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        this.currentView = constraintLayoutIsEnabledMessage;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        FlutterError();
    }

    private final LayoutInflater ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "");
            return layoutInflaterFrom;
        }
        Intrinsics.checkNotNullExpressionValue(LayoutInflater.from(getContext()), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtilsCompanion();
        int i4 = Messages_gKt + 17;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((!kotlin.text.StringsKt.isBlank(r5)) != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        r1.setText(r5);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r1);
        r5 = br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.Messages_gKt + 61;
        br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.WakelockPlusApi = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if ((r5 % 2) != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        r5 = 63 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0029, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r5) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTitle(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.Messages_gKt
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.WakelockPlusApi = r2
            int r1 = r1 % r0
            r4.title = r5
            br.com.xpinc.commons.xpuzzle.view.databinding.ViewImageCellItemBinding r1 = r4.IsEnabledMessageCompanion
            com.xpinc.soma.typography.SomaTextView r1 = r1.FlutterError
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            if (r5 == 0) goto L4f
            int r2 = br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.Messages_gKt
            int r2 = r2 + 39
            int r3 = r2 % 128
            br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.WakelockPlusApi = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L2c
            boolean r2 = kotlin.text.StringsKt.isBlank(r5)
            r3 = 67
            int r3 = r3 / 0
            if (r2 == 0) goto L34
            goto L4f
        L2c:
            boolean r2 = kotlin.text.StringsKt.isBlank(r5)
            r2 = r2 ^ 1
            if (r2 == 0) goto L4f
        L34:
            r1.setText(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r1)
            int r5 = br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.Messages_gKt
            int r5 = r5 + 61
            int r1 = r5 % 128
            br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.WakelockPlusApi = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L4e
            r5 = 63
            int r5 = r5 / 0
        L4e:
            return
        L4f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r1)
            int r5 = br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.WakelockPlusApi
            int r5 = r5 + 51
            int r1 = r5 % 128
            br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.Messages_gKt = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.setTitle(java.lang.String):void");
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            Intrinsics.checkNotNull(somaTextView);
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i4 = Messages_gKt + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            somaTextView.setText(str2);
            Intrinsics.checkNotNull(somaTextView);
            ViewExtentionKt.FlutterError(somaTextView);
        } else {
            somaTextView.setText(str2);
            Intrinsics.checkNotNull(somaTextView);
            ViewExtentionKt.FlutterError(somaTextView);
            throw null;
        }
    }

    public final void setIconDrawable(Drawable drawable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.iconDrawable = drawable;
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.ColorUtils;
        appCompatImageView.setImageDrawable(drawable);
        Drawable drawable2 = appCompatImageView.getDrawable();
        if (drawable2 != null) {
            int i4 = Messages_gKt + 21;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            drawable2.setTint(this.iconColor);
            if (i5 == 0) {
                int i6 = 64 / 0;
            }
        }
    }

    public final void setIconResource(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 3;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.iconResource = i;
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.ColorUtils;
        appCompatImageView.setImageResource(i);
        Drawable drawable = appCompatImageView.getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
            int i5 = Messages_gKt + 35;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public final void setIconColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 47;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            this.iconColor = i;
            this.IsEnabledMessageCompanion.ColorUtils.getDrawable();
            throw null;
        }
        this.iconColor = i;
        Drawable drawable = this.IsEnabledMessageCompanion.ColorUtils.getDrawable();
        if (drawable != null) {
            drawable.setTint(i);
            int i4 = WakelockPlusApi + 83;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setBackgroundIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.backgroundIcon = drawable;
        this.IsEnabledMessageCompanion.ColorUtils.setBackground(drawable);
        int i4 = Messages_gKt + 111;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if (r1 == 2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        r1 = r5.ToggleMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        if (r1 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        r2 = br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.Messages_gKt + 63;
        br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.WakelockPlusApi = r2 % 128;
        r2 = r2 % 2;
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
    
        setCurrentView(r3.FlutterError());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        r1 = br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding.IsEnabledMessage(ColorUtils(), r5);
        r5.ToggleMessage = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        r1 = br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.WakelockPlusApi + 81;
        br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.Messages_gKt = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if ((r1 % 2) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        setCurrentView(r3.FlutterError());
        com.xpinc.soma.utils.AccessibilityExtensionsKt.IsEnabledMessageCompanion(getCurrentView(), false, false, getContext().getString(br.com.xpinc.commons.xpuzzle.view.R.string.FlutterError), 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        r0 = br.com.xpinc.commons.xpuzzle.view.databinding.ViewImageCellItemBinding.IsEnabledMessage(ColorUtils(), r5);
        r5.IsEnabledMessageCompanion = r0;
        setCurrentView(r0.IsEnabledMessage());
        setTitle(r5.title);
        setDescription(r5.description);
        setIconColor(r5.iconColor);
        setIconDrawable(r5.iconDrawable);
        setIconResource(r5.iconResource);
        setBackgroundIcon(r5.backgroundIcon);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ca, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if (r1 != 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
    
        if (r1 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion() {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView.ColorUtilsCompanion():void");
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(this.IsEnabledMessage, R.styleable.MediaBrowserCompatMediaBrowserImplApi212, this.ColorUtils, this.FlutterError);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplApi23));
        setDescription(typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplApi214));
        setIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaBrowserCompatMediaBrowserImplApi216));
        setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplApi215, 0));
        setBackgroundIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaBrowserCompatMediaBrowserImplApi213));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int i4 = Messages_gKt + 107;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 27;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 35;
        WakelockPlusApi = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 87;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int getIconResource() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconResource;
        }
        throw null;
    }

    public final Drawable getIconDrawable() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 121;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Drawable drawable = this.iconDrawable;
        int i5 = i2 + 5;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return drawable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIconColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.iconColor;
        int i5 = i3 + 103;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            int i4 = 78 / 0;
        }
        return str;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.currentView;
        }
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 23;
        WakelockPlusApi = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        StateComponent.State state = this.currentState;
        int i4 = i2 + 55;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return state;
        }
        obj.hashCode();
        throw null;
    }

    public final Drawable getBackgroundIcon() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Drawable drawable = this.backgroundIcon;
        int i4 = i3 + 21;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return drawable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageCellItemView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
                int i = ColorUtils + 29;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessage + 121;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageCellItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageCellItemView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
