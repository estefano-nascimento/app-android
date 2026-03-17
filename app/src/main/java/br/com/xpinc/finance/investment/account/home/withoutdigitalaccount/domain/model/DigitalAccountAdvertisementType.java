package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "", "Banner", "Shortcut", CoreConstants.Wrapper.Name.NONE, "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType$Banner;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType$None;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType$Shortcut;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DigitalAccountAdvertisementType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType$Banner;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Banner implements DigitalAccountAdvertisementType {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Banner INSTANCE = new Banner();

        private Banner() {
        }

        static {
            int i = ColorUtilsCompanion + 5;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType$Shortcut;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Shortcut implements DigitalAccountAdvertisementType {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Shortcut INSTANCE = new Shortcut();

        private Shortcut() {
        }

        static {
            int i = ColorUtils + 45;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType$None;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class None implements DigitalAccountAdvertisementType {
        public static final None INSTANCE = new None();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private None() {
        }

        static {
            int i = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
