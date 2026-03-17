package br.com.xpinc.mobile.widgets.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.widgets.R;
import br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding;
import br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.view.StateComponent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001RB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u0017\u001a\u00020\u00168\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u001e\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010,\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R*\u00105\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R.\u00109\u001a\u0004\u0018\u0001082\b\u0010\u001e\u001a\u0004\u0018\u0001088\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010?\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010-\u001a\u0004\b@\u0010/\"\u0004\bA\u00101R.\u0010B\u001a\u0004\u0018\u0001082\b\u0010\u001e\u001a\u0004\u0018\u0001088\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010:\u001a\u0004\bC\u0010<\"\u0004\bD\u0010>R*\u0010E\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010-\u001a\u0004\bF\u0010/\"\u0004\bG\u00101R.\u0010H\u001a\u0004\u0018\u0001082\b\u0010\u001e\u001a\u0004\u0018\u0001088\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010:\u001a\u0004\bI\u0010<\"\u0004\bJ\u0010>R*\u0010L\u001a\u00020K2\u0006\u0010\u001e\u001a\u00020K8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q"}, d2 = {"Lbr/com/xpinc/mobile/widgets/banner/PromotionalBannerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "()V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/widgets/databinding/ViewBannerSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/widgets/databinding/ViewBannerSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/widgets/databinding/ViewBannerBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/soma/widgets/databinding/ViewBannerBinding;", "ColorUtils", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleResource", "I", "getTitleResource", "()I", "setTitleResource", "(I)V", "titleColor", "getTitleColor", "setTitleColor", "image", "getImage", "setImage", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "smallImage", "getSmallImage", "setSmallImage", "smallImageDrawable", "getSmallImageDrawable", "setSmallImageDrawable", "skeletonBackground", "getSkeletonBackground", "setSkeletonBackground", "skeletonBackgroundDrawable", "getSkeletonBackgroundDrawable", "setSkeletonBackgroundDrawable", "Lbr/com/xpinc/mobile/widgets/banner/PromotionalBannerView$BannerType;", "type", "Lbr/com/xpinc/mobile/widgets/banner/PromotionalBannerView$BannerType;", "getType", "()Lbr/com/xpinc/mobile/widgets/banner/PromotionalBannerView$BannerType;", "setType", "(Lbr/com/xpinc/mobile/widgets/banner/PromotionalBannerView$BannerType;)V", "BannerType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PromotionalBannerView extends ConstraintLayout implements StateComponent {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ViewBannerBinding ColorUtils;
    private ViewBannerSkeletonBinding IsEnabledMessage;
    private StateComponent.State currentState;
    private View currentView;
    private int image;
    private Drawable imageDrawable;
    private int skeletonBackground;
    private Drawable skeletonBackgroundDrawable;
    private int smallImage;
    private Drawable smallImageDrawable;
    private String title;
    private int titleColor;
    private int titleResource;
    private BannerType type;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PromotionalBannerView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 115;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.FlutterError;
            int i5 = IsEnabledMessageCompanion + 7;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i8 = FlutterError + 117;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = R.style.ColorUtils;
                throw null;
            }
            i2 = R.style.ColorUtils;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PromotionalBannerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewBannerBinding viewBannerBindingFlutterError = ViewBannerBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewBannerBindingFlutterError, "");
        this.ColorUtils = viewBannerBindingFlutterError;
        ConstraintLayout constraintLayoutColorUtilsCompanion = viewBannerBindingFlutterError.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        this.currentView = constraintLayoutColorUtilsCompanion;
        this.currentState = StateComponent.State.FlutterError;
        this.type = BannerType.ColorUtils;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RatingCompatApi19Impl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.IMediaControllerCallbackStub, StateComponent.State.FlutterError.ColorUtilsCompanion);
        StateComponent.State.Companion companion = StateComponent.State.INSTANCE;
        StateComponent.State stateColorUtils = StateComponent.State.Companion.ColorUtils(i3);
        setCurrentState(stateColorUtils == null ? StateComponent.State.ColorUtilsCompanion : stateColorUtils);
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackDefault, 0));
        if (numValueOf.intValue() == 0) {
            int i4 = FlutterError + 73;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 94 / 0;
            }
            numValueOf = null;
        }
        if (numValueOf != null) {
            int i6 = FlutterError + 113;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            setTitleColor(numValueOf.intValue());
            int i8 = FlutterError + 121;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
        }
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.RatingCompatStyle));
        setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.RatingCompat));
        setSmallImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaMetadataCompatBuilder));
        setSkeletonBackgroundDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.RatingCompat1));
        BannerType.Companion companion2 = BannerType.INSTANCE;
        setType(BannerType.Companion.ColorUtils(typedArrayObtainStyledAttributes.getInt(R.styleable.RatingCompatStarStyle, 0)));
        typedArrayObtainStyledAttributes.recycle();
        int i11 = IsEnabledMessageCompanion + 111;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        if (this.currentState != state) {
            int i4 = FlutterError + 37;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                this.currentState = state;
                FlutterError();
                throw null;
            }
            this.currentState = state;
            FlutterError();
        }
        int i5 = IsEnabledMessageCompanion + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private void FlutterError() {
        int i = 2 % 2;
        removeAllViews();
        int i2 = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i2 == 1) {
            setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout.IsEnabledMessage, this));
            this.IsEnabledMessage = ViewBannerSkeletonBinding.IsEnabledMessage(getCurrentView());
        } else if (i2 == 2) {
            setCurrentView(LayoutInflater.from(getContext()).inflate(R.layout.IsEnabledMessageCompanion, this));
            this.ColorUtils = ViewBannerBinding.ColorUtilsCompanion(getCurrentView());
        } else {
            int i3 = IsEnabledMessageCompanion + 87;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            removeAllViews();
        }
        IsEnabledMessage();
        int i5 = FlutterError + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r1
      0x0023: PHI (r1v6 com.xpinc.soma.typography.SomaTextView) = (r1v5 com.xpinc.soma.typography.SomaTextView), (r1v10 com.xpinc.soma.typography.SomaTextView) binds: [B:8:0x0021, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTitle(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.widgets.banner.PromotionalBannerView.FlutterError
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.mobile.widgets.banner.PromotionalBannerView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1b
            r4.title = r5
            br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding r1 = r4.ColorUtils
            com.xpinc.soma.typography.SomaTextView r1 = r1.FlutterError
            r2 = 14
            int r2 = r2 / 0
            if (r1 == 0) goto L3a
            goto L23
        L1b:
            r4.title = r5
            br.com.xpinc.mobile.soma.widgets.databinding.ViewBannerBinding r1 = r4.ColorUtils
            com.xpinc.soma.typography.SomaTextView r1 = r1.FlutterError
            if (r1 == 0) goto L3a
        L23:
            int r2 = br.com.xpinc.mobile.widgets.banner.PromotionalBannerView.IsEnabledMessageCompanion
            int r2 = r2 + 87
            int r3 = r2 % 128
            br.com.xpinc.mobile.widgets.banner.PromotionalBannerView.FlutterError = r3
            int r2 = r2 % r0
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r1.setText(r5)
            int r5 = br.com.xpinc.mobile.widgets.banner.PromotionalBannerView.FlutterError
            int r5 = r5 + 65
            int r1 = r5 % 128
            br.com.xpinc.mobile.widgets.banner.PromotionalBannerView.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
        L3a:
            int r5 = br.com.xpinc.mobile.widgets.banner.PromotionalBannerView.IsEnabledMessageCompanion
            int r5 = r5 + 105
            int r1 = r5 % 128
            br.com.xpinc.mobile.widgets.banner.PromotionalBannerView.FlutterError = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L49
            r5 = 47
            int r5 = r5 / 0
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.widgets.banner.PromotionalBannerView.setTitle(java.lang.String):void");
    }

    public final void setTitleResource(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.titleResource = i;
        setTitle(getResources().getString(this.titleResource));
        int i5 = FlutterError + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTitleColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            this.titleColor = i;
            SomaTextView somaTextView = this.ColorUtils.FlutterError;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.titleColor = i;
        SomaTextView somaTextView2 = this.ColorUtils.FlutterError;
        if (somaTextView2 != null) {
            somaTextView2.setTextColor(i);
        }
        int i4 = IsEnabledMessageCompanion + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
    }

    public final void setImage(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 111;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.image = i;
            setImageDrawable(ContextCompat.getDrawable(getContext(), i));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.image = i;
        setImageDrawable(ContextCompat.getDrawable(getContext(), i));
        int i4 = FlutterError + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.imageDrawable = drawable;
        AppCompatImageView appCompatImageView = this.ColorUtils.IsEnabledMessage;
        if (appCompatImageView != null) {
            int i4 = FlutterError + 47;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            appCompatImageView.setImageDrawable(drawable);
            int i6 = FlutterError + 87;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = IsEnabledMessageCompanion + 121;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 0 / 0;
        }
    }

    public final void setSmallImage(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            this.smallImage = i;
            setSmallImageDrawable(ContextCompat.getDrawable(getContext(), i));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.smallImage = i;
        setSmallImageDrawable(ContextCompat.getDrawable(getContext(), i));
        int i4 = FlutterError + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSmallImageDrawable(Drawable drawable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.smallImageDrawable = drawable;
            this.ColorUtils.ColorUtils.setImageDrawable(drawable);
        } else {
            this.smallImageDrawable = drawable;
            this.ColorUtils.ColorUtils.setImageDrawable(drawable);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setSkeletonBackground(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.skeletonBackground = i;
            setSkeletonBackgroundDrawable(ContextCompat.getDrawable(getContext(), i));
            throw null;
        }
        this.skeletonBackground = i;
        setSkeletonBackgroundDrawable(ContextCompat.getDrawable(getContext(), i));
        int i4 = FlutterError + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
    }

    public final void setSkeletonBackgroundDrawable(Drawable drawable) {
        ViewBannerSkeletonBinding viewBannerSkeletonBinding;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            this.skeletonBackgroundDrawable = drawable;
            viewBannerSkeletonBinding = this.IsEnabledMessage;
            int i4 = 30 / 0;
            if (viewBannerSkeletonBinding == null) {
                return;
            }
        } else {
            this.skeletonBackgroundDrawable = drawable;
            viewBannerSkeletonBinding = this.IsEnabledMessage;
            if (viewBannerSkeletonBinding == null) {
                return;
            }
        }
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            ConstraintLayout constraintLayout = viewBannerSkeletonBinding.IsEnabledMessage;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout2 = viewBannerSkeletonBinding.IsEnabledMessage;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackground(drawable);
        }
    }

    public final void setType(BannerType bannerType) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bannerType, "");
        this.type = bannerType;
        this.ColorUtils.IsEnabledMessageCompanion.setDisplayedChild(bannerType.IsEnabledMessage());
        int i4 = FlutterError + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/mobile/widgets/banner/PromotionalBannerView$BannerType;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "()I", "Companion", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BannerType {
        public static final BannerType ColorUtils = new BannerType("FULL", 0, 0);
        public static final BannerType ColorUtilsCompanion = new BannerType("TEXT", 1, 1);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static final /* synthetic */ BannerType[] FlutterError;
        private static final /* synthetic */ EnumEntries IsEnabledMessage;
        private static int Messages_gKt = 0;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        private BannerType(String str, int i, int i2) {
            this.IsEnabledMessage = i2;
        }

        static {
            BannerType[] bannerTypeArrColorUtils = ColorUtils();
            FlutterError = bannerTypeArrColorUtils;
            IsEnabledMessage = EnumEntriesKt.enumEntries(bannerTypeArrColorUtils);
            DefaultConstructorMarker defaultConstructorMarker = null;
            INSTANCE = new Companion(defaultConstructorMarker);
            int i = Messages_gKt + 85;
            ToggleMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            defaultConstructorMarker.hashCode();
            throw null;
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/widgets/banner/PromotionalBannerView$BannerType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/mobile/widgets/banner/PromotionalBannerView$BannerType;", "ColorUtils", "(I)Lbr/com/xpinc/mobile/widgets/banner/PromotionalBannerView$BannerType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            private Companion() {
            }

            public static BannerType ColorUtils(int p0) {
                Iterator<BannerType> it;
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 93;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    it = BannerType.IsEnabledMessageCompanion().iterator();
                    int i3 = 54 / 0;
                } else {
                    it = BannerType.IsEnabledMessageCompanion().iterator();
                }
                while (it.hasNext()) {
                    BannerType next = it.next();
                    if (next.IsEnabledMessage() == p0) {
                        int i4 = ColorUtils + 113;
                        IsEnabledMessage = i4 % 128;
                        int i5 = i4 % 2;
                        return next;
                    }
                }
                throw new IllegalArgumentException();
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static BannerType valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 47;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            BannerType bannerType = (BannerType) Enum.valueOf(BannerType.class, str);
            int i3 = ToggleMessageCompanion + 21;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return bannerType;
            }
            throw null;
        }

        public static BannerType[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 53;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return (BannerType[]) FlutterError.clone();
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 121;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.IsEnabledMessage;
            int i6 = i2 + 39;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public static EnumEntries<BannerType> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 99;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            EnumEntries<BannerType> enumEntries = IsEnabledMessage;
            int i5 = i2 + 119;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return enumEntries;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ BannerType[] ColorUtils() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 85;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            BannerType[] bannerTypeArr = {ColorUtils, ColorUtilsCompanion};
            int i5 = i2 + 97;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return bannerTypeArr;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        setTitle(this.title);
        setImageDrawable(this.imageDrawable);
        setSmallImageDrawable(this.smallImageDrawable);
        setSkeletonBackgroundDrawable(this.skeletonBackgroundDrawable);
        setTitleColor(this.titleColor);
        int i4 = IsEnabledMessageCompanion + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = FlutterError + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final BannerType getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        BannerType bannerType = this.type;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return bannerType;
        }
        throw null;
    }

    public final int getTitleResource() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.titleResource;
        int i6 = i3 + 59;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 25 / 0;
        }
        return i5;
    }

    public final int getTitleColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.titleColor;
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Drawable getSmallImageDrawable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Drawable drawable = this.smallImageDrawable;
        int i5 = i3 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 20 / 0;
        }
        return drawable;
    }

    public final int getSmallImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.smallImage;
        int i6 = i2 + 25;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Drawable getSkeletonBackgroundDrawable() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Drawable drawable = this.skeletonBackgroundDrawable;
        int i4 = i2 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return drawable;
    }

    public final int getSkeletonBackground() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 117;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0) {
            i = this.skeletonBackground;
            int i5 = 82 / 0;
        } else {
            i = this.skeletonBackground;
        }
        int i6 = i4 + 69;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final Drawable getImageDrawable() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Drawable drawable = this.imageDrawable;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return drawable;
        }
        throw null;
    }

    public final int getImage() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.image;
        int i6 = i3 + 11;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        View view = this.currentView;
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return view;
        }
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PromotionalBannerView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
                int i = FlutterError + 39;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtilsCompanion + 9;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PromotionalBannerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PromotionalBannerView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
