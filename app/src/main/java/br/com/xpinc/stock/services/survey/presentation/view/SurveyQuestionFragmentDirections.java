package br.com.xpinc.stock.services.survey.presentation.view;

import androidx.view.ActionOnlyNavDirections;
import androidx.view.NavDirections;
import br.com.xpinc.stock.services.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyQuestionFragmentDirections;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyQuestionFragmentDirections {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyQuestionFragmentDirections$Companion;", "", "<init>", "()V", "Landroidx/navigation/NavDirections;", "FlutterError", "()Landroidx/navigation/NavDirections;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static NavDirections FlutterError() {
            int i = 2 % 2;
            ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.IsEnabledMessage);
            int i2 = ColorUtilsCompanion + 75;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 46 / 0;
            }
            return actionOnlyNavDirections;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private SurveyQuestionFragmentDirections() {
    }

    static {
        int i = ColorUtils + 109;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
