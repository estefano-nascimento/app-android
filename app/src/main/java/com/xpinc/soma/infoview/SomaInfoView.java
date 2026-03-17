package com.xpinc.soma.infoview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xpinc.soma.infoview.SomaInfoView;
import com.xpinc.soma.infoview.databinding.ViewSomaInfoviewBinding;
import com.xpinc.soma.infoview.databinding.ViewSomaInfoviewSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "This component will be removed on Soma V3", replaceWith = @ReplaceWith(expression = "Please use Dialog instead", imports = {}))
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001`B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0016\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\u0002\b\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0019J)\u0010\u0018\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0018\u0010\u001cR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010#R\u0018\u0010\u0018\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010%R \u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020,8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00104\u001a\u0002032\u0006\u0010-\u001a\u0002038\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R*\u0010:\u001a\u0002032\u0006\u0010-\u001a\u0002038\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00109R*\u0010=\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010 \u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010B\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010 \u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR*\u0010E\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010 \u001a\u0004\bF\u0010?\"\u0004\bG\u0010AR*\u0010H\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010 \u001a\u0004\bI\u0010?\"\u0004\bJ\u0010AR.\u0010L\u001a\u0004\u0018\u00010K2\b\u0010-\u001a\u0004\u0018\u00010K8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010R\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010 \u001a\u0004\bS\u0010?\"\u0004\bT\u0010AR.\u0010U\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010/\"\u0004\bX\u00101R*\u0010Z\u001a\u00020Y2\u0006\u0010-\u001a\u00020Y8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0018\u0010)\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b+\u0010MR\u0018\u0010!\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010M"}, d2 = {"Lcom/xpinc/soma/infoview/SomaInfoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "Lkotlin/Function0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnActionListener", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Lcom/xpinc/soma/infoview/SomaInfoViewItem;", "Lkotlin/ExtensionFunctionType;", "FlutterError", "(Lkotlin/jvm/functions/Function1;)V", "ColorUtilsCompanion", "()Lcom/xpinc/soma/infoview/SomaInfoViewItem;", "Lcom/xpinc/soma/infoview/SomaInfoView$InfoViewItemVo;", "", "(Lcom/xpinc/soma/infoview/SomaInfoView$InfoViewItemVo;Lcom/xpinc/soma/infoview/SomaInfoViewItem;Z)V", "ColorUtils", "Landroid/util/AttributeSet;", "IsEnabledMessage", "I", "WakelockPlusApi", "Lcom/xpinc/soma/infoview/databinding/ViewSomaInfoviewSkeletonBinding;", "Lcom/xpinc/soma/infoview/databinding/ViewSomaInfoviewSkeletonBinding;", "Lcom/xpinc/soma/infoview/databinding/ViewSomaInfoviewBinding;", "Lcom/xpinc/soma/infoview/databinding/ViewSomaInfoviewBinding;", "Lkotlin/jvm/functions/Function0;", "Messages_gKt", "", "ToggleMessageCompanion", "Ljava/util/List;", "ToggleMessage", "Landroid/view/View;", "value", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "currentView", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "icon", "getIcon", "()I", "setIcon", "(I)V", "actionIcon", "getActionIcon", "setActionIcon", "iconColor", "getIconColor", "setIconColor", "image", "getImage", "setImage", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "lineSpacingExtra", "getLineSpacingExtra", "setLineSpacingExtra", "contentView", "Landroid/view/View;", "getContentView", "setContentView", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "InfoViewItemVo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaInfoView extends ConstraintLayout implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AttributeSet IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function0<Unit> Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ViewSomaInfoviewBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewSomaInfoviewSkeletonBinding ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Drawable WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Drawable ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private List<InfoViewItemVo> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private int actionIcon;
    private View contentView;
    private StateComponent.State currentState;
    private int icon;
    private int iconColor;
    private int image;
    private Drawable imageDrawable;
    private int lineSpacingExtra;
    private String message;
    private String title;

    public /* synthetic */ SomaInfoView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaInfoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = attributeSet;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = i2;
        this.ToggleMessage = new ArrayList();
        this.title = ContextExtensionKt.IsEnabledMessage(context);
        this.message = ContextExtensionKt.IsEnabledMessage(context);
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.IMediaSessionStub);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.IMediaControllerCallbackStubProxy);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.IMediaSessionStubProxy, 0);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.IMediaSession);
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.IMediaSessionDefault);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackDefault, 0);
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompat);
        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatCallbackMessageHandler);
        this.ToggleMessage.add(new InfoViewItemVo(string, string2, drawable, drawable2, drawable3, 0, color, color2, null, dimensionPixelSize, null, PlatformPlugin.DEFAULT_SYSTEM_UI, null));
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessageCompanion();
        ColorUtilsCompanion();
    }

    public final View getCurrentView() {
        View view;
        if (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()] == 1) {
            ViewSomaInfoviewSkeletonBinding viewSomaInfoviewSkeletonBinding = this.ColorUtils;
            view = viewSomaInfoviewSkeletonBinding != null ? viewSomaInfoviewSkeletonBinding.FlutterError : null;
            Intrinsics.checkNotNull(view);
            return view;
        }
        ViewSomaInfoviewBinding viewSomaInfoviewBinding = this.ColorUtilsCompanion;
        view = viewSomaInfoviewBinding != null ? viewSomaInfoviewBinding.IsEnabledMessageCompanion : null;
        Intrinsics.checkNotNull(view);
        return view;
    }

    public final void setTitle(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        Function1 function1 = new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessageCompanion(str, (SomaInfoView.InfoViewItemVo) obj);
            }
        };
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) CollectionsKt.firstOrNull((List) this.ToggleMessage);
        if (infoViewItemVo != null) {
            function1.invoke(infoViewItemVo);
        }
        FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessage(str, (SomaInfoViewItem) obj);
            }
        });
    }

    public final void setMessage(final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.message = str;
        Function1 function1 = new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.ColorUtils(str, (SomaInfoView.InfoViewItemVo) obj);
            }
        };
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) CollectionsKt.firstOrNull((List) this.ToggleMessage);
        if (infoViewItemVo != null) {
            function1.invoke(infoViewItemVo);
        }
        FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.ColorUtils(str, (SomaInfoViewItem) obj);
            }
        });
    }

    public final void setIcon(final int i) {
        this.icon = i;
        final Ref.IntRef intRef = new Ref.IntRef();
        Function1 function1 = new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessageCompanion(i, intRef, (SomaInfoView.InfoViewItemVo) obj);
            }
        };
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) CollectionsKt.firstOrNull((List) this.ToggleMessage);
        if (infoViewItemVo != null) {
            function1.invoke(infoViewItemVo);
        }
        FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessageCompanion(i, intRef, (SomaInfoViewItem) obj);
            }
        });
    }

    public final void setActionIcon(final int i) {
        this.actionIcon = i;
        final Ref.IntRef intRef = new Ref.IntRef();
        Function1 function1 = new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessageCompanion(intRef, (SomaInfoView.InfoViewItemVo) obj);
            }
        };
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) CollectionsKt.firstOrNull((List) this.ToggleMessage);
        if (infoViewItemVo != null) {
            function1.invoke(infoViewItemVo);
        }
        FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessage(i, intRef, (SomaInfoViewItem) obj);
            }
        });
    }

    public final void setIconColor(final int i) {
        this.iconColor = i;
        Function1 function1 = new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessage(i, (SomaInfoView.InfoViewItemVo) obj);
            }
        };
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) CollectionsKt.firstOrNull((List) this.ToggleMessage);
        if (infoViewItemVo != null) {
            function1.invoke(infoViewItemVo);
        }
        FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessage(i, (SomaInfoViewItem) obj);
            }
        });
    }

    public final void setImage(final int i) {
        this.image = i;
        Function1 function1 = new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessage(this.IsEnabledMessage, i, (SomaInfoView.InfoViewItemVo) obj);
            }
        };
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) CollectionsKt.firstOrNull((List) this.ToggleMessage);
        if (infoViewItemVo != null) {
            function1.invoke(infoViewItemVo);
        }
        FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.ColorUtils(i, (SomaInfoViewItem) obj);
            }
        });
    }

    public final void setImageDrawable(final Drawable drawable) {
        this.imageDrawable = drawable;
        Function1 function1 = new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.FlutterError(this.IsEnabledMessage, drawable, (SomaInfoView.InfoViewItemVo) obj);
            }
        };
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) CollectionsKt.firstOrNull((List) this.ToggleMessage);
        if (infoViewItemVo != null) {
            function1.invoke(infoViewItemVo);
        }
        FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.ColorUtils(drawable, (SomaInfoViewItem) obj);
            }
        });
    }

    public final void setLineSpacingExtra(final int i) {
        this.lineSpacingExtra = i;
        Function1 function1 = new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.IsEnabledMessageCompanion(i, (SomaInfoView.InfoViewItemVo) obj);
            }
        };
        InfoViewItemVo infoViewItemVo = (InfoViewItemVo) CollectionsKt.firstOrNull((List) this.ToggleMessage);
        if (infoViewItemVo != null) {
            function1.invoke(infoViewItemVo);
        }
    }

    public final void setContentView(final View view) {
        this.contentView = view;
        FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaInfoView.FlutterError(view, (SomaInfoViewItem) obj);
            }
        });
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        IsEnabledMessageCompanion();
    }

    private void IsEnabledMessageCompanion() {
        View view;
        View view2;
        View view3;
        LinearLayout linearLayout;
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
            case 1:
                removeAllViews();
                ViewSomaInfoviewSkeletonBinding viewSomaInfoviewSkeletonBindingIsEnabledMessageCompanion = ViewSomaInfoviewSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(getContext()), this);
                this.ColorUtils = viewSomaInfoviewSkeletonBindingIsEnabledMessageCompanion;
                ShimmerFrameLayout shimmerFrameLayout = viewSomaInfoviewSkeletonBindingIsEnabledMessageCompanion.ColorUtilsCompanion;
                if (shimmerFrameLayout != null) {
                    shimmerFrameLayout.showShimmer(true);
                }
                ViewSomaInfoviewSkeletonBinding viewSomaInfoviewSkeletonBinding = this.ColorUtils;
                if (viewSomaInfoviewSkeletonBinding != null && (linearLayout = viewSomaInfoviewSkeletonBinding.IsEnabledMessage) != null) {
                    linearLayout.setBackground(this.ToggleMessageCompanion);
                }
                ViewSomaInfoviewSkeletonBinding viewSomaInfoviewSkeletonBinding2 = this.ColorUtils;
                if (viewSomaInfoviewSkeletonBinding2 != null && (view3 = viewSomaInfoviewSkeletonBinding2.IsEnabledMessageCompanion) != null) {
                    view3.setBackground(this.WakelockPlusApi);
                }
                ViewSomaInfoviewSkeletonBinding viewSomaInfoviewSkeletonBinding3 = this.ColorUtils;
                if (viewSomaInfoviewSkeletonBinding3 != null && (view2 = viewSomaInfoviewSkeletonBinding3.WakelockPlusApiCompanion) != null) {
                    view2.setBackground(this.WakelockPlusApi);
                }
                ViewSomaInfoviewSkeletonBinding viewSomaInfoviewSkeletonBinding4 = this.ColorUtils;
                if (viewSomaInfoviewSkeletonBinding4 == null || (view = viewSomaInfoviewSkeletonBinding4.ToggleMessage) == null) {
                    return;
                }
                view.setBackground(this.WakelockPlusApi);
                return;
            case 2:
                removeAllViews();
                ViewSomaInfoviewBinding viewSomaInfoviewBindingColorUtils = ViewSomaInfoviewBinding.ColorUtils(LayoutInflater.from(getContext()), this);
                this.ColorUtilsCompanion = viewSomaInfoviewBindingColorUtils;
                LinearLayout linearLayout2 = viewSomaInfoviewBindingColorUtils.ColorUtilsCompanion;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(this.ToggleMessageCompanion);
                }
                ColorUtilsCompanion();
                FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SomaInfoView.ColorUtilsCompanion((SomaInfoViewItem) obj);
                    }
                });
                return;
            case 3:
                FlutterError(new Function1() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SomaInfoView.ColorUtils((SomaInfoViewItem) obj);
                    }
                });
                return;
            case 4:
                throw new NotImplementedError(null, 1, null);
            case 5:
                throw new NotImplementedError(null, 1, null);
            case 6:
                throw new NotImplementedError(null, 1, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void FlutterError(Function1<? super SomaInfoViewItem, Unit> p0) {
        ViewSomaInfoviewBinding viewSomaInfoviewBinding = this.ColorUtilsCompanion;
        LinearLayout linearLayout = viewSomaInfoviewBinding != null ? viewSomaInfoviewBinding.ColorUtilsCompanion : null;
        if (linearLayout == null || linearLayout.getChildCount() <= 0) {
            return;
        }
        View childAt = linearLayout != null ? linearLayout.getChildAt(0) : null;
        Intrinsics.checkNotNull(childAt, "");
        p0.invoke((SomaInfoViewItem) childAt);
    }

    private final void ColorUtilsCompanion() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        ViewSomaInfoviewBinding viewSomaInfoviewBinding = this.ColorUtilsCompanion;
        if (viewSomaInfoviewBinding != null && (linearLayout2 = viewSomaInfoviewBinding.ColorUtilsCompanion) != null) {
            linearLayout2.removeAllViews();
        }
        int i = 0;
        for (Object obj : this.ToggleMessage) {
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            InfoViewItemVo infoViewItemVo = (InfoViewItemVo) obj;
            boolean z = i == 0;
            SomaInfoViewItem somaInfoViewItemFlutterError = FlutterError();
            ColorUtilsCompanion(infoViewItemVo, somaInfoViewItemFlutterError, z);
            ViewSomaInfoviewBinding viewSomaInfoviewBinding2 = this.ColorUtilsCompanion;
            if (viewSomaInfoviewBinding2 != null && (linearLayout = viewSomaInfoviewBinding2.ColorUtilsCompanion) != null) {
                linearLayout.addView(somaInfoViewItemFlutterError);
            }
            i++;
        }
    }

    private final SomaInfoViewItem FlutterError() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaInfoViewItem somaInfoViewItem = new SomaInfoViewItem(context, this.IsEnabledMessage, this.FlutterError, this.IsEnabledMessageCompanion);
        somaInfoViewItem.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        return somaInfoViewItem;
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010 \u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010#\u001a\u00020\t8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u001f\u0010%R\u0016\u0010'\u001a\u00020\t8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b&\u0010%R\u0016\u0010(\u001a\u00020\t8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\"\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\r8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u001e\u001a\u00020\t8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b'\u0010%R\u0018\u0010+\u001a\u0004\u0018\u00010\u00108\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b$\u0010*"}, d2 = {"Lcom/xpinc/soma/infoview/SomaInfoView$InfoViewItemVo;", "", "", "p0", "p1", "Landroid/graphics/drawable/Drawable;", "p2", "p3", "p4", "", "p5", "p6", "p7", "Landroid/text/Spannable;", "p8", "p9", "Landroid/view/View;", "p10", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIILandroid/text/Spannable;ILandroid/view/View;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "WakelockPlusApiCompanioncodec2", "Ljava/lang/String;", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "FlutterError", "Landroid/graphics/drawable/Drawable;", "ColorUtils", "ToggleMessageCompanion", "IsEnabledMessage", "I", "ToggleMessage", "WakelockPlusApi", "Messages_gKt", "Landroid/text/Spannable;", "Landroid/view/View;", "WakelockPlusApiCodec"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InfoViewItemVo {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        int Messages_gKt;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        Drawable FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        Drawable ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        View WakelockPlusApiCodec;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        int ToggleMessageCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        Spannable ToggleMessage;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        int WakelockPlusApi;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        Drawable IsEnabledMessage;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
        String ColorUtilsCompanion;

        private InfoViewItemVo(String str, String str2, Drawable drawable, Drawable drawable2, Drawable drawable3, int i, int i2, int i3, Spannable spannable, int i4, View view) {
            this.ColorUtilsCompanion = str;
            this.IsEnabledMessageCompanion = str2;
            this.ColorUtils = drawable;
            this.FlutterError = drawable2;
            this.IsEnabledMessage = drawable3;
            this.ToggleMessageCompanion = i;
            this.WakelockPlusApi = i2;
            this.Messages_gKt = i3;
            this.ToggleMessage = spannable;
            this.WakelockPlusApiCompanion = i4;
            this.WakelockPlusApiCodec = view;
        }

        public /* synthetic */ InfoViewItemVo(String str, String str2, Drawable drawable, Drawable drawable2, Drawable drawable3, int i, int i2, int i3, Spannable spannable, int i4, View view, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? null : str, (i5 & 2) != 0 ? null : str2, (i5 & 4) != 0 ? null : drawable, (i5 & 8) != 0 ? null : drawable2, (i5 & 16) != 0 ? null : drawable3, (i5 & 32) != 0 ? 0 : i, (i5 & 64) != 0 ? 0 : i2, (i5 & 128) != 0 ? 0 : i3, (i5 & 256) != 0 ? null : spannable, (i5 & 512) == 0 ? i4 : 0, (i5 & 1024) == 0 ? view : null);
        }

        public final String toString() {
            String str = this.ColorUtilsCompanion;
            String str2 = this.IsEnabledMessageCompanion;
            Drawable drawable = this.ColorUtils;
            Drawable drawable2 = this.FlutterError;
            Drawable drawable3 = this.IsEnabledMessage;
            int i = this.ToggleMessageCompanion;
            int i2 = this.WakelockPlusApi;
            int i3 = this.Messages_gKt;
            Spannable spannable = this.ToggleMessage;
            int i4 = this.WakelockPlusApiCompanion;
            View view = this.WakelockPlusApiCodec;
            StringBuilder sb = new StringBuilder("InfoViewItemVo(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(str2);
            sb.append(", ColorUtils=");
            sb.append(drawable);
            sb.append(", FlutterError=");
            sb.append(drawable2);
            sb.append(", IsEnabledMessage=");
            sb.append(drawable3);
            sb.append(", ToggleMessageCompanion=");
            sb.append(i);
            sb.append(", WakelockPlusApi=");
            sb.append(i2);
            sb.append(", Messages_gKt=");
            sb.append(i3);
            sb.append(", ToggleMessage=");
            sb.append((Object) spannable);
            sb.append(", WakelockPlusApiCompanion=");
            sb.append(i4);
            sb.append(", WakelockPlusApiCodec=");
            sb.append(view);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            String str = this.ColorUtilsCompanion;
            int iHashCode = str == null ? 0 : str.hashCode();
            String str2 = this.IsEnabledMessageCompanion;
            int iHashCode2 = str2 == null ? 0 : str2.hashCode();
            Drawable drawable = this.ColorUtils;
            int iHashCode3 = drawable == null ? 0 : drawable.hashCode();
            Drawable drawable2 = this.FlutterError;
            int iHashCode4 = drawable2 == null ? 0 : drawable2.hashCode();
            Drawable drawable3 = this.IsEnabledMessage;
            int iHashCode5 = drawable3 == null ? 0 : drawable3.hashCode();
            int i = this.ToggleMessageCompanion;
            int i2 = this.WakelockPlusApi;
            int i3 = this.Messages_gKt;
            Spannable spannable = this.ToggleMessage;
            int iHashCode6 = spannable == null ? 0 : spannable.hashCode();
            int i4 = this.WakelockPlusApiCompanion;
            View view = this.WakelockPlusApiCodec;
            return (((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + i) * 31) + i2) * 31) + i3) * 31) + iHashCode6) * 31) + i4) * 31) + (view != null ? view.hashCode() : 0);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof InfoViewItemVo)) {
                return false;
            }
            InfoViewItemVo infoViewItemVo = (InfoViewItemVo) p0;
            return Intrinsics.areEqual(this.ColorUtilsCompanion, infoViewItemVo.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, infoViewItemVo.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, infoViewItemVo.ColorUtils) && Intrinsics.areEqual(this.FlutterError, infoViewItemVo.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, infoViewItemVo.IsEnabledMessage) && this.ToggleMessageCompanion == infoViewItemVo.ToggleMessageCompanion && this.WakelockPlusApi == infoViewItemVo.WakelockPlusApi && this.Messages_gKt == infoViewItemVo.Messages_gKt && Intrinsics.areEqual(this.ToggleMessage, infoViewItemVo.ToggleMessage) && this.WakelockPlusApiCompanion == infoViewItemVo.WakelockPlusApiCompanion && Intrinsics.areEqual(this.WakelockPlusApiCodec, infoViewItemVo.WakelockPlusApiCodec);
        }

        public InfoViewItemVo() {
            this(null, null, null, null, null, 0, 0, 0, null, 0, null, 2047, null);
        }
    }

    public static /* synthetic */ Unit ColorUtils(SomaInfoViewItem somaInfoViewItem) {
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        SomaTextView somaTextView = somaInfoViewItem.ColorUtils.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(Drawable drawable, SomaInfoViewItem somaInfoViewItem) {
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        somaInfoViewItem.setImageDrawable(drawable);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(int i, Ref.IntRef intRef, SomaInfoViewItem somaInfoViewItem) {
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        somaInfoViewItem.setIcon(ContextCompat.getDrawable(somaInfoViewItem.getContext(), i));
        somaInfoViewItem.ColorUtils(intRef.element);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Ref.IntRef intRef, InfoViewItemVo infoViewItemVo) {
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        intRef.element = infoViewItemVo.Messages_gKt;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(SomaInfoView somaInfoView, Drawable drawable, InfoViewItemVo infoViewItemVo) {
        Intrinsics.checkNotNullParameter(somaInfoView, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        somaInfoView.setImageDrawable(drawable);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaInfoViewItem somaInfoViewItem) {
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        SomaTextView somaTextView = somaInfoViewItem.ColorUtils.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        ViewExtentionKt.FlutterError(somaTextView);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(int i, SomaInfoViewItem somaInfoViewItem) {
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        somaInfoViewItem.setImage(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(int i, InfoViewItemVo infoViewItemVo) {
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        infoViewItemVo.WakelockPlusApi = i;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str, SomaInfoViewItem somaInfoViewItem) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        somaInfoViewItem.setTitle(str);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(SomaInfoView somaInfoView) {
        Intrinsics.checkNotNullParameter(somaInfoView, "");
        Function0<Unit> function0 = somaInfoView.Messages_gKt;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, InfoViewItemVo infoViewItemVo) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        infoViewItemVo.ColorUtilsCompanion = str;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(int i, SomaInfoViewItem somaInfoViewItem) {
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        somaInfoViewItem.ColorUtils(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(View view, SomaInfoViewItem somaInfoViewItem) {
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        somaInfoViewItem.setContentView(view);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(int i, Ref.IntRef intRef, SomaInfoViewItem somaInfoViewItem) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        somaInfoViewItem.setActionIcon(ContextCompat.getDrawable(somaInfoViewItem.getContext(), i));
        int i2 = intRef.element;
        if (i2 != 0 && (drawable = somaInfoViewItem.ColorUtils.FlutterError.getDrawable()) != null) {
            somaInfoViewItem.ColorUtils.FlutterError.setImageDrawable(DrawableCompat.WakelockPlusApi(drawable.mutate()));
            DrawableCompat.ColorUtils(somaInfoViewItem.ColorUtils.FlutterError.getDrawable(), i2);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(int i, InfoViewItemVo infoViewItemVo) {
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        infoViewItemVo.WakelockPlusApiCompanion = i;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaInfoView somaInfoView, int i, InfoViewItemVo infoViewItemVo) {
        Intrinsics.checkNotNullParameter(somaInfoView, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        somaInfoView.setImage(i);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(int i, Ref.IntRef intRef, InfoViewItemVo infoViewItemVo) {
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        infoViewItemVo.ToggleMessageCompanion = i;
        intRef.element = infoViewItemVo.WakelockPlusApi;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(String str, SomaInfoViewItem somaInfoViewItem) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaInfoViewItem, "");
        somaInfoViewItem.setMessage(str);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(String str, InfoViewItemVo infoViewItemVo) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(infoViewItemVo, "");
        infoViewItemVo.IsEnabledMessageCompanion = str;
        return Unit.INSTANCE;
    }

    private final void ColorUtilsCompanion(InfoViewItemVo p0, SomaInfoViewItem p1, boolean p2) {
        if (p0 != null) {
            p1.setTitle(p0.ColorUtilsCompanion);
            p1.setMessage(p0.IsEnabledMessageCompanion);
            Spannable spannable = p0.ToggleMessage;
            if (spannable != null) {
                p1.setSpannableMessage(spannable);
            }
            p1.setLineSpacingExtra(p0.WakelockPlusApiCompanion);
            p1.setIcon(p0.FlutterError);
            p1.setIconRs(p0.ToggleMessageCompanion);
            p1.setImageDrawable(p0.IsEnabledMessage);
            p1.ColorUtils(p0.WakelockPlusApi);
            if (p2) {
                p1.IsEnabledMessageCompanion(p0.ColorUtils, p0.Messages_gKt, new Function0() { // from class: com.xpinc.soma.infoview.SomaInfoView$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SomaInfoView.FlutterError(this.FlutterError);
                    }
                });
            } else {
                ImageView imageView = p1.ColorUtils.FlutterError;
                Intrinsics.checkNotNullExpressionValue(imageView, "");
                ViewExtentionKt.IsEnabledMessageCompanion(imageView);
            }
            p1.setContentView(p0.WakelockPlusApiCodec);
        }
    }

    public final void setOnActionListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "");
        this.Messages_gKt = listener;
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getLineSpacingExtra() {
        return this.lineSpacingExtra;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final int getImage() {
        return this.image;
    }

    public final int getIconColor() {
        return this.iconColor;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final int getActionIcon() {
        return this.actionIcon;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInfoView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInfoView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
