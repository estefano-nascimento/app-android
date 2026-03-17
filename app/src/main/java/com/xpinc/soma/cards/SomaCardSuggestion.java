package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.databinding.SomaCardSuggestionBinding;
import com.xpinc.soma.cards.databinding.SomaCardSuggestionSkeletonBinding;
import com.xpinc.soma.typography.SomaBadgeRisk;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.TextViewExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\rR\u0016\u0010\u000e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R.\u0010%\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010,\u001a\u00020+2\u0006\u0010$\u001a\u00020+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020+2\u0006\u0010$\u001a\u00020+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R*\u00105\u001a\u00020+2\u0006\u0010$\u001a\u00020+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R*\u00108\u001a\u00020+2\u0006\u0010$\u001a\u00020+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010-\u001a\u0004\b9\u0010/\"\u0004\b:\u00101R*\u0010;\u001a\u00020+2\u0006\u0010$\u001a\u00020+8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010-\u001a\u0004\b<\u0010/\"\u0004\b=\u00101R.\u0010?\u001a\u0004\u0018\u00010>2\b\u0010$\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR.\u0010E\u001a\u0004\u0018\u00010>2\b\u0010$\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010@\u001a\u0004\bF\u0010B\"\u0004\bG\u0010DR.\u0010H\u001a\u0004\u0018\u00010>2\b\u0010$\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010@\u001a\u0004\bI\u0010B\"\u0004\bJ\u0010DR.\u0010K\u001a\u0004\u0018\u00010>2\b\u0010$\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010@\u001a\u0004\bL\u0010B\"\u0004\bM\u0010DR(\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b0N8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR(\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000b0N8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010P\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TR(\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000b0N8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010P\u001a\u0004\bY\u0010R\"\u0004\bZ\u0010TR(\u0010[\u001a\b\u0012\u0004\u0012\u00020\u000b0N8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010P\u001a\u0004\b\\\u0010R\"\u0004\b]\u0010TR3\u0010`\u001a\u0013\u0012\t\u0012\u00070 ¢\u0006\u0002\b_\u0012\u0004\u0012\u00020\u000b0^8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010iR$\u0010k\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010i\"\u0004\b!\u0010jR$\u0010m\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bl\u0010i\"\u0004\b\f\u0010jR.\u0010n\u001a\u0004\u0018\u00010>2\b\u0010$\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010@\u001a\u0004\bo\u0010B\"\u0004\bp\u0010DR.\u0010q\u001a\u0004\u0018\u00010>2\b\u0010$\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010@\u001a\u0004\br\u0010B\"\u0004\bs\u0010DR.\u0010t\u001a\u0004\u0018\u00010f2\b\u0010$\u001a\u0004\u0018\u00010f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bt\u0010h\u001a\u0004\bu\u0010v\"\u0004\bw\u0010x"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardSuggestion;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "FlutterError", "IsEnabledMessage", "(Landroid/util/AttributeSet;)V", "WakelockPlusApi", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsCallback", "ICustomTabsCallbackDefault", "_CREATION", "_BOUNDARY", "Lcom/xpinc/soma/cards/databinding/SomaCardSuggestionBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardSuggestionBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardSuggestionSkeletonBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardSuggestionSkeletonBinding;", "", "Lcom/xpinc/soma/cards/SuggestionInfoItemVO;", "ColorUtilsCompanion", "Ljava/util/List;", "", "value", "description", "Ljava/lang/CharSequence;", "getDescription", "()Ljava/lang/CharSequence;", "setDescription", "(Ljava/lang/CharSequence;)V", "", "favoriteEnabled", "Z", "getFavoriteEnabled", "()Z", "setFavoriteEnabled", "(Z)V", "shareEnabled", "getShareEnabled", "setShareEnabled", "favoriteFilled", "getFavoriteFilled", "setFavoriteFilled", "borderEnabled", "getBorderEnabled", "setBorderEnabled", "completedStateEnabled", "getCompletedStateEnabled", "setCompletedStateEnabled", "", "primaryButtonText", "Ljava/lang/String;", "getPrimaryButtonText", "()Ljava/lang/String;", "setPrimaryButtonText", "(Ljava/lang/String;)V", "secondaryButtonText", "getSecondaryButtonText", "setSecondaryButtonText", "somaCardSuggestionPrimaryButtonTextAlternative", "getSomaCardSuggestionPrimaryButtonTextAlternative", "setSomaCardSuggestionPrimaryButtonTextAlternative", "somaCardSuggestionSecondaryButtonTextAlternative", "getSomaCardSuggestionSecondaryButtonTextAlternative", "setSomaCardSuggestionSecondaryButtonTextAlternative", "Lkotlin/Function0;", "favoriteListener", "Lkotlin/jvm/functions/Function0;", "getFavoriteListener", "()Lkotlin/jvm/functions/Function0;", "setFavoriteListener", "(Lkotlin/jvm/functions/Function0;)V", "shareListener", "getShareListener", "setShareListener", "primaryButtonListener", "getPrimaryButtonListener", "setPrimaryButtonListener", "secondaryButtonListener", "getSecondaryButtonListener", "setSecondaryButtonListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "tooltipListener", "Lkotlin/jvm/functions/Function1;", "getTooltipListener", "()Lkotlin/jvm/functions/Function1;", "setTooltipListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessageCompanion", "Landroid/graphics/drawable/Drawable;", "I", "(I)V", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Messages_gKt", "textBadgeRisk", "getTextBadgeRisk", "setTextBadgeRisk", "textRisk", "getTextRisk", "setTextRisk", "iconButtonSecondary", "getIconButtonSecondary", "()Landroid/graphics/drawable/Drawable;", "setIconButtonSecondary", "(Landroid/graphics/drawable/Drawable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardSuggestion extends SomaCard {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SomaCardSuggestionSkeletonBinding IsEnabledMessage;
    public List<SuggestionInfoItemVO> ColorUtilsCompanion;
    private SomaCardSuggestionBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtils;
    private Drawable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int Messages_gKt;
    private boolean borderEnabled;
    private boolean completedStateEnabled;
    private CharSequence description;
    private boolean favoriteEnabled;
    private boolean favoriteFilled;
    private Function0<Unit> favoriteListener;
    private Drawable iconButtonSecondary;
    private Function0<Unit> primaryButtonListener;
    private String primaryButtonText;
    private Function0<Unit> secondaryButtonListener;
    private String secondaryButtonText;
    private boolean shareEnabled;
    private Function0<Unit> shareListener;
    private String somaCardSuggestionPrimaryButtonTextAlternative;
    private String somaCardSuggestionSecondaryButtonTextAlternative;
    private String textBadgeRisk;
    private String textRisk;
    private Function1<? super SuggestionInfoItemVO, Unit> tooltipListener;

    public /* synthetic */ SomaCardSuggestion(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.WakelockPlusApi : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardSuggestion(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.ITrustedWebActivityService, R.layout.ITrustedWebActivityCallbackStub);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = new ArrayList();
        this.favoriteEnabled = true;
        this.borderEnabled = true;
        this.favoriteListener = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.shareListener = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.primaryButtonListener = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.secondaryButtonListener = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.tooltipListener = new Function1() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SomaCardSuggestion.ColorUtilsCompanion((SuggestionInfoItemVO) obj);
            }
        };
        FlutterError(attributeSet);
    }

    public final void setDescription(CharSequence charSequence) {
        this.description = charSequence;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.ToggleMessage(this.IsEnabledMessageCompanion);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setFavoriteEnabled(boolean z) {
        this.favoriteEnabled = z;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setShareEnabled(boolean z) {
        this.shareEnabled = z;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.WakelockPlusApiCompanion(this.FlutterError);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setFavoriteFilled(boolean z) {
        this.favoriteFilled = z;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.IsEnabledMessage(this.ColorUtilsCompanion);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setBorderEnabled(boolean z) {
        this.borderEnabled = z;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.Messages_gKt(this.ColorUtils);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setCompletedStateEnabled(boolean z) {
        this.completedStateEnabled = z;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.FlutterError(this.FlutterError);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setPrimaryButtonText(String str) {
        this.primaryButtonText = str;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.WakelockPlusApi(this.ColorUtilsCompanion);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setSecondaryButtonText(String str) {
        this.secondaryButtonText = str;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.ToggleMessageCompanion(this.FlutterError);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setSomaCardSuggestionPrimaryButtonTextAlternative(String str) {
        this.somaCardSuggestionPrimaryButtonTextAlternative = str;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.ColorUtils(this.IsEnabledMessageCompanion);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setSomaCardSuggestionSecondaryButtonTextAlternative(String str) {
        this.somaCardSuggestionSecondaryButtonTextAlternative = str;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    private final void ColorUtilsCompanion(int i) {
        this.ToggleMessageCompanion = i;
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding != null) {
            SomaCardSuggestionBinding somaCardSuggestionBinding2 = null;
            if (somaCardSuggestionBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardSuggestionBinding = null;
            }
            somaCardSuggestionBinding.CoroutineDebuggingKt.setTextColor(i);
            SomaCardSuggestionBinding somaCardSuggestionBinding3 = this.FlutterError;
            if (somaCardSuggestionBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardSuggestionBinding3 = null;
            }
            AppCompatImageView appCompatImageView = somaCardSuggestionBinding3.ICustomTabsCallbackDefault;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
            SomaCardSuggestionBinding somaCardSuggestionBinding4 = this.FlutterError;
            if (somaCardSuggestionBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaCardSuggestionBinding2 = somaCardSuggestionBinding4;
            }
            somaCardSuggestionBinding2.WakelockPlusApiCompanion.setTextColor(i);
        }
    }

    private final void ColorUtils(int i) {
        this.Messages_gKt = i;
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding != null) {
            SomaCardSuggestionBinding somaCardSuggestionBinding2 = null;
            if (somaCardSuggestionBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardSuggestionBinding = null;
            }
            AppCompatImageView appCompatImageView = somaCardSuggestionBinding.WakelockPlusApiCodec;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
            SomaCardSuggestionBinding somaCardSuggestionBinding3 = this.FlutterError;
            if (somaCardSuggestionBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardSuggestionBinding3 = null;
            }
            somaCardSuggestionBinding3.ICustomTabsCallbackDefault.getBackground().setTint(i);
            SomaCardSuggestionBinding somaCardSuggestionBinding4 = this.FlutterError;
            if (somaCardSuggestionBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaCardSuggestionBinding2 = somaCardSuggestionBinding4;
            }
            somaCardSuggestionBinding2.ICustomTabsCallback.getBackground().setTint(i);
        }
    }

    public final void setTextBadgeRisk(final String str) {
        this.textBadgeRisk = str;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.IsEnabledMessage(this.IsEnabledMessage, str);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setTextRisk(final String str) {
        this.textRisk = str;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.ColorUtilsCompanion(this.FlutterError, str);
            }
        };
        if (this.FlutterError != null) {
            function0.invoke();
        }
    }

    public final void setIconButtonSecondary(Drawable drawable) {
        this.iconButtonSecondary = drawable;
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null || drawable == null) {
            return;
        }
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        somaCardSuggestionBinding.ToggleMessage.setIcon(drawable);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        super.ColorUtils();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        SomaCardSuggestionBinding somaCardSuggestionBinding = null;
        if (i == 1 || i == 2) {
            SomaCardSuggestionBinding somaCardSuggestionBinding2 = this.FlutterError;
            if (somaCardSuggestionBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaCardSuggestionBinding = somaCardSuggestionBinding2;
            }
            if (getTitle() != null) {
                SomaTextView somaTextView = somaCardSuggestionBinding.CoroutineDebuggingKt;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ViewExtentionKt.FlutterError(somaTextView);
                somaCardSuggestionBinding.CoroutineDebuggingKt.setText(getTitle());
            } else {
                SomaTextView somaTextView2 = somaCardSuggestionBinding.CoroutineDebuggingKt;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
            }
            WakelockPlusApiCompanioncodec2();
            ICustomTabsCallback();
            ICustomTabsCallbackDefault();
            WakelockPlusApiCodec();
            WakelockPlusApiCompanionExternalSyntheticLambda0();
            WakelockPlusApiCompanionExternalSyntheticLambda1();
            WakelockPlusApi();
            ArtificialStackFrames();
            return;
        }
        if (i == 3) {
            SomaCardSuggestionBinding somaCardSuggestionBinding3 = this.FlutterError;
            if (somaCardSuggestionBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaCardSuggestionBinding = somaCardSuggestionBinding3;
            }
            somaCardSuggestionBinding.ToggleMessageCompanion.setContentDescription(getContext().getString(R.string.ColorUtilsCompanion));
            SomaTextView somaTextView3 = somaCardSuggestionBinding.CoroutineDebuggingKt;
            Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
            ViewExtentionKt.ColorUtilsCompanion(somaTextView3);
            AppCompatImageView appCompatImageView = somaCardSuggestionBinding.ICustomTabsCallbackDefault;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ViewExtentionKt.ColorUtilsCompanion(appCompatImageView);
            ConstraintLayout constraintLayout = somaCardSuggestionBinding.ArtificialStackFrames;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
            ViewExtentionKt.ColorUtilsCompanion(constraintLayout);
            LinearLayout linearLayout = somaCardSuggestionBinding._BOUNDARY;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            ViewExtentionKt.ColorUtilsCompanion(linearLayout);
            SomaButton somaButton = somaCardSuggestionBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ViewExtentionKt.ColorUtilsCompanion(somaButton);
            SomaButton somaButton2 = somaCardSuggestionBinding.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(somaButton2, "");
            ViewExtentionKt.ColorUtilsCompanion(somaButton2);
            SomaButton somaButton3 = somaCardSuggestionBinding.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(somaButton3, "");
            ViewExtentionKt.ColorUtilsCompanion(somaButton3);
            SomaButton somaButton4 = somaCardSuggestionBinding.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaButton4, "");
            ViewExtentionKt.ColorUtilsCompanion(somaButton4);
            ImageView imageView = somaCardSuggestionBinding.WakelockPlusApiCompanioncodec2;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            ViewExtentionKt.FlutterError(imageView);
            SomaTextView somaTextView4 = somaCardSuggestionBinding.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
            ViewExtentionKt.FlutterError(somaTextView4);
            return;
        }
        Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        super.FlutterError();
        this.FlutterError = SomaCardSuggestionBinding.IsEnabledMessageCompanion(LayoutInflater.from(new ContextThemeWrapper(getContext(), getDefStyleRes())), this);
        ColorUtilsCompanion(this.ToggleMessageCompanion);
        ColorUtils(this.Messages_gKt);
        setTextBadgeRisk(this.textBadgeRisk);
        setTextRisk(this.textRisk);
        WakelockPlusApiCodec();
        ArtificialStackFrames();
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        SomaCardSuggestionBinding somaCardSuggestionBinding2 = null;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        somaCardSuggestionBinding.ToggleMessageCompanion.setBackground(this.IsEnabledMessageCompanion);
        SomaCardSuggestionBinding somaCardSuggestionBinding3 = this.FlutterError;
        if (somaCardSuggestionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            somaCardSuggestionBinding2 = somaCardSuggestionBinding3;
        }
        somaCardSuggestionBinding2.ToggleMessage.setIcon(this.iconButtonSecondary);
        somaCardSuggestionBinding.ICustomTabsCallbackDefault.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardSuggestion.WakelockPlusApi(this.IsEnabledMessage, view);
            }
        });
        somaCardSuggestionBinding.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardSuggestion.FlutterError(this.ColorUtilsCompanion, view);
            }
        });
        somaCardSuggestionBinding.ToggleMessage.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardSuggestion.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
            }
        });
        somaCardSuggestionBinding.Messages_gKt.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardSuggestion.IsEnabledMessage(this.ColorUtils, view);
            }
        });
        somaCardSuggestionBinding.ICustomTabsCallback.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardSuggestion.ColorUtilsCompanion(this.IsEnabledMessage, view);
            }
        });
        somaCardSuggestionBinding.WakelockPlusApi.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardSuggestion.ColorUtils(this.ColorUtils, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        SomaCardSuggestionSkeletonBinding somaCardSuggestionSkeletonBindingColorUtilsCompanion = SomaCardSuggestionSkeletonBinding.ColorUtilsCompanion(LayoutInflater.from(new ContextThemeWrapper(getContext(), getDefStyleRes())), this);
        this.IsEnabledMessage = somaCardSuggestionSkeletonBindingColorUtilsCompanion;
        if (this.borderEnabled) {
            Drawable background = somaCardSuggestionSkeletonBindingColorUtilsCompanion.ColorUtils.getBackground();
            Intrinsics.checkNotNull(background, "");
            ((GradientDrawable) background).setStroke(1, this.ColorUtils);
        }
        SomaCardSuggestionSkeletonBinding somaCardSuggestionSkeletonBinding = this.IsEnabledMessage;
        if (somaCardSuggestionSkeletonBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionSkeletonBinding = null;
        }
        somaCardSuggestionSkeletonBinding.IsEnabledMessage.setBackground(this.IsEnabledMessageCompanion);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.onPreparePanel, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.removeOnMultiWindowModeChangedListener));
        setDescription(typedArrayObtainStyledAttributes.getString(R.styleable.onNewIntent));
        setTextBadgeRisk(typedArrayObtainStyledAttributes.getString(R.styleable.removeMenuProvider));
        setTextRisk(typedArrayObtainStyledAttributes.getString(R.styleable.removeOnPictureInPictureModeChangedListener));
        setFavoriteEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.onRetainNonConfigurationInstance, true));
        setShareEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.removeOnTrimMemoryListener, false));
        setIconButtonSecondary(typedArrayObtainStyledAttributes.getDrawable(R.styleable.removeOnConfigurationChangedListener));
        setFavoriteFilled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.onUserLeaveHint, false));
        setBorderEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.onPanelClosed, true));
        setCompletedStateEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.onRequestPermissionsResult, false));
        setPrimaryButtonText(typedArrayObtainStyledAttributes.getString(R.styleable.onSaveInstanceState));
        setSecondaryButtonText(typedArrayObtainStyledAttributes.getString(R.styleable.onTrimMemory));
        setSomaCardSuggestionPrimaryButtonTextAlternative(typedArrayObtainStyledAttributes.getString(R.styleable.registerForActivityResult));
        setSomaCardSuggestionSecondaryButtonTextAlternative(typedArrayObtainStyledAttributes.getString(R.styleable.removeOnNewIntentListener));
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getDrawable(R.styleable.onRetainCustomNonConfigurationInstance);
        this.ColorUtils = typedArrayObtainStyledAttributes.getColor(R.styleable.peekAvailableContext, 0);
        ColorUtilsCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.removeOnUserLeaveHintListener, 0));
        ColorUtils(typedArrayObtainStyledAttributes.getColor(R.styleable.removeOnContextAvailableListener, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void WakelockPlusApi() {
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        somaCardSuggestionBinding._BOUNDARY.removeAllViews();
        List<SuggestionInfoItemVO> list = this.ColorUtilsCompanion;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (final SuggestionInfoItemVO suggestionInfoItemVO : this.ColorUtilsCompanion) {
            SomaCardSuggestionBinding somaCardSuggestionBinding2 = this.FlutterError;
            if (somaCardSuggestionBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardSuggestionBinding2 = null;
            }
            LinearLayout linearLayout = somaCardSuggestionBinding2._BOUNDARY;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaCardSuggestionInfoItem somaCardSuggestionInfoItem = new SomaCardSuggestionInfoItem(context, null, 0, 0, 14, null);
            somaCardSuggestionInfoItem.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            somaCardSuggestionInfoItem.setMessage(suggestionInfoItemVO.IsEnabledMessageCompanion);
            somaCardSuggestionInfoItem.setTooltipEnabled(suggestionInfoItemVO.ColorUtilsCompanion);
            somaCardSuggestionInfoItem.setTooltipListener(new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardSuggestion.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, suggestionInfoItemVO);
                }
            });
            linearLayout.addView(somaCardSuggestionInfoItem);
        }
    }

    private final void WakelockPlusApiCompanioncodec2() {
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        if (this.description != null) {
            SomaTextView somaTextView = somaCardSuggestionBinding.WakelockPlusApiCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ViewExtentionKt.FlutterError(somaTextView);
            somaCardSuggestionBinding.WakelockPlusApiCompanion.setText(this.description);
            return;
        }
        SomaTextView somaTextView2 = somaCardSuggestionBinding.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
    }

    private final void WakelockPlusApiCodec() {
        if (this.borderEnabled) {
            SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
            if (somaCardSuggestionBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardSuggestionBinding = null;
            }
            somaCardSuggestionBinding.ColorUtils.setCardBackgroundColor(this.ColorUtils);
        }
    }

    private final void ArtificialStackFrames() {
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        AppCompatImageView appCompatImageView = somaCardSuggestionBinding.ICustomTabsCallbackDefault;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ViewExtentionKt.FlutterError(appCompatImageView, this.favoriteEnabled, null, 6);
        AppCompatImageView appCompatImageView2 = somaCardSuggestionBinding.ICustomTabsCallback;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ViewExtentionKt.FlutterError(appCompatImageView2, this.shareEnabled, null, 6);
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        Drawable drawable;
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        AppCompatImageView appCompatImageView = somaCardSuggestionBinding.ICustomTabsCallbackDefault;
        if (this.favoriteFilled) {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.FlutterError);
        } else {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.ColorUtilsCompanion);
        }
        appCompatImageView.setBackground(drawable);
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        if (this.completedStateEnabled) {
            ConstraintLayout constraintLayout = somaCardSuggestionBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
            ViewExtentionKt.FlutterError(constraintLayout);
            SomaButton somaButton = somaCardSuggestionBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaButton);
            SomaButton somaButton2 = somaCardSuggestionBinding.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(somaButton2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaButton2);
            if (this.somaCardSuggestionPrimaryButtonTextAlternative != null) {
                _CREATION();
            }
            if (this.somaCardSuggestionSecondaryButtonTextAlternative != null) {
                _BOUNDARY();
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = somaCardSuggestionBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout2);
        if (this.primaryButtonText != null) {
            ICustomTabsCallback();
        }
        if (this.secondaryButtonText != null) {
            ICustomTabsCallbackDefault();
        }
        SomaButton somaButton3 = somaCardSuggestionBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaButton3, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaButton3);
        SomaButton somaButton4 = somaCardSuggestionBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaButton4, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaButton4);
    }

    private final void ICustomTabsCallback() {
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        if (this.primaryButtonText != null) {
            SomaButton somaButton = somaCardSuggestionBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ViewExtentionKt.FlutterError(somaButton);
            somaCardSuggestionBinding.IsEnabledMessageCompanion.setText(this.primaryButtonText);
            return;
        }
        SomaButton somaButton2 = somaCardSuggestionBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaButton2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaButton2);
    }

    private final void ICustomTabsCallbackDefault() {
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        if (this.secondaryButtonText != null) {
            SomaButton somaButton = somaCardSuggestionBinding.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ViewExtentionKt.FlutterError(somaButton);
            somaCardSuggestionBinding.ToggleMessage.setText(this.secondaryButtonText);
            return;
        }
        SomaButton somaButton2 = somaCardSuggestionBinding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaButton2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaButton2);
    }

    private final void _CREATION() {
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        if (this.somaCardSuggestionPrimaryButtonTextAlternative != null) {
            SomaButton somaButton = somaCardSuggestionBinding.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ViewExtentionKt.FlutterError(somaButton);
            somaCardSuggestionBinding.Messages_gKt.setText(this.somaCardSuggestionPrimaryButtonTextAlternative);
            return;
        }
        SomaButton somaButton2 = somaCardSuggestionBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaButton2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaButton2);
    }

    private final void _BOUNDARY() {
        SomaCardSuggestionBinding somaCardSuggestionBinding = this.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        if (this.somaCardSuggestionSecondaryButtonTextAlternative != null) {
            SomaButton somaButton = somaCardSuggestionBinding.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ViewExtentionKt.FlutterError(somaButton);
            somaCardSuggestionBinding.WakelockPlusApi.setText(this.somaCardSuggestionSecondaryButtonTextAlternative);
            return;
        }
        SomaButton somaButton2 = somaCardSuggestionBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaButton2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaButton2);
    }

    public static /* synthetic */ Unit FlutterError(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion.WakelockPlusApiCompanionExternalSyntheticLambda1();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SuggestionInfoItemVO suggestionInfoItemVO) {
        Intrinsics.checkNotNullParameter(suggestionInfoItemVO, "");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(SomaCardSuggestion somaCardSuggestion, String str) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        SomaCardSuggestionBinding somaCardSuggestionBinding = somaCardSuggestion.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        SomaBadgeRisk somaBadgeRisk = somaCardSuggestionBinding.ColorUtilsCompanion;
        if (str == null) {
            str = "";
        }
        somaBadgeRisk.setText(str);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion.WakelockPlusApiCompanionExternalSyntheticLambda0();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion.ArtificialStackFrames();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion._CREATION();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaCardSuggestion somaCardSuggestion, String str) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        SomaCardSuggestionBinding somaCardSuggestionBinding = somaCardSuggestion.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        TextView textView = somaCardSuggestionBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(textView, str);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion._BOUNDARY();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void FlutterError(SomaCardSuggestion somaCardSuggestion, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
            somaCardSuggestion.primaryButtonListener.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit Messages_gKt(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion.WakelockPlusApiCodec();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void IsEnabledMessage(SomaCardSuggestion somaCardSuggestion, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
            somaCardSuggestion.primaryButtonListener.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void ColorUtils(SomaCardSuggestion somaCardSuggestion, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
            somaCardSuggestion.secondaryButtonListener.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion.ICustomTabsCallbackDefault();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaCardSuggestion somaCardSuggestion, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
            somaCardSuggestion.secondaryButtonListener.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaCardSuggestion somaCardSuggestion, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
            somaCardSuggestion.shareListener.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void WakelockPlusApi(SomaCardSuggestion somaCardSuggestion, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
            somaCardSuggestion.favoriteListener.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion.ArtificialStackFrames();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(final SomaCardSuggestion somaCardSuggestion, final String str) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        SomaCardSuggestionBinding somaCardSuggestionBinding = somaCardSuggestion.FlutterError;
        if (somaCardSuggestionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardSuggestionBinding = null;
        }
        SomaBadgeRisk somaBadgeRisk = somaCardSuggestionBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaBadgeRisk, "");
        ViewExtentionKt.FlutterError(somaBadgeRisk, str != null, new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestion$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardSuggestion.FlutterError(this.IsEnabledMessageCompanion, str);
            }
        }, 4);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApi(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion.ICustomTabsCallback();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaCardSuggestion somaCardSuggestion, SuggestionInfoItemVO suggestionInfoItemVO) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        Intrinsics.checkNotNullParameter(suggestionInfoItemVO, "");
        somaCardSuggestion.tooltipListener.invoke(suggestionInfoItemVO);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ToggleMessage(SomaCardSuggestion somaCardSuggestion) {
        Intrinsics.checkNotNullParameter(somaCardSuggestion, "");
        somaCardSuggestion.WakelockPlusApiCompanioncodec2();
        return Unit.INSTANCE;
    }

    public final void setTooltipListener(Function1<? super SuggestionInfoItemVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.tooltipListener = function1;
    }

    public final void setShareListener(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.shareListener = function0;
    }

    public final void setSecondaryButtonListener(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.secondaryButtonListener = function0;
    }

    public final void setPrimaryButtonListener(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.primaryButtonListener = function0;
    }

    public final void setFavoriteListener(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.favoriteListener = function0;
    }

    public final Function1<SuggestionInfoItemVO, Unit> getTooltipListener() {
        return this.tooltipListener;
    }

    public final String getTextRisk() {
        return this.textRisk;
    }

    public final String getTextBadgeRisk() {
        return this.textBadgeRisk;
    }

    public final String getSomaCardSuggestionSecondaryButtonTextAlternative() {
        return this.somaCardSuggestionSecondaryButtonTextAlternative;
    }

    public final String getSomaCardSuggestionPrimaryButtonTextAlternative() {
        return this.somaCardSuggestionPrimaryButtonTextAlternative;
    }

    public final Function0<Unit> getShareListener() {
        return this.shareListener;
    }

    public final boolean getShareEnabled() {
        return this.shareEnabled;
    }

    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final Function0<Unit> getSecondaryButtonListener() {
        return this.secondaryButtonListener;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final Function0<Unit> getPrimaryButtonListener() {
        return this.primaryButtonListener;
    }

    public final Drawable getIconButtonSecondary() {
        return this.iconButtonSecondary;
    }

    public final Function0<Unit> getFavoriteListener() {
        return this.favoriteListener;
    }

    public final boolean getFavoriteFilled() {
        return this.favoriteFilled;
    }

    public final boolean getFavoriteEnabled() {
        return this.favoriteEnabled;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public final boolean getCompletedStateEnabled() {
        return this.completedStateEnabled;
    }

    public final boolean getBorderEnabled() {
        return this.borderEnabled;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSuggestion(Context context, AttributeSet attributeSet, int i) {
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSuggestion(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSuggestion(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
