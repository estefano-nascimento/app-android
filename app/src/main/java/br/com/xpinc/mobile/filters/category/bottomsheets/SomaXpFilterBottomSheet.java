package br.com.xpinc.mobile.filters.category.bottomsheets;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO;
import br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter;
import br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.filters.R;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpFiltersBottomsheetBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\u00062\u001a\u0010\u0005\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u0016\u001a\u00020\u00062\u001a\u0010\u0005\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u0016\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010!J\u000f\u0010\u0016\u001a\u00020$H\u0002¢\u0006\u0004\b\u0016\u0010%J\u000f\u0010&\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010!J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003R\u001c\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010/R4\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@GX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u00101\"\u0004\b\u0016\u00102R\u001b\u0010+\u001a\u00020\u00158CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\"\u00103\u001a\u0004\b+\u00104R\u001e\u0010\u0016\u001a\u0004\u0018\u00010$8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b0\u00105\"\u0004\b\u0016\u00106R*\u0010\u001e\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00060\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u00107R*\u0010)\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00060\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u00107R'\u0010\"\u001a\u0013\u0012\t\u0012\u000708¢\u0006\u0002\b9\u0012\u0004\u0012\u00020\u00060\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u00107"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/bottomsheets/SomaXpFilterBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)V", "ArtificialStackFrames", "WakelockPlusApi", "", "Messages_gKt", "()Z", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "", "()I", "WakelockPlusApiCompanioncodec2", "ToggleMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanion", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "ColorUtilsCompanion", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "FlutterError", "Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpFiltersBottomsheetBinding;", "Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpFiltersBottomsheetBinding;", "IsEnabledMessage", "Ljava/util/List;", "(Ljava/util/List;)V", "Lkotlin/Lazy;", "()Ljava/lang/String;", "Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "Lkotlin/jvm/functions/Function1;", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "Lkotlin/ParameterName;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpFilterBottomSheet extends BottomSheetDialogFragment {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private List<SomaXpCategoryFilterVO> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private RecyclerView.Adapter<?> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaxpFiltersBottomsheetBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Integer IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda12
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String strFlutterError;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                strFlutterError = SomaXpFilterBottomSheet.FlutterError(this.IsEnabledMessageCompanion);
                int i3 = 27 / 0;
            } else {
                strFlutterError = SomaXpFilterBottomSheet.FlutterError(this.IsEnabledMessageCompanion);
            }
            int i4 = ColorUtils + 1;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 66 / 0;
            }
            return strFlutterError;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Function1<? super List<SomaXpCategoryFilterVO>, Unit> WakelockPlusApi = new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda1
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 93;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Unit unitColorUtils = SomaXpFilterBottomSheet.ColorUtils();
            int i4 = IsEnabledMessage + 15;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return unitColorUtils;
            }
            throw null;
        }
    };

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function1<? super List<SomaXpCategoryFilterVO>, Unit> WakelockPlusApiCompanion = new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda2
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unit = (Unit) SomaXpFilterBottomSheet.ColorUtils(-535814719, 535814726, new Object[0], SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
            int i4 = IsEnabledMessageCompanion + 75;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }
    };

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Function1<? super SomaXpCategoryFilterItemVO, Unit> ToggleMessage = new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessageCompanion = SomaXpFilterBottomSheet.IsEnabledMessageCompanion((SomaXpCategoryFilterItemVO) obj);
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return unitIsEnabledMessageCompanion;
        }
    };

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = (~(i7 | i8)) | i2;
        int i10 = i8 | i2;
        int i11 = (~((~i2) | i)) | (~i10);
        int i12 = (~(i3 | i7 | i2)) | (~(i10 | i));
        int i13 = i2 + i + i4 + (528639218 * i6) + ((-532493036) * i5);
        int i14 = i13 * i13;
        int i15 = ((i2 * 873666089) - 1460666368) + (873666089 * i) + ((-875965520) * i9) + (437982760 * i11) + ((-437982760) * i12) + (435683328 * i4) + (1819279360 * i6) + ((-1621098496) * i5) + (586088448 * i14);
        int i16 = (i2 * (-1573143961)) + 2078511484 + (i * (-1573143961)) + (i9 * 1872) + (i11 * (-936)) + (i12 * 936) + (i4 * (-1573143025)) + (i6 * 123045422) + (i5 * (-1548035028)) + (i14 * 1845559296);
        switch (i15 + (i16 * i16 * 1848705024)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                SomaXpFilterBottomSheet somaXpFilterBottomSheet = (SomaXpFilterBottomSheet) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                int i17 = 2 % 2;
                int i18 = Messages_gKt + 53;
                ToggleMessageCompanion = i18 % 128;
                int i19 = i18 % 2;
                Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaXpFilterBottomSheet, zBooleanValue);
                int i20 = Messages_gKt + 123;
                ToggleMessageCompanion = i20 % 128;
                int i21 = i20 % 2;
                return unitIsEnabledMessageCompanion;
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return Messages_gKt(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public final void IsEnabledMessageCompanion(List<SomaXpCategoryFilterVO> list) {
        ArrayList arrayList;
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (list != null) {
            arrayList = new ArrayList();
            List<SomaXpCategoryFilterVO> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (SomaXpCategoryFilterVO somaXpCategoryFilterVO : list2) {
                List<SomaXpCategoryFilterItemVO> items = somaXpCategoryFilterVO.getItems();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                Iterator<T> it = items.iterator();
                while (it.hasNext()) {
                    int i4 = Messages_gKt + 103;
                    ToggleMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    arrayList3.add(SomaXpCategoryFilterItemVO.copy$default((SomaXpCategoryFilterItemVO) it.next(), null, null, false, false, 0, 0, 0, 0, null, null, null, null, null, null, null, false, null, 131071, null));
                    int i6 = ToggleMessageCompanion + 81;
                    Messages_gKt = i6 % 128;
                    int i7 = i6 % 2;
                }
                arrayList2.add(SomaXpCategoryFilterVO.copy$default(somaXpCategoryFilterVO, null, null, null, null, arrayList3, false, false, false, 239, null));
            }
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        this.ColorUtils = arrayList;
    }

    private final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.ColorUtilsCompanion.getValue();
        int i4 = ToggleMessageCompanion + 111;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final String IsEnabledMessageCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet) {
        String string;
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
            string = somaXpFilterBottomSheet.getString(R.string.ColorUtils);
            int i3 = 30 / 0;
        } else {
            Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
            string = somaXpFilterBottomSheet.getString(R.string.ColorUtils);
        }
        int i4 = ToggleMessageCompanion + 75;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 125;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 37;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
        int i3 = 52 / 0;
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        setStyle(1, R.style.IsEnabledMessage);
        super.onCreate(p0);
        int i4 = Messages_gKt + 81;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.getBehavior().setState(3);
        bottomSheetDialog.getBehavior().setHideable(true);
        bottomSheetDialog.getBehavior().setFitToContents(true);
        bottomSheetDialog.getBehavior().setSkipCollapsed(true);
        int i4 = Messages_gKt + 41;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBindingColorUtilsCompanion = SomaxpFiltersBottomsheetBinding.ColorUtilsCompanion(p0.cloneInContext(new ContextThemeWrapper(getActivity(), R.style.ColorUtils)));
        this.IsEnabledMessage = somaxpFiltersBottomsheetBindingColorUtilsCompanion;
        Object obj = null;
        if (somaxpFiltersBottomsheetBindingColorUtilsCompanion == null) {
            int i2 = Messages_gKt + 113;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaxpFiltersBottomsheetBindingColorUtilsCompanion = null;
        }
        LinearLayout linearLayoutIsEnabledMessage = somaxpFiltersBottomsheetBindingColorUtilsCompanion.IsEnabledMessage();
        int i4 = Messages_gKt + 85;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ArtificialStackFrames();
        ColorUtils(2042775903, -2042775900, new Object[]{this}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
        int i4 = Messages_gKt + 5;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpFilterBottomSheet somaXpFilterBottomSheet = (SomaXpFilterBottomSheet) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBinding = somaXpFilterBottomSheet.IsEnabledMessage;
        if (somaxpFiltersBottomsheetBinding == null) {
            int i2 = Messages_gKt + 73;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                throw null;
            }
            somaxpFiltersBottomsheetBinding = null;
        }
        somaxpFiltersBottomsheetBinding.IsEnabledMessageCompanion.setText(str);
        int i4 = ToggleMessageCompanion + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void ColorUtilsCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
        somaXpFilterBottomSheet.dismiss();
        int i4 = ToggleMessageCompanion + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(SomaXpFilterBottomSheet somaXpFilterBottomSheet) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
        somaXpFilterBottomSheet.WakelockPlusApiCompanion();
        List<SomaXpCategoryFilterVO> list = somaXpFilterBottomSheet.ColorUtils;
        if (list != null) {
            int i4 = Messages_gKt + 69;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i6 = Messages_gKt + 73;
                ToggleMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    ((SomaXpCategoryFilterVO) it.next()).removeSelected();
                    int i7 = 13 / 0;
                } else {
                    ((SomaXpCategoryFilterVO) it.next()).removeSelected();
                }
            }
        }
        RecyclerView.Adapter<?> adapter = somaXpFilterBottomSheet.FlutterError;
        if (adapter != null) {
            int i8 = Messages_gKt + 81;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            adapter.notifyDataSetChanged();
        }
        somaXpFilterBottomSheet.WakelockPlusApi.invoke(somaXpFilterBottomSheet.ColorUtils);
    }

    private static final void ColorUtils(SomaXpFilterBottomSheet somaXpFilterBottomSheet) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
        somaXpFilterBottomSheet.WakelockPlusApiCompanion.invoke(somaXpFilterBottomSheet.ColorUtils);
        somaXpFilterBottomSheet.dismiss();
        int i4 = Messages_gKt + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ArtificialStackFrames() {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet.ArtificialStackFrames():void");
    }

    private static final Unit FlutterError(SomaXpFilterBottomSheet somaXpFilterBottomSheet, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
        somaXpFilterBottomSheet.WakelockPlusApi.invoke(list);
        somaXpFilterBottomSheet.ToggleMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 23;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApi(SomaXpFilterBottomSheet somaXpFilterBottomSheet, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
        somaXpFilterBottomSheet.WakelockPlusApi.invoke(list);
        somaXpFilterBottomSheet.ToggleMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 27;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
        SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBinding = somaXpFilterBottomSheet.IsEnabledMessage;
        if (somaxpFiltersBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaxpFiltersBottomsheetBinding = null;
        }
        somaxpFiltersBottomsheetBinding.IsEnabledMessageCompanion.setEnabled(z);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return unit;
    }

    private static final Unit Messages_gKt(SomaXpFilterBottomSheet somaXpFilterBottomSheet, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
        somaXpFilterBottomSheet.WakelockPlusApi.invoke(list);
        somaXpFilterBottomSheet.ToggleMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 119;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return unit;
    }

    private static final Unit WakelockPlusApiCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
        somaXpFilterBottomSheet.ToggleMessage();
        somaXpFilterBottomSheet.WakelockPlusApi.invoke(list);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpFilterBottomSheet, "");
        SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBinding = somaXpFilterBottomSheet.IsEnabledMessage;
        if (somaxpFiltersBottomsheetBinding == null) {
            int i4 = ToggleMessageCompanion + 49;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaxpFiltersBottomsheetBinding = null;
        }
        somaxpFiltersBottomsheetBinding.IsEnabledMessageCompanion.setEnabled(z);
        Unit unit = Unit.INSTANCE;
        int i6 = ToggleMessageCompanion + 35;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpFullFilterAdapter somaXpFullFilterAdapter;
        final SomaXpFilterBottomSheet somaXpFilterBottomSheet = (SomaXpFilterBottomSheet) objArr[0];
        int i = 2 % 2;
        List<SomaXpCategoryFilterVO> list = somaXpFilterBottomSheet.ColorUtils;
        if (list != null) {
            if (((Boolean) ColorUtils(-2015862769, 2015862774, new Object[]{somaXpFilterBottomSheet}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils())).booleanValue()) {
                Drawable drawable = ContextCompat.getDrawable(somaXpFilterBottomSheet.requireContext(), R.drawable.ColorUtils);
                if (drawable != null) {
                    MiddleDividerItemDecoration middleDividerItemDecoration = new MiddleDividerItemDecoration(drawable);
                    SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBinding = somaXpFilterBottomSheet.IsEnabledMessage;
                    if (somaxpFiltersBottomsheetBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        somaxpFiltersBottomsheetBinding = null;
                    }
                    somaxpFiltersBottomsheetBinding.ColorUtils.addItemDecoration(middleDividerItemDecoration);
                }
                SomaXpCategoryFilterVO somaXpCategoryFilterVO = (SomaXpCategoryFilterVO) CollectionsKt.firstOrNull((List) list);
                if (somaXpCategoryFilterVO != null) {
                    int i2 = Messages_gKt + 25;
                    ToggleMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    int i4 = WhenMappings.$EnumSwitchMapping$0[somaXpCategoryFilterVO.getType().ordinal()];
                    if (i4 != 1) {
                        int i5 = ToggleMessageCompanion + 43;
                        Messages_gKt = i5 % 128;
                        int i6 = i5 % 2;
                        if (i4 != 2) {
                            SomaXpFilterAdapter somaXpFilterAdapter = new SomaXpFilterAdapter(somaXpCategoryFilterVO);
                            somaXpFilterBottomSheet.ToggleMessage();
                            somaXpFilterAdapter.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda9
                                private static int FlutterError = 0;
                                private static int IsEnabledMessageCompanion = 1;

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    int i7 = 2 % 2;
                                    int i8 = FlutterError + 81;
                                    IsEnabledMessageCompanion = i8 % 128;
                                    int i9 = i8 % 2;
                                    Unit unitIsEnabledMessageCompanion = SomaXpFilterBottomSheet.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (List) obj);
                                    int i10 = IsEnabledMessageCompanion + 21;
                                    FlutterError = i10 % 128;
                                    if (i10 % 2 == 0) {
                                        return unitIsEnabledMessageCompanion;
                                    }
                                    throw null;
                                }
                            });
                            somaXpFullFilterAdapter = somaXpFilterAdapter;
                        } else {
                            SomaXpFilterAdapter somaXpFilterAdapter2 = new SomaXpFilterAdapter(somaXpCategoryFilterVO);
                            somaXpFilterBottomSheet.ToggleMessage();
                            somaXpFilterAdapter2.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda7
                                private static int ColorUtilsCompanion = 0;
                                private static int IsEnabledMessageCompanion = 1;

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit unit;
                                    int i7 = 2 % 2;
                                    int i8 = ColorUtilsCompanion + 21;
                                    IsEnabledMessageCompanion = i8 % 128;
                                    if (i8 % 2 == 0) {
                                        unit = (Unit) SomaXpFilterBottomSheet.ColorUtils(-1969105772, 1969105773, new Object[]{this.FlutterError, (List) obj}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
                                        int i9 = 4 / 0;
                                    } else {
                                        unit = (Unit) SomaXpFilterBottomSheet.ColorUtils(-1969105772, 1969105773, new Object[]{this.FlutterError, (List) obj}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
                                    }
                                    int i10 = IsEnabledMessageCompanion + 5;
                                    ColorUtilsCompanion = i10 % 128;
                                    int i11 = i10 % 2;
                                    return unit;
                                }
                            });
                            somaXpFilterAdapter2.FlutterError(new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda8
                                private static int ColorUtilsCompanion = 1;
                                private static int IsEnabledMessageCompanion;

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    int i7 = 2 % 2;
                                    int i8 = IsEnabledMessageCompanion + 101;
                                    ColorUtilsCompanion = i8 % 128;
                                    if (i8 % 2 != 0) {
                                        return (Unit) SomaXpFilterBottomSheet.ColorUtils(541331165, -541331159, new Object[]{this.ColorUtils, Boolean.valueOf(((Boolean) obj).booleanValue())}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
                                    }
                                    Object obj2 = null;
                                    obj2.hashCode();
                                    throw null;
                                }
                            });
                            somaXpFullFilterAdapter = somaXpFilterAdapter2;
                        }
                    } else {
                        SomaXpFullFilterAdapter somaXpFullFilterAdapter2 = new SomaXpFullFilterAdapter(CollectionsKt.listOf(somaXpCategoryFilterVO), false, false, true);
                        somaXpFilterBottomSheet.ToggleMessage();
                        somaXpFullFilterAdapter2.ColorUtils(new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda6
                            private static int ColorUtils = 1;
                            private static int IsEnabledMessageCompanion;

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i7 = 2 % 2;
                                int i8 = ColorUtils + 51;
                                IsEnabledMessageCompanion = i8 % 128;
                                int i9 = i8 % 2;
                                Unit unitColorUtils = SomaXpFilterBottomSheet.ColorUtils(this.ColorUtilsCompanion, (List) obj);
                                int i10 = ColorUtils + 33;
                                IsEnabledMessageCompanion = i10 % 128;
                                int i11 = i10 % 2;
                                return unitColorUtils;
                            }
                        });
                        somaXpFullFilterAdapter = somaXpFullFilterAdapter2;
                    }
                    somaXpFilterBottomSheet.FlutterError = somaXpFullFilterAdapter;
                }
            } else {
                SomaXpFullFilterAdapter somaXpFullFilterAdapter3 = new SomaXpFullFilterAdapter(list, false, false, false, 14, null);
                somaXpFullFilterAdapter3.ColorUtils(new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda10
                    private static int FlutterError = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i7 = 2 % 2;
                        int i8 = FlutterError + 75;
                        IsEnabledMessageCompanion = i8 % 128;
                        int i9 = i8 % 2;
                        Unit unitIsEnabledMessage = SomaXpFilterBottomSheet.IsEnabledMessage(this.ColorUtils, (List) obj);
                        int i10 = IsEnabledMessageCompanion + 47;
                        FlutterError = i10 % 128;
                        if (i10 % 2 != 0) {
                            return unitIsEnabledMessage;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                });
                somaXpFullFilterAdapter3.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet$$ExternalSyntheticLambda11
                    private static int IsEnabledMessage = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit unitIsEnabledMessage;
                        int i7 = 2 % 2;
                        int i8 = IsEnabledMessageCompanion + 3;
                        IsEnabledMessage = i8 % 128;
                        if (i8 % 2 == 0) {
                            unitIsEnabledMessage = SomaXpFilterBottomSheet.IsEnabledMessage(this.ColorUtilsCompanion, ((Boolean) obj).booleanValue());
                            int i9 = 14 / 0;
                        } else {
                            unitIsEnabledMessage = SomaXpFilterBottomSheet.IsEnabledMessage(this.ColorUtilsCompanion, ((Boolean) obj).booleanValue());
                        }
                        int i10 = IsEnabledMessageCompanion + 49;
                        IsEnabledMessage = i10 % 128;
                        if (i10 % 2 != 0) {
                            return unitIsEnabledMessage;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                });
                somaXpFilterBottomSheet.FlutterError = somaXpFullFilterAdapter3;
            }
            SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBinding2 = somaXpFilterBottomSheet.IsEnabledMessage;
            if (somaxpFiltersBottomsheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaxpFiltersBottomsheetBinding2 = null;
            }
            somaxpFiltersBottomsheetBinding2.ColorUtils.setAdapter(somaXpFilterBottomSheet.FlutterError);
            SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBinding3 = somaXpFilterBottomSheet.IsEnabledMessage;
            if (somaxpFiltersBottomsheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaxpFiltersBottomsheetBinding3 = null;
            }
            somaxpFiltersBottomsheetBinding3.ColorUtils.setLayoutManager(new LinearLayoutManager(somaXpFilterBottomSheet.getContext()));
            somaXpFilterBottomSheet.ToggleMessage();
        }
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        boolean z = false;
        int i = 2 % 2;
        List<SomaXpCategoryFilterVO> list = ((SomaXpFilterBottomSheet) objArr[0]).ColorUtils;
        if (list != null) {
            int i2 = ToggleMessageCompanion + 121;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            if (list.size() == 1) {
                int i4 = ToggleMessageCompanion + 61;
                Messages_gKt = i4 % 128;
                if (i4 % 2 == 0) {
                    z = true;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ToggleMessage() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet.Messages_gKt
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L1b
            boolean r1 = r11.WakelockPlusApiCompanionExternalSyntheticLambda1()
            r4 = 44
            int r4 = r4 / r3
            r1 = r1 ^ r2
            if (r1 == 0) goto L54
            goto L21
        L1b:
            boolean r1 = r11.WakelockPlusApiCompanionExternalSyntheticLambda1()
            if (r1 != 0) goto L54
        L21:
            int r1 = br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet.Messages_gKt
            int r1 = r1 + 119
            int r4 = r1 % 128
            br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet.ToggleMessageCompanion = r4
            int r1 = r1 % r0
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r6[r3] = r11
            int r7 = io.reactivex.internal.operators.single.SingleDoOnDispose.ColorUtils()
            int r8 = io.reactivex.internal.operators.single.SingleDoOnDispose.ColorUtils()
            int r10 = io.reactivex.internal.operators.single.SingleDoOnDispose.ColorUtils()
            int r9 = io.reactivex.internal.operators.single.SingleDoOnDispose.ColorUtils()
            r5 = 568414599(0x21e15187, float:1.5268173E-18)
            r4 = -568414591(0xffffffffde1eae81, float:-2.8585546E18)
            java.lang.Object r1 = ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L54
            r11.WakelockPlusApiCompanion()
            return
        L54:
            java.lang.Object[] r6 = new java.lang.Object[r2]
            r6[r3] = r11
            int r7 = io.reactivex.internal.operators.single.SingleDoOnDispose.ColorUtils()
            int r8 = io.reactivex.internal.operators.single.SingleDoOnDispose.ColorUtils()
            int r10 = io.reactivex.internal.operators.single.SingleDoOnDispose.ColorUtils()
            int r9 = io.reactivex.internal.operators.single.SingleDoOnDispose.ColorUtils()
            r5 = -815643254(0xffffffffcf62458a, float:-3.796208E9)
            r4 = 815643256(0x309dba78, float:1.1476251E-9)
            ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            int r1 = br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet.ToggleMessageCompanion
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet.Messages_gKt = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheet.ToggleMessage():void");
    }

    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (!ToggleMessageCompanion() || IsEnabledMessageCompanion() <= 0) {
            int i4 = Messages_gKt + 21;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = ToggleMessageCompanion + 71;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        List<SomaXpCategoryFilterVO> list;
        boolean z = false;
        SomaXpFilterBottomSheet somaXpFilterBottomSheet = (SomaXpFilterBottomSheet) objArr[0];
        int i = 2 % 2;
        if (((Boolean) ColorUtils(-2015862769, 2015862774, new Object[]{somaXpFilterBottomSheet}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils())).booleanValue() && (list = somaXpFilterBottomSheet.ColorUtils) != null) {
            int i2 = Messages_gKt + 125;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            SomaXpCategoryFilterVO somaXpCategoryFilterVO = (SomaXpCategoryFilterVO) CollectionsKt.firstOrNull((List) list);
            if (somaXpCategoryFilterVO != null) {
                int i4 = Messages_gKt + 69;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (somaXpCategoryFilterVO.getShouldShowClearButton()) {
                    int i6 = Messages_gKt + 95;
                    ToggleMessageCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        somaXpCategoryFilterVO.hasSelectedFilter();
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    if (somaXpCategoryFilterVO.hasSelectedFilter()) {
                        z = true;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    private final boolean ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = true ^ ((Boolean) ColorUtils(-2015862769, 2015862774, new Object[]{this}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils())).booleanValue();
        int i4 = Messages_gKt + 123;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String string;
        SomaXpFilterBottomSheet somaXpFilterBottomSheet = (SomaXpFilterBottomSheet) objArr[0];
        int i = 2 % 2;
        SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBinding = somaXpFilterBottomSheet.IsEnabledMessage;
        if (somaxpFiltersBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaxpFiltersBottomsheetBinding = null;
        }
        TextView textView = somaxpFiltersBottomsheetBinding.ColorUtilsCompanion;
        if (somaXpFilterBottomSheet.ToggleMessageCompanion()) {
            string = somaXpFilterBottomSheet.getString(R.string.IsEnabledMessageCompanion, Integer.valueOf(somaXpFilterBottomSheet.IsEnabledMessageCompanion()));
            int i2 = ToggleMessageCompanion + 35;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
        } else {
            string = somaXpFilterBottomSheet.getString(R.string.IsEnabledMessage);
        }
        textView.setText(string);
        SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBinding2 = somaXpFilterBottomSheet.IsEnabledMessage;
        if (somaxpFiltersBottomsheetBinding2 == null) {
            int i4 = ToggleMessageCompanion + 13;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaxpFiltersBottomsheetBinding2 = null;
        }
        TextView textView2 = somaxpFiltersBottomsheetBinding2.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(textView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{textView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        return null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        SomaxpFiltersBottomsheetBinding somaxpFiltersBottomsheetBinding = this.IsEnabledMessage;
        if (somaxpFiltersBottomsheetBinding == null) {
            int i5 = i3 + 103;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = Messages_gKt + 67;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            somaxpFiltersBottomsheetBinding = null;
        }
        TextView textView = somaxpFiltersBottomsheetBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        ExtentionsKt.FlutterError(textView);
    }

    private final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        List<SomaXpCategoryFilterVO> list = this.ColorUtils;
        int i2 = 0;
        if (list != null) {
            int i3 = ToggleMessageCompanion + 91;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                boolean z = list instanceof Collection;
                throw null;
            }
            List<SomaXpCategoryFilterVO> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                int i4 = ToggleMessageCompanion + 43;
                loop0: while (true) {
                    Messages_gKt = i4 % 128;
                    int i5 = i4 % 2;
                    while (it.hasNext()) {
                        if (!(!((SomaXpCategoryFilterVO) it.next()).hasSelectedFilter()) && (i2 = i2 + 1) < 0) {
                            break;
                        }
                    }
                    CollectionsKt.throwCountOverflow();
                    i4 = ToggleMessageCompanion + 5;
                }
            }
        }
        return i2;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return unitFlutterError;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpFilterBottomSheet somaXpFilterBottomSheet = (SomaXpFilterBottomSheet) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpFilterBottomSheet, view);
        if (i3 != 0) {
            return null;
        }
        int i4 = 22 / 0;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpFilterBottomSheet somaXpFilterBottomSheet = (SomaXpFilterBottomSheet) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(somaXpFilterBottomSheet, list);
        int i4 = ToggleMessageCompanion + 107;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessageCompanion(String p0) {
        ColorUtils(478497671, -478497671, new Object[]{this, p0}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
    }

    public final void IsEnabledMessageCompanion(Function1<? super List<SomaXpCategoryFilterVO>, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApi = p0;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(Function1<? super List<SomaXpCategoryFilterVO>, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanion = p0;
        int i4 = Messages_gKt + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 97;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion = num;
        int i5 = i2 + 81;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        ColorUtils(815643256, -815643254, new Object[]{this}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
    }

    private final boolean WakelockPlusApiCompanioncodec2() {
        return ((Boolean) ColorUtils(-568414591, 568414599, new Object[]{this}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils())).booleanValue();
    }

    private final void WakelockPlusApi() {
        ColorUtils(2042775903, -2042775900, new Object[]{this}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
    }

    private final boolean Messages_gKt() {
        return ((Boolean) ColorUtils(-2015862769, 2015862774, new Object[]{this}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils())).booleanValue();
    }

    private static /* synthetic */ void ToggleMessageCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(somaXpFilterBottomSheet);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 95;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(somaXpFilterBottomSheet);
                Callback.onClick_exit();
                int i4 = 96 / 0;
            } else {
                IsEnabledMessage(somaXpFilterBottomSheet);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(SomaXpFilterBottomSheet somaXpFilterBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(somaXpFilterBottomSheet);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 111;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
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

    public static /* synthetic */ Unit IsEnabledMessage() {
        return (Unit) ColorUtils(-535814719, 535814726, new Object[0], SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(somaXpCategoryFilterItemVO);
        int i4 = Messages_gKt + 33;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtils(SomaXpFilterBottomSheet somaXpFilterBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaXpFilterBottomSheet, view);
        int i4 = ToggleMessageCompanion + 125;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCodec();
            throw null;
        }
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec();
        int i3 = Messages_gKt + 81;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCodec;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(somaXpFilterBottomSheet, view);
        int i4 = ToggleMessageCompanion + 89;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
    }

    public static /* synthetic */ String FlutterError(SomaXpFilterBottomSheet somaXpFilterBottomSheet) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaXpFilterBottomSheet);
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        int i5 = ToggleMessageCompanion + 113;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return strIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpFilterBottomSheet somaXpFilterBottomSheet, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(somaXpFilterBottomSheet, z);
        int i4 = Messages_gKt + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(SomaXpFilterBottomSheet somaXpFilterBottomSheet, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(somaXpFilterBottomSheet, list);
        int i4 = Messages_gKt + 93;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet, List list) {
        return (Unit) ColorUtils(-1969105772, 1969105773, new Object[]{somaXpFilterBottomSheet, list}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(SomaXpFilterBottomSheet somaXpFilterBottomSheet, boolean z) {
        return (Unit) ColorUtils(541331165, -541331159, new Object[]{somaXpFilterBottomSheet, Boolean.valueOf(z)}, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[SomaXpCategoryFilterVO.Type.values().length];
            try {
                iArr[SomaXpCategoryFilterVO.Type.ColorUtilsCompanion.ordinal()] = 1;
                int i = IsEnabledMessage + 3;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaXpCategoryFilterVO.Type.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpFilterBottomSheet somaXpFilterBottomSheet, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(somaXpFilterBottomSheet, list);
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpFilterBottomSheet somaXpFilterBottomSheet, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(somaXpFilterBottomSheet, list);
        int i4 = ToggleMessageCompanion + 79;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCompanion;
        }
        throw null;
    }
}
