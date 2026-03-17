package com.xpinc.soma.cards.account.sm;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaCardAccountSmNormalBinding;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001EB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR:\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0012\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R.\u0010-\u001a\u0004\u0018\u00010,2\b\u0010\u0012\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R.\u00103\u001a\u0004\u0018\u00010,2\b\u0010\u0012\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R*\u00106\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010\f\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001dR.\u00109\u001a\u0004\u0018\u00010,2\b\u0010\u0012\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010.\u001a\u0004\b:\u00100\"\u0004\b;\u00102R.\u0010<\u001a\u0004\u0018\u00010,2\b\u0010\u0012\u001a\u0004\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010.\u001a\u0004\b=\u00100\"\u0004\b>\u00102R*\u0010@\u001a\u00020?2\u0006\u0010\u0012\u001a\u00020?8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b@\u0010B\"\u0004\bC\u0010D"}, d2 = {"Lcom/xpinc/soma/cards/account/sm/SomaCardAccountSMNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "FlutterError", "I", "Lcom/xpinc/soma/cards/databinding/SomaCardAccountSmNormalBinding;", "IsEnabledMessage", "Lcom/xpinc/soma/cards/databinding/SomaCardAccountSmNormalBinding;", "Lkotlin/Function0;", "", "value", "actionCallback", "Lkotlin/jvm/functions/Function0;", "getActionCallback", "()Lkotlin/jvm/functions/Function0;", "setActionCallback", "(Lkotlin/jvm/functions/Function0;)V", "iconChevronColor", "getIconChevronColor", "()I", "setIconChevronColor", "(I)V", "Landroid/graphics/drawable/Drawable;", "iconDrawable", "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "iconBitmap", "Landroid/graphics/Bitmap;", "getIconBitmap", "()Landroid/graphics/Bitmap;", "setIconBitmap", "(Landroid/graphics/Bitmap;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "somaTextViewLabel", "getSomaTextViewLabel", "setSomaTextViewLabel", "normalType", "getNormalType", "setNormalType", "hideableTextPrefix", "getHideableTextPrefix", "setHideableTextPrefix", "hideableText", "getHideableText", "setHideableText", "", "isHide", "Z", "()Z", "setHide", "(Z)V", "NormalType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardAccountSMNormal extends ConstraintLayout {
    private final int FlutterError;
    private final SomaCardAccountSmNormalBinding IsEnabledMessage;
    private Function0<Unit> actionCallback;
    private String hideableText;
    private String hideableTextPrefix;
    private Bitmap iconBitmap;
    private int iconChevronColor;
    private Drawable iconDrawable;
    private boolean isHide;
    private int normalType;
    private String somaTextViewLabel;
    private String title;

    public /* synthetic */ SomaCardAccountSMNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        int dimension = (int) getResources().getDimension(R.dimen.ColorUtilsCompanion);
        this.FlutterError = dimension;
        SomaCardAccountSmNormalBinding somaCardAccountSmNormalBindingColorUtils = SomaCardAccountSmNormalBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaCardAccountSmNormalBindingColorUtils, "");
        this.IsEnabledMessage = somaCardAccountSmNormalBindingColorUtils;
        this.iconChevronColor = R.attr.ToggleMessageCompanion;
        this.normalType = NormalType.FlutterError.ordinal();
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        setPadding(dimension, dimension, dimension, dimension);
    }

    public final void setActionCallback(final Function0<Unit> function0) {
        this.actionCallback = function0;
        AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        appCompatImageView.setVisibility(function0 != null ? 0 : 8);
        setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.account.sm.SomaCardAccountSMNormal$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardAccountSMNormal.IsEnabledMessage(function0, view);
            }
        });
    }

    public final void setIconChevronColor(int i) {
        this.iconChevronColor = i;
        AppCompatImageView appCompatImageView = this.IsEnabledMessage.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
    }

    public final void setIconDrawable(Drawable drawable) {
        this.iconDrawable = drawable;
        if (drawable != null) {
            AppCompatImageView appCompatImageView = this.IsEnabledMessage.FlutterError;
            Intrinsics.checkNotNull(appCompatImageView);
            appCompatImageView.setVisibility(0);
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    public final void setIconBitmap(Bitmap bitmap) {
        this.iconBitmap = bitmap;
        if (bitmap != null) {
            AppCompatImageView appCompatImageView = this.IsEnabledMessage.FlutterError;
            Intrinsics.checkNotNull(appCompatImageView);
            appCompatImageView.setVisibility(0);
            appCompatImageView.setImageBitmap(bitmap);
        }
    }

    public final void setTitle(String str) {
        this.title = str;
        SomaTextView somaTextView = this.IsEnabledMessage.ColorUtils;
        String str2 = str;
        somaTextView.setText(str2);
        somaTextView.setContentDescription(str2);
    }

    public final void setSomaTextViewLabel(String str) {
        this.somaTextViewLabel = str;
        SomaTextView somaTextView = this.IsEnabledMessage.ColorUtilsCompanion;
        String str2 = str;
        somaTextView.setText(str2);
        somaTextView.setContentDescription(str2);
    }

    public final void setNormalType(int i) {
        this.normalType = i;
        if (i < NormalType.values().length) {
            this.IsEnabledMessage.WakelockPlusApi.setDisplayedChild(i);
        }
    }

    public final void setHideableTextPrefix(String str) {
        this.hideableTextPrefix = str;
        this.IsEnabledMessage.IsEnabledMessageCompanion.setPrefix(str);
    }

    public final void setHideableText(String str) {
        this.hideableText = str;
        SomaHideableTextView somaHideableTextView = this.IsEnabledMessage.IsEnabledMessageCompanion;
        String str2 = str == null ? "" : str;
        String str3 = this.hideableTextPrefix;
        if (str3 == null) {
            str3 = "";
        }
        somaHideableTextView.setCurrentText(StringsKt.replace$default(str2, str3, "", false, 4, (Object) null));
        if (somaHideableTextView.getIsHide()) {
            str = "";
        }
        somaHideableTextView.setContentDescription(str);
    }

    public final void setHide(boolean z) {
        this.isHide = z;
        this.IsEnabledMessage.IsEnabledMessageCompanion.setHide(z);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lcom/xpinc/soma/cards/account/sm/SomaCardAccountSMNormal$NormalType;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NormalType {
        public static final NormalType ColorUtilsCompanion;
        public static final NormalType FlutterError;
        private static final /* synthetic */ EnumEntries IsEnabledMessage;
        private static final /* synthetic */ NormalType[] IsEnabledMessageCompanion;

        private NormalType(String str, int i) {
        }

        static {
            NormalType normalType = new NormalType("VALUE", 0);
            FlutterError = normalType;
            NormalType normalType2 = new NormalType("ACCOUNT_NUMBER", 1);
            ColorUtilsCompanion = normalType2;
            NormalType[] normalTypeArr = {normalType, normalType2};
            IsEnabledMessageCompanion = normalTypeArr;
            IsEnabledMessage = EnumEntriesKt.enumEntries(normalTypeArr);
        }

        public static NormalType valueOf(String str) {
            return (NormalType) Enum.valueOf(NormalType.class, str);
        }

        public static NormalType[] values() {
            return (NormalType[]) IsEnabledMessageCompanion.clone();
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
                function0.invoke();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: renamed from: isHide, reason: from getter */
    public final boolean getIsHide() {
        return this.isHide;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSomaTextViewLabel() {
        return this.somaTextViewLabel;
    }

    public final int getNormalType() {
        return this.normalType;
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public final int getIconChevronColor() {
        return this.iconChevronColor;
    }

    public final Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public final String getHideableTextPrefix() {
        return this.hideableTextPrefix;
    }

    public final String getHideableText() {
        return this.hideableText;
    }

    public final Function0<Unit> getActionCallback() {
        return this.actionCallback;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
