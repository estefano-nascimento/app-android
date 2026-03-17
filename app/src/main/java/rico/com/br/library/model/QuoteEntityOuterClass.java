package rico.com.br.library.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class QuoteEntityOuterClass {

    public interface QuoteEntityOrBuilder extends MessageLiteOrBuilder {
    }

    private QuoteEntityOuterClass() {
    }

    public static final class QuoteEntity extends GeneratedMessageLite<QuoteEntity, Builder> implements QuoteEntityOrBuilder {
        public static final int BESTBUYPRICEREAL_FIELD_NUMBER = 8;
        public static final int BESTBUYQTYREAL_FIELD_NUMBER = 7;
        public static final int BESTSELLPRICEREAL_FIELD_NUMBER = 10;
        public static final int BESTSELLQTYREAL_FIELD_NUMBER = 9;
        public static final int CLOSINGREAL_FIELD_NUMBER = 24;
        private static final QuoteEntity DEFAULT_INSTANCE;
        public static final int DESCRIPTIONREAL_FIELD_NUMBER = 25;
        public static final int FINANCIALVOLUMEREAL_FIELD_NUMBER = 12;
        public static final int HIGHREAL_FIELD_NUMBER = 22;
        public static final int LASTPRICEREAL_FIELD_NUMBER = 2;
        public static final int LASTQTYREAL_FIELD_NUMBER = 3;
        public static final int LOWREAL_FIELD_NUMBER = 20;
        public static final int NETCHANGEREAL_FIELD_NUMBER = 4;
        public static final int NUMBEROFTRADESREAL_FIELD_NUMBER = 13;
        public static final int OPENINGREAL_FIELD_NUMBER = 19;
        public static final int OPTIONMATURITYDATEREAL_FIELD_NUMBER = 27;
        public static final int OPTIONMATURITYDATEUNIXREAL_FIELD_NUMBER = 38;
        private static volatile Parser<QuoteEntity> PARSER = null;
        public static final int PREVIOUSCLOSINGREAL_FIELD_NUMBER = 18;
        public static final int STATUSREAL_FIELD_NUMBER = 14;
        public static final int STOCK_FIELD_NUMBER = 1;
        public static final int THEORETICALOPENINGPRICEREAL_FIELD_NUMBER = 15;
        public static final int THEORETICALOPENINGQTYREAL_FIELD_NUMBER = 16;
        public static final int TICKDIRECTIONREAL_FIELD_NUMBER = 5;
        public static final int TRADEDATEREAL_FIELD_NUMBER = 17;
        public static final int TRADEDATETIMEUNIXREAL_FIELD_NUMBER = 32;
        public static final int TRADESESOPENTIMEUNIXREAL_FIELD_NUMBER = 39;
        public static final int TRADETIMEREAL_FIELD_NUMBER = 6;
        public static final int TRADETIMEUNIXREAL_FIELD_NUMBER = 36;
        public static final int TRADSESOPENTIMEREAL_FIELD_NUMBER = 31;
        public static final int TRADSESOPENTIMEUNIXREAL_FIELD_NUMBER = 33;
        public static final int UPDATEDFIELDSREAL_FIELD_NUMBER = 28;
        public static final int VWAPREAL_FIELD_NUMBER = 21;
        private Object bestBuyPrice_;
        private Object bestBuyQty_;
        private Object bestSellPrice_;
        private Object bestSellQty_;
        private Object closing_;
        private Object description_;
        private Object financialVolume_;
        private Object high_;
        private Object lastPrice_;
        private Object lastQty_;
        private Object low_;
        private Object netChange_;
        private Object numberOfTrades_;
        private Object opening_;
        private Object optionMaturityDateUnix_;
        private Object optionMaturityDate_;
        private Object previousClosing_;
        private Object status_;
        private Object theoreticalOpeningPrice_;
        private Object theoreticalOpeningQty_;
        private Object tickDirection_;
        private Object tradSesOpenTimeUnix_;
        private Object tradSesOpenTime_;
        private Object tradeDateTimeUnix_;
        private Object tradeDate_;
        private Object tradeSesOpenTimeUnix_;
        private Object tradeTimeUnix_;
        private Object tradeTime_;
        private Object updatedFields_;
        private Object vWAP_;
        private int lastPriceCase_ = 0;
        private int lastQtyCase_ = 0;
        private int netChangeCase_ = 0;
        private int tickDirectionCase_ = 0;
        private int tradeTimeCase_ = 0;
        private int bestBuyQtyCase_ = 0;
        private int bestBuyPriceCase_ = 0;
        private int bestSellQtyCase_ = 0;
        private int bestSellPriceCase_ = 0;
        private int financialVolumeCase_ = 0;
        private int numberOfTradesCase_ = 0;
        private int statusCase_ = 0;
        private int theoreticalOpeningPriceCase_ = 0;
        private int theoreticalOpeningQtyCase_ = 0;
        private int tradeDateCase_ = 0;
        private int previousClosingCase_ = 0;
        private int openingCase_ = 0;
        private int lowCase_ = 0;
        private int vWAPCase_ = 0;
        private int highCase_ = 0;
        private int closingCase_ = 0;
        private int descriptionCase_ = 0;
        private int optionMaturityDateCase_ = 0;
        private int updatedFieldsCase_ = 0;
        private int tradSesOpenTimeCase_ = 0;
        private int tradeDateTimeUnixCase_ = 0;
        private int tradSesOpenTimeUnixCase_ = 0;
        private int tradeTimeUnixCase_ = 0;
        private int optionMaturityDateUnixCase_ = 0;
        private int tradeSesOpenTimeUnixCase_ = 0;
        private String stock_ = "";

        private QuoteEntity() {
        }

        public enum LastPriceCase {
            LASTPRICEREAL(2),
            LASTPRICE_NOT_SET(0);

            private final int value;

            LastPriceCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static LastPriceCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static LastPriceCase forNumber(int i) {
                if (i == 0) {
                    return LASTPRICE_NOT_SET;
                }
                if (i != 2) {
                    return null;
                }
                return LASTPRICEREAL;
            }
        }

        public final LastPriceCase getLastPriceCase() {
            return LastPriceCase.forNumber(this.lastPriceCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum LastQtyCase {
            LASTQTYREAL(3),
            LASTQTY_NOT_SET(0);

            private final int value;

            LastQtyCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static LastQtyCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static LastQtyCase forNumber(int i) {
                if (i == 0) {
                    return LASTQTY_NOT_SET;
                }
                if (i != 3) {
                    return null;
                }
                return LASTQTYREAL;
            }
        }

        public final LastQtyCase getLastQtyCase() {
            return LastQtyCase.forNumber(this.lastQtyCase_);
        }

        public enum NetChangeCase {
            NETCHANGEREAL(4),
            NETCHANGE_NOT_SET(0);

            private final int value;

            NetChangeCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static NetChangeCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static NetChangeCase forNumber(int i) {
                if (i == 0) {
                    return NETCHANGE_NOT_SET;
                }
                if (i != 4) {
                    return null;
                }
                return NETCHANGEREAL;
            }
        }

        public final NetChangeCase getNetChangeCase() {
            return NetChangeCase.forNumber(this.netChangeCase_);
        }

        public enum TickDirectionCase {
            TICKDIRECTIONREAL(5),
            TICKDIRECTION_NOT_SET(0);

            private final int value;

            TickDirectionCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TickDirectionCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TickDirectionCase forNumber(int i) {
                if (i == 0) {
                    return TICKDIRECTION_NOT_SET;
                }
                if (i != 5) {
                    return null;
                }
                return TICKDIRECTIONREAL;
            }
        }

        public final TickDirectionCase getTickDirectionCase() {
            return TickDirectionCase.forNumber(this.tickDirectionCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum TradeTimeCase {
            TRADETIMEREAL(6),
            TRADETIME_NOT_SET(0);

            private final int value;

            TradeTimeCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TradeTimeCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TradeTimeCase forNumber(int i) {
                if (i == 0) {
                    return TRADETIME_NOT_SET;
                }
                if (i != 6) {
                    return null;
                }
                return TRADETIMEREAL;
            }
        }

        public final TradeTimeCase getTradeTimeCase() {
            return TradeTimeCase.forNumber(this.tradeTimeCase_);
        }

        public enum BestBuyQtyCase {
            BESTBUYQTYREAL(7),
            BESTBUYQTY_NOT_SET(0);

            private final int value;

            BestBuyQtyCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static BestBuyQtyCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static BestBuyQtyCase forNumber(int i) {
                if (i == 0) {
                    return BESTBUYQTY_NOT_SET;
                }
                if (i != 7) {
                    return null;
                }
                return BESTBUYQTYREAL;
            }
        }

        public final BestBuyQtyCase getBestBuyQtyCase() {
            return BestBuyQtyCase.forNumber(this.bestBuyQtyCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum BestBuyPriceCase {
            BESTBUYPRICEREAL(8),
            BESTBUYPRICE_NOT_SET(0);

            private final int value;

            BestBuyPriceCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static BestBuyPriceCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static BestBuyPriceCase forNumber(int i) {
                if (i == 0) {
                    return BESTBUYPRICE_NOT_SET;
                }
                if (i != 8) {
                    return null;
                }
                return BESTBUYPRICEREAL;
            }
        }

        public final BestBuyPriceCase getBestBuyPriceCase() {
            return BestBuyPriceCase.forNumber(this.bestBuyPriceCase_);
        }

        public enum BestSellQtyCase {
            BESTSELLQTYREAL(9),
            BESTSELLQTY_NOT_SET(0);

            private final int value;

            BestSellQtyCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static BestSellQtyCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static BestSellQtyCase forNumber(int i) {
                if (i == 0) {
                    return BESTSELLQTY_NOT_SET;
                }
                if (i != 9) {
                    return null;
                }
                return BESTSELLQTYREAL;
            }
        }

        public final BestSellQtyCase getBestSellQtyCase() {
            return BestSellQtyCase.forNumber(this.bestSellQtyCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum BestSellPriceCase {
            BESTSELLPRICEREAL(10),
            BESTSELLPRICE_NOT_SET(0);

            private final int value;

            BestSellPriceCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static BestSellPriceCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static BestSellPriceCase forNumber(int i) {
                if (i == 0) {
                    return BESTSELLPRICE_NOT_SET;
                }
                if (i != 10) {
                    return null;
                }
                return BESTSELLPRICEREAL;
            }
        }

        public final BestSellPriceCase getBestSellPriceCase() {
            return BestSellPriceCase.forNumber(this.bestSellPriceCase_);
        }

        public enum FinancialVolumeCase {
            FINANCIALVOLUMEREAL(12),
            FINANCIALVOLUME_NOT_SET(0);

            private final int value;

            FinancialVolumeCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static FinancialVolumeCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static FinancialVolumeCase forNumber(int i) {
                if (i == 0) {
                    return FINANCIALVOLUME_NOT_SET;
                }
                if (i != 12) {
                    return null;
                }
                return FINANCIALVOLUMEREAL;
            }
        }

        public final FinancialVolumeCase getFinancialVolumeCase() {
            return FinancialVolumeCase.forNumber(this.financialVolumeCase_);
        }

        public enum NumberOfTradesCase {
            NUMBEROFTRADESREAL(13),
            NUMBEROFTRADES_NOT_SET(0);

            private final int value;

            NumberOfTradesCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static NumberOfTradesCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static NumberOfTradesCase forNumber(int i) {
                if (i == 0) {
                    return NUMBEROFTRADES_NOT_SET;
                }
                if (i != 13) {
                    return null;
                }
                return NUMBEROFTRADESREAL;
            }
        }

        public final NumberOfTradesCase getNumberOfTradesCase() {
            return NumberOfTradesCase.forNumber(this.numberOfTradesCase_);
        }

        public enum StatusCase {
            STATUSREAL(14),
            STATUS_NOT_SET(0);

            private final int value;

            StatusCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static StatusCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static StatusCase forNumber(int i) {
                if (i == 0) {
                    return STATUS_NOT_SET;
                }
                if (i != 14) {
                    return null;
                }
                return STATUSREAL;
            }
        }

        public final StatusCase getStatusCase() {
            return StatusCase.forNumber(this.statusCase_);
        }

        public enum TheoreticalOpeningPriceCase {
            THEORETICALOPENINGPRICEREAL(15),
            THEORETICALOPENINGPRICE_NOT_SET(0);

            private final int value;

            TheoreticalOpeningPriceCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TheoreticalOpeningPriceCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TheoreticalOpeningPriceCase forNumber(int i) {
                if (i == 0) {
                    return THEORETICALOPENINGPRICE_NOT_SET;
                }
                if (i != 15) {
                    return null;
                }
                return THEORETICALOPENINGPRICEREAL;
            }
        }

        public final TheoreticalOpeningPriceCase getTheoreticalOpeningPriceCase() {
            return TheoreticalOpeningPriceCase.forNumber(this.theoreticalOpeningPriceCase_);
        }

        public enum TheoreticalOpeningQtyCase {
            THEORETICALOPENINGQTYREAL(16),
            THEORETICALOPENINGQTY_NOT_SET(0);

            private final int value;

            TheoreticalOpeningQtyCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TheoreticalOpeningQtyCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TheoreticalOpeningQtyCase forNumber(int i) {
                if (i == 0) {
                    return THEORETICALOPENINGQTY_NOT_SET;
                }
                if (i != 16) {
                    return null;
                }
                return THEORETICALOPENINGQTYREAL;
            }
        }

        public final TheoreticalOpeningQtyCase getTheoreticalOpeningQtyCase() {
            return TheoreticalOpeningQtyCase.forNumber(this.theoreticalOpeningQtyCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum TradeDateCase {
            TRADEDATEREAL(17),
            TRADEDATE_NOT_SET(0);

            private final int value;

            TradeDateCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TradeDateCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TradeDateCase forNumber(int i) {
                if (i == 0) {
                    return TRADEDATE_NOT_SET;
                }
                if (i != 17) {
                    return null;
                }
                return TRADEDATEREAL;
            }
        }

        public final TradeDateCase getTradeDateCase() {
            return TradeDateCase.forNumber(this.tradeDateCase_);
        }

        public enum PreviousClosingCase {
            PREVIOUSCLOSINGREAL(18),
            PREVIOUSCLOSING_NOT_SET(0);

            private final int value;

            PreviousClosingCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static PreviousClosingCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static PreviousClosingCase forNumber(int i) {
                if (i == 0) {
                    return PREVIOUSCLOSING_NOT_SET;
                }
                if (i != 18) {
                    return null;
                }
                return PREVIOUSCLOSINGREAL;
            }
        }

        public final PreviousClosingCase getPreviousClosingCase() {
            return PreviousClosingCase.forNumber(this.previousClosingCase_);
        }

        public enum OpeningCase {
            OPENINGREAL(19),
            OPENING_NOT_SET(0);

            private final int value;

            OpeningCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static OpeningCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static OpeningCase forNumber(int i) {
                if (i == 0) {
                    return OPENING_NOT_SET;
                }
                if (i != 19) {
                    return null;
                }
                return OPENINGREAL;
            }
        }

        public final OpeningCase getOpeningCase() {
            return OpeningCase.forNumber(this.openingCase_);
        }

        public enum LowCase {
            LOWREAL(20),
            LOW_NOT_SET(0);

            private final int value;

            LowCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static LowCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static LowCase forNumber(int i) {
                if (i == 0) {
                    return LOW_NOT_SET;
                }
                if (i != 20) {
                    return null;
                }
                return LOWREAL;
            }
        }

        public final LowCase getLowCase() {
            return LowCase.forNumber(this.lowCase_);
        }

        public enum VWAPCase {
            VWAPREAL(21),
            VWAP_NOT_SET(0);

            private final int value;

            VWAPCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static VWAPCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static VWAPCase forNumber(int i) {
                if (i == 0) {
                    return VWAP_NOT_SET;
                }
                if (i != 21) {
                    return null;
                }
                return VWAPREAL;
            }
        }

        public final VWAPCase getVWAPCase() {
            return VWAPCase.forNumber(this.vWAPCase_);
        }

        public enum HighCase {
            HIGHREAL(22),
            HIGH_NOT_SET(0);

            private final int value;

            HighCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static HighCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static HighCase forNumber(int i) {
                if (i == 0) {
                    return HIGH_NOT_SET;
                }
                if (i != 22) {
                    return null;
                }
                return HIGHREAL;
            }
        }

        public final HighCase getHighCase() {
            return HighCase.forNumber(this.highCase_);
        }

        public enum ClosingCase {
            CLOSINGREAL(24),
            CLOSING_NOT_SET(0);

            private final int value;

            ClosingCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static ClosingCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static ClosingCase forNumber(int i) {
                if (i == 0) {
                    return CLOSING_NOT_SET;
                }
                if (i != 24) {
                    return null;
                }
                return CLOSINGREAL;
            }
        }

        public final ClosingCase getClosingCase() {
            return ClosingCase.forNumber(this.closingCase_);
        }

        public enum DescriptionCase {
            DESCRIPTIONREAL(25),
            DESCRIPTION_NOT_SET(0);

            private final int value;

            DescriptionCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static DescriptionCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static DescriptionCase forNumber(int i) {
                if (i == 0) {
                    return DESCRIPTION_NOT_SET;
                }
                if (i != 25) {
                    return null;
                }
                return DESCRIPTIONREAL;
            }
        }

        public final DescriptionCase getDescriptionCase() {
            return DescriptionCase.forNumber(this.descriptionCase_);
        }

        public enum OptionMaturityDateCase {
            OPTIONMATURITYDATEREAL(27),
            OPTIONMATURITYDATE_NOT_SET(0);

            private final int value;

            OptionMaturityDateCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static OptionMaturityDateCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static OptionMaturityDateCase forNumber(int i) {
                if (i == 0) {
                    return OPTIONMATURITYDATE_NOT_SET;
                }
                if (i != 27) {
                    return null;
                }
                return OPTIONMATURITYDATEREAL;
            }
        }

        public final OptionMaturityDateCase getOptionMaturityDateCase() {
            return OptionMaturityDateCase.forNumber(this.optionMaturityDateCase_);
        }

        public enum UpdatedFieldsCase {
            UPDATEDFIELDSREAL(28),
            UPDATEDFIELDS_NOT_SET(0);

            private final int value;

            UpdatedFieldsCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static UpdatedFieldsCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static UpdatedFieldsCase forNumber(int i) {
                if (i == 0) {
                    return UPDATEDFIELDS_NOT_SET;
                }
                if (i != 28) {
                    return null;
                }
                return UPDATEDFIELDSREAL;
            }
        }

        public final UpdatedFieldsCase getUpdatedFieldsCase() {
            return UpdatedFieldsCase.forNumber(this.updatedFieldsCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum TradSesOpenTimeCase {
            TRADSESOPENTIMEREAL(31),
            TRADSESOPENTIME_NOT_SET(0);

            private final int value;

            TradSesOpenTimeCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TradSesOpenTimeCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TradSesOpenTimeCase forNumber(int i) {
                if (i == 0) {
                    return TRADSESOPENTIME_NOT_SET;
                }
                if (i != 31) {
                    return null;
                }
                return TRADSESOPENTIMEREAL;
            }
        }

        public final TradSesOpenTimeCase getTradSesOpenTimeCase() {
            return TradSesOpenTimeCase.forNumber(this.tradSesOpenTimeCase_);
        }

        public enum TradeDateTimeUnixCase {
            TRADEDATETIMEUNIXREAL(32),
            TRADEDATETIMEUNIX_NOT_SET(0);

            private final int value;

            TradeDateTimeUnixCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TradeDateTimeUnixCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TradeDateTimeUnixCase forNumber(int i) {
                if (i == 0) {
                    return TRADEDATETIMEUNIX_NOT_SET;
                }
                if (i != 32) {
                    return null;
                }
                return TRADEDATETIMEUNIXREAL;
            }
        }

        public final TradeDateTimeUnixCase getTradeDateTimeUnixCase() {
            return TradeDateTimeUnixCase.forNumber(this.tradeDateTimeUnixCase_);
        }

        public enum TradSesOpenTimeUnixCase {
            TRADSESOPENTIMEUNIXREAL(33),
            TRADSESOPENTIMEUNIX_NOT_SET(0);

            private final int value;

            TradSesOpenTimeUnixCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TradSesOpenTimeUnixCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TradSesOpenTimeUnixCase forNumber(int i) {
                if (i == 0) {
                    return TRADSESOPENTIMEUNIX_NOT_SET;
                }
                if (i != 33) {
                    return null;
                }
                return TRADSESOPENTIMEUNIXREAL;
            }
        }

        public final TradSesOpenTimeUnixCase getTradSesOpenTimeUnixCase() {
            return TradSesOpenTimeUnixCase.forNumber(this.tradSesOpenTimeUnixCase_);
        }

        public enum TradeTimeUnixCase {
            TRADETIMEUNIXREAL(36),
            TRADETIMEUNIX_NOT_SET(0);

            private final int value;

            TradeTimeUnixCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TradeTimeUnixCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TradeTimeUnixCase forNumber(int i) {
                if (i == 0) {
                    return TRADETIMEUNIX_NOT_SET;
                }
                if (i != 36) {
                    return null;
                }
                return TRADETIMEUNIXREAL;
            }
        }

        public final TradeTimeUnixCase getTradeTimeUnixCase() {
            return TradeTimeUnixCase.forNumber(this.tradeTimeUnixCase_);
        }

        public enum OptionMaturityDateUnixCase {
            OPTIONMATURITYDATEUNIXREAL(38),
            OPTIONMATURITYDATEUNIX_NOT_SET(0);

            private final int value;

            OptionMaturityDateUnixCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static OptionMaturityDateUnixCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static OptionMaturityDateUnixCase forNumber(int i) {
                if (i == 0) {
                    return OPTIONMATURITYDATEUNIX_NOT_SET;
                }
                if (i != 38) {
                    return null;
                }
                return OPTIONMATURITYDATEUNIXREAL;
            }
        }

        public final OptionMaturityDateUnixCase getOptionMaturityDateUnixCase() {
            return OptionMaturityDateUnixCase.forNumber(this.optionMaturityDateUnixCase_);
        }

        /* JADX INFO: loaded from: classes11.dex */
        public enum TradeSesOpenTimeUnixCase {
            TRADESESOPENTIMEUNIXREAL(39),
            TRADESESOPENTIMEUNIX_NOT_SET(0);

            private final int value;

            TradeSesOpenTimeUnixCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static TradeSesOpenTimeUnixCase valueOf(int i) {
                return forNumber(i);
            }

            public final int getNumber() {
                return this.value;
            }

            public static TradeSesOpenTimeUnixCase forNumber(int i) {
                if (i == 0) {
                    return TRADESESOPENTIMEUNIX_NOT_SET;
                }
                if (i != 39) {
                    return null;
                }
                return TRADESESOPENTIMEUNIXREAL;
            }
        }

        public final TradeSesOpenTimeUnixCase getTradeSesOpenTimeUnixCase() {
            return TradeSesOpenTimeUnixCase.forNumber(this.tradeSesOpenTimeUnixCase_);
        }

        public final ByteString getStockBytes() {
            return ByteString.copyFromUtf8(this.stock_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStock(String str) {
            this.stock_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStock() {
            this.stock_ = getDefaultInstance().getStock();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStockBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.stock_ = byteString.toStringUtf8();
        }

        public final double getLastPriceReal() {
            return this.lastPriceCase_ == 2 ? ((Double) this.lastPrice_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLastPriceReal(double d) {
            this.lastPriceCase_ = 2;
            this.lastPrice_ = Double.valueOf(d);
        }

        public final long getLastQtyReal() {
            if (this.lastQtyCase_ == 3) {
                return ((Long) this.lastQty_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLastQtyReal(long j) {
            this.lastQtyCase_ = 3;
            this.lastQty_ = Long.valueOf(j);
        }

        public final double getNetChangeReal() {
            return this.netChangeCase_ == 4 ? ((Double) this.netChange_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetChangeReal(double d) {
            this.netChangeCase_ = 4;
            this.netChange_ = Double.valueOf(d);
        }

        public final int getTickDirectionReal() {
            if (this.tickDirectionCase_ == 5) {
                return ((Integer) this.tickDirection_).intValue();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTickDirectionReal(int i) {
            this.tickDirectionCase_ = 5;
            this.tickDirection_ = Integer.valueOf(i);
        }

        public final long getTradeTimeReal() {
            if (this.tradeTimeCase_ == 6) {
                return ((Long) this.tradeTime_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeTimeReal(long j) {
            this.tradeTimeCase_ = 6;
            this.tradeTime_ = Long.valueOf(j);
        }

        public final double getBestBuyQtyReal() {
            return this.bestBuyQtyCase_ == 7 ? ((Double) this.bestBuyQty_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBestBuyQtyReal(double d) {
            this.bestBuyQtyCase_ = 7;
            this.bestBuyQty_ = Double.valueOf(d);
        }

        public final double getBestBuyPriceReal() {
            return this.bestBuyPriceCase_ == 8 ? ((Double) this.bestBuyPrice_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBestBuyPriceReal(double d) {
            this.bestBuyPriceCase_ = 8;
            this.bestBuyPrice_ = Double.valueOf(d);
        }

        public final double getBestSellQtyReal() {
            return this.bestSellQtyCase_ == 9 ? ((Double) this.bestSellQty_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBestSellQtyReal(double d) {
            this.bestSellQtyCase_ = 9;
            this.bestSellQty_ = Double.valueOf(d);
        }

        public final double getBestSellPriceReal() {
            return this.bestSellPriceCase_ == 10 ? ((Double) this.bestSellPrice_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBestSellPriceReal(double d) {
            this.bestSellPriceCase_ = 10;
            this.bestSellPrice_ = Double.valueOf(d);
        }

        public final double getFinancialVolumeReal() {
            return this.financialVolumeCase_ == 12 ? ((Double) this.financialVolume_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFinancialVolumeReal(double d) {
            this.financialVolumeCase_ = 12;
            this.financialVolume_ = Double.valueOf(d);
        }

        public final double getNumberOfTradesReal() {
            return this.numberOfTradesCase_ == 13 ? ((Double) this.numberOfTrades_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumberOfTradesReal(double d) {
            this.numberOfTradesCase_ = 13;
            this.numberOfTrades_ = Double.valueOf(d);
        }

        public final int getStatusReal() {
            if (this.statusCase_ == 14) {
                return ((Integer) this.status_).intValue();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusReal(int i) {
            this.statusCase_ = 14;
            this.status_ = Integer.valueOf(i);
        }

        public final double getTheoreticalOpeningPriceReal() {
            return this.theoreticalOpeningPriceCase_ == 15 ? ((Double) this.theoreticalOpeningPrice_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTheoreticalOpeningPriceReal(double d) {
            this.theoreticalOpeningPriceCase_ = 15;
            this.theoreticalOpeningPrice_ = Double.valueOf(d);
        }

        public final double getTheoreticalOpeningQtyReal() {
            return this.theoreticalOpeningQtyCase_ == 16 ? ((Double) this.theoreticalOpeningQty_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTheoreticalOpeningQtyReal(double d) {
            this.theoreticalOpeningQtyCase_ = 16;
            this.theoreticalOpeningQty_ = Double.valueOf(d);
        }

        public final long getTradeDateReal() {
            if (this.tradeDateCase_ == 17) {
                return ((Long) this.tradeDate_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeDateReal(long j) {
            this.tradeDateCase_ = 17;
            this.tradeDate_ = Long.valueOf(j);
        }

        public final double getPreviousClosingReal() {
            return this.previousClosingCase_ == 18 ? ((Double) this.previousClosing_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPreviousClosingReal(double d) {
            this.previousClosingCase_ = 18;
            this.previousClosing_ = Double.valueOf(d);
        }

        public final double getOpeningReal() {
            return this.openingCase_ == 19 ? ((Double) this.opening_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOpeningReal(double d) {
            this.openingCase_ = 19;
            this.opening_ = Double.valueOf(d);
        }

        public final double getLowReal() {
            return this.lowCase_ == 20 ? ((Double) this.low_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLowReal(double d) {
            this.lowCase_ = 20;
            this.low_ = Double.valueOf(d);
        }

        public final double getVWAPReal() {
            return this.vWAPCase_ == 21 ? ((Double) this.vWAP_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVWAPReal(double d) {
            this.vWAPCase_ = 21;
            this.vWAP_ = Double.valueOf(d);
        }

        public final double getHighReal() {
            return this.highCase_ == 22 ? ((Double) this.high_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHighReal(double d) {
            this.highCase_ = 22;
            this.high_ = Double.valueOf(d);
        }

        public final double getClosingReal() {
            return this.closingCase_ == 24 ? ((Double) this.closing_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClosingReal(double d) {
            this.closingCase_ = 24;
            this.closing_ = Double.valueOf(d);
        }

        public final String getDescriptionReal() {
            return this.descriptionCase_ == 25 ? (String) this.description_ : "";
        }

        public final ByteString getDescriptionRealBytes() {
            return ByteString.copyFromUtf8(this.descriptionCase_ == 25 ? (String) this.description_ : "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescriptionReal(String str) {
            this.descriptionCase_ = 25;
            this.description_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescriptionRealBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.description_ = byteString.toStringUtf8();
            this.descriptionCase_ = 25;
        }

        public final long getOptionMaturityDateReal() {
            if (this.optionMaturityDateCase_ == 27) {
                return ((Long) this.optionMaturityDate_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptionMaturityDateReal(long j) {
            this.optionMaturityDateCase_ = 27;
            this.optionMaturityDate_ = Long.valueOf(j);
        }

        public final long getUpdatedFieldsReal() {
            if (this.updatedFieldsCase_ == 28) {
                return ((Long) this.updatedFields_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUpdatedFieldsReal(long j) {
            this.updatedFieldsCase_ = 28;
            this.updatedFields_ = Long.valueOf(j);
        }

        public final long getTradSesOpenTimeReal() {
            if (this.tradSesOpenTimeCase_ == 31) {
                return ((Long) this.tradSesOpenTime_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradSesOpenTimeReal(long j) {
            this.tradSesOpenTimeCase_ = 31;
            this.tradSesOpenTime_ = Long.valueOf(j);
        }

        public final double getTradeDateTimeUnixReal() {
            return this.tradeDateTimeUnixCase_ == 32 ? ((Double) this.tradeDateTimeUnix_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeDateTimeUnixReal(double d) {
            this.tradeDateTimeUnixCase_ = 32;
            this.tradeDateTimeUnix_ = Double.valueOf(d);
        }

        public final double getTradSesOpenTimeUnixReal() {
            return this.tradSesOpenTimeUnixCase_ == 33 ? ((Double) this.tradSesOpenTimeUnix_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradSesOpenTimeUnixReal(double d) {
            this.tradSesOpenTimeUnixCase_ = 33;
            this.tradSesOpenTimeUnix_ = Double.valueOf(d);
        }

        public final long getTradeTimeUnixReal() {
            if (this.tradeTimeUnixCase_ == 36) {
                return ((Long) this.tradeTimeUnix_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeTimeUnixReal(long j) {
            this.tradeTimeUnixCase_ = 36;
            this.tradeTimeUnix_ = Long.valueOf(j);
        }

        public final long getOptionMaturityDateUnixReal() {
            if (this.optionMaturityDateUnixCase_ == 38) {
                return ((Long) this.optionMaturityDateUnix_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptionMaturityDateUnixReal(long j) {
            this.optionMaturityDateUnixCase_ = 38;
            this.optionMaturityDateUnix_ = Long.valueOf(j);
        }

        public final long getTradeSesOpenTimeUnixReal() {
            if (this.tradeSesOpenTimeUnixCase_ == 39) {
                return ((Long) this.tradeSesOpenTimeUnix_).longValue();
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTradeSesOpenTimeUnixReal(long j) {
            this.tradeSesOpenTimeUnixCase_ = 39;
            this.tradeSesOpenTimeUnix_ = Long.valueOf(j);
        }

        public static QuoteEntity parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static QuoteEntity parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static QuoteEntity parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static QuoteEntity parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static QuoteEntity parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static QuoteEntity parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static QuoteEntity parseFrom(InputStream inputStream) throws IOException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static QuoteEntity parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static QuoteEntity parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (QuoteEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static QuoteEntity parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuoteEntity) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static QuoteEntity parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static QuoteEntity parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (QuoteEntity) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(QuoteEntity quoteEntity) {
            return DEFAULT_INSTANCE.createBuilder(quoteEntity);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<QuoteEntity, Builder> implements QuoteEntityOrBuilder {
            private Builder() {
                super(QuoteEntity.DEFAULT_INSTANCE);
            }

            /* synthetic */ Builder(byte b) {
                this();
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            byte b = 0;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new QuoteEntity();
                case 2:
                    return new Builder(b);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001f\u001e\u0000\u0001'\u001f\u0000\u0000\u0000\u0001Ȉ\u00023\u0000\u00035\u0001\u00043\u0002\u00059\u0003\u0006A\u0004\u00073\u0005\b3\u0006\t3\u0007\n3\b\f3\t\r3\n\u000e9\u000b\u000f3\f\u00103\r\u00118\u000e\u00123\u000f\u00133\u0010\u00143\u0011\u00153\u0012\u00163\u0013\u00183\u0014\u0019Ȼ\u0015\u001b8\u0016\u001c8\u0017\u001fA\u0018 3\u0019!3\u001a$8\u001b&8\u001c'8\u001d", new Object[]{"lastPrice_", "lastPriceCase_", "lastQty_", "lastQtyCase_", "netChange_", "netChangeCase_", "tickDirection_", "tickDirectionCase_", "tradeTime_", "tradeTimeCase_", "bestBuyQty_", "bestBuyQtyCase_", "bestBuyPrice_", "bestBuyPriceCase_", "bestSellQty_", "bestSellQtyCase_", "bestSellPrice_", "bestSellPriceCase_", "financialVolume_", "financialVolumeCase_", "numberOfTrades_", "numberOfTradesCase_", "status_", "statusCase_", "theoreticalOpeningPrice_", "theoreticalOpeningPriceCase_", "theoreticalOpeningQty_", "theoreticalOpeningQtyCase_", "tradeDate_", "tradeDateCase_", "previousClosing_", "previousClosingCase_", "opening_", "openingCase_", "low_", "lowCase_", "vWAP_", "vWAPCase_", "high_", "highCase_", "closing_", "closingCase_", "description_", "descriptionCase_", "optionMaturityDate_", "optionMaturityDateCase_", "updatedFields_", "updatedFieldsCase_", "tradSesOpenTime_", "tradSesOpenTimeCase_", "tradeDateTimeUnix_", "tradeDateTimeUnixCase_", "tradSesOpenTimeUnix_", "tradSesOpenTimeUnixCase_", "tradeTimeUnix_", "tradeTimeUnixCase_", "optionMaturityDateUnix_", "optionMaturityDateUnixCase_", "tradeSesOpenTimeUnix_", "tradeSesOpenTimeUnixCase_", "stock_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<QuoteEntity> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (QuoteEntity.class) {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            QuoteEntity quoteEntity = new QuoteEntity();
            DEFAULT_INSTANCE = quoteEntity;
            GeneratedMessageLite.registerDefaultInstance(QuoteEntity.class, quoteEntity);
        }

        public static Parser<QuoteEntity> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final boolean hasVWAPReal() {
            return this.vWAPCase_ == 21;
        }

        public final boolean hasUpdatedFieldsReal() {
            return this.updatedFieldsCase_ == 28;
        }

        public final boolean hasTradeTimeUnixReal() {
            return this.tradeTimeUnixCase_ == 36;
        }

        public final boolean hasTradeTimeReal() {
            return this.tradeTimeCase_ == 6;
        }

        public final boolean hasTradeSesOpenTimeUnixReal() {
            return this.tradeSesOpenTimeUnixCase_ == 39;
        }

        public final boolean hasTradeDateTimeUnixReal() {
            return this.tradeDateTimeUnixCase_ == 32;
        }

        public final boolean hasTradeDateReal() {
            return this.tradeDateCase_ == 17;
        }

        public final boolean hasTradSesOpenTimeUnixReal() {
            return this.tradSesOpenTimeUnixCase_ == 33;
        }

        public final boolean hasTradSesOpenTimeReal() {
            return this.tradSesOpenTimeCase_ == 31;
        }

        public final boolean hasTickDirectionReal() {
            return this.tickDirectionCase_ == 5;
        }

        public final boolean hasTheoreticalOpeningQtyReal() {
            return this.theoreticalOpeningQtyCase_ == 16;
        }

        public final boolean hasTheoreticalOpeningPriceReal() {
            return this.theoreticalOpeningPriceCase_ == 15;
        }

        public final boolean hasStatusReal() {
            return this.statusCase_ == 14;
        }

        public final boolean hasPreviousClosingReal() {
            return this.previousClosingCase_ == 18;
        }

        public final boolean hasOptionMaturityDateUnixReal() {
            return this.optionMaturityDateUnixCase_ == 38;
        }

        public final boolean hasOptionMaturityDateReal() {
            return this.optionMaturityDateCase_ == 27;
        }

        public final boolean hasOpeningReal() {
            return this.openingCase_ == 19;
        }

        public final boolean hasNumberOfTradesReal() {
            return this.numberOfTradesCase_ == 13;
        }

        public final boolean hasNetChangeReal() {
            return this.netChangeCase_ == 4;
        }

        public final boolean hasLowReal() {
            return this.lowCase_ == 20;
        }

        public final boolean hasLastQtyReal() {
            return this.lastQtyCase_ == 3;
        }

        public final boolean hasLastPriceReal() {
            return this.lastPriceCase_ == 2;
        }

        public final boolean hasHighReal() {
            return this.highCase_ == 22;
        }

        public final boolean hasFinancialVolumeReal() {
            return this.financialVolumeCase_ == 12;
        }

        public final boolean hasDescriptionReal() {
            return this.descriptionCase_ == 25;
        }

        public final boolean hasClosingReal() {
            return this.closingCase_ == 24;
        }

        public final boolean hasBestSellQtyReal() {
            return this.bestSellQtyCase_ == 9;
        }

        public final boolean hasBestSellPriceReal() {
            return this.bestSellPriceCase_ == 10;
        }

        public final boolean hasBestBuyQtyReal() {
            return this.bestBuyQtyCase_ == 7;
        }

        public final boolean hasBestBuyPriceReal() {
            return this.bestBuyPriceCase_ == 8;
        }

        public final String getStock() {
            return this.stock_;
        }

        public static QuoteEntity getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVWAPReal() {
            if (this.vWAPCase_ == 21) {
                this.vWAPCase_ = 0;
                this.vWAP_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVWAP() {
            this.vWAPCase_ = 0;
            this.vWAP_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdatedFieldsReal() {
            if (this.updatedFieldsCase_ == 28) {
                this.updatedFieldsCase_ = 0;
                this.updatedFields_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUpdatedFields() {
            this.updatedFieldsCase_ = 0;
            this.updatedFields_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeTimeUnixReal() {
            if (this.tradeTimeUnixCase_ == 36) {
                this.tradeTimeUnixCase_ = 0;
                this.tradeTimeUnix_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeTimeUnix() {
            this.tradeTimeUnixCase_ = 0;
            this.tradeTimeUnix_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeTimeReal() {
            if (this.tradeTimeCase_ == 6) {
                this.tradeTimeCase_ = 0;
                this.tradeTime_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeTime() {
            this.tradeTimeCase_ = 0;
            this.tradeTime_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeSesOpenTimeUnixReal() {
            if (this.tradeSesOpenTimeUnixCase_ == 39) {
                this.tradeSesOpenTimeUnixCase_ = 0;
                this.tradeSesOpenTimeUnix_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeSesOpenTimeUnix() {
            this.tradeSesOpenTimeUnixCase_ = 0;
            this.tradeSesOpenTimeUnix_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeDateTimeUnixReal() {
            if (this.tradeDateTimeUnixCase_ == 32) {
                this.tradeDateTimeUnixCase_ = 0;
                this.tradeDateTimeUnix_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeDateTimeUnix() {
            this.tradeDateTimeUnixCase_ = 0;
            this.tradeDateTimeUnix_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeDateReal() {
            if (this.tradeDateCase_ == 17) {
                this.tradeDateCase_ = 0;
                this.tradeDate_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradeDate() {
            this.tradeDateCase_ = 0;
            this.tradeDate_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradSesOpenTimeUnixReal() {
            if (this.tradSesOpenTimeUnixCase_ == 33) {
                this.tradSesOpenTimeUnixCase_ = 0;
                this.tradSesOpenTimeUnix_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradSesOpenTimeUnix() {
            this.tradSesOpenTimeUnixCase_ = 0;
            this.tradSesOpenTimeUnix_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradSesOpenTimeReal() {
            if (this.tradSesOpenTimeCase_ == 31) {
                this.tradSesOpenTimeCase_ = 0;
                this.tradSesOpenTime_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTradSesOpenTime() {
            this.tradSesOpenTimeCase_ = 0;
            this.tradSesOpenTime_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTickDirectionReal() {
            if (this.tickDirectionCase_ == 5) {
                this.tickDirectionCase_ = 0;
                this.tickDirection_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTickDirection() {
            this.tickDirectionCase_ = 0;
            this.tickDirection_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTheoreticalOpeningQtyReal() {
            if (this.theoreticalOpeningQtyCase_ == 16) {
                this.theoreticalOpeningQtyCase_ = 0;
                this.theoreticalOpeningQty_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTheoreticalOpeningQty() {
            this.theoreticalOpeningQtyCase_ = 0;
            this.theoreticalOpeningQty_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTheoreticalOpeningPriceReal() {
            if (this.theoreticalOpeningPriceCase_ == 15) {
                this.theoreticalOpeningPriceCase_ = 0;
                this.theoreticalOpeningPrice_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTheoreticalOpeningPrice() {
            this.theoreticalOpeningPriceCase_ = 0;
            this.theoreticalOpeningPrice_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatusReal() {
            if (this.statusCase_ == 14) {
                this.statusCase_ = 0;
                this.status_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.statusCase_ = 0;
            this.status_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPreviousClosingReal() {
            if (this.previousClosingCase_ == 18) {
                this.previousClosingCase_ = 0;
                this.previousClosing_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPreviousClosing() {
            this.previousClosingCase_ = 0;
            this.previousClosing_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptionMaturityDateUnixReal() {
            if (this.optionMaturityDateUnixCase_ == 38) {
                this.optionMaturityDateUnixCase_ = 0;
                this.optionMaturityDateUnix_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptionMaturityDateUnix() {
            this.optionMaturityDateUnixCase_ = 0;
            this.optionMaturityDateUnix_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptionMaturityDateReal() {
            if (this.optionMaturityDateCase_ == 27) {
                this.optionMaturityDateCase_ = 0;
                this.optionMaturityDate_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptionMaturityDate() {
            this.optionMaturityDateCase_ = 0;
            this.optionMaturityDate_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOpeningReal() {
            if (this.openingCase_ == 19) {
                this.openingCase_ = 0;
                this.opening_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOpening() {
            this.openingCase_ = 0;
            this.opening_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumberOfTradesReal() {
            if (this.numberOfTradesCase_ == 13) {
                this.numberOfTradesCase_ = 0;
                this.numberOfTrades_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumberOfTrades() {
            this.numberOfTradesCase_ = 0;
            this.numberOfTrades_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNetChangeReal() {
            if (this.netChangeCase_ == 4) {
                this.netChangeCase_ = 0;
                this.netChange_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNetChange() {
            this.netChangeCase_ = 0;
            this.netChange_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLowReal() {
            if (this.lowCase_ == 20) {
                this.lowCase_ = 0;
                this.low_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLow() {
            this.lowCase_ = 0;
            this.low_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLastQtyReal() {
            if (this.lastQtyCase_ == 3) {
                this.lastQtyCase_ = 0;
                this.lastQty_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLastQty() {
            this.lastQtyCase_ = 0;
            this.lastQty_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLastPriceReal() {
            if (this.lastPriceCase_ == 2) {
                this.lastPriceCase_ = 0;
                this.lastPrice_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLastPrice() {
            this.lastPriceCase_ = 0;
            this.lastPrice_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHighReal() {
            if (this.highCase_ == 22) {
                this.highCase_ = 0;
                this.high_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHigh() {
            this.highCase_ = 0;
            this.high_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFinancialVolumeReal() {
            if (this.financialVolumeCase_ == 12) {
                this.financialVolumeCase_ = 0;
                this.financialVolume_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFinancialVolume() {
            this.financialVolumeCase_ = 0;
            this.financialVolume_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDescriptionReal() {
            if (this.descriptionCase_ == 25) {
                this.descriptionCase_ = 0;
                this.description_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDescription() {
            this.descriptionCase_ = 0;
            this.description_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClosingReal() {
            if (this.closingCase_ == 24) {
                this.closingCase_ = 0;
                this.closing_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClosing() {
            this.closingCase_ = 0;
            this.closing_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBestSellQtyReal() {
            if (this.bestSellQtyCase_ == 9) {
                this.bestSellQtyCase_ = 0;
                this.bestSellQty_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBestSellQty() {
            this.bestSellQtyCase_ = 0;
            this.bestSellQty_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBestSellPriceReal() {
            if (this.bestSellPriceCase_ == 10) {
                this.bestSellPriceCase_ = 0;
                this.bestSellPrice_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBestSellPrice() {
            this.bestSellPriceCase_ = 0;
            this.bestSellPrice_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBestBuyQtyReal() {
            if (this.bestBuyQtyCase_ == 7) {
                this.bestBuyQtyCase_ = 0;
                this.bestBuyQty_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBestBuyQty() {
            this.bestBuyQtyCase_ = 0;
            this.bestBuyQty_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBestBuyPriceReal() {
            if (this.bestBuyPriceCase_ == 8) {
                this.bestBuyPriceCase_ = 0;
                this.bestBuyPrice_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBestBuyPrice() {
            this.bestBuyPriceCase_ = 0;
            this.bestBuyPrice_ = null;
        }
    }

    /* JADX INFO: renamed from: rico.com.br.library.model.QuoteEntityOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }
}
