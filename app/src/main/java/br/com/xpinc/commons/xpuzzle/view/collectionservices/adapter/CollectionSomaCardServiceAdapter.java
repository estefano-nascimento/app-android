package br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.CollectionSomaCardServiceAdapter;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import com.xpinc.soma.cards.SomaCardService;
import com.xpinc.soma.cards.services.vo.SomaCardServiceVO;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 '2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002('B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\f\u0010\nJ#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000b\u0010\u0010J#\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\t\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\f\u001a\u00020\u000e8\u0000@\u0001X\u0080\u000e¢\u0006\f\n\u0004\b\f\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u00020\u000e8\u0000@\u0001X\u0081\u000e¢\u0006\f\n\u0004\b\t\u0010\u0014\"\u0004\b\u0017\u0010\u0016R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00188\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b\"\u0004\b\u0017\u0010\u001cR6\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b\u0018\u00010\u001d8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\f\u0010!\"\u0004\b\f\u0010\"R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010$R\u0016\u0010\u0019\u001a\u00020%8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010&"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/CollectionSomaCardServiceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/CollectionSomaCardServiceAdapter$ViewHolder;", "<init>", "()V", "", "Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", "p0", "", "IsEnabledMessage", "(Ljava/util/List;)V", "ColorUtils", "ColorUtilsCompanion", "Landroid/view/ViewGroup;", "", "p1", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/CollectionSomaCardServiceAdapter$ViewHolder;", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/CollectionSomaCardServiceAdapter$ViewHolder;I)V", "getItemCount", "()I", "I", "IsEnabledMessageCompanion", "(I)V", "FlutterError", "Lkotlin/Function0;", "Messages_gKt", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "", "WakelockPlusApiCompanion", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Lcom/xpinc/soma/view/StateComponent$State;", "Lcom/xpinc/soma/view/StateComponent$State;", "Companion", "ViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionSomaCardServiceAdapter extends RecyclerView.Adapter<ViewHolder> {
    private static final Companion Companion = new Companion(null);
    private static final DiffUtil.ItemCallback<SomaCardServiceVO> IsEnabledMessageCompanion = new DiffUtil.ItemCallback<SomaCardServiceVO>() { // from class: br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.CollectionSomaCardServiceAdapter$Companion$DIFF_CALLBACK$1
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(SomaCardServiceVO somaCardServiceVO, SomaCardServiceVO somaCardServiceVO2) {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            ColorUtils = i2 % 128;
            SomaCardServiceVO somaCardServiceVO3 = somaCardServiceVO;
            SomaCardServiceVO somaCardServiceVO4 = somaCardServiceVO2;
            if (i2 % 2 == 0) {
                return FlutterError(somaCardServiceVO3, somaCardServiceVO4);
            }
            FlutterError(somaCardServiceVO3, somaCardServiceVO4);
            throw null;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(SomaCardServiceVO somaCardServiceVO, SomaCardServiceVO somaCardServiceVO2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 79;
            FlutterError = i2 % 128;
            SomaCardServiceVO somaCardServiceVO3 = somaCardServiceVO;
            SomaCardServiceVO somaCardServiceVO4 = somaCardServiceVO2;
            if (i2 % 2 == 0) {
                IsEnabledMessage(somaCardServiceVO3, somaCardServiceVO4);
                throw null;
            }
            boolean zIsEnabledMessage = IsEnabledMessage(somaCardServiceVO3, somaCardServiceVO4);
            int i3 = FlutterError + 95;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return zIsEnabledMessage;
        }

        private static boolean IsEnabledMessage(SomaCardServiceVO p0, SomaCardServiceVO p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i4 = ColorUtils + 103;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return zAreEqual;
        }

        private static boolean FlutterError(SomaCardServiceVO p0, SomaCardServiceVO p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i4 = FlutterError + 27;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return zAreEqual;
        }
    };
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Function0<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Function2<? super Integer, ? super String, Unit> ColorUtils;
    private int ColorUtilsCompanion = -2;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int FlutterError = -2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AsyncListDiffer<SomaCardServiceVO> IsEnabledMessageCompanion = new AsyncListDiffer<>(this, IsEnabledMessageCompanion);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private StateComponent.State Messages_gKt = StateComponent.State.WakelockPlusApi;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i6) | i5 | i3);
        int i8 = i6 | i5 | i3;
        int i9 = (~((~i5) | (~i3))) | i7;
        int i10 = i5 + i3 + i4 + (1512347918 * i) + (2033855975 * i2);
        int i11 = i10 * i10;
        int i12 = ((i5 * 1295388527) - 26148864) + (1295388527 * i3) + (2139102940 * i7) + (i8 * 1077932178) + (1077932178 * i9) + ((-1921646592) * i4) + (1114898432 * i) + (1668939776 * i2) + (346619904 * i11);
        int i13 = ((i5 * 1848112433) - 751391395) + (i3 * 1848112433) + (i7 * (-92)) + (i8 * 46) + (i9 * 46) + (i4 * 1848112479) + (i * (-818859470)) + (i2 * (-357164103)) + (i11 * 1740046336);
        int i14 = i12 + (i13 * i13 * 1721171968);
        return i14 != 1 ? i14 != 2 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CollectionSomaCardServiceAdapter collectionSomaCardServiceAdapter = (CollectionSomaCardServiceAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        StateComponent.State state = collectionSomaCardServiceAdapter.Messages_gKt;
        int i5 = i3 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return state;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage((ViewHolder) viewHolder, i);
        if (i4 == 0) {
            int i5 = 80 / 0;
        }
        int i6 = ToggleMessage + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ViewHolder viewHolderColorUtils = ColorUtils(viewGroup);
        int i5 = ToggleMessage + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return viewHolderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CollectionSomaCardServiceAdapter collectionSomaCardServiceAdapter = (CollectionSomaCardServiceAdapter) objArr[0];
        List<SomaCardServiceVO> list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        collectionSomaCardServiceAdapter.Messages_gKt = StateComponent.State.WakelockPlusApi;
        collectionSomaCardServiceAdapter.IsEnabledMessageCompanion.IsEnabledMessage(list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void ColorUtils(List<SomaCardServiceVO> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.Messages_gKt = StateComponent.State.ColorUtils;
        this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(List<SomaCardServiceVO> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.Messages_gKt = StateComponent.State.ColorUtilsCompanion;
            this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.Messages_gKt = StateComponent.State.ColorUtilsCompanion;
            this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
            throw null;
        }
    }

    private ViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaCardService somaCardService = new SomaCardService(context, null, 0, 0, 14, null);
        somaCardService.setLayoutParams(new LinearLayout.LayoutParams(this.ColorUtilsCompanion, this.FlutterError));
        ViewHolder viewHolder = new ViewHolder(this, somaCardService);
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return viewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessage(ViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            List<SomaCardServiceVO> list = this.IsEnabledMessageCompanion.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(list, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        List<SomaCardServiceVO> list2 = this.IsEnabledMessageCompanion.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(list2, "");
        SomaCardServiceVO somaCardServiceVO = (SomaCardServiceVO) CollectionsKt.getOrNull(list2, p1);
        if (somaCardServiceVO != null) {
            p0.FlutterError(somaCardServiceVO, p1);
        }
        int i3 = ToggleMessage + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            size = this.IsEnabledMessageCompanion.Messages_gKt.size();
            int i3 = 17 / 0;
        } else {
            size = this.IsEnabledMessageCompanion.Messages_gKt.size();
        }
        int i4 = ToggleMessage + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/CollectionSomaCardServiceAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cards/SomaCardService;", "p0", "<init>", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/CollectionSomaCardServiceAdapter;Lcom/xpinc/soma/cards/SomaCardService;)V", "Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", "", "p1", "", "FlutterError", "(Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;I)V", "ColorUtils", "Lcom/xpinc/soma/cards/SomaCardService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final SomaCardService IsEnabledMessage;
        final /* synthetic */ CollectionSomaCardServiceAdapter FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CollectionSomaCardServiceAdapter collectionSomaCardServiceAdapter, SomaCardService somaCardService) {
            super(somaCardService);
            Intrinsics.checkNotNullParameter(somaCardService, "");
            this.FlutterError = collectionSomaCardServiceAdapter;
            this.IsEnabledMessage = somaCardService;
        }

        public final void FlutterError(SomaCardServiceVO p0, final int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaCardService somaCardService = this.IsEnabledMessage;
            final CollectionSomaCardServiceAdapter collectionSomaCardServiceAdapter = this.FlutterError;
            somaCardService.setContent(p0);
            somaCardService.setCurrentState((StateComponent.State) CollectionSomaCardServiceAdapter.FlutterError(new Object[]{collectionSomaCardServiceAdapter}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), 1545454077, x.b.ColorUtilsCompanion(), -1545454076, x.b.ColorUtilsCompanion()));
            int i4 = WhenMappings.$EnumSwitchMapping$0[((StateComponent.State) CollectionSomaCardServiceAdapter.FlutterError(new Object[]{collectionSomaCardServiceAdapter}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), 1545454077, x.b.ColorUtilsCompanion(), -1545454076, x.b.ColorUtilsCompanion())).ordinal()];
            if (i4 == 1) {
                somaCardService.setOnCardClicked(new Function1() { // from class: br.com.xpinc.commons.xpuzzle.view.collectionservices.adapter.CollectionSomaCardServiceAdapter$ViewHolder$$ExternalSyntheticLambda0
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i5 = 2 % 2;
                        int i6 = ColorUtilsCompanion + 13;
                        IsEnabledMessageCompanion = i6 % 128;
                        int i7 = i6 % 2;
                        CollectionSomaCardServiceAdapter collectionSomaCardServiceAdapter2 = collectionSomaCardServiceAdapter;
                        if (i7 != 0) {
                            return CollectionSomaCardServiceAdapter.ViewHolder.FlutterError(collectionSomaCardServiceAdapter2, p1, (String) obj);
                        }
                        CollectionSomaCardServiceAdapter.ViewHolder.FlutterError(collectionSomaCardServiceAdapter2, p1, (String) obj);
                        throw null;
                    }
                });
            } else if (i4 != 2) {
                int i5 = IsEnabledMessage + 107;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                somaCardService.setOnCardErrorClicked(collectionSomaCardServiceAdapter.IsEnabledMessageCompanion());
                return;
            }
            int i7 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                throw null;
            }
        }

        private static final Unit IsEnabledMessage(CollectionSomaCardServiceAdapter collectionSomaCardServiceAdapter, int i, String str) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(collectionSomaCardServiceAdapter, "");
            Intrinsics.checkNotNullParameter(str, "");
            Function2<Integer, String, Unit> function2ColorUtilsCompanion = collectionSomaCardServiceAdapter.ColorUtilsCompanion();
            if (function2ColorUtilsCompanion != null) {
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                function2ColorUtilsCompanion.invoke(Integer.valueOf(i), str);
                int i5 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            Unit unit = Unit.INSTANCE;
            int i7 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                return unit;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            static {
                int[] iArr = new int[StateComponent.State.values().length];
                try {
                    iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
                    int i = ColorUtils + 15;
                    IsEnabledMessage = i % 128;
                    int i2 = i % 2;
                    int i3 = 2 % 2;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int i4 = ColorUtils + 63;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 1 / 0;
                }
            }
        }

        public static /* synthetic */ Unit FlutterError(CollectionSomaCardServiceAdapter collectionSomaCardServiceAdapter, int i, String str) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 97;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                IsEnabledMessage(collectionSomaCardServiceAdapter, i, str);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Unit unitIsEnabledMessage = IsEnabledMessage(collectionSomaCardServiceAdapter, i, str);
            int i4 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return unitIsEnabledMessage;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/adapter/CollectionSomaCardServiceAdapter$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", "IsEnabledMessageCompanion", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessageCompanion + 87;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CollectionSomaCardServiceAdapter collectionSomaCardServiceAdapter = (CollectionSomaCardServiceAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        collectionSomaCardServiceAdapter.ColorUtilsCompanion = iIntValue;
        int i5 = i3 + 79;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void IsEnabledMessage(List<SomaCardServiceVO> p0) {
        FlutterError(new Object[]{this, p0}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -1845015723, x.b.ColorUtilsCompanion(), 1845015725, x.b.ColorUtilsCompanion());
    }

    public final void ColorUtilsCompanion(Function2<? super Integer, ? super String, Unit> function2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = function2;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessage = function0;
        if (i4 == 0) {
            int i5 = 75 / 0;
        }
        int i6 = i2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(int i) {
        FlutterError(new Object[]{this, Integer.valueOf(i)}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -211165847, x.b.ColorUtilsCompanion(), 211165847, x.b.ColorUtilsCompanion());
    }

    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 107;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        this.FlutterError = i;
        if (i5 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i6 = i3 + 43;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final Function2<Integer, String, Unit> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        Function2 function2 = this.ColorUtils;
        int i5 = i3 + 17;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return function2;
    }

    public final Function0<Unit> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ StateComponent.State FlutterError(CollectionSomaCardServiceAdapter collectionSomaCardServiceAdapter) {
        return (StateComponent.State) FlutterError(new Object[]{collectionSomaCardServiceAdapter}, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), 1545454077, x.b.ColorUtilsCompanion(), -1545454076, x.b.ColorUtilsCompanion());
    }
}
