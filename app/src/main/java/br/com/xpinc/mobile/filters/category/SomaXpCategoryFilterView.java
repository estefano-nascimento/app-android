package br.com.xpinc.mobile.filters.category;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.transition.ChangeBounds;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable;
import br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet;
import br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheetBuilder;
import br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheetBuilderKt;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.filters.R;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.measurement.internal.zzga;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.xpinc.soma.tooltip.HorizontalArrowPosition;
import com.xpinc.soma.tooltip.SomaTooltip;
import com.xpinc.soma.tooltip.VerticalPosition;
import com.xpinc.soma.utils.ContextExtensionKt;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0002\u008b\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010]\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u001bJ\u0006\u0010_\u001a\u00020\u0012J\u0006\u0010`\u001a\u00020\u0012J\u0006\u0010a\u001a\u00020\u0012J\u0006\u0010b\u001a\u00020\u0012J\u000e\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020\u001bJ\b\u0010f\u001a\u00020\u0012H\u0002J\b\u0010g\u001a\u00020\u0012H\u0002J\u0014\u0010h\u001a\u00020\u00122\f\u0010i\u001a\b\u0012\u0004\u0012\u00020j0VJ\u0018\u0010k\u001a\u00020\u00122\u0006\u0010l\u001a\u00020\u000e2\u0006\u0010m\u001a\u00020WH\u0002J\u0010\u0010n\u001a\u00020N2\u0006\u0010m\u001a\u00020WH\u0002J\b\u0010o\u001a\u000208H\u0002J\b\u0010p\u001a\u00020\u0012H\u0002J\u0010\u0010o\u001a\u00020\u00122\u0006\u0010q\u001a\u00020\u0007H\u0002J\u0006\u0010r\u001a\u00020\u0012J\u0016\u0010s\u001a\u00020\u00122\f\u0010t\u001a\b\u0012\u0004\u0012\u00020W0VH\u0002J&\u0010u\u001a\u00020\u00122\f\u0010t\u001a\b\u0012\u0004\u0012\u00020W0V2\u000e\u0010v\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010VH\u0002J$\u0010w\u001a\u00020\u00122\f\u0010t\u001a\b\u0012\u0004\u0012\u00020W0V2\u000e\u0010v\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010VJ\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0014\u0010x\u001a\u00020\u00122\f\u0010y\u001a\b\u0012\u0004\u0012\u00020j0VJ\u0006\u0010z\u001a\u00020\u0012J\b\u0010{\u001a\u00020\u0012H\u0002J\u001c\u0010|\u001a\u00020\u00122\b\u0010l\u001a\u0004\u0018\u00010\u000e2\b\u0010}\u001a\u0004\u0018\u00010WH\u0002J\b\u0010~\u001a\u00020\u0012H\u0002J\b\u0010\u007f\u001a\u00020\u0012H\u0002J\u0007\u0010\u0080\u0001\u001a\u00020\u0012J\u0007\u0010\u0081\u0001\u001a\u00020\u0012J\u0007\u0010\u0082\u0001\u001a\u00020\u0012J\u001a\u0010\u0083\u0001\u001a\u00020\u00112\u000f\b\u0002\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020W0VH\u0002J\u000e\u0010\u0085\u0001\u001a\u00020\u0012*\u00030\u0086\u0001H\u0002J\f\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0002J\u001a\u0010\u0089\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0V0\u008a\u0001R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R&\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R(\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00120\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R&\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00120\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010\u0016R&\u00100\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00120\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0014\"\u0004\b3\u0010\u0016R\"\u00104\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010'\"\u0004\b6\u0010)R\u001b\u00107\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b9\u0010:R\u001a\u0010=\u001a\u00020>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR(\u0010D\u001a\u0004\u0018\u00010\u001b2\b\u0010C\u001a\u0004\u0018\u00010\u001b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR&\u0010I\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00078\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010O\u001a\u00020N2\u0006\u0010C\u001a\u00020N@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010T\u001a\u00020N2\u0006\u0010C\u001a\u00020N@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010Q\"\u0004\bU\u0010SR0\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020W0V@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\¨\u0006\u008c\u0001"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpSimpleFilterViewBinding;", "filtersChipView", "Lcom/google/android/material/chip/Chip;", "onFilterChanged", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterResultVO;", "", "getOnFilterChanged", "()Lkotlin/jvm/functions/Function1;", "setOnFilterChanged", "(Lkotlin/jvm/functions/Function1;)V", "onFilterApplied", "getOnFilterApplied", "setOnFilterApplied", "onQueryChanged", "", "getOnQueryChanged", "setOnQueryChanged", "queryChangedPublisher", "Lio/reactivex/subjects/PublishSubject;", "queryChangedObservable", "Lio/reactivex/Observable;", "getQueryChangedObservable", "()Lio/reactivex/Observable;", "onSearchClick", "Lkotlin/Function0;", "getOnSearchClick", "()Lkotlin/jvm/functions/Function0;", "setOnSearchClick", "(Lkotlin/jvm/functions/Function0;)V", "onCompleteFilterClick", "getOnCompleteFilterClick", "setOnCompleteFilterClick", "onPartialFilterClick", "getOnPartialFilterClick", "setOnPartialFilterClick", "onCustomFilterClick", "", "getOnCustomFilterClick", "setOnCustomFilterClick", "completeFilterAction", "getCompleteFilterAction", "setCompleteFilterAction", "badgeDrawable", "Lbr/com/xpinc/mobile/filters/category/badge/SomaXpFilterBadgeDrawable;", "getBadgeDrawable", "()Lbr/com/xpinc/mobile/filters/category/badge/SomaXpFilterBadgeDrawable;", "badgeDrawable$delegate", "Lkotlin/Lazy;", "filterChipPosition", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterView$FilterChipPosition;", "getFilterChipPosition", "()Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterView$FilterChipPosition;", "setFilterChipPosition", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterView$FilterChipPosition;)V", "value", SearchIntents.EXTRA_QUERY, "getQuery", "()Ljava/lang/String;", "setQuery", "(Ljava/lang/String;)V", "queryHint", "getQueryHint", "()I", "setQueryHint", "(I)V", "", "showSearchView", "getShowSearchView", "()Z", "setShowSearchView", "(Z)V", "isSingleSelection", "setSingleSelection", "", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "categoryFilterVOS", "getCategoryFilterVOS", "()Ljava/util/List;", "setCategoryFilterVOS", "(Ljava/util/List;)V", "bottomSheetButtonUpdateText", "text", "bottomSheetButtonShowLoading", "bottomSheetButtonHideLoading", "bottomSheetButtonEnable", "bottomSheetButtonDisable", "getFirstCutomFilterTooltip", "Lcom/xpinc/soma/tooltip/SomaTooltip;", "textTooltip", "setupSearchView", "createGroupChipsView", "addCustomFilter", "customFilters", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategorySingleQuickFilterVO;", "updateChipLabel", "chipView", "groupVO", "hasOnlyOneOptionSelected", "createBadge", "createFiltersChipView", "number", "clearAll", "openFiltersBottomSheet", "filtersVO", "updateFilters", "filtersVOChanged", "applyFilters", "updateCustomFilterChipsViews", "changedFilters", "clearCustomFilters", "updateGroupChipsViews", "showBadgeIfNecessary", "tagGroupVO", "updateFiltersChip", "insertFilterChip", "clearAndCloseSearch", "clearSearch", "expandSearchView", "createResult", "somaXpCategoryFilterVOS", "delayTransition", "Landroid/view/ViewGroup;", "getActiveBottomSheet", "Lbr/com/xpinc/mobile/filters/category/bottomsheets/SomaXpFilterBottomSheet;", "getResultAsQueryMap", "", "FilterChipPosition", "filters_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCategoryFilterView extends FrameLayout {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private Chip ColorUtils;
    private final PublishSubject<String> ColorUtilsCompanion;
    private final SomaxpSimpleFilterViewBinding FlutterError;
    private final Lazy IsEnabledMessage;
    private final Observable<String> IsEnabledMessageCompanion;
    private List<SomaXpCategoryFilterVO> categoryFilterVOS;
    private Function0<Unit> completeFilterAction;
    private FilterChipPosition filterChipPosition;
    private boolean isSingleSelection;
    private Function0<Unit> onCompleteFilterClick;
    private Function1<Object, Unit> onCustomFilterClick;
    private Function1<? super SomaXpCategoryFilterResultVO, Unit> onFilterApplied;
    private Function1<? super SomaXpCategoryFilterResultVO, Unit> onFilterChanged;
    private Function1<? super String, Unit> onPartialFilterClick;
    private Function1<? super String, Unit> onQueryChanged;
    private Function0<Unit> onSearchClick;
    private String query;
    private int queryHint;
    private boolean showSearchView;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i6;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i6 | i4 | i5);
        int i13 = i11 | i12;
        int i14 = i10 | i4;
        int i15 = i4 + i5 + i2 + (112060874 * i3) + ((-1891258303) * i);
        int i16 = i15 * i15;
        int i17 = (i4 * 1286644997) + 1783103488 + (1286644997 * i5) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i2) + ((-1427111936) * i3) + (1712848896 * i) + (159514624 * i16);
        int i18 = ((i4 * (-1669307009)) - 1771304782) + (i5 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i2 * (-1669306445)) + (i3 * (-1582645698)) + (i * (-198941581)) + (i16 * (-203030528));
        switch (i17 + (i18 * i18 * (-2008154112))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                return WakelockPlusApi(objArr);
            case 10:
                return WakelockPlusApiCodec(objArr);
            case 11:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 12:
                return WakelockPlusApiCompanioncodec2(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCategoryFilterView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ToggleMessage + 57;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? 0 : i;
        if ((i3 & 8) != 0) {
            int i6 = ToggleMessage + 99;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = somaXpCategoryFilterView.ColorUtilsCompanion;
        if (i3 != 0) {
            return publishSubject;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCategoryFilterView(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaxpSimpleFilterViewBinding somaxpSimpleFilterViewBindingColorUtilsCompanion = SomaxpSimpleFilterViewBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaxpSimpleFilterViewBindingColorUtilsCompanion, "");
        this.FlutterError = somaxpSimpleFilterViewBindingColorUtilsCompanion;
        this.onFilterChanged = new Function1() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessageCompanion = SomaXpCategoryFilterView.IsEnabledMessageCompanion((SomaXpCategoryFilterResultVO) obj);
                int i6 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        this.onFilterApplied = new Function1() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda15
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 125;
                FlutterError = i4 % 128;
                SomaXpCategoryFilterResultVO somaXpCategoryFilterResultVO = (SomaXpCategoryFilterResultVO) obj;
                if (i4 % 2 != 0) {
                    return SomaXpCategoryFilterView.IsEnabledMessage(somaXpCategoryFilterResultVO);
                }
                SomaXpCategoryFilterView.IsEnabledMessage(somaXpCategoryFilterResultVO);
                throw null;
            }
        };
        this.onQueryChanged = new Function1() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda16
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtilsCompanion = SomaXpCategoryFilterView.ColorUtilsCompanion();
                int i6 = IsEnabledMessageCompanion + 115;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        };
        PublishSubject<String> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        this.ColorUtilsCompanion = publishSubjectIsEnabledMessage;
        this.IsEnabledMessageCompanion = publishSubjectIsEnabledMessage;
        this.onSearchClick = new Function0() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda17
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 3;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Unit unitIsEnabledMessageCompanion = SomaXpCategoryFilterView.IsEnabledMessageCompanion();
                int i6 = IsEnabledMessage + 25;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        this.onCompleteFilterClick = new Function0() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda18
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 75;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtils = SomaXpCategoryFilterView.ColorUtils();
                int i6 = ColorUtils + 69;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        this.onPartialFilterClick = new Function1() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 117;
                IsEnabledMessage = i4 % 128;
                String str = (String) obj;
                if (i4 % 2 == 0) {
                    return SomaXpCategoryFilterView.IsEnabledMessage(str);
                }
                SomaXpCategoryFilterView.IsEnabledMessage(str);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        this.onCustomFilterClick = new Function1() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 69;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Unit unitColorUtilsCompanion = SomaXpCategoryFilterView.ColorUtilsCompanion(obj);
                int i6 = FlutterError + 109;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitColorUtilsCompanion;
            }
        };
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 9;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawableIsEnabledMessage = SomaXpCategoryFilterView.IsEnabledMessage(context);
                int i6 = FlutterError + 53;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return somaXpFilterBadgeDrawableIsEnabledMessage;
            }
        });
        this.filterChipPosition = FilterChipPosition.ColorUtilsCompanion;
        this.queryHint = R.string.WakelockPlusApi;
        this.showSearchView = true;
        this.categoryFilterVOS = CollectionsKt.emptyList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatQueueItemApi21Impl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatToken);
        if (string != null) {
            setQuery(string);
            int i3 = ToggleMessage + 53;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ParcelableVolumeInfo);
        if (string2 != null) {
            somaxpSimpleFilterViewBindingColorUtilsCompanion.FlutterError.setQueryHint(string2);
        }
        typedArrayObtainStyledAttributes.recycle();
        FlutterError(new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -932429759, 932429766, zzga.ColorUtils());
        IsEnabledMessage();
        int i6 = ToggleMessageCompanion + 59;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 50 / 0;
        }
    }

    private static final Unit FlutterError(SomaXpCategoryFilterResultVO somaXpCategoryFilterResultVO) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterResultVO, "");
            unit = Unit.INSTANCE;
            int i3 = 63 / 0;
        } else {
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterResultVO, "");
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessageCompanion + 37;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtils(SomaXpCategoryFilterResultVO somaXpCategoryFilterResultVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterResultVO, "");
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterResultVO, "");
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 121;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 35 / 0;
        }
        return unit2;
    }

    private static final Unit WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 61;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 51;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 3;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 103;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Object obj = objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(obj, "");
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final SomaXpFilterBadgeDrawable ToggleMessage() {
        SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            somaXpFilterBadgeDrawable = (SomaXpFilterBadgeDrawable) this.IsEnabledMessage.getValue();
            int i3 = 31 / 0;
        } else {
            somaXpFilterBadgeDrawable = (SomaXpFilterBadgeDrawable) this.IsEnabledMessage.getValue();
        }
        int i4 = ToggleMessage + 33;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaXpFilterBadgeDrawable;
    }

    private static final SomaXpFilterBadgeDrawable IsEnabledMessageCompanion(Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable = new SomaXpFilterBadgeDrawable(context, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtilsCompanion), R.style.IsEnabledMessageCompanion);
        int i2 = ToggleMessageCompanion + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return somaXpFilterBadgeDrawable;
    }

    public final void setQuery(String str) {
        int i = 2 % 2;
        this.query = str;
        if (str != null) {
            if (!(!StringsKt.isBlank(str))) {
                int i2 = ToggleMessage + 79;
                ToggleMessageCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                str = null;
            }
            if (str != null) {
                this.FlutterError.FlutterError.setQuery(this.query, false);
                this.FlutterError.FlutterError.setIconified(false);
                this.FlutterError.FlutterError.clearFocus();
            }
        }
        int i3 = ToggleMessage + 85;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setQueryHint(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 21;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.queryHint = i;
            this.FlutterError.FlutterError.setQueryHint(getContext().getString(i));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.queryHint = i;
        this.FlutterError.FlutterError.setQueryHint(getContext().getString(i));
        int i4 = ToggleMessageCompanion + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
    }

    public final void setSingleSelection(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.isSingleSelection = z;
            this.FlutterError.ColorUtilsCompanion.setSingleSelection(z);
            throw null;
        }
        this.isSingleSelection = z;
        this.FlutterError.ColorUtilsCompanion.setSingleSelection(z);
        int i3 = ToggleMessage + 123;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void setCategoryFilterVOS(List<SomaXpCategoryFilterVO> list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.categoryFilterVOS = list;
            WakelockPlusApi();
            _BOUNDARY();
            ArtificialStackFrames();
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            this.categoryFilterVOS = list;
            WakelockPlusApi();
            _BOUNDARY();
            ArtificialStackFrames();
        }
        int i4 = ToggleMessageCompanion + 37;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
    }

    private static final Unit ColorUtils(String str, float f, float f2, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaTooltip, "");
        HorizontalArrowPosition horizontalArrowPosition = HorizontalArrowPosition.ColorUtils;
        Intrinsics.checkNotNullParameter(horizontalArrowPosition, "");
        somaTooltip.WakelockPlusApi = horizontalArrowPosition;
        VerticalPosition verticalPosition = VerticalPosition.IsEnabledMessage;
        Intrinsics.checkNotNullParameter(verticalPosition, "");
        somaTooltip.IsEnabledMessage = verticalPosition;
        somaTooltip.WakelockPlusApiCompanion = 4;
        somaTooltip.IsEnabledMessage(str);
        somaTooltip.ICustomTabsCallbackDefault = Float.valueOf(f);
        somaTooltip._BOUNDARY = Float.valueOf(f2);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 35;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        ColorUtilsCompanion((ViewGroup) somaXpCategoryFilterView);
        somaXpCategoryFilterView.onSearchClick.invoke();
        int i4 = ToggleMessage + 51;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        somaXpCategoryFilterView.onSearchClick.invoke();
        int i4 = ToggleMessageCompanion + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final boolean ToggleMessageCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        ColorUtilsCompanion((ViewGroup) somaXpCategoryFilterView);
        int i4 = ToggleMessage + 31;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        final SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[0];
        int i = 2 % 2;
        somaXpCategoryFilterView.FlutterError.FlutterError.setOnSearchClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    SomaXpCategoryFilterView.IsEnabledMessage(this.IsEnabledMessage, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SomaXpCategoryFilterView.IsEnabledMessage(this.IsEnabledMessage, view);
                int i4 = FlutterError + 13;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        somaXpCategoryFilterView.FlutterError.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                ColorUtilsCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    SomaXpCategoryFilterView.FlutterError(this.IsEnabledMessage, view);
                    obj.hashCode();
                    throw null;
                }
                SomaXpCategoryFilterView.FlutterError(this.IsEnabledMessage, view);
                int i4 = ColorUtilsCompanion + 41;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        somaXpCategoryFilterView.FlutterError.FlutterError.setOnCloseListener(new SearchView.OnCloseListener() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // androidx.appcompat.widget.SearchView.OnCloseListener
            public final boolean FlutterError() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                boolean zIsEnabledMessage = SomaXpCategoryFilterView.IsEnabledMessage(this.ColorUtilsCompanion);
                int i5 = FlutterError + 35;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 14 / 0;
                }
                return zIsEnabledMessage;
            }
        });
        somaXpCategoryFilterView.FlutterError.FlutterError.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$setupSearchView$4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public final boolean IsEnabledMessageCompanion(String p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    this.FlutterError.getOnQueryChanged().invoke(p0);
                    throw null;
                }
                this.FlutterError.getOnQueryChanged().invoke(p0);
                PublishSubject publishSubject = (PublishSubject) SomaXpCategoryFilterView.FlutterError(new Object[]{this.FlutterError}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 2062421193, -2062421184, zzga.ColorUtils());
                if (p0 == null) {
                    p0 = "";
                }
                publishSubject.onNext(p0);
                int i4 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x006e A[PHI: r1
              0x006e: PHI (r1v9 io.reactivex.subjects.PublishSubject) = (r1v8 io.reactivex.subjects.PublishSubject), (r1v15 io.reactivex.subjects.PublishSubject) binds: [B:8:0x006c, B:5:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean ColorUtilsCompanion(java.lang.String r12) {
                /*
                    r11 = this;
                    r0 = 2
                    int r1 = r0 % r0
                    int r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$setupSearchView$4.ColorUtilsCompanion
                    int r1 = r1 + 69
                    int r2 = r1 % 128
                    br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$setupSearchView$4.IsEnabledMessage = r2
                    int r1 = r1 % r0
                    r2 = 0
                    r3 = 1
                    if (r1 == 0) goto L41
                    br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView r1 = r11.FlutterError
                    kotlin.jvm.functions.Function1 r1 = r1.getOnQueryChanged()
                    r1.invoke(r12)
                    br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView r1 = r11.FlutterError
                    java.lang.Object[] r4 = new java.lang.Object[r3]
                    r4[r2] = r1
                    int r10 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
                    int r6 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
                    int r7 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
                    int r5 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
                    r8 = 2062421193(0x7aee0cc9, float:6.18013E35)
                    r9 = -2062421184(0xffffffff8511f340, float:-6.862545E-36)
                    java.lang.Object r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.FlutterError(r4, r5, r6, r7, r8, r9, r10)
                    io.reactivex.subjects.PublishSubject r1 = (io.reactivex.subjects.PublishSubject) r1
                    r4 = 90
                    int r4 = r4 / r2
                    if (r12 != 0) goto L80
                    goto L6e
                L41:
                    br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView r1 = r11.FlutterError
                    kotlin.jvm.functions.Function1 r1 = r1.getOnQueryChanged()
                    r1.invoke(r12)
                    br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView r1 = r11.FlutterError
                    java.lang.Object[] r4 = new java.lang.Object[r3]
                    r4[r2] = r1
                    int r10 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
                    int r6 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
                    int r7 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
                    int r5 = com.google.android.gms.measurement.internal.zzga.ColorUtils()
                    r8 = 2062421193(0x7aee0cc9, float:6.18013E35)
                    r9 = -2062421184(0xffffffff8511f340, float:-6.862545E-36)
                    java.lang.Object r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.FlutterError(r4, r5, r6, r7, r8, r9, r10)
                    io.reactivex.subjects.PublishSubject r1 = (io.reactivex.subjects.PublishSubject) r1
                    if (r12 != 0) goto L80
                L6e:
                    int r12 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$setupSearchView$4.ColorUtilsCompanion
                    int r2 = r12 + 47
                    int r4 = r2 % 128
                    br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$setupSearchView$4.IsEnabledMessage = r4
                    int r2 = r2 % r0
                    int r12 = r12 + 103
                    int r2 = r12 % 128
                    br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$setupSearchView$4.IsEnabledMessage = r2
                    int r12 = r12 % r0
                    java.lang.String r12 = ""
                L80:
                    r1.onNext(r12)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$setupSearchView$4.ColorUtilsCompanion(java.lang.String):boolean");
            }
        });
        int i2 = ToggleMessageCompanion + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final void IsEnabledMessageCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpCategoryFilterVO somaXpCategoryFilterVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterVO, "");
        somaXpCategoryFilterView.IsEnabledMessageCompanion(CollectionsKt.listOf(somaXpCategoryFilterVO));
        somaXpCategoryFilterView.onPartialFilterClick.invoke(somaXpCategoryFilterVO.getId());
        int i4 = ToggleMessageCompanion + 47;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpCategoryFilterVO somaXpCategoryFilterVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterVO, "");
        somaXpCategoryFilterView.IsEnabledMessageCompanion(CollectionsKt.listOf(somaXpCategoryFilterVO));
        int i4 = ToggleMessage + 39;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApi() {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.WakelockPlusApi():void");
    }

    private static final void IsEnabledMessage(SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpCategorySingleQuickFilterVO somaXpCategorySingleQuickFilterVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        Intrinsics.checkNotNullParameter(somaXpCategorySingleQuickFilterVO, "");
        somaXpCategoryFilterView.onCustomFilterClick.invoke(somaXpCategorySingleQuickFilterVO);
        int i4 = ToggleMessage + 31;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        String label;
        String string;
        Iterator it;
        SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[0];
        Chip chip = (Chip) objArr[1];
        SomaXpCategoryFilterVO somaXpCategoryFilterVO = (SomaXpCategoryFilterVO) objArr[2];
        int i = 2 % 2;
        Object obj = null;
        if (((Boolean) FlutterError(new Object[]{somaXpCategoryFilterVO}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 256638437, -256638426, zzga.ColorUtils())).booleanValue()) {
            int i2 = ToggleMessageCompanion + 49;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            List<SomaXpCategoryFilterItemVO> items = somaXpCategoryFilterVO.getItems();
            if (i3 == 0) {
                it = items.iterator();
                int i4 = 39 / 0;
            } else {
                it = items.iterator();
            }
            while (it.hasNext()) {
                int i5 = ToggleMessage + 39;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    ((SomaXpCategoryFilterItemVO) it.next()).isSelected();
                    obj.hashCode();
                    throw null;
                }
                SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) it.next();
                if (somaXpCategoryFilterItemVO.isSelected()) {
                    label = somaXpCategoryFilterItemVO.getLabel();
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        Integer labelRes = somaXpCategoryFilterVO.getLabelRes();
        label = (labelRes == null || (string = somaXpCategoryFilterView.getContext().getString(labelRes.intValue())) == null) ? somaXpCategoryFilterVO.getLabel() : string;
        chip.setText(label);
        return null;
    }

    private final SomaXpFilterBadgeDrawable FlutterError() {
        int i = 2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawable = new SomaXpFilterBadgeDrawable(context, ContextExtensionKt.IsEnabledMessageCompanion(context2, R.attr.ColorUtilsCompanion), R.style.IsEnabledMessageCompanion);
        int i2 = ToggleMessage + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaXpFilterBadgeDrawable;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, (ViewGroup) this.FlutterError.ColorUtilsCompanion, false);
        Intrinsics.checkNotNull(viewInflate, "");
        Chip chip = (Chip) viewInflate;
        this.ColorUtils = chip;
        if (chip != null) {
            chip.setId(View.generateViewId());
        }
        Chip chip2 = this.ColorUtils;
        if (chip2 != null) {
            chip2.setText(getContext().getString(R.string.Messages_gKt));
            int i2 = ToggleMessage + 85;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        Chip chip3 = this.ColorUtils;
        if (chip3 != null) {
            chip3.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda12
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 25;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    SomaXpCategoryFilterView.ColorUtils(this.ColorUtils, view);
                    if (i6 != 0) {
                        throw null;
                    }
                }
            });
        }
        int i4 = ToggleMessage + 43;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtils(SomaXpCategoryFilterView somaXpCategoryFilterView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        Function0<Unit> function0 = somaXpCategoryFilterView.completeFilterAction;
        if (function0 != null) {
            function0.invoke();
            int i4 = ToggleMessage + 43;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 / 2;
            }
        } else {
            somaXpCategoryFilterView.IsEnabledMessageCompanion(somaXpCategoryFilterView.categoryFilterVOS);
        }
        somaXpCategoryFilterView.onCompleteFilterClick.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[PHI: r5
      0x003f: PHI (r5v6 com.google.android.material.chip.Chip) = (r5v5 com.google.android.material.chip.Chip), (r5v8 com.google.android.material.chip.Chip) binds: [B:8:0x003d, B:5:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView r1 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView) r1
            r2 = 1
            r5 = r5[r2]
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage
            int r3 = r3 + 113
            int r4 = r3 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion = r4
            int r3 = r3 % r2
            r4 = 0
            if (r3 == 0) goto L30
            br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable r3 = r1.ToggleMessage()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r3.ColorUtilsCompanion(r5)
            com.google.android.material.chip.Chip r5 = r1.ColorUtils
            r3 = 93
            int r3 = r3 / r0
            if (r5 == 0) goto L5e
            goto L3f
        L30:
            br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable r0 = r1.ToggleMessage()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r0.ColorUtilsCompanion(r5)
            com.google.android.material.chip.Chip r5 = r1.ColorUtils
            if (r5 == 0) goto L5e
        L3f:
            int r0 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage
            int r0 = r0 + 87
            int r3 = r0 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion = r3
            int r0 = r0 % r2
            if (r0 != 0) goto L54
            br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable r0 = r1.ToggleMessage()
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r5.setChipIcon(r0)
            goto L5e
        L54:
            br.com.xpinc.mobile.filters.category.badge.SomaXpFilterBadgeDrawable r0 = r1.ToggleMessage()
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r5.setChipIcon(r0)
            throw r4
        L5e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.WakelockPlusApiCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void IsEnabledMessageCompanion(final List<SomaXpCategoryFilterVO> list) {
        int i = 2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Activity activityFlutterError = ExtentionsKt.FlutterError(context);
        if (activityFlutterError != null && (activityFlutterError instanceof AppCompatActivity)) {
            int i2 = ToggleMessageCompanion + 13;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            if (Messages_gKt() == null) {
                FragmentManager supportFragmentManager = ((AppCompatActivity) activityFlutterError).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
                SomaXpFilterBottomSheetBuilderKt.FlutterError(supportFragmentManager, new Function1() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda11
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtilsCompanion + 125;
                        FlutterError = i5 % 128;
                        if (i5 % 2 != 0) {
                            SomaXpCategoryFilterView.ColorUtils(list, this, (SomaXpFilterBottomSheetBuilder) obj);
                            Object obj2 = null;
                            obj2.hashCode();
                            throw null;
                        }
                        Unit unitColorUtils = SomaXpCategoryFilterView.ColorUtils(list, this, (SomaXpFilterBottomSheetBuilder) obj);
                        int i6 = FlutterError + 77;
                        ColorUtilsCompanion = i6 % 128;
                        if (i6 % 2 == 0) {
                            int i7 = 48 / 0;
                        }
                        return unitColorUtils;
                    }
                });
            }
        }
        int i4 = ToggleMessageCompanion + 117;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(SomaXpCategoryFilterView somaXpCategoryFilterView, List list, List list2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        Intrinsics.checkNotNullParameter(list, "");
        somaXpCategoryFilterView.ColorUtilsCompanion((List<SomaXpCategoryFilterVO>) list, (List<SomaXpCategoryFilterVO>) list2);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 5;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        if (list != null) {
            somaXpCategoryFilterView.onFilterChanged.invoke(somaXpCategoryFilterView.FlutterError((List<SomaXpCategoryFilterVO>) list));
            int i2 = ToggleMessage + 99;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 3;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        List<SomaXpCategoryFilterVO> list;
        int i;
        final List<SomaXpCategoryFilterVO> list2 = (List) objArr[0];
        final SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[1];
        SomaXpFilterBottomSheetBuilder somaXpFilterBottomSheetBuilder = (SomaXpFilterBottomSheetBuilder) objArr[2];
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterView, "");
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheetBuilder, "");
        Object obj = null;
        if (list2.size() > 1) {
            int i3 = ToggleMessageCompanion + 7;
            int i4 = i3 % 128;
            ToggleMessage = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 21;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            list = list2;
        } else {
            list = null;
        }
        if (list != null) {
            int i8 = ToggleMessage + 27;
            ToggleMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = R.string.ToggleMessage;
                obj.hashCode();
                throw null;
            }
            i = R.string.ToggleMessage;
        } else {
            i = R.string.ColorUtilsCompanion;
        }
        somaXpFilterBottomSheetBuilder.ColorUtils(Integer.valueOf(i));
        somaXpFilterBottomSheetBuilder.IsEnabledMessage(list2);
        somaXpFilterBottomSheetBuilder.FlutterError(new Function1() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i10 = 2 % 2;
                int i11 = ColorUtils + 9;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
                Unit unit = (Unit) SomaXpCategoryFilterView.FlutterError(new Object[]{this.ColorUtilsCompanion, list2, (List) obj2}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -1744459968, 1744459974, zzga.ColorUtils());
                int i13 = IsEnabledMessage + 5;
                ColorUtils = i13 % 128;
                int i14 = i13 % 2;
                return unit;
            }
        });
        somaXpFilterBottomSheetBuilder.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i10 = 2 % 2;
                int i11 = ColorUtilsCompanion + 61;
                ColorUtils = i11 % 128;
                if (i11 % 2 == 0) {
                    SomaXpCategoryFilterView.ColorUtilsCompanion(this.IsEnabledMessage, (List) obj2);
                    throw null;
                }
                Unit unitColorUtilsCompanion = SomaXpCategoryFilterView.ColorUtilsCompanion(this.IsEnabledMessage, (List) obj2);
                int i12 = ColorUtils + 41;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
                return unitColorUtilsCompanion;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ColorUtils(java.util.List<br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO> r6, java.util.List<br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO> r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L9:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L86
            int r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L27
            java.lang.Object r1 = r6.next()
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r1 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO) r1
            r2 = 81
            int r2 = r2 / 0
            if (r7 == 0) goto L9
            goto L2f
        L27:
            java.lang.Object r1 = r6.next()
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r1 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO) r1
            if (r7 == 0) goto L9
        L2f:
            r2 = r7
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            int r3 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion
            int r3 = r3 + 105
            int r4 = r3 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L43
            int r3 = r0 % 3
        L43:
            boolean r3 = r2.hasNext()
            r4 = 0
            if (r3 == 0) goto L71
            int r3 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage
            int r3 = r3 + 83
            int r5 = r3 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion = r5
            int r3 = r3 % 2
            if (r3 != 0) goto L64
            java.lang.Object r4 = r2.next()
            r3 = r4
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r3 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO) r3
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r3 == 0) goto L43
            goto L7a
        L64:
            java.lang.Object r6 = r2.next()
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r6 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO) r6
            kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            r4.hashCode()
            throw r4
        L71:
            int r2 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion
            int r2 = r2 + 43
            int r3 = r2 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage = r3
            int r2 = r2 % r0
        L7a:
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r4 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO) r4
            if (r4 == 0) goto L9
            java.util.List r2 = r4.getItems()
            r1.setItems(r2)
            goto L9
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ColorUtils(java.util.List, java.util.List):void");
    }

    private void ColorUtilsCompanion(List<SomaXpCategoryFilterVO> list, List<SomaXpCategoryFilterVO> list2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            ColorUtils(list, list2);
            WakelockPlusApiCodec();
            int i3 = 8 / 0;
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            ColorUtils(list, list2);
            WakelockPlusApiCodec();
        }
        int i4 = ToggleMessageCompanion + 17;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        _BOUNDARY();
        ArtificialStackFrames();
        this.onFilterApplied.invoke((SomaXpCategoryFilterResultVO) FlutterError(new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -1823197825, 1823197825, zzga.ColorUtils()));
        int i4 = ToggleMessage + 5;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(com.google.android.material.chip.Chip r7, br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r8) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.IsEnabledMessageCompanion(com.google.android.material.chip.Chip, br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO):void");
    }

    private final void ArtificialStackFrames() {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 73;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        List<SomaXpCategoryFilterVO> list = this.categoryFilterVOS;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (!(!it.hasNext())) {
                int i5 = ToggleMessageCompanion + 83;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                if (((SomaXpCategoryFilterVO) it.next()).hasSelectedFilter() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        Chip chip = this.ColorUtils;
        Object obj = null;
        if (chip != null) {
            int i7 = ToggleMessageCompanion + 3;
            int i8 = i7 % 128;
            ToggleMessage = i8;
            if (i7 % 2 == 0) {
                throw null;
            }
            if (i > 0) {
                int i9 = i8 + 113;
                ToggleMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 5 % 5;
                }
                z = true;
            } else {
                z = false;
            }
            chip.setActivated(z);
        }
        if (i > 0) {
            FlutterError(new Object[]{this, Integer.valueOf(i)}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -1450600288, 1450600293, zzga.ColorUtils());
        } else {
            Chip chip2 = this.ColorUtils;
            if (chip2 != null) {
                int i11 = ToggleMessage + 37;
                ToggleMessageCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    chip2.setChipIcon(AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.FlutterError));
                    obj.hashCode();
                    throw null;
                }
                chip2.setChipIcon(AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.FlutterError));
            }
        }
        ChipGroup chipGroup = this.FlutterError.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(chipGroup, "");
        Chip chip3 = this.ColorUtils;
        Intrinsics.checkNotNull(chip3, "");
        if (chipGroup.indexOfChild(chip3) == -1) {
            ToggleMessageCompanion();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if (r1 != 2) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        r4.FlutterError.ColorUtilsCompanion.addView(r4.ColorUtils);
        r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion + 67;
        br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        r4.FlutterError.ColorUtilsCompanion.addView(r4.ColorUtils, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (r1 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (r1 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        r2 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion + 105;
        br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ToggleMessageCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 != 0) goto L1c
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$FilterChipPosition r1 = r4.filterChipPosition
            int[] r3 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L4e
            goto L28
        L1c:
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView$FilterChipPosition r1 = r4.filterChipPosition
            int[] r3 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L4e
        L28:
            int r2 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion
            int r2 = r2 + 105
            int r3 = r2 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage = r3
            int r2 = r2 % r0
            if (r1 != r0) goto L48
            br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding r1 = r4.FlutterError
            com.google.android.material.chip.ChipGroup r1 = r1.ColorUtilsCompanion
            com.google.android.material.chip.Chip r2 = r4.ColorUtils
            android.view.View r2 = (android.view.View) r2
            r1.addView(r2)
            int r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessage = r2
            int r1 = r1 % r0
            return
        L48:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L4e:
            br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding r0 = r4.FlutterError
            com.google.android.material.chip.ChipGroup r0 = r0.ColorUtilsCompanion
            com.google.android.material.chip.Chip r1 = r4.ColorUtils
            android.view.View r1 = (android.view.View) r1
            r2 = 0
            r0.addView(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView.ToggleMessageCompanion():void");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaXpCategoryFilterResultVO somaXpCategoryFilterResultVOFlutterError = somaXpCategoryFilterView.FlutterError(somaXpCategoryFilterView.categoryFilterVOS);
        int i4 = ToggleMessage + 15;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return somaXpCategoryFilterResultVOFlutterError;
    }

    private final SomaXpCategoryFilterResultVO FlutterError(List<SomaXpCategoryFilterVO> list) {
        int i = 2 % 2;
        String string = this.FlutterError.FlutterError.getQuery().toString();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            List<SomaXpCategoryFilterItemVO> items = ((SomaXpCategoryFilterVO) obj).getItems();
            if (!(items instanceof Collection) || !items.isEmpty()) {
                Iterator<T> it = items.iterator();
                while (true) {
                    if (it.hasNext()) {
                        int i2 = ToggleMessage + 81;
                        ToggleMessageCompanion = i2 % 128;
                        int i3 = i2 % 2;
                        if (((SomaXpCategoryFilterItemVO) it.next()).isSelected()) {
                            arrayList.add(obj);
                            int i4 = ToggleMessageCompanion + 83;
                            ToggleMessage = i4 % 128;
                            int i5 = i4 % 2;
                            break;
                        }
                    }
                }
            }
        }
        return new SomaXpCategoryFilterResultVO(arrayList, string);
    }

    private static void ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        ChangeBounds changeBounds = new ChangeBounds();
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.IsEnabledMessageCompanion(changeBounds);
        transitionSet.IsEnabledMessageCompanion(new Fade(1));
        TransitionManager.ColorUtils(viewGroup, transitionSet);
        int i2 = ToggleMessageCompanion + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final SomaXpFilterBottomSheet Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            ExtentionsKt.FlutterError(context);
            throw null;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        Activity activityFlutterError = ExtentionsKt.FlutterError(context2);
        if (activityFlutterError != null && (activityFlutterError instanceof AppCompatActivity)) {
            List<Fragment> listColorUtilsCompanion = ((AppCompatActivity) activityFlutterError).getSupportFragmentManager().ToggleMessage.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(listColorUtilsCompanion, "");
            for (Fragment fragment : listColorUtilsCompanion) {
                if (fragment instanceof SomaXpFilterBottomSheet) {
                    SomaXpFilterBottomSheet somaXpFilterBottomSheet = (SomaXpFilterBottomSheet) fragment;
                    if (somaXpFilterBottomSheet.isAdded()) {
                        int i3 = ToggleMessage + 73;
                        ToggleMessageCompanion = i3 % 128;
                        if (i3 % 2 == 0) {
                            return somaXpFilterBottomSheet;
                        }
                        throw null;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterView$FilterChipPosition;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FilterChipPosition {
        private static int ColorUtils = 0;
        private static final /* synthetic */ EnumEntries FlutterError;
        private static final /* synthetic */ FilterChipPosition[] IsEnabledMessageCompanion;
        private static int Messages_gKt = 1;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion;
        public static final FilterChipPosition ColorUtilsCompanion = new FilterChipPosition("FIRST", 0);
        public static final FilterChipPosition IsEnabledMessage = new FilterChipPosition("LAST", 1);

        private FilterChipPosition(String str, int i) {
        }

        static {
            FilterChipPosition[] filterChipPositionArrIsEnabledMessage = IsEnabledMessage();
            IsEnabledMessageCompanion = filterChipPositionArrIsEnabledMessage;
            FlutterError = EnumEntriesKt.enumEntries(filterChipPositionArrIsEnabledMessage);
            int i = ToggleMessage + 15;
            ToggleMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 54 / 0;
            }
        }

        public static FilterChipPosition valueOf(String str) {
            FilterChipPosition filterChipPosition;
            int i = 2 % 2;
            int i2 = ColorUtils + 79;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                filterChipPosition = (FilterChipPosition) Enum.valueOf(FilterChipPosition.class, str);
                int i3 = 12 / 0;
            } else {
                filterChipPosition = (FilterChipPosition) Enum.valueOf(FilterChipPosition.class, str);
            }
            int i4 = ColorUtils + 41;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return filterChipPosition;
        }

        public static FilterChipPosition[] values() {
            FilterChipPosition[] filterChipPositionArr;
            int i = 2 % 2;
            int i2 = Messages_gKt + 85;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                filterChipPositionArr = (FilterChipPosition[]) IsEnabledMessageCompanion.clone();
                int i3 = 84 / 0;
            } else {
                filterChipPositionArr = (FilterChipPosition[]) IsEnabledMessageCompanion.clone();
            }
            int i4 = ColorUtils + 5;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                return filterChipPositionArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ FilterChipPosition[] IsEnabledMessage() {
            FilterChipPosition[] filterChipPositionArr;
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 49;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                filterChipPositionArr = new FilterChipPosition[2];
                filterChipPositionArr[1] = ColorUtilsCompanion;
                filterChipPositionArr[1] = IsEnabledMessage;
            } else {
                filterChipPositionArr = new FilterChipPosition[]{ColorUtilsCompanion, IsEnabledMessage};
            }
            int i4 = i2 + 41;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 50 / 0;
            }
            return filterChipPositionArr;
        }
    }

    public final void setShowSearchView(boolean z) {
        int i;
        int i2 = 2 % 2;
        this.showSearchView = z;
        SearchView searchView = this.FlutterError.FlutterError;
        Intrinsics.checkNotNullExpressionValue(searchView, "");
        SearchView searchView2 = searchView;
        if (z) {
            int i3 = ToggleMessage + 19;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int i5 = ToggleMessageCompanion + 17;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            i = 8;
        }
        searchView2.setVisibility(i);
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        boolean z = false;
        int i = 2 % 2;
        List<SomaXpCategoryFilterItemVO> items = ((SomaXpCategoryFilterVO) objArr[0]).getItems();
        if (!(items instanceof Collection) || !items.isEmpty()) {
            Iterator<T> it = items.iterator();
            int i2 = ToggleMessageCompanion + 77;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 % 4;
            }
            int i4 = 0;
            while (it.hasNext()) {
                int i5 = ToggleMessage + 55;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    ((SomaXpCategoryFilterItemVO) it.next()).isSelected();
                    throw null;
                }
                if (((SomaXpCategoryFilterItemVO) it.next()).isSelected() && (i4 = i4 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            if (i4 == 1) {
                int i6 = ToggleMessageCompanion + 19;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void _BOUNDARY() {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterView._BOUNDARY():void");
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[0];
        List list = (List) objArr[1];
        List list2 = (List) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(somaXpCategoryFilterView, list, list2);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(somaXpCategoryFilterView, list, list2);
        int i3 = ToggleMessageCompanion + 103;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[0];
        SomaXpCategorySingleQuickFilterVO somaXpCategorySingleQuickFilterVO = (SomaXpCategorySingleQuickFilterVO) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessageCompanion(somaXpCategoryFilterView, somaXpCategorySingleQuickFilterVO, view);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 123;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpCategoryFilterView somaXpCategoryFilterView = (SomaXpCategoryFilterView) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(new Object[]{somaXpCategoryFilterView}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 1225296715, -1225296707, zzga.ColorUtils());
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            FlutterError(new Object[]{somaXpCategoryFilterView}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 1225296715, -1225296707, zzga.ColorUtils());
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 19;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setOnSearchClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.onSearchClick = function0;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setOnQueryChanged(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onQueryChanged = function1;
        int i4 = ToggleMessageCompanion + 105;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setOnPartialFilterClick(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onPartialFilterClick = function1;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOnFilterChanged(Function1<? super SomaXpCategoryFilterResultVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onFilterChanged = function1;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 75;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setOnFilterApplied(Function1<? super SomaXpCategoryFilterResultVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onFilterApplied = function1;
        int i4 = ToggleMessage + 123;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnCustomFilterClick(Function1<Object, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onCustomFilterClick = function1;
        int i4 = ToggleMessageCompanion + 71;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnCompleteFilterClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.onCompleteFilterClick = function0;
        int i4 = ToggleMessage + 103;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setFilterChipPosition(FilterChipPosition filterChipPosition) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(filterChipPosition, "");
        this.filterChipPosition = filterChipPosition;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 59;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
    }

    public final void setCompleteFilterAction(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.completeFilterAction = function0;
        int i5 = i3 + 33;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isSingleSelection() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isSingleSelection;
        int i5 = i3 + 119;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 2 / 0;
        }
        return z;
    }

    public final boolean getShowSearchView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 5;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.showSearchView;
        int i4 = i2 + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return z;
    }

    public final int getQueryHint() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 63;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.queryHint;
        int i6 = i2 + 77;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getQuery() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 33;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.query;
        int i5 = i2 + 99;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Function0<Unit> getOnSearchClick() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onSearchClick;
        }
        throw null;
    }

    public final Function1<String, Unit> getOnQueryChanged() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onQueryChanged;
        int i5 = i3 + 91;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return function1;
    }

    public final Function1<String, Unit> getOnPartialFilterClick() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.onPartialFilterClick;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<SomaXpCategoryFilterResultVO, Unit> getOnFilterChanged() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 5;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.onFilterChanged;
        int i5 = i2 + 11;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
        return function1;
    }

    public final Function1<SomaXpCategoryFilterResultVO, Unit> getOnFilterApplied() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onFilterApplied;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<Object, Unit> getOnCustomFilterClick() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.onCustomFilterClick;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getOnCompleteFilterClick() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onCompleteFilterClick;
        int i5 = i3 + 65;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final FilterChipPosition getFilterChipPosition() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 57;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FilterChipPosition filterChipPosition = this.filterChipPosition;
        int i5 = i2 + 97;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return filterChipPosition;
    }

    public final Function0<Unit> getCompleteFilterAction() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.completeFilterAction;
        int i5 = i3 + 101;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final List<SomaXpCategoryFilterVO> getCategoryFilterVOS() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        List<SomaXpCategoryFilterVO> list = this.categoryFilterVOS;
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return list;
    }

    private final void IsEnabledMessage(Chip chip, SomaXpCategoryFilterVO somaXpCategoryFilterVO) {
        FlutterError(new Object[]{this, chip, somaXpCategoryFilterVO}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 1649808865, -1649808855, zzga.ColorUtils());
    }

    private static final void Messages_gKt(SomaXpCategoryFilterView somaXpCategoryFilterView) {
        FlutterError(new Object[]{somaXpCategoryFilterView}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 1225296715, -1225296707, zzga.ColorUtils());
    }

    private static final void FlutterError(SomaXpCategoryFilterView somaXpCategoryFilterView) {
        FlutterError(new Object[]{somaXpCategoryFilterView}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 738294673, -738294672, zzga.ColorUtils());
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        FlutterError(new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -932429759, 932429766, zzga.ColorUtils());
    }

    private static final Unit IsEnabledMessageCompanion(List list, SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpFilterBottomSheetBuilder somaXpFilterBottomSheetBuilder) {
        return (Unit) FlutterError(new Object[]{list, somaXpCategoryFilterView, somaXpFilterBottomSheetBuilder}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 713010479, -713010475, zzga.ColorUtils());
    }

    private static final Unit FlutterError(Object obj) {
        return (Unit) FlutterError(new Object[]{obj}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -257757517, 257757529, zzga.ColorUtils());
    }

    private static /* synthetic */ void IsEnabledMessage(SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpCategoryFilterVO somaXpCategoryFilterVO, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(somaXpCategoryFilterView, somaXpCategoryFilterVO);
                Callback.onClick_exit();
            } else {
                ColorUtils(somaXpCategoryFilterView, somaXpCategoryFilterVO);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(new Object[]{somaXpCategoryFilterView}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 738294673, -738294672, zzga.ColorUtils());
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 119;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpCategoryFilterVO somaXpCategoryFilterVO, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(somaXpCategoryFilterView, somaXpCategoryFilterVO);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 23;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(somaXpCategoryFilterView);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 99;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpCategorySingleQuickFilterVO somaXpCategorySingleQuickFilterVO, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(somaXpCategoryFilterView, somaXpCategorySingleQuickFilterVO);
                Callback.onClick_exit();
                int i4 = 88 / 0;
            } else {
                IsEnabledMessage(somaXpCategoryFilterView, somaXpCategorySingleQuickFilterVO);
                Callback.onClick_exit();
            }
            int i5 = ToggleMessage + 95;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static boolean ColorUtils(SomaXpCategoryFilterVO somaXpCategoryFilterVO) {
        return ((Boolean) FlutterError(new Object[]{somaXpCategoryFilterVO}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 256638437, -256638426, zzga.ColorUtils())).booleanValue();
    }

    private static /* synthetic */ SomaXpCategoryFilterResultVO IsEnabledMessageCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView) {
        return (SomaXpCategoryFilterResultVO) FlutterError(new Object[]{somaXpCategoryFilterView}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -1823197825, 1823197825, zzga.ColorUtils());
    }

    private final void FlutterError(int i) {
        FlutterError(new Object[]{this, Integer.valueOf(i)}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -1450600288, 1450600293, zzga.ColorUtils());
    }

    public static final /* synthetic */ PublishSubject ColorUtilsCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView) {
        return (PublishSubject) FlutterError(new Object[]{somaXpCategoryFilterView}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 2062421193, -2062421184, zzga.ColorUtils());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCategoryFilterView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCategoryFilterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCategoryFilterView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1();
            throw null;
        }
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i3 = ToggleMessage + 83;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpCategoryFilterResultVO somaXpCategoryFilterResultVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(somaXpCategoryFilterResultVO);
        int i4 = ToggleMessage + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ boolean IsEnabledMessage(SomaXpCategoryFilterView somaXpCategoryFilterView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion(somaXpCategoryFilterView);
        }
        ToggleMessageCompanion(somaXpCategoryFilterView);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaXpFilterBadgeDrawable IsEnabledMessage(Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaXpFilterBadgeDrawable somaXpFilterBadgeDrawableIsEnabledMessageCompanion = IsEnabledMessageCompanion(context);
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        return somaXpFilterBadgeDrawableIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(str);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        int i5 = ToggleMessageCompanion + 49;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int i3 = ToggleMessage + 91;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(SomaXpCategoryFilterView somaXpCategoryFilterView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaXpCategoryFilterView, view);
        int i4 = ToggleMessage + 47;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(SomaXpCategoryFilterView somaXpCategoryFilterView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(new Object[]{somaXpCategoryFilterView, view}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -963350010, 963350012, zzga.ColorUtils());
        int i4 = ToggleMessageCompanion + 27;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(String str, float f, float f2, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(str, f, f2, somaTooltip);
        int i4 = ToggleMessage + 59;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(somaXpCategoryFilterView, list);
        }
        IsEnabledMessageCompanion(somaXpCategoryFilterView, list);
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(List list, SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpFilterBottomSheetBuilder somaXpFilterBottomSheetBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(new Object[]{list, somaXpCategoryFilterView, somaXpFilterBottomSheetBuilder}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), 713010479, -713010475, zzga.ColorUtils());
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpCategoryFilterResultVO somaXpCategoryFilterResultVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(somaXpCategoryFilterResultVO);
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        int i5 = ToggleMessageCompanion + 71;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void ColorUtils(SomaXpCategoryFilterView somaXpCategoryFilterView, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaXpCategoryFilterView, view);
        int i4 = ToggleMessageCompanion + 111;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        int i4 = ToggleMessageCompanion + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpCategoryFilterVO somaXpCategoryFilterVO, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(somaXpCategoryFilterView, somaXpCategoryFilterVO, view);
        int i4 = ToggleMessage + 59;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView, SomaXpCategoryFilterVO somaXpCategoryFilterVO, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(somaXpCategoryFilterView, somaXpCategoryFilterVO, view);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 65;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[FilterChipPosition.values().length];
            try {
                iArr[FilterChipPosition.ColorUtilsCompanion.ordinal()] = 1;
                int i = FlutterError + 69;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterChipPosition.IsEnabledMessage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 51;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpCategoryFilterView somaXpCategoryFilterView, List list, List list2) {
        return (Unit) FlutterError(new Object[]{somaXpCategoryFilterView, list, list2}, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -1744459968, 1744459974, zzga.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = obj;
            int iColorUtils = zzga.ColorUtils();
            throw null;
        }
        objArr[0] = obj;
        int iColorUtils2 = zzga.ColorUtils();
        Unit unit = (Unit) FlutterError(objArr, zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), -257757517, 257757529, iColorUtils2);
        int i3 = ToggleMessage + 3;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj2.hashCode();
        throw null;
    }
}
