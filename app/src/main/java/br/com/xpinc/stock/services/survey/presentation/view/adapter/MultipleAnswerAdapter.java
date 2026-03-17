package br.com.xpinc.stock.services.survey.presentation.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.services.databinding.SurveyCheckItemBinding;
import br.com.xpinc.stock.services.survey.domain.model.Answer;
import br.com.xpinc.stock.services.survey.presentation.view.adapter.MultipleAnswerAdapter;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.toggles.SomaCheckBox;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001eB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R7\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198W@WX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\f\u0010\u001c\"\u0004\b\u0015\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/MultipleAnswerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/MultipleAnswerAdapter$AnswersViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/MultipleAnswerAdapter$AnswersViewHolder;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/MultipleAnswerAdapter$AnswersViewHolder;I)V", "getItemCount", "()I", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;", "ColorUtilsCompanion", "", "Ljava/util/Set;", "()Ljava/util/Set;", "", "FlutterError", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "(Ljava/util/List;)V", "AnswersViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultipleAnswerAdapter extends RecyclerView.Adapter<AnswersViewHolder> implements DiffUtilDelegate<Answer> {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MultipleAnswerAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ReadWriteProperty IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AnswerClickListener ColorUtilsCompanion;
    private final Set<Answer> IsEnabledMessageCompanion;

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        int i4 = ToggleMessage + 119;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 33;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((AnswersViewHolder) viewHolder, i);
        if (i4 == 0) {
            int i5 = 24 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 51;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        AnswersViewHolder answersViewHolderColorUtils = ColorUtils(viewGroup);
        int i5 = Messages_gKt + 39;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return answersViewHolderColorUtils;
        }
        throw null;
    }

    public MultipleAnswerAdapter(AnswerClickListener answerClickListener) {
        Intrinsics.checkNotNullParameter(answerClickListener, "");
        this.ColorUtilsCompanion = answerClickListener;
        this.IsEnabledMessageCompanion = new LinkedHashSet();
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.IsEnabledMessage = new ObservableProperty<List<? extends Answer>>(listEmptyList) { // from class: br.com.xpinc.stock.services.survey.presentation.view.adapter.MultipleAnswerAdapter$special$$inlined$observable$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends Answer> p1, List<? extends Answer> p2) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    MultipleAnswerAdapter multipleAnswerAdapter = this;
                    MultipleAnswerAdapter multipleAnswerAdapter2 = multipleAnswerAdapter;
                    multipleAnswerAdapter.FlutterError(multipleAnswerAdapter2, p1, p2, new Function2<Answer, Answer, Boolean>() { // from class: br.com.xpinc.stock.services.survey.presentation.view.adapter.MultipleAnswerAdapter$items$2$1
                        private static int ColorUtilsCompanion = 0;
                        private static int FlutterError = 1;
                        private static int IsEnabledMessage = 0;
                        private static int IsEnabledMessageCompanion = 1;

                        private static Boolean ColorUtils(Answer answer, Answer answer2) {
                            int i3 = 2 % 2;
                            int i4 = IsEnabledMessage + 25;
                            FlutterError = i4 % 128;
                            int i5 = i4 % 2;
                            Intrinsics.checkNotNullParameter(answer, "");
                            Intrinsics.checkNotNullParameter(answer2, "");
                            Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(answer.getId(), answer2.getId()));
                            int i6 = IsEnabledMessage + 71;
                            FlutterError = i6 % 128;
                            int i7 = i6 % 2;
                            return boolValueOf;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Boolean invoke(Answer answer, Answer answer2) {
                            int i3 = 2 % 2;
                            int i4 = FlutterError + 7;
                            IsEnabledMessage = i4 % 128;
                            Answer answer3 = answer;
                            Answer answer4 = answer2;
                            if (i4 % 2 != 0) {
                                ColorUtils(answer3, answer4);
                                throw null;
                            }
                            Boolean boolColorUtils = ColorUtils(answer3, answer4);
                            int i5 = IsEnabledMessage + 105;
                            FlutterError = i5 % 128;
                            int i6 = i5 % 2;
                            return boolColorUtils;
                        }

                        static {
                            int i3 = IsEnabledMessageCompanion + 101;
                            ColorUtilsCompanion = i3 % 128;
                            int i4 = i3 % 2;
                        }
                    });
                    return;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                MultipleAnswerAdapter multipleAnswerAdapter3 = this;
                MultipleAnswerAdapter multipleAnswerAdapter4 = multipleAnswerAdapter3;
                multipleAnswerAdapter3.FlutterError(multipleAnswerAdapter4, p1, p2, new Function2<Answer, Answer, Boolean>() { // from class: br.com.xpinc.stock.services.survey.presentation.view.adapter.MultipleAnswerAdapter$items$2$1
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    private static Boolean ColorUtils(Answer answer, Answer answer2) {
                        int i3 = 2 % 2;
                        int i4 = IsEnabledMessage + 25;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                        Intrinsics.checkNotNullParameter(answer, "");
                        Intrinsics.checkNotNullParameter(answer2, "");
                        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(answer.getId(), answer2.getId()));
                        int i6 = IsEnabledMessage + 71;
                        FlutterError = i6 % 128;
                        int i7 = i6 % 2;
                        return boolValueOf;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(Answer answer, Answer answer2) {
                        int i3 = 2 % 2;
                        int i4 = FlutterError + 7;
                        IsEnabledMessage = i4 % 128;
                        Answer answer3 = answer;
                        Answer answer4 = answer2;
                        if (i4 % 2 != 0) {
                            ColorUtils(answer3, answer4);
                            throw null;
                        }
                        Boolean boolColorUtils = ColorUtils(answer3, answer4);
                        int i5 = IsEnabledMessage + 105;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        return boolColorUtils;
                    }

                    static {
                        int i3 = IsEnabledMessageCompanion + 101;
                        ColorUtilsCompanion = i3 % 128;
                        int i4 = i3 % 2;
                    }
                });
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
    }

    private AnswersViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        SurveyCheckItemBinding surveyCheckItemBindingIsEnabledMessageCompanion = SurveyCheckItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(surveyCheckItemBindingIsEnabledMessageCompanion, "");
        AnswersViewHolder answersViewHolder = new AnswersViewHolder(this, surveyCheckItemBindingIsEnabledMessageCompanion, this.ColorUtilsCompanion);
        int i2 = Messages_gKt + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return answersViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessageCompanion(AnswersViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessageCompanion.contains(ColorUtils().get(p1))) {
            int i2 = ToggleMessage + 29;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                p0.FlutterError();
                int i3 = 76 / 0;
            } else {
                p0.FlutterError();
            }
        } else {
            p0.IsEnabledMessageCompanion();
            int i4 = ToggleMessage + 31;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        p0.IsEnabledMessage(ColorUtils().get(p1));
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/MultipleAnswerAdapter$AnswersViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/services/databinding/SurveyCheckItemBinding;", "p0", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;", "p1", "<init>", "(Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/MultipleAnswerAdapter;Lbr/com/xpinc/stock/services/databinding/SurveyCheckItemBinding;Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;)V", "Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/services/survey/domain/model/Answer;)V", "FlutterError", "()V", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/stock/services/databinding/SurveyCheckItemBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class AnswersViewHolder extends RecyclerView.ViewHolder {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final SurveyCheckItemBinding ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final AnswerClickListener FlutterError;
        final /* synthetic */ MultipleAnswerAdapter FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnswersViewHolder(MultipleAnswerAdapter multipleAnswerAdapter, SurveyCheckItemBinding surveyCheckItemBinding, AnswerClickListener answerClickListener) {
            super(surveyCheckItemBinding.IsEnabledMessageCompanion());
            Intrinsics.checkNotNullParameter(surveyCheckItemBinding, "");
            Intrinsics.checkNotNullParameter(answerClickListener, "");
            this.FlutterError = multipleAnswerAdapter;
            this.ColorUtils = surveyCheckItemBinding;
            this.FlutterError = answerClickListener;
        }

        private static final void FlutterError(MultipleAnswerAdapter multipleAnswerAdapter, Answer answer, AnswersViewHolder answersViewHolder) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(multipleAnswerAdapter, "");
            Intrinsics.checkNotNullParameter(answer, "");
            Intrinsics.checkNotNullParameter(answersViewHolder, "");
            if (multipleAnswerAdapter.IsEnabledMessage().contains(answer)) {
                int i2 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                multipleAnswerAdapter.IsEnabledMessage().remove(answer);
                int i4 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            } else {
                multipleAnswerAdapter.IsEnabledMessage().add(answer);
            }
            multipleAnswerAdapter.notifyItemChanged(answersViewHolder.getAdapterPosition());
            answersViewHolder.FlutterError.IsEnabledMessageCompanion(multipleAnswerAdapter.IsEnabledMessage());
        }

        public final void IsEnabledMessage(final Answer p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaCheckBox somaCheckBox = this.ColorUtils.IsEnabledMessage;
            final MultipleAnswerAdapter multipleAnswerAdapter = this.FlutterError;
            somaCheckBox.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.survey.presentation.view.adapter.MultipleAnswerAdapter$AnswersViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 91;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 == 0) {
                        MultipleAnswerAdapter.AnswersViewHolder.ColorUtilsCompanion(multipleAnswerAdapter, p0, this, view);
                        throw null;
                    }
                    MultipleAnswerAdapter.AnswersViewHolder.ColorUtilsCompanion(multipleAnswerAdapter, p0, this, view);
                    int i4 = ColorUtils + 81;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        throw null;
                    }
                }
            });
            this.ColorUtils.IsEnabledMessage.setText(p0.getTitle());
            if (p0.getText() == null) {
                this.ColorUtils.ColorUtils.setVisibility(8);
                int i2 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return;
            }
            this.ColorUtils.ColorUtils.setText(p0.getText());
            int i4 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 39 / 0;
            }
        }

        public final void FlutterError() {
            SomaCheckBox somaCheckBox;
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                somaCheckBox = this.ColorUtils.IsEnabledMessage;
                z = false;
            } else {
                somaCheckBox = this.ColorUtils.IsEnabledMessage;
                z = true;
            }
            somaCheckBox.setChecked(z);
            int i3 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }

        public final void IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtils.IsEnabledMessage.setChecked(false);
            int i4 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static /* synthetic */ void FlutterError(MultipleAnswerAdapter multipleAnswerAdapter, Answer answer, AnswersViewHolder answersViewHolder, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                FlutterError(multipleAnswerAdapter, answer, answersViewHolder);
                Callback.onClick_exit();
                int i4 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void ColorUtilsCompanion(MultipleAnswerAdapter multipleAnswerAdapter, Answer answer, AnswersViewHolder answersViewHolder, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(multipleAnswerAdapter, answer, answersViewHolder, view);
            if (i3 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int size = ColorUtils().size();
        int i4 = ToggleMessage + 105;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    static {
        int i = ToggleMessageCompanion + 81;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private List<Answer> ColorUtils() {
        ReadWriteProperty readWriteProperty;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            readWriteProperty = this.IsEnabledMessage;
            kProperty = ColorUtils[1];
        } else {
            readWriteProperty = this.IsEnabledMessage;
            kProperty = ColorUtils[0];
        }
        return (List) readWriteProperty.getValue(this, kProperty);
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends Answer> list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage.setValue(this, ColorUtils[0], list);
        int i4 = Messages_gKt + 93;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final Set<Answer> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Set<Answer> set = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
        return set;
    }
}
