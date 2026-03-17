package com.xpinc.soma.cells;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dynatrace.android.callback.Callback;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cells.databinding.SomaStockItemViewBinding;
import com.xpinc.soma.cells.databinding.SomaStockItemViewSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010'\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010\u001b\u001a\u00020(8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b+\u0010\u0017R\u0016\u0010)\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b-\u0010\u0017R\u0016\u0010/\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0017R\u0016\u0010\u001e\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b0\u0010\u0017R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010-\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u0010\u0017R\u0018\u00103\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u00102R*\u00105\u001a\u0002042\u0006\u0010\"\u001a\u0002048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R.\u0010;\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010A\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010\u0017\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER.\u0010G\u001a\u0004\u0018\u00010F2\b\u0010\"\u001a\u0004\u0018\u00010F8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR.\u0010M\u001a\u0004\u0018\u0001012\b\u0010\"\u001a\u0004\u0018\u0001018\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u00102\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR.\u0010R\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010<\u001a\u0004\bS\u0010>\"\u0004\bT\u0010@R*\u0010U\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010\u0017\u001a\u0004\bV\u0010C\"\u0004\bW\u0010ER\"\u0010.\u001a\u0004\u0018\u00010\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\f8\u0006@BX\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010<R.\u0010\"\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010<\u001a\u0004\bX\u0010>\"\u0004\bY\u0010@R*\u0010Z\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010\u0017\u001a\u0004\b[\u0010C\"\u0004\b\\\u0010ER*\u0010]\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010\u0017\u001a\u0004\b^\u0010C\"\u0004\b_\u0010ER.\u0010`\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010$\"\u0004\bc\u0010&R.\u0010d\u001a\u0004\u0018\u0001012\b\u0010\"\u001a\u0004\u0018\u0001018\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u00102\u001a\u0004\be\u0010O\"\u0004\bf\u0010QR.\u0010g\u001a\u0004\u0018\u00010F2\b\u0010\"\u001a\u0004\u0018\u00010F8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bg\u0010H\u001a\u0004\bh\u0010J\"\u0004\bi\u0010L"}, d2 = {"Lcom/xpinc/soma/cells/SomaStockItemView;", "Landroid/widget/RelativeLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "change", "", "high", "", "setChange", "(Ljava/lang/String;Z)V", "(IZ)V", "IsEnabledMessageCompanion", "Landroid/util/AttributeSet;", "IsEnabledMessage", "I", "ColorUtils", "FlutterError", "Lcom/xpinc/soma/cells/databinding/SomaStockItemViewBinding;", "WakelockPlusApiCompanion", "Lcom/xpinc/soma/cells/databinding/SomaStockItemViewBinding;", "Lcom/xpinc/soma/cells/databinding/SomaStockItemViewSkeletonBinding;", "ToggleMessageCompanion", "Lcom/xpinc/soma/cells/databinding/SomaStockItemViewSkeletonBinding;", "ColorUtilsCompanion", "Landroid/view/View;", "value", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "currentView", "Landroid/view/ContextThemeWrapper;", "ToggleMessage", "Landroid/view/ContextThemeWrapper;", "WakelockPlusApiCompanioncodec2", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "WakelockPlusApi", "ArtificialStackFrames", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "ticker", "Ljava/lang/String;", "getTicker", "()Ljava/lang/String;", "setTicker", "(Ljava/lang/String;)V", "tickerResource", "getTickerResource", "()I", "setTickerResource", "(I)V", "Landroid/graphics/Bitmap;", "avatarBitmap", "Landroid/graphics/Bitmap;", "getAvatarBitmap", "()Landroid/graphics/Bitmap;", "setAvatarBitmap", "(Landroid/graphics/Bitmap;)V", "avatarDrawable", "getAvatarDrawable", "()Landroid/graphics/drawable/Drawable;", "setAvatarDrawable", "(Landroid/graphics/drawable/Drawable;)V", "name", "getName", "setName", "nameResource", "getNameResource", "setNameResource", "getValue", "setValue", "valueResource", "getValueResource", "setValueResource", "contentResource", "getContentResource", "setContentResource", "contentView", "Landroid/view/View;", "getContentView", "setContentView", "contentDrawable", "getContentDrawable", "setContentDrawable", "contentBitmap", "getContentBitmap", "setContentBitmap"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaStockItemView extends RelativeLayout implements StateComponent {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String WakelockPlusApiCodec;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ArtificialStackFrames;
    private final int IsEnabledMessage;
    private final AttributeSet IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Drawable WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ContextThemeWrapper WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private SomaStockItemViewSkeletonBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private SomaStockItemViewBinding ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private int Messages_gKt;
    private Bitmap avatarBitmap;
    private Drawable avatarDrawable;
    private Bitmap contentBitmap;
    private Drawable contentDrawable;
    private int contentResource;
    private View contentView;
    private StateComponent.State currentState;
    private String name;
    private int nameResource;
    private String ticker;
    private int tickerResource;
    private String value;
    private int valueResource;

    public /* synthetic */ SomaStockItemView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.WakelockPlusApiCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaStockItemView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = attributeSet;
        this.IsEnabledMessage = i;
        this.FlutterError = i2;
        this.WakelockPlusApiCompanion = new ContextThemeWrapper(context, i2);
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IResultReceiver2Default, i, i2);
        setTicker(typedArrayObtainStyledAttributes.getString(R.styleable.BackEventCompatCompanion));
        setName(typedArrayObtainStyledAttributes.getString(R.styleable.ResultReceiverMyResultReceiver));
        setChange(typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiver2_Parcel), typedArrayObtainStyledAttributes.getBoolean(R.styleable.ResultReceiverMyRunnable, false));
        setValue(typedArrayObtainStyledAttributes.getString(R.styleable.Api34Impl));
        setContentResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ActivityViewModelLazyKtviewModels1, 0));
        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels2, 0);
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModels4, 0);
        this.ArtificialStackFrames = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise1, 0);
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        SomaStockItemViewBinding somaStockItemViewBinding2 = null;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        SomaTextView somaTextView = somaStockItemViewBinding.ToggleMessage;
        if (somaTextView != null) {
            somaTextView.setTextColor(this.WakelockPlusApi);
        }
        SomaStockItemViewBinding somaStockItemViewBinding3 = this.ColorUtils;
        if (somaStockItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding3 = null;
        }
        SomaTextView somaTextView2 = somaStockItemViewBinding3.Messages_gKt;
        if (somaTextView2 != null) {
            somaTextView2.setTextColor(this.ArtificialStackFrames);
        }
        SomaStockItemViewBinding somaStockItemViewBinding4 = this.ColorUtils;
        if (somaStockItemViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaStockItemViewBinding2 = somaStockItemViewBinding4;
        }
        SomaTextView somaTextView3 = somaStockItemViewBinding2.ToggleMessageCompanion;
        if (somaTextView3 != null) {
            somaTextView3.setTextColor(this.ToggleMessageCompanion);
        }
        this.Messages_gKt = typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiver1, 0);
        this.Messages_gKt = typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiver1, 0);
        this.ToggleMessage = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKt, 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityViewModelLazyKtviewModelsfactoryPromise2, 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ActivityViewModelLazyKtviewModels3);
        typedArrayObtainStyledAttributes.recycle();
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cells.SomaStockItemView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaStockItemView.IsEnabledMessageCompanion(view);
            }
        });
    }

    public final View getCurrentView() {
        SomaStockItemViewBinding somaStockItemViewBinding = null;
        SomaStockItemViewSkeletonBinding somaStockItemViewSkeletonBinding = null;
        if (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()] == 1) {
            SomaStockItemViewSkeletonBinding somaStockItemViewSkeletonBinding2 = this.ColorUtilsCompanion;
            if (somaStockItemViewSkeletonBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaStockItemViewSkeletonBinding = somaStockItemViewSkeletonBinding2;
            }
            ShimmerFrameLayout shimmerFrameLayout = somaStockItemViewSkeletonBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(shimmerFrameLayout, "");
            return shimmerFrameLayout;
        }
        SomaStockItemViewBinding somaStockItemViewBinding2 = this.ColorUtils;
        if (somaStockItemViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaStockItemViewBinding = somaStockItemViewBinding2;
        }
        ConstraintLayout constraintLayout = somaStockItemViewBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        return constraintLayout;
    }

    public final void setTicker(String str) {
        this.ticker = str;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        somaStockItemViewBinding.ToggleMessage.setText(str);
    }

    public final void setTickerResource(int i) {
        this.tickerResource = i;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        somaStockItemViewBinding.ToggleMessage.setText(i);
    }

    public final void setAvatarBitmap(Bitmap bitmap) {
        this.avatarBitmap = bitmap;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        SomaStockItemViewBinding somaStockItemViewBinding2 = null;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        CardView cardView = somaStockItemViewBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        cardView.setVisibility(0);
        if (bitmap != null) {
            SomaStockItemViewBinding somaStockItemViewBinding3 = this.ColorUtils;
            if (somaStockItemViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaStockItemViewBinding2 = somaStockItemViewBinding3;
            }
            ImageView imageView = somaStockItemViewBinding2.IsEnabledMessageCompanion;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    public final void setAvatarDrawable(Drawable drawable) {
        this.avatarDrawable = drawable;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        SomaStockItemViewBinding somaStockItemViewBinding2 = null;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        CardView cardView = somaStockItemViewBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        cardView.setVisibility(0);
        if (drawable != null) {
            SomaStockItemViewBinding somaStockItemViewBinding3 = this.ColorUtils;
            if (somaStockItemViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaStockItemViewBinding2 = somaStockItemViewBinding3;
            }
            ImageView imageView = somaStockItemViewBinding2.IsEnabledMessageCompanion;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
        }
    }

    public final void setName(String str) {
        this.name = str;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        somaStockItemViewBinding.Messages_gKt.setText(this.name);
    }

    public final void setNameResource(int i) {
        this.nameResource = i;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        somaStockItemViewBinding.Messages_gKt.setText(i);
    }

    public final void setChange(String change, boolean high) {
        this.WakelockPlusApiCodec = change;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        SomaStockItemViewBinding somaStockItemViewBinding2 = null;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        somaStockItemViewBinding.IsEnabledMessage.setText(change);
        SomaStockItemViewBinding somaStockItemViewBinding3 = this.ColorUtils;
        if (somaStockItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaStockItemViewBinding2 = somaStockItemViewBinding3;
        }
        somaStockItemViewBinding2.IsEnabledMessage.setTextColor(high ? this.Messages_gKt : this.ToggleMessage);
    }

    public final void setChange(int change, boolean high) {
        setChange(this.WakelockPlusApiCompanion.getString(change), high);
    }

    public final void setValue(String str) {
        this.value = str;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        somaStockItemViewBinding.ToggleMessageCompanion.setText(str);
    }

    public final void setValueResource(int i) {
        this.valueResource = i;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        somaStockItemViewBinding.ToggleMessageCompanion.setText(i);
    }

    public final void setContentResource(int i) {
        this.contentResource = i;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        SomaStockItemViewBinding somaStockItemViewBinding2 = null;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        FrameLayout frameLayout = somaStockItemViewBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        frameLayout.setVisibility(0);
        SomaStockItemViewBinding somaStockItemViewBinding3 = this.ColorUtils;
        if (somaStockItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaStockItemViewBinding2 = somaStockItemViewBinding3;
        }
        FrameLayout frameLayout2 = somaStockItemViewBinding2.ColorUtilsCompanion;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
            ImageView imageView = new ImageView(this.WakelockPlusApiCompanion);
            imageView.setImageResource(i);
            frameLayout2.addView(imageView);
        }
    }

    public final void setContentView(View view) {
        this.contentView = view;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        SomaStockItemViewBinding somaStockItemViewBinding2 = null;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        FrameLayout frameLayout = somaStockItemViewBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        frameLayout.setVisibility(0);
        SomaStockItemViewBinding somaStockItemViewBinding3 = this.ColorUtils;
        if (somaStockItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaStockItemViewBinding2 = somaStockItemViewBinding3;
        }
        FrameLayout frameLayout2 = somaStockItemViewBinding2.ColorUtilsCompanion;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(view);
        }
    }

    public final void setContentDrawable(Drawable drawable) {
        this.contentDrawable = drawable;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        FrameLayout frameLayout = somaStockItemViewBinding.ColorUtilsCompanion;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            ImageView imageView = new ImageView(this.WakelockPlusApiCompanion);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView);
        }
    }

    public final void setContentBitmap(Bitmap bitmap) {
        this.contentBitmap = bitmap;
        SomaStockItemViewBinding somaStockItemViewBinding = this.ColorUtils;
        if (somaStockItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding = null;
        }
        FrameLayout frameLayout = somaStockItemViewBinding.ColorUtilsCompanion;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            ImageView imageView = new ImageView(this.WakelockPlusApiCompanion);
            imageView.setImageBitmap(bitmap);
            frameLayout.addView(imageView);
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(View view) {
        Callback.onClick_enter(view);
        try {
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        SomaStockItemViewBinding somaStockItemViewBinding = null;
        SomaStockItemViewSkeletonBinding somaStockItemViewSkeletonBinding = null;
        if (getCurrentState() == StateComponent.State.WakelockPlusApi) {
            this.ColorUtilsCompanion = SomaStockItemViewSkeletonBinding.ColorUtilsCompanion(LayoutInflater.from(getContext()), this);
            removeAllViews();
            SomaStockItemViewSkeletonBinding somaStockItemViewSkeletonBinding2 = this.ColorUtilsCompanion;
            if (somaStockItemViewSkeletonBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaStockItemViewSkeletonBinding2 = null;
            }
            somaStockItemViewSkeletonBinding2.FlutterError.setBackgroundColor(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            SomaStockItemViewSkeletonBinding somaStockItemViewSkeletonBinding3 = this.ColorUtilsCompanion;
            if (somaStockItemViewSkeletonBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaStockItemViewSkeletonBinding = somaStockItemViewSkeletonBinding3;
            }
            somaStockItemViewSkeletonBinding.ColorUtils.setBackground(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            return;
        }
        this.ColorUtils = SomaStockItemViewBinding.FlutterError(LayoutInflater.from(getContext()), this);
        removeAllViews();
        SomaStockItemViewBinding somaStockItemViewBinding2 = this.ColorUtils;
        if (somaStockItemViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding2 = null;
        }
        somaStockItemViewBinding2.ToggleMessage.setTextColor(this.WakelockPlusApi);
        SomaStockItemViewBinding somaStockItemViewBinding3 = this.ColorUtils;
        if (somaStockItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaStockItemViewBinding3 = null;
        }
        somaStockItemViewBinding3.Messages_gKt.setTextColor(this.ArtificialStackFrames);
        SomaStockItemViewBinding somaStockItemViewBinding4 = this.ColorUtils;
        if (somaStockItemViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaStockItemViewBinding = somaStockItemViewBinding4;
        }
        somaStockItemViewBinding.ToggleMessageCompanion.setTextColor(this.ToggleMessageCompanion);
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
    }

    public final int getValueResource() {
        return this.valueResource;
    }

    public final String getValue() {
        return this.value;
    }

    public final int getTickerResource() {
        return this.tickerResource;
    }

    public final String getTicker() {
        return this.ticker;
    }

    public final int getNameResource() {
        return this.nameResource;
    }

    public final String getName() {
        return this.name;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final int getContentResource() {
        return this.contentResource;
    }

    public final Drawable getContentDrawable() {
        return this.contentDrawable;
    }

    public final Bitmap getContentBitmap() {
        return this.contentBitmap;
    }

    public final Drawable getAvatarDrawable() {
        return this.avatarDrawable;
    }

    public final Bitmap getAvatarBitmap() {
        return this.avatarBitmap;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStockItemView(Context context, AttributeSet attributeSet, int i) {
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStockItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaStockItemView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
