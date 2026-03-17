package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.analytics.SomaAnalyticsAction;
import com.xpinc.soma.analytics.SomaAnalyticsManager;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J)\u0010\u001f\u001a\u00020\u000e2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b\u000f\u0010$R\u001a\u0010\b\u001a\u00020\u00078\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\t\u001a\u00020\u00078\u0005X\u0085\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b(\u0010'R\u001a\u0010\n\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b)\u0010'R\u001a\u0010\u000b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b*\u0010'R\u0014\u0010,\u001a\u00020+8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u00107\u001a\u0002052\u0006\u00106\u001a\u0002058\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR.\u0010D\u001a\u0004\u0018\u00010\u001b2\b\u00106\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010J\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010%\u001a\u0004\bK\u0010'\"\u0004\bL\u0010MR.\u0010N\u001a\u0004\u0018\u00010\u001b2\b\u00106\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010E\u001a\u0004\bO\u0010G\"\u0004\bP\u0010IR*\u0010Q\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010%\u001a\u0004\bR\u0010'\"\u0004\bS\u0010MR$\u0010T\u001a\u0004\u0018\u00010\u001b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010E\u001a\u0004\bU\u0010G\"\u0004\bV\u0010IR.\u00106\u001a\u0004\u0018\u00010\u001b2\b\u00106\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010E\u001a\u0004\bW\u0010G\"\u0004\bX\u0010IR*\u0010Y\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010%\u001a\u0004\bZ\u0010'\"\u0004\b[\u0010MR.\u0010\\\u001a\u0004\u0018\u00010\u001b2\b\u00106\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010E\u001a\u0004\b]\u0010G\"\u0004\b^\u0010IR*\u0010_\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010%\u001a\u0004\b`\u0010'\"\u0004\ba\u0010MR.\u0010c\u001a\u0004\u0018\u00010b2\b\u00106\u001a\u0004\u0018\u00010b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010i\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010%\u001a\u0004\bj\u0010'\"\u0004\bk\u0010MR*\u0010l\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010%\u001a\u0004\bm\u0010'\"\u0004\bn\u0010MR.\u0010o\u001a\u0004\u0018\u00010\u001b2\b\u00106\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010E\u001a\u0004\bp\u0010G\"\u0004\bq\u0010I"}, d2 = {"Lcom/xpinc/soma/cards/SomaCard;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "normalLayoutRes", "skeletonLayoutRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IIII)V", "", "ColorUtils", "()V", "IsEnabledMessage", "FlutterError", "p0", "(Landroid/util/AttributeSet;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "", "message", "Lkotlin/Function0;", "refreshAction", "setError", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/xpinc/soma/typography/SomaTextView;", "", "p1", "(Lcom/xpinc/soma/typography/SomaTextView;Ljava/lang/CharSequence;)V", "I", "getDefStyleAttr", "()I", "getDefStyleRes", "getNormalLayoutRes", "getSkeletonLayoutRes", "Landroid/view/ContextThemeWrapper;", "styledContext", "Landroid/view/ContextThemeWrapper;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "analyticsEnabled", "Z", "getAnalyticsEnabled", "()Z", "setAnalyticsEnabled", "(Z)V", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleResource", "getTitleResource", "setTitleResource", "(I)V", "subtitle", "getSubtitle", "setSubtitle", "subtitleResource", "getSubtitleResource", "setSubtitleResource", "prefix", "getPrefix", "setPrefix", "getValue", "setValue", "valueResource", "getValueResource", "setValueResource", "subvalue", "getSubvalue", "setSubvalue", "subvalueResource", "getSubvalueResource", "setSubvalueResource", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "iconResource", "getIconResource", "setIconResource", "iconColor", "getIconColor", "setIconColor", "errorMessage", "getErrorMessage", "setErrorMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaCard extends CardView implements StateComponent {
    private boolean analyticsEnabled;
    private StateComponent.State currentState;
    private View currentView;
    private final int defStyleAttr;
    private final int defStyleRes;
    private String errorMessage;
    private Drawable icon;
    private int iconColor;
    private int iconResource;
    private final int normalLayoutRes;
    private String prefix;
    private final int skeletonLayoutRes;
    private final ContextThemeWrapper styledContext;
    private String subtitle;
    private int subtitleResource;
    private String subvalue;
    private int subvalueResource;
    private String title;
    private int titleResource;
    private String value;
    private int valueResource;

    public void FlutterError() {
    }

    public void IsEnabledMessage() {
    }

    public /* synthetic */ SomaCard(Context context, AttributeSet attributeSet, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i5 & 2) != 0 ? null : attributeSet, (i5 & 4) != 0 ? R.attr.WakelockPlusApiCompanion : i, (i5 & 8) != 0 ? 0 : i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCard(Context context, AttributeSet attributeSet, int i, int i2, int i3, int i4) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.defStyleAttr = i;
        this.defStyleRes = i2;
        this.normalLayoutRes = i3;
        this.skeletonLayoutRes = i4;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
        this.styledContext = contextThemeWrapper;
        ContextThemeWrapper contextThemeWrapper2 = contextThemeWrapper;
        SomaCard somaCard = this;
        View viewInflate = LayoutInflater.from(contextThemeWrapper2).inflate(i3, somaCard);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        this.currentView = viewInflate;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.currentView = LayoutInflater.from(contextThemeWrapper2).inflate(i3, somaCard);
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        FlutterError(attributeSet);
        this.analyticsEnabled = true;
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtils();
    }

    public void ColorUtils() {
        View viewFindViewById;
        View viewFindViewById2;
        Drawable drawable;
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                removeAllViews();
                this.currentView = LayoutInflater.from(this.styledContext).inflate(this.normalLayoutRes, this);
                IsEnabledMessageCompanion();
                if (this.subtitle != null && (viewFindViewById2 = this.currentView.findViewById(R.id.MediaSessionCompatResultReceiverWrapper1)) != null) {
                    viewFindViewById2.setVisibility(0);
                }
                if (this.value != null && (viewFindViewById = this.currentView.findViewById(R.id.ResultReceiverMyResultReceiver)) != null) {
                    viewFindViewById.setVisibility(0);
                }
                View viewFindViewById3 = this.currentView.findViewById(R.id.PlaybackStateCompat);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(0);
                }
                View viewFindViewById4 = this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase2);
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setVisibility(8);
                }
                View viewFindViewById5 = this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase4);
                if (viewFindViewById5 != null) {
                    viewFindViewById5.setVisibility(8);
                }
                if (this.currentState == StateComponent.State.IsEnabledMessageCompanion) {
                    ColorUtilsCompanion();
                }
            } else if (i == 4) {
                removeAllViews();
                this.currentView = LayoutInflater.from(this.styledContext).inflate(this.normalLayoutRes, this);
                setTitle(this.title);
                setIconResource(this.iconResource);
                View viewFindViewById6 = this.currentView.findViewById(R.id.MediaSessionCompatResultReceiverWrapper1);
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setVisibility(4);
                }
                View viewFindViewById7 = this.currentView.findViewById(R.id.ResultReceiverMyResultReceiver);
                if (viewFindViewById7 != null) {
                    viewFindViewById7.setVisibility(4);
                }
                View viewFindViewById8 = this.currentView.findViewById(R.id.PlaybackStateCompat);
                if (viewFindViewById8 != null) {
                    viewFindViewById8.setVisibility(4);
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2);
                if (appCompatImageView != null && (drawable = appCompatImageView.getDrawable()) != null) {
                    DrawableCompat.ColorUtils(drawable, ContextCompat.getColor(this.styledContext, R.color.IsEnabledMessage));
                }
                View viewFindViewById9 = this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase2);
                if (viewFindViewById9 != null) {
                    viewFindViewById9.setVisibility(0);
                }
                View viewFindViewById10 = this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase4);
                if (viewFindViewById10 != null) {
                    viewFindViewById10.setVisibility(0);
                }
                SomaTextView somaTextView = (SomaTextView) this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase4);
                if (somaTextView != null) {
                    somaTextView.setText(this.errorMessage);
                }
            } else {
                Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            }
        } else if (this.skeletonLayoutRes > 0) {
            removeAllViews();
            this.currentView = LayoutInflater.from(this.styledContext).inflate(this.skeletonLayoutRes, this);
        }
        if (WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()] == 1) {
            IsEnabledMessage();
        } else {
            FlutterError();
        }
    }

    public void FlutterError(AttributeSet p0) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, this.defStyleAttr, this.defStyleRes);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcherOwner));
        setSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcherApi34ImplcreateOnBackAnimationCallback1));
        this.prefix = typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcherApi33Impl);
        setValue(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcherKtaddCallbackcallback1));
        setSubvalue(typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcherKt));
        setIconResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.OnBackPressedDispatcher2, 0));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.OnBackPressedDispatcher3);
        if (string == null) {
            string = getResources().getString(R.string.ToggleMessage);
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        setErrorMessage(string);
        StateComponent.State.Companion companion = StateComponent.State.INSTANCE;
        setCurrentState(StateComponent.State.Companion.ColorUtils(typedArrayObtainStyledAttributes.getInt(R.styleable.OnBackPressedDispatcheraddCancellableCallback1, StateComponent.State.ColorUtilsCompanion.ColorUtilsCompanion)));
        this.analyticsEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.OnBackPressedDispatcher, true);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundColor(ContextCompat.getColor(this.styledContext, android.R.color.transparent));
        setClickable(true);
        setFocusable(true);
    }

    @Override // android.view.View
    public void setOnClickListener(final View.OnClickListener onClickListener) {
        super.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCard$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCard.IsEnabledMessage(this.IsEnabledMessageCompanion, onClickListener, view);
            }
        });
    }

    public void IsEnabledMessageCompanion() {
        String str = this.title;
        if (str != null) {
            setTitle(str);
        }
        int i = this.titleResource;
        if ((i != 0 ? this : null) != null) {
            setTitleResource(i);
        }
        String str2 = this.subtitle;
        if (str2 != null) {
            setSubtitle(str2);
        }
        int i2 = this.subtitleResource;
        if ((i2 != 0 ? this : null) != null) {
            setSubtitleResource(i2);
        }
        String str3 = this.value;
        if (str3 != null) {
            setValue(str3);
        }
        int i3 = this.valueResource;
        if ((i3 != 0 ? this : null) != null) {
            setValueResource(i3);
        }
        String str4 = this.subvalue;
        if (str4 != null) {
            setSubvalue(str4);
        }
        int i4 = this.subvalueResource;
        if ((i4 != 0 ? this : null) != null) {
            setSubvalueResource(i4);
        }
        Drawable drawable = this.icon;
        if (drawable != null) {
            setIcon(drawable);
        }
        int i5 = this.iconResource;
        if ((i5 != 0 ? this : null) != null) {
            setIconResource(i5);
        }
        int i6 = this.iconColor;
        if ((i6 != 0 ? this : null) != null) {
            setIconColor(i6);
        }
        String str5 = this.errorMessage;
        if (str5 != null) {
            setErrorMessage(str5);
        }
        String str6 = this.prefix;
        if (str6 != null) {
            this.prefix = str6;
        }
    }

    public final void setTitle(String str) {
        this.title = str;
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            View viewFindViewById = this.currentView.findViewById(R.id.ResultReceiver);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                return;
            }
            return;
        }
        SomaTextView somaTextView = (SomaTextView) this.currentView.findViewById(R.id.ResultReceiver);
        if (somaTextView != null) {
            somaTextView.setText(str2);
        }
        SomaTextView somaTextView2 = (SomaTextView) this.currentView.findViewById(R.id.ResultReceiver);
        if (somaTextView2 != null) {
            somaTextView2.setVisibility(0);
        }
    }

    public final void setTitleResource(int i) {
        this.titleResource = i;
        SomaTextView somaTextView = (SomaTextView) this.currentView.findViewById(R.id.ResultReceiver);
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
        ColorUtils((SomaTextView) this.currentView.findViewById(R.id.MediaSessionCompatResultReceiverWrapper1), str);
    }

    public final void setSubtitleResource(int i) {
        this.subtitleResource = i;
        ColorUtils((SomaTextView) this.currentView.findViewById(R.id.MediaSessionCompatResultReceiverWrapper1), getContext().getString(i));
    }

    public final void setValue(String str) {
        this.value = str;
        ColorUtils((SomaTextView) this.currentView.findViewById(R.id.ResultReceiverMyResultReceiver), str);
        if (this.currentState == StateComponent.State.IsEnabledMessageCompanion) {
            ColorUtilsCompanion();
        }
    }

    public final void setValueResource(int i) {
        this.valueResource = i;
        ColorUtils((SomaTextView) this.currentView.findViewById(R.id.ResultReceiverMyResultReceiver), getContext().getString(i));
        if (this.currentState == StateComponent.State.IsEnabledMessageCompanion) {
            ColorUtilsCompanion();
        }
    }

    public void ColorUtilsCompanion() {
        SomaHideableTextView somaHideableTextView = (SomaHideableTextView) this.currentView.findViewById(R.id.ResultReceiverMyResultReceiver);
        if (somaHideableTextView != null) {
            String string = this.prefix;
            if (string == null) {
                string = getResources().getString(R.string.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(string, "");
            }
            somaHideableTextView.setPrefix(string);
        }
        if (somaHideableTextView != null) {
            somaHideableTextView.setHide(true);
        }
    }

    public final void setSubvalue(String str) {
        this.subvalue = str;
        SomaTextView somaTextView = (SomaTextView) this.currentView.findViewById(R.id.PlaybackStateCompat);
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setSubvalueResource(int i) {
        this.subvalueResource = i;
        SomaTextView somaTextView = (SomaTextView) this.currentView.findViewById(R.id.PlaybackStateCompat);
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setIcon(Drawable drawable) {
        this.icon = this.icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2);
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    public final void setIconResource(int i) {
        this.iconResource = i;
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2);
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(i);
        }
    }

    public final void setIconColor(int i) {
        Drawable drawable;
        this.iconColor = i;
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2);
        if (appCompatImageView == null || (drawable = appCompatImageView.getDrawable()) == null) {
            return;
        }
        DrawableCompat.ColorUtils(drawable, i);
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
        SomaTextView somaTextView = (SomaTextView) this.currentView.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase4);
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public static /* synthetic */ void setError$default(SomaCard somaCard, String str, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setError");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        somaCard.setError(str, function0);
    }

    public final void setError(String message, final Function0<Unit> refreshAction) {
        if (message != null) {
            setErrorMessage(message);
        }
        View viewFindViewById = findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase2);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCard$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SomaCard.ColorUtils(refreshAction, view);
                }
            });
        }
    }

    public void ColorUtils(SomaTextView p0, CharSequence p1) {
        if (p0 != null) {
            if (p1 == null || p1.length() == 0) {
                ViewExtentionKt.IsEnabledMessageCompanion(p0);
            } else {
                p0.setText(p1);
                ViewExtentionKt.FlutterError(p0);
            }
        }
    }

    public static /* synthetic */ void IsEnabledMessage(SomaCard somaCard, View.OnClickListener onClickListener, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCard, "");
            if (somaCard.analyticsEnabled) {
                SomaAnalyticsManager.Companion companion = SomaAnalyticsManager.INSTANCE;
                Context context = somaCard.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                SomaAnalyticsAction somaAnalyticsAction = SomaAnalyticsAction.IsEnabledMessageCompanion;
                SomaTextView somaTextView = (SomaTextView) somaCard.currentView.findViewById(R.id.ResultReceiver);
                SomaAnalyticsManager.Companion.FlutterError(context, "card", TtmlNode.RUBY_BASE, somaAnalyticsAction, String.valueOf(somaTextView != null ? somaTextView.getText() : null));
            }
            if (onClickListener != null) {
                onClickListener.onClick(somaCard);
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
                function0.invoke();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public final void setPrefix(String str) {
        this.prefix = str;
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final void setAnalyticsEnabled(boolean z) {
        this.analyticsEnabled = z;
    }

    public final int getValueResource() {
        return this.valueResource;
    }

    public final String getValue() {
        return this.value;
    }

    public final int getTitleResource() {
        return this.titleResource;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getSubvalueResource() {
        return this.subvalueResource;
    }

    public final String getSubvalue() {
        return this.subvalue;
    }

    public final int getSubtitleResource() {
        return this.subtitleResource;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getSkeletonLayoutRes() {
        return this.skeletonLayoutRes;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final int getNormalLayoutRes() {
        return this.normalLayoutRes;
    }

    public final int getIconResource() {
        return this.iconResource;
    }

    public final int getIconColor() {
        return this.iconColor;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    protected final int getDefStyleRes() {
        return this.defStyleRes;
    }

    protected final int getDefStyleAttr() {
        return this.defStyleAttr;
    }

    public final View getCurrentView() {
        return this.currentView;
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
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final boolean getAnalyticsEnabled() {
        return this.analyticsEnabled;
    }
}
