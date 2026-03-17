package br.com.xpinc.mobile.soma.cells.somaXpValidationList;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.cells.R;
import br.com.xpinc.mobile.soma.cells.databinding.ItemSomaXpValidationBinding;
import br.com.xpinc.mobile.soma.cells.somaXpValidationList.model.SomaXpValidationModel;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000 \u001e2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001f\u001eB\u0017\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u00112\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0017\u001a\u00020\t8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0018R\"\u0010\u000b\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0016\u0010\u0018R\"\u0010\u0016\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u000b\u0010\u0018R\"\u0010\u0019\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0018R\"\u0010\u0012\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0012\u0010\u0018R\"\u0010\u001c\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u000b\u0010\u000e\"\u0004\b\u0019\u0010\u0018R0\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@GX\u0087\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001d\"\u0004\b\u0012\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationListAdapter$SomaXpValidationViewHolder;", "", "Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/model/SomaXpValidationModel;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;I)Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationListAdapter$SomaXpValidationViewHolder;", "getItemCount", "()I", "getItemViewType", "(I)I", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationListAdapter$SomaXpValidationViewHolder;I)V", "ToggleMessageCompanion", "I", "FlutterError", "ColorUtilsCompanion", "(I)V", "IsEnabledMessage", "Messages_gKt", "ToggleMessage", "WakelockPlusApi", "Ljava/util/List;", "Companion", "SomaXpValidationViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpValidationListAdapter extends RecyclerView.Adapter<SomaXpValidationViewHolder> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<SomaXpValidationModel> ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i5);
        int i9 = ~(i4 | i5);
        int i10 = i7 | (~i5);
        int i11 = i9 | (~(i10 | i));
        int i12 = (~i) | i10;
        int i13 = i4 + i5 + i3 + (770105990 * i6) + ((-157043368) * i2);
        int i14 = i13 * i13;
        int i15 = ((315592168 * i4) - 1432092672) + ((-1000312294) * i5) + ((-1315904462) * i8) + ((-657952231) * i11) + (657952231 * i12) + ((-342360064) * i3) + ((-2121269248) * i6) + (1950351360 * i2) + ((-66846720) * i14);
        int i16 = (i4 * 105828664) + 1394048361 + (i5 * 105827886) + (i8 * (-778)) + (i11 * (-389)) + (i12 * 389) + (i3 * 105828275) + (i6 * (-227623502)) + (i2 * 619312264) + (i14 * 1925971968);
        int i17 = i15 + (i16 * i16 * 261881856);
        return i17 != 1 ? i17 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpValidationListAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = WakelockPlusApiCompanioncodec2 + 65;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            list = CollectionsKt.emptyList();
            int i4 = WakelockPlusApiCompanion + 31;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
        }
        this(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 63;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((SomaXpValidationViewHolder) viewHolder, i);
        if (i4 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 31;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        SomaXpValidationViewHolder somaXpValidationViewHolderColorUtils = ColorUtils(viewGroup, i);
        if (i4 != 0) {
            return somaXpValidationViewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SomaXpValidationListAdapter(List<SomaXpValidationModel> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ToggleMessage = list;
    }

    public final void IsEnabledMessageCompanion(List<SomaXpValidationModel> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.ToggleMessage = list;
        notifyDataSetChanged();
        int i4 = WakelockPlusApiCompanion + 19;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private SomaXpValidationViewHolder ColorUtils(ViewGroup p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ItemSomaXpValidationBinding itemSomaXpValidationBindingColorUtils = ItemSomaXpValidationBinding.ColorUtils(LayoutInflater.from(p0.getContext()), p0);
        LinearLayout linearLayoutIsEnabledMessage = itemSomaXpValidationBindingColorUtils.IsEnabledMessage();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        if (p1 == 0) {
            int i2 = WakelockPlusApiCompanion + 41;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 == 0) {
                Context context = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                marginLayoutParams.bottomMargin = (int) ContextExtensionKt.ColorUtils(context, R.attr.WakelockPlusApiCompanioncodec2);
                int i3 = 80 / 0;
            } else {
                Context context2 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                marginLayoutParams.bottomMargin = (int) ContextExtensionKt.ColorUtils(context2, R.attr.WakelockPlusApiCompanioncodec2);
            }
            int i4 = WakelockPlusApiCompanion + 65;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
        linearLayoutIsEnabledMessage.setLayoutParams(marginLayoutParams);
        Intrinsics.checkNotNullExpressionValue(itemSomaXpValidationBindingColorUtils, "");
        return new SomaXpValidationViewHolder(this, itemSomaXpValidationBindingColorUtils);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessage.size();
            throw null;
        }
        int size = this.ToggleMessage.size();
        int i3 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 23 / 0;
            if (CollectionsKt.getLastIndex(this.ToggleMessage) != p0) {
                return 0;
            }
        } else if (CollectionsKt.getLastIndex(this.ToggleMessage) != p0) {
            return 0;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return 1;
    }

    private void IsEnabledMessageCompanion(SomaXpValidationViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessageCompanion(this.ToggleMessage.get(p1));
            int i3 = 30 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessageCompanion(this.ToggleMessage.get(p1));
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0011R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationListAdapter$SomaXpValidationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/cells/databinding/ItemSomaXpValidationBinding;", "p0", "<init>", "(Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationListAdapter;Lbr/com/xpinc/mobile/soma/cells/databinding/ItemSomaXpValidationBinding;)V", "Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/model/SomaXpValidationModel;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/model/SomaXpValidationModel;)V", "Landroid/content/Context;", "p1", "Landroid/graphics/drawable/Drawable;", "FlutterError", "(Landroid/content/Context;Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/model/SomaXpValidationModel;)Landroid/graphics/drawable/Drawable;", "", "p2", "(Landroid/content/Context;II)Landroid/graphics/drawable/Drawable;", "Lbr/com/xpinc/mobile/soma/cells/databinding/ItemSomaXpValidationBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class SomaXpValidationViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final ItemSomaXpValidationBinding IsEnabledMessageCompanion;
        final /* synthetic */ SomaXpValidationListAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SomaXpValidationViewHolder(SomaXpValidationListAdapter somaXpValidationListAdapter, ItemSomaXpValidationBinding itemSomaXpValidationBinding) {
            super(itemSomaXpValidationBinding.IsEnabledMessage());
            Intrinsics.checkNotNullParameter(itemSomaXpValidationBinding, "");
            this.IsEnabledMessageCompanion = somaXpValidationListAdapter;
            this.IsEnabledMessageCompanion = itemSomaXpValidationBinding;
        }

        public final void IsEnabledMessageCompanion(SomaXpValidationModel p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.IsEnabledMessage.setText(p0.getMessage());
            ImageView imageView = this.IsEnabledMessageCompanion.FlutterError;
            Context context = this.IsEnabledMessageCompanion.IsEnabledMessage().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            imageView.setImageDrawable(FlutterError(context, p0));
            int i4 = ColorUtilsCompanion + 1;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        private final Drawable FlutterError(Context p0, SomaXpValidationModel p1) {
            int i = 2 % 2;
            int i2 = WhenMappings.$EnumSwitchMapping$0[p1.getItemType().ordinal()];
            if (i2 == 1) {
                return FlutterError(p0, this.IsEnabledMessageCompanion.Messages_gKt(), this.IsEnabledMessageCompanion.FlutterError());
            }
            int i3 = ColorUtils;
            int i4 = i3 + 91;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0 ? i2 == 2 : i2 == 3) {
                Drawable drawableFlutterError = FlutterError(p0, this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(), this.IsEnabledMessageCompanion.ColorUtilsCompanion());
                int i5 = ColorUtilsCompanion + 99;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return drawableFlutterError;
            }
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i7 = i3 + 125;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return FlutterError(p0, ((Integer) SomaXpValidationListAdapter.ColorUtilsCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion}, ItemRadioBinding.IsEnabledMessage(), 106174504, -106174504, ItemRadioBinding.IsEnabledMessage())).intValue(), this.IsEnabledMessageCompanion.IsEnabledMessage());
        }

        private static Drawable FlutterError(Context p0, int p1, int p2) {
            Drawable drawableWakelockPlusApi;
            int i = 2 % 2;
            Drawable drawable = ContextCompat.getDrawable(p0, p1);
            Drawable drawable2 = null;
            if (drawable != null && (drawableWakelockPlusApi = DrawableCompat.WakelockPlusApi(drawable)) != null) {
                int i2 = ColorUtils + 71;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    DrawableCompat.ColorUtils(drawableWakelockPlusApi, ExtentionsKt.IsEnabledMessageCompanion(p0, p2));
                    throw null;
                }
                DrawableCompat.ColorUtils(drawableWakelockPlusApi, ExtentionsKt.IsEnabledMessageCompanion(p0, p2));
                drawable2 = drawableWakelockPlusApi;
            }
            int i3 = ColorUtilsCompanion + 11;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return drawable2;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            static {
                int[] iArr = new int[SomaXpValidationItemType.values().length];
                try {
                    iArr[SomaXpValidationItemType.IsEnabledMessageCompanion.ordinal()] = 1;
                    int i = IsEnabledMessageCompanion + 119;
                    IsEnabledMessage = i % 128;
                    int i2 = i % 2;
                    int i3 = 2 % 2;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SomaXpValidationItemType.ColorUtils.ordinal()] = 2;
                    int i4 = IsEnabledMessage + 109;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SomaXpValidationItemType.IsEnabledMessage.ordinal()] = 3;
                    int i6 = 2 % 2;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationListAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaXpValidationListAdapter somaXpValidationListAdapter = (SomaXpValidationListAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        somaXpValidationListAdapter.FlutterError = iIntValue;
        int i5 = i3 + 77;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpValidationListAdapter somaXpValidationListAdapter = (SomaXpValidationListAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        somaXpValidationListAdapter.ColorUtilsCompanion = iIntValue;
        if (i4 == 0) {
            int i5 = 95 / 0;
        }
        int i6 = i3 + 31;
        WakelockPlusApiCompanion = i6 % 128;
        Object obj = null;
        if (i6 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpValidationListAdapter somaXpValidationListAdapter = (SomaXpValidationListAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 125;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = somaXpValidationListAdapter.WakelockPlusApi;
        int i6 = i2 + 51;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return Integer.valueOf(i5);
        }
        int i7 = 49 / 0;
        return Integer.valueOf(i5);
    }

    public final void ToggleMessage(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 59;
        int i4 = i3 % 128;
        WakelockPlusApiCompanion = i4;
        int i5 = i3 % 2;
        this.IsEnabledMessage = i;
        if (i5 != 0) {
            int i6 = 34 / 0;
        }
        int i7 = i4 + 117;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(int i) {
        ColorUtilsCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), new Object[]{this, Integer.valueOf(i)}, ItemRadioBinding.IsEnabledMessage(), -721288826, 721288827, ItemRadioBinding.IsEnabledMessage());
    }

    public final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2;
        int i4 = i3 + 73;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.IsEnabledMessageCompanion = i;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i3 + 51;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtils = i;
        if (i4 != 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2;
        int i4 = i3 + 101;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.WakelockPlusApi = i;
        int i6 = i3 + 27;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 90 / 0;
        }
    }

    public final void ColorUtils(int i) {
        ColorUtilsCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), new Object[]{this, Integer.valueOf(i)}, ItemRadioBinding.IsEnabledMessage(), -1257553763, 1257553765, ItemRadioBinding.IsEnabledMessage());
    }

    public final int Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.IsEnabledMessage;
        if (i3 == 0) {
            int i5 = 94 / 0;
        }
        return i4;
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 83;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.ColorUtilsCompanion;
        int i5 = i2 + 51;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 49;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.IsEnabledMessageCompanion;
        int i6 = i2 + 35;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int ColorUtils() {
        return ((Integer) ColorUtilsCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), new Object[]{this}, ItemRadioBinding.IsEnabledMessage(), 106174504, -106174504, ItemRadioBinding.IsEnabledMessage())).intValue();
    }

    public final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.FlutterError;
        int i5 = i3 + 67;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public SomaXpValidationListAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    static {
        int i = WakelockPlusApi + 3;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 89 / 0;
        }
    }
}
