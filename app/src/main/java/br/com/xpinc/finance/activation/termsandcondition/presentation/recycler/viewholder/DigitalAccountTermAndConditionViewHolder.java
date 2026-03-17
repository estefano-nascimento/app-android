package br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.Interaction;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionVO;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import com.xpinc.soma.cells.SomaCellItemView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/recycler/viewholder/DigitalAccountTermAndConditionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cells/SomaCellItemView;", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/Interaction;", "p1", "<init>", "(Lcom/xpinc/soma/cells/SomaCellItemView;Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/Interaction;)V", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionVO;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionVO;)V", "IsEnabledMessage", "Lcom/xpinc/soma/cells/SomaCellItemView;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/Interaction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountTermAndConditionViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaCellItemView ColorUtilsCompanion;
    private final Interaction IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalAccountTermAndConditionViewHolder(SomaCellItemView somaCellItemView, Interaction interaction) {
        super(somaCellItemView);
        Intrinsics.checkNotNullParameter(somaCellItemView, "");
        this.ColorUtilsCompanion = somaCellItemView;
        this.IsEnabledMessageCompanion = interaction;
    }

    public final void ColorUtilsCompanion(final TermAndConditionVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaCellItemView somaCellItemView = this.ColorUtilsCompanion;
        somaCellItemView.setHasAction(true);
        somaCellItemView.setTitle(p0.getTitle());
        somaCellItemView.setDescription(p0.getSubtitle());
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        View view = this.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "");
        DebounceClickListener.Companion.IsEnabledMessage(view, new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.viewholder.DigitalAccountTermAndConditionViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermAndConditionViewHolder digitalAccountTermAndConditionViewHolder = this.FlutterError;
                if (i4 == 0) {
                    return DigitalAccountTermAndConditionViewHolder.ColorUtils(digitalAccountTermAndConditionViewHolder, p0);
                }
                int i5 = 23 / 0;
                return DigitalAccountTermAndConditionViewHolder.ColorUtils(digitalAccountTermAndConditionViewHolder, p0);
            }
        });
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 51 / 0;
        }
    }

    private static final Unit IsEnabledMessage(DigitalAccountTermAndConditionViewHolder digitalAccountTermAndConditionViewHolder, TermAndConditionVO termAndConditionVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermAndConditionViewHolder, "");
        Intrinsics.checkNotNullParameter(termAndConditionVO, "");
        Interaction interaction = digitalAccountTermAndConditionViewHolder.IsEnabledMessageCompanion;
        if (interaction != null) {
            int i2 = ColorUtils + 79;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                interaction.FlutterError(termAndConditionVO);
                throw null;
            }
            interaction.FlutterError(termAndConditionVO);
            int i3 = ColorUtils + 1;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountTermAndConditionViewHolder digitalAccountTermAndConditionViewHolder, TermAndConditionVO termAndConditionVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(digitalAccountTermAndConditionViewHolder, termAndConditionVO);
        int i4 = FlutterError + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }
}
