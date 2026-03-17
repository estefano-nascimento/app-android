package br.com.xpinc.preferencecenter.categories.presentation;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.cell.SomaCellListWithIconTwoLineDefaultView;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategory;
import br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesAdapter;
import br.com.xpinc.widgets.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.view.StateComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\n\u0010\u000fJ#\u0010\u0010\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesAdapter$PreferenceCenterCategoriesViewHolder;", "Lkotlin/Function1;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "IsEnabledMessage", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesAdapter$PreferenceCenterCategoriesViewHolder;", "ColorUtilsCompanion", "(Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesAdapter$PreferenceCenterCategoriesViewHolder;I)V", "getItemCount", "()I", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "", "FlutterError", "Ljava/util/List;", "IsEnabledMessageCompanion", "PreferenceCenterCategoriesViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterCategoriesAdapter extends RecyclerView.Adapter<PreferenceCenterCategoriesViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Function1<PreferenceCenterCategory, Unit> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<PreferenceCenterCategory> IsEnabledMessageCompanion;

    public static final /* synthetic */ Function1 IsEnabledMessage(PreferenceCenterCategoriesAdapter preferenceCenterCategoriesAdapter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Function1<PreferenceCenterCategory, Unit> function1 = preferenceCenterCategoriesAdapter.ColorUtils;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((PreferenceCenterCategoriesViewHolder) viewHolder, i);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PreferenceCenterCategoriesViewHolder preferenceCenterCategoriesViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        int i5 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return preferenceCenterCategoriesViewHolderIsEnabledMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreferenceCenterCategoriesAdapter(Function1<? super PreferenceCenterCategory, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
        this.IsEnabledMessageCompanion = new ArrayList();
    }

    public final void IsEnabledMessage(List<PreferenceCenterCategory> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<PreferenceCenterCategory> list = this.IsEnabledMessageCompanion;
        list.clear();
        list.addAll(p0);
        notifyDataSetChanged();
        int i4 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private PreferenceCenterCategoriesViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView = new SomaCellListWithIconTwoLineDefaultView(context, null, 0, R.style.IsEnabledMessageCompanion, 6, null);
        somaCellListWithIconTwoLineDefaultView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        PreferenceCenterCategoriesViewHolder preferenceCenterCategoriesViewHolder = new PreferenceCenterCategoriesViewHolder(this, somaCellListWithIconTwoLineDefaultView);
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterCategoriesViewHolder;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesAdapter$PreferenceCenterCategoriesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesAdapter;Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;)V", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;", "", "IsEnabledMessage", "(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/cell/SomaCellListWithIconTwoLineDefaultView;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class PreferenceCenterCategoriesViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        final /* synthetic */ PreferenceCenterCategoriesAdapter ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final SomaCellListWithIconTwoLineDefaultView FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreferenceCenterCategoriesViewHolder(PreferenceCenterCategoriesAdapter preferenceCenterCategoriesAdapter, SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView) {
            super(somaCellListWithIconTwoLineDefaultView);
            Intrinsics.checkNotNullParameter(somaCellListWithIconTwoLineDefaultView, "");
            this.ColorUtilsCompanion = preferenceCenterCategoriesAdapter;
            this.FlutterError = somaCellListWithIconTwoLineDefaultView;
        }

        private static final void IsEnabledMessage(PreferenceCenterCategoriesAdapter preferenceCenterCategoriesAdapter, PreferenceCenterCategory preferenceCenterCategory) {
            int i = 2 % 2;
            int i2 = ColorUtils + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(preferenceCenterCategoriesAdapter, "");
            Intrinsics.checkNotNullParameter(preferenceCenterCategory, "");
            PreferenceCenterCategoriesAdapter.IsEnabledMessage(preferenceCenterCategoriesAdapter).invoke(preferenceCenterCategory);
            int i4 = FlutterError + 11;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 91 / 0;
            }
        }

        public final void IsEnabledMessage(final PreferenceCenterCategory p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String title = p0.getTitle();
            if (title != null) {
                this.FlutterError.setLabel(title);
            }
            String description = p0.getDescription();
            if (description != null) {
                int i2 = ColorUtils + 121;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                this.FlutterError.setValue(description);
            }
            try {
                String icon = p0.getIcon();
                if (icon != null) {
                    int i4 = ColorUtils + 19;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView = this.FlutterError;
                    Context context = somaCellListWithIconTwoLineDefaultView.getContext();
                    Context context2 = this.FlutterError.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    somaCellListWithIconTwoLineDefaultView.setIcon(ContextCompat.getDrawable(context, ContextExtensionKt.IsEnabledMessageCompanion(context2, icon)));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.FlutterError.setShowChevron(true);
            this.FlutterError.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            SomaCellListWithIconTwoLineDefaultView somaCellListWithIconTwoLineDefaultView2 = this.FlutterError;
            final PreferenceCenterCategoriesAdapter preferenceCenterCategoriesAdapter = this.ColorUtilsCompanion;
            somaCellListWithIconTwoLineDefaultView2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesAdapter$PreferenceCenterCategoriesViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = 2 % 2;
                    int i7 = ColorUtilsCompanion + 69;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    PreferenceCenterCategoriesAdapter.PreferenceCenterCategoriesViewHolder.IsEnabledMessage(preferenceCenterCategoriesAdapter, p0, view);
                    int i9 = ColorUtilsCompanion + 109;
                    ColorUtils = i9 % 128;
                    if (i9 % 2 != 0) {
                        int i10 = 94 / 0;
                    }
                }
            });
        }

        private static /* synthetic */ void FlutterError(PreferenceCenterCategoriesAdapter preferenceCenterCategoriesAdapter, PreferenceCenterCategory preferenceCenterCategory, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    IsEnabledMessage(preferenceCenterCategoriesAdapter, preferenceCenterCategory);
                } else {
                    IsEnabledMessage(preferenceCenterCategoriesAdapter, preferenceCenterCategory);
                    Callback.onClick_exit();
                    throw null;
                }
            } finally {
                Callback.onClick_exit();
            }
        }

        public static /* synthetic */ void IsEnabledMessage(PreferenceCenterCategoriesAdapter preferenceCenterCategoriesAdapter, PreferenceCenterCategory preferenceCenterCategory, View view) {
            int i = 2 % 2;
            int i2 = FlutterError + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(preferenceCenterCategoriesAdapter, preferenceCenterCategory, view);
            int i4 = FlutterError + 99;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private void ColorUtilsCompanion(PreferenceCenterCategoriesViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessage(this.IsEnabledMessageCompanion.get(p1));
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessage(this.IsEnabledMessageCompanion.get(p1));
        }
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion.size();
        }
        this.IsEnabledMessageCompanion.size();
        throw null;
    }
}
