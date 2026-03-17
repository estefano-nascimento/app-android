package com.xpinc.soma.cells.listnotification;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.cells.databinding.ViewSomaListNotificationBinding;
import com.xpinc.soma.cells.databinding.ViewSomaListNotificationSkeletonBinding;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u00020\u00012\u00020\u0002:\u0001aB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010 \u001a\u00020\u001f8\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010(\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010/\u001a\u00020.2\u0006\u0010'\u001a\u00020.8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R.\u00106\u001a\u0004\u0018\u0001052\b\u0010'\u001a\u0004\u0018\u0001058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R.\u0010<\u001a\u0004\u0018\u0001052\b\u0010'\u001a\u0004\u0018\u0001058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u00107\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R.\u0010?\u001a\u0004\u0018\u0001052\b\u0010'\u001a\u0004\u0018\u0001058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u00107\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R.\u0010C\u001a\u0004\u0018\u00010B2\b\u0010'\u001a\u0004\u0018\u00010B8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR.\u0010I\u001a\u0004\u0018\u0001052\b\u0010'\u001a\u0004\u0018\u0001058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u00107\u001a\u0004\bJ\u00109\"\u0004\bK\u0010;R*\u0010L\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010R\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010M\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR*\u0010U\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010M\u001a\u0004\bV\u0010O\"\u0004\bW\u0010QR*\u0010X\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010M\u001a\u0004\bY\u0010O\"\u0004\bZ\u0010QR\u0016\u0010[\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010MR\u0016\u0010\\\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\\\u0010MR\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b[\u0010MR\u0016\u0010^\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b]\u0010MR\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010MR\u0016\u0010]\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b_\u0010MR\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b`\u0010M"}, d2 = {"Lcom/xpinc/soma/cells/listnotification/ListNotification;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cells/databinding/ViewSomaListNotificationBinding;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cells/databinding/ViewSomaListNotificationBinding;", "ColorUtils", "Lcom/xpinc/soma/cells/databinding/ViewSomaListNotificationSkeletonBinding;", "ToggleMessageCompanion", "Lcom/xpinc/soma/cells/databinding/ViewSomaListNotificationSkeletonBinding;", "ColorUtilsCompanion", "Lkotlin/Function0;", "", "onComponentClick", "Lkotlin/jvm/functions/Function0;", "getOnComponentClick", "()Lkotlin/jvm/functions/Function0;", "setOnComponentClick", "(Lkotlin/jvm/functions/Function0;)V", "onLinkTextClick", "getOnLinkTextClick", "setOnLinkTextClick", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Lcom/xpinc/soma/cells/listnotification/ListNotification$ItemState;", "itemState", "Lcom/xpinc/soma/cells/listnotification/ListNotification$ItemState;", "getItemState", "()Lcom/xpinc/soma/cells/listnotification/ListNotification$ItemState;", "setItemState", "(Lcom/xpinc/soma/cells/listnotification/ListNotification$ItemState;)V", "", "notificationTitle", "Ljava/lang/String;", "getNotificationTitle", "()Ljava/lang/String;", "setNotificationTitle", "(Ljava/lang/String;)V", "notificationSubtitle", "getNotificationSubtitle", "setNotificationSubtitle", "notificationTime", "getNotificationTime", "setNotificationTime", "Landroid/graphics/drawable/Drawable;", "notificationIcon", "Landroid/graphics/drawable/Drawable;", "getNotificationIcon", "()Landroid/graphics/drawable/Drawable;", "setNotificationIcon", "(Landroid/graphics/drawable/Drawable;)V", "linkText", "getLinkText", "setLinkText", "notificationIconColor", "I", "getNotificationIconColor", "()I", "setNotificationIconColor", "(I)V", "notificationBackgroundColor", "getNotificationBackgroundColor", "setNotificationBackgroundColor", "notificationPrimaryTextColor", "getNotificationPrimaryTextColor", "setNotificationPrimaryTextColor", "notificationSecondaryTextColor", "getNotificationSecondaryTextColor", "setNotificationSecondaryTextColor", "IsEnabledMessage", "FlutterError", "WakelockPlusApiCompanion", "ToggleMessage", "Messages_gKt", "WakelockPlusApi", "ItemState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ListNotification extends ConstraintLayout implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;
    private int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewSomaListNotificationBinding ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private ViewSomaListNotificationSkeletonBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int ToggleMessage;
    private StateComponent.State currentState;
    public View currentView;
    private ItemState itemState;
    private String linkText;
    private int notificationBackgroundColor;
    private Drawable notificationIcon;
    private int notificationIconColor;
    private int notificationPrimaryTextColor;
    private int notificationSecondaryTextColor;
    private String notificationSubtitle;
    private String notificationTime;
    private String notificationTitle;
    private Function0<Unit> onComponentClick;
    private Function0<Unit> onLinkTextClick;

    public /* synthetic */ ListNotification(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.Messages_gKt : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ListNotification(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes;
        ConstraintLayout constraintLayout;
        LinkText linkText;
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.onComponentClick = new Function0() { // from class: com.xpinc.soma.cells.listnotification.ListNotification$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onLinkTextClick = new Function0() { // from class: com.xpinc.soma.cells.listnotification.ListNotification$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.itemState = ItemState.ColorUtilsCompanion;
        this.notificationTitle = ContextExtensionKt.IsEnabledMessage(context);
        this.notificationSubtitle = ContextExtensionKt.IsEnabledMessage(context);
        this.notificationTime = ContextExtensionKt.IsEnabledMessage(context);
        this.linkText = ContextExtensionKt.IsEnabledMessage(context);
        Resources.Theme theme = context.getTheme();
        if (theme == null || (typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatCallback, i, i2)) == null) {
            return;
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatMediaSessionImpl, 0);
        StateComponent.State.Companion companion = StateComponent.State.INSTANCE;
        setCurrentState(StateComponent.State.Companion.ColorUtils(i3));
        setNotificationTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplApi28));
        setNotificationSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplApi29));
        setNotificationTime(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession));
        setLinkText(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplBaseMessageHandler));
        setNotificationIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaSessionCompatMediaSessionImplApi191));
        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi19, ContextCompat.getColor(context, R.color.IsEnabledMessage));
        this.FlutterError = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompat1, ContextCompat.getColor(context, R.color.IsEnabledMessageCompanion));
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi21, ContextCompat.getColor(context, R.color.ColorUtils));
        this.ToggleMessage = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBase, ContextCompat.getColor(context, R.color.ColorUtilsCompanion));
        this.Messages_gKt = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackCallbackHandler, ContextCompat.getColor(context, R.color.FlutterError));
        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi181, ContextCompat.getColor(context, R.color.ColorUtils));
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi22, ContextCompat.getColor(context, R.color.ColorUtilsCompanion));
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatMediaSessionImplApi18, 0);
        ItemState.Companion companion2 = ItemState.INSTANCE;
        setItemState(ItemState.Companion.IsEnabledMessage(i4));
        ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
        if (viewSomaListNotificationBinding != null && (linkText = viewSomaListNotificationBinding.ColorUtilsCompanion) != null) {
            linkText.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cells.listnotification.ListNotification$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ListNotification.IsEnabledMessageCompanion(this.FlutterError, view);
                }
            });
        }
        ViewSomaListNotificationBinding viewSomaListNotificationBinding2 = this.ColorUtils;
        if (viewSomaListNotificationBinding2 != null && (constraintLayout = viewSomaListNotificationBinding2.IsEnabledMessage) != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cells.listnotification.ListNotification$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ListNotification.ColorUtilsCompanion(this.ColorUtils, view);
                }
            });
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final View getCurrentView() {
        View view = this.currentView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        this.ColorUtils = null;
        this.ColorUtilsCompanion = null;
        removeAllViews();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            this.ColorUtilsCompanion = ViewSomaListNotificationSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(getContext()), this);
        } else if (i == 2) {
            this.ColorUtils = ViewSomaListNotificationBinding.ColorUtils(LayoutInflater.from(getContext()), this);
        } else {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        }
        setNotificationTitle(this.notificationTitle);
        setNotificationSubtitle(this.notificationSubtitle);
        setNotificationTime(this.notificationTime);
        setNotificationIcon(this.notificationIcon);
        setNotificationIconColor(this.notificationIconColor);
        setNotificationPrimaryTextColor(this.notificationPrimaryTextColor);
        setNotificationSecondaryTextColor(this.notificationSecondaryTextColor);
        setLinkText(this.linkText);
    }

    public final void setItemState(ItemState itemState) {
        ImageView imageView;
        ImageView imageView2;
        Intrinsics.checkNotNullParameter(itemState, "");
        this.itemState = itemState;
        int i = WhenMappings.$EnumSwitchMapping$1[itemState.ordinal()];
        if (i == 1) {
            setNotificationBackgroundColor(this.Messages_gKt);
            setNotificationPrimaryTextColor(this.WakelockPlusApiCompanion);
            setNotificationSecondaryTextColor(this.ToggleMessageCompanion);
            ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
            if (viewSomaListNotificationBinding == null || (imageView = viewSomaListNotificationBinding.IsEnabledMessageCompanion) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(imageView);
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        setNotificationIconColor(this.IsEnabledMessage);
        setNotificationBackgroundColor(this.FlutterError);
        setNotificationPrimaryTextColor(this.IsEnabledMessageCompanion);
        setNotificationSecondaryTextColor(this.ToggleMessage);
        ViewSomaListNotificationBinding viewSomaListNotificationBinding2 = this.ColorUtils;
        if (viewSomaListNotificationBinding2 == null || (imageView2 = viewSomaListNotificationBinding2.IsEnabledMessageCompanion) == null) {
            return;
        }
        ViewExtentionKt.FlutterError(imageView2);
    }

    public final void setNotificationTitle(String str) {
        SomaTextView somaTextView;
        this.notificationTitle = str;
        ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
        if (viewSomaListNotificationBinding == null || (somaTextView = viewSomaListNotificationBinding.WakelockPlusApi) == null) {
            return;
        }
        somaTextView.setText(str);
    }

    public final void setNotificationSubtitle(String str) {
        SomaTextView somaTextView;
        this.notificationSubtitle = str;
        ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
        if (viewSomaListNotificationBinding == null || (somaTextView = viewSomaListNotificationBinding.FlutterError) == null) {
            return;
        }
        somaTextView.setText(str);
    }

    public final void setNotificationTime(String str) {
        SomaTextView somaTextView;
        this.notificationTime = str;
        ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
        if (viewSomaListNotificationBinding == null || (somaTextView = viewSomaListNotificationBinding.ColorUtils) == null) {
            return;
        }
        somaTextView.setText(str);
    }

    public final void setNotificationIcon(Drawable drawable) {
        ImageView imageView;
        this.notificationIcon = drawable;
        ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
        if (viewSomaListNotificationBinding == null || (imageView = viewSomaListNotificationBinding.IsEnabledMessageCompanion) == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    public final void setLinkText(String str) {
        LinkText linkText;
        LinkText linkText2;
        LinkText linkText3;
        this.linkText = str;
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
            if (viewSomaListNotificationBinding == null || (linkText = viewSomaListNotificationBinding.ColorUtilsCompanion) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(linkText);
            return;
        }
        ViewSomaListNotificationBinding viewSomaListNotificationBinding2 = this.ColorUtils;
        if (viewSomaListNotificationBinding2 != null && (linkText3 = viewSomaListNotificationBinding2.ColorUtilsCompanion) != null) {
            linkText3.setText(str);
        }
        ViewSomaListNotificationBinding viewSomaListNotificationBinding3 = this.ColorUtils;
        if (viewSomaListNotificationBinding3 == null || (linkText2 = viewSomaListNotificationBinding3.ColorUtilsCompanion) == null) {
            return;
        }
        ViewExtentionKt.FlutterError(linkText2);
    }

    public final void setNotificationIconColor(int i) {
        ImageView imageView;
        this.notificationIconColor = i;
        ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
        if (viewSomaListNotificationBinding == null || (imageView = viewSomaListNotificationBinding.IsEnabledMessageCompanion) == null) {
            return;
        }
        imageView.setColorFilter(new PorterDuffColorFilter(this.notificationIconColor, PorterDuff.Mode.SRC_IN));
    }

    public final void setNotificationBackgroundColor(int i) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        this.notificationBackgroundColor = i;
        ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
        if (viewSomaListNotificationBinding != null && (constraintLayout2 = viewSomaListNotificationBinding.IsEnabledMessage) != null) {
            constraintLayout2.setBackgroundColor(i);
        }
        ViewSomaListNotificationSkeletonBinding viewSomaListNotificationSkeletonBinding = this.ColorUtilsCompanion;
        if (viewSomaListNotificationSkeletonBinding == null || (constraintLayout = viewSomaListNotificationSkeletonBinding.WakelockPlusApi) == null) {
            return;
        }
        constraintLayout.setBackgroundColor(i);
    }

    public final void setNotificationPrimaryTextColor(int i) {
        LinkText linkText;
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        this.notificationPrimaryTextColor = i;
        ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
        if (viewSomaListNotificationBinding != null && (somaTextView2 = viewSomaListNotificationBinding.WakelockPlusApi) != null) {
            somaTextView2.setTextColor(i);
        }
        ViewSomaListNotificationBinding viewSomaListNotificationBinding2 = this.ColorUtils;
        if (viewSomaListNotificationBinding2 != null && (somaTextView = viewSomaListNotificationBinding2.ColorUtils) != null) {
            somaTextView.setTextColor(i);
        }
        ViewSomaListNotificationBinding viewSomaListNotificationBinding3 = this.ColorUtils;
        if (viewSomaListNotificationBinding3 == null || (linkText = viewSomaListNotificationBinding3.ColorUtilsCompanion) == null) {
            return;
        }
        linkText.setTextColor(i);
    }

    public final void setNotificationSecondaryTextColor(int i) {
        SomaTextView somaTextView;
        this.notificationSecondaryTextColor = i;
        ViewSomaListNotificationBinding viewSomaListNotificationBinding = this.ColorUtils;
        if (viewSomaListNotificationBinding == null || (somaTextView = viewSomaListNotificationBinding.FlutterError) == null) {
            return;
        }
        somaTextView.setTextColor(i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lcom/xpinc/soma/cells/listnotification/ListNotification$ItemState;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "FlutterError", "I", "IsEnabledMessage", "Companion", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ItemState {
        public static final ItemState ColorUtils;
        public static final ItemState ColorUtilsCompanion;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static final /* synthetic */ ItemState[] IsEnabledMessage;
        private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final int IsEnabledMessage;

        private ItemState(String str, int i, int i2) {
            this.IsEnabledMessage = i2;
        }

        static {
            ItemState itemState = new ItemState(Card.ACTIVE, 0, 0);
            ColorUtilsCompanion = itemState;
            ItemState itemState2 = new ItemState("VIEWED", 1, 1);
            ColorUtils = itemState2;
            ItemState[] itemStateArr = {itemState, itemState2};
            IsEnabledMessage = itemStateArr;
            IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(itemStateArr);
            INSTANCE = new Companion(null);
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/cells/listnotification/ListNotification$ItemState$Companion;", "", "<init>", "()V", "", "p0", "Lcom/xpinc/soma/cells/listnotification/ListNotification$ItemState;", "IsEnabledMessage", "(I)Lcom/xpinc/soma/cells/listnotification/ListNotification$ItemState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static ItemState IsEnabledMessage(int p0) {
                ItemState itemState;
                ItemState[] itemStateArrValues = ItemState.values();
                int length = itemStateArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        itemState = null;
                        break;
                    }
                    itemState = itemStateArrValues[i];
                    if (p0 == itemState.IsEnabledMessage) {
                        break;
                    }
                    i++;
                }
                return itemState == null ? ItemState.ColorUtils : itemState;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static ItemState valueOf(String str) {
            return (ItemState) Enum.valueOf(ItemState.class, str);
        }

        public static ItemState[] values() {
            return (ItemState[]) IsEnabledMessage.clone();
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ListNotification listNotification, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(listNotification, "");
            listNotification.onLinkTextClick.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(ListNotification listNotification, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(listNotification, "");
            listNotification.onComponentClick.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setOnLinkTextClick(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.onLinkTextClick = function0;
    }

    public final void setOnComponentClick(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.onComponentClick = function0;
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final Function0<Unit> getOnLinkTextClick() {
        return this.onLinkTextClick;
    }

    public final Function0<Unit> getOnComponentClick() {
        return this.onComponentClick;
    }

    public final String getNotificationTitle() {
        return this.notificationTitle;
    }

    public final String getNotificationTime() {
        return this.notificationTime;
    }

    public final String getNotificationSubtitle() {
        return this.notificationSubtitle;
    }

    public final int getNotificationSecondaryTextColor() {
        return this.notificationSecondaryTextColor;
    }

    public final int getNotificationPrimaryTextColor() {
        return this.notificationPrimaryTextColor;
    }

    public final int getNotificationIconColor() {
        return this.notificationIconColor;
    }

    public final Drawable getNotificationIcon() {
        return this.notificationIcon;
    }

    public final int getNotificationBackgroundColor() {
        return this.notificationBackgroundColor;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final ItemState getItemState() {
        return this.itemState;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListNotification(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ItemState.values().length];
            try {
                iArr2[ItemState.ColorUtils.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ItemState.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListNotification(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ListNotification(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
