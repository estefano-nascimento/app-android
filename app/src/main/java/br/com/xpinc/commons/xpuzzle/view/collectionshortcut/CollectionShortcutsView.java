package br.com.xpinc.commons.xpuzzle.view.collectionshortcut;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.view.R;
import br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonCollectionShortcutsBinding;
import br.com.xpinc.commons.xpuzzle.view.databinding.ViewCollectionShortcutsBinding;
import br.com.xpinc.commons.xpuzzle.view.databinding.ViewCollectionShortcutsErrorBinding;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0016\u0010\u0012\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\"\u0010\"\u001a\u00020!8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'RD\u0010,\u001a$\u0012\u000b\u0012\t\u0018\u00010)¢\u0006\u0002\b*\u0012\u000b\u0012\t\u0018\u00010+¢\u0006\u0002\b*\u0012\u0004\u0012\u00020\f\u0018\u00010(8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00104\u001a\u0002022\u0006\u00103\u001a\u0002028\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010:\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0015\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010?\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0015\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R\"\u0010B\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0015\u001a\u0004\bC\u0010<\"\u0004\bD\u0010>R.\u0010E\u001a\u0004\u0018\u00010)2\b\u00103\u001a\u0004\u0018\u00010)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR6\u0010M\u001a\b\u0012\u0004\u0012\u00020L0K2\f\u00103\u001a\b\u0012\u0004\u0012\u00020L0K8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010S\u001a\u00020)2\u0006\u00103\u001a\u00020)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010F\u001a\u0004\bT\u0010H\"\u0004\bU\u0010JR*\u0010V\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010\u0015\u001a\u0004\bW\u0010<\"\u0004\bX\u0010>R*\u0010Y\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010\u0015\u001a\u0004\bZ\u0010<\"\u0004\b[\u0010>R*\u0010\\\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010\u0015\u001a\u0004\b]\u0010<\"\u0004\b^\u0010>"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionShortcutsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "WakelockPlusApiCompanion", "()V", "FlutterError", "Messages_gKt", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "Landroid/util/AttributeSet;", "I", "IsEnabledMessageCompanion", "Landroid/view/LayoutInflater;", "()Landroid/view/LayoutInflater;", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/ViewCollectionShortcutsBinding;", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/ViewCollectionShortcutsBinding;", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/SkeletonCollectionShortcutsBinding;", "ToggleMessageCompanion", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/SkeletonCollectionShortcutsBinding;", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/ViewCollectionShortcutsErrorBinding;", "Lbr/com/xpinc/commons/xpuzzle/view/databinding/ViewCollectionShortcutsErrorBinding;", "ToggleMessage", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "onItemClicked", "Lkotlin/jvm/functions/Function2;", "getOnItemClicked", "()Lkotlin/jvm/functions/Function2;", "setOnItemClicked", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "itemsStartOffset", "getItemsStartOffset", "()I", "setItemsStartOffset", "(I)V", "itemsEndOffset", "getItemsEndOffset", "setItemsEndOffset", "labelStartOffset", "getLabelStartOffset", "setLabelStartOffset", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "", "Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/ShortcutItem;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "errorMessage", "getErrorMessage", "setErrorMessage", "errorMessageResource", "getErrorMessageResource", "setErrorMessageResource", "errorIcon", "getErrorIcon", "setErrorIcon", "errorIconTint", "getErrorIconTint", "setErrorIconTint"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionShortcutsView extends ConstraintLayout implements StateComponent {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ViewCollectionShortcutsBinding IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AttributeSet FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ViewCollectionShortcutsErrorBinding ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;
    private SkeletonCollectionShortcutsBinding ToggleMessageCompanion;
    private StateComponent.State currentState;
    private View currentView;
    private int errorIcon;
    private int errorIconTint;
    private String errorMessage;
    private int errorMessageResource;
    private List<ShortcutItem> items;
    private int itemsEndOffset;
    private int itemsStartOffset;
    private String label;
    private int labelStartOffset;
    private Function2<? super String, ? super AnalyticsUserInteraction, Unit> onItemClicked;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CollectionShortcutsView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            int i4 = WakelockPlusApiCompanion + 9;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            i = R.attr.IsEnabledMessage;
            int i7 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i8 = WakelockPlusApi + 97;
            WakelockPlusApiCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = R.style.ColorUtilsCompanion;
                obj.hashCode();
                throw null;
            }
            i2 = R.style.ColorUtilsCompanion;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CollectionShortcutsView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = attributeSet;
        this.ColorUtilsCompanion = i;
        this.ColorUtils = i2;
        ViewCollectionShortcutsBinding viewCollectionShortcutsBindingIsEnabledMessage = ViewCollectionShortcutsBinding.IsEnabledMessage(IsEnabledMessageCompanion(), this);
        Intrinsics.checkNotNullExpressionValue(viewCollectionShortcutsBindingIsEnabledMessage, "");
        this.IsEnabledMessage = viewCollectionShortcutsBindingIsEnabledMessage;
        ConstraintLayout constraintLayoutFlutterError = viewCollectionShortcutsBindingIsEnabledMessage.FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        this.currentView = constraintLayoutFlutterError;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.items = CollectionsKt.emptyList();
        this.errorMessage = "";
        this.errorMessageResource = -1;
        this.errorIcon = R.drawable.ColorUtils;
        this.errorIconTint = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtilsCompanion);
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
        WakelockPlusApiCompanion();
        FlutterError();
    }

    private final LayoutInflater IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "");
            return layoutInflaterFrom;
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "");
        int i3 = 27 / 0;
        return layoutInflaterFrom2;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            Messages_gKt();
            int i3 = 49 / 0;
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            Messages_gKt();
        }
        int i4 = WakelockPlusApi + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        this.label = str;
        SomaTextView somaTextView = this.IsEnabledMessage.IsEnabledMessageCompanion;
        String str2 = this.label;
        if (str2 != null) {
            int i2 = WakelockPlusApiCompanion + 73;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(str2)) {
                somaTextView.setText(this.label);
                Intrinsics.checkNotNull(somaTextView);
                SomaTextView somaTextView2 = somaTextView;
                ViewGroup.LayoutParams layoutParams = somaTextView2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                int i4 = WakelockPlusApiCompanion + 85;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 == 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMarginStart(this.labelStartOffset);
                    somaTextView2.setLayoutParams(marginLayoutParams);
                    ViewExtentionKt.FlutterError(somaTextView2);
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams2.setMarginStart(this.labelStartOffset);
                somaTextView2.setLayoutParams(marginLayoutParams2);
                ViewExtentionKt.FlutterError(somaTextView2);
                throw null;
            }
        }
        Intrinsics.checkNotNull(somaTextView);
        ExtentionsKt.FlutterError(somaTextView);
    }

    public final void setItems(List<ShortcutItem> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
        RecyclerView.Adapter adapter = this.IsEnabledMessage.ColorUtilsCompanion.getAdapter();
        CollectionShortcutsAdapter collectionShortcutsAdapter = null;
        if (adapter instanceof CollectionShortcutsAdapter) {
            int i2 = WakelockPlusApi + 29;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                collectionShortcutsAdapter.hashCode();
                throw null;
            }
            collectionShortcutsAdapter = (CollectionShortcutsAdapter) adapter;
        }
        if (collectionShortcutsAdapter != null) {
            int i3 = WakelockPlusApiCompanion + 45;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            collectionShortcutsAdapter.FlutterError(this.items);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0027 A[PHI: r1
      0x0027: PHI (r1v5 br.com.xpinc.commons.xpuzzle.view.databinding.ViewCollectionShortcutsErrorBinding) = 
      (r1v4 br.com.xpinc.commons.xpuzzle.view.databinding.ViewCollectionShortcutsErrorBinding)
      (r1v10 br.com.xpinc.commons.xpuzzle.view.databinding.ViewCollectionShortcutsErrorBinding)
     binds: [B:22:0x0025, B:19:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setErrorMessage(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApiCompanion
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 45
            java.lang.String r3 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            r5.errorMessage = r6
            br.com.xpinc.commons.xpuzzle.view.databinding.ViewCollectionShortcutsErrorBinding r1 = r5.ToggleMessage
            int r4 = r2 / 0
            if (r1 == 0) goto L34
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            r5.errorMessage = r6
            br.com.xpinc.commons.xpuzzle.view.databinding.ViewCollectionShortcutsErrorBinding r1 = r5.ToggleMessage
            if (r1 == 0) goto L34
        L27:
            if (r1 != 0) goto L2d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = 0
        L2d:
            com.xpinc.soma.typography.SomaTextView r1 = r1.FlutterError
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r1.setText(r6)
        L34:
            int r6 = br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApi
            int r6 = r6 + r2
            int r1 = r6 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApiCompanion = r1
            int r6 = r6 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.setErrorMessage(java.lang.String):void");
    }

    public final void setErrorMessageResource(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 7;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.errorMessageResource = i;
        setErrorMessage(getContext().getString(this.errorMessageResource));
        int i5 = WakelockPlusApiCompanion + 39;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setErrorIcon(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 63;
        int i4 = i3 % 128;
        WakelockPlusApiCompanion = i4;
        int i5 = i3 % 2;
        this.errorIcon = i;
        ViewCollectionShortcutsErrorBinding viewCollectionShortcutsErrorBinding = this.ToggleMessage;
        if (viewCollectionShortcutsErrorBinding != null) {
            int i6 = i4 + 107;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            if (viewCollectionShortcutsErrorBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewCollectionShortcutsErrorBinding = null;
            }
            viewCollectionShortcutsErrorBinding.ColorUtilsCompanion.setImageResource(this.errorIcon);
        }
    }

    public final void setErrorIconTint(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 97;
        int i4 = i3 % 128;
        WakelockPlusApi = i4;
        int i5 = i3 % 2;
        this.errorIconTint = i;
        ViewCollectionShortcutsErrorBinding viewCollectionShortcutsErrorBinding = this.ToggleMessage;
        if (viewCollectionShortcutsErrorBinding != null) {
            int i6 = i4 + 111;
            WakelockPlusApiCompanion = i6 % 128;
            Object obj = null;
            if (i6 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            if (viewCollectionShortcutsErrorBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewCollectionShortcutsErrorBinding = null;
            }
            ImageView imageView = viewCollectionShortcutsErrorBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(imageView, i);
        }
    }

    private static final Unit IsEnabledMessage(CollectionShortcutsView collectionShortcutsView, ShortcutItem shortcutItem) {
        AnalyticsUserInteraction userAction;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(collectionShortcutsView, "");
        if (shortcutItem != null) {
            int i2 = WakelockPlusApi + 85;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Function2<? super String, ? super AnalyticsUserInteraction, Unit> function2 = collectionShortcutsView.onItemClicked;
            if (function2 != null) {
                String strIsEnabledMessageCompanion = shortcutItem.IsEnabledMessageCompanion();
                AnalyticsModel analyticsModelColorUtils = shortcutItem.ColorUtils();
                if (analyticsModelColorUtils != null) {
                    int i4 = WakelockPlusApi + 31;
                    WakelockPlusApiCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        userAction = analyticsModelColorUtils.getUserAction();
                        int i5 = 98 / 0;
                    } else {
                        userAction = analyticsModelColorUtils.getUserAction();
                    }
                } else {
                    userAction = null;
                }
                function2.invoke(strIsEnabledMessageCompanion, userAction);
            }
        }
        return Unit.INSTANCE;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        RecyclerView recyclerView = this.IsEnabledMessage.ColorUtilsCompanion;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(new CollectionShortcutsAdapter(null, new Function1() { // from class: br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 33;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    CollectionShortcutsView.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (ShortcutItem) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = CollectionShortcutsView.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (ShortcutItem) obj);
                int i4 = ColorUtils + 75;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        }, 1, 0 == true ? 1 : 0));
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView$setup$1$2
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect p0, View p1, RecyclerView p2, RecyclerView.State p3) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 67;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        Intrinsics.checkNotNullParameter(p0, "");
                        Intrinsics.checkNotNullParameter(p1, "");
                        Intrinsics.checkNotNullParameter(p2, "");
                        Intrinsics.checkNotNullParameter(p3, "");
                        p0.right = this.IsEnabledMessageCompanion.getItemsStartOffset();
                        p2.getChildAdapterPosition(p1);
                        throw null;
                    }
                    Intrinsics.checkNotNullParameter(p0, "");
                    Intrinsics.checkNotNullParameter(p1, "");
                    Intrinsics.checkNotNullParameter(p2, "");
                    Intrinsics.checkNotNullParameter(p3, "");
                    p0.right = this.IsEnabledMessageCompanion.getItemsStartOffset();
                    if (p2.getChildAdapterPosition(p1) == 0) {
                        p0.left = this.IsEnabledMessageCompanion.getItemsStartOffset();
                        int i4 = IsEnabledMessage + 13;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                    }
                }
            });
            int i2 = WakelockPlusApiCompanion + 37;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Messages_gKt() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            com.xpinc.soma.view.StateComponent$State r1 = r5.getCurrentState()
            int[] r2 = br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L40
            int r2 = br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApiCompanion
            int r3 = r2 + 71
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApi = r4
            int r3 = r3 % r0
            r4 = 4
            if (r3 == 0) goto L21
            if (r1 == r4) goto L40
            goto L23
        L21:
            if (r1 == r0) goto L40
        L23:
            r3 = 3
            if (r1 == r3) goto L33
            int r2 = r2 + 57
            int r3 = r2 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApi = r3
            int r2 = r2 % r0
            if (r1 != r4) goto L43
            r5.ColorUtils()
            return
        L33:
            r5.IsEnabledMessage()
            int r1 = br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApi
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            return
        L40:
            r5.ColorUtilsCompanion()
        L43:
            int r1 = br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApiCompanion
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.WakelockPlusApi = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView.Messages_gKt():void");
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        removeAllViews();
        ViewCollectionShortcutsErrorBinding viewCollectionShortcutsErrorBindingColorUtils = ViewCollectionShortcutsErrorBinding.ColorUtils(IsEnabledMessageCompanion(), this);
        this.ToggleMessage = viewCollectionShortcutsErrorBindingColorUtils;
        if (viewCollectionShortcutsErrorBindingColorUtils == null) {
            int i2 = WakelockPlusApi + 61;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewCollectionShortcutsErrorBindingColorUtils = null;
        }
        setCurrentView(viewCollectionShortcutsErrorBindingColorUtils.IsEnabledMessageCompanion());
        setErrorMessage(this.errorMessage);
        setErrorIcon(this.errorIcon);
        setErrorIconTint(this.errorIconTint);
        int i3 = WakelockPlusApiCompanion + 3;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 78 / 0;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        removeAllViews();
        SkeletonCollectionShortcutsBinding skeletonCollectionShortcutsBindingIsEnabledMessage = SkeletonCollectionShortcutsBinding.IsEnabledMessage(IsEnabledMessageCompanion(), this);
        this.ToggleMessageCompanion = skeletonCollectionShortcutsBindingIsEnabledMessage;
        SkeletonCollectionShortcutsBinding skeletonCollectionShortcutsBinding = null;
        if (skeletonCollectionShortcutsBindingIsEnabledMessage == null) {
            int i2 = WakelockPlusApi + 83;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 85;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 % 5;
            }
            skeletonCollectionShortcutsBindingIsEnabledMessage = null;
        }
        setCurrentView(skeletonCollectionShortcutsBindingIsEnabledMessage.ColorUtils());
        String str = this.label;
        if (str != null && !StringsKt.isBlank(str)) {
            SkeletonCollectionShortcutsBinding skeletonCollectionShortcutsBinding2 = this.ToggleMessageCompanion;
            if (skeletonCollectionShortcutsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                skeletonCollectionShortcutsBinding = skeletonCollectionShortcutsBinding2;
            }
            View view = skeletonCollectionShortcutsBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(view, "");
            ViewExtentionKt.FlutterError(view);
            return;
        }
        SkeletonCollectionShortcutsBinding skeletonCollectionShortcutsBinding3 = this.ToggleMessageCompanion;
        if (skeletonCollectionShortcutsBinding3 == null) {
            int i6 = WakelockPlusApi + 101;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i8 = WakelockPlusApi + 95;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            skeletonCollectionShortcutsBinding = skeletonCollectionShortcutsBinding3;
        }
        View view2 = skeletonCollectionShortcutsBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(view2, "");
        ExtentionsKt.FlutterError(view2);
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        removeAllViews();
        ViewCollectionShortcutsBinding viewCollectionShortcutsBindingIsEnabledMessage = ViewCollectionShortcutsBinding.IsEnabledMessage(IsEnabledMessageCompanion(), this);
        this.IsEnabledMessage = viewCollectionShortcutsBindingIsEnabledMessage;
        setCurrentView(viewCollectionShortcutsBindingIsEnabledMessage.FlutterError());
        setLabel(this.label);
        FlutterError();
        setItems(this.items);
        int i4 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(this.FlutterError, R.styleable.IPostMessageServiceStub, this.ColorUtilsCompanion, this.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.itemsStartOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ITrustedWebActivityCallback_Parcel, 0);
        this.itemsEndOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.IPostMessageServiceStubProxy, 0);
        this.labelStartOffset = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ITrustedWebActivityCallbackStubProxy, 0);
        setLabel(typedArrayObtainStyledAttributes.getString(R.styleable.ITrustedWebActivityServiceDefault));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ITrustedWebActivityCallbackDefault);
        if (string == null) {
            int i4 = WakelockPlusApi + 91;
            int i5 = i4 % 128;
            WakelockPlusApiCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 41;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            string = "";
        }
        setErrorMessage(string);
        setErrorIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ITrustedWebActivityCallback, R.drawable.ColorUtilsCompanion));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        setErrorIconTint(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IPostMessageService_Parcel, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtilsCompanion)));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setOnItemClicked(Function2<? super String, ? super AnalyticsUserInteraction, Unit> function2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        this.onItemClicked = function2;
        int i5 = i3 + 115;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setLabelStartOffset(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion;
        int i4 = i3 + 89;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        this.labelStartOffset = i;
        int i6 = i3 + 117;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setItemsStartOffset(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.itemsStartOffset = i;
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setItemsEndOffset(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        this.itemsEndOffset = i;
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Function2<String, AnalyticsUserInteraction, Unit> getOnItemClicked() {
        Function2 function2;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 == 0) {
            int i4 = 5 / 0;
            function2 = this.onItemClicked;
        } else {
            function2 = this.onItemClicked;
        }
        int i5 = i3 + 61;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return function2;
        }
        throw null;
    }

    public final int getLabelStartOffset() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 7;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.labelStartOffset;
        int i6 = i2 + 119;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 49;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getItemsStartOffset() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.itemsStartOffset;
        if (i3 != 0) {
            int i5 = 87 / 0;
        }
        return i4;
    }

    public final int getItemsEndOffset() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.itemsEndOffset;
        int i6 = i3 + 73;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final List<ShortcutItem> getItems() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 43;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        List<ShortcutItem> list = this.items;
        int i5 = i2 + 75;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getErrorMessageResource() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.errorMessageResource;
        }
        throw null;
    }

    public final String getErrorMessage() {
        String str;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 79;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.errorMessage;
            int i4 = 81 / 0;
        } else {
            str = this.errorMessage;
        }
        int i5 = i2 + 53;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getErrorIconTint() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.errorIconTint;
        }
        throw null;
    }

    public final int getErrorIcon() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 109;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.errorIcon;
        int i6 = i2 + 37;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 15;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        View view = this.currentView;
        int i5 = i2 + 31;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return view;
        }
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 109;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i2 + 51;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return state;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionShortcutsView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionShortcutsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 3;
                int i3 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 4 % 4;
                } else {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionShortcutsView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(CollectionShortcutsView collectionShortcutsView, ShortcutItem shortcutItem) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(collectionShortcutsView, shortcutItem);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(collectionShortcutsView, shortcutItem);
        int i3 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }
}
