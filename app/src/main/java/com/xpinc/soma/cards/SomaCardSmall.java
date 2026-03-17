package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.databinding.SomaCardSmallBinding;
import com.xpinc.soma.cards.databinding.SomaCardSmallSkeletonBinding;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\rJ#\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\f\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR.\u0010 \u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\u000f\u001a\u0004\u0018\u00010&2\b\u0010\u0003\u001a\u0004\u0018\u00010&8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010'\"\u0004\b\u0011\u0010(R$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0018\u0010)\"\u0004\b\u000f\u0010*R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010-\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b,\u0010)R\u0016\u0010,\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b-\u0010)R\u0016\u0010+\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\f\u0010)"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardSmall;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "IsEnabledMessage", "FlutterError", "(Landroid/util/AttributeSet;)V", "IsEnabledMessageCompanion", "ToggleMessage", "Lcom/xpinc/soma/typography/SomaTextView;", "", "(Lcom/xpinc/soma/typography/SomaTextView;Ljava/lang/CharSequence;)V", "Landroid/view/ContextThemeWrapper;", "Landroid/view/ContextThemeWrapper;", "ColorUtilsCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardSmallBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardSmallBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardSmallSkeletonBinding;", "WakelockPlusApi", "Lcom/xpinc/soma/cards/databinding/SomaCardSmallSkeletonBinding;", "", "value", "badgeText", "Ljava/lang/String;", "getBadgeText", "()Ljava/lang/String;", "setBadgeText", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "(Landroid/graphics/drawable/Drawable;)V", "I", "(I)V", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardSmall extends SomaCard {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaCardSmallBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ContextThemeWrapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Drawable FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private SomaCardSmallSkeletonBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int WakelockPlusApi;
    private String badgeText;

    public /* synthetic */ SomaCardSmall(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardSmall(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.ITrustedWebActivityCallback_Parcel, R.layout.ITrustedWebActivityServiceDefault);
        Intrinsics.checkNotNullParameter(context, "");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
        this.ColorUtilsCompanion = contextThemeWrapper;
        this.IsEnabledMessage = SomaCardSmallBinding.IsEnabledMessage(LayoutInflater.from(contextThemeWrapper));
        FlutterError(attributeSet);
    }

    public final void setBadgeText(String str) {
        this.badgeText = str;
        ToggleMessage();
    }

    private final void IsEnabledMessageCompanion(Drawable drawable) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ShimmerFrameLayout shimmerFrameLayout;
        this.FlutterError = drawable;
        SomaCardSmallSkeletonBinding somaCardSmallSkeletonBinding = this.IsEnabledMessageCompanion;
        if (somaCardSmallSkeletonBinding != null && (shimmerFrameLayout = somaCardSmallSkeletonBinding.ColorUtilsCompanion) != null) {
            shimmerFrameLayout.setBackground(drawable);
        }
        SomaCardSmallSkeletonBinding somaCardSmallSkeletonBinding2 = this.IsEnabledMessageCompanion;
        if (somaCardSmallSkeletonBinding2 != null && (constraintLayout2 = somaCardSmallSkeletonBinding2.FlutterError) != null) {
            constraintLayout2.setBackground(drawable);
        }
        SomaCardSmallBinding somaCardSmallBinding = this.IsEnabledMessage;
        if (somaCardSmallBinding == null || (constraintLayout = somaCardSmallBinding.IsEnabledMessageCompanion) == null) {
            return;
        }
        constraintLayout.setBackground(drawable);
    }

    private final void FlutterError(int i) {
        ImageView imageView;
        AppCompatImageView appCompatImageView;
        this.ColorUtils = i;
        SomaCardSmallBinding somaCardSmallBinding = this.IsEnabledMessage;
        if (somaCardSmallBinding != null && (appCompatImageView = somaCardSmallBinding.ColorUtilsCompanion) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
        }
        SomaCardSmallBinding somaCardSmallBinding2 = this.IsEnabledMessage;
        if (somaCardSmallBinding2 == null || (imageView = somaCardSmallBinding2.IsEnabledMessage) == null) {
            return;
        }
        ImageViewExtensionsKt.IsEnabledMessage(imageView, i);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        Group group;
        SomaBadgeNotification somaBadgeNotification;
        super.ColorUtils();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1 || i == 2) {
            ToggleMessage();
            return;
        }
        if (i != 3) {
            if (i == 4) {
                this.IsEnabledMessageCompanion = SomaCardSmallSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(getContext()), this);
                return;
            } else {
                Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                return;
            }
        }
        SomaCardSmallBinding somaCardSmallBinding = this.IsEnabledMessage;
        if (somaCardSmallBinding != null && (somaBadgeNotification = somaCardSmallBinding.ColorUtils) != null) {
            ViewExtentionKt.ColorUtilsCompanion(somaBadgeNotification);
        }
        SomaCardSmallBinding somaCardSmallBinding2 = this.IsEnabledMessage;
        if (somaCardSmallBinding2 == null || (group = somaCardSmallBinding2.ToggleMessageCompanion) == null) {
            return;
        }
        ViewExtentionKt.ColorUtilsCompanion(group);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        IsEnabledMessageCompanion(this.FlutterError);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        super.FlutterError();
        IsEnabledMessageCompanion(this.FlutterError);
        FlutterError(this.ColorUtils);
        int i = this.WakelockPlusApi;
        this.WakelockPlusApi = i;
        SomaCardSmallBinding somaCardSmallBinding = this.IsEnabledMessage;
        if (somaCardSmallBinding != null && (somaTextView2 = somaCardSmallBinding.WakelockPlusApiCompanion) != null) {
            somaTextView2.setTextColor(i);
        }
        int i2 = this.ToggleMessageCompanion;
        this.ToggleMessageCompanion = i2;
        SomaCardSmallBinding somaCardSmallBinding2 = this.IsEnabledMessage;
        if (somaCardSmallBinding2 != null && (somaTextView = somaCardSmallBinding2.ToggleMessage) != null) {
            somaTextView.setTextColor(i2);
        }
        int i3 = this.Messages_gKt;
        this.Messages_gKt = i3;
        SomaCardSmallBinding somaCardSmallBinding3 = this.IsEnabledMessage;
        if (somaCardSmallBinding3 != null && (somaHideableTextView2 = somaCardSmallBinding3.WakelockPlusApi) != null) {
            somaHideableTextView2.setTextColor(i3);
        }
        int i4 = this.WakelockPlusApiCompanion;
        this.WakelockPlusApiCompanion = i4;
        SomaCardSmallBinding somaCardSmallBinding4 = this.IsEnabledMessage;
        if (somaCardSmallBinding4 == null || (somaHideableTextView = somaCardSmallBinding4.WakelockPlusApi) == null) {
            return;
        }
        somaHideableTextView.setHideableTextViewHiddenTextColor(i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.invalidateMenu, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBadgeText(typedArrayObtainStyledAttributes.getString(R.styleable.initializeViewTreeOwners));
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getDrawable(R.styleable.onConfigurationChanged));
        FlutterError(typedArrayObtainStyledAttributes.getColor(R.styleable.onCreate, 0));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.onMultiWindowModeChanged, 0);
        this.WakelockPlusApi = color;
        SomaCardSmallBinding somaCardSmallBinding = this.IsEnabledMessage;
        if (somaCardSmallBinding != null && (somaTextView2 = somaCardSmallBinding.WakelockPlusApiCompanion) != null) {
            somaTextView2.setTextColor(color);
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.onMenuItemSelected, 0);
        this.ToggleMessageCompanion = color2;
        SomaCardSmallBinding somaCardSmallBinding2 = this.IsEnabledMessage;
        if (somaCardSmallBinding2 != null && (somaTextView = somaCardSmallBinding2.ToggleMessage) != null) {
            somaTextView.setTextColor(color2);
        }
        int color3 = typedArrayObtainStyledAttributes.getColor(R.styleable.onPictureInPictureModeChanged, 0);
        this.Messages_gKt = color3;
        SomaCardSmallBinding somaCardSmallBinding3 = this.IsEnabledMessage;
        if (somaCardSmallBinding3 != null && (somaHideableTextView2 = somaCardSmallBinding3.WakelockPlusApi) != null) {
            somaHideableTextView2.setTextColor(color3);
        }
        int color4 = typedArrayObtainStyledAttributes.getColor(R.styleable.onCreatePanelMenu, 0);
        this.WakelockPlusApiCompanion = color4;
        SomaCardSmallBinding somaCardSmallBinding4 = this.IsEnabledMessage;
        if (somaCardSmallBinding4 != null && (somaHideableTextView = somaCardSmallBinding4.WakelockPlusApi) != null) {
            somaHideableTextView.setHideableTextViewHiddenTextColor(color4);
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessageCompanion() {
        super.IsEnabledMessageCompanion();
        ToggleMessage();
    }

    private final void ToggleMessage() {
        String value;
        Group group;
        Group group2;
        SomaBadgeNotification somaBadgeNotification;
        Group group3;
        SomaBadgeNotification somaBadgeNotification2;
        String str = this.badgeText;
        if (str != null && str.length() != 0) {
            SomaCardSmallBinding somaCardSmallBinding = this.IsEnabledMessage;
            if (somaCardSmallBinding != null && (somaBadgeNotification2 = somaCardSmallBinding.ColorUtils) != null) {
                somaBadgeNotification2.setText(this.badgeText);
                ViewExtentionKt.FlutterError(somaBadgeNotification2);
            }
            SomaCardSmallBinding somaCardSmallBinding2 = this.IsEnabledMessage;
            if (somaCardSmallBinding2 == null || (group3 = somaCardSmallBinding2.ToggleMessageCompanion) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(group3);
            return;
        }
        SomaCardSmallBinding somaCardSmallBinding3 = this.IsEnabledMessage;
        if (somaCardSmallBinding3 != null && (somaBadgeNotification = somaCardSmallBinding3.ColorUtils) != null) {
            ViewExtentionKt.IsEnabledMessageCompanion(somaBadgeNotification);
        }
        getCurrentView();
        String subtitle = getSubtitle();
        if ((subtitle == null || subtitle.length() == 0) && ((value = getValue()) == null || value.length() == 0)) {
            SomaCardSmallBinding somaCardSmallBinding4 = this.IsEnabledMessage;
            if (somaCardSmallBinding4 == null || (group = somaCardSmallBinding4.ToggleMessageCompanion) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(group);
            return;
        }
        SomaCardSmallBinding somaCardSmallBinding5 = this.IsEnabledMessage;
        if (somaCardSmallBinding5 == null || (group2 = somaCardSmallBinding5.ToggleMessageCompanion) == null) {
            return;
        }
        ViewExtentionKt.FlutterError(group2);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils(SomaTextView p0, CharSequence p1) {
        super.ColorUtils(p0, p1);
        ToggleMessage();
    }

    public final String getBadgeText() {
        return this.badgeText;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSmall(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSmall(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSmall(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
