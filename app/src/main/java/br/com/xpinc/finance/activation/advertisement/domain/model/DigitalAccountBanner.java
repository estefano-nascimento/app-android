package br.com.xpinc.finance.activation.advertisement.domain.model;

import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;", "", "Offer", "Feedback", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Offer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DigitalAccountBanner {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Offer;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;", "Activation", "AwaitingList", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Offer$Activation;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Offer$AwaitingList;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Offer extends DigitalAccountBanner {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Offer$Activation;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Offer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Activation implements Offer {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;
            public static final Activation INSTANCE = new Activation();

            private Activation() {
            }

            static {
                int i = ColorUtilsCompanion + 41;
                FlutterError = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Offer$AwaitingList;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Offer;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class AwaitingList implements Offer {
            public static final AwaitingList INSTANCE = new AwaitingList();
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private AwaitingList() {
            }

            static {
                int i = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;", "AlreadyInAwaitingList", "Gone", "AlreadyActive", AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY, "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback$AlreadyActive;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback$AlreadyInAwaitingList;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback$Gone;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback$Pending;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Feedback extends DigitalAccountBanner {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback$AlreadyInAwaitingList;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class AlreadyInAwaitingList implements Feedback {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;
            public static final AlreadyInAwaitingList INSTANCE = new AlreadyInAwaitingList();

            private AlreadyInAwaitingList() {
            }

            static {
                int i = ColorUtilsCompanion + 25;
                FlutterError = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback$Gone;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Gone implements Feedback {
            private static int FlutterError = 0;
            public static final Gone INSTANCE = new Gone();
            private static int IsEnabledMessage = 1;

            private Gone() {
            }

            static {
                int i = IsEnabledMessage + 95;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback$AlreadyActive;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class AlreadyActive implements Feedback {
            private static int FlutterError = 1;
            public static final AlreadyActive INSTANCE = new AlreadyActive();
            private static int IsEnabledMessageCompanion;

            private AlreadyActive() {
            }

            static {
                int i = FlutterError + 39;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback$Pending;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner$Feedback;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Pending implements Feedback {
            public static final Pending INSTANCE = new Pending();
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private Pending() {
            }

            static {
                int i = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }
        }
    }
}
