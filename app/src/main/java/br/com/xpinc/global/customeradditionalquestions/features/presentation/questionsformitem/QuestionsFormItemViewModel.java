package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem;

import androidx.view.MutableLiveData;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.ActionAnalytics;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics;
import br.com.xpinc.global.customeradditionalquestions.features.domain.QuestionsInteractor;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.HierarchyState;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Question;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0016\u001a\u00020\t2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0016\u001a\u00020\t2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0016\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\r\u001a\u00020\t2\u0018\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\r\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00198\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0 8\u0007¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\n\u0010\"R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00190 8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\r\u0010\"R \u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b\u001e\u0010&"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemAnalytics;", "p0", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "p1", "<init>", "(Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemAnalytics;Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;)V", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;)V", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;)V", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;", "", "Lkotlin/Pair;", "", "p2", "p3", "ColorUtilsCompanion", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/util/List;)V", "", "ColorUtils", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemAnalytics;", "WakelockPlusApi", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "FlutterError", "Z", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Messages_gKt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsFormItemViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<List<Question>> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final QuestionsFormItemAnalytics ColorUtils;
    public boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SingleLiveEvent<Integer> Messages_gKt;
    private final MutableLiveData<Boolean> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final QuestionsInteractor ColorUtilsCompanion;

    @Inject
    public QuestionsFormItemViewModel(QuestionsFormItemAnalytics questionsFormItemAnalytics, QuestionsInteractor questionsInteractor) {
        Intrinsics.checkNotNullParameter(questionsFormItemAnalytics, "");
        Intrinsics.checkNotNullParameter(questionsInteractor, "");
        this.ColorUtils = questionsFormItemAnalytics;
        this.ColorUtilsCompanion = questionsInteractor;
        this.IsEnabledMessage = new MutableLiveData<>();
        this.IsEnabledMessageCompanion = new MutableLiveData<>();
        this.Messages_gKt = new SingleLiveEvent<>();
    }

    public final void IsEnabledMessageCompanion(ViewAnalytics p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessageCompanion(p0);
        int i4 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessage(ActionAnalytics p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessage(p0);
        int i4 = Messages_gKt + 99;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(List<Question> p0, List<Pair<String, String>> p1, String p2, String p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        HierarchyState hierarchyStateFlutterError = this.ColorUtilsCompanion.FlutterError(this.FlutterError, p0, p1, p2, p3);
        if (hierarchyStateFlutterError != HierarchyState.Full) {
            if (hierarchyStateFlutterError == HierarchyState.Normal) {
                int i2 = WakelockPlusApiCompanion + 43;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                this.FlutterError = false;
                this.Messages_gKt.setValue(Integer.valueOf(this.ColorUtilsCompanion.FlutterError(p0)));
                return;
            }
            return;
        }
        this.FlutterError = true;
        this.IsEnabledMessage.setValue(this.ColorUtilsCompanion.ColorUtils(p0));
        int i4 = WakelockPlusApiCompanion + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(List<Question> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.WakelockPlusApiCompanion(p0);
            throw null;
        }
        List<Question> listWakelockPlusApiCompanion = this.ColorUtilsCompanion.WakelockPlusApiCompanion(p0);
        if (listWakelockPlusApiCompanion != null) {
            int i3 = Messages_gKt + 79;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (listWakelockPlusApiCompanion.size() > 1) {
                this.FlutterError = true;
            }
            this.IsEnabledMessage.setValue(listWakelockPlusApiCompanion);
        }
        int i5 = Messages_gKt + 117;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void ColorUtils(List<Boolean> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.setValue(this.ColorUtilsCompanion.ColorUtilsCompanion(p0));
        int i4 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessage(List<Pair<String, String>> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.IsEnabledMessage(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(p0);
        int i3 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final SingleLiveEvent<Integer> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<Integer> singleLiveEvent = this.Messages_gKt;
        int i5 = i3 + 61;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public final MutableLiveData<List<Question>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        MutableLiveData<List<Question>> mutableLiveData = this.IsEnabledMessage;
        int i5 = i3 + 47;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 55;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.IsEnabledMessageCompanion;
        int i5 = i2 + 43;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 105;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
