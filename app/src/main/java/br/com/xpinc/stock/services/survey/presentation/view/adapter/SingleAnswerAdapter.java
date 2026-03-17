package br.com.xpinc.stock.services.survey.presentation.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.services.databinding.SurveyRadioItemBinding;
import br.com.xpinc.stock.services.survey.domain.model.Answer;
import br.com.xpinc.stock.services.survey.presentation.view.adapter.SingleAnswerAdapter;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001dB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\f\u001a\u00020\n8\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0013\u0010\u0017R\"\u0010\u0018\u001a\u00020\n8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0018\u0010\u0017R7\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198W@WX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\f\u0010\u001b\"\u0004\b\u0013\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/SingleAnswerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/SingleAnswerAdapter$AnswersViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/SingleAnswerAdapter$AnswersViewHolder;", "", "ColorUtils", "(Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/SingleAnswerAdapter$AnswersViewHolder;I)V", "getItemCount", "()I", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;", "I", "FlutterError", "(I)V", "IsEnabledMessage", "", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "(Ljava/util/List;)V", "AnswersViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SingleAnswerAdapter extends RecyclerView.Adapter<AnswersViewHolder> implements DiffUtilDelegate<Answer> {
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SingleAnswerAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AnswerClickListener ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ReadWriteProperty ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = (~((~i4) | i5)) | (~(i5 | i6));
        int i8 = (~i5) | (~i6);
        int i9 = i7 | (~(i8 | i4));
        int i10 = (~i8) | i4;
        int i11 = ~(i6 | i4);
        int i12 = i4 + i5 + i2 + ((-417414852) * i3) + (1247522396 * i);
        int i13 = i12 * i12;
        int i14 = (i4 * (-1219797419)) + 1526988800 + ((-1219797419) * i5) + (825712212 * i9) + ((-1651424424) * i10) + ((-825712212) * i11) + ((-2045509632) * i2) + ((-2135949312) * i3) + ((-953155584) * i) + ((-430374912) * i13);
        int i15 = ((i4 * 184508743) - 476012450) + (i5 * 184508743) + (i9 * (-996)) + (i10 * 1992) + (i11 * 996) + (i2 * 184509739) + (i3 * (-953474796)) + (i * (-288057996)) + (i13 * (-839712768));
        return i14 + ((i15 * i15) * 1709113344) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SingleAnswerAdapter singleAnswerAdapter = (SingleAnswerAdapter) objArr[0];
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AnswersViewHolder answersViewHolderIsEnabledMessageCompanion = singleAnswerAdapter.IsEnabledMessageCompanion(viewGroup);
        int i4 = WakelockPlusApi + 53;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return answersViewHolderIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 19;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((AnswersViewHolder) viewHolder, i);
        int i5 = WakelockPlusApiCompanion + 47;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    public SingleAnswerAdapter(AnswerClickListener answerClickListener) {
        Intrinsics.checkNotNullParameter(answerClickListener, "");
        this.ColorUtils = answerClickListener;
        this.IsEnabledMessageCompanion = -1;
        this.IsEnabledMessage = -1;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.ColorUtilsCompanion = new ObservableProperty<List<? extends Answer>>(listEmptyList) { // from class: br.com.xpinc.stock.services.survey.presentation.view.adapter.SingleAnswerAdapter$special$$inlined$observable$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends Answer> p1, List<? extends Answer> p2) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 77;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                SingleAnswerAdapter singleAnswerAdapter = this;
                SingleAnswerAdapter singleAnswerAdapter2 = singleAnswerAdapter;
                singleAnswerAdapter.FlutterError(singleAnswerAdapter2, p1, p2, new Function2<Answer, Answer, Boolean>() { // from class: br.com.xpinc.stock.services.survey.presentation.view.adapter.SingleAnswerAdapter$items$2$1
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    private static Boolean IsEnabledMessageCompanion(Answer answer, Answer answer2) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 101;
                        IsEnabledMessage = i5 % 128;
                        if (i5 % 2 == 0) {
                            Intrinsics.checkNotNullParameter(answer, "");
                            Intrinsics.checkNotNullParameter(answer2, "");
                            return Boolean.valueOf(Intrinsics.areEqual(answer.getId(), answer2.getId()));
                        }
                        Intrinsics.checkNotNullParameter(answer, "");
                        Intrinsics.checkNotNullParameter(answer2, "");
                        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(answer.getId(), answer2.getId()));
                        int i6 = 35 / 0;
                        return boolValueOf;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(Answer answer, Answer answer2) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessageCompanion + 41;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(answer, answer2);
                        int i7 = IsEnabledMessage + 115;
                        IsEnabledMessageCompanion = i7 % 128;
                        if (i7 % 2 != 0) {
                            return boolIsEnabledMessageCompanion;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }

                    static {
                        int i4 = ColorUtilsCompanion + 71;
                        FlutterError = i4 % 128;
                        if (i4 % 2 == 0) {
                            throw null;
                        }
                    }
                });
                int i4 = IsEnabledMessage + 55;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        };
    }

    private AnswersViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        SurveyRadioItemBinding surveyRadioItemBindingIsEnabledMessageCompanion = SurveyRadioItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(surveyRadioItemBindingIsEnabledMessageCompanion, "");
        AnswersViewHolder answersViewHolder = new AnswersViewHolder(this, surveyRadioItemBindingIsEnabledMessageCompanion, this.ColorUtils);
        int i2 = WakelockPlusApiCompanion + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return answersViewHolder;
    }

    private void ColorUtils(AnswersViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == this.IsEnabledMessageCompanion) {
            p0.FlutterError();
        } else {
            p0.ColorUtils();
            int i3 = WakelockPlusApiCompanion + 83;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        }
        p0.ColorUtils(IsEnabledMessageCompanion().get(p1));
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/SingleAnswerAdapter$AnswersViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/services/databinding/SurveyRadioItemBinding;", "p0", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;", "p1", "<init>", "(Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/SingleAnswerAdapter;Lbr/com/xpinc/stock/services/databinding/SurveyRadioItemBinding;Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;)V", "Lbr/com/xpinc/stock/services/survey/domain/model/Answer;", "", "ColorUtils", "(Lbr/com/xpinc/stock/services/survey/domain/model/Answer;)V", "FlutterError", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/services/databinding/SurveyRadioItemBinding;", "ColorUtilsCompanion", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/survey/presentation/view/adapter/AnswerClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class AnswersViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        final /* synthetic */ SingleAnswerAdapter ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final AnswerClickListener FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final SurveyRadioItemBinding ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnswersViewHolder(SingleAnswerAdapter singleAnswerAdapter, SurveyRadioItemBinding surveyRadioItemBinding, AnswerClickListener answerClickListener) {
            super(surveyRadioItemBinding.IsEnabledMessageCompanion());
            Intrinsics.checkNotNullParameter(surveyRadioItemBinding, "");
            Intrinsics.checkNotNullParameter(answerClickListener, "");
            this.ColorUtilsCompanion = singleAnswerAdapter;
            this.ColorUtilsCompanion = surveyRadioItemBinding;
            this.FlutterError = answerClickListener;
        }

        private static final void ColorUtilsCompanion(SingleAnswerAdapter singleAnswerAdapter, AnswersViewHolder answersViewHolder, Answer answer) {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(singleAnswerAdapter, "");
                Intrinsics.checkNotNullParameter(answersViewHolder, "");
                Intrinsics.checkNotNullParameter(answer, "");
                singleAnswerAdapter.ColorUtilsCompanion(answersViewHolder.getAdapterPosition());
                singleAnswerAdapter.ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(singleAnswerAdapter, "");
            Intrinsics.checkNotNullParameter(answersViewHolder, "");
            Intrinsics.checkNotNullParameter(answer, "");
            singleAnswerAdapter.ColorUtilsCompanion(answersViewHolder.getAdapterPosition());
            if (singleAnswerAdapter.ColorUtilsCompanion() != -1) {
                singleAnswerAdapter.notifyItemChanged(singleAnswerAdapter.ColorUtilsCompanion());
                int i3 = FlutterError + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
            singleAnswerAdapter.IsEnabledMessage(singleAnswerAdapter.FlutterError());
            singleAnswerAdapter.notifyItemChanged(singleAnswerAdapter.FlutterError());
            answersViewHolder.FlutterError.IsEnabledMessageCompanion(SetsKt.setOf(answer));
        }

        public final void ColorUtils(final Answer p0) {
            SomaTextView somaTextView;
            int i;
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SomaRadioButton somaRadioButton = this.ColorUtilsCompanion.ColorUtilsCompanion;
            final SingleAnswerAdapter singleAnswerAdapter = this.ColorUtilsCompanion;
            somaRadioButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.survey.presentation.view.adapter.SingleAnswerAdapter$AnswersViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 73;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        SingleAnswerAdapter.AnswersViewHolder.IsEnabledMessageCompanion(singleAnswerAdapter, this, p0, view);
                        int i5 = 96 / 0;
                    } else {
                        SingleAnswerAdapter.AnswersViewHolder.IsEnabledMessageCompanion(singleAnswerAdapter, this, p0, view);
                    }
                    int i6 = ColorUtilsCompanion + 123;
                    FlutterError = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 95 / 0;
                    }
                }
            });
            this.ColorUtilsCompanion.ColorUtilsCompanion.setText(p0.getTitle());
            if (p0.getText() != null) {
                this.ColorUtilsCompanion.IsEnabledMessage.setText(p0.getText());
                int i3 = FlutterError + 1;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            int i5 = ColorUtils + 105;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                somaTextView = this.ColorUtilsCompanion.IsEnabledMessage;
                i = 83;
            } else {
                somaTextView = this.ColorUtilsCompanion.IsEnabledMessage;
                i = 8;
            }
            somaTextView.setVisibility(i);
        }

        public final void FlutterError() {
            SomaRadioButton somaRadioButton;
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtils + 15;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                somaRadioButton = this.ColorUtilsCompanion.ColorUtilsCompanion;
                z = false;
            } else {
                somaRadioButton = this.ColorUtilsCompanion.ColorUtilsCompanion;
                z = true;
            }
            somaRadioButton.setChecked(z);
        }

        public final void ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtilsCompanion.ColorUtilsCompanion.setChecked(false);
            int i4 = FlutterError + 29;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        private static /* synthetic */ void FlutterError(SingleAnswerAdapter singleAnswerAdapter, AnswersViewHolder answersViewHolder, Answer answer, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    ColorUtilsCompanion(singleAnswerAdapter, answersViewHolder, answer);
                    Callback.onClick_exit();
                    int i4 = 93 / 0;
                } else {
                    ColorUtilsCompanion(singleAnswerAdapter, answersViewHolder, answer);
                    Callback.onClick_exit();
                }
                int i5 = FlutterError + 35;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 13 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(SingleAnswerAdapter singleAnswerAdapter, AnswersViewHolder answersViewHolder, Answer answer, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(singleAnswerAdapter, answersViewHolder, answer, view);
            int i4 = ColorUtils + 23;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SingleAnswerAdapter singleAnswerAdapter = (SingleAnswerAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int size = singleAnswerAdapter.IsEnabledMessageCompanion().size();
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 67;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return Integer.valueOf(size);
    }

    static {
        int i = Messages_gKt + 17;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private List<Answer> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        List<Answer> list = (List) this.ColorUtilsCompanion.getValue(this, FlutterError[0]);
        int i4 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
        return list;
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends Answer> list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion.setValue(this, FlutterError[0], list);
        int i4 = WakelockPlusApiCompanion + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
    }

    public final void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion = i;
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi;
        int i4 = i3 + 65;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.IsEnabledMessage = i;
        int i6 = i3 + 57;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (RecyclerView.ViewHolder) FlutterError(PigeonApiWebResourceError.ColorUtils(), new Object[]{this, viewGroup, Integer.valueOf(i)}, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), 1889566952, -1889566952, PigeonApiWebResourceError.ColorUtils());
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 109;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.IsEnabledMessageCompanion;
        int i5 = i2 + 37;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 78 / 0;
        }
        return i4;
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((Integer) FlutterError(PigeonApiWebResourceError.ColorUtils(), new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -1340049376, 1340049377, PigeonApiWebResourceError.ColorUtils())).intValue();
    }
}
