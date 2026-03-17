package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.databinding.SomaCardSuitabilityBinding;
import com.xpinc.soma.cards.databinding.SomaCardSuitabilitySkeletonBinding;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b#\u0018\u0000 d2\u00020\u00012\u00020\u0002:\u0001dB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R*\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010+R.\u0010-\u001a\u0004\u0018\u00010,2\b\u0010&\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R.\u00104\u001a\u0004\u0018\u0001032\b\u0010&\u001a\u0004\u0018\u0001038\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R.\u0010;\u001a\u0004\u0018\u00010:2\b\u0010&\u001a\u0004\u0018\u00010:8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R.\u0010B\u001a\u0004\u0018\u00010A2\b\u0010&\u001a\u0004\u0018\u00010A8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR.\u0010H\u001a\u0004\u0018\u00010A2\b\u0010&\u001a\u0004\u0018\u00010A8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR.\u0010K\u001a\u0004\u0018\u00010A2\b\u0010&\u001a\u0004\u0018\u00010A8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010C\u001a\u0004\bL\u0010E\"\u0004\bM\u0010GR.\u0010N\u001a\u0004\u0018\u00010A2\b\u0010&\u001a\u0004\u0018\u00010A8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010C\u001a\u0004\bO\u0010E\"\u0004\bP\u0010GR.\u0010Q\u001a\u0004\u0018\u00010A2\b\u0010&\u001a\u0004\u0018\u00010A8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010C\u001a\u0004\bR\u0010E\"\u0004\bS\u0010GR.\u0010T\u001a\u0004\u0018\u0001032\b\u0010&\u001a\u0004\u0018\u0001038\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bT\u00105\u001a\u0004\bU\u00107\"\u0004\bV\u00109R.\u0010W\u001a\u0004\u0018\u0001032\b\u0010&\u001a\u0004\u0018\u0001038\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bW\u00105\u001a\u0004\bX\u00107\"\u0004\bY\u00109R$\u0010Z\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bZ\u0010(\"\u0004\b[\u0010+R$\u0010\\\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\\\u0010(\"\u0004\b]\u0010+R$\u0010^\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b^\u0010(\"\u0004\b_\u0010+R$\u0010`\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00078\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b`\u0010(\"\u0004\ba\u0010+R(\u0010b\u001a\u0004\u0018\u0001032\b\u0010&\u001a\u0004\u0018\u0001038\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bb\u00105\"\u0004\bc\u00109"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardSuitability;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/os/Parcelable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "p0", "", "FlutterError", "(Landroid/util/AttributeSet;)V", "()V", "IsEnabledMessage", "removeAllViews", "IsEnabledMessageCompanion", "ColorUtils", "p1", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Landroid/view/ContextThemeWrapper;", "styledContext", "Landroid/view/ContextThemeWrapper;", "Lcom/xpinc/soma/cards/databinding/SomaCardSuitabilityBinding;", "normalBinding", "Lcom/xpinc/soma/cards/databinding/SomaCardSuitabilityBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardSuitabilitySkeletonBinding;", "skeletonBinding", "Lcom/xpinc/soma/cards/databinding/SomaCardSuitabilitySkeletonBinding;", "value", "imageResource", "I", "getImageResource", "setImageResource", "(I)V", "Landroid/view/View;", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "", "topSubtitle", "Ljava/lang/String;", "getTopSubtitle", "()Ljava/lang/String;", "setTopSubtitle", "(Ljava/lang/String;)V", "topValue", "getTopValue", "setTopValue", "bottomSubtitle", "getBottomSubtitle", "setBottomSubtitle", "bottomValue", "getBottomValue", "setBottomValue", "linkText", "getLinkText", "setLinkText", "linkIcon", "getLinkIcon", "setLinkIcon", "errorIcon", "getErrorIcon", "setErrorIcon", "valueCardColor", "setValueCardColor", "subtitleCardColor", "setSubtitleCardColor", "topSubtitleCardColor", "setTopSubtitleCardColor", "iconCardColor", "setIconCardColor", "backgroundCard", "setBackgroundCard", "CREATOR"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardSuitability extends SomaCard implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Drawable backgroundCard;
    private String bottomSubtitle;
    private String bottomValue;
    private View contentView;
    private Drawable errorIcon;
    private int iconCardColor;
    private Bitmap imageBitmap;
    private Drawable imageDrawable;
    private int imageResource;
    private Drawable linkIcon;
    private String linkText;
    private SomaCardSuitabilityBinding normalBinding;
    private SomaCardSuitabilitySkeletonBinding skeletonBinding;
    private final ContextThemeWrapper styledContext;
    private int subtitleCardColor;
    private String topSubtitle;
    private int topSubtitleCardColor;
    private String topValue;
    private int valueCardColor;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public /* synthetic */ SomaCardSuitability(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.WakelockPlusApiCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCardSuitability(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.INotificationSideChannel, R.layout.ITrustedWebActivityServiceStub);
        Intrinsics.checkNotNullParameter(context, "");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.WakelockPlusApiCompanion);
        this.styledContext = contextThemeWrapper;
        this.normalBinding = SomaCardSuitabilityBinding.ColorUtilsCompanion(LayoutInflater.from(contextThemeWrapper), this);
    }

    public final void setImageResource(int i) {
        FrameLayout frameLayout;
        this.imageResource = i;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding == null || (frameLayout = somaCardSuitabilityBinding.ColorUtilsCompanion) == null) {
            return;
        }
        if (this.imageResource != 0) {
            ViewExtentionKt.FlutterError(frameLayout);
            frameLayout.removeAllViews();
            ImageView imageView = new ImageView(frameLayout.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setImageResource(i);
            frameLayout.addView(imageView);
            return;
        }
        ViewExtentionKt.IsEnabledMessageCompanion(frameLayout);
    }

    public final void setContentView(View view) {
        FrameLayout frameLayout;
        this.contentView = view;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding == null || (frameLayout = somaCardSuitabilityBinding.ColorUtilsCompanion) == null) {
            return;
        }
        if (view != null) {
            ViewExtentionKt.FlutterError(frameLayout);
            frameLayout.removeAllViews();
            frameLayout.addView(view);
            return;
        }
        ViewExtentionKt.IsEnabledMessageCompanion(frameLayout);
    }

    public final void setImageDrawable(Drawable drawable) {
        FrameLayout frameLayout;
        this.imageDrawable = drawable;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding == null || (frameLayout = somaCardSuitabilityBinding.ColorUtilsCompanion) == null) {
            return;
        }
        if (drawable != null) {
            ViewExtentionKt.FlutterError(frameLayout);
            frameLayout.removeAllViews();
            ImageView imageView = new ImageView(this.styledContext);
            imageView.setImageDrawable(drawable);
            frameLayout.addView(imageView);
            return;
        }
        ViewExtentionKt.IsEnabledMessageCompanion(frameLayout);
    }

    public final void setImageBitmap(Bitmap bitmap) {
        FrameLayout frameLayout;
        this.imageBitmap = bitmap;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding == null || (frameLayout = somaCardSuitabilityBinding.ColorUtilsCompanion) == null) {
            return;
        }
        if (bitmap != null) {
            ViewExtentionKt.FlutterError(frameLayout);
            frameLayout.removeAllViews();
            ImageView imageView = new ImageView(this.styledContext);
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.FIT_END);
            frameLayout.addView(imageView);
            return;
        }
        ViewExtentionKt.IsEnabledMessageCompanion(frameLayout);
    }

    public final void setTopSubtitle(String str) {
        this.topSubtitle = str;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        ColorUtils(somaCardSuitabilityBinding != null ? somaCardSuitabilityBinding.Messages_gKt : null, str);
    }

    public final void setTopValue(String str) {
        this.topValue = str;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        ColorUtils(somaCardSuitabilityBinding != null ? somaCardSuitabilityBinding.WakelockPlusApiCompanion : null, str);
    }

    public final void setBottomSubtitle(String str) {
        this.bottomSubtitle = str;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        ColorUtils(somaCardSuitabilityBinding != null ? somaCardSuitabilityBinding.ColorUtils : null, str);
    }

    public final void setBottomValue(String str) {
        this.bottomValue = str;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        ColorUtils(somaCardSuitabilityBinding != null ? somaCardSuitabilityBinding.FlutterError : null, str);
    }

    public final void setLinkText(String str) {
        this.linkText = str;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        LinkText linkText = somaCardSuitabilityBinding != null ? somaCardSuitabilityBinding.WakelockPlusApi : null;
        if (linkText != null) {
            String str2 = str;
            if (str2 == null || StringsKt.isBlank(str2)) {
                ViewExtentionKt.IsEnabledMessageCompanion(linkText);
            } else {
                ViewExtentionKt.FlutterError(linkText);
            }
            linkText.setText(str);
        }
    }

    public final void setLinkIcon(Drawable drawable) {
        SomaCardSuitabilityBinding somaCardSuitabilityBinding;
        LinkText linkText;
        this.linkIcon = drawable;
        if (drawable == null || (somaCardSuitabilityBinding = this.normalBinding) == null || (linkText = somaCardSuitabilityBinding.WakelockPlusApi) == null) {
            return;
        }
        linkText.setIconDrawable(drawable);
    }

    public final void setErrorIcon(Drawable drawable) {
        ImageView imageView;
        this.errorIcon = drawable;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding == null || (imageView = somaCardSuitabilityBinding.ToggleMessage) == null) {
            return;
        }
        imageView.setImageDrawable(this.errorIcon);
    }

    private final void setValueCardColor(int i) {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        this.valueCardColor = i;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding != null && (somaTextView2 = somaCardSuitabilityBinding.WakelockPlusApiCompanion) != null) {
            somaTextView2.setTextColor(i);
        }
        SomaCardSuitabilityBinding somaCardSuitabilityBinding2 = this.normalBinding;
        if (somaCardSuitabilityBinding2 == null || (somaTextView = somaCardSuitabilityBinding2.FlutterError) == null) {
            return;
        }
        somaTextView.setTextColor(i);
    }

    private final void setSubtitleCardColor(int i) {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        this.subtitleCardColor = i;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding != null && (somaTextView2 = somaCardSuitabilityBinding.Messages_gKt) != null) {
            somaTextView2.setTextColor(i);
        }
        SomaCardSuitabilityBinding somaCardSuitabilityBinding2 = this.normalBinding;
        if (somaCardSuitabilityBinding2 == null || (somaTextView = somaCardSuitabilityBinding2.ColorUtils) == null) {
            return;
        }
        somaTextView.setTextColor(i);
    }

    private final void setTopSubtitleCardColor(int i) {
        SomaTextView somaTextView;
        this.topSubtitleCardColor = i;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding == null || (somaTextView = somaCardSuitabilityBinding.Messages_gKt) == null) {
            return;
        }
        somaTextView.setTextColor(i);
    }

    private final void setIconCardColor(int i) {
        ImageView imageView;
        this.iconCardColor = i;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding == null || (imageView = somaCardSuitabilityBinding.ToggleMessage) == null) {
            return;
        }
        ImageViewExtensionsKt.IsEnabledMessage(imageView, i);
    }

    private final void setBackgroundCard(Drawable drawable) {
        ConstraintLayout constraintLayout;
        this.backgroundCard = drawable;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding == null || (constraintLayout = somaCardSuitabilityBinding.IsEnabledMessage) == null) {
            return;
        }
        constraintLayout.setBackground(drawable);
    }

    public SomaCardSuitability(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "");
        throw new NotImplementedError("An operation is not implemented: context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.startIntentSenderForResult, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.setContentView, 0));
        setBottomSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.startActivityForResult));
        setBottomValue(typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityExternalSyntheticLambda0));
        setTopSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityApi33Impl));
        setTopValue(typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityReportFullyDrawnExecutor));
        setLinkText(typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivity4));
        setLinkIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ComponentActivityCompanion));
        setErrorIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.reportFullyDrawn));
        setValueCardColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentActivityExternalSyntheticLambda5, 0));
        setBackgroundCard(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ComponentActivityExternalSyntheticLambda1));
        setIconCardColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentActivityExternalSyntheticLambda2, 0));
        setSubtitleCardColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentActivityExternalSyntheticLambda4, 0));
        setTopSubtitleCardColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentActivityExternalSyntheticLambda3, this.subtitleCardColor));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        super.FlutterError();
        setValueCardColor(this.valueCardColor);
        setBackgroundCard(this.backgroundCard);
        setIconCardColor(this.iconCardColor);
        setSubtitleCardColor(this.subtitleCardColor);
        setTopSubtitleCardColor(this.topSubtitleCardColor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        SomaCardSuitabilitySkeletonBinding somaCardSuitabilitySkeletonBinding = this.skeletonBinding;
        if (somaCardSuitabilitySkeletonBinding != null) {
            ShimmerFrameLayout shimmerFrameLayout = somaCardSuitabilitySkeletonBinding.IsEnabledMessage;
        }
        setBackground(ContextExtensionKt.FlutterError(this.styledContext, R.attr.IsEnabledMessage));
        SomaCardSuitabilitySkeletonBinding somaCardSuitabilitySkeletonBinding2 = this.skeletonBinding;
        if (somaCardSuitabilitySkeletonBinding2 != null) {
            ConstraintLayout constraintLayout = somaCardSuitabilitySkeletonBinding2.IsEnabledMessageCompanion;
        }
        setBackground(ContextExtensionKt.FlutterError(this.styledContext, R.attr.IsEnabledMessage));
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        FrameLayout frameLayout;
        SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
        if (somaCardSuitabilityBinding != null && (frameLayout = somaCardSuitabilityBinding.ColorUtilsCompanion) != null) {
            frameLayout.removeAllViews();
        }
        super.removeAllViews();
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessageCompanion() {
        super.IsEnabledMessageCompanion();
        Integer numValueOf = Integer.valueOf(this.imageResource);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setImageResource(numValueOf.intValue());
        }
        View view = this.contentView;
        if (view != null) {
            setContentView(view);
        }
        Bitmap bitmap = this.imageBitmap;
        if (bitmap != null) {
            setImageBitmap(bitmap);
        }
        Drawable drawable = this.imageDrawable;
        if (drawable != null) {
            setImageDrawable(drawable);
        }
        String str = this.bottomSubtitle;
        if (str != null) {
            setBottomSubtitle(str);
        }
        setBottomValue(this.bottomValue);
        String str2 = this.topSubtitle;
        if (str2 != null) {
            setTopSubtitle(str2);
        }
        String str3 = this.topValue;
        if (str3 != null) {
            setTopValue(str3);
        }
        String str4 = this.linkText;
        if (str4 != null) {
            setLinkText(str4);
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        Group group;
        Group group2;
        super.ColorUtils();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                SomaCardSuitabilityBinding somaCardSuitabilityBinding = this.normalBinding;
                if (somaCardSuitabilityBinding == null || (group2 = somaCardSuitabilityBinding.IsEnabledMessageCompanion) == null) {
                    return;
                }
                ViewExtentionKt.FlutterError(group2);
                return;
            }
            if (i == 4) {
                this.skeletonBinding = SomaCardSuitabilitySkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(this.styledContext));
                IsEnabledMessage();
                return;
            } else {
                Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                return;
            }
        }
        SomaCardSuitabilityBinding somaCardSuitabilityBinding2 = this.normalBinding;
        if (somaCardSuitabilityBinding2 != null && (group = somaCardSuitabilityBinding2.IsEnabledMessageCompanion) != null) {
            ViewExtentionKt.ColorUtilsCompanion(group);
        }
        SomaCardSuitabilityBinding somaCardSuitabilityBinding3 = this.normalBinding;
        ImageView imageView = somaCardSuitabilityBinding3 != null ? somaCardSuitabilityBinding3.ToggleMessage : null;
        Drawable drawable = this.errorIcon;
        if (imageView != null) {
            if (drawable != null) {
                ViewExtentionKt.FlutterError(imageView);
                imageView.setImageDrawable(drawable);
            } else {
                ViewExtentionKt.IsEnabledMessageCompanion(imageView);
            }
        }
    }

    /* JADX INFO: renamed from: com.xpinc.soma.cards.SomaCardSuitability$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardSuitability$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/xpinc/soma/cards/SomaCardSuitability;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<SomaCardSuitability> {
        private Companion() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SomaCardSuitability createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "");
            return new SomaCardSuitability(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SomaCardSuitability[] newArray(int i) {
            return new SomaCardSuitability[i];
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
    }

    public final String getTopValue() {
        return this.topValue;
    }

    public final String getTopSubtitle() {
        return this.topSubtitle;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final Drawable getLinkIcon() {
        return this.linkIcon;
    }

    public final int getImageResource() {
        return this.imageResource;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final Bitmap getImageBitmap() {
        return this.imageBitmap;
    }

    public final Drawable getErrorIcon() {
        return this.errorIcon;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final String getBottomValue() {
        return this.bottomValue;
    }

    public final String getBottomSubtitle() {
        return this.bottomSubtitle;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSuitability(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSuitability(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 3;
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
    public SomaCardSuitability(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
