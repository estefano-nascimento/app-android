package com.xpinc.soma.modals;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.modals.databinding.SomaModalDialogBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 H2\u00020\u0001:\u0001HB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0013\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b$\u0010\u0018R\u0016\u0010'\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b&\u0010\u0018R\u0016\u0010\"\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b(\u0010\u0018R\u0016\u0010*\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b)\u0010\u0018R\u0016\u0010)\u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b+\u0010\u001eR\u0016\u0010(\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b,\u0010\u0018R\u0016\u0010&\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b-\u0010\u0018R\u0016\u0010+\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b.\u0010\u0018R\u0016\u00100\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b/\u0010\u0018R\u0016\u0010,\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b0\u0010\u0018R\u0016\u0010/\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b1\u0010\u0018R\u0016\u0010.\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b2\u0010\u0018R\u0016\u00104\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b3\u0010\u0018R\u0016\u00105\u001a\u00020\u00168\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b5\u0010\u0018R\u0018\u00102\u001a\u0004\u0018\u0001068\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010-\u001a\u0004\u0018\u0001068\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b \u00108R\u0018\u0010:\u001a\u0004\u0018\u0001068\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b9\u00108R\u0018\u0010;\u001a\u0004\u0018\u0001068\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b;\u00108R\u0018\u0010=\u001a\u0004\u0018\u0001068\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u00103\u001a\u00020>8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b'\u0010?R \u00101\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010@8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b=\u0010AR \u0010B\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010@8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b4\u0010AR\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010@8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b:\u0010AR\u0018\u0010\u001b\u001a\u0004\u0018\u00010C8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\bB\u0010DR\u0016\u0010\u0017\u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\bE\u0010\u001eR\u0016\u0010E\u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b*\u0010\u001eR\u0016\u00109\u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0016\u00107\u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0016\u0010F\u001a\u00020\u00048\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0016\u0010G\u001a\u00020\u00048\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b%\u0010\u001e"}, d2 = {"Lcom/xpinc/soma/modals/SomaModalDialog;", "Landroidx/fragment/app/DialogFragment;", "Landroid/content/Context;", "p0", "", "p1", "p2", "<init>", "(Landroid/content/Context;II)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "Landroid/os/Bundle;", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/xpinc/soma/modals/databinding/SomaModalDialogBinding;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/modals/databinding/SomaModalDialogBinding;", "ColorUtilsCompanion", "", "IPostMessageService", CoreConstants.Wrapper.Type.FLUTTER, "IPostMessageServiceStub", "ColorUtils", "IEngagementSignalsCallbackStub", "IsEnabledMessage", "ITrustedWebActivityCallbackDefault", "I", "FlutterError", "ToggleMessage", "Landroid/graphics/drawable/Drawable;", "Messages_gKt", "Landroid/graphics/drawable/Drawable;", "WakelockPlusApi", "ToggleMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanion", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsCallback", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackDefault", "_BOUNDARY", "CoroutineDebuggingKt", "ICustomTabsService_Parcel", "ICustomTabsService", "IEngagementSignalsCallback", "_CREATION", "ICustomTabsCallbackStubProxy", "", "IEngagementSignalsCallbackStubProxy", "Ljava/lang/String;", "IEngagementSignalsCallback_Parcel", "ICustomTabsCallbackStub", "ICustomTabsServiceDefault", "ICustomTabsServiceStubProxy", "IEngagementSignalsCallbackDefault", "", "Z", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "ICustomTabsServiceStub", "Landroid/text/SpannableStringBuilder;", "Landroid/text/SpannableStringBuilder;", "IPostMessageServiceDefault", "IPostMessageService_Parcel", "IPostMessageServiceStubProxy", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaModalDialog extends DialogFragment {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    public int IPostMessageServiceDefault;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int IEngagementSignalsCallback_Parcel;

    /* JADX INFO: renamed from: CoroutineDebuggingKt */
    public float ICustomTabsCallback;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IPostMessageService_Parcel;

    /* JADX INFO: renamed from: ICustomTabsCallback */
    public float WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault */
    public float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    public Function0<Unit> ICustomTabsServiceStubProxy;
    public float ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel */
    public float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsService */
    public float ICustomTabsCallbackDefault;
    public String ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    public SpannableStringBuilder IEngagementSignalsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    public String IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel */
    public float _BOUNDARY;

    /* JADX INFO: renamed from: IEngagementSignalsCallback */
    public float _CREATION;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    public Function0<Unit> ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStub */
    public float IsEnabledMessage;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    public String ICustomTabsService;

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    public String ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: IPostMessageService */
    public float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from kotlin metadata */
    public int IPostMessageService;

    /* JADX INFO: renamed from: IPostMessageServiceStub */
    public float ColorUtils;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackDefault, reason: from kotlin metadata */
    public int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public SomaModalDialogBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public Drawable WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public String ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public int IPostMessageServiceStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApi */
    public float ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec */
    public float Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public boolean IEngagementSignalsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    public int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1 */
    public float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2 */
    public float ArtificialStackFrames;

    /* JADX INFO: renamed from: _BOUNDARY */
    public float CoroutineDebuggingKt;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    public Function0<Unit> ICustomTabsServiceStub;

    public /* synthetic */ SomaModalDialog(Context context, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    private SomaModalDialog(Context context, int i, int i2) {
        Resources.Theme theme;
        this.IEngagementSignalsCallback = true;
        if (context == null || (theme = context.getTheme()) == null) {
            return;
        }
        SomaModalDialogBinding somaModalDialogBinding = null;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, R.styleable.IMediaControllerCallback, i, i2);
        if (typedArrayObtainStyledAttributes != null) {
            int color = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0);
            this.IEngagementSignalsCallback_Parcel = color;
            SomaModalDialog$$ExternalSyntheticLambda7 somaModalDialog$$ExternalSyntheticLambda7 = new SomaModalDialog$$ExternalSyntheticLambda7(this, color);
            SomaModalDialogBinding somaModalDialogBinding2 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding2 != null) {
                if (somaModalDialogBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding2 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda7.invoke(somaModalDialogBinding2);
            }
            int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackStub, 0);
            this.IEngagementSignalsCallbackStubProxy = color2;
            SomaModalDialog$$ExternalSyntheticLambda30 somaModalDialog$$ExternalSyntheticLambda30 = new SomaModalDialog$$ExternalSyntheticLambda30(this, color2);
            SomaModalDialogBinding somaModalDialogBinding3 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding3 != null) {
                if (somaModalDialogBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding3 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda30.invoke(somaModalDialogBinding3);
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.IMediaSession, 0);
            this.IPostMessageService_Parcel = dimensionPixelSize;
            SomaModalDialog$$ExternalSyntheticLambda2 somaModalDialog$$ExternalSyntheticLambda2 = new SomaModalDialog$$ExternalSyntheticLambda2(this, dimensionPixelSize);
            SomaModalDialogBinding somaModalDialogBinding4 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding4 != null) {
                if (somaModalDialogBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding4 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda2.invoke(somaModalDialogBinding4);
            }
            this.IPostMessageServiceStubProxy = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.IMediaSessionStub, 0);
            int color3 = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi21, 0);
            this.IPostMessageService = color3;
            SomaModalDialog$$ExternalSyntheticLambda36 somaModalDialog$$ExternalSyntheticLambda36 = new SomaModalDialog$$ExternalSyntheticLambda36(this, color3);
            SomaModalDialogBinding somaModalDialogBinding5 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding5 != null) {
                if (somaModalDialogBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding5 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda36.invoke(somaModalDialogBinding5);
            }
            int color4 = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0);
            this.IPostMessageServiceDefault = color4;
            SomaModalDialog$$ExternalSyntheticLambda37 somaModalDialog$$ExternalSyntheticLambda37 = new SomaModalDialog$$ExternalSyntheticLambda37(this, color4);
            SomaModalDialogBinding somaModalDialogBinding6 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding6 != null) {
                if (somaModalDialogBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding6 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda37.invoke(somaModalDialogBinding6);
            }
            float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi24, 0.0f);
            this.IsEnabledMessageCompanion = dimension;
            SomaModalDialog$$ExternalSyntheticLambda21 somaModalDialog$$ExternalSyntheticLambda21 = new SomaModalDialog$$ExternalSyntheticLambda21(dimension);
            SomaModalDialogBinding somaModalDialogBinding7 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding7 != null) {
                if (somaModalDialogBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding7 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda21.invoke(somaModalDialogBinding7);
            }
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi29, 0.0f);
            this.ColorUtils = dimension2;
            SomaModalDialog$$ExternalSyntheticLambda15 somaModalDialog$$ExternalSyntheticLambda15 = new SomaModalDialog$$ExternalSyntheticLambda15(dimension2);
            SomaModalDialogBinding somaModalDialogBinding8 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding8 != null) {
                if (somaModalDialogBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding8 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda15.invoke(somaModalDialogBinding8);
            }
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi23, 0.0f);
            this.IsEnabledMessage = dimension3;
            SomaModalDialog$$ExternalSyntheticLambda24 somaModalDialog$$ExternalSyntheticLambda24 = new SomaModalDialog$$ExternalSyntheticLambda24(dimension3);
            SomaModalDialogBinding somaModalDialogBinding9 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding9 != null) {
                if (somaModalDialogBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding9 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda24.invoke(somaModalDialogBinding9);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompat, 0);
            this.FlutterError = resourceId;
            SomaModalDialog$$ExternalSyntheticLambda12 somaModalDialog$$ExternalSyntheticLambda12 = new SomaModalDialog$$ExternalSyntheticLambda12(this, resourceId);
            SomaModalDialogBinding somaModalDialogBinding10 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding10 != null) {
                if (somaModalDialogBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding10 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda12.invoke(somaModalDialogBinding10);
            }
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.IMediaSessionStubProxy);
            this.WakelockPlusApi = drawable;
            SomaModalDialog$$ExternalSyntheticLambda9 somaModalDialog$$ExternalSyntheticLambda9 = new SomaModalDialog$$ExternalSyntheticLambda9(drawable);
            SomaModalDialogBinding somaModalDialogBinding11 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding11 != null) {
                if (somaModalDialogBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding11 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda9.invoke(somaModalDialogBinding11);
            }
            float dimension4 = typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionDefault, 0.0f);
            this.ToggleMessageCompanion = dimension4;
            SomaModalDialog$$ExternalSyntheticLambda25 somaModalDialog$$ExternalSyntheticLambda25 = new SomaModalDialog$$ExternalSyntheticLambda25(dimension4);
            SomaModalDialogBinding somaModalDialogBinding12 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding12 != null) {
                if (somaModalDialogBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding12 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda25.invoke(somaModalDialogBinding12);
            }
            float dimension5 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0.0f);
            this.WakelockPlusApiCompanion = dimension5;
            SomaModalDialog$$ExternalSyntheticLambda33 somaModalDialog$$ExternalSyntheticLambda33 = new SomaModalDialog$$ExternalSyntheticLambda33(dimension5);
            SomaModalDialogBinding somaModalDialogBinding13 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding13 != null) {
                if (somaModalDialogBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding13 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda33.invoke(somaModalDialogBinding13);
            }
            float dimension6 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMessageHandler, 0.0f);
            this.Messages_gKt = dimension6;
            SomaModalDialog$$ExternalSyntheticLambda17 somaModalDialog$$ExternalSyntheticLambda17 = new SomaModalDialog$$ExternalSyntheticLambda17(dimension6);
            SomaModalDialogBinding somaModalDialogBinding14 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding14 != null) {
                if (somaModalDialogBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding14 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda17.invoke(somaModalDialogBinding14);
            }
            float dimension7 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallback, 0.0f);
            this.ArtificialStackFrames = dimension7;
            SomaModalDialog$$ExternalSyntheticLambda26 somaModalDialog$$ExternalSyntheticLambda26 = new SomaModalDialog$$ExternalSyntheticLambda26(dimension7);
            SomaModalDialogBinding somaModalDialogBinding15 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding15 != null) {
                if (somaModalDialogBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding15 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda26.invoke(somaModalDialogBinding15);
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompat, 0);
            this.WakelockPlusApiCompanioncodec2 = resourceId2;
            SomaModalDialog$$ExternalSyntheticLambda31 somaModalDialog$$ExternalSyntheticLambda31 = new SomaModalDialog$$ExternalSyntheticLambda31(this, resourceId2);
            SomaModalDialogBinding somaModalDialogBinding16 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding16 != null) {
                if (somaModalDialogBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding16 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda31.invoke(somaModalDialogBinding16);
            }
            float dimension8 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0.0f);
            this.WakelockPlusApiCodec = dimension8;
            SomaModalDialog$$ExternalSyntheticLambda20 somaModalDialog$$ExternalSyntheticLambda20 = new SomaModalDialog$$ExternalSyntheticLambda20(dimension8);
            SomaModalDialogBinding somaModalDialogBinding17 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding17 != null) {
                if (somaModalDialogBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding17 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda20.invoke(somaModalDialogBinding17);
            }
            float dimension9 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0.0f);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = dimension9;
            SomaModalDialog$$ExternalSyntheticLambda19 somaModalDialog$$ExternalSyntheticLambda19 = new SomaModalDialog$$ExternalSyntheticLambda19(dimension9);
            SomaModalDialogBinding somaModalDialogBinding18 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding18 != null) {
                if (somaModalDialogBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding18 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda19.invoke(somaModalDialogBinding18);
            }
            float dimension10 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0.0f);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = dimension10;
            SomaModalDialog$$ExternalSyntheticLambda6 somaModalDialog$$ExternalSyntheticLambda6 = new SomaModalDialog$$ExternalSyntheticLambda6(dimension10);
            SomaModalDialogBinding somaModalDialogBinding19 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding19 != null) {
                if (somaModalDialogBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding19 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda6.invoke(somaModalDialogBinding19);
            }
            float dimension11 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackStubCompat, 0.0f);
            this.CoroutineDebuggingKt = dimension11;
            SomaModalDialog$$ExternalSyntheticLambda16 somaModalDialog$$ExternalSyntheticLambda16 = new SomaModalDialog$$ExternalSyntheticLambda16(dimension11);
            SomaModalDialogBinding somaModalDialogBinding20 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding20 != null) {
                if (somaModalDialogBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding20 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda16.invoke(somaModalDialogBinding20);
            }
            float dimension12 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImpl, 0.0f);
            this.ICustomTabsCallback = dimension12;
            SomaModalDialog$$ExternalSyntheticLambda4 somaModalDialog$$ExternalSyntheticLambda4 = new SomaModalDialog$$ExternalSyntheticLambda4(dimension12);
            SomaModalDialogBinding somaModalDialogBinding21 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding21 != null) {
                if (somaModalDialogBinding21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding21 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda4.invoke(somaModalDialogBinding21);
            }
            float dimension13 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatPlaybackInfo, 0.0f);
            this._BOUNDARY = dimension13;
            SomaModalDialog$$ExternalSyntheticLambda3 somaModalDialog$$ExternalSyntheticLambda3 = new SomaModalDialog$$ExternalSyntheticLambda3(dimension13);
            SomaModalDialogBinding somaModalDialogBinding22 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding22 != null) {
                if (somaModalDialogBinding22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding22 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda3.invoke(somaModalDialogBinding22);
            }
            float dimension14 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0.0f);
            this.ICustomTabsCallbackDefault = dimension14;
            SomaModalDialog$$ExternalSyntheticLambda22 somaModalDialog$$ExternalSyntheticLambda22 = new SomaModalDialog$$ExternalSyntheticLambda22(dimension14);
            SomaModalDialogBinding somaModalDialogBinding23 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding23 != null) {
                if (somaModalDialogBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding23 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda22.invoke(somaModalDialogBinding23);
            }
            float dimension15 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplBase, 0.0f);
            this._CREATION = dimension15;
            SomaModalDialog$$ExternalSyntheticLambda10 somaModalDialog$$ExternalSyntheticLambda10 = new SomaModalDialog$$ExternalSyntheticLambda10(dimension15);
            SomaModalDialogBinding somaModalDialogBinding24 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding24 != null) {
                if (somaModalDialogBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    somaModalDialogBinding24 = null;
                }
                somaModalDialog$$ExternalSyntheticLambda10.invoke(somaModalDialogBinding24);
            }
            float dimension16 = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControls, 0.0f);
            this.ICustomTabsCallbackStubProxy = dimension16;
            SomaModalDialog$$ExternalSyntheticLambda34 somaModalDialog$$ExternalSyntheticLambda34 = new SomaModalDialog$$ExternalSyntheticLambda34(dimension16);
            SomaModalDialogBinding somaModalDialogBinding25 = this.ColorUtilsCompanion;
            if (somaModalDialogBinding25 != null) {
                if (somaModalDialogBinding25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    somaModalDialogBinding = somaModalDialogBinding25;
                }
                somaModalDialog$$ExternalSyntheticLambda34.invoke(somaModalDialogBinding);
            }
            Unit unit = Unit.INSTANCE;
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        SomaModalDialogBinding somaModalDialogBindingColorUtilsCompanion = SomaModalDialogBinding.ColorUtilsCompanion(p0);
        this.ColorUtilsCompanion = somaModalDialogBindingColorUtilsCompanion;
        return somaModalDialogBindingColorUtilsCompanion.WakelockPlusApi;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        Window window;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        String str = this.ICustomTabsService;
        this.ICustomTabsService = str;
        SomaModalDialog$$ExternalSyntheticLambda0 somaModalDialog$$ExternalSyntheticLambda0 = new SomaModalDialog$$ExternalSyntheticLambda0(str);
        SomaModalDialogBinding somaModalDialogBinding = this.ColorUtilsCompanion;
        SomaModalDialogBinding somaModalDialogBinding2 = null;
        if (somaModalDialogBinding != null) {
            if (somaModalDialogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding = null;
            }
            somaModalDialog$$ExternalSyntheticLambda0.invoke(somaModalDialogBinding);
        }
        int i = this.IPostMessageService;
        this.IPostMessageService = i;
        SomaModalDialog$$ExternalSyntheticLambda36 somaModalDialog$$ExternalSyntheticLambda36 = new SomaModalDialog$$ExternalSyntheticLambda36(this, i);
        SomaModalDialogBinding somaModalDialogBinding3 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding3 != null) {
            if (somaModalDialogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding3 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda36.invoke(somaModalDialogBinding3);
        }
        int i2 = this.FlutterError;
        this.FlutterError = i2;
        SomaModalDialog$$ExternalSyntheticLambda12 somaModalDialog$$ExternalSyntheticLambda12 = new SomaModalDialog$$ExternalSyntheticLambda12(this, i2);
        SomaModalDialogBinding somaModalDialogBinding4 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding4 != null) {
            if (somaModalDialogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding4 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda12.invoke(somaModalDialogBinding4);
        }
        float f = this.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = f;
        SomaModalDialog$$ExternalSyntheticLambda21 somaModalDialog$$ExternalSyntheticLambda21 = new SomaModalDialog$$ExternalSyntheticLambda21(f);
        SomaModalDialogBinding somaModalDialogBinding5 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding5 != null) {
            if (somaModalDialogBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding5 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda21.invoke(somaModalDialogBinding5);
        }
        float f2 = this.IsEnabledMessage;
        this.IsEnabledMessage = f2;
        SomaModalDialog$$ExternalSyntheticLambda24 somaModalDialog$$ExternalSyntheticLambda24 = new SomaModalDialog$$ExternalSyntheticLambda24(f2);
        SomaModalDialogBinding somaModalDialogBinding6 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding6 != null) {
            if (somaModalDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding6 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda24.invoke(somaModalDialogBinding6);
        }
        float f3 = this.ColorUtils;
        this.ColorUtils = f3;
        SomaModalDialog$$ExternalSyntheticLambda15 somaModalDialog$$ExternalSyntheticLambda15 = new SomaModalDialog$$ExternalSyntheticLambda15(f3);
        SomaModalDialogBinding somaModalDialogBinding7 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding7 != null) {
            if (somaModalDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding7 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda15.invoke(somaModalDialogBinding7);
        }
        String str2 = this.ICustomTabsCallback_Parcel;
        this.ICustomTabsCallback_Parcel = str2;
        SomaModalDialog$$ExternalSyntheticLambda8 somaModalDialog$$ExternalSyntheticLambda8 = new SomaModalDialog$$ExternalSyntheticLambda8(str2);
        SomaModalDialogBinding somaModalDialogBinding8 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding8 != null) {
            if (somaModalDialogBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding8 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda8.invoke(somaModalDialogBinding8);
        }
        SpannableStringBuilder spannableStringBuilder = this.IEngagementSignalsCallbackStub;
        this.IEngagementSignalsCallbackStub = spannableStringBuilder;
        SomaModalDialog$$ExternalSyntheticLambda27 somaModalDialog$$ExternalSyntheticLambda27 = new SomaModalDialog$$ExternalSyntheticLambda27(this, spannableStringBuilder);
        SomaModalDialogBinding somaModalDialogBinding9 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding9 != null) {
            if (somaModalDialogBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding9 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda27.invoke(somaModalDialogBinding9);
        }
        int i3 = this.IPostMessageServiceDefault;
        this.IPostMessageServiceDefault = i3;
        SomaModalDialog$$ExternalSyntheticLambda37 somaModalDialog$$ExternalSyntheticLambda37 = new SomaModalDialog$$ExternalSyntheticLambda37(this, i3);
        SomaModalDialogBinding somaModalDialogBinding10 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding10 != null) {
            if (somaModalDialogBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding10 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda37.invoke(somaModalDialogBinding10);
        }
        int i4 = this.WakelockPlusApiCompanioncodec2;
        this.WakelockPlusApiCompanioncodec2 = i4;
        SomaModalDialog$$ExternalSyntheticLambda31 somaModalDialog$$ExternalSyntheticLambda31 = new SomaModalDialog$$ExternalSyntheticLambda31(this, i4);
        SomaModalDialogBinding somaModalDialogBinding11 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding11 != null) {
            if (somaModalDialogBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding11 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda31.invoke(somaModalDialogBinding11);
        }
        float f4 = this.ArtificialStackFrames;
        this.ArtificialStackFrames = f4;
        SomaModalDialog$$ExternalSyntheticLambda26 somaModalDialog$$ExternalSyntheticLambda26 = new SomaModalDialog$$ExternalSyntheticLambda26(f4);
        SomaModalDialogBinding somaModalDialogBinding12 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding12 != null) {
            if (somaModalDialogBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding12 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda26.invoke(somaModalDialogBinding12);
        }
        float f5 = this.Messages_gKt;
        this.Messages_gKt = f5;
        SomaModalDialog$$ExternalSyntheticLambda17 somaModalDialog$$ExternalSyntheticLambda17 = new SomaModalDialog$$ExternalSyntheticLambda17(f5);
        SomaModalDialogBinding somaModalDialogBinding13 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding13 != null) {
            if (somaModalDialogBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding13 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda17.invoke(somaModalDialogBinding13);
        }
        float f6 = this.WakelockPlusApiCompanion;
        this.WakelockPlusApiCompanion = f6;
        SomaModalDialog$$ExternalSyntheticLambda33 somaModalDialog$$ExternalSyntheticLambda33 = new SomaModalDialog$$ExternalSyntheticLambda33(f6);
        SomaModalDialogBinding somaModalDialogBinding14 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding14 != null) {
            if (somaModalDialogBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding14 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda33.invoke(somaModalDialogBinding14);
        }
        String str3 = this.IEngagementSignalsCallbackDefault;
        this.IEngagementSignalsCallbackDefault = str3;
        SomaModalDialog$$ExternalSyntheticLambda38 somaModalDialog$$ExternalSyntheticLambda38 = new SomaModalDialog$$ExternalSyntheticLambda38(str3);
        SomaModalDialogBinding somaModalDialogBinding15 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding15 != null) {
            if (somaModalDialogBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding15 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda38.invoke(somaModalDialogBinding15);
        }
        float f7 = this.ICustomTabsCallbackStubProxy;
        this.ICustomTabsCallbackStubProxy = f7;
        SomaModalDialog$$ExternalSyntheticLambda34 somaModalDialog$$ExternalSyntheticLambda34 = new SomaModalDialog$$ExternalSyntheticLambda34(f7);
        SomaModalDialogBinding somaModalDialogBinding16 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding16 != null) {
            if (somaModalDialogBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding16 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda34.invoke(somaModalDialogBinding16);
        }
        float f8 = this._CREATION;
        this._CREATION = f8;
        SomaModalDialog$$ExternalSyntheticLambda10 somaModalDialog$$ExternalSyntheticLambda10 = new SomaModalDialog$$ExternalSyntheticLambda10(f8);
        SomaModalDialogBinding somaModalDialogBinding17 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding17 != null) {
            if (somaModalDialogBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding17 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda10.invoke(somaModalDialogBinding17);
        }
        float f9 = this.ICustomTabsCallbackDefault;
        this.ICustomTabsCallbackDefault = f9;
        SomaModalDialog$$ExternalSyntheticLambda22 somaModalDialog$$ExternalSyntheticLambda22 = new SomaModalDialog$$ExternalSyntheticLambda22(f9);
        SomaModalDialogBinding somaModalDialogBinding18 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding18 != null) {
            if (somaModalDialogBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding18 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda22.invoke(somaModalDialogBinding18);
        }
        float f10 = this._BOUNDARY;
        this._BOUNDARY = f10;
        SomaModalDialog$$ExternalSyntheticLambda3 somaModalDialog$$ExternalSyntheticLambda3 = new SomaModalDialog$$ExternalSyntheticLambda3(f10);
        SomaModalDialogBinding somaModalDialogBinding19 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding19 != null) {
            if (somaModalDialogBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding19 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda3.invoke(somaModalDialogBinding19);
        }
        String str4 = this.ICustomTabsServiceDefault;
        this.ICustomTabsServiceDefault = str4;
        SomaModalDialog$$ExternalSyntheticLambda23 somaModalDialog$$ExternalSyntheticLambda23 = new SomaModalDialog$$ExternalSyntheticLambda23(str4);
        SomaModalDialogBinding somaModalDialogBinding20 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding20 != null) {
            if (somaModalDialogBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding20 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda23.invoke(somaModalDialogBinding20);
        }
        float f11 = this.ICustomTabsCallback;
        this.ICustomTabsCallback = f11;
        SomaModalDialog$$ExternalSyntheticLambda4 somaModalDialog$$ExternalSyntheticLambda4 = new SomaModalDialog$$ExternalSyntheticLambda4(f11);
        SomaModalDialogBinding somaModalDialogBinding21 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding21 != null) {
            if (somaModalDialogBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding21 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda4.invoke(somaModalDialogBinding21);
        }
        float f12 = this.CoroutineDebuggingKt;
        this.CoroutineDebuggingKt = f12;
        SomaModalDialog$$ExternalSyntheticLambda16 somaModalDialog$$ExternalSyntheticLambda16 = new SomaModalDialog$$ExternalSyntheticLambda16(f12);
        SomaModalDialogBinding somaModalDialogBinding22 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding22 != null) {
            if (somaModalDialogBinding22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding22 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda16.invoke(somaModalDialogBinding22);
        }
        float f13 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f13;
        SomaModalDialog$$ExternalSyntheticLambda6 somaModalDialog$$ExternalSyntheticLambda6 = new SomaModalDialog$$ExternalSyntheticLambda6(f13);
        SomaModalDialogBinding somaModalDialogBinding23 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding23 != null) {
            if (somaModalDialogBinding23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding23 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda6.invoke(somaModalDialogBinding23);
        }
        float f14 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f14;
        SomaModalDialog$$ExternalSyntheticLambda19 somaModalDialog$$ExternalSyntheticLambda19 = new SomaModalDialog$$ExternalSyntheticLambda19(f14);
        SomaModalDialogBinding somaModalDialogBinding24 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding24 != null) {
            if (somaModalDialogBinding24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding24 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda19.invoke(somaModalDialogBinding24);
        }
        float f15 = this.WakelockPlusApiCodec;
        this.WakelockPlusApiCodec = f15;
        SomaModalDialog$$ExternalSyntheticLambda20 somaModalDialog$$ExternalSyntheticLambda20 = new SomaModalDialog$$ExternalSyntheticLambda20(f15);
        SomaModalDialogBinding somaModalDialogBinding25 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding25 != null) {
            if (somaModalDialogBinding25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding25 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda20.invoke(somaModalDialogBinding25);
        }
        final String str5 = this.ICustomTabsCallbackStub;
        this.ICustomTabsCallbackStub = str5;
        Function1 function1 = new Function1() { // from class: com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaModalDialog.IsEnabledMessage(str5, (SomaModalDialogBinding) obj);
            }
        };
        SomaModalDialogBinding somaModalDialogBinding26 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding26 != null) {
            if (somaModalDialogBinding26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding26 = null;
            }
            function1.invoke(somaModalDialogBinding26);
        }
        int i5 = this.IEngagementSignalsCallback_Parcel;
        this.IEngagementSignalsCallback_Parcel = i5;
        SomaModalDialog$$ExternalSyntheticLambda7 somaModalDialog$$ExternalSyntheticLambda7 = new SomaModalDialog$$ExternalSyntheticLambda7(this, i5);
        SomaModalDialogBinding somaModalDialogBinding27 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding27 != null) {
            if (somaModalDialogBinding27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding27 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda7.invoke(somaModalDialogBinding27);
        }
        final int i6 = this.ToggleMessage;
        this.ToggleMessage = i6;
        Function1 function12 = new Function1() { // from class: com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaModalDialog.ColorUtils(i6, (SomaModalDialogBinding) obj);
            }
        };
        SomaModalDialogBinding somaModalDialogBinding28 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding28 != null) {
            if (somaModalDialogBinding28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding28 = null;
            }
            function12.invoke(somaModalDialogBinding28);
        }
        Drawable drawable = this.WakelockPlusApi;
        this.WakelockPlusApi = drawable;
        SomaModalDialog$$ExternalSyntheticLambda9 somaModalDialog$$ExternalSyntheticLambda9 = new SomaModalDialog$$ExternalSyntheticLambda9(drawable);
        SomaModalDialogBinding somaModalDialogBinding29 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding29 != null) {
            if (somaModalDialogBinding29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding29 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda9.invoke(somaModalDialogBinding29);
        }
        boolean z = this.IEngagementSignalsCallback;
        this.IEngagementSignalsCallback = z;
        SomaModalDialog$$ExternalSyntheticLambda32 somaModalDialog$$ExternalSyntheticLambda32 = new SomaModalDialog$$ExternalSyntheticLambda32(z);
        SomaModalDialogBinding somaModalDialogBinding30 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding30 != null) {
            if (somaModalDialogBinding30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding30 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda32.invoke(somaModalDialogBinding30);
        }
        float f16 = this.ToggleMessageCompanion;
        this.ToggleMessageCompanion = f16;
        SomaModalDialog$$ExternalSyntheticLambda25 somaModalDialog$$ExternalSyntheticLambda25 = new SomaModalDialog$$ExternalSyntheticLambda25(f16);
        SomaModalDialogBinding somaModalDialogBinding31 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding31 != null) {
            if (somaModalDialogBinding31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding31 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda25.invoke(somaModalDialogBinding31);
        }
        int i7 = this.IEngagementSignalsCallbackStubProxy;
        this.IEngagementSignalsCallbackStubProxy = i7;
        SomaModalDialog$$ExternalSyntheticLambda30 somaModalDialog$$ExternalSyntheticLambda30 = new SomaModalDialog$$ExternalSyntheticLambda30(this, i7);
        SomaModalDialogBinding somaModalDialogBinding32 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding32 != null) {
            if (somaModalDialogBinding32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding32 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda30.invoke(somaModalDialogBinding32);
        }
        int i8 = this.IPostMessageService_Parcel;
        this.IPostMessageService_Parcel = i8;
        SomaModalDialog$$ExternalSyntheticLambda2 somaModalDialog$$ExternalSyntheticLambda2 = new SomaModalDialog$$ExternalSyntheticLambda2(this, i8);
        SomaModalDialogBinding somaModalDialogBinding33 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding33 != null) {
            if (somaModalDialogBinding33 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding33 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda2.invoke(somaModalDialogBinding33);
        }
        SomaModalDialogBinding somaModalDialogBinding34 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaModalDialogBinding34 = null;
        }
        somaModalDialogBinding34.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaModalDialog.IsEnabledMessage(this.FlutterError, view);
            }
        });
        Function0<Unit> function0 = this.ICustomTabsServiceStub;
        this.ICustomTabsServiceStub = function0;
        SomaModalDialog$$ExternalSyntheticLambda29 somaModalDialog$$ExternalSyntheticLambda29 = new SomaModalDialog$$ExternalSyntheticLambda29(function0);
        SomaModalDialogBinding somaModalDialogBinding35 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding35 != null) {
            if (somaModalDialogBinding35 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding35 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda29.invoke(somaModalDialogBinding35);
        }
        Function0<Unit> function02 = this.ICustomTabsServiceStubProxy;
        this.ICustomTabsServiceStubProxy = function02;
        SomaModalDialog$$ExternalSyntheticLambda13 somaModalDialog$$ExternalSyntheticLambda13 = new SomaModalDialog$$ExternalSyntheticLambda13(function02);
        SomaModalDialogBinding somaModalDialogBinding36 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding36 != null) {
            if (somaModalDialogBinding36 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding36 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda13.invoke(somaModalDialogBinding36);
        }
        final Function0<Unit> function03 = this.ICustomTabsService_Parcel;
        this.ICustomTabsService_Parcel = function03;
        Function1 function13 = new Function1() { // from class: com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaModalDialog.FlutterError(function03, (SomaModalDialogBinding) obj);
            }
        };
        SomaModalDialogBinding somaModalDialogBinding37 = this.ColorUtilsCompanion;
        if (somaModalDialogBinding37 != null) {
            if (somaModalDialogBinding37 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaModalDialogBinding2 = somaModalDialogBinding37;
            }
            function13.invoke(somaModalDialogBinding2);
        }
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.ColorUtils.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.Messages_gKt.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).topMargin = (int) f;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(SomaModalDialog somaModalDialog, int i, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        SomaModalDialogBinding somaModalDialogBinding2 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaModalDialogBinding2 = null;
        }
        somaModalDialogBinding2.FlutterError.setTextColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(final Function0 function0, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaModalDialog.ColorUtils(function0, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(SomaModalDialog somaModalDialog, int i, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        SomaModalDialogBinding somaModalDialogBinding2 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaModalDialogBinding2 = null;
        }
        somaModalDialogBinding2.ToggleMessageCompanion.setTextColor(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.IsEnabledMessageCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart((int) f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(String str, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.ToggleMessageCompanion.setText(str);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.IsEnabledMessageCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).topMargin = (int) f;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.ColorUtils.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).bottomMargin = (int) f;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(final Function0 function0, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaModalDialog.ColorUtilsCompanion(function0, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaModalDialog somaModalDialog, int i, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        SomaModalDialogBinding somaModalDialogBinding2 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaModalDialogBinding2 = null;
        }
        somaModalDialogBinding2.IsEnabledMessage.setColorFilter(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ToggleMessage(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.ColorUtils.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).topMargin = (int) f;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(boolean z, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.IsEnabledMessage.setVisibility(z ? 0 : 8);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit Messages_gKt(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.IsEnabledMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaModalDialog somaModalDialog, int i, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.FlutterError.setTextAppearance(somaModalDialog.getContext(), i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApi(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).topMargin = (int) f;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.FlutterError.setText(str);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(final Function0 function0, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.Messages_gKt.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaModalDialog.FlutterError(function0, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(int i, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        if (i != 0) {
            somaModalDialogBinding.IsEnabledMessage.setImageResource(i);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaModalDialog somaModalDialog, int i, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.ToggleMessageCompanion.setTextAppearance(somaModalDialog.getContext(), i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart((int) f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaModalDialog somaModalDialog, SpannableStringBuilder spannableStringBuilder, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        SomaModalDialogBinding somaModalDialogBinding2 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaModalDialogBinding2 = null;
        }
        somaModalDialogBinding2.FlutterError.setText(spannableStringBuilder != null ? spannableStringBuilder : somaModalDialog.ICustomTabsCallback_Parcel);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ArtificialStackFrames(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.IsEnabledMessageCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).bottomMargin = (int) f;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.ColorUtils.setText(str);
        if (str != null) {
            somaModalDialogBinding.ColorUtils.setVisibility(0);
        } else {
            somaModalDialogBinding.ColorUtils.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(SomaModalDialog somaModalDialog, int i, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        SomaModalDialogBinding somaModalDialogBinding2 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaModalDialogBinding2 = null;
        }
        ConstraintLayout constraintLayout = somaModalDialogBinding2.ColorUtilsCompanion;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(somaModalDialog.IPostMessageService_Parcel);
        constraintLayout.setBackground(gradientDrawable);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.Messages_gKt.setText(str);
        if (str != null) {
            somaModalDialogBinding.Messages_gKt.setVisibility(0);
        } else {
            somaModalDialogBinding.Messages_gKt.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApi(SomaModalDialog somaModalDialog, int i, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        SomaModalDialogBinding somaModalDialogBinding2 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaModalDialogBinding2 = null;
        }
        ConstraintLayout constraintLayout = somaModalDialogBinding2.ColorUtilsCompanion;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(somaModalDialog.IEngagementSignalsCallbackStubProxy);
        gradientDrawable.setCornerRadius(i);
        constraintLayout.setBackground(gradientDrawable);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanioncodec2(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.ToggleMessageCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda1(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.IsEnabledMessageCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginEnd((int) f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApiCodec(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.ToggleMessageCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).topMargin = (int) f;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda0(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.ColorUtils.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart((int) f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(Drawable drawable, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        if (drawable != null) {
            somaModalDialogBinding.IsEnabledMessage.setImageDrawable(drawable);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
                function0.invoke();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static /* synthetic */ Unit FlutterError(String str, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        somaModalDialogBinding.IsEnabledMessageCompanion.setText(str);
        if (str != null) {
            somaModalDialogBinding.IsEnabledMessageCompanion.setVisibility(0);
        } else {
            somaModalDialogBinding.IsEnabledMessageCompanion.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ICustomTabsCallback(float f, SomaModalDialogBinding somaModalDialogBinding) {
        Intrinsics.checkNotNullParameter(somaModalDialogBinding, "");
        ViewGroup.LayoutParams layoutParams = somaModalDialogBinding.ToggleMessageCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ConstraintLayout.LayoutParams) layoutParams).setMarginStart((int) f);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void IsEnabledMessage(SomaModalDialog somaModalDialog, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaModalDialog, "");
            somaModalDialog.dismiss();
        } finally {
            Callback.onClick_exit();
        }
    }
}
