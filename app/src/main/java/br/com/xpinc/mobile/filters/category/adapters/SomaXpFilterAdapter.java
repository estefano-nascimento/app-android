package br.com.xpinc.mobile.filters.category.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO;
import br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter;
import br.com.xpinc.mobile.filters.category.util.PeriodFilterDatePickerHelper;
import br.com.xpinc.mobile.filters.category.util.PeriodFilterRadioButtonHelper;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.filters.R;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpFilterBottomsheetCheckboxViewBinding;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpFilterBottomsheetPeriodViewBinding;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpFilterBottomsheetRadiobuttonViewBinding;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpFilterBottomsheetRangeViewBinding;
import com.google.android.gms.measurement.internal.zzga;
import com.google.android.material.slider.RangeSlider;
import com.google.crypto.tink.util.SecretBytes;
import com.xpinc.soma.progress.SomaSlider;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.utils.ContextExtensionKt;
import io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\n\u0010\u0015R6\u0010\u0018\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017\u0012\u0004\u0012\u00020\t0\u00168\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\t0\u00168\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u0013\u0010\u001bR.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\t0\u00168\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b\"\u0004\b\u0013\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFilterAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFilterAdapter$ViewHolder;", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "p0", "<init>", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;)V", "", "p1", "", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFilterAdapter$ViewHolder;I)V", "Landroid/view/ViewGroup;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFilterAdapter$ViewHolder;", "getItemCount", "()I", "getItemViewType", "(I)I", "FlutterError", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "()Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "Lkotlin/Function1;", "", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "ToggleMessageCompanion", "()Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpFilterAdapter extends RecyclerView.Adapter<ViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    private Function1<? super List<SomaXpCategoryFilterVO>, Unit> ColorUtils;
    private final SomaXpCategoryFilterVO FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function1<? super Boolean, Unit> ColorUtilsCompanion;
    private Function1<? super SomaXpCategoryFilterItemVO, Unit> IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = (~(i7 | i4)) | i2;
        int i9 = ~i4;
        int i10 = i7 | i2;
        int i11 = (~(i6 | i9 | i2)) | (~(i10 | i4));
        int i12 = (~i10) | (~(i9 | (~i2)));
        int i13 = i2 + i4 + i + (1353909401 * i3) + ((-1351514252) * i5);
        int i14 = i13 * i13;
        int i15 = (1883508457 * i2) + 799145984 + ((-1483212659) * i4) + (2050486552 * i8) + (i11 * 1122240372) + (1122240372 * i12) + ((-360972288) * i) + (337379328 * i3) + ((-1540358144) * i5) + (669122560 * i14);
        int i16 = ((i2 * 521834465) - 1171472169) + (i4 * 521833829) + (i8 * (-424)) + (i11 * 212) + (i12 * 212) + (i * 521834041) + (i3 * 1123214353) + (i5 * (-684621612)) + (i14 * 1028784128);
        int i17 = i15 + (i16 * i16 * 1635647488);
        return i17 != 1 ? i17 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpFilterAdapter somaXpFilterAdapter = (SomaXpFilterAdapter) objArr[0];
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(new Object[]{somaXpFilterAdapter, (ViewHolder) viewHolder, Integer.valueOf(iIntValue)}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1405929835, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1405929836, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
        int i4 = ColorUtilsCompanion + 63;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ViewHolder viewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i5 = ToggleMessage + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return viewHolderIsEnabledMessageCompanion;
    }

    public SomaXpFilterAdapter(SomaXpCategoryFilterVO somaXpCategoryFilterVO) {
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterVO, "");
        this.FlutterError = somaXpCategoryFilterVO;
        this.ColorUtils = new Function1() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 1;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Unit unitIsEnabledMessageCompanion = SomaXpFilterAdapter.IsEnabledMessageCompanion();
                int i4 = FlutterError + 75;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        this.IsEnabledMessageCompanion = new Function1() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 115;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Unit unitIsEnabledMessage = SomaXpFilterAdapter.IsEnabledMessage((SomaXpCategoryFilterItemVO) obj);
                int i4 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        this.ColorUtilsCompanion = new Function1() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Unit unitColorUtils = SomaXpFilterAdapter.ColorUtils();
                int i4 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        };
    }

    private static final Unit WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 109;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit Messages_gKt() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpFilterAdapter somaXpFilterAdapter = (SomaXpFilterAdapter) objArr[0];
        ViewHolder viewHolder = (ViewHolder) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewHolder, "");
        SomaXpCategoryFilterVO somaXpCategoryFilterVO = somaXpFilterAdapter.FlutterError;
        int i4 = WhenMappings.$EnumSwitchMapping$0[somaXpCategoryFilterVO.getType().ordinal()];
        if (i4 == 1) {
            ViewHolder.ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{viewHolder, somaXpCategoryFilterVO.getItems().get(iIntValue)}, -51002330, 51002330, zzga.ColorUtils());
            return null;
        }
        if (i4 == 2) {
            viewHolder.IsEnabledMessage(somaXpCategoryFilterVO.getItems().get(iIntValue));
            return null;
        }
        int i5 = ToggleMessage + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0 ? i4 != 3 : i4 != 5) {
            if (i4 != 4) {
                Reflection.getOrCreateKotlinClass(somaXpCategoryFilterVO.getClass()).getSimpleName();
                return null;
            }
            viewHolder.IsEnabledMessageCompanion(somaXpCategoryFilterVO.getItems().get(iIntValue));
            return null;
        }
        viewHolder.ColorUtils(somaXpCategoryFilterVO.getItems().get(iIntValue));
        int i6 = ToggleMessage + 23;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 14 / 0;
        }
        return null;
    }

    private ViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i3 = WhenMappings.$EnumSwitchMapping$0[this.FlutterError.getType().ordinal()];
        if (i3 != 1) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 37;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            if (i3 == 2) {
                i = R.layout.ColorUtils;
            } else if (i3 != 3) {
                int i7 = i4 + 19;
                int i8 = i7 % 128;
                ToggleMessage = i8;
                int i9 = i7 % 2;
                if (i3 != 4) {
                    int i10 = i8 + 75;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    if (i3 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = R.layout.ColorUtils;
                } else {
                    i = R.layout.WakelockPlusApi;
                }
            } else {
                i = R.layout.ToggleMessage;
            }
        } else {
            i = R.layout.WakelockPlusApiCompanion;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.getItems().size();
        int i4 = ToggleMessage + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iOrdinal = this.FlutterError.getType().ordinal();
        int i4 = ColorUtilsCompanion + 13;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return iOrdinal;
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\tJ%\u0010\u0012\u001a\u00020\u0007*\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\f\u0010\u0016J%\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u00172\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\b\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001b\u0010\u0014\u001a\u00020\u001b8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u0012\u0010\u001dR\u001b\u0010\b\u001a\u00020\u001e8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u000e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFilterAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFilterAdapter;Landroid/view/View;)V", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)V", "", "", "ColorUtils", "(Z)I", "FlutterError", "Lcom/xpinc/soma/toggles/SomaRadioButton;", "", "p1", "ColorUtilsCompanion", "(Lcom/xpinc/soma/toggles/SomaRadioButton;Ljava/lang/String;Z)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpFilterBottomsheetRangeViewBinding;", "(Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpFilterBottomsheetRangeViewBinding;)V", "Landroid/graphics/drawable/Drawable;", "Landroid/content/Context;", "(Landroid/graphics/drawable/Drawable;Landroid/content/Context;Z)V", "Landroid/view/View;", "Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterDatePickerHelper;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterDatePickerHelper;", "Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterRadioButtonHelper;", "()Lbr/com/xpinc/mobile/filters/category/util/PeriodFilterRadioButtonHelper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int ToggleMessageCompanion = 1;
        private final View ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Lazy IsEnabledMessage;
        final /* synthetic */ SomaXpFilterAdapter IsEnabledMessage;
        private final Lazy IsEnabledMessageCompanion;

        public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
            int i7 = ~i4;
            int i8 = ~((~i5) | i7);
            int i9 = ~i3;
            int i10 = i8 | (~(i9 | i5)) | (~(i4 | i5));
            int i11 = i7 | i5;
            int i12 = i9 | i11;
            int i13 = i4 + i5 + i + ((-1542968645) * i2) + (1789173782 * i6);
            int i14 = i13 * i13;
            int i15 = (1553370224 * i4) + 752877568 + ((-368479342) * i5) + (i10 * 1186558865) + (1921849566 * i11) + (1186558865 * i12) + ((-1555038208) * i) + (1802502144 * i2) + (148897792 * i6) + (289275904 * i14);
            int i16 = (i4 * (-930071408)) + 1959937684 + (i5 * (-930070194)) + (i10 * 607) + (i11 * (-1214)) + (i12 * 607) + (i * (-930070801)) + (i2 * 1059663509) + (i6 * (-1428764534)) + (i14 * 484573184);
            int i17 = i15 + (i16 * i16 * 411172864);
            return i17 != 1 ? i17 != 2 ? i17 != 3 ? FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final SomaXpFilterAdapter somaXpFilterAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.IsEnabledMessage = somaXpFilterAdapter;
            this.ColorUtilsCompanion = view;
            this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$ViewHolder$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i = 2 % 2;
                    int i2 = FlutterError + 89;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    PeriodFilterDatePickerHelper periodFilterDatePickerHelperColorUtilsCompanion = SomaXpFilterAdapter.ViewHolder.ColorUtilsCompanion(this.ColorUtilsCompanion, somaXpFilterAdapter);
                    int i4 = FlutterError + 43;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return periodFilterDatePickerHelperColorUtilsCompanion;
                }
            });
            this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$ViewHolder$$ExternalSyntheticLambda1
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    PeriodFilterRadioButtonHelper periodFilterRadioButtonHelperIsEnabledMessageCompanion;
                    int i = 2 % 2;
                    int i2 = ColorUtils + 51;
                    IsEnabledMessage = i2 % 128;
                    if (i2 % 2 != 0) {
                        periodFilterRadioButtonHelperIsEnabledMessageCompanion = SomaXpFilterAdapter.ViewHolder.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, somaXpFilterAdapter);
                        int i3 = 60 / 0;
                    } else {
                        periodFilterRadioButtonHelperIsEnabledMessageCompanion = SomaXpFilterAdapter.ViewHolder.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, somaXpFilterAdapter);
                    }
                    int i4 = ColorUtils + 49;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 59 / 0;
                    }
                    return periodFilterRadioButtonHelperIsEnabledMessageCompanion;
                }
            });
        }

        public static final /* synthetic */ void IsEnabledMessage(SomaxpFilterBottomsheetRangeViewBinding somaxpFilterBottomsheetRangeViewBinding) {
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{somaxpFilterBottomsheetRangeViewBinding}, 1775570646, -1775570645, zzga.ColorUtils());
            } else {
                ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{somaxpFilterBottomsheetRangeViewBinding}, 1775570646, -1775570645, zzga.ColorUtils());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        private final PeriodFilterDatePickerHelper ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 79;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PeriodFilterDatePickerHelper periodFilterDatePickerHelper = (PeriodFilterDatePickerHelper) this.IsEnabledMessageCompanion.getValue();
            int i3 = ToggleMessageCompanion + 19;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return periodFilterDatePickerHelper;
        }

        private static final PeriodFilterDatePickerHelper IsEnabledMessage(ViewHolder viewHolder, SomaXpFilterAdapter somaXpFilterAdapter) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(viewHolder, "");
            Intrinsics.checkNotNullParameter(somaXpFilterAdapter, "");
            Context context = viewHolder.ColorUtilsCompanion.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            PeriodFilterDatePickerHelper periodFilterDatePickerHelper = new PeriodFilterDatePickerHelper(context, somaXpFilterAdapter.IsEnabledMessage());
            int i2 = ColorUtils + 49;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return periodFilterDatePickerHelper;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private final PeriodFilterRadioButtonHelper FlutterError() {
            PeriodFilterRadioButtonHelper periodFilterRadioButtonHelper;
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 3;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                periodFilterRadioButtonHelper = (PeriodFilterRadioButtonHelper) this.IsEnabledMessage.getValue();
                int i3 = 7 / 0;
            } else {
                periodFilterRadioButtonHelper = (PeriodFilterRadioButtonHelper) this.IsEnabledMessage.getValue();
            }
            int i4 = ColorUtils + 73;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return periodFilterRadioButtonHelper;
        }

        private static final PeriodFilterRadioButtonHelper ColorUtils(ViewHolder viewHolder, SomaXpFilterAdapter somaXpFilterAdapter) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(viewHolder, "");
            Intrinsics.checkNotNullParameter(somaXpFilterAdapter, "");
            Context context = viewHolder.ColorUtilsCompanion.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            PeriodFilterRadioButtonHelper periodFilterRadioButtonHelper = new PeriodFilterRadioButtonHelper(context, somaXpFilterAdapter.IsEnabledMessage());
            int i2 = ColorUtils + 87;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return periodFilterRadioButtonHelper;
        }

        public final void IsEnabledMessage(final SomaXpCategoryFilterItemVO p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            final SomaxpFilterBottomsheetCheckboxViewBinding somaxpFilterBottomsheetCheckboxViewBindingColorUtils = SomaxpFilterBottomsheetCheckboxViewBinding.ColorUtils(this.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(somaxpFilterBottomsheetCheckboxViewBindingColorUtils, "");
            somaxpFilterBottomsheetCheckboxViewBindingColorUtils.ColorUtilsCompanion.setText(p0.getLabel());
            somaxpFilterBottomsheetCheckboxViewBindingColorUtils.ColorUtilsCompanion.setTextColor(ColorUtils(p0.isSelected()));
            somaxpFilterBottomsheetCheckboxViewBindingColorUtils.ColorUtilsCompanion.setOnCheckedChangeListener(null);
            somaxpFilterBottomsheetCheckboxViewBindingColorUtils.ColorUtilsCompanion.setChecked(p0.isSelected());
            SomaCheckBox somaCheckBox = somaxpFilterBottomsheetCheckboxViewBindingColorUtils.ColorUtilsCompanion;
            final SomaXpFilterAdapter somaXpFilterAdapter = this.IsEnabledMessage;
            somaCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$ViewHolder$$ExternalSyntheticLambda2
                private static int FlutterError = 0;
                private static int WakelockPlusApi = 1;

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 27;
                    WakelockPlusApi = i3 % 128;
                    if (i3 % 2 == 0) {
                        SomaXpFilterAdapter.ViewHolder.ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{p0, somaXpFilterAdapter, somaxpFilterBottomsheetCheckboxViewBindingColorUtils, this, Boolean.valueOf(z)}, 278859369, -278859366, zzga.ColorUtils());
                        int i4 = 63 / 0;
                    } else {
                        SomaXpFilterAdapter.ViewHolder.ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{p0, somaXpFilterAdapter, somaxpFilterBottomsheetCheckboxViewBindingColorUtils, this, Boolean.valueOf(z)}, 278859369, -278859366, zzga.ColorUtils());
                    }
                    int i5 = WakelockPlusApi + 75;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            int i2 = ColorUtils + 71;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        private static final void FlutterError(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO, SomaXpFilterAdapter somaXpFilterAdapter, SomaxpFilterBottomsheetCheckboxViewBinding somaxpFilterBottomsheetCheckboxViewBinding, ViewHolder viewHolder, boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtils + 1;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
            Intrinsics.checkNotNullParameter(somaXpFilterAdapter, "");
            Intrinsics.checkNotNullParameter(somaxpFilterBottomsheetCheckboxViewBinding, "");
            Intrinsics.checkNotNullParameter(viewHolder, "");
            somaXpCategoryFilterItemVO.setSelected(z);
            somaXpFilterAdapter.ToggleMessageCompanion().invoke(CollectionsKt.listOf(somaXpFilterAdapter.IsEnabledMessage()));
            somaXpFilterAdapter.FlutterError().invoke(somaXpCategoryFilterItemVO);
            somaxpFilterBottomsheetCheckboxViewBinding.ColorUtilsCompanion.setTextColor(viewHolder.ColorUtils(somaXpCategoryFilterItemVO.isSelected()));
            int i4 = ColorUtils + 67;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0039 A[PHI: r1
          0x0039: PHI (r1v8 android.content.Context) = (r1v5 android.content.Context), (r1v10 android.content.Context) binds: [B:8:0x002b, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r1
          0x002d: PHI (r1v6 android.content.Context) = (r1v5 android.content.Context), (r1v10 android.content.Context) binds: [B:8:0x002b, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final int ColorUtils(boolean r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter.ViewHolder.ColorUtils
                int r1 = r1 + 3
                int r2 = r1 % 128
                br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter.ViewHolder.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L22
                android.view.View r1 = r4.ColorUtilsCompanion
                android.content.Context r1 = r1.getContext()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                r2 = 47
                int r2 = r2 / 0
                r2 = 1
                r5 = r5 ^ r2
                if (r5 == r2) goto L39
                goto L2d
            L22:
                android.view.View r1 = r4.ColorUtilsCompanion
                android.content.Context r1 = r1.getContext()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                if (r5 == 0) goto L39
            L2d:
                int r5 = br.com.xpinc.mobile.soma.filters.R.attr.IsEnabledMessageCompanion
                int r2 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter.ViewHolder.ColorUtils
                int r2 = r2 + 69
                int r3 = r2 % 128
                br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter.ViewHolder.ToggleMessageCompanion = r3
                int r2 = r2 % r0
                goto L3b
            L39:
                int r5 = br.com.xpinc.mobile.soma.filters.R.attr.FlutterError
            L3b:
                int r5 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r1, r5)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter.ViewHolder.ColorUtils(boolean):int");
        }

        private static final void ColorUtils(SomaXpFilterAdapter somaXpFilterAdapter, SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO, ViewHolder viewHolder, SomaxpFilterBottomsheetRadiobuttonViewBinding somaxpFilterBottomsheetRadiobuttonViewBinding, boolean z) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 97;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(somaXpFilterAdapter, "");
                Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
                Intrinsics.checkNotNullParameter(viewHolder, "");
                Intrinsics.checkNotNullParameter(somaxpFilterBottomsheetRadiobuttonViewBinding, "");
                somaXpFilterAdapter.IsEnabledMessage().getItems().iterator();
                throw null;
            }
            Intrinsics.checkNotNullParameter(somaXpFilterAdapter, "");
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
            Intrinsics.checkNotNullParameter(viewHolder, "");
            Intrinsics.checkNotNullParameter(somaxpFilterBottomsheetRadiobuttonViewBinding, "");
            Iterator<T> it = somaXpFilterAdapter.IsEnabledMessage().getItems().iterator();
            while (!(!it.hasNext())) {
                ((SomaXpCategoryFilterItemVO) it.next()).setSelected(false);
                int i3 = ToggleMessageCompanion + 37;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
            somaXpCategoryFilterItemVO.setSelected(z);
            somaXpFilterAdapter.notifyDataSetChanged();
            somaXpFilterAdapter.ToggleMessageCompanion().invoke(CollectionsKt.listOf(somaXpFilterAdapter.IsEnabledMessage()));
            SomaRadioButton somaRadioButton = somaxpFilterBottomsheetRadiobuttonViewBinding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaRadioButton, "");
            ColorUtilsCompanion(somaRadioButton, somaXpCategoryFilterItemVO.getIcon(), somaXpCategoryFilterItemVO.isSelected());
            somaxpFilterBottomsheetRadiobuttonViewBinding.FlutterError.setTextColor(viewHolder.ColorUtils(somaXpCategoryFilterItemVO.isSelected()));
        }

        private static /* synthetic */ Object FlutterError(Object[] objArr) {
            final ViewHolder viewHolder = (ViewHolder) objArr[0];
            final SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) objArr[1];
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
            final SomaxpFilterBottomsheetRadiobuttonViewBinding somaxpFilterBottomsheetRadiobuttonViewBindingFlutterError = SomaxpFilterBottomsheetRadiobuttonViewBinding.FlutterError(viewHolder.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(somaxpFilterBottomsheetRadiobuttonViewBindingFlutterError, "");
            somaxpFilterBottomsheetRadiobuttonViewBindingFlutterError.FlutterError.setText(somaXpCategoryFilterItemVO.getLabel());
            somaxpFilterBottomsheetRadiobuttonViewBindingFlutterError.FlutterError.setOnCheckedChangeListener(null);
            somaxpFilterBottomsheetRadiobuttonViewBindingFlutterError.FlutterError.setChecked(somaXpCategoryFilterItemVO.isSelected());
            SomaRadioButton somaRadioButton = somaxpFilterBottomsheetRadiobuttonViewBindingFlutterError.FlutterError;
            final SomaXpFilterAdapter somaXpFilterAdapter = viewHolder.IsEnabledMessage;
            somaRadioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$ViewHolder$$ExternalSyntheticLambda3
                private static int IsEnabledMessage = 0;
                private static int WakelockPlusApiCompanion = 1;

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 81;
                    WakelockPlusApiCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    SomaXpFilterAdapter.ViewHolder.ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{somaXpFilterAdapter, somaXpCategoryFilterItemVO, viewHolder, somaxpFilterBottomsheetRadiobuttonViewBindingFlutterError, Boolean.valueOf(z)}, 1174897800, -1174897798, zzga.ColorUtils());
                    int i5 = IsEnabledMessage + 105;
                    WakelockPlusApiCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            SomaRadioButton somaRadioButton2 = somaxpFilterBottomsheetRadiobuttonViewBindingFlutterError.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaRadioButton2, "");
            ColorUtilsCompanion(somaRadioButton2, somaXpCategoryFilterItemVO.getIcon(), somaXpCategoryFilterItemVO.isSelected());
            int i2 = ToggleMessageCompanion + 39;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return null;
            }
            throw null;
        }

        private static void ColorUtilsCompanion(SomaRadioButton somaRadioButton, String str, boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 119;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str2 = str;
            if (str2 != null) {
                int i5 = i2 + 9;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                if (str2.length() != 0) {
                    int i7 = ColorUtils + 63;
                    ToggleMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    Context context = somaRadioButton.getContext();
                    Context context2 = somaRadioButton.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    Drawable drawable = context.getDrawable(ExtentionsKt.IsEnabledMessage(context2, str));
                    Context context3 = somaRadioButton.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "");
                    IsEnabledMessage(drawable, context3, z);
                    somaRadioButton.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
                    int i9 = ColorUtils + 65;
                    ToggleMessageCompanion = i9 % 128;
                    int i10 = i9 % 2;
                    return;
                }
            }
            somaRadioButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }

        private static final Unit IsEnabledMessage(SomaXpFilterAdapter somaXpFilterAdapter, boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtils + 29;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(somaXpFilterAdapter, "");
            ((Function1) SomaXpFilterAdapter.ColorUtils(new Object[]{somaXpFilterAdapter}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1612887746, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1612887748, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).invoke(Boolean.valueOf(z));
            somaXpFilterAdapter.notifyDataSetChanged();
            Unit unit = Unit.INSTANCE;
            int i4 = ToggleMessageCompanion + 29;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        private static final Unit ColorUtils(SomaXpFilterAdapter somaXpFilterAdapter, SomaXpCategoryFilterVO somaXpCategoryFilterVO) {
            int i = 2 % 2;
            int i2 = ColorUtils + 43;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(somaXpFilterAdapter, "");
                Intrinsics.checkNotNullParameter(somaXpCategoryFilterVO, "");
                somaXpFilterAdapter.ToggleMessageCompanion().invoke(CollectionsKt.listOf(somaXpCategoryFilterVO));
                ((Function1) SomaXpFilterAdapter.ColorUtils(new Object[]{somaXpFilterAdapter}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1612887746, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1612887748, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).invoke(Boolean.TRUE);
                somaXpFilterAdapter.notifyDataSetChanged();
                Unit unit = Unit.INSTANCE;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(somaXpFilterAdapter, "");
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterVO, "");
            somaXpFilterAdapter.ToggleMessageCompanion().invoke(CollectionsKt.listOf(somaXpCategoryFilterVO));
            ((Function1) SomaXpFilterAdapter.ColorUtils(new Object[]{somaXpFilterAdapter}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1612887746, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1612887748, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).invoke(Boolean.TRUE);
            somaXpFilterAdapter.notifyDataSetChanged();
            Unit unit2 = Unit.INSTANCE;
            int i3 = ColorUtils + 71;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return unit2;
        }

        public final void IsEnabledMessageCompanion(SomaXpCategoryFilterItemVO p0) {
            int i;
            int i2;
            int i3 = 2 % 2;
            int i4 = ColorUtils + 51;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaxpFilterBottomsheetPeriodViewBinding somaxpFilterBottomsheetPeriodViewBindingIsEnabledMessage = SomaxpFilterBottomsheetPeriodViewBinding.IsEnabledMessage(this.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(somaxpFilterBottomsheetPeriodViewBindingIsEnabledMessage, "");
            SomaRadioButton somaRadioButton = somaxpFilterBottomsheetPeriodViewBindingIsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaRadioButton, "");
            SomaRadioButton somaRadioButton2 = somaRadioButton;
            if (!(!p0.isDatePicker())) {
                i = 8;
            } else {
                int i6 = ToggleMessageCompanion + 19;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                i = 0;
            }
            somaRadioButton2.setVisibility(i);
            SomaInputLayout somaInputLayout = somaxpFilterBottomsheetPeriodViewBindingIsEnabledMessage.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaInputLayout, "");
            SomaInputLayout somaInputLayout2 = somaInputLayout;
            if (p0.isDatePicker()) {
                int i8 = ColorUtils + 79;
                ToggleMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                i2 = 0;
            } else {
                i2 = 8;
            }
            somaInputLayout2.setVisibility(i2);
            SomaInputLayout somaInputLayout3 = somaxpFilterBottomsheetPeriodViewBindingIsEnabledMessage.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaInputLayout3, "");
            somaInputLayout3.setVisibility(!(p0.isDatePicker() ^ true) ? 0 : 8);
            if (p0.isDatePicker()) {
                PeriodFilterDatePickerHelper periodFilterDatePickerHelper = (PeriodFilterDatePickerHelper) PeriodFilterDatePickerHelper.ColorUtilsCompanion(new Object[]{ColorUtilsCompanion(), p0}, SecretBytes.ColorUtils(), -513961608, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), 513961611);
                SomaEditText somaEditText = somaxpFilterBottomsheetPeriodViewBindingIsEnabledMessage.IsEnabledMessage;
                Intrinsics.checkNotNullExpressionValue(somaEditText, "");
                PeriodFilterDatePickerHelper periodFilterDatePickerHelperIsEnabledMessage = periodFilterDatePickerHelper.FlutterError(somaEditText).IsEnabledMessage();
                SomaEditText somaEditText2 = somaxpFilterBottomsheetPeriodViewBindingIsEnabledMessage.FlutterError;
                Intrinsics.checkNotNullExpressionValue(somaEditText2, "");
                PeriodFilterDatePickerHelper periodFilterDatePickerHelperFlutterError = periodFilterDatePickerHelperIsEnabledMessage.IsEnabledMessageCompanion(somaEditText2).FlutterError();
                final SomaXpFilterAdapter somaXpFilterAdapter = this.IsEnabledMessage;
                PeriodFilterDatePickerHelper.ColorUtilsCompanion(new Object[]{(PeriodFilterDatePickerHelper) PeriodFilterDatePickerHelper.ColorUtilsCompanion(new Object[]{periodFilterDatePickerHelperFlutterError, new Function1() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$ViewHolder$$ExternalSyntheticLambda4
                    private static int IsEnabledMessage = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i10 = 2 % 2;
                        int i11 = IsEnabledMessageCompanion + 75;
                        IsEnabledMessage = i11 % 128;
                        int i12 = i11 % 2;
                        SomaXpFilterAdapter somaXpFilterAdapter2 = somaXpFilterAdapter;
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (i12 != 0) {
                            return SomaXpFilterAdapter.ViewHolder.ColorUtilsCompanion(somaXpFilterAdapter2, zBooleanValue);
                        }
                        SomaXpFilterAdapter.ViewHolder.ColorUtilsCompanion(somaXpFilterAdapter2, zBooleanValue);
                        throw null;
                    }
                }}, SecretBytes.ColorUtils(), -1915862208, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), 1915862209)}, SecretBytes.ColorUtils(), -1001249643, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), 1001249645);
                return;
            }
            PeriodFilterRadioButtonHelper periodFilterRadioButtonHelperIsEnabledMessageCompanion = FlutterError().IsEnabledMessageCompanion(p0);
            final SomaXpFilterAdapter somaXpFilterAdapter2 = this.IsEnabledMessage;
            PeriodFilterRadioButtonHelper periodFilterRadioButtonHelperIsEnabledMessage = periodFilterRadioButtonHelperIsEnabledMessageCompanion.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$ViewHolder$$ExternalSyntheticLambda5
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i10 = 2 % 2;
                    int i11 = IsEnabledMessageCompanion + 21;
                    IsEnabledMessage = i11 % 128;
                    int i12 = i11 % 2;
                    Unit unitColorUtilsCompanion = SomaXpFilterAdapter.ViewHolder.ColorUtilsCompanion(somaXpFilterAdapter2, (SomaXpCategoryFilterVO) obj);
                    int i13 = IsEnabledMessage + 81;
                    IsEnabledMessageCompanion = i13 % 128;
                    if (i13 % 2 == 0) {
                        return unitColorUtilsCompanion;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            SomaRadioButton somaRadioButton3 = somaxpFilterBottomsheetPeriodViewBindingIsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaRadioButton3, "");
            PeriodFilterRadioButtonHelper periodFilterRadioButtonHelperColorUtilsCompanion = periodFilterRadioButtonHelperIsEnabledMessage.ColorUtilsCompanion(somaRadioButton3);
            SomaRadioButton somaRadioButton4 = somaxpFilterBottomsheetPeriodViewBindingIsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaRadioButton4, "");
            periodFilterRadioButtonHelperColorUtilsCompanion.IsEnabledMessageCompanion(somaRadioButton4);
        }

        public final void ColorUtils(final SomaXpCategoryFilterItemVO p0) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            final SomaxpFilterBottomsheetRangeViewBinding somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage = SomaxpFilterBottomsheetRangeViewBinding.IsEnabledMessage(this.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage, "");
            somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage.FlutterError.setMin(p0.getMin());
            somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage.FlutterError.setMax(p0.getMax());
            somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage.FlutterError.setMinLabel(p0.getMinLabel());
            somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage.FlutterError.setMaxLabel(p0.getMaxLabel());
            somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage.FlutterError.setType(p0.isSelected() ? new SomaSlider.SliderType.Range(p0.getMinSelected(), p0.getMaxSelected()) : new SomaSlider.SliderType.Range(p0.getMin(), p0.getMax()));
            ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage}, 1775570646, -1775570645, zzga.ColorUtils());
            String subtitleLabel = p0.getSubtitleLabel();
            if (subtitleLabel != null) {
                somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage.ColorUtils.setText(subtitleLabel);
                int i4 = ToggleMessageCompanion + 1;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
            Integer steps = p0.getSteps();
            if (steps != null) {
                somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage.FlutterError.setStep(steps.intValue());
            }
            SomaSlider somaSlider = somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage.FlutterError;
            final SomaXpFilterAdapter somaXpFilterAdapter = this.IsEnabledMessage;
            somaSlider.setOnSliderTouchListener(new RangeSlider.OnSliderTouchListener() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFilterAdapter$ViewHolder$bindRange$3
                private static int ColorUtils = 0;
                private static int WakelockPlusApiCompanion = 1;

                @Override // com.google.android.material.slider.BaseOnSliderTouchListener
                public final /* synthetic */ void onStartTrackingTouch(RangeSlider rangeSlider) {
                    int i6 = 2 % 2;
                    int i7 = WakelockPlusApiCompanion + 53;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    IsEnabledMessage(rangeSlider);
                    int i9 = ColorUtils + 45;
                    WakelockPlusApiCompanion = i9 % 128;
                    int i10 = i9 % 2;
                }

                @Override // com.google.android.material.slider.BaseOnSliderTouchListener
                public final /* synthetic */ void onStopTrackingTouch(RangeSlider rangeSlider) {
                    int i6 = 2 % 2;
                    int i7 = ColorUtils + 57;
                    WakelockPlusApiCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    ColorUtils(rangeSlider);
                    int i9 = WakelockPlusApiCompanion + 123;
                    ColorUtils = i9 % 128;
                    int i10 = i9 % 2;
                }

                private void ColorUtils(RangeSlider p02) {
                    boolean z;
                    int i6 = 2 % 2;
                    int i7 = ColorUtils + 31;
                    WakelockPlusApiCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    SomaXpFilterAdapter.ViewHolder.IsEnabledMessage(somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage);
                    Pair<Float, Float> pairIsEnabledMessage = somaxpFilterBottomsheetRangeViewBindingIsEnabledMessage.FlutterError.IsEnabledMessage();
                    p0.setMinSelected((int) pairIsEnabledMessage.getFirst().floatValue());
                    p0.setMaxSelected((int) pairIsEnabledMessage.getSecond().floatValue());
                    SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = p0;
                    if (((int) pairIsEnabledMessage.getFirst().floatValue()) == p0.getMin() && ((int) pairIsEnabledMessage.getSecond().floatValue()) == p0.getMax()) {
                        int i9 = ColorUtils + 75;
                        WakelockPlusApiCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        z = false;
                    } else {
                        z = true;
                    }
                    somaXpCategoryFilterItemVO.setSelected(z);
                    somaXpFilterAdapter.ToggleMessageCompanion().invoke(CollectionsKt.listOf(somaXpFilterAdapter.IsEnabledMessage()));
                }

                private static void IsEnabledMessage(RangeSlider p02) {
                    int i6 = 2 % 2;
                    int i7 = WakelockPlusApiCompanion + 99;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    if (i8 != 0) {
                        int i9 = 18 / 0;
                    }
                    int i10 = WakelockPlusApiCompanion + 47;
                    ColorUtils = i10 % 128;
                    int i11 = i10 % 2;
                }
            });
        }

        private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
            SomaxpFilterBottomsheetRangeViewBinding somaxpFilterBottomsheetRangeViewBinding = (SomaxpFilterBottomsheetRangeViewBinding) objArr[0];
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 5;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Pair<Float, Float> pairIsEnabledMessage = somaxpFilterBottomsheetRangeViewBinding.FlutterError.IsEnabledMessage();
            somaxpFilterBottomsheetRangeViewBinding.IsEnabledMessageCompanion.setText(somaxpFilterBottomsheetRangeViewBinding.IsEnabledMessageCompanion().getContext().getString(R.string.FlutterError, ExtentionsKt.ColorUtilsCompanion(pairIsEnabledMessage.getFirst().floatValue()), ExtentionsKt.ColorUtilsCompanion(pairIsEnabledMessage.getSecond().floatValue())));
            int i4 = ColorUtils + 5;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }

        private static void IsEnabledMessage(Drawable drawable, Context context, boolean z) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 9;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (drawable != null) {
                int i4 = i2 + 41;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                drawable.setTint(ContextExtensionKt.IsEnabledMessageCompanion(context, z ? R.attr.ColorUtilsCompanion : R.attr.FlutterError));
            }
        }

        private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
            SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) objArr[0];
            SomaXpFilterAdapter somaXpFilterAdapter = (SomaXpFilterAdapter) objArr[1];
            SomaxpFilterBottomsheetCheckboxViewBinding somaxpFilterBottomsheetCheckboxViewBinding = (SomaxpFilterBottomsheetCheckboxViewBinding) objArr[2];
            ViewHolder viewHolder = (ViewHolder) objArr[3];
            boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
            int i = 2 % 2;
            int i2 = ColorUtils + 89;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(somaXpCategoryFilterItemVO, somaXpFilterAdapter, somaxpFilterBottomsheetCheckboxViewBinding, viewHolder, zBooleanValue);
            if (i3 == 0) {
                int i4 = 53 / 0;
            }
            int i5 = ColorUtils + 45;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return null;
        }

        private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
            SomaXpFilterAdapter somaXpFilterAdapter = (SomaXpFilterAdapter) objArr[0];
            SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) objArr[1];
            ViewHolder viewHolder = (ViewHolder) objArr[2];
            SomaxpFilterBottomsheetRadiobuttonViewBinding somaxpFilterBottomsheetRadiobuttonViewBinding = (SomaxpFilterBottomsheetRadiobuttonViewBinding) objArr[3];
            boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
            int i = 2 % 2;
            int i2 = ColorUtils + 107;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            ColorUtils(somaXpFilterAdapter, somaXpCategoryFilterItemVO, viewHolder, somaxpFilterBottomsheetRadiobuttonViewBinding, zBooleanValue);
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = ToggleMessageCompanion + 5;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }

        public final void FlutterError(SomaXpCategoryFilterItemVO p0) {
            ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{this, p0}, -51002330, 51002330, zzga.ColorUtils());
        }

        private static void ColorUtils(SomaxpFilterBottomsheetRangeViewBinding p0) {
            ColorUtils(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{p0}, 1775570646, -1775570645, zzga.ColorUtils());
        }

        public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpFilterAdapter somaXpFilterAdapter, boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessage = IsEnabledMessage(somaXpFilterAdapter, z);
            int i4 = ToggleMessageCompanion + 45;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return unitIsEnabledMessage;
        }

        public static /* synthetic */ PeriodFilterRadioButtonHelper IsEnabledMessageCompanion(ViewHolder viewHolder, SomaXpFilterAdapter somaXpFilterAdapter) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 125;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtils(viewHolder, somaXpFilterAdapter);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PeriodFilterRadioButtonHelper periodFilterRadioButtonHelperColorUtils = ColorUtils(viewHolder, somaXpFilterAdapter);
            int i3 = ToggleMessageCompanion + 77;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return periodFilterRadioButtonHelperColorUtils;
        }

        public static /* synthetic */ PeriodFilterDatePickerHelper ColorUtilsCompanion(ViewHolder viewHolder, SomaXpFilterAdapter somaXpFilterAdapter) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 21;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PeriodFilterDatePickerHelper periodFilterDatePickerHelperIsEnabledMessage = IsEnabledMessage(viewHolder, somaXpFilterAdapter);
            int i4 = ToggleMessageCompanion + 43;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 62 / 0;
            }
            return periodFilterDatePickerHelperIsEnabledMessage;
        }

        public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpFilterAdapter somaXpFilterAdapter, SomaXpCategoryFilterVO somaXpCategoryFilterVO) {
            int i = 2 % 2;
            int i2 = ColorUtils + 75;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitColorUtils = ColorUtils(somaXpFilterAdapter, somaXpCategoryFilterVO);
            int i4 = ColorUtils + 63;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return unitColorUtils;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpFilterAdapter somaXpFilterAdapter = (SomaXpFilterAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function1<? super Boolean, Unit> function1 = somaXpFilterAdapter.ColorUtilsCompanion;
        if (i4 != 0) {
            int i5 = 14 / 0;
        }
        int i6 = i2 + 111;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(Function1<? super List<SomaXpCategoryFilterVO>, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void FlutterError(Function1<? super Boolean, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
    }

    private void IsEnabledMessage(ViewHolder p0, int p1) {
        ColorUtils(new Object[]{this, p0, Integer.valueOf(p1)}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1405929835, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1405929836, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ColorUtils(new Object[]{this, viewHolder, Integer.valueOf(i)}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -24198252, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 24198252, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    public final Function1<List<SomaXpCategoryFilterVO>, Unit> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.ColorUtils;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<SomaXpCategoryFilterItemVO, Unit> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Function1 function1 = this.IsEnabledMessageCompanion;
        int i4 = i2 + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return function1;
    }

    public final Function1<Boolean, Unit> ColorUtilsCompanion() {
        return (Function1) ColorUtils(new Object[]{this}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), -1612887746, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), 1612887748, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    public final SomaXpCategoryFilterVO IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SomaXpCategoryFilterVO somaXpCategoryFilterVO = this.FlutterError;
        int i4 = i3 + 67;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaXpCategoryFilterVO;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApi();
        }
        WakelockPlusApi();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[SomaXpCategoryFilterVO.Type.values().length];
            try {
                iArr[SomaXpCategoryFilterVO.Type.IsEnabledMessageCompanion.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 23;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 3 % 2;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaXpCategoryFilterVO.Type.ColorUtils.ordinal()] = 2;
                int i4 = IsEnabledMessageCompanion + 3;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 4 / 3;
                } else {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SomaXpCategoryFilterVO.Type.IsEnabledMessage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SomaXpCategoryFilterVO.Type.FlutterError.ordinal()] = 4;
                int i7 = IsEnabledMessageCompanion + 15;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                int i9 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SomaXpCategoryFilterVO.Type.ColorUtilsCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaXpCategoryFilterItemVO);
        int i4 = ToggleMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt();
        int i4 = ColorUtilsCompanion + 107;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }
}
