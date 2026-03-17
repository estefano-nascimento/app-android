package br.com.xpinc.mobile.filters.category.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO;
import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO;
import br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter;
import br.com.xpinc.mobile.filters.category.util.PeriodFullFilterDatePickerHelper;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.filters.R;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpFilterBottomsheetCategoryItemBinding;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpFilterBottomsheetCategoryRangeItemBinding;
import br.com.xpinc.mobile.soma.filters.databinding.SomaxpFilterBottomsheetPeriodItemBinding;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import com.google.android.gms.internal.location.zzct;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.slider.RangeSlider;
import com.qualtrics.digital.u;
import com.xpinc.soma.progress.SomaSlider;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001%B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\r2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR6\u0010\u0018\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\r0\u001f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u0018\u0010#R(\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\r0\u001f8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u001a\u0010\"R.\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u001f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010 \u001a\u0004\b\u0011\u0010\"\"\u0004\b\u000e\u0010#"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFullFilterAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFullFilterAdapter$ViewHolder;", "", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "p0", "", "p1", "p2", "p3", "<init>", "(Ljava/util/List;ZZZ)V", "", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFullFilterAdapter$ViewHolder;I)V", "Landroid/view/ViewGroup;", "FlutterError", "(Landroid/view/ViewGroup;I)Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFullFilterAdapter$ViewHolder;", "getItemCount", "()I", "getItemViewType", "(I)I", "Ljava/util/List;", "ColorUtils", "()Ljava/util/List;", "ColorUtilsCompanion", "Z", "IsEnabledMessage", "WakelockPlusApiCompanion", "ToggleMessage", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApi", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpFullFilterAdapter extends RecyclerView.Adapter<ViewHolder> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function1<? super SomaXpCategoryFilterItemVO, Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function1<? super Boolean, Unit> ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<SomaXpCategoryFilterVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function1<? super List<SomaXpCategoryFilterVO>, Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | (~(i7 | i5)) | (~(i8 | i5));
        int i10 = ~(i4 | i7);
        int i11 = i5 | i10 | (~(i8 | i2));
        int i12 = i5 + i2 + i3 + (1997535707 * i) + (1930545336 * i6);
        int i13 = i12 * i12;
        int i14 = ((-1352905585) * i5) + 1468203008 + ((-417352845) * i2) + (i9 * 1679707278) + (1679707278 * i10) + ((-1679707278) * i11) + (1262354432 * i3) + ((-1408630784) * i) + ((-2070937600) * i6) + (392888320 * i13);
        int i15 = (i5 * (-2054695253)) + 138751921 + (i2 * (-2054693473)) + (i9 * (-890)) + (i10 * (-890)) + (i11 * 890) + (i3 * (-2054694363)) + (i * 1502648999) + (i6 * 931574424) + (i13 * (-2139684864));
        int i16 = i14 + (i15 * i15 * (-174260224));
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpFullFilterAdapter(List list, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = Messages_gKt + 25;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        }
        if ((i & 4) != 0) {
            int i4 = Messages_gKt + 57;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            z2 = true;
        }
        if ((i & 8) != 0) {
            int i7 = WakelockPlusApi + 51;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            z3 = false;
        }
        this(list, z, z2, z3);
    }

    public static final /* synthetic */ boolean FlutterError(SomaXpFullFilterAdapter somaXpFullFilterAdapter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        boolean z = somaXpFullFilterAdapter.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return z;
    }

    public static final /* synthetic */ boolean IsEnabledMessage(SomaXpFullFilterAdapter somaXpFullFilterAdapter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        boolean z = somaXpFullFilterAdapter.IsEnabledMessage;
        if (i3 != 0) {
            return z;
        }
        throw null;
    }

    public static final /* synthetic */ boolean IsEnabledMessageCompanion(SomaXpFullFilterAdapter somaXpFullFilterAdapter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 101;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        boolean z = somaXpFullFilterAdapter.FlutterError;
        int i5 = i2 + 67;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 47;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((ViewHolder) viewHolder, i);
        int i5 = Messages_gKt + 11;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 85;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ViewHolder viewHolderFlutterError = FlutterError(viewGroup, i);
        int i5 = Messages_gKt + 29;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return viewHolderFlutterError;
    }

    public SomaXpFullFilterAdapter(List<SomaXpCategoryFilterVO> list, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
        this.IsEnabledMessage = z;
        this.FlutterError = z2;
        this.IsEnabledMessageCompanion = z3;
        this.ColorUtils = new Function1() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 27;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Unit unitIsEnabledMessage = SomaXpFullFilterAdapter.IsEnabledMessage();
                int i4 = FlutterError + 15;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        this.WakelockPlusApiCompanion = new Function1() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtils + 123;
                ColorUtilsCompanion = i2 % 128;
                SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) obj;
                Object[] objArr = new Object[1];
                if (i2 % 2 == 0) {
                    objArr[0] = somaXpCategoryFilterItemVO;
                    int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
                    return (Unit) SomaXpFullFilterAdapter.ColorUtils(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1449580794, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, objArr, 1449580794, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
                }
                objArr[0] = somaXpCategoryFilterItemVO;
                int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
                int i3 = 82 / 0;
                return (Unit) SomaXpFullFilterAdapter.ColorUtils(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1449580794, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, objArr, 1449580794, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
            }
        };
        this.ToggleMessage = new Function1() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 97;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return SomaXpFullFilterAdapter.IsEnabledMessageCompanion();
                }
                SomaXpFullFilterAdapter.IsEnabledMessageCompanion();
                throw null;
            }
        };
    }

    private static final Unit ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(somaXpCategoryFilterItemVO, "");
        int i3 = 58 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 37;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private void IsEnabledMessageCompanion(ViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[SomaXpCategoryFilterVO.Type.values()[getItemViewType(p1)].ordinal()];
        if (i2 == 1) {
            p0.IsEnabledMessageCompanion(this.ColorUtilsCompanion.get(p1));
            int i3 = WakelockPlusApi + 61;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        if (i2 != 2) {
            int i4 = WakelockPlusApi + 93;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0 ? i2 != 3 : i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    p0.ColorUtilsCompanion(this.ColorUtilsCompanion.get(p1));
                    return;
                } else {
                    p0.FlutterError(this.ColorUtilsCompanion.get(p1));
                    int i5 = Messages_gKt + 81;
                    WakelockPlusApi = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 72 / 0;
                        return;
                    }
                    return;
                }
            }
        }
        p0.IsEnabledMessage(this.ColorUtilsCompanion.get(p1));
    }

    private ViewHolder FlutterError(ViewGroup p0, int p1) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(p0.getContext());
        int i3 = WhenMappings.$EnumSwitchMapping$0[SomaXpCategoryFilterVO.Type.values()[p1].ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            i = R.layout.FlutterError;
        } else {
            int i4 = WakelockPlusApi;
            int i5 = i4 + 67;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            if (i3 != 4) {
                int i7 = i4 + 23;
                Messages_gKt = i7 % 128;
                int i8 = i7 % 2;
                if (i3 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.layout.ColorUtilsCompanion;
            } else {
                i = R.layout.IsEnabledMessage;
            }
        }
        View viewInflate = layoutInflaterFrom.inflate(i, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        return new ViewHolder(this, viewInflate);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpFullFilterAdapter somaXpFullFilterAdapter = (SomaXpFullFilterAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int size = somaXpFullFilterAdapter.ColorUtilsCompanion.size();
        int i4 = Messages_gKt + 101;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return Integer.valueOf(size);
        }
        int i5 = 94 / 0;
        return Integer.valueOf(size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iOrdinal = this.ColorUtilsCompanion.get(p0).getType().ordinal();
        int i4 = WakelockPlusApi + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return iOrdinal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\tJ\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\n\u0010\u0014J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\r\u0010\u0016R\u0011\u0010\r\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u001b\u0010\u0011\u001a\u00020\u00188CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFullFilterAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Lbr/com/xpinc/mobile/filters/category/adapters/SomaXpFullFilterAdapter;Landroid/view/View;)V", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpFilterBottomsheetCategoryItemBinding;", "p1", "FlutterError", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpFilterBottomsheetCategoryItemBinding;)V", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", "Lcom/google/android/material/chip/Chip;", "ColorUtils", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpFilterBottomsheetCategoryItemBinding;)Lcom/google/android/material/chip/Chip;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;)V", "Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpFilterBottomsheetCategoryRangeItemBinding;", "(Lbr/com/xpinc/mobile/soma/filters/databinding/SomaxpFilterBottomsheetCategoryRangeItemBinding;)V", "Landroid/view/View;", "Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/filters/category/util/PeriodFullFilterDatePickerHelper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        final /* synthetic */ SomaXpFullFilterAdapter ColorUtilsCompanion;
        private final View FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Lazy ColorUtils;

        public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
            int i7 = ~i2;
            int i8 = ~i5;
            int i9 = ~i4;
            int i10 = (~(i8 | i9)) | i7;
            int i11 = (~(i4 | i5)) | (~(i7 | i9));
            int i12 = ~(i9 | i2 | i5);
            int i13 = i2 + i5 + i3 + ((-194346734) * i) + (9035316 * i6);
            int i14 = i13 * i13;
            int i15 = (((-787818500) * i2) - 443744256) + ((-1492047866) * i5) + (352114683 * i10) + (i11 * (-352114683)) + ((-352114683) * i12) + ((-1139933184) * i3) + (1190920192 * i) + (1456996352 * i6) + ((-1774911488) * i14);
            int i16 = (i2 * 1174986172) + 1294669563 + (i5 * 1174986598) + (i10 * (-213)) + (i11 * 213) + (i12 * 213) + (i3 * 1174986385) + (i * (-1060063438)) + (i6 * 107475828) + (i14 * 168099840);
            int i17 = i15 + (i16 * i16 * 40566784);
            return i17 != 1 ? i17 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SomaXpFullFilterAdapter somaXpFullFilterAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.ColorUtilsCompanion = somaXpFullFilterAdapter;
            this.FlutterError = view;
            this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter$ViewHolder$$ExternalSyntheticLambda3
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 35;
                    FlutterError = i2 % 128;
                    if (i2 % 2 != 0) {
                        return (PeriodFullFilterDatePickerHelper) SomaXpFullFilterAdapter.ViewHolder.ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion}, 1086248587, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1086248585, u.b.ColorUtilsCompanion());
                    }
                    int i3 = 79 / 0;
                    return (PeriodFullFilterDatePickerHelper) SomaXpFullFilterAdapter.ViewHolder.ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion}, 1086248587, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1086248585, u.b.ColorUtilsCompanion());
                }
            });
        }

        public static final /* synthetic */ void FlutterError(ViewHolder viewHolder, SomaxpFilterBottomsheetCategoryRangeItemBinding somaxpFilterBottomsheetCategoryRangeItemBinding) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            viewHolder.FlutterError(somaxpFilterBottomsheetCategoryRangeItemBinding);
            int i4 = ColorUtils + 79;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        private final PeriodFullFilterDatePickerHelper ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper = (PeriodFullFilterDatePickerHelper) this.ColorUtils.getValue();
            int i4 = ColorUtils + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return periodFullFilterDatePickerHelper;
        }

        private static final PeriodFullFilterDatePickerHelper FlutterError(ViewHolder viewHolder) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(viewHolder, "");
            Context context = viewHolder.FlutterError.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper = new PeriodFullFilterDatePickerHelper(context);
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return periodFullFilterDatePickerHelper;
            }
            throw null;
        }

        public final void IsEnabledMessage(SomaXpCategoryFilterVO p0) {
            View view;
            int i = 2 % 2;
            int i2 = ColorUtils + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                view = this.FlutterError;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                view = this.FlutterError;
            }
            SomaxpFilterBottomsheetCategoryItemBinding somaxpFilterBottomsheetCategoryItemBindingIsEnabledMessage = SomaxpFilterBottomsheetCategoryItemBinding.IsEnabledMessage(view);
            Intrinsics.checkNotNullExpressionValue(somaxpFilterBottomsheetCategoryItemBindingIsEnabledMessage, "");
            somaxpFilterBottomsheetCategoryItemBindingIsEnabledMessage.IsEnabledMessageCompanion.setSingleSelection(false);
            FlutterError(p0, somaxpFilterBottomsheetCategoryItemBindingIsEnabledMessage);
        }

        public final void IsEnabledMessageCompanion(SomaXpCategoryFilterVO p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaxpFilterBottomsheetCategoryItemBinding somaxpFilterBottomsheetCategoryItemBindingIsEnabledMessage = SomaxpFilterBottomsheetCategoryItemBinding.IsEnabledMessage(this.FlutterError);
            Intrinsics.checkNotNullExpressionValue(somaxpFilterBottomsheetCategoryItemBindingIsEnabledMessage, "");
            somaxpFilterBottomsheetCategoryItemBindingIsEnabledMessage.IsEnabledMessageCompanion.setSingleSelection(true);
            FlutterError(p0, somaxpFilterBottomsheetCategoryItemBindingIsEnabledMessage);
            int i4 = ColorUtils + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        private final void FlutterError(SomaXpCategoryFilterVO p0, SomaxpFilterBottomsheetCategoryItemBinding p1) {
            String label;
            String string;
            int i = 2 % 2;
            if (SomaXpFullFilterAdapter.IsEnabledMessageCompanion(this.ColorUtilsCompanion)) {
                int i2 = ColorUtils + 29;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SomaTextView somaTextView = p1.ColorUtilsCompanion;
                Integer labelRes = p0.getLabelRes();
                if (labelRes == null || (string = this.FlutterError.getContext().getString(labelRes.intValue())) == null) {
                    label = p0.getLabel();
                } else {
                    int i4 = ColorUtils + 75;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    label = string;
                }
                somaTextView.setText(label);
            } else {
                SomaTextView somaTextView2 = p1.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ExtentionsKt.FlutterError(somaTextView2);
            }
            p1.IsEnabledMessageCompanion.removeAllViews();
            Iterator<T> it = p0.getItems().iterator();
            while (it.hasNext()) {
                p1.IsEnabledMessageCompanion.addView((Chip) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this, (SomaXpCategoryFilterItemVO) it.next(), p1}, -1716521218, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1716521219, u.b.ColorUtilsCompanion()));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static final void IsEnabledMessageCompanion(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r10, br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter r11, com.google.android.material.chip.Chip r12, java.lang.Integer r13, android.widget.CompoundButton r14, boolean r15) {
            /*
                r0 = 2
                int r1 = r0 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r14, r1)
                com.google.android.material.chip.Chip r14 = (com.google.android.material.chip.Chip) r14
                r1 = 1
                r2 = 0
                if (r15 == 0) goto L31
                int r3 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.ColorUtils
                int r3 = r3 + 115
                int r4 = r3 % 128
                br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.IsEnabledMessageCompanion = r4
                int r3 = r3 % r0
                boolean r3 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.IsEnabledMessage(r11)
                if (r3 == 0) goto L31
                int r3 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.IsEnabledMessageCompanion
                int r3 = r3 + 121
                int r4 = r3 % 128
                br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.ColorUtils = r4
                int r3 = r3 % r0
                r0 = r1
                goto L3b
            L31:
                int r3 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.IsEnabledMessageCompanion
                int r3 = r3 + 5
                int r4 = r3 % 128
                br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.ColorUtils = r4
                int r3 = r3 % r0
                r0 = r2
            L3b:
                r14.setCloseIconVisible(r0)
                boolean r0 = r10.isChangedColorEnable()
                if (r0 == 0) goto L58
                android.graphics.drawable.Drawable r12 = r12.getChipIcon()
                if (r12 == 0) goto L58
                if (r13 == 0) goto L51
                int r13 = r13.intValue()
                goto L55
            L51:
                int r13 = r14.getCurrentTextColor()
            L55:
                r12.setTint(r13)
            L58:
                r10.setSelected(r15)
                java.lang.Object[] r7 = new java.lang.Object[r1]
                r7[r2] = r11
                int r6 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
                int r5 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
                int r3 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
                int r9 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
                r8 = -1732684037(0xffffffff98b956fb, float:-4.7909207E-24)
                r4 = 1732684039(0x6746a907, float:9.381466E23)
                java.lang.Object r12 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ColorUtils(r3, r4, r5, r6, r7, r8, r9)
                kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
                java.util.List r13 = r11.ColorUtils()
                r12.invoke(r13)
                java.lang.Object[] r7 = new java.lang.Object[r1]
                r7[r2] = r11
                int r6 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
                int r5 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
                int r3 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
                int r9 = br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion()
                r8 = 247932569(0xec72699, float:4.9094456E-30)
                r4 = -247932566(0xfffffffff138d96a, float:-9.153293E29)
                java.lang.Object r11 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ColorUtils(r3, r4, r5, r6, r7, r8, r9)
                kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
                r11.invoke(r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.IsEnabledMessageCompanion(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO, br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter, com.google.android.material.chip.Chip, java.lang.Integer, android.widget.CompoundButton, boolean):void");
        }

        private static /* synthetic */ Object ColorUtils(Object[] objArr) {
            final Integer numValueOf;
            boolean z = false;
            ViewHolder viewHolder = (ViewHolder) objArr[0];
            final SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) objArr[1];
            SomaxpFilterBottomsheetCategoryItemBinding somaxpFilterBottomsheetCategoryItemBinding = (SomaxpFilterBottomsheetCategoryItemBinding) objArr[2];
            int i = 2 % 2;
            int i2 = ColorUtils + 95;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            View viewInflate = LayoutInflater.from(viewHolder.FlutterError.getContext()).inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) somaxpFilterBottomsheetCategoryItemBinding.IsEnabledMessageCompanion, false);
            Intrinsics.checkNotNull(viewInflate, "");
            final Chip chip = (Chip) viewInflate;
            String iconColor = somaXpCategoryFilterItemVO.getIconColor();
            Object obj = null;
            if (iconColor == null || iconColor.length() == 0 || !(!StringsKt.isBlank(somaXpCategoryFilterItemVO.getIconColor()))) {
                numValueOf = null;
            } else {
                Context context = chip.getContext();
                Context context2 = chip.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                numValueOf = Integer.valueOf(ContextCompat.getColor(context, ContextExtensionKt.ColorUtilsCompanion(context2, somaXpCategoryFilterItemVO.getIconColor())));
            }
            final SomaXpFullFilterAdapter somaXpFullFilterAdapter = viewHolder.ColorUtilsCompanion;
            chip.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter$ViewHolder$$ExternalSyntheticLambda2
                private static int IsEnabledMessage = 0;
                private static int WakelockPlusApi = 1;

                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 53;
                    WakelockPlusApi = i5 % 128;
                    int i6 = i5 % 2;
                    Object obj2 = null;
                    SomaXpFullFilterAdapter.ViewHolder.ColorUtils(somaXpCategoryFilterItemVO, somaXpFullFilterAdapter, chip, numValueOf, compoundButton, z2);
                    if (i6 == 0) {
                        throw null;
                    }
                    int i7 = WakelockPlusApi + 113;
                    IsEnabledMessage = i7 % 128;
                    if (i7 % 2 == 0) {
                        return;
                    }
                    obj2.hashCode();
                    throw null;
                }
            });
            chip.setId(View.generateViewId());
            chip.setText(somaXpCategoryFilterItemVO.getLabel());
            chip.setChecked(somaXpCategoryFilterItemVO.isSelected());
            if (somaXpCategoryFilterItemVO.isSelected()) {
                int i4 = IsEnabledMessageCompanion + 83;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    SomaXpFullFilterAdapter.IsEnabledMessage(viewHolder.ColorUtilsCompanion);
                } else if (SomaXpFullFilterAdapter.IsEnabledMessage(viewHolder.ColorUtilsCompanion)) {
                }
                z = true;
            }
            chip.setCloseIconVisible(z);
            String icon = somaXpCategoryFilterItemVO.getIcon();
            if (icon != null) {
                int i5 = IsEnabledMessageCompanion + 35;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    SomaXpFullFilterAdapter somaXpFullFilterAdapter2 = viewHolder.ColorUtilsCompanion;
                    chip.setChipIconVisible(SomaXpFullFilterAdapter.FlutterError(somaXpFullFilterAdapter2));
                    SomaXpFullFilterAdapter.FlutterError(somaXpFullFilterAdapter2);
                    obj.hashCode();
                    throw null;
                }
                SomaXpFullFilterAdapter somaXpFullFilterAdapter3 = viewHolder.ColorUtilsCompanion;
                chip.setChipIconVisible(SomaXpFullFilterAdapter.FlutterError(somaXpFullFilterAdapter3));
                if (SomaXpFullFilterAdapter.FlutterError(somaXpFullFilterAdapter3)) {
                    Context context3 = chip.getContext();
                    Context context4 = chip.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "");
                    chip.setChipIcon(ContextCompat.getDrawable(context3, ExtentionsKt.IsEnabledMessage(context4, icon)));
                    if (numValueOf != null) {
                        Drawable chipIcon = chip.getChipIcon();
                        if (chipIcon != null) {
                            chipIcon.setTint(numValueOf.intValue());
                            int i6 = IsEnabledMessageCompanion + 125;
                            ColorUtils = i6 % 128;
                            int i7 = i6 % 2;
                        }
                    } else if (somaXpCategoryFilterItemVO.isChangedColorEnable()) {
                        int i8 = ColorUtils + 57;
                        IsEnabledMessageCompanion = i8 % 128;
                        if (i8 % 2 == 0) {
                            chip.getChipIcon();
                            obj.hashCode();
                            throw null;
                        }
                        Drawable chipIcon2 = chip.getChipIcon();
                        if (chipIcon2 != null) {
                            chipIcon2.setTint(chip.getCurrentTextColor());
                        }
                    }
                }
            }
            return chip;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x004d A[PHI: r2
          0x004d: PHI (r2v9 java.lang.String) = (r2v8 java.lang.String), (r2v13 java.lang.String) binds: [B:10:0x004b, B:7:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void FlutterError(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
                android.view.View r2 = r5.FlutterError
                br.com.xpinc.mobile.soma.filters.databinding.SomaxpFilterBottomsheetCategoryRangeItemBinding r2 = br.com.xpinc.mobile.soma.filters.databinding.SomaxpFilterBottomsheetCategoryRangeItemBinding.IsEnabledMessage(r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
                com.xpinc.soma.typography.SomaTextView r1 = r2.FlutterError
                java.lang.Integer r2 = r6.getLabelRes()
                if (r2 == 0) goto L59
                int r3 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.IsEnabledMessageCompanion
                int r3 = r3 + 115
                int r4 = r3 % 128
                br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.ColorUtils = r4
                int r3 = r3 % r0
                if (r3 == 0) goto L3b
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                android.view.View r3 = r5.FlutterError
                android.content.Context r3 = r3.getContext()
                java.lang.String r2 = r3.getString(r2)
                r3 = 55
                int r3 = r3 / 0
                if (r2 == 0) goto L59
                goto L4d
            L3b:
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                android.view.View r3 = r5.FlutterError
                android.content.Context r3 = r3.getContext()
                java.lang.String r2 = r3.getString(r2)
                if (r2 == 0) goto L59
            L4d:
                int r3 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.IsEnabledMessageCompanion
                int r3 = r3 + 107
                int r4 = r3 % 128
                br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.ColorUtils = r4
                int r3 = r3 % r0
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                goto L5f
            L59:
                java.lang.String r2 = r6.getLabel()
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            L5f:
                r1.setText(r2)
                java.util.List r6 = r6.getItems()
                java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r6)
                br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r6 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO) r6
                if (r6 == 0) goto L71
                r5.IsEnabledMessageCompanion(r6)
            L71:
                int r6 = br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.ColorUtils
                int r6 = r6 + 5
                int r1 = r6 % 128
                br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter.ViewHolder.FlutterError(br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO):void");
        }

        private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
            SomaXpFullFilterAdapter somaXpFullFilterAdapter = (SomaXpFullFilterAdapter) objArr[0];
            boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(somaXpFullFilterAdapter, "");
            somaXpFullFilterAdapter.FlutterError().invoke(Boolean.valueOf(zBooleanValue));
            Unit unit = Unit.INSTANCE;
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        private static final Unit IsEnabledMessageCompanion(SomaXpFullFilterAdapter somaXpFullFilterAdapter) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 91;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(somaXpFullFilterAdapter, "");
                somaXpFullFilterAdapter.notifyDataSetChanged();
                Unit unit = Unit.INSTANCE;
                throw null;
            }
            Intrinsics.checkNotNullParameter(somaXpFullFilterAdapter, "");
            somaXpFullFilterAdapter.notifyDataSetChanged();
            Unit unit2 = Unit.INSTANCE;
            int i3 = ColorUtils + 85;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return unit2;
        }

        public final void ColorUtilsCompanion(SomaXpCategoryFilterVO p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaxpFilterBottomsheetPeriodItemBinding somaxpFilterBottomsheetPeriodItemBindingIsEnabledMessage = SomaxpFilterBottomsheetPeriodItemBinding.IsEnabledMessage(this.FlutterError);
            Intrinsics.checkNotNullExpressionValue(somaxpFilterBottomsheetPeriodItemBindingIsEnabledMessage, "");
            PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelperColorUtils = ColorUtilsCompanion().ColorUtils(p0);
            SomaTextView somaTextView = somaxpFilterBottomsheetPeriodItemBindingIsEnabledMessage.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            int iColorUtils = zzct.ColorUtils();
            PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelper = (PeriodFullFilterDatePickerHelper) PeriodFullFilterDatePickerHelper.ColorUtils(zzct.ColorUtils(), -1435486408, iColorUtils, zzct.ColorUtils(), 1435486412, new Object[]{periodFullFilterDatePickerHelperColorUtils, somaTextView}, zzct.ColorUtils());
            ChipGroup chipGroup = somaxpFilterBottomsheetPeriodItemBindingIsEnabledMessage.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(chipGroup, "");
            PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelperIsEnabledMessage = periodFullFilterDatePickerHelper.IsEnabledMessage(chipGroup);
            final SomaXpFullFilterAdapter somaXpFullFilterAdapter = this.ColorUtilsCompanion;
            PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelperColorUtils2 = periodFullFilterDatePickerHelperIsEnabledMessage.ColorUtils(new Function1() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter$ViewHolder$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 111;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    SomaXpFullFilterAdapter somaXpFullFilterAdapter2 = somaXpFullFilterAdapter;
                    Boolean bool = (Boolean) obj;
                    if (i4 != 0) {
                        return SomaXpFullFilterAdapter.ViewHolder.IsEnabledMessage(somaXpFullFilterAdapter2, bool.booleanValue());
                    }
                    Unit unitIsEnabledMessage = SomaXpFullFilterAdapter.ViewHolder.IsEnabledMessage(somaXpFullFilterAdapter2, bool.booleanValue());
                    int i5 = 7 / 0;
                    return unitIsEnabledMessage;
                }
            });
            final SomaXpFullFilterAdapter somaXpFullFilterAdapter2 = this.ColorUtilsCompanion;
            PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelperIsEnabledMessage2 = periodFullFilterDatePickerHelperColorUtils2.IsEnabledMessage(new Function0() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter$ViewHolder$$ExternalSyntheticLambda1
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 21;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitColorUtils = SomaXpFullFilterAdapter.ViewHolder.ColorUtils(somaXpFullFilterAdapter2);
                    if (i4 != 0) {
                        int i5 = 0 / 0;
                    }
                    return unitColorUtils;
                }
            });
            SomaEditText somaEditText = somaxpFilterBottomsheetPeriodItemBindingIsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaEditText, "");
            PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelperIsEnabledMessageCompanion = periodFullFilterDatePickerHelperIsEnabledMessage2.IsEnabledMessageCompanion(somaEditText);
            SomaEditText somaEditText2 = somaxpFilterBottomsheetPeriodItemBindingIsEnabledMessage.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaEditText2, "");
            periodFullFilterDatePickerHelperIsEnabledMessageCompanion.IsEnabledMessage(somaEditText2).FlutterError().IsEnabledMessage();
            int i2 = ColorUtils + 17;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private final void IsEnabledMessageCompanion(final SomaXpCategoryFilterItemVO p0) {
            SomaTextView somaTextView;
            int i = 2 % 2;
            final SomaxpFilterBottomsheetCategoryRangeItemBinding somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage = SomaxpFilterBottomsheetCategoryRangeItemBinding.IsEnabledMessage(this.FlutterError);
            Intrinsics.checkNotNullExpressionValue(somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage, "");
            somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.IsEnabledMessageCompanion.setMin(p0.getMin());
            somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.IsEnabledMessageCompanion.setMax(p0.getMax());
            somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.IsEnabledMessageCompanion.setMinLabel(p0.getMinLabel());
            somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.IsEnabledMessageCompanion.setMaxLabel(p0.getMaxLabel());
            somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.IsEnabledMessageCompanion.setType(p0.isSelected() ? new SomaSlider.SliderType.Range(p0.getMinSelected(), p0.getMaxSelected()) : new SomaSlider.SliderType.Range(p0.getMin(), p0.getMax()));
            FlutterError(somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage);
            String subtitleLabel = p0.getSubtitleLabel();
            if (subtitleLabel != null && (somaTextView = somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.ColorUtils) != null) {
                int i2 = IsEnabledMessageCompanion + 85;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                somaTextView.setText(subtitleLabel);
            }
            Integer steps = p0.getSteps();
            if (steps != null) {
                int i4 = IsEnabledMessageCompanion + 41;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.IsEnabledMessageCompanion.setStep(steps.intValue());
                    throw null;
                }
                somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.IsEnabledMessageCompanion.setStep(steps.intValue());
            }
            SomaSlider somaSlider = somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.IsEnabledMessageCompanion;
            final SomaXpFullFilterAdapter somaXpFullFilterAdapter = this.ColorUtilsCompanion;
            somaSlider.setOnSliderTouchListener(new RangeSlider.OnSliderTouchListener() { // from class: br.com.xpinc.mobile.filters.category.adapters.SomaXpFullFilterAdapter$ViewHolder$bindRangeItem$3
                private static int ColorUtils = 0;
                private static int ToggleMessage = 1;

                @Override // com.google.android.material.slider.BaseOnSliderTouchListener
                public final /* synthetic */ void onStartTrackingTouch(RangeSlider rangeSlider) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtils + 11;
                    ToggleMessage = i6 % 128;
                    int i7 = i6 % 2;
                    FlutterError(rangeSlider);
                    if (i7 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // com.google.android.material.slider.BaseOnSliderTouchListener
                public final /* synthetic */ void onStopTrackingTouch(RangeSlider rangeSlider) {
                    int i5 = 2 % 2;
                    int i6 = ToggleMessage + 101;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    ColorUtilsCompanion(rangeSlider);
                    if (i7 != 0) {
                        int i8 = 32 / 0;
                    }
                    int i9 = ColorUtils + 41;
                    ToggleMessage = i9 % 128;
                    int i10 = i9 % 2;
                }

                private void ColorUtilsCompanion(RangeSlider p02) {
                    boolean z;
                    int i5 = 2 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    SomaXpFullFilterAdapter.ViewHolder.FlutterError(this.FlutterError, somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage);
                    Pair<Float, Float> pairIsEnabledMessage = somaxpFilterBottomsheetCategoryRangeItemBindingIsEnabledMessage.IsEnabledMessageCompanion.IsEnabledMessage();
                    p0.setMinSelected((int) pairIsEnabledMessage.getFirst().floatValue());
                    p0.setMaxSelected((int) pairIsEnabledMessage.getSecond().floatValue());
                    SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = p0;
                    if (((int) pairIsEnabledMessage.getFirst().floatValue()) == p0.getMin() && ((int) pairIsEnabledMessage.getSecond().floatValue()) == p0.getMax()) {
                        int i6 = ToggleMessage + 77;
                        ColorUtils = i6 % 128;
                        int i7 = i6 % 2;
                        z = false;
                    } else {
                        z = true;
                    }
                    somaXpCategoryFilterItemVO.setSelected(z);
                    ((Function1) SomaXpFullFilterAdapter.ColorUtils(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1732684039, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{somaXpFullFilterAdapter}, -1732684037, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion())).invoke(somaXpFullFilterAdapter.ColorUtils());
                    int i8 = ToggleMessage + 27;
                    ColorUtils = i8 % 128;
                    if (i8 % 2 != 0) {
                        int i9 = 45 / 0;
                    }
                }

                private static void FlutterError(RangeSlider p02) {
                    int i5 = 2 % 2;
                    int i6 = ToggleMessage + 23;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    int i8 = ToggleMessage + 123;
                    ColorUtils = i8 % 128;
                    if (i8 % 2 != 0) {
                        throw null;
                    }
                }
            });
        }

        private final void FlutterError(SomaxpFilterBottomsheetCategoryRangeItemBinding p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Pair<Float, Float> pairIsEnabledMessage = p0.IsEnabledMessageCompanion.IsEnabledMessage();
            p0.ColorUtilsCompanion.setText(this.FlutterError.getContext().getString(R.string.FlutterError, ExtentionsKt.ColorUtilsCompanion(pairIsEnabledMessage.getFirst().floatValue()), ExtentionsKt.ColorUtilsCompanion(pairIsEnabledMessage.getSecond().floatValue())));
            int i4 = IsEnabledMessageCompanion + 63;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
            ViewHolder viewHolder = (ViewHolder) objArr[0];
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PeriodFullFilterDatePickerHelper periodFullFilterDatePickerHelperFlutterError = FlutterError(viewHolder);
            if (i3 == 0) {
                int i4 = 91 / 0;
            }
            return periodFullFilterDatePickerHelperFlutterError;
        }

        private final Chip ColorUtils(SomaXpCategoryFilterItemVO p0, SomaxpFilterBottomsheetCategoryItemBinding p1) {
            return (Chip) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this, p0, p1}, -1716521218, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1716521219, u.b.ColorUtilsCompanion());
        }

        private static final Unit ColorUtils(SomaXpFullFilterAdapter somaXpFullFilterAdapter, boolean z) {
            return (Unit) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{somaXpFullFilterAdapter, Boolean.valueOf(z)}, 611932376, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -611932376, u.b.ColorUtilsCompanion());
        }

        public static /* synthetic */ void ColorUtils(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO, SomaXpFullFilterAdapter somaXpFullFilterAdapter, Chip chip, Integer num, CompoundButton compoundButton, boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtils + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(somaXpCategoryFilterItemVO, somaXpFullFilterAdapter, chip, num, compoundButton, z);
            int i4 = IsEnabledMessageCompanion + 87;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Unit IsEnabledMessage(SomaXpFullFilterAdapter somaXpFullFilterAdapter, boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtils + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unit = (Unit) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{somaXpFullFilterAdapter, Boolean.valueOf(z)}, 611932376, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -611932376, u.b.ColorUtilsCompanion());
            int i4 = IsEnabledMessageCompanion + 13;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 75 / 0;
            }
            return unit;
        }

        public static /* synthetic */ PeriodFullFilterDatePickerHelper IsEnabledMessage(ViewHolder viewHolder) {
            return (PeriodFullFilterDatePickerHelper) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{viewHolder}, 1086248587, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1086248585, u.b.ColorUtilsCompanion());
        }

        public static /* synthetic */ Unit ColorUtils(SomaXpFullFilterAdapter somaXpFullFilterAdapter) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaXpFullFilterAdapter);
            int i4 = ColorUtils + 73;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 70 / 0;
            }
            return unitIsEnabledMessageCompanion;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpFullFilterAdapter somaXpFullFilterAdapter = (SomaXpFullFilterAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        Function1<? super SomaXpCategoryFilterItemVO, Unit> function1 = somaXpFullFilterAdapter.WakelockPlusApiCompanion;
        int i5 = i3 + 11;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpFullFilterAdapter somaXpFullFilterAdapter = (SomaXpFullFilterAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 9;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Function1<? super List<SomaXpCategoryFilterVO>, Unit> function1 = somaXpFullFilterAdapter.ColorUtils;
        int i5 = i2 + 125;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return function1;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(somaXpCategoryFilterItemVO);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(somaXpCategoryFilterItemVO);
        int i3 = Messages_gKt + 101;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 40 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public final void ColorUtils(Function1<? super List<SomaXpCategoryFilterVO>, Unit> function1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(Function1<? super Boolean, Unit> function1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.ToggleMessage = function1;
        int i4 = Messages_gKt + 37;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final Function1<List<SomaXpCategoryFilterVO>, Unit> WakelockPlusApi() {
        Object[] objArr = {this};
        return (Function1) ColorUtils(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1732684039, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), objArr, -1732684037, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    public final Function1<SomaXpCategoryFilterItemVO, Unit> ColorUtilsCompanion() {
        Object[] objArr = {this};
        return (Function1) ColorUtils(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -247932566, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), objArr, 247932569, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    public final Function1<Boolean, Unit> FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SomaXpCategoryFilterVO> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        List<SomaXpCategoryFilterVO> list = this.ColorUtilsCompanion;
        int i5 = i3 + 1;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        Object[] objArr = {this};
        return ((Integer) ColorUtils(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 33599528, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), objArr, -33599527, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion())).intValue();
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int i4 = WakelockPlusApi + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[SomaXpCategoryFilterVO.Type.values().length];
            try {
                iArr[SomaXpCategoryFilterVO.Type.IsEnabledMessageCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaXpCategoryFilterVO.Type.ColorUtils.ordinal()] = 2;
                int i = ColorUtils + 115;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SomaXpCategoryFilterVO.Type.ColorUtilsCompanion.ordinal()] = 3;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SomaXpCategoryFilterVO.Type.IsEnabledMessage.ordinal()] = 4;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SomaXpCategoryFilterVO.Type.FlutterError.ordinal()] = 5;
                int i6 = ColorUtils + 121;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                int i8 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit FlutterError(SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO) {
        Object[] objArr = {somaXpCategoryFilterItemVO};
        return (Unit) ColorUtils(TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1449580794, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), objArr, 1449580794, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion();
        int i4 = Messages_gKt + 25;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }
}
