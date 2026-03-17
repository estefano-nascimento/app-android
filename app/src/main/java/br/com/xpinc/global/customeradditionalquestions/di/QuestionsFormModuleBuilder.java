package br.com.xpinc.global.customeradditionalquestions.di;

import androidx.view.ViewModel;
import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormAnalytics;
import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormAnalyticsImpl;
import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/di/QuestionsFormModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormAnalyticsImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormAnalytics;", "FlutterError", "(Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormAnalyticsImpl;)Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class QuestionsFormModuleBuilder {
    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(QuestionsFormViewModel p0);

    @Binds
    public abstract QuestionsFormAnalytics FlutterError(QuestionsFormAnalyticsImpl p0);
}
