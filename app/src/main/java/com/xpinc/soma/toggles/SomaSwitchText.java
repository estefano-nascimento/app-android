package com.xpinc.soma.toggles;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xpinc.soma.drawableutils.UtilsKt;
import com.xpinc.soma.toggles.databinding.SomaSwitchTextBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b:\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0080\u00012\u00020\u0001:\u0004\u0080\u0001\u0081\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0016\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR*\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010)\u001a\u00020(2\u0006\u0010!\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010/\u001a\u00020(2\u0006\u0010!\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R*\u00102\u001a\u00020(2\u0006\u0010!\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010*\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R*\u00105\u001a\u00020(2\u0006\u0010!\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R*\u00108\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010\u001e\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010=\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010\u001e\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R*\u0010@\u001a\u00020(2\u0006\u0010!\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010*\u001a\u0004\bA\u0010,\"\u0004\bB\u0010.R*\u0010C\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010\u001e\u001a\u0004\bD\u0010:\"\u0004\bE\u0010<R*\u0010F\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u001e\u001a\u0004\bG\u0010:\"\u0004\bH\u0010<R*\u0010I\u001a\u00020(2\u0006\u0010!\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010*\u001a\u0004\bJ\u0010,\"\u0004\bK\u0010.R*\u0010L\u001a\u00020(2\u0006\u0010!\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010*\u001a\u0004\bM\u0010,\"\u0004\bN\u0010.R*\u0010O\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u001e\u001a\u0004\bP\u0010:\"\u0004\bQ\u0010<R*\u0010R\u001a\u00020(2\u0006\u0010!\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010*\u001a\u0004\bS\u0010,\"\u0004\bT\u0010.R*\u0010U\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010\u001e\u001a\u0004\bV\u0010:\"\u0004\bW\u0010<R*\u0010X\u001a\u00020(2\u0006\u0010!\u001a\u00020(8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010*\u001a\u0004\bY\u0010,\"\u0004\bZ\u0010.R.\u0010[\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010\u0014\"\u0004\b^\u0010_R.\u0010`\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00128\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010\\\u001a\u0004\ba\u0010\u0014\"\u0004\bb\u0010_R\"\u0010d\u001a\u00020c8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR*\u0010j\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bj\u0010\u001e\u001a\u0004\bk\u0010:\"\u0004\bl\u0010<R*\u0010m\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010\u001e\u001a\u0004\bn\u0010:\"\u0004\bo\u0010<R*\u0010p\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bp\u0010\u001e\u001a\u0004\bq\u0010:\"\u0004\br\u0010<R*\u0010s\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bs\u0010\u001e\u001a\u0004\bt\u0010:\"\u0004\bu\u0010<R*\u0010v\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bv\u0010\u001e\u001a\u0004\bw\u0010:\"\u0004\bx\u0010<R$\u0010z\u001a\u0004\u0018\u00010y8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007f"}, d2 = {"Lcom/xpinc/soma/toggles/SomaSwitchText;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/toggles/SwitchTextListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnSwitchChangeListener", "(Lcom/xpinc/soma/toggles/SwitchTextListener;)V", "ColorUtils", "()V", "", "FlutterError", "()Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "IsEnabledMessage", "", "enabled", "setEnabled", "(Z)V", "Lcom/xpinc/soma/toggles/databinding/SomaSwitchTextBinding;", "Lcom/xpinc/soma/toggles/databinding/SomaSwitchTextBinding;", "I", "Lcom/xpinc/soma/toggles/SwitchTextListener;", "Lcom/xpinc/soma/toggles/SomaSwitchText$TextSelected;", "value", "textSelected", "Lcom/xpinc/soma/toggles/SomaSwitchText$TextSelected;", "getTextSelected", "()Lcom/xpinc/soma/toggles/SomaSwitchText$TextSelected;", "setTextSelected", "(Lcom/xpinc/soma/toggles/SomaSwitchText$TextSelected;)V", "", "textStartMargin", CoreConstants.Wrapper.Type.FLUTTER, "getTextStartMargin", "()F", "setTextStartMargin", "(F)V", "textEndMargin", "getTextEndMargin", "setTextEndMargin", "textTopMargin", "getTextTopMargin", "setTextTopMargin", "textBottomMargin", "getTextBottomMargin", "setTextBottomMargin", "thumbColor", "getThumbColor", "()I", "setThumbColor", "(I)V", "thumbColorDisabled", "getThumbColorDisabled", "setThumbColorDisabled", "thumbRadius", "getThumbRadius", "setThumbRadius", "thumbBorderColor", "getThumbBorderColor", "setThumbBorderColor", "thumbBorderColorDisabled", "getThumbBorderColorDisabled", "setThumbBorderColorDisabled", "thumbBorderSize", "getThumbBorderSize", "setThumbBorderSize", "switchRadius", "getSwitchRadius", "setSwitchRadius", "switchBorderColor", "getSwitchBorderColor", "setSwitchBorderColor", "switchBorderSize", "getSwitchBorderSize", "setSwitchBorderSize", "switchColor", "getSwitchColor", "setSwitchColor", "switchTextHeight", "getSwitchTextHeight", "setSwitchTextHeight", "leftText", "Ljava/lang/String;", "getLeftText", "setLeftText", "(Ljava/lang/String;)V", "rightText", "getRightText", "setRightText", "", "thumbAnimationDuration", "J", "getThumbAnimationDuration", "()J", "setThumbAnimationDuration", "(J)V", "textStyle", "getTextStyle", "setTextStyle", "selectedTextColor", "getSelectedTextColor", "setSelectedTextColor", "unselectedTextColor", "getUnselectedTextColor", "setUnselectedTextColor", "selectedTextColorDisabled", "getSelectedTextColorDisabled", "setSelectedTextColorDisabled", "unselectedTextColorDisabled", "getUnselectedTextColorDisabled", "setUnselectedTextColorDisabled", "Lcom/xpinc/soma/toggles/ToggleListener;", "onToggleChangeListener", "Lcom/xpinc/soma/toggles/ToggleListener;", "getOnToggleChangeListener", "()Lcom/xpinc/soma/toggles/ToggleListener;", "setOnToggleChangeListener", "(Lcom/xpinc/soma/toggles/ToggleListener;)V", "Companion", "TextSelected"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaSwitchText extends LinearLayout {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaSwitchTextBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private SwitchTextListener FlutterError;
    private String leftText;
    private ToggleListener onToggleChangeListener;
    private String rightText;
    private int selectedTextColor;
    private int selectedTextColorDisabled;
    private int switchBorderColor;
    private float switchBorderSize;
    private int switchColor;
    private float switchRadius;
    private float switchTextHeight;
    private float textBottomMargin;
    private float textEndMargin;
    private TextSelected textSelected;
    private float textStartMargin;
    private int textStyle;
    private float textTopMargin;
    private long thumbAnimationDuration;
    private int thumbBorderColor;
    private int thumbBorderColorDisabled;
    private float thumbBorderSize;
    private int thumbColor;
    private int thumbColorDisabled;
    private float thumbRadius;
    private int unselectedTextColor;
    private int unselectedTextColorDisabled;

    public /* synthetic */ SomaSwitchText(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaSwitchText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaSwitchTextBinding somaSwitchTextBindingIsEnabledMessageCompanion = SomaSwitchTextBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaSwitchTextBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = somaSwitchTextBindingIsEnabledMessageCompanion;
        this.textSelected = TextSelected.ColorUtilsCompanion;
        this.leftText = "";
        this.rightText = "";
        this.thumbAnimationDuration = 300L;
        context.setTheme(ContextExtensionKt.ToggleMessage(context, R.attr.IsEnabledMessageCompanion).resourceId);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItem1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setLeftText(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatResultReceiverWrapper));
        setRightText(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatToken1));
        setThumbColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver, 0));
        setThumbColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatShuffleMode, 0));
        setThumbBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatBuilder, 0));
        setThumbBorderColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatRepeatMode, 0));
        setThumbBorderSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatMediaKeyAction, 0.0f));
        setThumbRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompatState, 0.0f));
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.ParcelableVolumeInfo, 0);
        TextSelected.Companion companion = TextSelected.INSTANCE;
        TextSelected textSelectedFlutterError = TextSelected.Companion.FlutterError(i3);
        setTextSelected(textSelectedFlutterError == null ? TextSelected.ColorUtilsCompanion : textSelectedFlutterError);
        setTextStartMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatToken, 0.0f));
        setTextEndMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatQueueItem, 0.0f));
        setTextTopMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.IResultReceiver2, 0.0f));
        setTextBottomMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatRegistrationCallbackHandler, 0.0f));
        setSwitchRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompat1, 0.0f));
        setSwitchBorderSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.ParcelableVolumeInfo1, 0.0f));
        setSwitchTextHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.PlaybackStateCompat, 0.0f));
        setSwitchBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatResultReceiverWrapper1, 0));
        setSwitchColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatActions, 0));
        this.thumbAnimationDuration = (long) typedArrayObtainStyledAttributes.getFloat(R.styleable.IResultReceiver_Parcel, 0.0f);
        setSelectedTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatApi21Impl, 0));
        setUnselectedTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction1, 0));
        setSelectedTextColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction, 0));
        setUnselectedTextColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatApi22Impl, 0));
        setSelectedTextColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatCustomAction, 0));
        setUnselectedTextColorDisabled(typedArrayObtainStyledAttributes.getColor(R.styleable.PlaybackStateCompatApi22Impl, 0));
        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getResourceId(R.styleable.IResultReceiverStubProxy, 0);
        setTextStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.PlaybackStateCompatCustomActionBuilder, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        this.IsEnabledMessageCompanion.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.toggles.SomaSwitchText$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaSwitchText.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
            }
        });
        ColorUtils();
        ColorUtilsCompanion();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n"}, d2 = {"Lcom/xpinc/soma/toggles/SomaSwitchText$TextSelected;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "FlutterError", "I", "Companion", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TextSelected {
        private static final /* synthetic */ EnumEntries ColorUtils;
        public static final TextSelected ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final TextSelected IsEnabledMessage;
        private static final /* synthetic */ TextSelected[] IsEnabledMessageCompanion;
        private final int FlutterError;

        private TextSelected(String str, int i, int i2) {
            this.FlutterError = i2;
        }

        static {
            TextSelected textSelected = new TextSelected("LEFT", 0, 0);
            ColorUtilsCompanion = textSelected;
            TextSelected textSelected2 = new TextSelected("RIGHT", 1, 1);
            IsEnabledMessage = textSelected2;
            TextSelected[] textSelectedArr = {textSelected, textSelected2};
            IsEnabledMessageCompanion = textSelectedArr;
            ColorUtils = EnumEntriesKt.enumEntries(textSelectedArr);
            INSTANCE = new Companion(null);
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/toggles/SomaSwitchText$TextSelected$Companion;", "", "<init>", "()V", "", "p0", "Lcom/xpinc/soma/toggles/SomaSwitchText$TextSelected;", "FlutterError", "(I)Lcom/xpinc/soma/toggles/SomaSwitchText$TextSelected;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static TextSelected FlutterError(int p0) {
                if (p0 == 0) {
                    return TextSelected.ColorUtilsCompanion;
                }
                if (p0 != 1) {
                    return null;
                }
                return TextSelected.IsEnabledMessage;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static TextSelected valueOf(String str) {
            return (TextSelected) Enum.valueOf(TextSelected.class, str);
        }

        public static TextSelected[] values() {
            return (TextSelected[]) IsEnabledMessageCompanion.clone();
        }
    }

    public final void setTextSelected(TextSelected textSelected) {
        float width;
        Intrinsics.checkNotNullParameter(textSelected, "");
        this.textSelected = textSelected;
        SomaSwitchTextBinding somaSwitchTextBinding = this.IsEnabledMessageCompanion;
        int i = WhenMappings.$EnumSwitchMapping$0[textSelected.ordinal()];
        float width2 = 0.0f;
        if (i == 1) {
            width = somaSwitchTextBinding.IsEnabledMessage.getWidth();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            width = 0.0f;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.textSelected.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            width2 = somaSwitchTextBinding.IsEnabledMessage.getWidth();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(somaSwitchTextBinding.IsEnabledMessage, (Property<FrameLayout, Float>) View.TRANSLATION_X, width, width2);
        objectAnimatorOfFloat.setDuration(this.thumbAnimationDuration);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.start();
        ColorUtilsCompanion();
        int i3 = WhenMappings.$EnumSwitchMapping$0[textSelected.ordinal()];
        if (i3 == 1) {
            SwitchTextListener switchTextListener = this.FlutterError;
            if (switchTextListener != null) {
                switchTextListener.ColorUtils(false);
                return;
            }
            return;
        }
        if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        SwitchTextListener switchTextListener2 = this.FlutterError;
        if (switchTextListener2 != null) {
            switchTextListener2.ColorUtils(true);
        }
    }

    public final void setTextStartMargin(float f) {
        this.textStartMargin = f;
        IsEnabledMessage(this, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion, f, 0.0f, 0.0f, 0.0f, 28);
        IsEnabledMessage(this, this.IsEnabledMessageCompanion.FlutterError, f, 0.0f, 0.0f, 0.0f, 28);
    }

    public final void setTextEndMargin(float f) {
        this.textEndMargin = f;
        IsEnabledMessage(this, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion, 0.0f, f, 0.0f, 0.0f, 26);
        IsEnabledMessage(this, this.IsEnabledMessageCompanion.FlutterError, 0.0f, f, 0.0f, 0.0f, 26);
    }

    public final void setTextTopMargin(float f) {
        this.textTopMargin = f;
        IsEnabledMessage(this, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion, 0.0f, 0.0f, f, 0.0f, 22);
        IsEnabledMessage(this, this.IsEnabledMessageCompanion.FlutterError, 0.0f, 0.0f, f, 0.0f, 22);
    }

    public final void setTextBottomMargin(float f) {
        this.textBottomMargin = f;
        IsEnabledMessage(this, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion, 0.0f, 0.0f, 0.0f, f, 14);
        IsEnabledMessage(this, this.IsEnabledMessageCompanion.FlutterError, 0.0f, 0.0f, 0.0f, f, 14);
    }

    public final void setThumbColor(int i) {
        this.thumbColor = i;
        IsEnabledMessage();
    }

    public final void setThumbColorDisabled(int i) {
        this.thumbColorDisabled = i;
        IsEnabledMessage();
    }

    public final void setThumbRadius(float f) {
        this.thumbRadius = f;
        IsEnabledMessage();
    }

    public final void setThumbBorderColor(int i) {
        this.thumbBorderColor = i;
        IsEnabledMessage();
    }

    public final void setThumbBorderColorDisabled(int i) {
        this.thumbBorderColorDisabled = i;
        IsEnabledMessage();
    }

    public final void setThumbBorderSize(float f) {
        this.thumbBorderSize = f;
        IsEnabledMessage();
    }

    public final void setSwitchRadius(float f) {
        this.switchRadius = f;
        IsEnabledMessageCompanion();
    }

    public final void setSwitchBorderColor(int i) {
        this.switchBorderColor = i;
        IsEnabledMessageCompanion();
    }

    public final void setSwitchBorderSize(float f) {
        this.switchBorderSize = f;
        IsEnabledMessageCompanion();
    }

    public final void setSwitchColor(int i) {
        this.switchColor = i;
        IsEnabledMessageCompanion();
    }

    public final void setSwitchTextHeight(float f) {
        this.switchTextHeight = f;
        ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.ColorUtilsCompanion.getLayoutParams();
        int i = (int) f;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setLayoutParams(new LinearLayout.LayoutParams(layoutParams.width, i));
        setLayoutParams(new LinearLayout.LayoutParams(layoutParams.width, i));
        IsEnabledMessageCompanion();
    }

    public final void setLeftText(String str) {
        this.leftText = str;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion.FlutterError;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
        ColorUtils();
    }

    public final void setRightText(String str) {
        this.rightText = str;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(str);
        ColorUtils();
    }

    public final void setTextStyle(int i) {
        this.textStyle = i;
        TextViewCompat.FlutterError(this.IsEnabledMessageCompanion.FlutterError, i);
        TextViewCompat.FlutterError(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion, i);
    }

    public final void setSelectedTextColor(int i) {
        this.selectedTextColor = i;
        ColorUtilsCompanion();
    }

    public final void setUnselectedTextColor(int i) {
        this.unselectedTextColor = i;
        ColorUtilsCompanion();
    }

    public final void setSelectedTextColorDisabled(int i) {
        this.selectedTextColorDisabled = i;
        ColorUtilsCompanion();
    }

    public final void setUnselectedTextColorDisabled(int i) {
        this.unselectedTextColorDisabled = i;
        ColorUtilsCompanion();
    }

    private final String FlutterError() {
        CharSequence text;
        Context context = getContext();
        int i = R.string.IsEnabledMessageCompanion;
        Object[] objArr = new Object[1];
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.textSelected.ordinal()];
        if (i2 == 1) {
            text = this.IsEnabledMessageCompanion.FlutterError.getText();
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            text = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getText();
        }
        objArr[0] = text;
        String string = context.getString(i, objArr);
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private final void ColorUtilsCompanion() {
        int i;
        int i2;
        if (isEnabled()) {
            i = this.selectedTextColor;
            i2 = this.unselectedTextColor;
        } else {
            i = this.selectedTextColorDisabled;
            i2 = this.unselectedTextColorDisabled;
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[this.textSelected.ordinal()];
        if (i3 == 1) {
            this.IsEnabledMessageCompanion.FlutterError.setTextColor(i);
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setTextColor(i2);
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.IsEnabledMessageCompanion.FlutterError.setTextColor(i2);
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setTextColor(i);
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = (int) this.switchTextHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(0, Integer.valueOf(i), this.switchRadius, this.switchColor, Integer.valueOf((int) this.switchBorderSize), Integer.valueOf(this.switchBorderColor));
        int i2 = (int) this.switchTextHeight;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion2 = UtilsKt.IsEnabledMessageCompanion(0, Integer.valueOf(i2), this.switchRadius, this.switchColor, Integer.valueOf((int) this.switchBorderSize), Integer.valueOf(this.thumbBorderColorDisabled));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableIsEnabledMessageCompanion);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableIsEnabledMessageCompanion2);
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
        if (constraintLayout != null) {
            constraintLayout.setBackground(stateListDrawable);
        }
    }

    private final void IsEnabledMessage() {
        FrameLayout frameLayout = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Integer numValueOf = frameLayout != null ? Integer.valueOf(frameLayout.getWidth()) : null;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(numValueOf, Integer.valueOf((int) this.switchTextHeight), this.thumbRadius, this.thumbColorDisabled, Integer.valueOf((int) this.thumbBorderSize), Integer.valueOf(this.thumbBorderColorDisabled));
        FrameLayout frameLayout2 = this.IsEnabledMessageCompanion.IsEnabledMessage;
        GradientDrawable gradientDrawableIsEnabledMessageCompanion2 = UtilsKt.IsEnabledMessageCompanion(frameLayout2 != null ? Integer.valueOf(frameLayout2.getWidth()) : null, Integer.valueOf((int) this.switchTextHeight), this.thumbRadius, this.thumbColor, Integer.valueOf((int) this.thumbBorderSize), Integer.valueOf(this.thumbBorderColor));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableIsEnabledMessageCompanion2);
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableIsEnabledMessageCompanion);
        FrameLayout frameLayout3 = this.IsEnabledMessageCompanion.IsEnabledMessage;
        if (frameLayout3 != null) {
            frameLayout3.setBackground(stateListDrawable);
        }
    }

    private static /* synthetic */ void IsEnabledMessage(SomaSwitchText somaSwitchText, View view, float f, float f2, float f3, float f4, int i) {
        if ((i & 2) != 0) {
            f = somaSwitchText.textStartMargin;
        }
        if ((i & 4) != 0) {
            f2 = somaSwitchText.textEndMargin;
        }
        if ((i & 8) != 0) {
            f3 = somaSwitchText.textTopMargin;
        }
        if ((i & 16) != 0) {
            f4 = somaSwitchText.textBottomMargin;
        }
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart((int) f);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd((int) f2);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = (int) f3;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = (int) f4;
        }
        if (view != null) {
            view.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.IsEnabledMessageCompanion.FlutterError.setEnabled(enabled);
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setEnabled(enabled);
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setEnabled(enabled);
        this.IsEnabledMessageCompanion.IsEnabledMessage.setEnabled(enabled);
        ColorUtilsCompanion();
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaSwitchText somaSwitchText, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaSwitchText, "");
            int i = WhenMappings.$EnumSwitchMapping$0[somaSwitchText.textSelected.ordinal()];
            if (i == 1) {
                somaSwitchText.setTextSelected(TextSelected.IsEnabledMessage);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                somaSwitchText.setTextSelected(TextSelected.ColorUtilsCompanion);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    private final void ColorUtils() {
        this.IsEnabledMessageCompanion.ColorUtils.setContentDescription(getContext().getString(R.string.IsEnabledMessage, this.IsEnabledMessageCompanion.FlutterError.getText(), this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.getText(), FlutterError()));
    }

    public final void setThumbAnimationDuration(long j) {
        this.thumbAnimationDuration = j;
    }

    public final void setOnToggleChangeListener(ToggleListener toggleListener) {
        this.onToggleChangeListener = toggleListener;
    }

    @Deprecated(message = "This fun will be removed soon", replaceWith = @ReplaceWith(expression = "ontoggleChangeListener", imports = {}))
    public final void setOnSwitchChangeListener(SwitchTextListener listener) {
        Intrinsics.checkNotNullParameter(listener, "");
        this.FlutterError = listener;
    }

    public final int getUnselectedTextColorDisabled() {
        return this.unselectedTextColorDisabled;
    }

    public final int getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    public final float getThumbRadius() {
        return this.thumbRadius;
    }

    public final int getThumbColorDisabled() {
        return this.thumbColorDisabled;
    }

    public final int getThumbColor() {
        return this.thumbColor;
    }

    public final float getThumbBorderSize() {
        return this.thumbBorderSize;
    }

    public final int getThumbBorderColorDisabled() {
        return this.thumbBorderColorDisabled;
    }

    public final int getThumbBorderColor() {
        return this.thumbBorderColor;
    }

    public final long getThumbAnimationDuration() {
        return this.thumbAnimationDuration;
    }

    public final float getTextTopMargin() {
        return this.textTopMargin;
    }

    public final int getTextStyle() {
        return this.textStyle;
    }

    public final float getTextStartMargin() {
        return this.textStartMargin;
    }

    public final TextSelected getTextSelected() {
        return this.textSelected;
    }

    public final float getTextEndMargin() {
        return this.textEndMargin;
    }

    public final float getTextBottomMargin() {
        return this.textBottomMargin;
    }

    public final float getSwitchTextHeight() {
        return this.switchTextHeight;
    }

    public final float getSwitchRadius() {
        return this.switchRadius;
    }

    public final int getSwitchColor() {
        return this.switchColor;
    }

    public final float getSwitchBorderSize() {
        return this.switchBorderSize;
    }

    public final int getSwitchBorderColor() {
        return this.switchBorderColor;
    }

    public final int getSelectedTextColorDisabled() {
        return this.selectedTextColorDisabled;
    }

    public final int getSelectedTextColor() {
        return this.selectedTextColor;
    }

    public final String getRightText() {
        return this.rightText;
    }

    public final ToggleListener getOnToggleChangeListener() {
        return this.onToggleChangeListener;
    }

    public final String getLeftText() {
        return this.leftText;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaSwitchText(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaSwitchText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextSelected.values().length];
            try {
                iArr[TextSelected.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextSelected.IsEnabledMessage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaSwitchText(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
