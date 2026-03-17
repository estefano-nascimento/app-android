package br.com.xpinc.mobile.soma.error;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.error.databinding.ViewSomaXpErrorBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001@B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u000f\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010$\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R.\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\u001d\u001a\u0004\u0018\u00010'8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010.\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00104\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103R\"\u00108\u001a\u0002078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010>\u001a\u0002072\u0006\u0010\u001d\u001a\u0002078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u00109\u001a\u0004\b>\u0010;\"\u0004\b?\u0010="}, d2 = {"Lbr/com/xpinc/mobile/soma/error/SomaXpErrorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "()V", "Lbr/com/xpinc/mobile/soma/error/databinding/ViewSomaXpErrorBinding;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/error/databinding/ViewSomaXpErrorBinding;", "ColorUtils", "Landroid/view/animation/RotateAnimation;", "Lkotlin/Lazy;", "()Landroid/view/animation/RotateAnimation;", "Lbr/com/xpinc/mobile/soma/error/SomaXpErrorView$RetryClickListener;", "retryClickListener", "Lbr/com/xpinc/mobile/soma/error/SomaXpErrorView$RetryClickListener;", "getRetryClickListener", "()Lbr/com/xpinc/mobile/soma/error/SomaXpErrorView$RetryClickListener;", "setRetryClickListener", "(Lbr/com/xpinc/mobile/soma/error/SomaXpErrorView$RetryClickListener;)V", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "Landroid/graphics/drawable/Drawable;", "iconBackground", "Landroid/graphics/drawable/Drawable;", "getIconBackground", "()Landroid/graphics/drawable/Drawable;", "setIconBackground", "(Landroid/graphics/drawable/Drawable;)V", "headingTextColor", "I", "getHeadingTextColor", "()I", "setHeadingTextColor", "(I)V", "descriptionTextColor", "getDescriptionTextColor", "setDescriptionTextColor", "", "animateEnabled", "Z", "getAnimateEnabled", "()Z", "setAnimateEnabled", "(Z)V", "isLoading", "setLoading", "RetryClickListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpErrorView extends ConstraintLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewSomaXpErrorBinding ColorUtils;
    private boolean animateEnabled;
    private int descriptionTextColor;
    private int headingTextColor;
    private Drawable iconBackground;
    private boolean isLoading;
    private RetryClickListener retryClickListener;
    private String subtitle;
    private String title;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/mobile/soma/error/SomaXpErrorView$RetryClickListener;", "", "", "IsEnabledMessageCompanion", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface RetryClickListener {
        void IsEnabledMessageCompanion();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpErrorView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 36 / 0;
            }
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = R.attr.IsEnabledMessageCompanion;
        }
        if ((i3 & 8) != 0) {
            int i9 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpErrorView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpErrorBinding viewSomaXpErrorBindingIsEnabledMessageCompanion = ViewSomaXpErrorBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpErrorBindingIsEnabledMessageCompanion, "");
        this.ColorUtils = viewSomaXpErrorBindingIsEnabledMessageCompanion;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.soma.error.SomaXpErrorView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 99;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                RotateAnimation rotateAnimationColorUtils = SomaXpErrorView.ColorUtils(this.IsEnabledMessageCompanion);
                int i6 = ColorUtils + 15;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return rotateAnimationColorUtils;
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItemApi21Impl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatToken);
        if (string != null) {
            setTitle(string);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatResultReceiverWrapper1);
        if (string2 != null) {
            int i3 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                setSubtitle(string2);
                throw null;
            }
            setSubtitle(string2);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaSessionCompatResultReceiverWrapper);
        if (drawable != null) {
            int i4 = IsEnabledMessageCompanion + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            setIconBackground(drawable);
            int i6 = 2 % 2;
        }
        setHeadingTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatToken1, 0));
        setDescriptionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ParcelableVolumeInfo, 0));
        this.animateEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatQueueItem, false);
        setLoading(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatQueueItem1, false));
        typedArrayObtainStyledAttributes.recycle();
        viewSomaXpErrorBindingIsEnabledMessageCompanion.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.error.SomaXpErrorView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 15;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                SomaXpErrorView.ColorUtilsCompanion(this.IsEnabledMessageCompanion, view);
                int i10 = ColorUtils + 31;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
            }
        });
    }

    private final RotateAnimation IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RotateAnimation rotateAnimation = (RotateAnimation) this.IsEnabledMessage.getValue();
        int i3 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return rotateAnimation;
    }

    private static final RotateAnimation IsEnabledMessage(SomaXpErrorView somaXpErrorView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpErrorView, "");
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setDuration(somaXpErrorView.getResources().getInteger(android.R.integer.config_longAnimTime));
        rotateAnimation.setInterpolator(new LinearInterpolator());
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotateAnimation;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.title = str;
        this.ColorUtils.FlutterError.setText(str);
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
    }

    public final void setSubtitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.subtitle = str;
        this.ColorUtils.IsEnabledMessage.setText(str);
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIconBackground(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.iconBackground = drawable;
            this.ColorUtils.IsEnabledMessageCompanion.setBackground(drawable);
        } else {
            this.iconBackground = drawable;
            this.ColorUtils.IsEnabledMessageCompanion.setBackground(drawable);
            int i3 = 78 / 0;
        }
    }

    public final void setHeadingTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.headingTextColor = i;
        this.ColorUtils.FlutterError.setTextColor(i);
        int i5 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 66 / 0;
        }
    }

    public final void setDescriptionTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.descriptionTextColor = i;
        this.ColorUtils.IsEnabledMessage.setTextColor(i);
        int i5 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLoading(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.isLoading = z;
        FlutterError();
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(SomaXpErrorView somaXpErrorView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpErrorView, "");
            RetryClickListener retryClickListener = somaXpErrorView.retryClickListener;
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpErrorView, "");
        RetryClickListener retryClickListener2 = somaXpErrorView.retryClickListener;
        if (retryClickListener2 != null) {
            int i3 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            retryClickListener2.IsEnabledMessageCompanion();
            if (i4 != 0) {
                int i5 = 17 / 0;
            }
        }
        int i6 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0017, code lost:
    
        if (r3.isLoading != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x001c, code lost:
    
        if (r3.isLoading != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x001e, code lost:
    
        r3.ColorUtils.ColorUtils.startAnimation(IsEnabledMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x002c, code lost:
    
        IsEnabledMessage().cancel();
        r1 = br.com.xpinc.mobile.soma.error.SomaXpErrorView.ColorUtilsCompanion + 71;
        br.com.xpinc.mobile.soma.error.SomaXpErrorView.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r3.animateEnabled
            if (r1 == 0) goto L3c
            int r1 = br.com.xpinc.mobile.soma.error.SomaXpErrorView.IsEnabledMessageCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.error.SomaXpErrorView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1a
            boolean r1 = r3.isLoading
            r2 = 3
            int r2 = r2 / 0
            if (r1 == 0) goto L2c
            goto L1e
        L1a:
            boolean r1 = r3.isLoading
            if (r1 == 0) goto L2c
        L1e:
            br.com.xpinc.mobile.soma.error.databinding.ViewSomaXpErrorBinding r0 = r3.ColorUtils
            android.widget.ImageView r0 = r0.ColorUtils
            android.view.animation.RotateAnimation r1 = r3.IsEnabledMessage()
            android.view.animation.Animation r1 = (android.view.animation.Animation) r1
            r0.startAnimation(r1)
            return
        L2c:
            android.view.animation.RotateAnimation r1 = r3.IsEnabledMessage()
            r1.cancel()
            int r1 = br.com.xpinc.mobile.soma.error.SomaXpErrorView.ColorUtilsCompanion
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.error.SomaXpErrorView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.error.SomaXpErrorView.FlutterError():void");
    }

    public final void setRetryClickListener(RetryClickListener retryClickListener) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.retryClickListener = retryClickListener;
        if (i4 == 0) {
            int i5 = 61 / 0;
        }
        int i6 = i3 + 99;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setAnimateEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.animateEnabled = z;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final boolean isLoading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.isLoading;
        int i4 = i3 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final RetryClickListener getRetryClickListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        RetryClickListener retryClickListener = this.retryClickListener;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return retryClickListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Drawable getIconBackground() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Drawable drawable = this.iconBackground;
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
        return drawable;
    }

    public final int getHeadingTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.headingTextColor;
        }
        throw null;
    }

    public final int getDescriptionTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.descriptionTextColor;
        if (i3 != 0) {
            int i5 = 0 / 0;
        }
        return i4;
    }

    public final boolean getAnimateEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.animateEnabled;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    private static /* synthetic */ void FlutterError(SomaXpErrorView somaXpErrorView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(somaXpErrorView);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 121;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpErrorView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpErrorView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaXpErrorView somaXpErrorView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpErrorView, view);
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ RotateAnimation ColorUtils(SomaXpErrorView somaXpErrorView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotateAnimation rotateAnimationIsEnabledMessage = IsEnabledMessage(somaXpErrorView);
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return rotateAnimationIsEnabledMessage;
    }
}
