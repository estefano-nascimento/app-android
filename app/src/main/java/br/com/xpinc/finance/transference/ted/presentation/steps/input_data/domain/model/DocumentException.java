package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DocumentException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V", "Length", "Invalid", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DocumentException$Invalid;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DocumentException$Length;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DocumentException extends Exception {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DocumentException$Length;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DocumentException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Length extends DocumentException {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Length INSTANCE = new Length();

        private Length() {
            super(null);
        }

        static {
            int i = FlutterError + 9;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private DocumentException() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DocumentException$Invalid;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DocumentException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Invalid extends DocumentException {
        private static int FlutterError = 0;
        public static final Invalid INSTANCE = new Invalid();
        private static int IsEnabledMessageCompanion = 1;

        private Invalid() {
            super(null);
        }

        static {
            int i = FlutterError + 23;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ DocumentException(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
