package br.com.xpinc.mobile.filters.simple;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SearchView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.filters.R;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterChipViewBinding;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.typography.SomaTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001MB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u0018\u001a\u00020\f2\"\u0010\u0017\u001a\u001e\u0012\t\u0012\u00070\u001b¢\u0006\u0002\b\u001c\u0012\t\u0012\u00070\u001d¢\u0006\u0002\b\u001c\u0012\u0004\u0012\u00020\f0\u001a¢\u0006\u0004\b\u0018\u0010\u001eJ\u0013\u0010\u0014\u001a\u00020\f*\u00020\u001fH\u0002¢\u0006\u0004\b\u0014\u0010 R\u0016\u0010\u0012\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\"R.\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0#8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u0010,\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u0010\u000eR*\u00107\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R.\u0010=\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010-\u001a\u0004\b>\u0010/\"\u0004\b?\u00101R*\u0010@\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u00108\u001a\u0004\bA\u0010:\"\u0004\bB\u0010<R*\u0010C\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u00108\u001a\u0004\bC\u0010:\"\u0004\bD\u0010<R:\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010E2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010E8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L"}, d2 = {"Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "stringRes", "", "setError", "(I)V", "ColorUtils", "()V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "FlutterError", "()Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "Landroid/view/View$OnFocusChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnQueryTextFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "Lkotlin/Function2;", "Landroid/view/View;", "Lkotlin/ParameterName;", "", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpSimpleFilterViewBinding;", "Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpSimpleFilterViewBinding;", "Lkotlin/Function1;", "onFilterChanged", "Lkotlin/jvm/functions/Function1;", "getOnFilterChanged", "()Lkotlin/jvm/functions/Function1;", "setOnFilterChanged", "(Lkotlin/jvm/functions/Function1;)V", "", "value", SearchIntents.EXTRA_QUERY, "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", "setQuery", "(Ljava/lang/String;)V", "queryHint", "I", "getQueryHint", "()I", "setQueryHint", "showSearchView", "Z", "getShowSearchView", "()Z", "setShowSearchView", "(Z)V", "hint", "getHint", "setHint", "alwaysExpanded", "getAlwaysExpanded", "setAlwaysExpanded", "isSingleSelection", "setSingleSelection", "", "Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterItemVO;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpSimpleFilterView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SomaxpSimpleFilterViewBinding ColorUtilsCompanion;
    private boolean alwaysExpanded;
    private String hint;
    private boolean isSingleSelection;
    private List<SomaXpSimpleFilterItemVO> items;
    private Function1<? super SomaXpSimpleFilterResultVO, Unit> onFilterChanged;
    private String query;
    private int queryHint;
    private boolean showSearchView;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = ~(i7 | i2);
        int i9 = (~(i7 | i)) | i8 | (~(i2 | i));
        int i10 = (~(i7 | (~i))) | i8;
        int i11 = (~(i | i5)) | (~((~i2) | i5));
        int i12 = i5 + i2 + i4 + (929125522 * i3) + (1849324972 * i6);
        int i13 = i12 * i12;
        int i14 = (1419820811 * i5) + 1146290176 + ((-1462591364) * i2) + (i9 * 470851707) + (470851707 * i10) + ((-470851707) * i11) + ((-1933443072) * i4) + ((-291241984) * i3) + (1012400128 * i6) + ((-1810169856) * i13);
        int i15 = ((i5 * (-2058557531)) - 518432259) + (i2 * (-2058559676)) + (i9 * (-715)) + (i10 * (-715)) + (i11 * 715) + (i4 * (-2058558961)) + (i3 * 548722830) + (i6 * 1549712660) + (i13 * (-2087387136));
        int i16 = i14 + (i15 * i15 * (-343605248));
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    public static final /* synthetic */ SomaxpSimpleFilterViewBinding ColorUtils(SomaXpSimpleFilterView somaXpSimpleFilterView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        SomaxpSimpleFilterViewBinding somaxpSimpleFilterViewBinding = somaXpSimpleFilterView.ColorUtilsCompanion;
        if (i4 == 0) {
            int i5 = 45 / 0;
        }
        int i6 = i3 + 37;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return somaxpSimpleFilterViewBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ SomaXpSimpleFilterResultVO IsEnabledMessageCompanion(SomaXpSimpleFilterView somaXpSimpleFilterView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVOFlutterError = somaXpSimpleFilterView.FlutterError();
        int i4 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaXpSimpleFilterResultVOFlutterError;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpSimpleFilterView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i3 & 2) != 0 ? null : attributeSet;
        if ((i3 & 4) != 0) {
            int i4 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            i = 0;
        }
        if ((i3 & 8) != 0) {
            int i7 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpSimpleFilterView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaxpSimpleFilterViewBinding somaxpSimpleFilterViewBindingColorUtilsCompanion = SomaxpSimpleFilterViewBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaxpSimpleFilterViewBindingColorUtilsCompanion, "");
        this.ColorUtilsCompanion = somaxpSimpleFilterViewBindingColorUtilsCompanion;
        this.onFilterChanged = new Function1() { // from class: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessage = SomaXpSimpleFilterView.IsEnabledMessage((SomaXpSimpleFilterResultVO) obj);
                if (i5 == 0) {
                    int i6 = 95 / 0;
                }
                int i7 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        this.queryHint = R.string.WakelockPlusApi;
        this.showSearchView = true;
        this.alwaysExpanded = true;
        this.items = CollectionsKt.emptyList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatResultReceiverWrapper1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setQuery(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompat));
        setHint(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatResultReceiverWrapper));
        setAlwaysExpanded(typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlaybackStateCompatActions, false));
        setSingleSelection(typedArrayObtainStyledAttributes.getBoolean(R.styleable.PlaybackStateCompat1, false));
        typedArrayObtainStyledAttributes.recycle();
        IsEnabledMessageCompanion();
    }

    private static final Unit FlutterError(SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpSimpleFilterResultVO, "");
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void setQuery(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.query = str;
        if (str != null) {
            int i5 = i2 + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            if (!(!StringsKt.isBlank(str))) {
                str = null;
            }
            if (str != null) {
                int i7 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                this.ColorUtilsCompanion.FlutterError.setQuery(this.query, false);
                this.ColorUtilsCompanion.FlutterError.setIconified(false);
                this.ColorUtilsCompanion.FlutterError.clearFocus();
            }
        }
        int i9 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
    }

    public final void setQueryHint(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            this.queryHint = i;
            this.ColorUtilsCompanion.FlutterError.setQueryHint(getContext().getString(i));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.queryHint = i;
        this.ColorUtilsCompanion.FlutterError.setQueryHint(getContext().getString(i));
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
    }

    public final void setHint(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.hint = str;
        this.ColorUtilsCompanion.FlutterError.setQueryHint(str);
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
    }

    public final void setAlwaysExpanded(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.alwaysExpanded = z;
        this.ColorUtilsCompanion.FlutterError.setIconifiedByDefault(!this.alwaysExpanded);
        if (!z) {
            SearchView searchView = this.ColorUtilsCompanion.FlutterError;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            searchView.setMaxWidth((int) ExtentionsKt.FlutterError(context, R.dimen.ColorUtils));
            return;
        }
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.ColorUtilsCompanion.FlutterError.clearFocus();
        this.ColorUtilsCompanion.FlutterError.setMaxWidth(Integer.MAX_VALUE);
    }

    public final void setSingleSelection(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.isSingleSelection = z;
        this.ColorUtilsCompanion.ColorUtilsCompanion.setSingleSelection(z);
        int i4 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setItems(List<SomaXpSimpleFilterItemVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.items = list;
            ColorUtilsCompanion();
        } else {
            this.items = list;
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setError(int stringRes) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.FlutterError.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.IsEnabledMessageCompanion));
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtils;
        somaTextView.setText(somaTextView.getContext().getResources().getString(stringRes));
        somaTextView.setVisibility(0);
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.FlutterError.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.ColorUtilsCompanion));
        SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtils;
        somaTextView.setText((CharSequence) null);
        somaTextView.setVisibility(8);
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(SomaXpSimpleFilterView somaXpSimpleFilterView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpSimpleFilterView, "");
            FlutterError((ViewGroup) somaXpSimpleFilterView);
        } else {
            Intrinsics.checkNotNullParameter(somaXpSimpleFilterView, "");
            FlutterError((ViewGroup) somaXpSimpleFilterView);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final boolean WakelockPlusApi(SomaXpSimpleFilterView somaXpSimpleFilterView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpSimpleFilterView, "");
        FlutterError((ViewGroup) somaXpSimpleFilterView);
        int i4 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.ColorUtilsCompanion.FlutterError.setOnSearchClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaXpSimpleFilterView.IsEnabledMessageCompanion(this.FlutterError, view);
                int i5 = ColorUtilsCompanion + 53;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 98 / 0;
                }
            }
        });
        this.ColorUtilsCompanion.FlutterError.setOnCloseListener(new SearchView.OnCloseListener() { // from class: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // androidx.appcompat.widget.SearchView.OnCloseListener
            public final boolean FlutterError() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ((Boolean) SomaXpSimpleFilterView.IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1953179971, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1953179973, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage})).booleanValue();
                    throw null;
                }
                boolean zBooleanValue = ((Boolean) SomaXpSimpleFilterView.IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1953179971, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1953179973, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage})).booleanValue();
                int i4 = IsEnabledMessageCompanion + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return zBooleanValue;
            }
        });
        this.ColorUtilsCompanion.FlutterError.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView$setupSearchView$3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public final boolean IsEnabledMessageCompanion(String p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                this.ColorUtilsCompanion.getOnFilterChanged().invoke(SomaXpSimpleFilterView.IsEnabledMessageCompanion(this.ColorUtilsCompanion));
                int i5 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return true;
                }
                throw null;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public final boolean ColorUtilsCompanion(String p0) {
                InputMethodManager inputMethodManager;
                int i2 = 2 % 2;
                this.ColorUtilsCompanion.getOnFilterChanged().invoke(SomaXpSimpleFilterView.IsEnabledMessageCompanion(this.ColorUtilsCompanion));
                Object systemService = this.ColorUtilsCompanion.getContext().getSystemService("input_method");
                Object obj = null;
                if (systemService instanceof InputMethodManager) {
                    inputMethodManager = (InputMethodManager) systemService;
                } else {
                    int i3 = IsEnabledMessage + 55;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    inputMethodManager = null;
                }
                if (inputMethodManager != null) {
                    int i5 = IsEnabledMessageCompanion + 37;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        inputMethodManager.hideSoftInputFromWindow(SomaXpSimpleFilterView.ColorUtils(this.ColorUtilsCompanion).FlutterError.getWindowToken(), 1);
                    } else {
                        inputMethodManager.hideSoftInputFromWindow(SomaXpSimpleFilterView.ColorUtils(this.ColorUtilsCompanion).FlutterError.getWindowToken(), 0);
                    }
                }
                int i6 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return true;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(SomaXpSimpleFilterView somaXpSimpleFilterView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpSimpleFilterView, "");
        somaXpSimpleFilterView.onFilterChanged.invoke(somaXpSimpleFilterView.FlutterError());
        int i4 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion() {
        ArrayList arrayList;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<SomaXpSimpleFilterItemVO> list = this.items;
        if (list != null) {
            List<SomaXpSimpleFilterItemVO> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (SomaXpSimpleFilterItemVO somaXpSimpleFilterItemVO : list2) {
                SomaxpSimpleFilterChipViewBinding somaxpSimpleFilterChipViewBindingIsEnabledMessage = SomaxpSimpleFilterChipViewBinding.IsEnabledMessage(LayoutInflater.from(getContext()), this.ColorUtilsCompanion.ColorUtilsCompanion);
                Intrinsics.checkNotNullExpressionValue(somaxpSimpleFilterChipViewBindingIsEnabledMessage, "");
                setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView$$ExternalSyntheticLambda4
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = 2 % 2;
                        int i5 = FlutterError + 121;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        SomaXpSimpleFilterView.FlutterError(this.IsEnabledMessageCompanion, view);
                        int i7 = IsEnabledMessage + 31;
                        FlutterError = i7 % 128;
                        if (i7 % 2 == 0) {
                            return;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                });
                somaxpSimpleFilterChipViewBindingIsEnabledMessage.IsEnabledMessage.setText(somaXpSimpleFilterItemVO.getLabel());
                somaxpSimpleFilterChipViewBindingIsEnabledMessage.IsEnabledMessage.setTag(somaXpSimpleFilterItemVO);
                somaxpSimpleFilterChipViewBindingIsEnabledMessage.IsEnabledMessage.setChecked(somaXpSimpleFilterItemVO.getStartChecked());
                setId(View.generateViewId());
                arrayList2.add(somaxpSimpleFilterChipViewBindingIsEnabledMessage);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int i4 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                this.ColorUtilsCompanion.ColorUtilsCompanion.addView(((SomaxpSimpleFilterChipViewBinding) it.next()).ColorUtils());
            }
        }
        int i6 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 22 / 0;
        }
    }

    private final SomaXpSimpleFilterResultVO FlutterError() {
        int i = 2 % 2;
        String string = this.ColorUtilsCompanion.FlutterError.getQuery().toString();
        ChipGroup chipGroup = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(chipGroup, "");
        Sequence sequenceFilter = SequencesKt.filter(ViewGroupKt.IsEnabledMessageCompanion(chipGroup), new Function1<Object, Boolean>() { // from class: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView$createFilterResult$$inlined$filterIsInstance$1
            private static int $ColorUtils = 0;
            private static int $ColorUtilsCompanion = 1;
            private static int $FlutterError = 1;
            private static int $IsEnabledMessageCompanion;

            public final Boolean ColorUtilsCompanion(Object obj) {
                int i2 = 2 % 2;
                int i3 = $IsEnabledMessageCompanion + 71;
                $FlutterError = i3 % 128;
                boolean z = obj instanceof Chip;
                if (i3 % 2 != 0) {
                    return Boolean.valueOf(z);
                }
                Boolean.valueOf(z);
                throw null;
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = $IsEnabledMessageCompanion + 69;
                $FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    ColorUtilsCompanion(obj);
                    throw null;
                }
                Boolean boolColorUtilsCompanion = ColorUtilsCompanion(obj);
                int i4 = $IsEnabledMessageCompanion + 71;
                $FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return boolColorUtilsCompanion;
            }

            static {
                int i2 = $ColorUtils + 87;
                $ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNull(sequenceFilter, "");
        SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO = new SomaXpSimpleFilterResultVO(SequencesKt.toList(SequencesKt.mapNotNull(SequencesKt.filter(sequenceFilter, new Function1() { // from class: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(SomaXpSimpleFilterView.FlutterError((Chip) obj));
                if (i4 == 0) {
                    int i5 = 46 / 0;
                }
                int i6 = ColorUtilsCompanion + 57;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    return boolValueOf;
                }
                throw null;
            }
        }), new Function1() { // from class: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaXpSimpleFilterItemVO somaXpSimpleFilterItemVOIsEnabledMessage = SomaXpSimpleFilterView.IsEnabledMessage((Chip) obj);
                int i5 = FlutterError + 27;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return somaXpSimpleFilterItemVOIsEnabledMessage;
            }
        })), string);
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return somaXpSimpleFilterResultVO;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Chip chip = (Chip) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(chip, "");
            return Boolean.valueOf(chip.isChecked());
        }
        Intrinsics.checkNotNullParameter(chip, "");
        chip.isChecked();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x001e, code lost:
    
        if ((r4 instanceof br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002a, code lost:
    
        if ((r4 instanceof br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002c, code lost:
    
        r1 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.ColorUtilsCompanion + 79;
        br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0035, code lost:
    
        if ((r1 % 2) != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x003b, code lost:
    
        r4 = (br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO) r4;
        r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0040, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0041, code lost:
    
        r4 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.ColorUtilsCompanion + 51;
        br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.IsEnabledMessage = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
        return (br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO) r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO ColorUtilsCompanion(com.google.android.material.chip.Chip r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.ColorUtilsCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.lang.Object r4 = r4.getTag()
            boolean r1 = r4 instanceof br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO
            r2 = 81
            int r2 = r2 / 0
            if (r1 == 0) goto L41
            goto L2c
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.lang.Object r4 = r4.getTag()
            boolean r1 = r4 instanceof br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO
            if (r1 == 0) goto L41
        L2c:
            int r1 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.ColorUtilsCompanion
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L3b
            r3 = r4
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO r3 = (br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO) r3
            goto L4a
        L3b:
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO r4 = (br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO) r4
            r3.hashCode()
            throw r3
        L41:
            int r4 = br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.ColorUtilsCompanion
            int r4 = r4 + 51
            int r1 = r4 % 128
            br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.IsEnabledMessage = r1
            int r4 = r4 % r0
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView.ColorUtilsCompanion(com.google.android.material.chip.Chip):br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterItemVO");
    }

    public final void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(onFocusChangeListener, "");
            this.ColorUtilsCompanion.FlutterError.setOnQueryTextFocusChangeListener(onFocusChangeListener);
            throw null;
        }
        Intrinsics.checkNotNullParameter(onFocusChangeListener, "");
        this.ColorUtilsCompanion.FlutterError.setOnQueryTextFocusChangeListener(onFocusChangeListener);
        int i3 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 37 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function2 function2 = (Function2) objArr[0];
        View view = (View) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function2, "");
            function2.invoke(view, Boolean.valueOf(zBooleanValue));
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function2, "");
        function2.invoke(view, Boolean.valueOf(zBooleanValue));
        int i3 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final void setOnQueryTextFocusChangeListener(final Function2<? super View, ? super Boolean, Unit> function2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function2, "");
        this.ColorUtilsCompanion.FlutterError.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 115;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SomaXpSimpleFilterView.FlutterError(function2, view, z);
                int i5 = FlutterError + 107;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static void FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        ChangeBounds changeBounds = new ChangeBounds();
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.IsEnabledMessageCompanion(changeBounds);
        transitionSet.IsEnabledMessageCompanion(new Fade(1));
        TransitionManager.ColorUtils(viewGroup, transitionSet);
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setShowSearchView(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.showSearchView = z;
            Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.FlutterError, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.showSearchView = z;
        SearchView searchView = this.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(searchView, "");
        searchView.setVisibility(z ? 0 : 8);
        int i3 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 96 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpSimpleFilterView somaXpSimpleFilterView = (SomaXpSimpleFilterView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(somaXpSimpleFilterView);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 6 / 0;
            }
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpSimpleFilterView somaXpSimpleFilterView = (SomaXpSimpleFilterView) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApi = WakelockPlusApi(somaXpSimpleFilterView);
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(zWakelockPlusApi);
        }
        int i5 = 11 / 0;
        return Boolean.valueOf(zWakelockPlusApi);
    }

    public final void setOnFilterChanged(Function1<? super SomaXpSimpleFilterResultVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onFilterChanged = function1;
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        int i5 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isSingleSelection() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isSingleSelection;
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 13 / 0;
        }
        return z;
    }

    public final boolean getShowSearchView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showSearchView;
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getQueryHint() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.queryHint;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final String getQuery() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.query;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Function1<SomaXpSimpleFilterResultVO, Unit> getOnFilterChanged() {
        Function1 function1;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 55 / 0;
            function1 = this.onFilterChanged;
        } else {
            function1 = this.onFilterChanged;
        }
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    public final List<SomaXpSimpleFilterItemVO> getItems() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<SomaXpSimpleFilterItemVO> list = this.items;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHint() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hint;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getAlwaysExpanded() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.alwaysExpanded;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    private static final void IsEnabledMessageCompanion(Function2 function2, View view, boolean z) {
        IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 2126558491, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -2126558490, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{function2, view, Boolean.valueOf(z)});
    }

    private static /* synthetic */ void IsEnabledMessage(SomaXpSimpleFilterView somaXpSimpleFilterView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(somaXpSimpleFilterView);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final boolean ColorUtils(Chip chip) {
        return ((Boolean) IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 405538569, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -405538569, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{chip})).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpSimpleFilterView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpSimpleFilterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpSimpleFilterView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ColorUtils + 67;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ boolean FlutterError(Chip chip) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 405538569, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -405538569, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{chip})).booleanValue();
        int i4 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return zBooleanValue;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpSimpleFilterView somaXpSimpleFilterView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 652254275, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -652254272, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{somaXpSimpleFilterView, view});
        int i4 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(SomaXpSimpleFilterView somaXpSimpleFilterView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(somaXpSimpleFilterView, view);
        int i4 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
    }

    public static /* synthetic */ void FlutterError(Function2 function2, View view, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 2126558491, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -2126558490, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{function2, view, Boolean.valueOf(z)});
        } else {
            IsEnabledMessage(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 2126558491, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -2126558490, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{function2, view, Boolean.valueOf(z)});
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(somaXpSimpleFilterResultVO);
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaXpSimpleFilterItemVO IsEnabledMessage(Chip chip) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaXpSimpleFilterItemVO somaXpSimpleFilterItemVOColorUtilsCompanion = ColorUtilsCompanion(chip);
        int i4 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaXpSimpleFilterItemVOColorUtilsCompanion;
    }
}
