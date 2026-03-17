package br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.adapter;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.Interaction;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionListElementVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionListElementVOIdentifier;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionSectionTitleVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.viewholder.DigitalAccountTermAndConditionSectionTitleViewHolder;
import br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.viewholder.DigitalAccountTermAndConditionViewHolder;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.typography.SomaTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00198\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u001e\u0010\u0015\u001a\f\u0012\b\u0012\u0006*\u00020\u00140\u00140\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001d"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/recycler/adapter/DigitalAccountTermsAndConditionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/Interaction;", "p0", "<init>", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/Interaction;)V", "Landroid/view/ViewGroup;", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemViewType", "(I)I", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVO;", "ColorUtilsCompanion", "(Ljava/util/List;)V", "ColorUtils", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/Interaction;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "FlutterError", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Landroidx/recyclerview/widget/AsyncListDiffer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountTermsAndConditionsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Interaction ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DiffUtil.ItemCallback<TermAndConditionListElementVO> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AsyncListDiffer<TermAndConditionListElementVO> ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DigitalAccountTermsAndConditionsAdapter(Interaction interaction, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 113;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 1;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            interaction = null;
        }
        this(interaction);
    }

    public DigitalAccountTermsAndConditionsAdapter(Interaction interaction) {
        this.ColorUtils = interaction;
        DiffUtil.ItemCallback<TermAndConditionListElementVO> itemCallback = new DiffUtil.ItemCallback<TermAndConditionListElementVO>() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.adapter.DigitalAccountTermsAndConditionsAdapter$DIFF_CALLBACK$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final /* synthetic */ boolean areContentsTheSame(TermAndConditionListElementVO termAndConditionListElementVO, TermAndConditionListElementVO termAndConditionListElementVO2) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 17;
                FlutterError = i2 % 128;
                TermAndConditionListElementVO termAndConditionListElementVO3 = termAndConditionListElementVO;
                TermAndConditionListElementVO termAndConditionListElementVO4 = termAndConditionListElementVO2;
                if (i2 % 2 == 0) {
                    IsEnabledMessageCompanion(termAndConditionListElementVO3, termAndConditionListElementVO4);
                    throw null;
                }
                boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(termAndConditionListElementVO3, termAndConditionListElementVO4);
                int i3 = FlutterError + 59;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 85 / 0;
                }
                return zIsEnabledMessageCompanion;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final /* synthetic */ boolean areItemsTheSame(TermAndConditionListElementVO termAndConditionListElementVO, TermAndConditionListElementVO termAndConditionListElementVO2) {
                int i = 2 % 2;
                int i2 = FlutterError + 27;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                boolean zIsEnabledMessage = IsEnabledMessage(termAndConditionListElementVO, termAndConditionListElementVO2);
                if (i3 != 0) {
                    int i4 = 76 / 0;
                }
                int i5 = FlutterError + 55;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return zIsEnabledMessage;
            }

            private static boolean IsEnabledMessage(TermAndConditionListElementVO p0, TermAndConditionListElementVO p1) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 1;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                boolean zAreEqual = Intrinsics.areEqual(p0.getId(), p1.getId());
                int i4 = IsEnabledMessageCompanion + 17;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return zAreEqual;
                }
                throw null;
            }

            private static boolean IsEnabledMessageCompanion(TermAndConditionListElementVO p0, TermAndConditionListElementVO p1) {
                TermAndConditionVO termAndConditionVO;
                TermAndConditionVO termAndConditionVO2;
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                if ((p0 instanceof TermAndConditionVO) && (p1 instanceof TermAndConditionVO)) {
                    int i2 = IsEnabledMessageCompanion + 43;
                    FlutterError = i2 % 128;
                    if (i2 % 2 == 0) {
                        termAndConditionVO = (TermAndConditionVO) p0;
                        termAndConditionVO2 = (TermAndConditionVO) p1;
                        int i3 = 41 / 0;
                        if (!Intrinsics.areEqual(termAndConditionVO.getTitle(), termAndConditionVO2.getTitle())) {
                            return false;
                        }
                    } else {
                        termAndConditionVO = (TermAndConditionVO) p0;
                        termAndConditionVO2 = (TermAndConditionVO) p1;
                        if (!Intrinsics.areEqual(termAndConditionVO.getTitle(), termAndConditionVO2.getTitle())) {
                            return false;
                        }
                    }
                    if (!Intrinsics.areEqual(termAndConditionVO.getSubtitle(), termAndConditionVO2.getSubtitle())) {
                        return false;
                    }
                } else {
                    if (!(p0 instanceof TermAndConditionSectionTitleVO)) {
                        return false;
                    }
                    int i4 = IsEnabledMessageCompanion + 107;
                    int i5 = i4 % 128;
                    FlutterError = i5;
                    if (i4 % 2 == 0) {
                        int i6 = 46 / 0;
                        if (!(p1 instanceof TermAndConditionSectionTitleVO)) {
                            return false;
                        }
                    } else if (!(p1 instanceof TermAndConditionSectionTitleVO)) {
                        return false;
                    }
                    int i7 = i5 + 117;
                    IsEnabledMessageCompanion = i7 % 128;
                    TermAndConditionSectionTitleVO termAndConditionSectionTitleVO = (TermAndConditionSectionTitleVO) p0;
                    if (i7 % 2 != 0) {
                        termAndConditionSectionTitleVO.getTitleRes();
                        ((TermAndConditionSectionTitleVO) p1).getTitleRes();
                        throw null;
                    }
                    if (termAndConditionSectionTitleVO.getTitleRes() != ((TermAndConditionSectionTitleVO) p1).getTitleRes()) {
                        return false;
                    }
                }
                return true;
            }
        };
        this.FlutterError = itemCallback;
        this.ColorUtilsCompanion = new AsyncListDiffer<>(this, itemCallback);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) throws Exception {
        DigitalAccountTermAndConditionSectionTitleViewHolder digitalAccountTermAndConditionSectionTitleViewHolder;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        TermAndConditionListElementVOIdentifier.Companion companion = TermAndConditionListElementVOIdentifier.INSTANCE;
        int i4 = WhenMappings.$EnumSwitchMapping$0[TermAndConditionListElementVOIdentifier.Companion.IsEnabledMessage(p1).ordinal()];
        if (i4 != 1) {
            int i5 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Context context = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            digitalAccountTermAndConditionSectionTitleViewHolder = new DigitalAccountTermAndConditionViewHolder(new SomaCellItemView(context, null, 0, 0, 0, 0, 62, null), this.ColorUtils);
        } else {
            digitalAccountTermAndConditionSectionTitleViewHolder = new DigitalAccountTermAndConditionSectionTitleViewHolder(new SomaTextView(new ContextThemeWrapper(p0.getContext(), R.style.ArtificialStackFrames), null, 0, 6, null));
        }
        int i7 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return digitalAccountTermAndConditionSectionTitleViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int iOrdinal;
        int i = 2 % 2;
        TermAndConditionListElementVO termAndConditionListElementVO = this.ColorUtilsCompanion.Messages_gKt.get(p0);
        if (termAndConditionListElementVO instanceof TermAndConditionVO) {
            iOrdinal = TermAndConditionListElementVOIdentifier.CONTENT.ordinal();
            int i2 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } else {
            if (!(termAndConditionListElementVO instanceof TermAndConditionSectionTitleVO)) {
                throw new IllegalArgumentException("You shall not pass! We should verify");
            }
            iOrdinal = TermAndConditionListElementVOIdentifier.TITLE.ordinal();
        }
        int i4 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iOrdinal;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = null;
        if (p0 instanceof DigitalAccountTermAndConditionViewHolder) {
            int i2 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                TermAndConditionListElementVO termAndConditionListElementVO = this.ColorUtilsCompanion.Messages_gKt.get(p1);
                Intrinsics.checkNotNull(termAndConditionListElementVO, "");
                ((DigitalAccountTermAndConditionViewHolder) p0).ColorUtilsCompanion((TermAndConditionVO) termAndConditionListElementVO);
                return;
            } else {
                TermAndConditionListElementVO termAndConditionListElementVO2 = this.ColorUtilsCompanion.Messages_gKt.get(p1);
                Intrinsics.checkNotNull(termAndConditionListElementVO2, "");
                ((DigitalAccountTermAndConditionViewHolder) p0).ColorUtilsCompanion((TermAndConditionVO) termAndConditionListElementVO2);
                throw null;
            }
        }
        if (p0 instanceof DigitalAccountTermAndConditionSectionTitleViewHolder) {
            int i3 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i3 % 128;
            DigitalAccountTermAndConditionSectionTitleViewHolder digitalAccountTermAndConditionSectionTitleViewHolder = (DigitalAccountTermAndConditionSectionTitleViewHolder) p0;
            if (i3 % 2 != 0) {
                TermAndConditionListElementVO termAndConditionListElementVO3 = this.ColorUtilsCompanion.Messages_gKt.get(p1);
                Intrinsics.checkNotNull(termAndConditionListElementVO3, "");
                digitalAccountTermAndConditionSectionTitleViewHolder.IsEnabledMessage((TermAndConditionSectionTitleVO) termAndConditionListElementVO3);
                throw null;
            }
            TermAndConditionListElementVO termAndConditionListElementVO4 = this.ColorUtilsCompanion.Messages_gKt.get(p1);
            Intrinsics.checkNotNull(termAndConditionListElementVO4, "");
            digitalAccountTermAndConditionSectionTitleViewHolder.IsEnabledMessage((TermAndConditionSectionTitleVO) termAndConditionListElementVO4);
        }
        int i4 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.Messages_gKt.size();
        }
        this.ColorUtilsCompanion.Messages_gKt.size();
        throw null;
    }

    public final void ColorUtilsCompanion(List<? extends TermAndConditionListElementVO> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.IsEnabledMessage(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.IsEnabledMessage(p0);
            int i3 = 25 / 0;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[TermAndConditionListElementVOIdentifier.values().length];
            try {
                iArr[TermAndConditionListElementVOIdentifier.TITLE.ordinal()] = 1;
                int i = IsEnabledMessage + 15;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 / 3;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TermAndConditionListElementVOIdentifier.CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessage + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public DigitalAccountTermsAndConditionsAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
