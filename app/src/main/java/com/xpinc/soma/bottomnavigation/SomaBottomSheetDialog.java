package com.xpinc.soma.bottomnavigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.xpinc.soma.bottomnavigation.databinding.SomaBottomSheetDialogBinding;
import com.xpinc.soma.drawableutils.UtilsKt;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\"B!\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\f\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u000f\u001a\u00020\u00138\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00138\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0016\u0010\u001b\u001a\u00020\u00068\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u00138\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00068\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0017\u001a\u00020\u00138\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u001d\u001a\u00020\u00068\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u0018\u001a\u00020\u00138\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\u0015R$\u0010 \u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00138\u0006@GX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u0015\"\u0004\b\u0016\u0010\u001fR\u0016\u0010!\u001a\u00020\u00138\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015"}, d2 = {"Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Landroid/view/View;", "T", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog$Builder;", "p0", "", "p1", "<init>", "(Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog$Builder;I)V", "Lkotlin/Function0;", "", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function0;)V", "()V", "ColorUtils", "Lcom/xpinc/soma/bottomnavigation/databinding/SomaBottomSheetDialogBinding;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lcom/xpinc/soma/bottomnavigation/databinding/SomaBottomSheetDialogBinding;", "", "WakelockPlusApiCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "ToggleMessageCompanion", "ToggleMessage", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "Messages_gKt", "WakelockPlusApi", "ArtificialStackFrames", "(F)V", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBottomSheetDialog<T extends View> extends BottomSheetDialog {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public float ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public float ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public int WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public float ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public float WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public float FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final SomaBottomSheetDialogBinding ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    private SomaBottomSheetDialog(Builder<T> builder, int i) {
        Context context = builder.ColorUtils;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            context = null;
        }
        super(context, i);
        SomaBottomSheetDialogBinding somaBottomSheetDialogBindingIsEnabledMessageCompanion = SomaBottomSheetDialogBinding.IsEnabledMessageCompanion(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(somaBottomSheetDialogBindingIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = somaBottomSheetDialogBindingIsEnabledMessageCompanion;
        setContentView(somaBottomSheetDialogBindingIsEnabledMessageCompanion.ToggleMessage);
        T t = builder.FlutterError;
        if (t != null) {
            FrameLayout frameLayout = somaBottomSheetDialogBindingIsEnabledMessageCompanion.ToggleMessageCompanion;
            if (frameLayout != null) {
                frameLayout.addView(t);
            }
            Function1<? super T, Unit> function1 = builder.ColorUtilsCompanion;
            if (function1 != null) {
                function1.invoke(t);
            }
        }
        String str = builder.IsEnabledMessage;
        if (str != null) {
            SomaTextView somaTextView = somaBottomSheetDialogBindingIsEnabledMessageCompanion.ColorUtilsCompanion;
            if (somaTextView != null) {
                somaTextView.setText(str);
            }
        } else {
            SomaTextView somaTextView2 = somaBottomSheetDialogBindingIsEnabledMessageCompanion.ColorUtilsCompanion;
            if (somaTextView2 != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
            }
        }
        Context context2 = builder.ColorUtils;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            context2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes = context2.getTheme().obtainStyledAttributes(null, R.styleable.IMediaSessionDefault, 0, i);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.Messages_gKt = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0);
        ColorUtils();
        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0);
        ColorUtilsCompanion();
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplBase, 0);
        this.WakelockPlusApi = color;
        SomaTextView somaTextView3 = somaBottomSheetDialogBindingIsEnabledMessageCompanion.ColorUtilsCompanion;
        if (somaTextView3 != null) {
            somaTextView3.setTextColor(color);
        }
        ImageView imageView = somaBottomSheetDialogBindingIsEnabledMessageCompanion.ColorUtils;
        if (imageView != null) {
            imageView.setColorFilter(color);
        }
        SomaTextView somaTextView4 = somaBottomSheetDialogBindingIsEnabledMessageCompanion.IsEnabledMessageCompanion;
        if (somaTextView4 != null) {
            somaTextView4.setTextColor(color);
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImpl, 0.0f);
        this.FlutterError = dimension;
        ViewGroup.LayoutParams layoutParams = somaBottomSheetDialogBindingIsEnabledMessageCompanion.FlutterError.getLayoutParams();
        layoutParams.width = (int) dimension;
        somaBottomSheetDialogBindingIsEnabledMessageCompanion.FlutterError.setLayoutParams(layoutParams);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0.0f);
        this.ColorUtils = dimension2;
        ViewGroup.LayoutParams layoutParams2 = somaBottomSheetDialogBindingIsEnabledMessageCompanion.FlutterError.getLayoutParams();
        layoutParams2.height = (int) dimension2;
        somaBottomSheetDialogBindingIsEnabledMessageCompanion.FlutterError.setLayoutParams(layoutParams2);
        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0.0f);
        ColorUtilsCompanion();
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMessageHandler, 0.0f);
        ColorUtils();
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackStubCompat, 0.0f);
        this.IsEnabledMessageCompanion = dimension3;
        ViewGroup.LayoutParams layoutParams3 = somaBottomSheetDialogBindingIsEnabledMessageCompanion.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "");
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        layoutParams4.topMargin = (int) dimension3;
        somaBottomSheetDialogBindingIsEnabledMessageCompanion.FlutterError.setLayoutParams(layoutParams4);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompat, 0.0f);
        this.ToggleMessage = dimension4;
        FrameLayout frameLayout2 = somaBottomSheetDialogBindingIsEnabledMessageCompanion.ToggleMessageCompanion;
        ViewGroup.LayoutParams layoutParams5 = frameLayout2 != null ? frameLayout2.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams5, "");
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams6.topMargin = (int) dimension4;
        FrameLayout frameLayout3 = somaBottomSheetDialogBindingIsEnabledMessageCompanion.ToggleMessageCompanion;
        if (frameLayout3 != null) {
            frameLayout3.setLayoutParams(layoutParams6);
        }
        FlutterError(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0.0f));
        float dimension5 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallback, 0.0f);
        this.WakelockPlusApiCodec = dimension5;
        ConstraintLayout constraintLayout = somaBottomSheetDialogBindingIsEnabledMessageCompanion.WakelockPlusApi;
        ViewGroup.LayoutParams layoutParams7 = constraintLayout != null ? constraintLayout.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams7, "");
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
        layoutParams8.topMargin = (int) dimension5;
        ConstraintLayout constraintLayout2 = somaBottomSheetDialogBindingIsEnabledMessageCompanion.WakelockPlusApi;
        if (constraintLayout2 != null) {
            constraintLayout2.setLayoutParams(layoutParams8);
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void FlutterError(float f) {
        this.WakelockPlusApiCompanioncodec2 = f;
        FrameLayout frameLayout = this.ColorUtilsCompanion.ToggleMessageCompanion;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = (int) f;
        FrameLayout frameLayout2 = this.ColorUtilsCompanion.ToggleMessageCompanion;
        if (frameLayout2 != null) {
            frameLayout2.setLayoutParams(layoutParams2);
        }
    }

    public final void ColorUtilsCompanion(final Function0<Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ImageView imageView = this.ColorUtilsCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ViewExtentionKt.FlutterError(imageView);
        this.ColorUtilsCompanion.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaBottomSheetDialog.ColorUtils(p0, view);
            }
        });
    }

    private final void ColorUtilsCompanion() {
        GradientDrawable gradientDrawableColorUtilsCompanion = UtilsKt.ColorUtilsCompanion(this.WakelockPlusApiCompanion, this.IsEnabledMessage, null, null, 51);
        View view = this.ColorUtilsCompanion.FlutterError;
        if (view != null) {
            view.setBackground(gradientDrawableColorUtilsCompanion);
        }
    }

    private final void ColorUtils() {
        GradientDrawable gradientDrawableColorUtilsCompanion = UtilsKt.ColorUtilsCompanion(0.0f, this.Messages_gKt, null, null, 55);
        float f = this.ToggleMessageCompanion;
        gradientDrawableColorUtilsCompanion.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
        LinearLayout linearLayout = this.ColorUtilsCompanion.IsEnabledMessage;
        if (linearLayout != null) {
            linearLayout.setBackground(gradientDrawableColorUtilsCompanion);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\t\u0010\fR:\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u0004\u0018\u00018\u00012\b\u0010\u0007\u001a\u0004\u0018\u00018\u00018\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00068\u0007@\u0007X\u0086,¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog$Builder;", "Landroid/view/View;", "T", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "ColorUtils", "(Landroid/content/Context;)Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "", "Ljava/lang/String;", "IsEnabledMessage", "Lkotlin/Function1;", "", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "Landroid/view/View;", "FlutterError", "IsEnabledMessageCompanion", "Landroid/content/Context;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder<T extends View> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public String IsEnabledMessage;
        Function1<? super T, Unit> ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public T FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public Context ColorUtils;

        public final SomaBottomSheetDialog<T> ColorUtils(Context p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils = p0;
            int i = ContextExtensionKt.ToggleMessage(p0, R.attr.FlutterError).resourceId;
            if (i == 0) {
                i = R.style.ColorUtilsCompanion;
            }
            return new SomaBottomSheetDialog<>(this, i, null);
        }
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public /* synthetic */ SomaBottomSheetDialog(Builder builder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder, i);
    }
}
