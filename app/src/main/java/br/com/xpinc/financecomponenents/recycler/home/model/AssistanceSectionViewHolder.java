package br.com.xpinc.financecomponenents.recycler.home.model;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.patterns.AssistanceAction;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.mobile.soma.sheetaction.ActionCellView;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/AssistanceSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView;", Promotion.ACTION_VIEW, "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "actionClickListener", "<init>", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/AssistanceSection;", "item", "", "bind", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/AssistanceSection;)V", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AssistanceSectionViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final IActionClickListener actionClickListener;
    private final ActionCellView view;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/AssistanceSectionViewHolder$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/home/model/AssistanceSectionViewHolder;", "ColorUtils", "(Landroid/content/Context;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)Lbr/com/xpinc/financecomponenents/recycler/home/model/AssistanceSectionViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static AssistanceSectionViewHolder ColorUtils(Context p0, IActionClickListener p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            AssistanceSectionViewHolder assistanceSectionViewHolder = new AssistanceSectionViewHolder(new ActionCellView(p0, null, 0, 6, null), p1);
            int i2 = ColorUtilsCompanion + 87;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return assistanceSectionViewHolder;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssistanceSectionViewHolder(ActionCellView actionCellView, IActionClickListener iActionClickListener) {
        super(actionCellView);
        Intrinsics.checkNotNullParameter(actionCellView, "");
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        this.view = actionCellView;
        this.actionClickListener = iActionClickListener;
    }

    public final void bind(AssistanceSection item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        ActionCellView actionCellView = this.view;
        String title = item.getTitle();
        int icon = item.getIcon();
        ActionViewData.Menu menu = new ActionViewData.Menu(item.getAction());
        int i2 = R.color.Messages_gKt;
        int i3 = R.color.Messages_gKt;
        int i4 = R.color.Messages_gKt;
        actionCellView.ColorUtils(new ActionCellView.ActionViewVO(title, 0, Integer.valueOf(i2), Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(icon), menu, 2, null));
        actionCellView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        int dimensionPixelOffset = actionCellView.getResources().getDimensionPixelOffset(R.dimen.FlutterError);
        actionCellView.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        actionCellView.setOnActionClickListener(new Function1() { // from class: br.com.xpinc.financecomponenents.recycler.home.model.AssistanceSectionViewHolder$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 83;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                Unit unitM451$r8$lambda$xO7Npfsm9e8GQ7qgBikImODcAU = AssistanceSectionViewHolder.m451$r8$lambda$xO7Npfsm9e8GQ7qgBikImODcAU(this.f$0, (ActionViewData) obj);
                int i8 = IsEnabledMessageCompanion + 29;
                FlutterError = i8 % 128;
                if (i8 % 2 == 0) {
                    return unitM451$r8$lambda$xO7Npfsm9e8GQ7qgBikImODcAU;
                }
                throw null;
            }
        });
        int i5 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final Unit bind$lambda$1$lambda$0(AssistanceSectionViewHolder assistanceSectionViewHolder, ActionViewData actionViewData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(assistanceSectionViewHolder, "");
        Intrinsics.checkNotNullParameter(actionViewData, "");
        Object entity = actionViewData.getEntity();
        if (entity == Assistance.NEED_HELP) {
            int i4 = IsEnabledMessage + 101;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                assistanceSectionViewHolder.actionClickListener.ColorUtilsCompanion(AssistanceAction.OnNeedHelpClicked.INSTANCE);
                throw null;
            }
            assistanceSectionViewHolder.actionClickListener.ColorUtilsCompanion(AssistanceAction.OnNeedHelpClicked.INSTANCE);
        } else if (entity == Assistance.FEEDBACK) {
            int i5 = IsEnabledMessage + 101;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            assistanceSectionViewHolder.actionClickListener.ColorUtilsCompanion(AssistanceAction.OnFeedbackClicked.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    static {
        int i = ColorUtils + 109;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$xO7Npfsm-9e8GQ7qgBikImODcAU, reason: not valid java name */
    public static /* synthetic */ Unit m451$r8$lambda$xO7Npfsm9e8GQ7qgBikImODcAU(AssistanceSectionViewHolder assistanceSectionViewHolder, ActionViewData actionViewData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            bind$lambda$1$lambda$0(assistanceSectionViewHolder, actionViewData);
            throw null;
        }
        Unit unitBind$lambda$1$lambda$0 = bind$lambda$1$lambda$0(assistanceSectionViewHolder, actionViewData);
        int i3 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitBind$lambda$1$lambda$0;
        }
        obj.hashCode();
        throw null;
    }
}
