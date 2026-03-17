package br.com.xpinc.financecomponenents.bottomsheet.filter.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RadioGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem;
import br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItemModel;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import br.com.xpinc.financecomponenents.databinding.BottomSheetFilterSelectionBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.common.primitives.ImmutableDoubleArray;
import com.xpinc.soma.toggles.SomaRadioButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0003R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010 \u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010$R\u0018\u0010\u001c\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010&R\u0014\u0010\u0019\u001a\u00020%8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010'"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/FilterBottomSheetFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/IFilterActionListener;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;", "IsEnabledMessage", "(Landroidx/fragment/app/FragmentManager;Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/IFilterActionListener;Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItemModel;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/IFilterActionListener;", "", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItem;", "FlutterError", "Ljava/util/List;", "ColorUtils", "", "Ljava/lang/String;", "Lbr/com/xpinc/financecomponenents/databinding/BottomSheetFilterSelectionBinding;", "Lbr/com/xpinc/financecomponenents/databinding/BottomSheetFilterSelectionBinding;", "()Lbr/com/xpinc/financecomponenents/databinding/BottomSheetFilterSelectionBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FilterBottomSheetFragment extends RoundedBottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private BottomSheetFilterSelectionBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private List<? extends FilterItem> ColorUtils = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public IFilterActionListener ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i4);
        int i11 = ~i4;
        int i12 = i11 | i3;
        int i13 = ~(i | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i3 + i4 + i6 + ((-573665793) * i5) + ((-1595597844) * i2);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i3) + 959184896 + (1033409659 * i4) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i6) + (1316749312 * i5) + (833617920 * i2) + (497221632 * i18);
        int i20 = ((i3 * 2143800573) - 1595758) + (i4 * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i6 * 2143800411) + (i5 * 1405922725) + (i2 * (-1943733020)) + (i18 * 1827733504);
        return i19 + ((i20 * i20) * (-911933440)) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/view/FilterBottomSheetFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final BottomSheetFilterSelectionBinding ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetFilterSelectionBinding bottomSheetFilterSelectionBinding = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(bottomSheetFilterSelectionBinding);
        int i4 = IsEnabledMessage + 7;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bottomSheetFilterSelectionBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion = BottomSheetFilterSelectionBinding.ColorUtils(p0, p1);
            Intrinsics.checkNotNullExpressionValue(ColorUtils().getRoot(), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = BottomSheetFilterSelectionBinding.ColorUtils(p0, p1);
        View root = ColorUtils().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i3 = IsEnabledMessage + 111;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        int i4 = IsEnabledMessage + 91;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        View viewFindViewById;
        DialogInterface dialogInterface = (DialogInterface) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(dialogInterface, "");
            viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
            int i3 = 70 / 0;
            if (viewFindViewById == null) {
                return null;
            }
        } else {
            Intrinsics.checkNotNull(dialogInterface, "");
            viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
            if (viewFindViewById == null) {
                return null;
            }
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setSkipCollapsed(true);
        int i4 = ToggleMessage + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.filter.view.FilterBottomSheetFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FilterBottomSheetFragment.IsEnabledMessage(dialogInterface);
                if (i4 == 0) {
                    int i5 = 22 / 0;
                }
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = IsEnabledMessage + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return bottomSheetDialog2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
        }
        super.onViewCreated(p0, p1);
        ColorUtils().IsEnabledMessage.setText(this.FlutterError);
        Iterator<T> it = this.ColorUtils.iterator();
        int i3 = 0;
        while (!(!it.hasNext())) {
            int i4 = ToggleMessage + 45;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Object next = it.next();
            if (i3 < 0) {
                int i6 = IsEnabledMessage + 107;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
                CollectionsKt.throwIndexOverflow();
            }
            FilterItem filterItem = (FilterItem) next;
            RadioGroup radioGroup = ColorUtils().ColorUtilsCompanion;
            SomaRadioButton somaRadioButton = new SomaRadioButton(new ContextThemeWrapper(getContext(), br.com.xpinc.financecomponenents.R.style.Messages_gKt), null, 0, 0, 14, null);
            somaRadioButton.setId(i3);
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
            layoutParams.setMargins(0, somaRadioButton.getResources().getDimensionPixelOffset(br.com.xpinc.financecomponenents.R.dimen.ToggleMessageCompanion), 0, somaRadioButton.getResources().getDimensionPixelOffset(br.com.xpinc.financecomponenents.R.dimen.ToggleMessageCompanion));
            somaRadioButton.setLayoutParams(layoutParams);
            somaRadioButton.setChecked(filterItem.isSelected());
            somaRadioButton.setText(filterItem.getText());
            radioGroup.addView(somaRadioButton);
            i3++;
        }
        ColorUtils().FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.filter.view.FilterBottomSheetFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 5;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    FilterBottomSheetFragment.FlutterError(this.IsEnabledMessage, view);
                    int i10 = 50 / 0;
                } else {
                    FilterBottomSheetFragment.FlutterError(this.IsEnabledMessage, view);
                }
                int i11 = ColorUtilsCompanion + 15;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
            }
        });
    }

    private static final void FlutterError(FilterBottomSheetFragment filterBottomSheetFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(filterBottomSheetFragment, "");
        filterBottomSheetFragment.ColorUtilsCompanion();
        IFilterActionListener iFilterActionListener = filterBottomSheetFragment.ColorUtilsCompanion;
        if (iFilterActionListener != null) {
            iFilterActionListener.FlutterError(filterBottomSheetFragment.ColorUtils.get(filterBottomSheetFragment.ColorUtils().ColorUtilsCompanion.getCheckedRadioButtonId()));
            int i4 = IsEnabledMessage + 51;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        filterBottomSheetFragment.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle p0) {
        int i = 2 % 2;
        super.onActivityCreated(p0);
        Dialog dialog = getDialog();
        if (dialog != null) {
            int i2 = ToggleMessage + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Window window = dialog.getWindow();
            if (window != null) {
                int i4 = IsEnabledMessage + 123;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.windowAnimations = br.com.xpinc.financecomponenents.R.style.FlutterError;
                }
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FilterBottomSheetFragment filterBottomSheetFragment = (FilterBottomSheetFragment) objArr[0];
        FragmentManager fragmentManager = (FragmentManager) objArr[1];
        IFilterActionListener iFilterActionListener = (IFilterActionListener) objArr[2];
        FilterItemModel filterItemModel = (FilterItemModel) objArr[3];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fragmentManager, "");
            Intrinsics.checkNotNullParameter(iFilterActionListener, "");
            Intrinsics.checkNotNullParameter(filterItemModel, "");
            super.show(fragmentManager, "StatementFilterBottomSheet");
            filterBottomSheetFragment.ColorUtilsCompanion = iFilterActionListener;
            filterBottomSheetFragment.ColorUtils = filterItemModel.getFilters();
            filterBottomSheetFragment.FlutterError = filterItemModel.getTitle();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(iFilterActionListener, "");
        Intrinsics.checkNotNullParameter(filterItemModel, "");
        super.show(fragmentManager, "StatementFilterBottomSheet");
        filterBottomSheetFragment.ColorUtilsCompanion = iFilterActionListener;
        filterBottomSheetFragment.ColorUtils = filterItemModel.getFilters();
        filterBottomSheetFragment.FlutterError = filterItemModel.getTitle();
        int i3 = ToggleMessage + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        List<? extends FilterItem> list = this.ColorUtils;
        List<? extends FilterItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        int i2 = IsEnabledMessage + 71;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 3 / 3;
        }
        while (it.hasNext()) {
            ((FilterItem) it.next()).setSelected(false);
            arrayList.add(Unit.INSTANCE);
            int i4 = ToggleMessage + 79;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        list.get(ColorUtils().ColorUtilsCompanion.getCheckedRadioButtonId()).setSelected(true);
    }

    public final void IsEnabledMessage(FragmentManager p0, IFilterActionListener p1, FilterItemModel p2) {
        ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{this, p0, p1, p2}, ImmutableDoubleArray.Builder.IsEnabledMessage(), 107289735, -107289735, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage());
    }

    private static final void ColorUtils(DialogInterface dialogInterface) {
        ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{dialogInterface}, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1040573932, -1040573931, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(FilterBottomSheetFragment filterBottomSheetFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(filterBottomSheetFragment);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            FlutterError(filterBottomSheetFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 99;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ToggleMessageCompanion + 17;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            int i2 = 9 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{dialogInterface}, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1040573932, -1040573931, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage());
        int i4 = ToggleMessage + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(FilterBottomSheetFragment filterBottomSheetFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(filterBottomSheetFragment, view);
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
    }
}
