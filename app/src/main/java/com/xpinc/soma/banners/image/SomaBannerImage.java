package com.xpinc.soma.banners.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.R;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.banners.databinding.SomaBannerImageBinding;
import com.xpinc.soma.banners.databinding.SomaBannerImageErrorBinding;
import com.xpinc.soma.banners.databinding.SomaBannerImageSkeletonBinding;
import com.xpinc.soma.banners.image.model.SomaBannerBackgroundResVO;
import com.xpinc.soma.banners.image.model.SomaBannerCloseButtonVO;
import com.xpinc.soma.banners.image.model.SomaBannerImageResVO;
import com.xpinc.soma.banners.image.model.SomaChipResVO;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00182\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0010\u001a\u0006*\u00020\u001b0\u001b8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001e\u0010\u0013\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u001d8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u001e\u0010\u000e\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u001e\u0010\u0019\u001a\u00020!2\u0006\u0010\u0004\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\"\u0010$\u001a\u00020#8\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010,\u001a\u00020*2\u0006\u0010+\u001a\u00020*8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R.\u00103\u001a\u0004\u0018\u0001022\b\u0010+\u001a\u0004\u0018\u0001028\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010:\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001098\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010@\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001098\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010;\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?"}, d2 = {"Lcom/xpinc/soma/banners/image/SomaBannerImage;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/banners/image/model/SomaBannerCloseButtonVO;", "", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/banners/image/model/SomaBannerCloseButtonVO;)V", "ColorUtilsCompanion", "(I)V", "Lcom/xpinc/soma/banners/image/model/SomaBannerBackgroundResVO;", "ColorUtils", "(Lcom/xpinc/soma/banners/image/model/SomaBannerBackgroundResVO;)V", "Lcom/xpinc/soma/banners/image/model/SomaChipResVO;", "FlutterError", "(Lcom/xpinc/soma/banners/image/model/SomaChipResVO;)V", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/view/LayoutInflater;", "Lkotlin/Lazy;", "Lcom/xpinc/soma/banners/databinding/SomaBannerImageBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerImageBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerImageSkeletonBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerImageSkeletonBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerImageErrorBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerImageErrorBinding;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;", "somaBannerImageResVO", "Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;", "getSomaBannerImageResVO", "()Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;", "setSomaBannerImageResVO", "(Lcom/xpinc/soma/banners/image/model/SomaBannerImageResVO;)V", "Lkotlin/Function0;", "callToActionListener", "Lkotlin/jvm/functions/Function0;", "getCallToActionListener", "()Lkotlin/jvm/functions/Function0;", "setCallToActionListener", "(Lkotlin/jvm/functions/Function0;)V", "buttonCloseClickListener", "getButtonCloseClickListener", "setButtonCloseClickListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerImage extends CardView implements StateComponent {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public SomaBannerImageErrorBinding IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public SomaBannerImageSkeletonBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public SomaBannerImageBinding ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;
    private Function0<Unit> buttonCloseClickListener;
    private Function0<Unit> callToActionListener;
    private StateComponent.State currentState;
    private View currentView;
    private SomaBannerImageResVO somaBannerImageResVO;

    public /* synthetic */ SomaBannerImage(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? com.xpinc.soma.banners.R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaBannerImage(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.banners.image.SomaBannerImage$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaBannerImage.IsEnabledMessageCompanion(context);
            }
        });
        this.ColorUtilsCompanion = lazy;
        SomaBannerImage somaBannerImage = this;
        SomaBannerImageBinding somaBannerImageBindingIsEnabledMessageCompanion = SomaBannerImageBinding.IsEnabledMessageCompanion((LayoutInflater) lazy.getValue(), somaBannerImage);
        Intrinsics.checkNotNullExpressionValue(somaBannerImageBindingIsEnabledMessageCompanion, "");
        this.ColorUtils = somaBannerImageBindingIsEnabledMessageCompanion;
        SomaBannerImageSkeletonBinding somaBannerImageSkeletonBindingColorUtilsCompanion = SomaBannerImageSkeletonBinding.ColorUtilsCompanion((LayoutInflater) lazy.getValue(), somaBannerImage);
        Intrinsics.checkNotNullExpressionValue(somaBannerImageSkeletonBindingColorUtilsCompanion, "");
        this.IsEnabledMessageCompanion = somaBannerImageSkeletonBindingColorUtilsCompanion;
        SomaBannerImageErrorBinding somaBannerImageErrorBindingFlutterError = SomaBannerImageErrorBinding.FlutterError((LayoutInflater) lazy.getValue(), somaBannerImage);
        Intrinsics.checkNotNullExpressionValue(somaBannerImageErrorBindingFlutterError, "");
        this.IsEnabledMessage = somaBannerImageErrorBindingFlutterError;
        ConstraintLayout constraintLayout = this.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        this.currentView = constraintLayout;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.xpinc.soma.banners.R.styleable.MediaSessionCompatMediaSessionImplApi28, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        StateComponent.State.Companion companion = StateComponent.State.INSTANCE;
        setCurrentState(StateComponent.State.Companion.ColorUtils(typedArrayObtainStyledAttributes.getInt(com.xpinc.soma.banners.R.styleable.ParcelableVolumeInfo1, StateComponent.State.ColorUtilsCompanion.ColorUtilsCompanion)));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.PlaybackStateCompat1, 0);
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.PlaybackStateCompatApi22Impl, 0));
        SomaChipResVO somaChipResVO = null;
        numValueOf = numValueOf.intValue() == 0 ? null : numValueOf;
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatMediaSessionImplApi29, 0);
        if (resourceId > 0) {
            IsEnabledMessage(getContext().getString(resourceId), numValueOf);
        }
        if (resourceId2 > 0) {
            ColorUtilsCompanion(resourceId2);
        }
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatOnActiveChangeListener, 0);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession, 0);
        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatMediaSessionImplBase1, 0);
        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatMediaSessionImplBaseCommand, 0);
        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub, 0);
        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatMediaSessionImplBaseMessageHandler, 0);
        if (resourceId3 > 0 && resourceId4 > 0 && resourceId5 > 0 && resourceId6 > 0 && resourceId7 > 0 && resourceId8 > 0) {
            somaChipResVO = new SomaChipResVO(Integer.valueOf(resourceId6), null, Integer.valueOf(resourceId3), null, resourceId5, resourceId4, resourceId7, resourceId8, 10, null);
        }
        FlutterError(somaChipResVO);
        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatMediaSessionImplApi22, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(com.xpinc.soma.banners.R.styleable.MediaSessionCompatMediaSessionImplBase, 0.0f);
        if (resourceId9 > 0 && dimension > 0.0f) {
            ColorUtils(new SomaBannerBackgroundResVO(Integer.valueOf(resourceId9), null, null, Float.valueOf(dimension), 6, null));
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(com.xpinc.soma.banners.R.styleable.MediaSessionCompatResultReceiverWrapper1, false);
        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatRegistrationCallbackHandler, com.xpinc.soma.banners.R.drawable.IsEnabledMessage);
        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatRegistrationCallback, com.xpinc.soma.banners.R.color.ColorUtils);
        ImageView imageView = this.ColorUtils.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        imageView.setVisibility(!z ? 8 : 0);
        IsEnabledMessageCompanion(new SomaBannerCloseButtonVO(Integer.valueOf(resourceId10), null, resourceId11, 2, null));
        TextViewCompat.FlutterError(this.ColorUtils.WakelockPlusApiCompanion, typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.PlaybackStateCompatApi21Impl, 0));
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.WakelockPlusApiCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).setMarginStart((int) typedArrayObtainStyledAttributes.getDimension(com.xpinc.soma.banners.R.styleable.PlaybackStateCompat, 0.0f));
        TextViewCompat.FlutterError(this.ColorUtils.ColorUtilsCompanion, typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatQueueItem, 0));
        TextViewCompat.FlutterError(this.IsEnabledMessage.ColorUtilsCompanion, typedArrayObtainStyledAttributes.getResourceId(com.xpinc.soma.banners.R.styleable.MediaSessionCompatResultReceiverWrapper, 0));
        this.IsEnabledMessage.ColorUtilsCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(com.xpinc.soma.banners.R.styleable.MediaSessionCompatToken1, 0));
        this.IsEnabledMessage.IsEnabledMessage.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(com.xpinc.soma.banners.R.styleable.MediaSessionCompatQueueItem1));
        AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, typedArrayObtainStyledAttributes.getColor(com.xpinc.soma.banners.R.styleable.ParcelableVolumeInfo, 0));
        ViewGroup.LayoutParams layoutParams2 = this.IsEnabledMessage.IsEnabledMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "");
        ((LinearLayout.LayoutParams) layoutParams2).bottomMargin = (int) typedArrayObtainStyledAttributes.getDimension(com.xpinc.soma.banners.R.styleable.MediaSessionCompatToken, 0.0f);
        this.IsEnabledMessage.IsEnabledMessageCompanion.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(com.xpinc.soma.banners.R.styleable.MediaSessionCompatQueueItemApi21Impl, 0));
        this.IsEnabledMessageCompanion.ColorUtils.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(com.xpinc.soma.banners.R.styleable.PlaybackStateCompatActions, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setSomaBannerImageResVO(SomaBannerImageResVO somaBannerImageResVO) {
        this.somaBannerImageResVO = somaBannerImageResVO;
        if (somaBannerImageResVO != null) {
            IsEnabledMessage(somaBannerImageResVO.getTitleRes() != null ? getContext().getString(somaBannerImageResVO.getTitleRes().intValue()) : somaBannerImageResVO.getTitle(), somaBannerImageResVO.getTitleColor());
            Integer callToActionDescriptionRes = somaBannerImageResVO.getCallToActionDescriptionRes();
            if (callToActionDescriptionRes != null) {
                ColorUtilsCompanion(callToActionDescriptionRes.intValue());
            }
            String callToActionDescription = somaBannerImageResVO.getCallToActionDescription();
            if (callToActionDescription != null) {
                SomaButton somaButton = this.ColorUtils.IsEnabledMessageCompanion;
                somaButton.setText(callToActionDescription);
                somaButton.setVisibility(0);
                somaButton.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.banners.image.SomaBannerImage$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SomaBannerImage.IsEnabledMessageCompanion(this.FlutterError, view);
                    }
                });
            }
            FlutterError(somaBannerImageResVO.getSomaChipResVO());
            ColorUtils(somaBannerImageResVO.getSomaBannerBackgroundResVO());
            SomaBannerCloseButtonVO somaBannerCloseButtonVO = somaBannerImageResVO.getSomaBannerCloseButtonVO();
            if (somaBannerCloseButtonVO != null) {
                IsEnabledMessageCompanion(somaBannerCloseButtonVO);
            }
            ImageView imageView = this.ColorUtils.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            imageView.setVisibility(somaBannerImageResVO.getShowBannerCloseButton() ? 0 : 8);
        }
    }

    private final void IsEnabledMessageCompanion(SomaBannerCloseButtonVO p0) {
        ImageView imageView = this.ColorUtils.ToggleMessageCompanion;
        Integer iconRes = p0.getIconRes();
        if (iconRes != null) {
            imageView.setImageResource(iconRes.intValue());
        }
        Drawable icon = p0.getIcon();
        if (icon != null) {
            imageView.setImageDrawable(icon);
        }
        Intrinsics.checkNotNull(imageView);
        ImageViewExtensionsKt.IsEnabledMessage(imageView, ContextCompat.getColor(imageView.getContext(), p0.getIconTint()));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.banners.image.SomaBannerImage$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaBannerImage.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
            }
        });
    }

    private final void ColorUtilsCompanion(int p0) {
        String string = getResources().getString(p0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaButton somaButton = this.ColorUtils.IsEnabledMessageCompanion;
        somaButton.setText(string);
        somaButton.setVisibility(0);
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.banners.image.SomaBannerImage$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaBannerImage.FlutterError(this.FlutterError, view);
            }
        });
    }

    private final void ColorUtils(SomaBannerBackgroundResVO p0) {
        float fFloatValue;
        Integer backgroundRes = p0.getBackgroundRes();
        if (backgroundRes != null) {
            this.ColorUtils.ToggleMessage.setImageDrawable(ContextCompat.getDrawable(getContext(), backgroundRes.intValue()));
        }
        Drawable background = p0.getBackground();
        if (background != null) {
            this.ColorUtils.ToggleMessage.setImageDrawable(background);
        }
        Integer backgroundRadius = p0.getBackgroundRadius();
        if (backgroundRadius != null) {
            fFloatValue = getResources().getDimension(backgroundRadius.intValue());
        } else {
            fFloatValue = 0.0f;
        }
        Float backgroundRadiusFloat = p0.getBackgroundRadiusFloat();
        if (backgroundRadiusFloat != null) {
            fFloatValue = backgroundRadiusFloat.floatValue();
        }
        setRadius(fFloatValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(com.xpinc.soma.banners.image.model.SomaChipResVO r7) {
        /*
            r6 = this;
            if (r7 != 0) goto Lc
            com.xpinc.soma.banners.databinding.SomaBannerImageBinding r7 = r6.ColorUtils
            com.google.android.material.chip.Chip r7 = r7.ColorUtilsCompanion
            r0 = 8
            r7.setVisibility(r0)
            return
        Lc:
            android.content.res.Resources r0 = r6.getResources()
            int r1 = r7.getChipRadius()
            float r0 = r0.getDimension(r1)
            android.content.Context r1 = r6.getContext()
            int r2 = r7.getChipDescriptionColorRes()
            int r1 = androidx.core.content.ContextCompat.getColor(r1, r2)
            android.content.Context r2 = r6.getContext()
            int r3 = r7.getChipBackgroundRes()
            int r2 = androidx.core.content.ContextCompat.getColor(r2, r3)
            java.lang.Integer r3 = r7.getChipDescriptionRes()
            if (r3 == 0) goto L46
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            android.content.res.Resources r4 = r6.getResources()
            java.lang.String r3 = r4.getString(r3)
            if (r3 != 0) goto L4a
        L46:
            java.lang.String r3 = r7.getChipDescription()
        L4a:
            java.lang.Integer r4 = r7.getChipIconRes()
            if (r4 == 0) goto L60
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            android.content.Context r5 = r6.getContext()
            android.graphics.drawable.Drawable r4 = androidx.core.content.ContextCompat.getDrawable(r5, r4)
            if (r4 != 0) goto L64
        L60:
            android.graphics.drawable.Drawable r4 = r7.getChipIcon()
        L64:
            android.content.Context r5 = r6.getContext()
            int r7 = r7.getChipIconColorRes()
            int r7 = androidx.core.content.ContextCompat.getColor(r5, r7)
            com.xpinc.soma.banners.databinding.SomaBannerImageBinding r5 = r6.ColorUtils
            com.google.android.material.chip.Chip r5 = r5.ColorUtilsCompanion
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            r5.setChipBackgroundColor(r2)
            r5.setTextColor(r1)
            r5.setChipIcon(r4)
            r1 = 0
            r5.setVisibility(r1)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r5.setText(r3)
            com.google.android.material.shape.ShapeAppearanceModel r1 = new com.google.android.material.shape.ShapeAppearanceModel
            r1.<init>()
            com.google.android.material.shape.ShapeAppearanceModel r0 = r1.withCornerSize(r0)
            r5.setShapeAppearanceModel(r0)
            android.content.res.ColorStateList r7 = android.content.res.ColorStateList.valueOf(r7)
            r5.setChipIconTint(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xpinc.soma.banners.image.SomaBannerImage.FlutterError(com.xpinc.soma.banners.image.model.SomaChipResVO):void");
    }

    private final void IsEnabledMessage(String p0, Integer p1) {
        SomaTextView somaTextView = this.ColorUtils.WakelockPlusApiCompanion;
        if (p0 == null) {
            p0 = "";
        }
        somaTextView.setText(p0);
        if (p1 != null) {
            this.ColorUtils.WakelockPlusApiCompanion.setTextColor(ContextCompat.getColor(getContext(), p1.intValue()));
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaBannerImage somaBannerImage, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaBannerImage, "");
            Function0<Unit> function0 = somaBannerImage.callToActionListener;
            if (function0 != null) {
                function0.invoke();
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ LayoutInflater IsEnabledMessageCompanion(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        return LayoutInflater.from(context);
    }

    public static /* synthetic */ void FlutterError(SomaBannerImage somaBannerImage, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaBannerImage, "");
            Function0<Unit> function0 = somaBannerImage.callToActionListener;
            if (function0 != null) {
                function0.invoke();
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaBannerImage somaBannerImage, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaBannerImage, "");
            Function0<Unit> function0 = somaBannerImage.buttonCloseClickListener;
            if (function0 != null) {
                function0.invoke();
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
            case 1:
                removeAllViews();
                setCurrentView(this.IsEnabledMessageCompanion.ColorUtilsCompanion);
                addView(getCurrentView());
                return;
            case 2:
                removeAllViews();
                setCurrentView(this.ColorUtils.FlutterError);
                addView(getCurrentView());
                setSomaBannerImageResVO(this.somaBannerImageResVO);
                return;
            case 3:
                removeAllViews();
                setCurrentView(this.IsEnabledMessage.FlutterError);
                addView(getCurrentView());
                return;
            case 4:
            case 5:
            case 6:
                StateComponent.State currentState = getCurrentState();
                StringBuilder sb = new StringBuilder("You shall not pass! This component does not have this kind of state! ");
                sb.append(currentState);
                throw new IllegalArgumentException(sb.toString());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final void setCallToActionListener(Function0<Unit> function0) {
        this.callToActionListener = function0;
    }

    public final void setButtonCloseClickListener(Function0<Unit> function0) {
        this.buttonCloseClickListener = function0;
    }

    public final SomaBannerImageResVO getSomaBannerImageResVO() {
        return this.somaBannerImageResVO;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final Function0<Unit> getCallToActionListener() {
        return this.callToActionListener;
    }

    public final Function0<Unit> getButtonCloseClickListener() {
        return this.buttonCloseClickListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerImage(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerImage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerImage(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
