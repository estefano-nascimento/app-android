package com.xpinc.soma.tooltip;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.analytics.SomaAnalyticsAction;
import com.xpinc.soma.analytics.SomaAnalyticsManager;
import com.xpinc.soma.drawableutils.UtilsKt;
import com.xpinc.soma.tooltip.databinding.SomaTooltipBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.StringExtentionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 F2\u00020\u0001:\u0001FB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0007J!\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u001b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\u0007R\u0014\u0010#\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0003\u001a\u0004\u0018\u00010\u001c8\u0006@GX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010+\"\u0004\b \u0010,R\u0016\u0010 \u001a\u00020-8\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u0002008\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u001f\u00101R\u0016\u00105\u001a\u0002038\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b \u00104R\u0016\u00107\u001a\u00020\u00028\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b6\u0010\"R$\u00106\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@GX\u0087\u000e¢\u0006\f\n\u0004\b8\u0010\"\"\u0004\b\u001f\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010\u00138\u0006@FX\u0087\f¢\u0006\u0006\n\u0004\b#\u0010:R\u0016\u0010<\u001a\u00020\u00028\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b2\u0010\"R\u0016\u0010?\u001a\u00020=8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b%\u0010>R\u0016\u0010@\u001a\u00020=8\u0006@FX\u0087\f¢\u0006\u0006\n\u0004\b7\u0010>R\u0016\u0010A\u001a\u00020\u00028\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b;\u0010\"R\u0018\u0010.\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0087\f¢\u0006\u0006\n\u0004\b5\u0010BR\u0016\u0010!\u001a\u00020\u00028\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b)\u0010\"R\u0016\u0010$\u001a\u00020\u00028\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b<\u0010\"R\u0016\u00108\u001a\u00020C8\u0006@GX\u0087\f¢\u0006\u0006\n\u0004\b?\u0010DR\u0018\u0010'\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b@\u0010ER\u0018\u0010*\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bA\u0010E"}, d2 = {"Lcom/xpinc/soma/tooltip/SomaTooltip;", "Landroidx/fragment/app/DialogFragment;", "", "p0", "p1", "<init>", "(II)V", "()V", "Landroid/os/Bundle;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/Context;", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "IsEnabledMessage", "ICustomTabsCallback", "I", "ColorUtilsCompanion", "_CREATION", "ColorUtils", "Lcom/xpinc/soma/tooltip/databinding/SomaTooltipBinding;", "ICustomTabsCallbackDefault", "Lcom/xpinc/soma/tooltip/databinding/SomaTooltipBinding;", "FlutterError", "_BOUNDARY", "Ljava/lang/String;", "(Ljava/lang/String;)V", "Lcom/xpinc/soma/tooltip/VerticalPosition;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lcom/xpinc/soma/tooltip/VerticalPosition;", "Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "ToggleMessageCompanion", "Lcom/xpinc/soma/tooltip/HorizontalArrowPosition;", "Lcom/xpinc/soma/tooltip/HorizontalArrowPosition;", "WakelockPlusApi", "ToggleMessage", "WakelockPlusApiCompanion", "CoroutineDebuggingKt", "(I)V", "Landroid/view/View;", "Messages_gKt", "WakelockPlusApiCompanioncodec2", "", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "ArtificialStackFrames", "Ljava/lang/Integer;", "", CoreConstants.Wrapper.Type.FLUTTER, "Ljava/lang/Float;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaTooltip extends DialogFragment {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    public Float _BOUNDARY;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public View Messages_gKt;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private SomaTooltipBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public HorizontalArrowPosition WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public TooltipTextEncoding ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public int ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public Integer WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    public Float ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    public float CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    public VerticalPosition IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    public int _CREATION;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final int ColorUtils;

    public /* synthetic */ SomaTooltip(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 2) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    public SomaTooltip(int i, int i2) {
        this.ColorUtilsCompanion = i;
        this.ColorUtils = i2;
        this.IsEnabledMessage = VerticalPosition.ColorUtils;
        this.ToggleMessageCompanion = TooltipTextEncoding.FlutterError;
        this.WakelockPlusApi = HorizontalArrowPosition.ColorUtils;
        this.WakelockPlusApiCompanion = 5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
    }

    public SomaTooltip() {
        this(R.attr.IsEnabledMessageCompanion, 0, 2, null);
    }

    public final void IsEnabledMessage(String str) {
        SomaTextView somaTextView;
        this.IsEnabledMessageCompanion = str;
        SomaTooltipBinding somaTooltipBinding = this.FlutterError;
        if (somaTooltipBinding == null || (somaTextView = somaTooltipBinding.ColorUtilsCompanion) == null) {
            return;
        }
        somaTextView.setText(this.IsEnabledMessageCompanion);
    }

    private void IsEnabledMessageCompanion(int i) {
        CardView cardView;
        this.ToggleMessage = i;
        SomaTooltipBinding somaTooltipBinding = this.FlutterError;
        if (somaTooltipBinding != null && (cardView = somaTooltipBinding.IsEnabledMessage) != null) {
            cardView.setCardBackgroundColor(this.ToggleMessage);
        }
        IsEnabledMessage();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        View decorView;
        RelativeLayout relativeLayout = new RelativeLayout(getActivity(), null, this.ColorUtilsCompanion, this.ColorUtils);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        final Dialog dialog = new Dialog(requireContext());
        dialog.requestWindowFeature(1);
        dialog.setContentView(relativeLayout);
        dialog.setCancelable(true);
        Window window = dialog.getWindow();
        if (window != null) {
            if (!this.WakelockPlusApiCodec) {
                window.clearFlags(2);
                window.setBackgroundDrawable(new ColorDrawable(0));
            } else {
                window.addFlags(2);
                window.setBackgroundDrawable(null);
            }
            window.setLayout(-1, -1);
            if (getContext() != null) {
                window.addFlags(Integer.MIN_VALUE);
            }
        }
        Window window2 = dialog.getWindow();
        if (window2 != null && (decorView = window2.getDecorView()) != null) {
            decorView.setImportantForAccessibility(2);
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.xpinc.soma.tooltip.SomaTooltip$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return SomaTooltip.ColorUtils(dialog, i);
            }
        });
        return dialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        TypedArray typedArrayObtainStyledAttributes;
        SomaTextView somaTextView;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        Resources.Theme theme = requireContext().getTheme();
        TypedArray typedArray = null;
        if (theme != null && (typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, R.styleable.RatingCompatStyle, this.ColorUtilsCompanion, this.ColorUtils)) != null) {
            IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackStubProxy, 0));
            this.WakelockPlusApiCompanioncodec2 = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStub, 0);
            SomaTooltipBinding somaTooltipBinding = this.FlutterError;
            if (somaTooltipBinding != null && (somaTextView = somaTooltipBinding.ColorUtilsCompanion) != null) {
                somaTextView.setTextColor(this.WakelockPlusApiCompanioncodec2);
            }
            this.ArtificialStackFrames = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.IMediaControllerCallbackStub, 0);
            this._CREATION = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSession, 0.0f);
            IsEnabledMessageCompanion();
            this.ICustomTabsCallback = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaSessionDefault, 0.0f);
            IsEnabledMessageCompanion();
            this.CoroutineDebuggingKt = typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallback_Parcel, 0.0f);
            IsEnabledMessage();
            typedArray = typedArrayObtainStyledAttributes;
        }
        if (typedArray != null) {
            typedArray.recycle();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        SomaTooltipBinding somaTooltipBindingColorUtilsCompanion = SomaTooltipBinding.ColorUtilsCompanion(p0, p1);
        this.FlutterError = somaTooltipBindingColorUtilsCompanion;
        return somaTooltipBindingColorUtilsCompanion.FlutterError;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.FlutterError = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(final View p0, Bundle p1) {
        SomaTextView somaTextView;
        ConstraintLayout constraintLayout;
        CardView cardView;
        ViewTreeObserver viewTreeObserver;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        CardView cardView2;
        CardView cardView3;
        SomaTextView somaTextView2;
        SomaTextView somaTextView3;
        CardView cardView4;
        CardView cardView5;
        SomaTextView somaTextView4;
        SomaTextView somaTextView5;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        if (p1 != null) {
            this.ICustomTabsCallbackDefault = Float.valueOf(p1.getFloat("x_bundle"));
            this._BOUNDARY = Float.valueOf(p1.getFloat("y_bundle"));
            IsEnabledMessage(p1.getString("text_bundle"));
            this.WakelockPlusApiCompanioncodec2 = p1.getInt("text_color_bundle");
            SomaTooltipBinding somaTooltipBinding = this.FlutterError;
            if (somaTooltipBinding != null && (somaTextView5 = somaTooltipBinding.ColorUtilsCompanion) != null) {
                somaTextView5.setTextColor(this.WakelockPlusApiCompanioncodec2);
            }
            IsEnabledMessageCompanion(p1.getInt("color_bundle"));
            this._CREATION = p1.getInt("vertical_padding_bundle");
            IsEnabledMessageCompanion();
            this.ICustomTabsCallback = p1.getInt("horizontal_padding_bundle");
            IsEnabledMessageCompanion();
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.ToggleMessageCompanion.ordinal()];
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (i == 1) {
            SomaTooltipBinding somaTooltipBinding2 = this.FlutterError;
            if (somaTooltipBinding2 != null && (somaTextView = somaTooltipBinding2.ColorUtilsCompanion) != null) {
                String str = this.IsEnabledMessageCompanion;
                somaTextView.setText(str != null ? StringExtentionKt.IsEnabledMessage(str) : null);
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            SomaTooltipBinding somaTooltipBinding3 = this.FlutterError;
            if (somaTooltipBinding3 != null && (somaTextView4 = somaTooltipBinding3.ColorUtilsCompanion) != null) {
                somaTextView4.setText(this.IsEnabledMessageCompanion);
            }
        }
        SomaTooltipBinding somaTooltipBinding4 = this.FlutterError;
        if (somaTooltipBinding4 != null && (cardView5 = somaTooltipBinding4.IsEnabledMessage) != null) {
            cardView5.setCardBackgroundColor(this.ToggleMessage);
        }
        SomaTooltipBinding somaTooltipBinding5 = this.FlutterError;
        if (somaTooltipBinding5 != null && (cardView4 = somaTooltipBinding5.IsEnabledMessage) != null) {
            cardView4.setRadius(this.ArtificialStackFrames);
        }
        SomaTooltipBinding somaTooltipBinding6 = this.FlutterError;
        if (somaTooltipBinding6 != null && (somaTextView3 = somaTooltipBinding6.ColorUtilsCompanion) != null) {
            somaTextView3.setTextColor(this.WakelockPlusApiCompanioncodec2);
        }
        SomaTooltipBinding somaTooltipBinding7 = this.FlutterError;
        if (somaTooltipBinding7 != null && (somaTextView2 = somaTooltipBinding7.ColorUtilsCompanion) != null) {
            somaTextView2.setTextAlignment(this.WakelockPlusApiCompanion);
        }
        IsEnabledMessage();
        Integer num = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (num != null) {
            int iIntValue = num.intValue();
            SomaTooltipBinding somaTooltipBinding8 = this.FlutterError;
            if (somaTooltipBinding8 != null && (cardView2 = somaTooltipBinding8.IsEnabledMessage) != null) {
                SomaTooltipBinding somaTooltipBinding9 = this.FlutterError;
                ViewGroup.LayoutParams layoutParams = (somaTooltipBinding9 == null || (cardView3 = somaTooltipBinding9.IsEnabledMessage) == null) ? null : cardView3.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMarginStart((int) requireContext().getResources().getDimension(iIntValue));
                    marginLayoutParams2.setMarginEnd((int) requireContext().getResources().getDimension(iIntValue));
                    marginLayoutParams = marginLayoutParams2;
                }
                cardView2.setLayoutParams(marginLayoutParams);
            }
        }
        IsEnabledMessageCompanion();
        View view = this.Messages_gKt;
        if (view != null) {
            SomaTooltipBinding somaTooltipBinding10 = this.FlutterError;
            if (somaTooltipBinding10 != null && (frameLayout2 = somaTooltipBinding10.ColorUtils) != null) {
                frameLayout2.removeAllViews();
            }
            SomaTooltipBinding somaTooltipBinding11 = this.FlutterError;
            if (somaTooltipBinding11 != null && (frameLayout = somaTooltipBinding11.ColorUtils) != null) {
                frameLayout.addView(view);
            }
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        ViewTreeObserver viewTreeObserver2 = p0.getViewTreeObserver();
        if (viewTreeObserver2 != null) {
            viewTreeObserver2.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xpinc.soma.tooltip.SomaTooltip$setCardPosition$1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ConstraintLayout constraintLayout2;
                    ViewTreeObserver viewTreeObserver3 = p0.getViewTreeObserver();
                    if (viewTreeObserver3 != null) {
                        viewTreeObserver3.removeOnPreDrawListener(this);
                    }
                    int[] iArr = new int[2];
                    SomaTooltipBinding somaTooltipBinding12 = this.FlutterError;
                    if (somaTooltipBinding12 != null && (constraintLayout2 = somaTooltipBinding12.FlutterError) != null) {
                        constraintLayout2.getLocationOnScreen(iArr);
                    }
                    intRef.element = iArr[1];
                    return true;
                }
            });
        }
        SomaTooltipBinding somaTooltipBinding12 = this.FlutterError;
        if (somaTooltipBinding12 != null && (cardView = somaTooltipBinding12.IsEnabledMessage) != null && (viewTreeObserver = cardView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xpinc.soma.tooltip.SomaTooltip$$ExternalSyntheticLambda1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    return SomaTooltip.ColorUtilsCompanion(this.IsEnabledMessage, intRef);
                }
            });
        }
        SomaTooltipBinding somaTooltipBinding13 = this.FlutterError;
        if (somaTooltipBinding13 != null && (constraintLayout = somaTooltipBinding13.FlutterError) != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.tooltip.SomaTooltip$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SomaTooltip.ColorUtilsCompanion(this.ColorUtils, view2);
                }
            });
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            SomaAnalyticsManager.Companion companion = SomaAnalyticsManager.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            SomaAnalyticsAction somaAnalyticsAction = SomaAnalyticsAction.FlutterError;
            String str2 = this.IsEnabledMessageCompanion;
            SomaAnalyticsManager.Companion.FlutterError(contextRequireContext, "tooltip", TtmlNode.RUBY_BASE, somaAnalyticsAction, str2 != null ? str2 : "");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Float f = this.ICustomTabsCallbackDefault;
        p0.putFloat("x_bundle", f != null ? f.floatValue() : 0.0f);
        Float f2 = this._BOUNDARY;
        p0.putFloat("y_bundle", f2 != null ? f2.floatValue() : 0.0f);
        String str = this.IsEnabledMessageCompanion;
        p0.putString("text_bundle", str != null ? str : "");
        p0.putInt("text_color_bundle", this.WakelockPlusApiCompanioncodec2);
        p0.putInt("color_bundle", this.ToggleMessage);
        p0.putInt("vertical_padding_bundle", this._CREATION);
        p0.putInt("horizontal_padding_bundle", this.ICustomTabsCallback);
        super.onSaveInstanceState(p0);
    }

    private final void IsEnabledMessageCompanion() {
        SomaTextView somaTextView;
        SomaTooltipBinding somaTooltipBinding = this.FlutterError;
        if (somaTooltipBinding == null || (somaTextView = somaTooltipBinding.ColorUtilsCompanion) == null) {
            return;
        }
        int i = this.ICustomTabsCallback;
        int i2 = this._CREATION;
        somaTextView.setPadding(i, i2, i, i2);
    }

    private final void IsEnabledMessage() {
        AppCompatImageView appCompatImageView;
        Context context = getContext();
        if (context != null) {
            int i = (int) this.CoroutineDebuggingKt;
            Drawable drawableColorUtils = UtilsKt.ColorUtils(context, i, i, this.ToggleMessage);
            SomaTooltipBinding somaTooltipBinding = this.FlutterError;
            if (somaTooltipBinding == null || (appCompatImageView = somaTooltipBinding.IsEnabledMessageCompanion) == null) {
                return;
            }
            appCompatImageView.setImageDrawable(drawableColorUtils);
        }
    }

    public static /* synthetic */ boolean ColorUtils(Dialog dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "");
        if (i != 4) {
            return true;
        }
        dialog.dismiss();
        return true;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaTooltip somaTooltip, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaTooltip, "");
            somaTooltip.dismiss();
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ boolean ColorUtilsCompanion(com.xpinc.soma.tooltip.SomaTooltip r8, kotlin.jvm.internal.Ref.IntRef r9) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xpinc.soma.tooltip.SomaTooltip.ColorUtilsCompanion(com.xpinc.soma.tooltip.SomaTooltip, kotlin.jvm.internal.Ref$IntRef):boolean");
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        BackStackRecord backStackRecord = new BackStackRecord(p0);
        if (isAdded() || p0.findFragmentByTag(p1) != null) {
            return;
        }
        backStackRecord.ColorUtils(0, this, p1, 1);
        backStackRecord.IsEnabledMessageCompanion();
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[TooltipTextEncoding.values().length];
            try {
                iArr[TooltipTextEncoding.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TooltipTextEncoding.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VerticalPosition.values().length];
            try {
                iArr2[VerticalPosition.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[VerticalPosition.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[HorizontalArrowPosition.values().length];
            try {
                iArr3[HorizontalArrowPosition.ColorUtils.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[HorizontalArrowPosition.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[HorizontalArrowPosition.IsEnabledMessageCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }
}
