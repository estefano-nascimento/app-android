package com.xpinc.soma.shortcuts.sm;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.xpinc.soma.shortcuts.R;
import com.xpinc.soma.shortcuts.databinding.SomaShortcutSmNormalBinding;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R.\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010#\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'"}, d2 = {"Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutSmNormalBinding;", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutSmNormalBinding;", "IsEnabledMessage", "I", "ColorUtils", "WakelockPlusApi", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Messages_gKt", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "value", "shortcutSMVO", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "getShortcutSMVO", "()Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;", "setShortcutSMVO", "(Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO;)V", "", "isChecked", "Z", "()Z", "setChecked", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaShortcutSMNormal extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaShortcutSmNormalBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int FlutterError;
    private int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int ToggleMessageCompanion;
    private boolean isChecked;
    private SomaShortcutSMVO shortcutSMVO;

    public /* synthetic */ SomaShortcutSMNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaShortcutSMNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaShortcutSmNormalBinding somaShortcutSmNormalBindingIsEnabledMessage = SomaShortcutSmNormalBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaShortcutSmNormalBindingIsEnabledMessage, "");
        this.IsEnabledMessage = somaShortcutSmNormalBindingIsEnabledMessage;
        setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatCallbackCallbackHandler, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessage.ColorUtilsCompanion.setTextAppearance(getContext(), typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatMediaSessionImplApi22, 0));
        this.ToggleMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplBase);
        this.WakelockPlusApi = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession);
        this.ColorUtilsCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompat1);
        this.ColorUtils = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi181);
        this.IsEnabledMessageCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi21);
        this.FlutterError = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi19);
        int iColorUtilsCompanion = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi28);
        this.IsEnabledMessage.IsEnabledMessage.getLayoutParams().height = iColorUtilsCompanion;
        this.IsEnabledMessage.IsEnabledMessage.getLayoutParams().width = iColorUtilsCompanion;
        this.ToggleMessageCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi191);
        this.Messages_gKt = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi18);
        IsEnabledMessageCompanion();
        this.IsEnabledMessage.ColorUtilsCompanion.setTextColor(this.isChecked ? this.WakelockPlusApi : this.ToggleMessage);
        ColorUtilsCompanion();
        FlutterError();
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setShortcutSMVO(SomaShortcutSMVO somaShortcutSMVO) {
        this.shortcutSMVO = somaShortcutSMVO;
        FlutterError();
    }

    public final void setChecked(boolean z) {
        if (z != this.isChecked) {
            this.isChecked = z;
            IsEnabledMessageCompanion();
            int i = this.ToggleMessage;
            if (this.isChecked) {
                i = this.WakelockPlusApi;
            }
            this.IsEnabledMessage.ColorUtilsCompanion.setTextColor(i);
            ColorUtilsCompanion();
        }
    }

    private final void FlutterError() {
        SomaShortcutSMVO somaShortcutSMVO = this.shortcutSMVO;
        if (somaShortcutSMVO != null) {
            this.IsEnabledMessage.ColorUtilsCompanion.setText(somaShortcutSMVO.getIsEnabledMessageCompanion());
            this.IsEnabledMessage.ColorUtils.setVisibility(8);
            this.IsEnabledMessage.IsEnabledMessage.setImageResource(somaShortcutSMVO.getColorUtils());
            if (somaShortcutSMVO instanceof SomaShortcutSMVO.Badge) {
                this.IsEnabledMessage.ColorUtils.setVisibility(0);
                this.IsEnabledMessage.ColorUtils.setText(((SomaShortcutSMVO.Badge) somaShortcutSMVO).ColorUtils);
            }
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.ColorUtilsCompanion;
        if (this.isChecked) {
            i = this.FlutterError;
            i2 = this.ColorUtils;
        }
        SomaBadgeNotification somaBadgeNotification = this.IsEnabledMessage.ColorUtils;
        somaBadgeNotification.setBadgeTextColor(i);
        somaBadgeNotification.setBadgeBackgroundColor(i2);
    }

    private final void ColorUtilsCompanion() {
        int i = this.ToggleMessageCompanion;
        if (this.isChecked) {
            i = this.Messages_gKt;
        }
        AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessage;
        Intrinsics.checkNotNull(appCompatImageView);
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
    }

    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final SomaShortcutSMVO getShortcutSMVO() {
        return this.shortcutSMVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutSMNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutSMNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutSMNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
