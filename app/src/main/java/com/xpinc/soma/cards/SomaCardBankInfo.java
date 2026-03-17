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
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.databinding.SomaCardBankInfoBinding;
import com.xpinc.soma.cards.databinding.SomaCardBankInfoSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.StringExtentionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 e2\u00020\u0001:\u0001eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\rR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b-\u0010#\"\u0004\b.\u0010%R.\u00101\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R.\u00107\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R.\u0010:\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u00102\u001a\u0004\b;\u00104\"\u0004\b<\u00106R*\u0010>\u001a\u00020=2\u0006\u00100\u001a\u00020=8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR.\u0010D\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u00102\u001a\u0004\bE\u00104\"\u0004\bF\u00106R.\u0010G\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u00102\u001a\u0004\bH\u00104\"\u0004\bI\u00106R*\u0010J\u001a\u00020=2\u0006\u00100\u001a\u00020=8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010?\u001a\u0004\bK\u0010A\"\u0004\bL\u0010CR.\u0010M\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u00102\u001a\u0004\bN\u00104\"\u0004\bO\u00106R.\u0010P\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bP\u00102\u001a\u0004\bQ\u00104\"\u0004\bR\u00106R*\u0010S\u001a\u00020=2\u0006\u00100\u001a\u00020=8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010?\u001a\u0004\bT\u0010A\"\u0004\bU\u0010CR.\u0010V\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u00102\u001a\u0004\bW\u00104\"\u0004\bX\u00106R*\u0010Y\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R*\u0010_\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010Z\u001a\u0004\b`\u0010\\\"\u0004\ba\u0010^R\u0018\u0010\u000e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010cR\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bd\u0010ZR\u0016\u0010d\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010Z"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardBankInfo;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "FlutterError", "IsEnabledMessage", "(Landroid/util/AttributeSet;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ToggleMessageCompanion", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "ArtificialStackFrames", "CoroutineDebuggingKt", "_CREATION", "ICustomTabsCallback", "Lcom/xpinc/soma/cards/databinding/SomaCardBankInfoBinding;", "ColorUtilsCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardBankInfoBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardBankInfoSkeletonBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardBankInfoSkeletonBinding;", "Lkotlin/Function0;", "onBankBranchCopied", "Lkotlin/jvm/functions/Function0;", "getOnBankBranchCopied", "()Lkotlin/jvm/functions/Function0;", "setOnBankBranchCopied", "(Lkotlin/jvm/functions/Function0;)V", "onBankAccountCopied", "getOnBankAccountCopied", "setOnBankAccountCopied", "onBankFavoredCopied", "getOnBankFavoredCopied", "setOnBankFavoredCopied", "onBankDocumentCopied", "getOnBankDocumentCopied", "setOnBankDocumentCopied", "", "value", "institution", "Ljava/lang/String;", "getInstitution", "()Ljava/lang/String;", "setInstitution", "(Ljava/lang/String;)V", "branchTitle", "getBranchTitle", "setBranchTitle", "branch", "getBranch", "setBranch", "", "branchCopyIconVisible", "Z", "getBranchCopyIconVisible", "()Z", "setBranchCopyIconVisible", "(Z)V", "accountTitle", "getAccountTitle", "setAccountTitle", "account", "getAccount", "setAccount", "accountCopyIconVisible", "getAccountCopyIconVisible", "setAccountCopyIconVisible", "favored", "getFavored", "setFavored", "document", "getDocument", "setDocument", "borderEnabled", "getBorderEnabled", "setBorderEnabled", "documentLabel", "getDocumentLabel", "setDocumentLabel", "labelsTextColor", "I", "getLabelsTextColor", "()I", "setLabelsTextColor", "(I)V", "valuesTextColor", "getValuesTextColor", "setValuesTextColor", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardBankInfo extends SomaCard {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Drawable FlutterError;
    private SomaCardBankInfoBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;
    private SomaCardBankInfoSkeletonBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtils;
    private String account;
    private boolean accountCopyIconVisible;
    private String accountTitle;
    private boolean borderEnabled;
    private String branch;
    private boolean branchCopyIconVisible;
    private String branchTitle;
    private String document;
    private String documentLabel;
    private String favored;
    private String institution;
    private int labelsTextColor;
    private Function0<Unit> onBankAccountCopied;
    private Function0<Unit> onBankBranchCopied;
    private Function0<Unit> onBankDocumentCopied;
    private Function0<Unit> onBankFavoredCopied;
    private int valuesTextColor;

    public /* synthetic */ SomaCardBankInfo(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardBankInfo(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.ToggleMessage, R.layout.WakelockPlusApi);
        Intrinsics.checkNotNullParameter(context, "");
        this.onBankBranchCopied = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onBankAccountCopied = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onBankFavoredCopied = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onBankDocumentCopied = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.branchCopyIconVisible = true;
        this.accountCopyIconVisible = true;
        this.borderEnabled = true;
        FlutterError(attributeSet);
    }

    public final void setInstitution(String str) {
        this.institution = str;
        if (str != null) {
            Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardBankInfo.ToggleMessageCompanion(this.ColorUtils);
                }
            };
            if (this.ColorUtilsCompanion != null) {
                function0.invoke();
            }
        }
    }

    public final void setBranchTitle(String str) {
        this.branchTitle = str;
        if (str != null) {
            Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardBankInfo.WakelockPlusApiCompanion(this.ColorUtilsCompanion);
                }
            };
            if (this.ColorUtilsCompanion != null) {
                function0.invoke();
            }
        }
    }

    public final void setBranch(String str) {
        this.branch = str;
        if (str != null) {
            Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardBankInfo.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                }
            };
            if (this.ColorUtilsCompanion != null) {
                function0.invoke();
            }
        }
    }

    public final void setBranchCopyIconVisible(final boolean z) {
        this.branchCopyIconVisible = z;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardBankInfo.FlutterError(this.IsEnabledMessageCompanion, z);
            }
        };
        if (this.ColorUtilsCompanion != null) {
            function0.invoke();
        }
    }

    public final void setAccountTitle(String str) {
        this.accountTitle = str;
        if (str != null) {
            Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardBankInfo.Messages_gKt(this.ColorUtils);
                }
            };
            if (this.ColorUtilsCompanion != null) {
                function0.invoke();
            }
        }
    }

    public final void setAccount(String str) {
        this.account = str;
        if (str != null) {
            Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardBankInfo.WakelockPlusApi(this.IsEnabledMessage);
                }
            };
            if (this.ColorUtilsCompanion != null) {
                function0.invoke();
            }
        }
    }

    public final void setAccountCopyIconVisible(final boolean z) {
        this.accountCopyIconVisible = z;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardBankInfo.IsEnabledMessageCompanion(this.ColorUtilsCompanion, z);
            }
        };
        if (this.ColorUtilsCompanion != null) {
            function0.invoke();
        }
    }

    public final void setFavored(String str) {
        this.favored = str;
        if (str != null) {
            Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardBankInfo.WakelockPlusApiCodec(this.IsEnabledMessage);
                }
            };
            if (this.ColorUtilsCompanion != null) {
                function0.invoke();
            }
        }
    }

    public final void setDocument(String str) {
        this.document = str;
        if (str != null) {
            Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardBankInfo.ColorUtils(this.ColorUtilsCompanion);
                }
            };
            if (this.ColorUtilsCompanion != null) {
                function0.invoke();
            }
        }
    }

    public final void setBorderEnabled(boolean z) {
        this.borderEnabled = z;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardBankInfo.FlutterError(this.ColorUtilsCompanion);
            }
        };
        if (this.ColorUtilsCompanion != null) {
            function0.invoke();
        }
    }

    public final void setDocumentLabel(final String str) {
        this.documentLabel = str;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardBankInfo.IsEnabledMessage(this.ColorUtils, str);
            }
        };
        if (this.ColorUtilsCompanion != null) {
            function0.invoke();
        }
    }

    public final void setLabelsTextColor(int i) {
        this.labelsTextColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardBankInfo.ToggleMessage(this.IsEnabledMessageCompanion);
            }
        };
        if (this.ColorUtilsCompanion != null) {
            function0.invoke();
        }
        Function0 function02 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardBankInfo.ColorUtilsCompanion(this.ColorUtils);
            }
        };
        if (this.IsEnabledMessage != null) {
            function02.invoke();
        }
    }

    public final void setValuesTextColor(int i) {
        this.valuesTextColor = i;
        Function0 function0 = new Function0() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCardBankInfo.IsEnabledMessage(this.IsEnabledMessage);
            }
        };
        if (this.ColorUtilsCompanion != null) {
            function0.invoke();
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        super.ColorUtils();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        SomaCardBankInfoBinding somaCardBankInfoBinding = null;
        if (i == 1 || i == 2) {
            if (this.institution != null) {
                WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
            if (this.branch != null) {
                WakelockPlusApiCompanionExternalSyntheticLambda0();
            }
            if (this.account != null) {
                ToggleMessageCompanion();
            }
            if (this.favored != null) {
                WakelockPlusApiCompanioncodec2();
            }
            if (this.document != null) {
                WakelockPlusApiCodec();
            }
            if (this.documentLabel != null) {
                SomaCardBankInfoBinding somaCardBankInfoBinding2 = this.ColorUtilsCompanion;
                if (somaCardBankInfoBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    somaCardBankInfoBinding = somaCardBankInfoBinding2;
                }
                somaCardBankInfoBinding.ArtificialStackFrames.setText(this.documentLabel);
            }
            ArtificialStackFrames();
            CoroutineDebuggingKt();
            _CREATION();
            return;
        }
        if (i == 3) {
            SomaCardBankInfoBinding somaCardBankInfoBinding3 = this.ColorUtilsCompanion;
            if (somaCardBankInfoBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaCardBankInfoBinding = somaCardBankInfoBinding3;
            }
            somaCardBankInfoBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setContentDescription(getContext().getString(R.string.FlutterError));
            ConstraintLayout constraintLayout = somaCardBankInfoBinding.ICustomTabsCallbackStub;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
            ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout);
            ConstraintLayout constraintLayout2 = somaCardBankInfoBinding.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout2);
            ConstraintLayout constraintLayout3 = somaCardBankInfoBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "");
            ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout3);
            ConstraintLayout constraintLayout4 = somaCardBankInfoBinding.ICustomTabsCallbackDefault;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "");
            ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout4);
            ConstraintLayout constraintLayout5 = somaCardBankInfoBinding.WakelockPlusApiCompanioncodec2;
            Intrinsics.checkNotNullExpressionValue(constraintLayout5, "");
            ViewExtentionKt.IsEnabledMessageCompanion(constraintLayout5);
            View view = somaCardBankInfoBinding.ICustomTabsCallback_Parcel;
            Intrinsics.checkNotNullExpressionValue(view, "");
            ViewExtentionKt.IsEnabledMessageCompanion(view);
            ImageView imageView = somaCardBankInfoBinding.ICustomTabsCallback;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            ViewExtentionKt.FlutterError(imageView);
            SomaTextView somaTextView = somaCardBankInfoBinding._BOUNDARY;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ViewExtentionKt.FlutterError(somaTextView);
            return;
        }
        Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        super.FlutterError();
        this.ColorUtilsCompanion = SomaCardBankInfoBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(getContext(), getDefStyleRes())), this);
        ArtificialStackFrames();
        SomaCardBankInfoBinding somaCardBankInfoBinding = this.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        somaCardBankInfoBinding.ICustomTabsCallback_Parcel.setBackgroundColor(this.IsEnabledMessageCompanion);
        somaCardBankInfoBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setBackground(this.FlutterError);
        somaCardBankInfoBinding.ToggleMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardBankInfo.ColorUtilsCompanion(this.FlutterError, view);
            }
        });
        somaCardBankInfoBinding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardBankInfo.IsEnabledMessageCompanion(this.ColorUtils, view);
            }
        });
        somaCardBankInfoBinding.CoroutineDebuggingKt.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardBankInfo.ColorUtils(this.ColorUtilsCompanion, view);
            }
        });
        somaCardBankInfoBinding.WakelockPlusApiCodec.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardBankInfo$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardBankInfo.FlutterError(this.ColorUtils, view);
            }
        });
        CoroutineDebuggingKt();
        _CREATION();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        SomaCardBankInfoSkeletonBinding somaCardBankInfoSkeletonBindingIsEnabledMessage = SomaCardBankInfoSkeletonBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(getContext(), getDefStyleRes())), this);
        this.IsEnabledMessage = somaCardBankInfoSkeletonBindingIsEnabledMessage;
        if (this.borderEnabled) {
            Drawable background = somaCardBankInfoSkeletonBindingIsEnabledMessage.IsEnabledMessage.getBackground();
            Intrinsics.checkNotNull(background, "");
            ((GradientDrawable) background).setStroke(1, this.ColorUtils);
        }
        SomaCardBankInfoSkeletonBinding somaCardBankInfoSkeletonBinding = this.IsEnabledMessage;
        if (somaCardBankInfoSkeletonBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoSkeletonBinding = null;
        }
        somaCardBankInfoSkeletonBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setBackground(this.FlutterError);
        ICustomTabsCallback();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.MediaControllerCompatTransportControlsApi24, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setInstitution(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplApi18));
        setBranch(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImpl));
        setAccount(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompat));
        setFavored(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatCallbackCallbackHandler));
        setDocument(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatCallback));
        setBorderEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, true));
        setDocumentLabel(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompat1));
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi19, 0));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setLabelsTextColor(numValueOf.intValue());
        }
        Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi22, 0));
        Integer num = numValueOf2.intValue() != 0 ? numValueOf2 : null;
        if (num != null) {
            setValuesTextColor(num.intValue());
        }
        this.FlutterError = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaSessionCompatMediaSessionImplApi181);
        this.ColorUtils = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi21, 0);
        setLabelsTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession, 0));
        setValuesTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplBase, 0));
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi191, 0);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        SomaCardBankInfoBinding somaCardBankInfoBinding = this.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        ConstraintLayout constraintLayout = somaCardBankInfoBinding.ICustomTabsCallbackStub;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ViewExtentionKt.FlutterError(constraintLayout);
        somaCardBankInfoBinding.ICustomTabsService.setText(this.institution);
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        SomaCardBankInfoBinding somaCardBankInfoBinding = this.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        ConstraintLayout constraintLayout = somaCardBankInfoBinding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ViewExtentionKt.FlutterError(constraintLayout);
        somaCardBankInfoBinding.WakelockPlusApiCompanion.setText(this.branch);
    }

    private final void ToggleMessageCompanion() {
        SomaCardBankInfoBinding somaCardBankInfoBinding = this.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        ConstraintLayout constraintLayout = somaCardBankInfoBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ViewExtentionKt.FlutterError(constraintLayout);
        somaCardBankInfoBinding.ToggleMessage.setText(this.account);
    }

    private final void WakelockPlusApiCompanioncodec2() {
        SomaCardBankInfoBinding somaCardBankInfoBinding = this.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        ConstraintLayout constraintLayout = somaCardBankInfoBinding.ICustomTabsCallbackDefault;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ViewExtentionKt.FlutterError(constraintLayout);
        somaCardBankInfoBinding.ICustomTabsServiceDefault.setText(this.favored);
    }

    private final void WakelockPlusApiCodec() {
        SomaCardBankInfoBinding somaCardBankInfoBinding = this.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        ConstraintLayout constraintLayout = somaCardBankInfoBinding.WakelockPlusApiCompanioncodec2;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ViewExtentionKt.FlutterError(constraintLayout);
        somaCardBankInfoBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setText(this.document);
    }

    private final void ArtificialStackFrames() {
        if (this.borderEnabled) {
            SomaCardBankInfoBinding somaCardBankInfoBinding = this.ColorUtilsCompanion;
            if (somaCardBankInfoBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardBankInfoBinding = null;
            }
            somaCardBankInfoBinding.IsEnabledMessage.setCardBackgroundColor(this.ColorUtils);
        }
    }

    private final void CoroutineDebuggingKt() {
        if (this.labelsTextColor != 0) {
            SomaCardBankInfoBinding somaCardBankInfoBinding = this.ColorUtilsCompanion;
            if (somaCardBankInfoBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardBankInfoBinding = null;
            }
            somaCardBankInfoBinding.ICustomTabsCallbackStubProxy.setTextColor(this.labelsTextColor);
            somaCardBankInfoBinding.Messages_gKt.setTextColor(this.labelsTextColor);
            somaCardBankInfoBinding.IsEnabledMessageCompanion.setTextColor(this.labelsTextColor);
            somaCardBankInfoBinding._CREATION.setTextColor(this.labelsTextColor);
            somaCardBankInfoBinding.ArtificialStackFrames.setTextColor(this.labelsTextColor);
        }
    }

    private final void _CREATION() {
        if (this.valuesTextColor != 0) {
            SomaCardBankInfoBinding somaCardBankInfoBinding = this.ColorUtilsCompanion;
            if (somaCardBankInfoBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardBankInfoBinding = null;
            }
            somaCardBankInfoBinding.ICustomTabsService.setTextColor(this.valuesTextColor);
            somaCardBankInfoBinding.WakelockPlusApiCompanion.setTextColor(this.valuesTextColor);
            somaCardBankInfoBinding.ToggleMessage.setTextColor(this.valuesTextColor);
            somaCardBankInfoBinding.ICustomTabsServiceDefault.setTextColor(this.valuesTextColor);
            somaCardBankInfoBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setTextColor(this.valuesTextColor);
        }
    }

    private final void ICustomTabsCallback() {
        if (this.labelsTextColor != 0) {
            SomaCardBankInfoSkeletonBinding somaCardBankInfoSkeletonBinding = this.IsEnabledMessage;
            if (somaCardBankInfoSkeletonBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaCardBankInfoSkeletonBinding = null;
            }
            somaCardBankInfoSkeletonBinding.WakelockPlusApiCompanion.setTextColor(this.labelsTextColor);
            somaCardBankInfoSkeletonBinding.ColorUtilsCompanion.setTextColor(this.labelsTextColor);
            somaCardBankInfoSkeletonBinding.IsEnabledMessageCompanion.setTextColor(this.labelsTextColor);
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaCardBankInfo somaCardBankInfo, String str) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        SomaCardBankInfoBinding somaCardBankInfoBinding = somaCardBankInfo.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        somaCardBankInfoBinding.ArtificialStackFrames.setText(str);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        somaCardBankInfo._CREATION();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtils(SomaCardBankInfo somaCardBankInfo, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
            String str = somaCardBankInfo.favored;
            if (str != null) {
                Intrinsics.checkNotNull(view);
                String string = somaCardBankInfo.getContext().getString(R.string.IsEnabledMessageCompanion);
                Intrinsics.checkNotNullExpressionValue(string, "");
                StringExtentionKt.FlutterError(str, view, string);
            }
            somaCardBankInfo.onBankFavoredCopied.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit ColorUtils(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        somaCardBankInfo.WakelockPlusApiCodec();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaCardBankInfo somaCardBankInfo, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
            String str = somaCardBankInfo.branch;
            if (str != null) {
                Intrinsics.checkNotNull(view);
                String string = somaCardBankInfo.getContext().getString(R.string.IsEnabledMessageCompanion);
                Intrinsics.checkNotNullExpressionValue(string, "");
                StringExtentionKt.FlutterError(str, view, string);
            }
            somaCardBankInfo.onBankBranchCopied.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        somaCardBankInfo.ICustomTabsCallback();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        somaCardBankInfo.WakelockPlusApiCompanionExternalSyntheticLambda0();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void FlutterError(SomaCardBankInfo somaCardBankInfo, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
            String str = somaCardBankInfo.document;
            if (str != null) {
                Intrinsics.checkNotNull(view);
                String string = somaCardBankInfo.getContext().getString(R.string.IsEnabledMessageCompanion);
                Intrinsics.checkNotNullExpressionValue(string, "");
                StringExtentionKt.FlutterError(str, view, string);
            }
            somaCardBankInfo.onBankDocumentCopied.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit FlutterError(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        somaCardBankInfo.ArtificialStackFrames();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaCardBankInfo somaCardBankInfo, boolean z) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        SomaCardBankInfoBinding somaCardBankInfoBinding = somaCardBankInfo.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        if (z) {
            AppCompatImageView appCompatImageView = somaCardBankInfoBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ViewExtentionKt.FlutterError(appCompatImageView);
        } else {
            AppCompatImageView appCompatImageView2 = somaCardBankInfoBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView2);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ToggleMessage(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        somaCardBankInfo.CoroutineDebuggingKt();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaCardBankInfo somaCardBankInfo, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
            String str = somaCardBankInfo.account;
            if (str != null) {
                Intrinsics.checkNotNull(view);
                String string = somaCardBankInfo.getContext().getString(R.string.IsEnabledMessageCompanion);
                Intrinsics.checkNotNullExpressionValue(string, "");
                StringExtentionKt.FlutterError(str, view, string);
            }
            somaCardBankInfo.onBankAccountCopied.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        somaCardBankInfo.WakelockPlusApiCompanionExternalSyntheticLambda1();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApi(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        somaCardBankInfo.ToggleMessageCompanion();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(SomaCardBankInfo somaCardBankInfo, boolean z) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        SomaCardBankInfoBinding somaCardBankInfoBinding = somaCardBankInfo.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        if (z) {
            AppCompatImageView appCompatImageView = somaCardBankInfoBinding.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ViewExtentionKt.FlutterError(appCompatImageView);
        } else {
            AppCompatImageView appCompatImageView2 = somaCardBankInfoBinding.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView2);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        SomaCardBankInfoBinding somaCardBankInfoBinding = somaCardBankInfo.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        String str = somaCardBankInfo.branchTitle;
        if (str != null && str.length() != 0) {
            somaCardBankInfoBinding.Messages_gKt.setText(somaCardBankInfo.branchTitle);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit Messages_gKt(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        SomaCardBankInfoBinding somaCardBankInfoBinding = somaCardBankInfo.ColorUtilsCompanion;
        if (somaCardBankInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaCardBankInfoBinding = null;
        }
        String str = somaCardBankInfo.branchTitle;
        if (str != null && str.length() != 0) {
            somaCardBankInfoBinding.IsEnabledMessageCompanion.setText(somaCardBankInfo.accountTitle);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit WakelockPlusApiCodec(SomaCardBankInfo somaCardBankInfo) {
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        somaCardBankInfo.WakelockPlusApiCompanioncodec2();
        return Unit.INSTANCE;
    }

    public final void setOnBankFavoredCopied(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.onBankFavoredCopied = function0;
    }

    public final void setOnBankDocumentCopied(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.onBankDocumentCopied = function0;
    }

    public final void setOnBankBranchCopied(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.onBankBranchCopied = function0;
    }

    public final void setOnBankAccountCopied(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.onBankAccountCopied = function0;
    }

    public final int getValuesTextColor() {
        return this.valuesTextColor;
    }

    public final Function0<Unit> getOnBankFavoredCopied() {
        return this.onBankFavoredCopied;
    }

    public final Function0<Unit> getOnBankDocumentCopied() {
        return this.onBankDocumentCopied;
    }

    public final Function0<Unit> getOnBankBranchCopied() {
        return this.onBankBranchCopied;
    }

    public final Function0<Unit> getOnBankAccountCopied() {
        return this.onBankAccountCopied;
    }

    public final int getLabelsTextColor() {
        return this.labelsTextColor;
    }

    public final String getInstitution() {
        return this.institution;
    }

    public final String getFavored() {
        return this.favored;
    }

    public final String getDocumentLabel() {
        return this.documentLabel;
    }

    public final String getDocument() {
        return this.document;
    }

    public final String getBranchTitle() {
        return this.branchTitle;
    }

    public final boolean getBranchCopyIconVisible() {
        return this.branchCopyIconVisible;
    }

    public final String getBranch() {
        return this.branch;
    }

    public final boolean getBorderEnabled() {
        return this.borderEnabled;
    }

    public final String getAccountTitle() {
        return this.accountTitle;
    }

    public final boolean getAccountCopyIconVisible() {
        return this.accountCopyIconVisible;
    }

    public final String getAccount() {
        return this.account;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardBankInfo(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardBankInfo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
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
    public SomaCardBankInfo(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
