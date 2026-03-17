package com.xpinc.soma.tagfilter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.tagfilter.databinding.SomaTagFilterBinding;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J'\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR*\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#"}, d2 = {"Lcom/xpinc/soma/tagfilter/SomaTagFilterV2;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "enabled", "", "setEnabled", "(Z)V", "selected", "setSelected", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroid/content/res/ColorStateList;", "(III)Landroid/content/res/ColorStateList;", "Lcom/xpinc/soma/tagfilter/databinding/SomaTagFilterBinding;", "FlutterError", "Lcom/xpinc/soma/tagfilter/databinding/SomaTagFilterBinding;", "ColorUtils", "Lcom/xpinc/soma/tagfilter/SomaTagFilterV2VO;", "value", "somaTagFilterV2VO", "Lcom/xpinc/soma/tagfilter/SomaTagFilterV2VO;", "getSomaTagFilterV2VO", "()Lcom/xpinc/soma/tagfilter/SomaTagFilterV2VO;", "setSomaTagFilterV2VO", "(Lcom/xpinc/soma/tagfilter/SomaTagFilterV2VO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaTagFilterV2 extends CardView {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaTagFilterBinding ColorUtils;
    private SomaTagFilterV2VO somaTagFilterV2VO;

    public /* synthetic */ SomaTagFilterV2(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.FlutterError : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaTagFilterV2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaTagFilterBinding somaTagFilterBindingColorUtils = SomaTagFilterBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaTagFilterBindingColorUtils, "");
        this.ColorUtils = somaTagFilterBindingColorUtils;
        this.somaTagFilterV2VO = new SomaTagFilterV2VO(null, null, null, null, null, null, 63, null);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.ColorUtils.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.tagfilter.SomaTagFilterV2$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaTagFilterV2.ColorUtils(this.IsEnabledMessage, view);
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ColorUtils.WakelockPlusApi.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        this.ColorUtils.IsEnabledMessageCompanion.setBadgeBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackStubProxy, 0));
        this.ColorUtils.IsEnabledMessage.setBadgeBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionDefault, 0));
        this.ColorUtils.IsEnabledMessageCompanion.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession, 0));
        this.ColorUtils.IsEnabledMessage.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0));
        AppCompatImageView appCompatImageView = this.ColorUtils.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0));
        AppCompatImageView appCompatImageView2 = this.ColorUtils.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStub, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackMessageHandler, 0);
        int color3 = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0);
        this.ColorUtils.ColorUtils.setImageTintList(IsEnabledMessageCompanion(color, color2, color3));
        this.ColorUtils.ColorUtilsCompanion.setImageTintList(IsEnabledMessageCompanion(color, color2, color3));
        this.ColorUtils.WakelockPlusApi.setTextColor(IsEnabledMessageCompanion(color, color2, color3));
        ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundColor(ContextCompat.getColor(getContext(), android.R.color.transparent));
    }

    public final void setSomaTagFilterV2VO(SomaTagFilterV2VO somaTagFilterV2VO) {
        Intrinsics.checkNotNullParameter(somaTagFilterV2VO, "");
        this.somaTagFilterV2VO = somaTagFilterV2VO;
        ColorUtilsCompanion();
    }

    @Override // android.view.View
    public final void setEnabled(boolean enabled) {
        SomaTagFilterBinding somaTagFilterBinding = this.ColorUtils;
        somaTagFilterBinding.FlutterError.setEnabled(enabled);
        somaTagFilterBinding.WakelockPlusApi.setEnabled(enabled);
        somaTagFilterBinding.ColorUtils.setEnabled(enabled);
        somaTagFilterBinding.ColorUtilsCompanion.setEnabled(enabled);
        super.setEnabled(enabled);
    }

    @Override // android.view.View
    public final void setSelected(boolean selected) {
        this.ColorUtils.FlutterError.setSelected(selected);
        super.setSelected(selected);
    }

    private static ColorStateList IsEnabledMessageCompanion(int p0, int p1, int p2) {
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{android.R.attr.state_selected}, new int[]{-16842913}}, new int[]{p0, p1, p2});
    }

    public static /* synthetic */ void ColorUtils(SomaTagFilterV2 somaTagFilterV2, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaTagFilterV2, "");
            somaTagFilterV2.setSelected(!somaTagFilterV2.isSelected());
        } finally {
            Callback.onClick_exit();
        }
    }

    private final void IsEnabledMessage() {
        String str = this.somaTagFilterV2VO.ColorUtilsCompanion;
        if (str == null || StringsKt.isBlank(str)) {
            SomaBadgeNotification somaBadgeNotification = this.ColorUtils.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaBadgeNotification, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaBadgeNotification);
            if (this.somaTagFilterV2VO.IsEnabledMessage != null) {
                AppCompatImageView appCompatImageView = this.ColorUtils.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
                ViewExtentionKt.FlutterError(appCompatImageView);
                return;
            } else {
                AppCompatImageView appCompatImageView2 = this.ColorUtils.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
                ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView2);
                return;
            }
        }
        SomaBadgeNotification somaBadgeNotification2 = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaBadgeNotification2, "");
        ViewExtentionKt.FlutterError(somaBadgeNotification2);
        AppCompatImageView appCompatImageView3 = this.ColorUtils.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "");
        ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView3);
    }

    private final void IsEnabledMessageCompanion() {
        String str = this.somaTagFilterV2VO.FlutterError;
        if (str == null || StringsKt.isBlank(str)) {
            SomaBadgeNotification somaBadgeNotification = this.ColorUtils.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(somaBadgeNotification, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaBadgeNotification);
            if (this.somaTagFilterV2VO.IsEnabledMessageCompanion != null) {
                AppCompatImageView appCompatImageView = this.ColorUtils.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
                ViewExtentionKt.FlutterError(appCompatImageView);
                return;
            } else {
                AppCompatImageView appCompatImageView2 = this.ColorUtils.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
                ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView2);
                return;
            }
        }
        SomaBadgeNotification somaBadgeNotification2 = this.ColorUtils.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaBadgeNotification2, "");
        ViewExtentionKt.FlutterError(somaBadgeNotification2);
        AppCompatImageView appCompatImageView3 = this.ColorUtils.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "");
        ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView3);
    }

    private final void ColorUtilsCompanion() {
        String str = this.somaTagFilterV2VO.ColorUtils;
        if (str == null) {
            SomaTextView somaTextView = this.ColorUtils.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
        } else {
            SomaTextView somaTextView2 = this.ColorUtils.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ViewExtentionKt.FlutterError(somaTextView2);
            this.ColorUtils.WakelockPlusApi.setText(str);
        }
        String str2 = this.somaTagFilterV2VO.ColorUtilsCompanion;
        if (str2 != null) {
            this.ColorUtils.IsEnabledMessageCompanion.setText(str2);
        }
        String str3 = this.somaTagFilterV2VO.FlutterError;
        if (str3 != null) {
            this.ColorUtils.IsEnabledMessage.setText(str3);
        }
        Integer num = this.somaTagFilterV2VO.IsEnabledMessageCompanion;
        if (num != null) {
            this.ColorUtils.ColorUtilsCompanion.setImageResource(num.intValue());
        }
        Integer num2 = this.somaTagFilterV2VO.IsEnabledMessage;
        if (num2 != null) {
            this.ColorUtils.ColorUtils.setImageResource(num2.intValue());
        }
        Integer num3 = this.somaTagFilterV2VO.Messages_gKt;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            AppCompatImageView appCompatImageView = this.ColorUtils.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, ContextExtensionKt.IsEnabledMessageCompanion(context, iIntValue));
        }
        IsEnabledMessage();
        IsEnabledMessageCompanion();
    }

    public final SomaTagFilterV2VO getSomaTagFilterV2VO() {
        return this.somaTagFilterV2VO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTagFilterV2(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTagFilterV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTagFilterV2(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
