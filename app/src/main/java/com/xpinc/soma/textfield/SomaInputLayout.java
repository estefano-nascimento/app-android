package com.xpinc.soma.textfield;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputLayout;
import com.xpinc.soma.utils.AttrExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0016\u0018\u0000 72\u00020\u0001:\u00017B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\u0013\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010#R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010#R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010#R\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010#R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010#R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010#R\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010#R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010#R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010#R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010#R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010#R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010#R\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010#R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010#R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010#R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010#R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010#"}, d2 = {"Lcom/xpinc/soma/textfield/SomaInputLayout;", "Lcom/google/android/material/textfield/TextInputLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "errorText", "", "setError", "(Ljava/lang/CharSequence;)V", "message", "setSuccess", "setInfo", "IsEnabledMessage", "()V", "", "onCreateDrawableState", "(I)[I", "", "enabled", "setEnabled", "(Z)V", "ICustomTabsService", "Z", "IsEnabledMessageCompanion", "_BOUNDARY", "FlutterError", "ICustomTabsCallbackDefault", "ToggleMessage", "I", "ColorUtils", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ColorUtilsCompanion", "ICustomTabsCallback", "Messages_gKt", "ICustomTabsCallbackStubProxy", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApiCodec", "_CREATION", "WakelockPlusApi", "ICustomTabsService_Parcel", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "CoroutineDebuggingKt", "WakelockPlusApiCompanioncodec2", "ICustomTabsCallbackStub", "ICustomTabsCallback_Parcel", "ICustomTabsServiceDefault", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class SomaInputLayout extends TextInputLayout {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int _BOUNDARY;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private int CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private int ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private int ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ICustomTabsCallback;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int ToggleMessage;
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private int WakelockPlusApi;
    private static final int[] ColorUtilsCompanion = {R.attr.ColorUtilsCompanion};
    private static final int[] FlutterError = {R.attr.ColorUtils};
    private static final int[] IsEnabledMessageCompanion = {R.attr.IsEnabledMessage};

    public /* synthetic */ SomaInputLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? com.google.android.material.R.attr.textInputStyle : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaInputLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ColorUtils = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompat);
        this.WakelockPlusApiCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatCallback);
        this.WakelockPlusApiCodec = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IMediaSession_Parcel);
        this.ICustomTabsCallback = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21);
        this._BOUNDARY = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatCallbackMessageHandler);
        this.Messages_gKt = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatTransportControls);
        this.WakelockPlusApi = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatPlaybackInfo);
        this.WakelockPlusApiCompanioncodec2 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatMediaControllerImplBase);
        this.ICustomTabsCallbackDefault = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatMediaControllerImplApi29);
        this.ICustomTabsServiceDefault = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatTransportControlsApi21);
        this.ColorUtilsCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver);
        this.ToggleMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatMediaControllerImpl);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatCallbackStubCompat);
        this._CREATION = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback);
        this.ICustomTabsCallback_Parcel = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatMediaControllerImplApi21);
        this.ToggleMessageCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompat);
        this.ArtificialStackFrames = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatTransportControlsApi24);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatTransportControlsApi29);
        this.CoroutineDebuggingKt = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatTransportControlsApi23);
        this.ICustomTabsCallbackStub = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatTransportControlsBase);
        ColorUtilsCompanion(this, false, false, false, 7);
        setHelperText(null);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setError(CharSequence errorText) {
        super.setError(errorText);
        ColorUtilsCompanion(this, false, true, false, 5);
        if (errorText != null) {
            setHelperText(errorText);
        } else {
            ColorUtilsCompanion(this, false, false, false, 7);
            setHelperText(null);
        }
    }

    public final void setSuccess(CharSequence message) {
        ColorUtilsCompanion(this, true, false, false, 6);
        if (message != null) {
            setHelperText(message);
        } else {
            ColorUtilsCompanion(this, false, false, false, 7);
            setHelperText(null);
        }
    }

    public final void setInfo(CharSequence message) {
        ColorUtilsCompanion(this, false, false, true, 3);
        if (message != null) {
            setHelperText(message);
        } else {
            ColorUtilsCompanion(this, false, false, false, 7);
            setHelperText(null);
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaInputLayout somaInputLayout, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        somaInputLayout.IsEnabledMessageCompanion = z;
        somaInputLayout.FlutterError = z2;
        somaInputLayout.IsEnabledMessage = z3;
        somaInputLayout.IsEnabledMessage();
        somaInputLayout.refreshDrawableState();
    }

    private final void IsEnabledMessage() {
        if (isEnabled()) {
            if (!this.FlutterError) {
                if (!this.IsEnabledMessageCompanion) {
                    if (this.IsEnabledMessage) {
                        setBoxStrokeColor(this.WakelockPlusApiCodec);
                        setHelperTextColor(ColorStateList.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1));
                        setDefaultHintTextColor(ColorStateList.valueOf(this.WakelockPlusApiCompanioncodec2));
                        setStartIconTintList(ColorStateList.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
                        return;
                    }
                    setBoxStrokeColor(this.ICustomTabsCallback);
                    setHelperTextColor(ColorStateList.valueOf(this._CREATION));
                    setDefaultHintTextColor(ColorStateList.valueOf(this.ICustomTabsCallbackDefault));
                    setStartIconTintList(ColorStateList.valueOf(this.CoroutineDebuggingKt));
                    return;
                }
                setBoxStrokeColor(this.WakelockPlusApiCompanion);
                setHelperTextColor(ColorStateList.valueOf(this.ToggleMessage));
                setDefaultHintTextColor(ColorStateList.valueOf(this.WakelockPlusApi));
                setStartIconTintList(ColorStateList.valueOf(this.ArtificialStackFrames));
                return;
            }
            setBoxStrokeColor(this.ColorUtils);
            setHelperTextColor(ColorStateList.valueOf(this.ColorUtilsCompanion));
            setDefaultHintTextColor(ColorStateList.valueOf(this.Messages_gKt));
            setStartIconTintList(ColorStateList.valueOf(this.ToggleMessageCompanion));
            return;
        }
        setBoxStrokeColor(this._BOUNDARY);
        setHelperTextColor(ColorStateList.valueOf(this.ICustomTabsCallback_Parcel));
        setDefaultHintTextColor(ColorStateList.valueOf(this.ICustomTabsServiceDefault));
        setStartIconTintList(ColorStateList.valueOf(this.ICustomTabsCallbackStub));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int p0) {
        if (this.IsEnabledMessageCompanion) {
            int[] iArrOnCreateDrawableState = super.onCreateDrawableState(p0 + 1);
            TextInputLayout.mergeDrawableStates(iArrOnCreateDrawableState, FlutterError);
            return iArrOnCreateDrawableState;
        }
        if (this.FlutterError) {
            int[] iArrOnCreateDrawableState2 = super.onCreateDrawableState(p0 + 1);
            TextInputLayout.mergeDrawableStates(iArrOnCreateDrawableState2, ColorUtilsCompanion);
            return iArrOnCreateDrawableState2;
        }
        if (this.IsEnabledMessage) {
            int[] iArrOnCreateDrawableState3 = super.onCreateDrawableState(p0 + 1);
            TextInputLayout.mergeDrawableStates(iArrOnCreateDrawableState3, IsEnabledMessageCompanion);
            return iArrOnCreateDrawableState3;
        }
        int[] iArrOnCreateDrawableState4 = super.onCreateDrawableState(p0 + 1);
        Unit unit = Unit.INSTANCE;
        return iArrOnCreateDrawableState4;
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        IsEnabledMessage();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInputLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInputLayout(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
