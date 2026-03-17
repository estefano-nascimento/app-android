package com.xpinc.soma.shortcuts.lg;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.xpinc.soma.shortcuts.R;
import com.xpinc.soma.shortcuts.databinding.SomaShortcutLgNormalBinding;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R.\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010#\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'"}, d2 = {"Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "()V", "ColorUtilsCompanion", "IsEnabledMessage", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutLgNormalBinding;", "ColorUtils", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutLgNormalBinding;", "IsEnabledMessageCompanion", "I", "ToggleMessage", "WakelockPlusApi", "Messages_gKt", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGVO;", "value", "shortcutLGVO", "Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGVO;", "getShortcutLGVO", "()Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGVO;", "setShortcutLGVO", "(Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGVO;)V", "", "isChecked", "Z", "()Z", "setChecked", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaShortcutLGNormal extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SomaShortcutLgNormalBinding IsEnabledMessageCompanion;
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int Messages_gKt;
    private int WakelockPlusApiCompanion;
    private boolean isChecked;
    private SomaShortcutLGVO shortcutLGVO;

    public /* synthetic */ SomaShortcutLGNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLGNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaShortcutLgNormalBinding somaShortcutLgNormalBindingIsEnabledMessageCompanion = SomaShortcutLgNormalBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaShortcutLgNormalBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = somaShortcutLgNormalBindingIsEnabledMessageCompanion;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        TextViewCompat.FlutterError(this.IsEnabledMessageCompanion.ColorUtilsCompanion, typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0));
        this.WakelockPlusApi = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompat);
        this.Messages_gKt = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21);
        this.IsEnabledMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaControllerCallback_Parcel);
        this.FlutterError = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaSession);
        this.ColorUtilsCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaSessionStubProxy);
        this.ColorUtils = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaSessionStub);
        int iColorUtilsCompanion = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatCallback);
        this.IsEnabledMessageCompanion.FlutterError.getLayoutParams().height = iColorUtilsCompanion;
        this.IsEnabledMessageCompanion.FlutterError.getLayoutParams().width = iColorUtilsCompanion;
        this.ToggleMessageCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaSession_Parcel);
        this.WakelockPlusApiCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatCallbackMessageHandler);
        ColorUtilsCompanion();
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setTextColor(this.isChecked ? this.Messages_gKt : this.WakelockPlusApi);
        IsEnabledMessage();
        FlutterError();
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setShortcutLGVO(SomaShortcutLGVO somaShortcutLGVO) {
        this.shortcutLGVO = somaShortcutLGVO;
        FlutterError();
    }

    public final void setChecked(boolean z) {
        if (z != this.isChecked) {
            this.isChecked = z;
            ColorUtilsCompanion();
            int i = this.WakelockPlusApi;
            if (this.isChecked) {
                i = this.Messages_gKt;
            }
            this.IsEnabledMessageCompanion.ColorUtilsCompanion.setTextColor(i);
            IsEnabledMessage();
        }
    }

    private final void FlutterError() {
        Integer num;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        SomaShortcutLGVO somaShortcutLGVO = this.shortcutLGVO;
        somaTextView.setText(somaShortcutLGVO != null ? somaShortcutLGVO.IsEnabledMessage : null);
        SomaShortcutLGVO somaShortcutLGVO2 = this.shortcutLGVO;
        String str = somaShortcutLGVO2 != null ? somaShortcutLGVO2.ColorUtils : null;
        if (str == null || str.length() == 0) {
            this.IsEnabledMessageCompanion.ColorUtils.setVisibility(8);
        } else {
            this.IsEnabledMessageCompanion.ColorUtils.setVisibility(0);
            SomaBadgeNotification somaBadgeNotification = this.IsEnabledMessageCompanion.ColorUtils;
            SomaShortcutLGVO somaShortcutLGVO3 = this.shortcutLGVO;
            somaBadgeNotification.setText(somaShortcutLGVO3 != null ? somaShortcutLGVO3.ColorUtils : null);
        }
        SomaShortcutLGVO somaShortcutLGVO4 = this.shortcutLGVO;
        if (somaShortcutLGVO4 == null || (num = somaShortcutLGVO4.FlutterError) == null) {
            return;
        }
        this.IsEnabledMessageCompanion.FlutterError.setImageResource(num.intValue());
    }

    private final void ColorUtilsCompanion() {
        int i = this.ColorUtilsCompanion;
        int i2 = this.IsEnabledMessage;
        if (this.isChecked) {
            i = this.ColorUtils;
            i2 = this.FlutterError;
        }
        SomaBadgeNotification somaBadgeNotification = this.IsEnabledMessageCompanion.ColorUtils;
        somaBadgeNotification.setBadgeTextColor(i);
        somaBadgeNotification.setBadgeBackgroundColor(i2);
    }

    private final void IsEnabledMessage() {
        int i = this.ToggleMessageCompanion;
        if (this.isChecked) {
            i = this.WakelockPlusApiCompanion;
        }
        AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.FlutterError;
        Intrinsics.checkNotNull(appCompatImageView);
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
    }

    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final SomaShortcutLGVO getShortcutLGVO() {
        return this.shortcutLGVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLGNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLGNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLGNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
