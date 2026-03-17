package com.xpinc.soma.cells.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.avatar.SomaAvatarCircle;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.databinding.SomaCellNormalBinding;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.TextViewExtensionKt;
import com.xpinc.soma.utils.UtilsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ,2\u00020\u0001:\u0001,B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0018R\u0014\u0010\r\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR*\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020$8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cells/cell/SomaCellControlType$Value;", "", "IsEnabledMessage", "(Lcom/xpinc/soma/cells/cell/SomaCellControlType$Value;)V", "", "isSelected", "()Z", "selected", "setSelected", "(Z)V", "enabled", "setEnabled", "Lcom/xpinc/soma/cells/cell/SomaCellControlType$Interaction;", "(Lcom/xpinc/soma/cells/cell/SomaCellControlType$Interaction;IZ)V", "Lcom/xpinc/soma/cells/databinding/SomaCellNormalBinding;", "ColorUtils", "Lcom/xpinc/soma/cells/databinding/SomaCellNormalBinding;", "FlutterError", "I", "IsEnabledMessageCompanion", "WakelockPlusApi", "ColorUtilsCompanion", "ToggleMessage", "Messages_gKt", "WakelockPlusApiCompanion", "Lcom/xpinc/soma/cells/cell/SomaCellVO;", "value", "somaCellVO", "Lcom/xpinc/soma/cells/cell/SomaCellVO;", "getSomaCellVO", "()Lcom/xpinc/soma/cells/cell/SomaCellVO;", "setSomaCellVO", "(Lcom/xpinc/soma/cells/cell/SomaCellVO;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellNormal extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaCellNormalBinding IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ColorUtilsCompanion;
    private SomaCellVO somaCellVO;

    public /* synthetic */ SomaCellNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCellNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaCellNormalBinding somaCellNormalBindingIsEnabledMessage = SomaCellNormalBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaCellNormalBindingIsEnabledMessage, "");
        this.IsEnabledMessage = somaCellNormalBindingIsEnabledMessage;
        this.somaCellVO = new SomaCellVO(null, null, null, false, null, null, null, 127, null);
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSession, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        somaCellNormalBindingIsEnabledMessage.ToggleMessageCompanion.setTextColor(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IResultReceiver_Parcel));
        somaCellNormalBindingIsEnabledMessage.FlutterError.setTextColor(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatCustomAction));
        this.IsEnabledMessageCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatShuffleMode);
        this.ColorUtilsCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IResultReceiver_Parcel);
        this.ColorUtils = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IResultReceiverDefault);
        this.FlutterError = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.IResultReceiverStubProxy);
        this.WakelockPlusApi = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatCustomActionBuilder);
        somaCellNormalBindingIsEnabledMessage.Messages_gKt.setBackgroundColor(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatBuilder));
        ViewGroup.LayoutParams layoutParams = somaCellNormalBindingIsEnabledMessage.Messages_gKt.getLayoutParams();
        if (layoutParams != null) {
            View view = somaCellNormalBindingIsEnabledMessage.Messages_gKt;
            layoutParams.height = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatRepeatMode);
            view.setLayoutParams(layoutParams);
        }
        this.ToggleMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatCustomAction1);
        this.WakelockPlusApiCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatApi22Impl);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setSomaCellVO(SomaCellVO somaCellVO) {
        int i;
        Intrinsics.checkNotNullParameter(somaCellVO, "");
        this.somaCellVO = somaCellVO;
        SomaCellNormalBinding somaCellNormalBinding = this.IsEnabledMessage;
        if (somaCellVO.ToggleMessageCompanion != null) {
            int width = getWidth();
            int height = getHeight();
            GradientDrawable gradientDrawableFlutterError = UtilsKt.FlutterError(Integer.valueOf(width), Integer.valueOf(height), this.ToggleMessage);
            int width2 = getWidth();
            int height2 = getHeight();
            setBackground(UtilsKt.FlutterError(UtilsKt.FlutterError(Integer.valueOf(width2), Integer.valueOf(height2), this.WakelockPlusApiCompanion), gradientDrawableFlutterError));
        } else {
            setBackgroundResource(0);
        }
        SomaCellImageType somaCellImageType = this.somaCellVO.WakelockPlusApi;
        if (Intrinsics.areEqual(somaCellImageType, SomaCellImageType.TextOnly.INSTANCE)) {
            FrameLayout frameLayout = this.IsEnabledMessage.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            ViewExtentionKt.IsEnabledMessageCompanion(frameLayout);
        } else if (!(somaCellImageType instanceof SomaCellImageType.Icon)) {
            if (!(somaCellImageType instanceof SomaCellImageType.Avatar)) {
                throw new NoWhenBranchMatchedException();
            }
            SomaCellImageType somaCellImageType2 = this.somaCellVO.WakelockPlusApi;
            Intrinsics.checkNotNull(somaCellImageType2, "");
            SomaCellImageType.Avatar avatar = (SomaCellImageType.Avatar) somaCellImageType2;
            FrameLayout frameLayout2 = this.IsEnabledMessage.IsEnabledMessage;
            Intrinsics.checkNotNull(frameLayout2);
            FrameLayout frameLayout3 = frameLayout2;
            ViewExtentionKt.FlutterError(frameLayout3);
            ViewGroup.LayoutParams layoutParams = frameLayout3.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.width = (int) frameLayout2.getResources().getDimension(R.dimen.WakelockPlusApi);
                frameLayout3.setLayoutParams(layoutParams2);
                SomaAvatarCircle somaAvatarCircle = this.IsEnabledMessage.IsEnabledMessageCompanion;
                somaAvatarCircle.setAvatarCircleVO(avatar.ColorUtils);
                Intrinsics.checkNotNull(somaAvatarCircle);
                ViewExtentionKt.FlutterError(somaAvatarCircle);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        } else {
            SomaCellImageType somaCellImageType3 = this.somaCellVO.WakelockPlusApi;
            Intrinsics.checkNotNull(somaCellImageType3, "");
            SomaCellImageType.Icon icon = (SomaCellImageType.Icon) somaCellImageType3;
            FrameLayout frameLayout4 = this.IsEnabledMessage.IsEnabledMessage;
            frameLayout4.removeAllViews();
            Intrinsics.checkNotNull(frameLayout4);
            ViewExtentionKt.FlutterError(frameLayout4);
            ImageView imageView = new ImageView(frameLayout4.getContext());
            imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), icon.IsEnabledMessageCompanion));
            if (icon.IsEnabledMessage == 0) {
                i = this.IsEnabledMessageCompanion;
            } else {
                i = icon.IsEnabledMessage;
            }
            ImageViewExtensionsKt.IsEnabledMessage(imageView, i);
            imageView.setContentDescription(icon.ColorUtilsCompanion);
            frameLayout4.addView(imageView);
        }
        SomaTextView somaTextView = somaCellNormalBinding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaTextView, this.somaCellVO.ColorUtils);
        SomaTextView somaTextView2 = somaCellNormalBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaTextView2, this.somaCellVO.IsEnabledMessageCompanion);
        SomaBadgeNotification somaBadgeNotification = somaCellNormalBinding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaBadgeNotification, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaBadgeNotification, this.somaCellVO.ColorUtilsCompanion);
        SomaCellControlType somaCellControlType = this.somaCellVO.FlutterError;
        if (!(somaCellControlType instanceof SomaCellControlType.ChevronRight)) {
            if (!(somaCellControlType instanceof SomaCellControlType.More)) {
                if (!(somaCellControlType instanceof SomaCellControlType.Checkbox)) {
                    if (somaCellControlType instanceof SomaCellControlType.Value) {
                        IsEnabledMessage((SomaCellControlType.Value) somaCellControlType);
                    } else if (!(somaCellControlType instanceof SomaCellControlType.ValueWithChevronRight)) {
                        if (!Intrinsics.areEqual(somaCellControlType, SomaCellControlType.None.INSTANCE)) {
                            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                        } else {
                            LinearLayoutCompat linearLayoutCompat = this.IsEnabledMessage.ColorUtilsCompanion;
                            linearLayoutCompat.removeAllViews();
                            Intrinsics.checkNotNull(linearLayoutCompat);
                            ViewExtentionKt.IsEnabledMessageCompanion(linearLayoutCompat);
                            setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cells.cell.SomaCellNormal$$ExternalSyntheticLambda1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    SomaCellNormal.FlutterError(this.IsEnabledMessageCompanion, view);
                                }
                            });
                        }
                    } else {
                        SomaCellControlType.ValueWithChevronRight valueWithChevronRight = (SomaCellControlType.ValueWithChevronRight) somaCellControlType;
                        IsEnabledMessage(new SomaCellControlType.Value(valueWithChevronRight.ColorUtils, valueWithChevronRight.ColorUtilsCompanion));
                        LinearLayoutCompat linearLayoutCompat2 = this.IsEnabledMessage.ColorUtilsCompanion;
                        Space space = new Space(linearLayoutCompat2.getContext());
                        space.setLayoutParams(new LinearLayoutCompat.LayoutParams(16, -2));
                        linearLayoutCompat2.addView(space);
                        IsEnabledMessage(new SomaCellControlType.ChevronRight(valueWithChevronRight.IsEnabledMessageCompanion), R.drawable.IsEnabledMessage, false);
                        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cells.cell.SomaCellNormal$$ExternalSyntheticLambda2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SomaCellNormal.ColorUtils(this.FlutterError, view);
                            }
                        });
                    }
                } else {
                    LinearLayoutCompat linearLayoutCompat3 = this.IsEnabledMessage.ColorUtilsCompanion;
                    linearLayoutCompat3.removeAllViews();
                    Intrinsics.checkNotNull(linearLayoutCompat3);
                    ViewExtentionKt.FlutterError(linearLayoutCompat3);
                    Context context = linearLayoutCompat3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    SomaCheckBox somaCheckBox = new SomaCheckBox(context, null, 0, 0, 14, null);
                    somaCheckBox.setChecked(isSelected());
                    somaCheckBox.setEnabled(isEnabled());
                    somaCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.xpinc.soma.cells.cell.SomaCellNormal$$ExternalSyntheticLambda3
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                            SomaCellNormal.IsEnabledMessageCompanion(this.IsEnabledMessage, z);
                        }
                    });
                    somaCheckBox.setContentDescription(((SomaCellControlType.Checkbox) somaCellControlType).IsEnabledMessageCompanion);
                    linearLayoutCompat3.addView(somaCheckBox);
                }
            } else {
                IsEnabledMessage((SomaCellControlType.More) somaCellControlType, R.drawable.FlutterError, true);
                setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cells.cell.SomaCellNormal$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SomaCellNormal.ColorUtilsCompanion(this.IsEnabledMessage, view);
                    }
                });
            }
        } else {
            IsEnabledMessage((SomaCellControlType.ChevronRight) somaCellControlType, R.drawable.IsEnabledMessage, true);
            setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cells.cell.SomaCellNormal$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SomaCellNormal.ColorUtils(this.FlutterError, view);
                }
            });
        }
        View view = somaCellNormalBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(view, "");
        ViewExtentionKt.FlutterError(view, this.somaCellVO.IsEnabledMessage, null, 6);
    }

    private final void IsEnabledMessage(SomaCellControlType.Value p0) {
        LinearLayoutCompat linearLayoutCompat = this.IsEnabledMessage.ColorUtilsCompanion;
        linearLayoutCompat.removeAllViews();
        Intrinsics.checkNotNull(linearLayoutCompat);
        ViewExtentionKt.FlutterError(linearLayoutCompat);
        Context context = linearLayoutCompat.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaTextView somaTextView = new SomaTextView(context, null, 0, 6, null);
        somaTextView.setText(p0.ColorUtils);
        somaTextView.setTextSize(2, 16.0f);
        int i = WhenMappings.$EnumSwitchMapping$0[p0.IsEnabledMessageCompanion.ordinal()];
        if (i == 1) {
            somaTextView.setTextColor(this.ColorUtils);
        } else if (i == 2) {
            somaTextView.setTextColor(this.FlutterError);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            somaTextView.setTextColor(this.ColorUtilsCompanion);
        }
        linearLayoutCompat.addView(somaTextView);
    }

    private final void IsEnabledMessage(SomaCellControlType.Interaction p0, int p1, boolean p2) {
        LinearLayoutCompat linearLayoutCompat = this.IsEnabledMessage.ColorUtilsCompanion;
        if (p2) {
            linearLayoutCompat.removeAllViews();
        }
        Intrinsics.checkNotNull(linearLayoutCompat);
        ViewExtentionKt.FlutterError(linearLayoutCompat);
        ImageView imageView = new ImageView(linearLayoutCompat.getContext());
        imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), p1));
        ImageViewExtensionsKt.IsEnabledMessage(imageView, this.WakelockPlusApi);
        imageView.setContentDescription(p0.IsEnabledMessageCompanion);
        linearLayoutCompat.addView(imageView);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaCellNormal somaCellNormal, boolean z) {
        Intrinsics.checkNotNullParameter(somaCellNormal, "");
        somaCellNormal.setSelected(z);
    }

    public static /* synthetic */ void ColorUtils(SomaCellNormal somaCellNormal, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCellNormal, "");
            Function1<? super Boolean, Unit> function1 = somaCellNormal.somaCellVO.ToggleMessageCompanion;
            if (function1 != null) {
                function1.invoke(null);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void FlutterError(SomaCellNormal somaCellNormal, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCellNormal, "");
            Function1<? super Boolean, Unit> function1 = somaCellNormal.somaCellVO.ToggleMessageCompanion;
            if (function1 != null) {
                function1.invoke(null);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaCellNormal somaCellNormal, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCellNormal, "");
            Function1<? super Boolean, Unit> function1 = somaCellNormal.somaCellVO.ToggleMessageCompanion;
            if (function1 != null) {
                function1.invoke(null);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    @Override // android.view.View
    public final boolean isSelected() {
        if (this.somaCellVO.FlutterError instanceof SomaCellControlType.Checkbox) {
            LinearLayoutCompat linearLayoutCompat = this.IsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
            Sequence sequenceFilter = SequencesKt.filter(ViewGroupKt.IsEnabledMessageCompanion(linearLayoutCompat), new Function1<Object, Boolean>() { // from class: com.xpinc.soma.cells.cell.SomaCellNormal$isSelected$$inlined$filterIsInstance$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object obj) {
                    return Boolean.valueOf(obj instanceof SomaCheckBox);
                }
            });
            Intrinsics.checkNotNull(sequenceFilter, "");
            SomaCheckBox somaCheckBox = (SomaCheckBox) SequencesKt.firstOrNull(sequenceFilter);
            if (somaCheckBox != null) {
                return somaCheckBox.isChecked();
            }
            return false;
        }
        return super.isSelected();
    }

    @Override // android.view.View
    public final void setEnabled(boolean enabled) {
        if (this.somaCellVO.FlutterError instanceof SomaCellControlType.Checkbox) {
            LinearLayoutCompat linearLayoutCompat = this.IsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
            Sequence sequenceFilter = SequencesKt.filter(ViewGroupKt.IsEnabledMessageCompanion(linearLayoutCompat), new Function1<Object, Boolean>() { // from class: com.xpinc.soma.cells.cell.SomaCellNormal$setEnabled$$inlined$filterIsInstance$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object obj) {
                    return Boolean.valueOf(obj instanceof SomaCheckBox);
                }
            });
            Intrinsics.checkNotNull(sequenceFilter, "");
            SomaCheckBox somaCheckBox = (SomaCheckBox) SequencesKt.firstOrNull(sequenceFilter);
            if (somaCheckBox != null) {
                somaCheckBox.setEnabled(enabled);
            }
        }
        super.setEnabled(enabled);
    }

    @Override // android.view.View
    public final void setSelected(boolean selected) {
        if (this.somaCellVO.FlutterError instanceof SomaCellControlType.Checkbox) {
            LinearLayoutCompat linearLayoutCompat = this.IsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "");
            Sequence sequenceFilter = SequencesKt.filter(ViewGroupKt.IsEnabledMessageCompanion(linearLayoutCompat), new Function1<Object, Boolean>() { // from class: com.xpinc.soma.cells.cell.SomaCellNormal$setSelected$$inlined$filterIsInstance$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object obj) {
                    return Boolean.valueOf(obj instanceof SomaCheckBox);
                }
            });
            Intrinsics.checkNotNull(sequenceFilter, "");
            SomaCheckBox somaCheckBox = (SomaCheckBox) SequencesKt.firstOrNull(sequenceFilter);
            if (somaCheckBox != null) {
                somaCheckBox.setChecked(selected);
            }
        }
        super.setSelected(selected);
    }

    public final SomaCellVO getSomaCellVO() {
        return this.somaCellVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SomaCellValueTextColorType.values().length];
            try {
                iArr[SomaCellValueTextColorType.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaCellValueTextColorType.IsEnabledMessageCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SomaCellValueTextColorType.FlutterError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
